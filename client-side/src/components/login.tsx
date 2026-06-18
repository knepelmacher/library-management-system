import Button from '@mui/material/Button';
import SendIcon from '@mui/icons-material/Send';
import { useForm} from 'react-hook-form'
import { useContext} from 'react'
import { UserContext } from '../context/userContext'
import {useNavigate } from 'react-router-dom'
import { getUserByPasswordAndUserName } from '../server/User';
import OutlinedInput from '@mui/material/OutlinedInput';
import InputLabel from '@mui/material/InputLabel';
import Typography from '@mui/material/Typography';
import Box from '@mui/material/Box';
import Alert from '@mui/material/Alert';
import Show from './showBooks';

interface FormValue{
   userName:string,
   password:string
}
const Login:React.FC =()=>{
   const Navigat = useNavigate()
   const {setUser,user} = useContext(UserContext);
   const {register, handleSubmit} = useForm<FormValue>()
   const onSubmit = async (data:FormValue) =>{
    try{
         const res = await getUserByPasswordAndUserName(data)
         setUser(res?.data)
         Navigat(-1 )
         

       }
         
  catch{
    alert("השם או הסיסמא שגויים")
  }
   }
   return ( 

    <form onSubmit = {handleSubmit(onSubmit)}>
      <Box  component="form"
      sx={{ '& > :not(style)': { m: 0, width: '60ch' ,textAlign:'center', marginLeft:100, marginTop:10} }}
      noValidate
      autoComplete="off">
   <InputLabel htmlFor="component-outlined">הכנס שם
   <OutlinedInput type='string' {...register("userName",{required:"enter name"})}
    sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}}></OutlinedInput></InputLabel >
   <InputLabel htmlFor="component-outlined">הכנס סיסמא
   <OutlinedInput type='password' {...register("password",{required:"enter password"})} 
   sx={{my: 2, color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}}></OutlinedInput></InputLabel > </Box>
    
      <Button type='submit' sx={{backgroundColor:'blue', marginLeft:130}} variant="contained" endIcon={<SendIcon />}  >
        כניסה
      </Button>
  
    {!user&&<Box><Typography variant="h6" gutterBottom sx={{ marginLeft:130, display:'inline',color: 'blue'}}>
       ?משתמש חדש 
      </Typography>
             <Button 
                key= "רישום"
                onClick={()=>{Navigat('/sighUp')}}
                 sx={{backgroundColor:'blue', marginLeft:130}} variant="contained" endIcon={<SendIcon />}
              >
               רישום
              </Button></Box>}
    </form>
      )
   }
export default Login
