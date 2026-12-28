import { Header } from "../../components/header";

import { useState, useEffect } from "react";
import axios from "axios";
import { BookingsGrid } from "./BookingsGrid";

export function ManageBooking(){
    const [userBookings, setUserBookings]= useState([]);

    useEffect(()=>{
        const loadBookings = async() => {
            const token = localStorage.getItem("hotelBookingToken");
            const response = await axios.get('http://localhost:8080/api/v1/booking/bookings',
            {
                headers: { Authorization: `Bearer ${token}`}
            }
            );
            setUserBookings(response.data);
        };

        loadBookings();
    },[]);
    


/*
    
    Displays the user's bookings in boxes with a button saying manage booking

    |
    \/

    After pressing manage booking, other bookings are hidden and booking opens up more. 

    |
    \/

    User is prompted with Cancel Booking, Change Dates

    |
    \/

    Request is made with changes sent to the backend

    |
    \/
    Changes are confirmed or an error will be thrown and will inform the user of the result. 


        
        
*/


    return(
        <>
            <Header/>
            <div>
                <BookingsGrid bookings={userBookings}/>
            </div>
        </>
        );
}