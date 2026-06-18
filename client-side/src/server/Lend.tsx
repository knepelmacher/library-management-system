import axios from "axios";
import {config1} from "../config"


export const CreateLend = async  (lend:Object)=>{
const res = await axios.post(`${config1}/Lend/CreateLend`,lend)
return res
}

export const getLendByUserId = async (id:number)=>{
const res = await axios.get(`${config1}/Lend/getLendByUserId/${id}`)
return res 
}

export const returnB = async (data:Object,id:number) =>{
  
const res = await axios.put(`${config1}/Lend/updateLend/${id}`,data)
return res
}