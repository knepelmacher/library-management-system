import { useEffect, useState } from 'react'
import {type Book } from '../model/book'
import {type Comment } from '../model/Comment'
import {getBooks, getRemarksByID} from '../server/book'
import { styled } from '@mui/material/styles';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import Accordion from '@mui/material/Accordion';
import AccordionDetails from '@mui/material/AccordionDetails';
import AccordionSummary from '@mui/material/AccordionSummary';
import Box from '@mui/material/Box';
import Paper from '@mui/material/Paper';



const StyledAccordion = styled(Accordion)(({ theme }) => ({
  backgroundColor: '#fff',
  color: (theme.vars || theme).palette.text.secondary,
  ...theme.applyStyles('dark', {
    backgroundColor: '#1A2027',
  }),
}));

const Show = () => {
    const [book, setBooks] = useState<Book[]>([])
    const [Remark, setRemark] = useState<Comment[]>([])


    useEffect(() => {


        const myFunc = async () => {
            try{
            const res = await getBooks()
            setBooks(res.data)}
            catch{
                
            }
          
        }
    myFunc()

    },[])

    const getRemarks = async (id: number) => {
        
        const res =(await getRemarksByID(id)).data
        setRemark(res)
    }
    return <>
    <Box  
      component="form"
      sx={{ '& .MuiTextField-root': { m: 1, width: '25ch', flexDirection:'column' ,flexWrap:'nowrap'} }}
      noValidate
      autoComplete="off">

    {book.map(x => <> <Box sx={{ width: 200, minHeight: 37, margin:5, display:'inline-grid'}}>
          <Paper>
            <StyledAccordion>
              <AccordionSummary sx={{backgroundImage:`url(${x.image})`,backgroundRepeat:'no-repeat',backgroundSize:200,
               height:200}} expandIcon={<ExpandMoreIcon onClick={() => getRemarks(x.id)} sx={{color:'gold'}}/>}>
              </AccordionSummary>
              <AccordionDetails >  
    {Remark?.map(x =><p>{x.content}*</p>)}<p>מחבר:{x.author}</p></AccordionDetails>
            </StyledAccordion>
          </Paper>
    </Box>

    </>)}</Box>


</>
}
export default Show