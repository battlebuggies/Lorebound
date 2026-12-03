const BASE_URL = "http://localhost:8080/"
async function setupArticle(){
    // TODO: Connect to backend endpoint

    let res = await fetch(BASE_URL+"article/21"); //MUST NOT BE HARDCODED
    console.log(res.json());
    return res;
}

export function getArticle() {
    let res = setupArticle();
    //Make it load dynamically
    let user_has_role_admin = true;
    return `
       <h1>Article Title</h1> 
       <p>Article Body</p>
       Status
    `;
}