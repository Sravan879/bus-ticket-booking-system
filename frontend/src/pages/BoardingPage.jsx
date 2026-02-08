import React, { useEffect, useState } from "react";
import { getBoardingSequence, markBoarded } from "../api/api";
import BookingTable from "../components/BookingTable";

export default function BoardingPage() {
  const [travelDate, setTravelDate] = useState("");
  const [sequence, setSequence] = useState(null);
  const [error, setError] = useState("");

  const load = async () => {
    setError("");
    setSequence(null);

    if (!travelDate) return;

    try {
      const seq = await getBoardingSequence(travelDate);
      setSequence(seq);
    } catch (e) {
      setError(e.message);
    }
  };

  useEffect(() => {
    load();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [travelDate]);

  const onToggleBoarded = async (bookingId, value) => {
    setError("");
    try {
      await markBoarded(bookingId, value);
      await load();
    } catch (e) {
      setError(e.message);
    }
  };

  return (
    <div className="page">
      <h2>Screen 2: Booking List & Boarding Tracking</h2>

      <div className="card">
        <div className="formRow">
          <div className="field">
            <label>Travel Date</label>
            <input type="date" value={travelDate} onChange={(e) => setTravelDate(e.target.value)} />
          </div>
        </div>

        {error && <div className="errorBox">{error}</div>}

        {sequence && (
          <div className="infoBox">
            <div>
              <strong>Optimal Boarding Total Time:</strong> {sequence.totalTimeSeconds} seconds
            </div>
            <div className="muted">
              Boarding sequence is computed Booking ID–wise to minimize total time.
            </div>
          </div>
        )}

        <BookingTable bookings={sequence?.optimalSequence || []} onToggleBoarded={onToggleBoarded} />
      </div>
    </div>
  );
}
