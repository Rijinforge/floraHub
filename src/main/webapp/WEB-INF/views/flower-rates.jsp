<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Flower Rates</h2>

			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Sl No</th>
							<th>Flower</th>
							<th class="num">Rate</th>
							<th>Rate date</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="flowerRate" items="${flowerRateLists}"
							varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${flowerRate.flower != null ? flowerRate.flower.flowerName : 'N/A'}</td>
								<td class="num">${flowerRate.flowerRate}</td>
								<td>${flowerRate.flowerRateDate}</td>
								<td class="act"><a class="btn sm"
									href="/flower-rates/edit/${flowerRate.flowerRateId}">Edit</a><a
									class="btn sm del"
									href="/flower-rates/delete/${flowerRate.flowerRateId}">Delete</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add rate</h2>
			</div>
			<form:form class="form" action="/flower-rates/save" method="post"
				modelAttribute="flowerRateForm">
				<div class="field">
					<label for="flowers_id">Flower</label>
					<form:select id="flowers_id" name="flowers_id" path="flowerId">
						<option value="">Select</option>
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
				<form:hidden id="flower_rate_id" path="flowerRateId" />
				<div class="actions">
					<a href="/flowers-rates" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save rate</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>