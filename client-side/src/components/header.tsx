import { useContext } from 'react';
import { UserContext } from '../context/userContext';
import AppBar from '@mui/material/AppBar';
import Box from '@mui/material/Box';
import Toolbar from '@mui/material/Toolbar';
import Container from '@mui/material/Container';
import Button from '@mui/material/Button';
import {  useNavigate } from 'react-router-dom';
import Home from './Home';

const Header = ()=>{
   const {user} = useContext(UserContext);
   const Navigat = useNavigate()
   const nav=useNavigate()
   
   return ( 
    <>

   <AppBar position="static" sx={{backgroundColor:'white'}}>
      <Container maxWidth="xl"  >
        <Toolbar disableGutters >
          <Box sx={{ flexGrow: 1, display: { xs: 'none', md: 'flex' } ,textAlign :'center' }}>
            
              {user&&<Button
                key= "כל הספרים"
                onClick={()=>{Navigat('/Show')}}
                sx={{ my: 2, color: 'red', display: 'block' , fontSize: '2vh'}}
              >
               כל הספרים
              </Button>}
               {user&&!user.status&&<Button
                key=   "הסטורית השאלות שלי"
                onClick={()=>{Navigat('/Lend')}}
                sx={{ my: 2, color: 'blueviolet', display: 'block'  , fontSize: '2vh' }}
              >
                הסטורית השאלות שלי
              </Button>}
               {!user&&<Button
                key= "כניסה"
                onClick={()=>{Navigat('/Login')}}
                sx={{ my: 2, color: 'orange', display: 'block'  , fontSize: '2vh'}}
              >  כניסה   
              </Button>}
               {user&&!user.status&&<Button
                key= "השאלת ספר"
                onClick={()=>{Navigat('/ChooseList')}}
                sx={{ my: 2, color: 'green', display: 'block'  , fontSize: '2vh'}}
              >
                השאלת ספר
              </Button>}
             
               {user&&user.status&&<Button
                key= "החזרת ספר"
                onClick={()=>{Navigat('/ReturnBook')}}
                sx={{ my: 2, color: 'gray', display: 'block'  , fontSize: '2vh'}}
              >
              החזרת ספר
              </Button>}
                 {user&&user.status&&  <Button
                key= "הוספת ספר"
                onClick={()=>{Navigat('/AddBook')}}
                sx={{ my: 2, color: 'brown', display: 'block'  , fontSize: '2vh'}}
              >
             הוספת ספר
              </Button>}
          </Box>
        </Toolbar>
      </Container>
    </AppBar>
      </>
   ) 

    
}
export default Header