import { useEffect, useState} from 'react'
import {type Book } from '../model/book'
import { getBook3 } from '../server/book'
import { useContext} from 'react'
import { UserContext } from '../context/userContext'
import { CreateLend } from '../server/Lend'
import Tooltip from '@mui/material/Tooltip';
import Button from '@mui/material/Button'
import type { User } from '../model/user'
import Box from '@mui/material/Box'


export const ChooseList = ()=>{
    const [books,setbooks] = useState<Book[]>([])
    const {user} = useContext(UserContext);
    useEffect (()=>{
        const myfunc = async()=>{
        setbooks((await getBook3 ()).data)
          
        }
    myfunc()

    },[])
    const CreateLendOn = async(book:Book, user:User| null)=>{
    try{  
        await CreateLend({book ,user,lendingDate:new Date()})  
    }
    catch{
    }
    }
    return<>
     <Box  
      component="form"
      sx={{ '& .MuiTextField-root': { m: 1, width: '25ch', flexDirection:'column' ,flexWrap:'nowrap'} }}
      noValidate
      autoComplete="off"></Box>
    {books.map(x=>
        ( <Tooltip title="בחר אותי">
      <Button 
          sx={{ width: 200, height:200, margin:5, display:'inline-grid',
          backgroundImage:`url(${x.image})`,backgroundRepeat:'no-repeat',backgroundSize:200}}
          onClick={()=>{CreateLendOn(x,user)}} 
        
          variant="outlined" >
        </Button>
    </Tooltip>
        ))}
    </>
}
export default ChooseList


