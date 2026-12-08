import './App.css'
import { Routes, Route } from 'react-router'
import { Booking } from './pages/Booking'
import { Home } from './pages/Home';
import { LoginSignup } from './pages/LoginSignup';
import { ManageBooking } from './pages/ManageBooking';

function App() {
  return (
    <>
    <Routes>
      <Route path='/' element={<Home/>}/>
      <Route path='book' element={<Booking/>}/>
      <Route path='login' element={<LoginSignup/>}/>
      <Route path='manage' element={<ManageBooking/>} />
    </Routes>
      
    </>
  );
}

export default App
