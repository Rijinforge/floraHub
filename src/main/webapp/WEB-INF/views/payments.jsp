<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Payments</h2>
			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Sl No</th>
							<th>Invoice</th>
							<th>Payment date</th>
							<th>Mode</th>
							<th>Status</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="payment" items="${paymentList}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${payment.sale != null ? payment.sale.invoiceNo : 'N/A'}</td>
								<td>${payment.paymentDate}</td>
								<td>${payment.paymentMode}</td>
								<td><c:choose>
										<c:when test="${payment.paymentStatus == 'Paid'}">
											<span class="badge b-ok">${payment.paymentStatus}</span>
										</c:when>

										<c:when test="${payment.paymentStatus == 'Pending'}">
											<span class="badge b-warn">${payment.paymentStatus}</span>
										</c:when>

										<c:when test="${payment.paymentStatus == 'Failed'}">
											<span class="badge badge b-bad">${payment.paymentStatus}</span>
										</c:when>

										<c:otherwise>
											<span class="badge">${payment.paymentStatus}</span>
										</c:otherwise>
									</c:choose></td>
								<td class="act"><a class="btn sm"
									href="/payments/edit/${payment.paymentId}">Edit</a><a
									class="btn sm del" href="/payments/delete/${payment.paymentId}">Delete</a></td>
							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add payment</h2>
			</div>
			<form:form class="form" action="/payments/save" method="post"
				modelAttribute="payment">
				<div class="field">
					<label for="sale_id">Invoice</label>
					<form:select id="sale_id" path="saleId" required ="required">
						<form:option value="">Select</form:option>
						<c:forEach var="invoice" items="${invoices}">
							<form:option value="${invoice.saleId}">${invoice.invoiceNo}</form:option>
						</c:forEach>

					</form:select>
				</div>
				<div class="field">
					<label for="payment_date">Payment date</label><form:input
						id="payment_date" path="paymentDate" type="date" required ="required" />
				</div>
				<div class="field">
					<label for="payment_mode">Payment mode</label>
					<form:select id="payment_mode" path="paymentMode" required ="required">
						<form:option value="">Select</form:option>
						<form:option value="Cash" >Cash</form:option>
						<form:option value="UPI">UPI</form:option>
						<form:option value="Card">Card</form:option>
						<form:option value="Bank">Bank Transfer</form:option>
					</form:select>
				</div>
				<div class="field">
					<label for="payment_status">Payment status</label>
					<form:select id="payment_status" path="paymentStatus" required ="required">
						<form:option value="">Select</form:option>
						<form:option value="Paid">Paid</form:option>
						<form:option value="Pending">Pending</form:option>
						<form:option value="Failed">Failed</form:option>
					</form:select>
				</div>
				<form:hidden  path="paymentId" />
				<div class="actions">
					<a href="/payments" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save payment</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>