<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Flower Stocks</h2>

			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Sl No</th>
							<th>Flower</th>
							<th class="num">Quantity</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="flowerStock" items="${flowerStockLists}"
							varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${flowerStock.flower != null ? flowerStock.flower.flowerName : 'N/A'}</td>
								<td class="num">${flowerStock.flowerQuantity}</td>
								<td class="act"><a class="btn sm"
									href="/flower-stocks/edit/${flowerStock.flowerStockId}">Edit</a><a
									class="btn sm del"
									href="/flower-stocks/delete/${flowerStock.flowerStockId}">Delete</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add stock record</h2>
			</div>
			<form:form class="form" action="/flower-stocks/save" method="post"
				modelAttribute="flowerStock">
				<div class="field">
					<label for="flower_id">Flower</label>
					<form:select id="flowers_id" name="flowers_id" path="flowerId">
						<option value="">Select</option>
						<c:forEach var="flower" items="${flowers}">
							<form:option value="${flower.flowerId}">${flower.flowerName}</form:option>
						</c:forEach>
					</form:select>
				</div>
				<div class="field">
					<label for="flower_quantity">Quantity</label>
					<form:input id="flower_quantity" name="flower_quantity"
						path="flowerQuantity" type="number" step="0.01" min="0"
						required="required" />
				</div>
				<form:hidden path="flowerStockId" />
				<div class="actions">
					<a href="/flower-stocks" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save stock
						record</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>