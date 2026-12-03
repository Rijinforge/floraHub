<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<main class="content">
	<div class="stats">
	
		<div class="card stat">
			<div class="ic">
				<svg class="i" viewBox="0 0 24 24">
					<circle cx="9" cy="21" r="1" />
					<circle cx="20" cy="21" r="1" />
					<path
						d="M1 1h4l2.7 13.4a2 2 0 0 0 2 1.6h9.7a2 2 0 0 0 2-1.6L23 6H6" /></svg>
			</div>
			<div>
				<b>${totalSaleAmount}</b><span>Total Sales</span>
			</div>
		</div>
		<div class="card stat">
			<div class="ic">
				<svg class="i" viewBox="0 0 24 24">
					<path d="M8 6h13M8 12h13M8 18h13M3 6h.01M3 12h.01M3 18h.01" /></svg>
			</div>
			<div>
				<b>${totalSales}</b><span>Invoices</span>
			</div>
		</div>
		<div class="card stat">
			<div class="ic">
				<svg class="i" viewBox="0 0 24 24">
					<path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2" />
					<circle cx="9" cy="7" r="4" />
					<path d="M23 21v-2a4 4 0 0 0-3-3.87M16 3.13a4 4 0 0 1 0 7.75" /></svg>
			</div>
			<div>
				<b>${totalCustomers}</b><span>Customers</span>
			</div>
		</div>
		<div class="card stat">
			<div class="ic">
				<svg class="i" viewBox="0 0 24 24">
					<path d="M21 8l-9-5-9 5v8l9 5 9-5z" />
					<path d="M3 8l9 5 9-5M12 13v8" /></svg>
			</div>
			<div>
				<b>${lowStockFlowers.size()}</b><span>Low stock flowers</span>
			</div>
		</div>
	</div>
	<div class="grid2">
		<section class="card">
			<div class="card-h">
				<h2>Recent sales</h2>
				<a class="btn sm" href="/sales">View all</a>
			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Invoice</th>
							<th>Customer</th>
							<th>Date</th>
							<th class="num">Total</th>
							<th>Status</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="recentSale" items="${recentSaleList}">
							<tr>
								<td>${recentSale.invoiceNo}</td>
								<td>${recentSale.customer!=null ?recentSale.customer.customerName : 'N/A'}</td>
								<td>${recentSale.saleDate}</td>
								<td class="num">${recentSale.totalAmount}</td>
								<td><c:choose>
										<c:when test="${recentSale.saleStatus == 'Completed'}">
											<span class="badge b-ok">${recentSale.saleStatus}</span>
										</c:when>

										<c:when test="${recentSale.saleStatus == 'Pending'}">
											<span class="badge b-warn">${recentSale.saleStatus}</span>
										</c:when>

										<c:when test="${recentSale.saleStatus == 'Cancelled'}">
											<span class="badge badge b-bad">${recentSale.saleStatus}</span>
										</c:when>

										<c:otherwise>
											<span class="badge">${recentSale.saleStatus}</span>
										</c:otherwise>
									</c:choose></td>
							</tr>
						</c:forEach>

					</tbody>
				</table>
			</div>
		</section>
		<section class="card">
			<div class="card-h">
				<h2>Low stock</h2>
				<a class="btn sm" href="/flower-stocks">View stock</a>
			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>Flower</th>
							<th class="num">Quantity</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="lowStockFlower" items="${lowStockFlowers}">
							<tr>
								<td>${lowStockFlower.flower != null ? lowStockFlower.flower.flowerName : 'N/A'}</td>
								<td class="num">${lowStockFlower.flowerQuantity}</td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>