import React from "react";
import { BrowserRouter, Routes, Route, NavLink } from "react-router-dom";
import BookingPage from "./pages/BookingPage.jsx";
import BoardingPage from "./pages/BoardingPage.jsx";

export default function App() {
  return (
    <BrowserRouter>
      <div className="appShell">
        <header className="topbar">
          <div className="brand">Bus Ticket Booking - Conductor</div>
          <nav className="nav">
            <NavLink to="/" end className={({ isActive }) => (isActive ? "active" : "")}>
              Book / Update
            </NavLink>
            <NavLink to="/boarding" className={({ isActive }) => (isActive ? "active" : "")}>
              Booking List / Boarding
            </NavLink>
          </nav>
        </header>

        <main className="content">
          <Routes>
            <Route path="/" element={<BookingPage />} />
            <Route path="/boarding" element={<BoardingPage />} />
          </Routes>
        </main>
      </div>
    </BrowserRouter>
  );
}
