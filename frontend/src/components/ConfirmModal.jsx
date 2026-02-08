import React from "react";

export default function ConfirmModal({ data, onClose }) {
  return (
    <div className="modalOverlay" role="dialog" aria-modal="true">
      <div className="modalCard">
        <div className="modalTitle">Booking Confirmed</div>

        <div className="modalBody">
          <div>
            <strong>Booking ID:</strong> {data.bookingId}
          </div>
          <div>
            <strong>Travel Date:</strong> {data.travelDate}
          </div>
          <div>
            <strong>Mobile Number:</strong> {data.mobileNumber}
          </div>
          <div>
            <strong>Selected Seats:</strong> {data.selectedSeats?.join(", ")}
          </div>
        </div>

        <div className="modalActions">
          <button className="btnPrimary" onClick={onClose}>
            Close
          </button>
        </div>
      </div>
    </div>
  );
}
