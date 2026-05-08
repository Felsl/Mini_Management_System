import { useState, useEffect, useCallback } from "react";
import { Link, useLocation } from "react-router-dom";
import axios from "axios";

const API_BASE_URL = "http://localhost:8080";
const USERS_ENDPOINT = `${API_BASE_URL}/users`;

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

const extractUsers = (d) =>
  Array.isArray(d)
    ? d
    : Array.isArray(d?.data)
      ? d.data
      : Array.isArray(d?.users)
        ? d.users
        : [];

const formatDate = (val) => {
  if (!val) return "—";
  const d = new Date(typeof val === "string" ? val.replace(" ", "T") : val);
  return isNaN(d)
    ? val
    : d.toLocaleString("en-US", {
        year: "numeric",
        month: "short",
        day: "2-digit",
        hour: "2-digit",
        minute: "2-digit",
      });
};

export default function UserPage() {
  const [users, setUsers] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
  const [formData, setFormData] = useState({
    fullname: "",
    email: "",
    phone: "",
  });
  const [submitting, setSubmitting] = useState(false);

  const handleChange = (e) =>
    setFormData((p) => ({ ...p, [e.target.name]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (
      !formData.fullname.trim() ||
      !formData.email.trim() ||
      !formData.phone.trim()
    ) {
      return setError("All fields are required");
    }
    setSubmitting(true);
    setError(null);
    try {
      const res = await axios.post(USERS_ENDPOINT, formData);
      setUsers((p) => [...p, res.data]);
      setFormData({ fullname: "", email: "", phone: "" });
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this user?")) return;
    try {
      await axios.delete(`${USERS_ENDPOINT}/${id}`);
      setUsers((p) => p.filter((u) => u.id !== id));
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    }
  };
  const loadUsers = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const response = await axios.get(USERS_ENDPOINT);
      setUsers(extractUsers(response.data));
    } catch (e) {
      setError(e.response?.data?.message || e.message);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    const loadUsers = useCallback(async () => {
      setLoading(true);
      setError(null);
      try {
        const response = await axios.get(USERS_ENDPOINT);
        setUsers(extractUsers(response.data));
      } catch (e) {
        setError(e.response?.data?.message || e.message);
      } finally {
        setLoading(false);
      }
    }, []);
    loadUsers();
  }, [loadUsers]);
  return (
    <Layout>
      <div className="max-w-5xl mx-auto space-y-8">
        <div>
          <h1 className="text-2xl font-bold text-slate-900">User Management</h1>
          <p className="text-sm text-slate-500 mt-1">
            Manage your application users
          </p>
        </div>

        {error && (
          <div className="flex items-center gap-3 bg-red-50 border border-red-200 text-red-700 rounded-xl px-4 py-3 text-sm">
            <span className="text-red-500">⚠️</span>
            {error}
            <button
              onClick={() => setError(null)}
              className="ml-auto text-red-400 hover:text-red-600"
            >
              ✕
            </button>
          </div>
        )}

        {/* Create User Form */}
        <div className="bg-white rounded-2xl border border-slate-200 p-6">
          <h2 className="text-base font-semibold text-slate-800 mb-5">
            Create New User
          </h2>
          <form
            onSubmit={handleSubmit}
            className="grid grid-cols-1 sm:grid-cols-3 gap-4"
          >
            {[
              {
                id: "fullname",
                label: "Full Name",
                type: "text",
                placeholder: "John Doe",
              },
              {
                id: "email",
                label: "Email",
                type: "email",
                placeholder: "john@example.com",
              },
              {
                id: "phone",
                label: "Phone",
                type: "tel",
                placeholder: "+84 000 000 000",
              },
            ].map(({ id, label, type, placeholder }) => (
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
                  required
                  className="px-3.5 py-2.5 rounded-lg border border-slate-300 text-sm bg-white text-slate-900 placeholder-slate-400 focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-transparent transition"
                />
              </div>
            ))}
            <div className="flex items-end">
              <button
                type="submit"
                disabled={submitting}
                className="w-full px-4 py-2.5 rounded-lg text-sm font-medium text-white bg-indigo-600 hover:bg-indigo-700 disabled:bg-slate-300 disabled:cursor-not-allowed transition-colors"
              >
                {submitting ? "Creating…" : "Create User"}
              </button>
            </div>
          </form>
        </div>

        {/* Users Table */}
        <div className="bg-white rounded-2xl border border-slate-200 overflow-hidden">
          <div className="flex items-center justify-between px-6 py-4 border-b border-slate-100">
            <h2 className="text-base font-semibold text-slate-800">Users</h2>
            <span className="text-xs font-medium bg-slate-100 text-slate-600 px-2.5 py-1 rounded-full">
              {users.length} total
            </span>
          </div>

          {loading ? (
            <div className="flex justify-center items-center py-16 text-slate-400 text-sm gap-2">
              <span className="animate-spin">⏳</span> Loading…
            </div>
          ) : users.length === 0 ? (
            <div className="flex flex-col items-center justify-center py-16 text-slate-400 gap-2">
              <span className="text-4xl">👥</span>
              <p className="text-sm">No users found</p>
            </div>
          ) : (
            <div className="overflow-x-auto">
              <table className="w-full text-sm">
                <thead>
                  <tr className="text-xs font-medium text-slate-500 uppercase tracking-wider bg-slate-50">
                    {[
                      "ID",
                      "Full Name",
                      "Email",
                      "Phone",
                      "Created At",
                      "",
                    ].map((h) => (
                      <th key={h} className="px-6 py-3 text-left">
                        {h}
                      </th>
                    ))}
                  </tr>
                </thead>
                <tbody className="divide-y divide-slate-100">
                  {users.map((user) => (
                    <tr
                      key={user.id}
                      className="hover:bg-slate-50 transition-colors"
                    >
                      <td className="px-6 py-4 text-slate-400 font-mono text-xs">
                        #{user.id}
                      </td>
                      <td className="px-6 py-4 font-medium text-slate-900">
                        {user.fullname}
                      </td>
                      <td className="px-6 py-4 text-slate-600">{user.email}</td>
                      <td className="px-6 py-4 text-slate-600">{user.phone}</td>
                      <td className="px-6 py-4 text-slate-500">
                        {formatDate(user.create_at)}
                      </td>
                      <td className="px-6 py-4">
                        <button
                          onClick={() => handleDelete(user.id)}
                          className="text-xs font-medium text-red-600 hover:text-red-800 hover:bg-red-50 px-3 py-1.5 rounded-lg transition-colors"
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </Layout>
  );
}
