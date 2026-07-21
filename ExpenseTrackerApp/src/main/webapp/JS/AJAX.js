let timeOut;// variable dec taki time id store kra ske, bar bar delete krni hai na isliye

document.getElementById("expenseTitleID").addEventListener("input",function()
{
	clearTimeout(timeOut);
	let expense=this.value;
	

	timeOut=setTimeout(()=>{
			if (!expense) return; 
			axios.post("CategoryServlet",
			new URLSearchParams({
			expense:expense}),							
			{responseType:"text"})
			.then(response=>{
						document.getElementById("categoryID").value = response.data;
							});
								
			},
		600);
});
