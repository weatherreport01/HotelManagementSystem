import { Link } from "react-router";
import './header.css';
export function Header(){

    const handleLogout = ()=>{
        localStorage.clear()
    }


    return(
        <div className="header">
            <div className="left-section">
                <Link to="/" className="header-link">
                    Home
                </Link>
            </div>

            <div className="middle-section">
                <Link to="book" className="header-link">
                    Booking
                </Link>

                <Link to="manage" className="header-link">
                    Manage Bookings
                </Link>
                
            </div>

            <div className="right-section">
                <Link to="login" className="header-link">
                    Login/Signup
                </Link>
                
                <button onClick={() => handleLogout}>Logout</button>
            </div>
        </div>
    );
}