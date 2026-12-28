import { Link } from "react-router";
import { Header } from "../../components/header";


export function Home(){


    return (
        <>
            <Header/>
            <div className="homepage-welcome-message">
                <h2>Welcome to ___ hotel!</h2>
            </div>

            <div className="homepage-booking-section">
                <h2>Book your stay</h2>
                <div className="option-grid">

                    <article className="option-box">
                        <img></img>
                        <h3>Single Room</h3>
                        <p className="room-price">__ per night</p>
                        <p className="room-description">Small room with a single bed</p>
                    </article>
                    
                    <article className="option-box">
                        <img></img>
                        <h3>Double Room</h3>
                        <p className="room-price">__ per night</p>
                        <p className="room-description">Double Room with a double bed</p>
                    </article>

                    <article className="option-box">
                        <img></img>
                        <h3>Family Room</h3>
                        <p className="room-price">__ per night</p>
                        <p className="room-description">Family Room with a double and single bed</p>
                    </article>
                   

                </div>
                <Link className="booking-link-button" to={"booking"}>Book here</Link>
            </div>
        </>
    );
}