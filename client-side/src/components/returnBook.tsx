import { useContext, useEffect, useState} from 'react'
import {type Book } from '../model/book'
import {  getBooks4 } from '../server/book'
import {  returnB } from '../server/Lend'
import * as React from 'react';
import Tooltip from '@mui/material/Tooltip';
import Button from '@mui/material/Button'
import Box from '@mui/material/Box';
import { UserContext } from '../context/userContext';


export const ReturnBook = ()=>{
    const {user} = useContext(UserContext);
    const [loading, setLoading] = React.useState(false);
    const [books,setbooks] = useState<Book[]>([])
    useEffect (()=>{
        const myfunc = async()=>{
        setbooks((await getBooks4()).data)
          
        }
    myfunc()

    },[])
    const ReturnBooks = async(book:Book,id:number)=>{
    try{
      
        await returnB({book,user,returnDate:new Date()},id) 
   
       
    }
    catch{
         setLoading(!loading)
    
    }
    }


    return<>
     <Box  
      component="form"
      sx={{ '& .MuiTextField-root': { m: 1, width: '25ch', flexDirection:'column' ,flexWrap:'nowrap'} }}
      noValidate
      autoComplete="off">
    {books.map(x=>
        ( <Tooltip title="בחר אותי">
      <Button 
          sx={{ width: 200, minHeight: 37, margin:5, display:'inline-grid'}}
          size="small"
          onClick={()=>{ReturnBooks(x,x.id)}} 
          variant="outlined" >{x.title}
        </Button>
    </Tooltip>
        ))}
    </Box></>
}
export default ReturnBook



