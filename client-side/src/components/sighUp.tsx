import{ createUser} from '../server/User'
import {useForm} from 'react-hook-form'
import { yupResolver } from '@hookform/resolvers/yup'
import * as yup from 'yup'
import { useContext} from 'react'
import { UserContext } from '../context/userContext'
import Box from '@mui/material/Box'
import InputLabel from '@mui/material/InputLabel'
import OutlinedInput from '@mui/material/OutlinedInput'
import Button from '@mui/material/Button'
import SendIcon from '@mui/icons-material/Send';
import FormControl from '@mui/material/FormControl'
import { useNavigate } from 'react-router-dom'

const schema = yup.object({
    userName: yup.string().matches(/[a-z]/).required(),
    password: yup.string().length(8).matches(/[0-9]/).required(),
    tz: yup.string().length(9).matches(/[0-9]/).required(),
    firstName: yup.string().matches(/[a-z]/).required(),
    lastName: yup.string().matches(/[a-z]/).required(),
    phoneNumber: yup.string().matches(/[0-9]/).required(),
    mail: yup.string().email().required(),
 
    
}).required()
const SighUp:React.FC= ()=>{
   const Navigat = useNavigate()
   const {setUser} = useContext(UserContext);
   const {register, handleSubmit, formState:{errors}} = useForm({
        resolver: yupResolver(schema)})
   const onSubmit = async (data:Object) =>{
      const res =await createUser(data)
      setUser(res.data)
      Navigat(-1)
      
   }

    return (<>
   
   <form onSubmit = {handleSubmit(onSubmit)}>
       <Box  component="form"
      sx={{ '& > :not(style)': { m: 1, width: '40ch' ,textAlign:'center', marginLeft:100
      
          }}}
      noValidate
      autoComplete="off">
         


  <FormControl> <InputLabel htmlFor="component-outlined"> שם משתמש</InputLabel >
   <OutlinedInput type='string' {...register("userName",{required:"הכנס שם משתמש"})} id="component-outlined"
      sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="שם משתמש"></OutlinedInput>
      <p>{errors.userName?.message}</p>     </FormControl>
    
   <FormControl> <InputLabel htmlFor="component-outlined"> סיסמא</InputLabel >
      <OutlinedInput  type='password' {...register("password",{required:"הכנס סיסמא"})} id="component-outlined"
       sx={{ color: 'blue', display: 'block'  , fontSize: '1vh' ,displayPrint:'block'}} label="סיסמא"></OutlinedInput>
       <p>{errors.password?.message}</p>    </FormControl>

   <FormControl> <InputLabel htmlFor="component-outlined">  מספר תעודת זהות </InputLabel >
     <OutlinedInput type='string' {...register("tz",{required:"הכנס מספר זהות"})} id="component-outlined"
      sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="מספר תעו זהות"></OutlinedInput>
      <p>{errors.tz?.message}</p>    </FormControl>
   
   <FormControl> <InputLabel htmlFor="component-outlined"> שם פרטי</InputLabel >
        <OutlinedInput type='string' {...register("firstName",{required:"הכנס שם פרטי"})} id="component-outlined"
        sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="שם פרטי"></OutlinedInput>
        <p>{errors.firstName?.message}</p>    </FormControl>
   
  <FormControl>  <InputLabel htmlFor="component-outlined"> שם משפחה</InputLabel >
      <OutlinedInput  type='string' {...register("lastName",{required:"הכנס שם משפחה"})} id="component-outlined"
      sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="שם משפחה"></OutlinedInput>
      <p>{errors.lastName?.message}</p>    </FormControl>

  <FormControl> <InputLabel htmlFor="component-outlined"> טלפון</InputLabel >
     <OutlinedInput type='string' {...register("phoneNumber",{required:"הכנס מספר טלפון"})} id="component-outlined"
     sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="מספר טלפון"></OutlinedInput>
     <p>{errors.phoneNumber?.message}</p>    </FormControl>

     
  <FormControl> <InputLabel htmlFor="component-outlined"> מייל</InputLabel >
     <OutlinedInput type='email' {...register("mail",{required:"הכנס כתובת מייל"})} id="component-outlined"
     sx={{ color: 'blue', display: 'block'  , fontSize: '2vh' ,displayPrint:'block'}} label="מייל"></OutlinedInput>
     <p>{errors.mail?.message}</p>    </FormControl>
   </Box>  
<Button key= "התחבר" type="submit"
                 sx={{backgroundColor:'blue', marginLeft:110}} variant="contained" endIcon={<SendIcon />}> התחבר
</Button>
   
   </form></>
)
}

export default SighUp