import { useState } from "react";
import reactLogo from "./assets/react.svg";
import "./App.css";
import Message from "./Message";
import ListGroup from "./components/ListGroup";
import Alert from "./components/Alert";
import Button from "./components/Button";
import CurrentWeather from "./components/CurrentWeather";

const handleSelectItem = (item: string) => {
  console.log(item);
};

function App() {
  const [alertVisible, setAlertVisibility] = useState(false);
  // return <div><Message/></div>
  const items = ["NY", "NJ", "PA"];
  return (
    <div>
      <h1>Current Weather Display for Given Latitude and Longitude</h1>
      <CurrentWeather />
    </div>
  );
}
export default App;
