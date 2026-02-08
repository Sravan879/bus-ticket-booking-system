import React, { useMemo, useState } from "react";
import SeatLayout from "../components/SeatLayout";
import ConfirmModal from "../components/ConfirmModal";
import { createBooking, updateBooking, getBookings } from "../api/api";

export default function BookingPage() {
  const [travelDate, setTravelDate] = useState("");
  const [mobileNumber, setMobileNumber] = useState("");
  const [selectedSeats, setSelectedSeats] = useState([]);
  const [bookedSeats, setBookedSeats] = useState(new Set());
  const [loadingSeats, setLoadingSeats] = useState(false);

  // Update/Edit Booking
  const [editBookingId, setEditBookingId] = useState("");

  const [error, setError] = useState("");
  const [confirmData, setConfirmData] = useState(null);

  const maxSelect = 6;

  const onToggleSeat = (seat) => {
    setError("");

    const isSelected = selectedSeats.includes(seat);
    if (isSelected) {
      setSelectedSeats((prev) => prev.filter((s) => s !== seat));
      return;
    }

    if (selectedSeats.length >= maxSelect) {
      setError("Maximum 6 seats can be booked per mobile number per day.");
      return;
    }

    if (bookedSeats.has(seat)) {
      setError("This seat is already booked for the selected date.");
      return;
    }

    setSelectedSeats((prev) => [...prev, seat]);
  };

  const loadBookedSeats = async () => {
    setError("");
    if (!travelDate) {
      setError("Travel Date is required.");
      return;
    }

    setLoadingSeats(true);
    try {
      const list = await getBookings(travelDate);
      const allSeats = new Set();
      list.forEach((b) => (b.seats || []).forEach((s) => allSeats.add(s)));
      setBookedSeats(allSeats);
    } catch (e) {
      setError(e.message);
    } finally {
      setLoadingSeats(false);
    }
  };

  const validateForm = () => {
    if (!travelDate) return "Travel Date is required.";
    if (!/^[0-9]{10}$/.test(mobileNumber)) return "Mobile Number must be exactly 10 digits.";
    if (selectedSeats.length === 0) return "Please select at least 1 seat.";
    if (selectedSeats.length > 6) return "Maximum 6 seats can be booked per mobile number per day.";
    return "";
  };

  const onSubmit = async () => {
    setError("");
    const v = validateForm();
    if (v) {
      setError(v);
      return;
    }

    try {
      let resp;
      if (editBookingId.trim()) {
        resp = await updateBooking(editBookingId.trim(), { selectedSeats });
      } else {
        resp = await createBooking({ travelDate, mobileNumber, selectedSeats });
      }

      setConfirmData(resp);
      setSelectedSeats([]);
      setEditBookingId("");
      await loadBookedSeats();
    } catch (e) {
      setError(e.message);
    }
  };

  const footerNote = useMemo(() => {
    if (!travelDate) return "Select a travel date to view seat availability.";
    return loadingSeats ? "Loading seat availability..." : "Click seats to select (Max 6).";
  }, [travelDate, loadingSeats]);

  return (
    <div className="page">
      <h2>Screen 1: Book / Update / Edit Booking</h2>

      <div className="card">
        <div className="formGrid">
          <div className="field">
            <label>Travel Date</label>
            <input
              type="date"
              value={travelDate}
              onChange={(e) => setTravelDate(e.target.value)}
              onBlur={loadBookedSeats}
            />
            <small>After selecting date, click outside to load seat availability.</small>
          </div>

          <div className="field">
            <label>Mobile Number</label>
            <input
              type="tel"
              inputMode="numeric"
              maxLength={10}
              value={mobileNumber}
              onChange={(e) => setMobileNumber(e.target.value.replace(/\D/g, ""))}
              placeholder="10-digit mobile number"
            />
          </div>

          <div className="field">
            <label>Booking ID (only for Update/Edit)</label>
            <input
              type="text"
              value={editBookingId}
              onChange={(e) => setEditBookingId(e.target.value)}
              placeholder="Enter Booking ID to update seats"
            />
            <small>Leave empty to create a new booking.</small>
          </div>

          <div className="field">
            <label>Selected Seats</label>
            <div className="pillBox">
              {selectedSeats.length ? selectedSeats.slice().sort().join(", ") : "None"}
            </div>
            <small>
              {selectedSeats.length}/{maxSelect} selected
            </small>
          </div>
        </div>

        {error && <div className="errorBox">{error}</div>}

        <div className="layoutSection">
          <div className="layoutHeader">
            <div>
              <strong>Seat Layout (2 × 2, 15 rows)</strong>
              <div className="muted">{footerNote}</div>
            </div>
            <div className="legend">
              <span className="lg available">Available</span>
              <span className="lg selected">Selected</span>
              <span className="lg booked">Booked</span>
            </div>
          </div>

          <SeatLayout bookedSeats={bookedSeats} selectedSeats={selectedSeats} onToggleSeat={onToggleSeat} />
        </div>

        <div className="actions">
          <button className="btnPrimary" onClick={onSubmit}>
            {editBookingId.trim() ? "Update Booking" : "Confirm Booking"}
          </button>

          <button
            className="btnSecondary"
            onClick={() => {
              setSelectedSeats([]);
              setError("");
            }}
          >
            Clear Selection
          </button>
        </div>
      </div>

      {confirmData && <ConfirmModal data={confirmData} onClose={() => setConfirmData(null)} />}
    </div>
  );
}
