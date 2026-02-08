import React from "react";
import "../styles/seat.css";

function seatCodeFromIndex(i) {
  return `A${i}`;
}

export default function SeatLayout({ bookedSeats, selectedSeats, onToggleSeat }) {
  const rows = 15;
  const seatsPerRow = 4;

  const renderSeat = (code) => {
    const isBooked = bookedSeats.has(code);
    const isSelected = selectedSeats.includes(code);

    let cls = "seat";
    if (isBooked) cls += " booked";
    else if (isSelected) cls += " selected";

    return (
      <button
        key={code}
        className={cls}
        onClick={() => onToggleSeat(code)}
        disabled={isBooked}
        type="button"
        title={isBooked ? "Booked" : "Available"}
      >
        {code}
      </button>
    );
  };

  const seatRows = [];
  let idx = 1;

  for (let r = 1; r <= rows; r++) {
    const rowSeats = [];
    for (let c = 1; c <= seatsPerRow; c++) {
      rowSeats.push(seatCodeFromIndex(idx++));
    }

    seatRows.push(
      <div className="seatRow" key={`row-${r}`}>
        <div className="seatBlock">
          {renderSeat(rowSeats[0])}
          {renderSeat(rowSeats[1])}
        </div>

        <div className="aisle">AISLE</div>

        <div className="seatBlock">
          {renderSeat(rowSeats[2])}
          {renderSeat(rowSeats[3])}
        </div>
      </div>
    );
  }

  return (
    <div className="busWrap">
      <div className="frontGate">Front Gate</div>
      <div className="seatGrid">{seatRows}</div>
      <div className="backNote">Back of Bus</div>
    </div>
  );
}
