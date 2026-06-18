import axios from "axios";
import {config1} from "../config"

export const getBooks = async () => {
    const res = await axios.get(`${config1}/Book/getBooks2`)
    return res
}

export const getRemarksByID = async (bookId:number) => {
    const res = await axios.get(`${config1}/Comment/getCommentByBookId/${bookId}`)
    return res
}
export const getBook3 = async() =>{
const res = await axios.get(`${config1}/Book/getBooks3`)

return res
}
export const createBook = async(data:object)=>{
    try{
    const res = await axios.post(`${config1}/Book/CreateBook`,data)

    return res
}
    catch{
        alert("הוספת הספר נכשלה")
    }
    
}
export const getBooks4 = async() =>{
    const res = await axios.get(`${config1}/Book/getBooks4`)
    return res
}

    

