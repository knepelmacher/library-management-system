import axios from "axios";
import {config1 } from "../config"


export const getUser = async(id:number)=>{
    const res = await axios.get(`${config1}/Users/getUsersById2/${id}`)
     console.log(res.data)
    return res
}
export const createUser = async(data:object)=>{
    const res = await axios.post(`${config1}/Users/CreateUsers`,data)
    return res
}
export const getUserByPasswordAndUserName = async(data:Object)=>{
    
    const res = await axios.post(`${config1}/Users/getUserByPasswordAndUserName`,data)
    return res
}