
<%@ include file="header.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<main class="content">
	<div class="split">
		<section class="card">
			<div class="card-h">
				<h2>Flowers</h2>

			</div>
			<div class="table-wrap">
				<table>
					<thead>
						<tr>
							<th>SL No</th>
							<th>Flower name</th>
							<th></th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="flower" items="${flowersList}" varStatus="status">
							<tr>
								<td>${status.count}</td>
								<td>${flower.flowerName}</td>
								<td class="act"><a class="btn sm"
									href="/flowers/edit/${flower.flowerId}">Edit</a><a
									class="btn sm del" href="/flowers/delete/${flower.flowerId}">Delete</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</section>

		<section class="card">
			<div class="card-h">
				<h2>Add flower</h2>
			</div>
			<form:form class="form" action="/flowers/save" method="post"
				modelAttribute="flower">
				<div class="field">
					<form:hidden id="flower_id" name="flower_id" path="flowerId" />

					<label for="flower_name">Flower name</label>
					<form:input id="flower_name" name="flower_name" path="flowerName"
						type="text" required="required" />
				</div>
				<div class="actions">
					<a href="/flowers" class="btn">Cancel</a>
					<button type="submit" class="btn primary">Save flower</button>
				</div>
			</form:form>
		</section>
	</div>
</main>
<%@ include file="footer.html"%>