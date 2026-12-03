/**
 * 
 */

document.addEventListener("DOMContentLoaded", function() {

	const flowerSelect = document.getElementById("flower_id");
	const rateInput = document.getElementById("flower_rate");
	const quantityInput = document.getElementById("sale_quantity");
	const amountInput = document.getElementById("sale_amount");

	$('#flower_id').on('change', function() {
		const flowerId = this.value;
		rateInput.value = "";
		amountInput.value = "";

		if (flowerId === "") {
			return;
		}


		fetch(contextPath + "/api/flower-rate/" + flowerId)
			.then(response => {
				if (!response.ok) {
					throw new Error("Flower rate not found");
				}
				return response.json();
			})
			.then(rate => {
				if (rate === 0) {
					alert("Flower rate not found!");
					$('#flower_rate').val('');
					$('#sale_amount').val('');
					return;
				}
				rateInput.value = rate;
				calculateAmount();
			})
			.catch(error => {
				console.error(error);
				alert(error.message);
				rateInput.value = "";
				amountInput.value = "";
			});

	});

	$("#sale_quantity").on("input", function() {
		calculateAmount();
	});


	function calculateAmount() {
		const rate = parseFloat(rateInput.value) || 0;
		const quantity = parseFloat(quantityInput.value) || 0;

		const amount = rate * quantity;
		amountInput.value = amount;
	}

});