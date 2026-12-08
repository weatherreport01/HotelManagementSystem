import { Header } from "../components/header";

import { useState, useEffect } from "react";
import axios from "axios";

export function ManageBooking(){
    const [userBookings, setUserBookings]= useState([]);

    const loadBookings = async() => {
        const response = await axios.get('http://localhost:8080/api/v1/booking/bookings',
            // add auth part here
        )
    }


/*
    
    Displays the user's bookings in boxes with a button saying manage booking

    |
    \/

    After pressing manage booking, other bookings are hidden and booking opens up more. 

    |
    \/

    User is prompted with Cancel Booking, Change Dates, Change room type.

    |
    \/

    Request is made with changes sent to the backend

    |
    \/
    Change is confirmed or failed and will inform the user of the result. 


        
        
*/


    return(
        <>
            <Header/>
        </>
        );
}