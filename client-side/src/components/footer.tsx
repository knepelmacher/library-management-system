import { Link } from "react-router-dom"
import { UserContext } from "../context/userContext";
import { useContext } from "react";

const Footer =()=>{
     const {setUser,user} = useContext(UserContext);
    return<>
    {(!user?.status)&&<Link to={'FeadBack'}>למתן משוב📝</Link>}
    
    {(user?.status)&&<Link to={'FeadBack'}> למשוב💕</Link>}
    <p>📖📖📖📖📖📖📖📖📖📖📖📖📖📖📖📖📖📖📖</p>
    </>
}
export default Footer