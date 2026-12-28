import { BookingInfo } from "./BookingInfo";

export function BookingsGrid({bookings}){


    return(
        <div className="booking-grid-container">
            {bookings.map((booking) => {
                return(
                    <BookingInfo key={booking.bookingId} booking={booking}/>
                )
            })}
        </div>
    ); 
}