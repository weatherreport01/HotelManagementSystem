import { Header } from "../../components/header";
import axios from "axios";
import { useState } from "react";

export function Booking(){

    const [roomType, setRoomType] = useState(true);
    const [fromDate, setFromDate] = useState("");
    const [toDate,setToDate] = useState("");
    const [feedback, setFeedback] = useState("");

    const sendBookingRequest = async ()=>{
        const token = localStorage.getItem("hotelBookingToken");
        try {
            await axios.post('http://localhost:8080/api/v1/booking/create',
                {
                    
                    toDate: toDate,
                    fromDate: fromDate,
                    roomType: roomType,
                }, 
                {
                    headers: { Authorization: `Bearer ${token}`}
                }
            );
            setFeedback("Booking Confirmed!"); // maybe provide a summary of the booking instead of this
        } catch(error) {
            setFeedback("Error: "+ error.message);
        };
    };
/*
Prompt user with drop down boxes
|
\/

After selecting manage booking, it will search to see availablity. < -- still haven't implemented this. Need an endpoint that will return a status code

|
\/

If User is not signed in, they are redirected to login page < -- still havent implemented this redirect yet. we just assume the user is logged in

|
\/

Request is sent to the backend 

|
\/
Booking is confirmed or failed and will inform the user of the result.
*/


    return(
        <>
            <Header/>
            <div>
                <form onSubmit={sendBookingRequest}>
                <select onChange={(e) => setRoomType(e.target.value)}>
                    <option value="SINGLE_ROOM">Single Room</option>
                    <option value="DOUBLE_ROOM">Double Room</option>
                    <option value="FAMILY_ROOM">Family Room</option>
                </select>
                <label>
                    From:
                    <input type="date"
                        value={fromDate}
                        onChange={(e) => setFromDate(e.target.value)}
                        max={toDate}
                    />
                </label>

                <label>
                    To:
                    <input type="date" 
                    value={toDate} 
                    onChange={(e) => setToDate(e.target.value)}
                    min={fromDate}
                />
                </label>
                <button type="submit">Confirm Booking</button>
                </form>
                {feedback}
            </div>
            
        </>
    );
}