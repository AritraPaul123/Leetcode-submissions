/**
 * @param {string} path
 * @return {string}
 */

let isEmpty=(data)=>{
    return data.length===0;
}

var simplifyPath = function(path) {
    let char="";
    let stack=[];
    path=path+"/";
    for(let i=0; i<path.length;i++){
        if (path[i]!=="/"){
            char=char.concat(path[i]);
        }else{
            if(char===".."){
                if(!isEmpty(stack)){
                stack.pop();
                }
            }
            else if(!isEmpty(char) && char!=="."){
                stack.push(char);
            }
            char=""
        }
    }
    return "/"+stack.join("/");
};