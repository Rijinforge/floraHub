<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Sales</h2>
			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Sl No</th>
							<th>Invoice no</th>
							<th>Customer</th>
							<th>Sale date</th>
							<th class="num">Total</th>
							<th>Status</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="sale" items="${sales}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${sale.invoiceNo}</td>
								<td>${sale.customer != null ? sale.customer.customerName : 'N/A'}</td>
								<td>${sale.saleDate}</td>
								<td class="num">${sale.totalAmount}</td>
								<td><c:choose>
										<c:when test="${sale.saleStatus == 'Completed'}">
											<span class="badge b-ok">${sale.saleStatus}</span>
										</c:when>

										<c:when test="${sale.saleStatus == 'Pending'}">
											<span class="badge b-warn">${sale.saleStatus}</span>
										</c:when>

										<c:when test="${sale.saleStatus == 'Cancelled'}">
											<span class="badge badge b-bad">${sale.saleStatus}</span>
										</c:when>

										<c:otherwise>
											<span class="badge">${sale.saleStatus}</span>
										</c:otherwise>
									</c:choose></td>
								<td class="act"><a class="btn sm"
									href="/sales/edit/${sale.saleId}">Edit</a><a class="btn sm del"
									href="/sales/delete/${sale.saleId}">Delete</a></td>
							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add sale</h2>
			</div>
			<form:form class="form" action="/sales/save" method="post"  modelAttribute="sale">
				<div class="field">
					<label for="invoice_no">Invoice no</label>
					<form:input id="invoice_no" path="invoiceNo" type="text"
						required="required" />
				</div>
				<div class="field">
					<label for="customer_id">Customer</label>
					<form:select id="customer_id" path="customerId" required="required">
						<form:option value="">Select</form:option>
						<c:forEach var="customer" items="${customers}">
							<form:option value="${customer.customerId}">${customer.customerName}</form:option>
						</c:forEach>
					</form:select>
				</div>
				<div class="field">
					<label for="sale_date">Sale date</label>
					<form:input id="sale_date" path="saleDate" type="date"
						required="required" />
				</div>
				<div class="field">
					<label for="total_amount">Total amount</label>
					<form:input id="total_amount" path="totalAmount" type="number"
						step="0.01" min="0" />
				</div>
				<div class="field">
					<label for="sale_status">Status</label>
					<form:select id="sale_status" path="saleStatus">
						<form:option value="">Select</form:option>
						<form:option value="Pending">Pending</form:option>
						<form:option value="Completed">Completed</form:option>
						<form:option value="Cancelled">Cancelled</form:option>
					</form:select>
				</div>
				<form:hidden path="saleId" />
				<div class="actions">
					<a href="/sales" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save sale</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>