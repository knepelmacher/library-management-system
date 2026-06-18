import { Outlet } from "react-router-dom"
import Header from "./components/header"
import Home from "./components/Home"




const App = () => {

  return (
    <>
< Header/>

   <Outlet/>
    </>
  )
}

export default App
