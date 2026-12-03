<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Customers</h2>

			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Sl No</th>
							<th>Name</th>
							<th>Address</th>
							<th>Phone</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="customer" items="${customers}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${customer.customerName}</td>
								<td>${customer.customerAddress}</td>
								<td>${customer.customerPhone}</td>
								<td class="act"><a class="btn sm"
									href="/customers/edit/${customer.customerId}">Edit</a><a
									class="btn sm del"
									href="/customers/delete/${customer.customerId}">Delete</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add customer</h2>
			</div>
			<form:form class="form" action="/customers/save" method="post" modelAttribute = "customer">
				<div class="field">
					<label for="customer_name">Name</label><form:input id="customer_name"
						path="customerName" type="text" required = "required" />
				</div>
				<div class="field">
					<label for="customer_address">Address</label><form:input
						id="customer_address" path="customerAddress" type="text" />
				</div>
				<div class="field">
					<label for="customer_phone">Phone</label><form:input id="customer_phone"
						path="customerPhone" pattern="[6-9][0-9]{9}" type="number" />
				</div>
				<form:hidden 
						path="customerId" />
				<div class="actions">
					<a href="/customers" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save customer</button>
				</div>
			</form:form>
		</section>
	</div>
</main>

<%@ include file="footer.html"%>