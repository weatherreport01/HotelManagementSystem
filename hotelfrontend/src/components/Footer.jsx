import { Link } from "react-router";
import './footer.css';
export function Footer(){





    return(
        <div className="footer">
            <div className="mid-section">
                <Link to="booking" className="footer-link">Booking</Link>
                <Link to="login" className="footer-link">Login</Link>
            </div>
        </div>
    );
}