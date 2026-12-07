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
            const response = await axios.post('http://localhost:8080/api/v1/booking/create',
                {
                    
                    toDate: toDate,
                    fromDate: fromDate,
                    roomType: roomType,
                }, 
                {
                    headers: { Authorization: `Bearer ${token}`}
                }
            );
            setFeedback("Booking Confirmed!");
        } catch(error) {
            setFeedback("Error: "+ error.message);
        };
    };
/*
Prompt user with drop down boxes
|
\/

After selecting manage booking, it will search to see availablity. 

|
\/

User is prompted to sign in.

|
\/

Request is sent to the backend

|
\/
Booking is confirmed or failed and will inform the user of the result.
*/


    return(
        <>

            <div>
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
            </div>
            {roomType != null && fromDate !=null && toDate !=null && (
                <>
                    <button onClick={sendBookingRequest}>Confirm Booking</button>
                    {feedback}
                </>
            )}
        
        </>
    );
}