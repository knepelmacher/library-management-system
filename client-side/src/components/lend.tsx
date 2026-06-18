import {useEffect, useState} from 'react'
import { type Lend } from '../model/Lend'
import { UserContext } from '../context/userContext'
import { useContext} from 'react'
import { getLendByUserId } from '../server/Lend'
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import Paper from '@mui/material/Paper';




const Lend = ()=>{
   
      const [books, setbooks]= useState<Lend[]>([])
      const {user} = useContext(UserContext);
      useEffect(()=>{
         const myFunc = async(id:number) =>{
         setbooks((await getLendByUserId(id)).data)
        
         }
         myFunc(user?.id||0) 
      },[]
   )
     
      return ( 
         
    <>
    <TableContainer component={Paper} sx={{m:0}}>
      <Table sx={{ minWidth: 500 }} aria-label="simple table">
        <TableHead>
          <TableRow>
            <TableCell align="right"  sx={{fontSize:20, color:'blue'}}>תאריך החזרה</TableCell>
             <TableCell align="right" sx={{fontSize:20, color:'blue'}}>תאריך השאלה</TableCell>
             <TableCell align="right" sx={{fontSize:20, color:'blue'}}>שם הספר</TableCell>
          </TableRow>
        </TableHead>
        <TableBody>
          {books?.map((x) => (
            <TableRow
              key={x.title}
              sx={{ '&:last-child td, &:last-child th': { border: 0 } }}
            >
            <TableCell align="right" sx={{fontSize:15, color:'blue'}}>{String(x.returnDate)}</TableCell>
             <TableCell align="right" sx={{fontSize:15, color:'blue'}}>{String(x.lendingDate)}</TableCell>
              <TableCell  sx={{fontSize:20, color:'blue'}}  align="right">
               {x.title}
              </TableCell>
             
     
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </TableContainer>
      </>
   ) 

    
}
export default Lend