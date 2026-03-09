document.getElementById("setBtn").addEventListener("click",()=>{
	let msg1 = document.getElementById("dataIn");
	let msg = msg1.value;
	msg1.value = "";
	fetch("http://localhost:8080/FlowModel/ModelServlet",{
		method:"POST",
		body:JSON.stringify({msg})
	})
	.then(res=>res.json())
	.then(result=>{
		console.log(result);
		alert("Operation Success.");
	})
	.catch(err=>{
		console.log(err);
		alert("Operation failed.");
	})
});
document.getElementById("getBtn").addEventListener("click",()=>{
	fetch("http://localhost:8080/FlowModel/ModelServlet",{
		method:"GET",
	})
	.then(res=>res.json())
	.then(result=>{
		console.log(result);
		alert("Operation Success.");
	})
	.catch(err=>{
		console.log(err);
		alert("Operation failed.");
	})
});