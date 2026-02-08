import React from "react";

export default function BookingTable({ bookings, onToggleBoarded }) {
  return (
    <div className="tableWrap">
      <table className="table">
        <thead>
          <tr>
            <th>Sequence Number</th>
            <th>Booking ID</th>
            <th>Seat(s) Selected</th>
            <th>Mobile</th>
            <th>Boarding</th>
          </tr>
        </thead>

        <tbody>
          {bookings.length === 0 ? (
            <tr>
              <td colSpan="5" className="emptyCell">
                No bookings found for selected date.
              </td>
            </tr>
          ) : (
            bookings.map((b) => (
              <tr key={b.bookingId}>
                <td>{b.sequenceNumber}</td>
                <td>{b.bookingId}</td>
                <td>{(b.seats || []).join(", ")}</td>
                <td>
                  <a className="phoneLink" href={`tel:${b.mobileNumber}`} title="Call passenger">
                    📞 {b.mobileNumber}
                  </a>
                </td>
                <td>
                  <button
                    className={b.boarded ? "btnDone" : "btnPrimary"}
                    onClick={() => onToggleBoarded(b.bookingId, !b.boarded)}
                  >
                    {b.boarded ? "Boarded ✅" : "Mark Boarded"}
                  </button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}
