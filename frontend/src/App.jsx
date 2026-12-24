import { Routes, Route } from "react-router-dom";
import Layout from "./components/Layout";
import Home from "./pages/Home";
import Overview from "./pages/Overview";
import HistoricalData from "./pages/HistoricalData";
import Indicators from "./pages/Indicators";
import News from "./pages/News";
import AIAnalysis from "./pages/AIAnalysis";
import './App.css'



function App() {
 

  return (
    <>
    <Routes>
        <Route element={<Layout />}>
        <Route path="/" element={<Home />} />
        <Route path="/overview" element={<Overview />} />
        <Route path="/historical" element={<HistoricalData />} />
        <Route path="/indicators" element={<Indicators />} />
        <Route path="/news" element={<News />} />
        <Route path="Analysis" element={<AIAnalysis/>} />
      </Route>
    </Routes>
        
    </>
  )
}

export default App
