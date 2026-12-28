import { Header } from "../../components/header";
import { useState } from "react";
import axios from "axios";
export function LoginSignup(){

    const [loginOption, setLoginOption] = useState(true);
    const [email,setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [feedback, setFeedback] = useState("");
    const [name, setName] = useState("");
    
    const handleLoginRequest = async (e) => {
        e.preventDefault();
        try{
            const response = await axios.post('http://localhost:8080/api/v1/auth/login',
                {
                    email: email,
                    password: password
                }
            );
            const {token, expiresIn} = response.data;
            localStorage.setItem("hotelBookingToken", token);
            localStorage.setItem("hotelBookingTokenExpiry", Date.now() + expiresIn);

        } catch (error){
            setFeedback(error.message);
        };
    };

    const handleSignupRequest = async (e) =>{
        e.preventDefault();
         try{
            const response = await axios.post('http://localhost:8080/api/v1/auth/register',
                {
                    name: name,
                    email: email,
                    password: password
                }
            );
            const {token, expiresIn} = response.data;
            localStorage.setItem("hotelBookingToken", token);
            localStorage.setItem("hotelBookingTokenExpiry", Date.now() + expiresIn);

        } catch (error){
            setFeedback(error.message);
        };
    };

    return(
        <>
            <Header/>
            {loginOption == true && (
                <>
                <form onSubmit={handleLoginRequest}>
                    <input type="email" 
                        value={email} 
                        placeholder="email"
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />

                    <input type="password"
                        value={password}
                        placeholder="password"
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                    
                    <button type="submit">Login</button>
                </form>
                </>
            )}

            {loginOption == false && (
                <>
                <form onSubmit={handleSignupRequest}>
                    <input value={name}
                        placeholder="name"
                        onChange={(e) => setName(e.target.value)}
                        required
                    />
                    <input type="email"
                        value={email}
                        placeholder="email"
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />
                    <input type="password"
                        value={password}
                        placeholder="password"
                        onChange={(e) => setPassword(e.target.value)}
                        required
                    />
                    <button type="submit">Sign up</button>

                </form>
                </>
            )}
            <button onClick={() => setLoginOption(!loginOption)}>
                {loginOption ? "Switch to Sign up" : "Switch to Login"}
            </button>
            {feedback}
        </>
    );
}