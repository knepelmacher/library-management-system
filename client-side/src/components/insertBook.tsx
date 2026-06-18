import { yupResolver } from '@hookform/resolvers/yup'
import type React from 'react'
import { useForm } from 'react-hook-form'
import * as yup from 'yup'
import { createBook } from '../server/book'



const InsertBook:React.FC = ()=>{
const schema = yup.object({
    title : yup.string().required(),
    summary : yup.string().required(),
    author: yup.string().required(),
    image: yup.string().required(),
    pageCount : yup.number().required()
})
   const {register, handleSubmit, formState:{errors}} = useForm({
        resolver: yupResolver(schema)})
   const onSubmit = async (data:Object) =>{
    
     
      const res =await createBook(data)
       console.log(res?.data)
      alert(`  הספר ${res?.data?.title} נוסף בהצלחה`)//category?

   }
return(<>
   
   <form onSubmit = {handleSubmit(onSubmit)}>
        <label>title</label><input type='string' {...register("title",{required:"enter title"})}
    placeholder='title'/>
    <p>{errors.title?.message}</p>
     <label>summary</label><input type='string' {...register("summary",{required:"enter summary"})}
    placeholder='summary'/>
    <p>{errors.summary?.message}</p>
   <label>author</label><input type='string' {...register("author",{required:"enter author"})}
    placeholder='author'/>
      <p>{errors.author?.message}</p>
       <label>image</label><input type='string' {...register("image",{required:"enter image"})}
    placeholder='image'/>
      <p>{errors.image?.message}</p>
       <label>pageCount</label><input type='number' {...register("pageCount",{required:"enter pageCount"})}
    placeholder='author'/>
      <p>{errors.pageCount?.message}</p>
   <button type="submit">הוסף</button>
   </form>
</>)
}
export default InsertBook