<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Sale items</h2>
			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>ID</th>
							<th>Invoice</th>
							<th>Flower</th>
							<th class="num">Rate</th>
							<th class="num">Quantity</th>
							<th class="num">Amount</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="saleItem" items="${saleItemList}"
							varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${saleItem.sale != null ? saleItem.sale.invoiceNo : 'N/A'}</td>
								<td>${saleItem.flower != null ? saleItem.flower.flowerName : 'N/A'}</td>
								<td class="num">${saleItem.flowerRate}</td>
								<td class="num">${saleItem.saleQuantity}</td>
								<td class="num">${saleItem.saleAmount}</td>
								<td class="act"><a class="btn sm"
									href="/sale-items/edit/${saleItem.saleItemId}">Edit</a><a
									class="btn sm del"
									href="/sale-items/delete/${saleItem.saleItemId}">Delete</a></td>
							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add sale item</h2>
			</div>
			<form:form class="form" action="/sale-items/save" method="post"
				modelAttribute="saleItem">
				<div class="field">
					<label for="sale_id">Invoice</label>
					<form:select id="sale_id"
						path="saleId" required="required">
						<option value="">Select</option>
						<c:forEach var="invoice" items="${invoices}">
						<form:option value="${invoice.saleId}">${invoice.invoiceNo}</form:option>
						</c:forEach>
						
					</form:select>
				</div>
				<div class="field">
					<label for="flower_id">Flower</label>
					<form:select id="flower_id"
						 path="flowerId" required="required">
						<form:option value="">Select</form:option>
						<c:forEach var="flower" items="${flowers}">
						<form:option value="${flower.flowerId}">${flower.flowerName}</form:option>
						</c:forEach>
						
					</form:select>
				</div>
				<div class="field">
					<label for="flower_rate">Rate</label>
					<form:input id="flower_rate" path="flowerRate" type="number"
						step="0.01" min="0" required="required" />
				</div>
				<div class="field">
					<label for="sale_quantity">Quantity</label>
					<form:input id="sale_quantity"  path="saleQuantity" type="number"
						step="0.01" min="0" required="required" />
				</div>
				<div class="field">
					<label for="sale_amount">Amount</label>
					<form:input id="sale_amount" path="saleAmount" type="number"
						step="0.01" min="0" required="required" />
				</div>
					<form:hidden  path="saleItemId"/>
				<div class="actions">
					<a href="/sale-items" class="btn">Cancel</a>

					<button type="submit" class="btn primary">Save sale item</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<script>
    const contextPath = "${pageContext.request.contextPath}";
</script>

<script src="${pageContext.request.contextPath}/assets/js/custom.js"></script>
<%@ include file="footer.html"%>