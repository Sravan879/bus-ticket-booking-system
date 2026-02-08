const BASE_URL = "http://localhost:8080/api";

async function parseError(res) {
  const data = await res.json().catch(() => ({}));
  return data.message || "Request failed";
}

export async function createBooking(payload) {
  const res = await fetch(`${BASE_URL}/bookings`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });
  if (!res.ok) throw new Error(await parseError(res));
  return res.json();
}

export async function updateBooking(bookingId, payload) {
  const res = await fetch(`${BASE_URL}/bookings/${bookingId}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(payload),
  });
  if (!res.ok) throw new Error(await parseError(res));
  return res.json();
}

export async function getBookings(date) {
  const res = await fetch(`${BASE_URL}/bookings?date=${date}`);
  if (!res.ok) throw new Error(await parseError(res));
  return res.json();
}

export async function markBoarded(bookingId, value) {
  const res = await fetch(`${BASE_URL}/bookings/${bookingId}/board?value=${value}`, {
    method: "POST",
  });
  if (!res.ok) throw new Error(await parseError(res));
}

export async function getBoardingSequence(date) {
  const res = await fetch(`${BASE_URL}/boarding-sequence?date=${date}`);
  if (!res.ok) throw new Error(await parseError(res));
  return res.json();
}
