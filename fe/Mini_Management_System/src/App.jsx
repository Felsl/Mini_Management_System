import { BrowserRouter, Routes, Route } from "react-router-dom";
import { Navigate } from "react-router-dom";
import UserPage from "./page/user";
import VoucherPage from "./page/voucher";
import VoucherUsagePage from "./page/voucher-usage";
import "./App.css";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Navigate to="/voucher-usages" replace />} />
        <Route path="/users" element={<UserPage />} />
        <Route path="/vouchers" element={<VoucherPage />} />
        <Route path="/voucher-usages" element={<VoucherUsagePage />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
