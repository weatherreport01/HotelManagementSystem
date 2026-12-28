import axios from "axios";

export function BookingInfo({booking}){

    const cancelBooking = async () => {
        await axios.delete(`http://localhost:8080/api/v1/booking/${booking.bookingId}/cancel`)
    };


    return(
        <div className="booking-details-container">
            {booking.roomNumber}
            <div className="booking-dates-container">
                {booking.fromDate}
                {booking.toDate}
            </div>
            {booking.numberOfPeople}
            {booking.notes}
            {booking.totalToPay}

            <div className="booking-button-container">
                <button onClick={cancelBooking}>
                    Cancel Booking
                </button>
            </div>
        </div>
    );
}