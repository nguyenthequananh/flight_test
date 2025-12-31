import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import FlightList from "./FlightList.jsx";

createRoot(document.getElementById('root')).render(
  <StrictMode>
    <FlightList />
  </StrictMode>,
)
