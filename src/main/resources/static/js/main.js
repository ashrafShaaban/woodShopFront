let menu=document.querySelector(".menu");
let closebtn=document.querySelector(".closebtn");
let openproducts=document.querySelector(".dropdown");
menu.onclick=function(){
 document.querySelector(".links").classList.toggle("active");
}
closebtn.onclick=function(){
 document.querySelector(".links").classList.remove("active");
}
openproducts.onclick=function(){

 document.querySelector(".dropdown").classList.toggle("active");
}

document.addEventListener("DOMContentLoaded",()=> {
let gallery=document.querySelector(".gallery");
 fetch("/items")
 .then(res => {
   if(!res.ok){
   throw new Error("network response was not ok")
   }
   return res.json();
  })
  .then(data => data.forEach(item =>{
                   gallery.innerHTML+= `
                    <div class="img-box" data-gallery-id="${item.id}">
                    <img src="${item.path}" alt="book cover"/>
                            <h4>${item.name}</h4>
                    </div>
                   `;

                 }));


});
document.querySelector(".gallery").addEventListener("click",(e)=>{
if(e.target && e.target.classList.contains("img-box")){
const typeId=e.target.getAttribute("data-gallery-id");
console.log(typeId);
window.location.href=`/galleryType/${typeId}`;
}
})
let sendbtn=document.querySelector(".contact");
console.log(sendbtn);


let listItems= document.querySelectorAll(".landing ul li");



listItems.forEach(item => {
  item.addEventListener('click', function () {
    listItems.forEach(li => li.classList.remove('active'));
    this.classList.add('active');
//
//    // Save to localStorage
 localStorage.setItem("activeListId", this.dataset.id);
console.log("ashraf");
  });
});

window.addEventListener('load', function () {
  const savedId = localStorage.getItem('activeListId');
//  const listItems = document.querySelectorAll('#myList li');

console.log(savedId);
  if (savedId) {
    listItems.forEach(item => {
      if (item.dataset.id === savedId) {
       item.classList.add("active");
      } else {
        item.classList.remove("active");
      }
    });
  }
});
