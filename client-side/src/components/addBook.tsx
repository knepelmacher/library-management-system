
import {useForm} from 'react-hook-form'
import { yupResolver } from '@hookform/resolvers/yup'
import * as yup from 'yup'
import { createBook } from '../server/book'
import InputLabel from '@mui/material/InputLabel';
import OutlinedInput from '@mui/material/OutlinedInput';
import FormControl from '@mui/material/FormControl'
import Stack from '@mui/material/Stack'
import SendIcon from '@mui/icons-material/Send';
import Button from '@mui/material/Button'
import Box from '@mui/material/Box';

const schema = yup.object({
    title: yup.string().required(),
    summary: yup.string().required(),
    author: yup.string().required(),
    image: yup.string().required(),
    pageCount: yup.number().required(),
}
)

export const AddBook:React.FC = ()=>{
    const {register, handleSubmit, formState:{errors}} = useForm({
            resolver: yupResolver(schema)})
    const onSubmit = async(data:Object) =>{
      await createBook(data)
   } 
    
return(<>
 <form onSubmit = {handleSubmit(onSubmit)}>
  <Box sx={{margin:10}}>
      <FormControl sx={{margin:3}}>
        <InputLabel htmlFor="component-outlined">title</InputLabel>
        <OutlinedInput
          id="component-outlined"
          label="title"
           {...register("title",{required:"enter title"})}
        />
         <p>{errors.title?.message}</p>
      </FormControl>
     <FormControl sx={{margin:3}}>
        <InputLabel htmlFor="component-outlined">summary</InputLabel>
        <OutlinedInput
          id="component-outlined"
          label="summary"
           {...register("summary",{required:"enter summary"})}
        /> <p>{errors.summary?.message}</p>
      </FormControl>

     <FormControl sx={{margin:3}}>
        <InputLabel htmlFor="component-outlined">author</InputLabel>
        <OutlinedInput
          id="component-outlined"
          label="author"
           {...register("author",{required:"enter author"})}
        /><p>{errors.author?.message}</p>
      </FormControl>
     <FormControl sx={{margin:3}}>
        <InputLabel htmlFor="component-outlined">image</InputLabel>
        <OutlinedInput
          id="component-outlined"
          label="image"
           {...register("image",{required:"enter image"})}
        /> <p>{errors.image?.message}</p>
      </FormControl>
   
     <FormControl sx={{margin:3}}>
        <InputLabel htmlFor="component-outlined">pageCount</InputLabel>
        <OutlinedInput
          id="component-outlined"
          label="pageCount"
           {...register("pageCount",{required:"enter pageCount"})}
        />
    <p>{errors.pageCount?.message}</p>
      </FormControl>
  
   
       <Stack direction="row" spacing={2} sx={{marginLeft:70}}>
      <Button type='submit' variant="contained" endIcon={<SendIcon />}  >
הוספה
      </Button>
    </Stack>
    </Box>
</form>

</>)
}
export default AddBook