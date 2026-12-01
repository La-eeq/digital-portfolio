const API='/api';
export const getToken=()=>localStorage.getItem('studyflow_token');
async function request(path,options={}) {
 const token=getToken();
 const response=await fetch(API+path,{...options,headers:{'Content-Type':'application/json',...(token?{Authorization:'Bearer '+token}:{}),...options.headers}});
 if(response.status===204)return null;
 const body=await response.json().catch(()=>({}));
 if(!response.ok)throw new Error(body.message||body.error||'Request failed');
 return body;
}
export const authApi={
 login:data=>request('/auth/login',{method:'POST',body:JSON.stringify(data)}),
 register:data=>request('/auth/register',{method:'POST',body:JSON.stringify(data)})
};
export const taskApi={
 list:()=>request('/tasks'),
 create:data=>request('/tasks',{method:'POST',body:JSON.stringify(data)}),
 update:(id,data)=>request('/tasks/'+id,{method:'PUT',body:JSON.stringify(data)}),
 remove:id=>request('/tasks/'+id,{method:'DELETE'})
};