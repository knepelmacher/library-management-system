
import {createBrowserRouter, Navigate} from "react-router-dom";
import App from './App';
import Login from './components/login'
import Lend from './components/lend'
import Show from './components/showBooks'
import  { ChooseList } from './components/ChooseBooks'
import FeadBack from "./components/FeadBack";
import Header from "./components/header";
import ReturnBook from "./components/returnBook";
import AddBook from "./components/addBook";
import UserProvider, { UserContext } from "./context/userContext";
import  { useContext, type ReactNode } from "react";
import SighUp from "./components/sighUp";
import Home from "./components/Home";

const RouteRoles = ({ roles, children }: { roles: boolean[], children: ReactNode }) => {
    
    const {user} = useContext(UserContext)
    if(!user){
        return<Navigate to =""/>
    }
    if(!roles.includes(user.status)){
        return<Navigate to =""/>
    }
    return <>{children}</>

}



const Routes =createBrowserRouter([{
        path: "",
        element: <UserProvider><App/></UserProvider>,
        children: [
        {
            path: "Login/",
            element: <Login />
        },
         {
            path: "Show/",
            element:<RouteRoles roles={[true,false]}><Show /></RouteRoles>
        },
        {
            path: "Lend/",
            element: <RouteRoles roles={[false]}><Lend /></RouteRoles>
        },
        {
            path: "SighUp/",
            element: <SighUp />
        },
        {
            path: "ChooseList/",
            element:  <RouteRoles roles={[false]}><ChooseList/></RouteRoles>
        },
        {
            path:"FeadBack/",
            element: <FeadBack/>
         },
            {
            path:"Header/",
            element: <Header/>,
         },
         
          {
            path:"ReturnBook/",
            element: <RouteRoles roles={[false]}> <ReturnBook/></RouteRoles>
         },
            {
            path:"AddBook/",
            element:  <RouteRoles roles={[true]}>  <AddBook/> </RouteRoles>
         }
        ,{ path: "*",
         element: <App></App>
         }
    ]


    
        
    }
      


])
export default Routes;



