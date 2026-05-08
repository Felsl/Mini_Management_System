import { useEffect, useState, useCallback } from "react";
import { Link, useLocation } from "react-router-dom";
import axios from "axios";

const API_BASE_URL = "http://localhost:8080";
const VOUCHERS_ENDPOINT = `${API_BASE_URL}/vouchers`;

function NavLink({ to, icon, label }) {
  const { pathname } = useLocation();
  const active = pathname === to;
  return (
    <Link
      to={to}
      className={`flex items-center gap-3 px-4 py-2.5 rounded-lg text-sm font-medium transition-all ${
        active
          ? "bg-indigo-600 text-white shadow-sm"
          : "text-slate-600 hover:bg-slate-100 hover:text-slate-900"
      }`}
    >
      <span className="text-base">{icon}</span>
      {label}
    </Link>
  );
}

function Layout({ children }) {
  return (
    <div className="min-h-screen bg-slate-50 flex">
      <aside className="w-56 shrink-0 bg-white border-r border-slate-200 flex flex-col py-6 px-3 gap-1">
        <p className="text-xs font-semibold text-slate-400 uppercase tracking-widest px-4 mb-3">
          Menu
        </p>
        <NavLink to="/users" icon="👤" label="Users" />
        <NavLink to="/vouchers" icon="🎟️" label="Vouchers" />
        <NavLink to="/voucher-usages" icon="📋" label="Voucher Usage" />
      </aside>
      <main className="flex-1 p-8 overflow-auto">{children}</main>
    </div>
  );
}

const parseApiResponse = (res) => {
  const b = res?.data;
  if (b && typeof b === "object" && "success" in b) {
    if (b.success) return b.data;
    throw new Error(b.message || "Request failed");
  }
  return b;
};

const extractVouchers = (d) =>
  Array.isArray(d)
    ? d
    : Array.isArray(d?.data)
      ? d.data
      : Array.isArray(d?.vouchers)
        ? d.vouchers
        : d?.id
          ? [d]
          : [];

const emptyForm = {
  code: "",
  discountPercent: "",
  quantity: "",
  expiredDate: "",
  status: "ACTIVE",
};

export default function VoucherPage() {
  const [vouchers, setVouchers] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [searchCode, setSearchCode] = useState("");
  const [formData, setFormData] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [submitting, setSubmitting] = useState(false);

  const loadAll = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const r = await axios.get(VOUCHERS_ENDPOINT);
      setVouchers(extractVouchers(parseApiResponse(r)));
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    const loadAll = async () => {
      setLoading(true);
      setError(null);
      try {
        const r = await axios.get(VOUCHERS_ENDPOINT);
        setVouchers(extractVouchers(parseApiResponse(r)));
      } catch (e) {
        setError(e.response?.data?.message || e.message);
      } finally {
        setLoading(false);
      }
    };
    loadAll();
  }, [loadAll]);

  const handleChange = (e) =>
    setFormData((p) => ({ ...p, [e.target.name]: e.target.value }));

  const resetForm = () => {
    setFormData(emptyForm);
    setEditingId(null);
    setError(null);
  };

  const handleSearch = async (e) => {
    e.preventDefault();
    if (!searchCode.trim()) return loadAll();
    setLoading(true);
    setError(null);
    try {
      const r = await axios.get(`${VOUCHERS_ENDPOINT}/search`, {
        params: { code: searchCode.trim() },
      });
      setVouchers(extractVouchers(parseApiResponse(r)));
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setLoading(false);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (
      !formData.code.trim() ||
      !formData.discountPercent ||
      !formData.quantity ||
      !formData.expiredDate
    )
      return setError("All fields are required.");
    setSubmitting(true);
    setError(null);
    const payload = {
      code: formData.code.trim(),
      discountPercent: parseInt(formData.discountPercent),
      quantity: parseInt(formData.quantity),
      expiredDate: `${formData.expiredDate}T23:59:59`,
      status: formData.status,
    };
    try {
      if (editingId) {
        const r = await axios.put(`${VOUCHERS_ENDPOINT}/${editingId}`, payload);
        const updated = parseApiResponse(r);
        setVouchers((p) => p.map((v) => (v.id === editingId ? updated : v)));
      } else {
        const r = await axios.post(VOUCHERS_ENDPOINT, payload);
        setVouchers((p) => [...p, parseApiResponse(r)]);
      }
      resetForm();
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setSubmitting(false);
    }
  };

  const handleEdit = (v) => {
    setEditingId(v.id);
    setFormData({
      code: v.code ?? "",
      discountPercent: v.discountPercent?.toString() ?? "",
      quantity: v.quantity?.toString() ?? "",
      expiredDate: v.expiredDate ? v.expiredDate.split("T")[0] : "",
      status: v.status ?? "ACTIVE",
    });
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this voucher?")) return;
    try {
      parseApiResponse(await axios.delete(`${VOUCHERS_ENDPOINT}/${id}`));
      setVouchers((p) => p.filter((v) => v.id !== id));
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    }
  };

  return (
    <Layout>
      <div className="max-w-6xl mx-auto space-y-8">
        {/* Header */}
        <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
          <div>
            <h1 className="text-2xl font-bold text-slate-900">
              Voucher Management
            </h1>
            <p className="text-sm text-slate-500 mt-1">
              Create and manage discount vouchers
            </p>
          </div>
          <form onSubmit={handleSearch} className="flex gap-2">
            <input
              type="text"
              value={searchCode}
              onChange={(e) => setSearchCode(e.target.value)}
              placeholder="Search by code…"
              className="px-3.5 py-2 rounded-lg border border-slate-300 text-sm bg-white focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent w-44"
            />
            <button
              type="submit"
              className="px-4 py-2 rounded-lg bg-indigo-600 text-white text-sm font-medium hover:bg-indigo-700 transition-colors"
            >
              Search
            </button>
            <button
              type="button"
              onClick={() => {
                setSearchCode("");
                resetForm();
                loadAll();
              }}
              className="px-3 py-2 rounded-lg bg-slate-100 text-slate-700 text-sm hover:bg-slate-200 transition-colors"
            >
              Reset
            </button>
          </form>
        </div>

        {error && (
          <div className="flex items-center gap-3 bg-red-50 border border-red-200 text-red-700 rounded-xl px-4 py-3 text-sm">
            <span>⚠️</span> {error}
            <button
              onClick={() => setError(null)}
              className="ml-auto text-red-400 hover:text-red-600"
            >
              ✕
            </button>
          </div>
        )}

        <div className="grid gap-6 lg:grid-cols-[340px_1fr]">
          {/* Form */}
          <div className="bg-white rounded-2xl border border-slate-200 p-6 h-fit">
            <h2 className="text-base font-semibold text-slate-800 mb-5">
              {editingId ? "✏️ Edit Voucher" : "➕ Create Voucher"}
            </h2>
            <form onSubmit={handleSubmit} className="space-y-4">
              {[
                {
                  id: "code",
                  label: "Voucher Code",
                  type: "text",
                  placeholder: "e.g. SUMMER20",
                },
                {
                  id: "discountPercent",
                  label: "Discount %",
                  type: "number",
                  placeholder: "e.g. 20",
                  min: 0,
                  max: 100,
                },
                {
                  id: "quantity",
                  label: "Quantity",
                  type: "number",
                  placeholder: "e.g. 100",
                  min: 1,
                },
              ].map(({ id, label, type, placeholder, min, max }) => (
                <div key={id} className="flex flex-col gap-1.5">
                  <label
                    htmlFor={id}
                    className="text-sm font-medium text-slate-700"
                  >
                    {label}
                  </label>
                  <input
                    id={id}
                    name={id}
                    type={type}
                    value={formData[id]}
                    onChange={handleChange}
                    placeholder={placeholder}
                    min={min}
                    max={max}
                    className="px-3.5 py-2.5 rounded-lg border border-slate-300 text-sm bg-white focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition"
                  />
                </div>
              ))}
              <div className="flex flex-col gap-1.5">
                <label
                  htmlFor="expiredDate"
                  className="text-sm font-medium text-slate-700"
                >
                  Expired Date
                </label>
                <input
                  id="expiredDate"
                  name="expiredDate"
                  type="date"
                  value={formData.expiredDate}
                  onChange={handleChange}
                  className="px-3.5 py-2.5 rounded-lg border border-slate-300 text-sm bg-white focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition"
                />
              </div>
              <div className="flex flex-col gap-1.5">
                <label
                  htmlFor="status"
                  className="text-sm font-medium text-slate-700"
                >
                  Status
                </label>
                <select
                  id="status"
                  name="status"
                  value={formData.status}
                  onChange={handleChange}
                  className="px-3.5 py-2.5 rounded-lg border border-slate-300 text-sm bg-white focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition"
                >
                  <option value="ACTIVE">Active</option>
                  <option value="INACTIVE">Inactive</option>
                </select>
              </div>
              <div className="flex gap-2 pt-1">
                <button
                  type="submit"
                  disabled={submitting}
                  className="flex-1 py-2.5 rounded-lg text-sm font-medium text-white bg-indigo-600 hover:bg-indigo-700 disabled:bg-slate-300 transition-colors"
                >
                  {submitting
                    ? "Saving…"
                    : editingId
                      ? "Update Voucher"
                      : "Create Voucher"}
                </button>
                {editingId && (
                  <button
                    type="button"
                    onClick={resetForm}
                    className="px-4 py-2.5 rounded-lg text-sm border border-slate-300 text-slate-700 hover:bg-slate-50 transition-colors"
                  >
                    Cancel
                  </button>
                )}
              </div>
            </form>
          </div>

          {/* Table */}
          <div className="bg-white rounded-2xl border border-slate-200 overflow-hidden h-fit">
            <div className="flex items-center justify-between px-6 py-4 border-b border-slate-100">
              <h2 className="text-base font-semibold text-slate-800">
                Voucher List
              </h2>
              <span className="text-xs font-medium bg-slate-100 text-slate-600 px-2.5 py-1 rounded-full">
                {vouchers.length} total
              </span>
            </div>
            {loading ? (
              <div className="py-16 text-center text-slate-400 text-sm">
                ⏳ Loading…
              </div>
            ) : vouchers.length === 0 ? (
              <div className="py-16 flex flex-col items-center text-slate-400 gap-2">
                <span className="text-4xl">🎟️</span>
                <p className="text-sm">No vouchers found</p>
              </div>
            ) : (
              <div className="overflow-x-auto">
                <table className="w-full text-sm">
                  <thead>
                    <tr className="text-xs font-medium text-slate-500 uppercase tracking-wider bg-slate-50">
                      {[
                        "ID",
                        "Code",
                        "Discount",
                        "Qty",
                        "Expires",
                        "Status",
                        "",
                      ].map((h) => (
                        <th key={h} className="px-5 py-3 text-left">
                          {h}
                        </th>
                      ))}
                    </tr>
                  </thead>
                  <tbody className="divide-y divide-slate-100">
                    {vouchers.map((v) => (
                      <tr
                        key={v.id}
                        className="hover:bg-slate-50 transition-colors"
                      >
                        <td className="px-5 py-3.5 text-slate-400 font-mono text-xs">
                          #{v.id ?? "—"}
                        </td>
                        <td className="px-5 py-3.5 font-semibold text-slate-800 tracking-wide">
                          {v.code ?? "—"}
                        </td>
                        <td className="px-5 py-3.5">
                          <span className="bg-indigo-50 text-indigo-700 text-xs font-semibold px-2 py-0.5 rounded">
                            {v.discountPercent ?? 0}%
                          </span>
                        </td>
                        <td className="px-5 py-3.5 text-slate-600">
                          {v.quantity ?? "—"}
                        </td>
                        <td className="px-5 py-3.5 text-slate-500 text-xs">
                          {v.expiredDate?.split("T")[0] ?? "—"}
                        </td>
                        <td className="px-5 py-3.5">
                          <span
                            className={`text-xs font-medium px-2.5 py-1 rounded-full ${
                              v.status === "ACTIVE"
                                ? "bg-emerald-50 text-emerald-700"
                                : "bg-slate-100 text-slate-500"
                            }`}
                          >
                            {v.status ?? "INACTIVE"}
                          </span>
                        </td>
                        <td className="px-5 py-3.5">
                          <div className="flex gap-1.5">
                            <button
                              onClick={() => handleEdit(v)}
                              className="text-xs font-medium text-amber-600 hover:text-amber-800 hover:bg-amber-50 px-3 py-1.5 rounded-lg transition-colors"
                            >
                              Edit
                            </button>
                            <button
                              onClick={() => handleDelete(v.id)}
                              className="text-xs font-medium text-red-600 hover:text-red-800 hover:bg-red-50 px-3 py-1.5 rounded-lg transition-colors"
                            >
                              Delete
                            </button>
                          </div>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </div>
        </div>
      </div>
    </Layout>
  );
}
