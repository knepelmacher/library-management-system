import type {JSX} from 'react/jsx-runtime'
export type Comment = {
    map(arg0:(y:any) => JSX.Element): unknown
    id: number,
    content:string,
    date: Date,
    user:String,
    book: String
}
