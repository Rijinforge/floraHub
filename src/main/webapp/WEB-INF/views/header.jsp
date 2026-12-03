<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Dashboard · FloraHub</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="stylesheet"
	href="https://fonts.googleapis.com/css2?family=DM+Sans:wght@400;500;600&family=Fraunces:wght@600&display=swap">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/select2/4.0.13/css/select2.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
	<!-- Sidebar -->
	<aside class="sidebar" id="sidebar">
		<a class="brand" href="/dashboard"><span class="logo"><svg
					class="i" viewBox="0 0 24 24">
					<circle cx="12" cy="12" r="2.5" />
					<path
						d="M12 9.5C10 6 10.5 3 12 2c1.5 1 2 4 0 7.5zM14.5 12c3.5-2 6.5-1.5 7.5 0-1 1.5-4 2-7.5 0zM12 14.5c2 3.5 1.5 6.5 0 7.5-1.5-1-2-4 0-7.5zM9.5 12C6 14 3 13.5 2 12c1-1.5 4-2 7.5 0z" /></svg></span><b>FloraHub</b></a>
		<nav class="nav">
			<a href="/dashboard"><svg class="i"
					viewBox="0 0 24 24">
					<rect x="3" y="3" width="7" height="9" />
					<rect x="14" y="3" width="7" height="5" />
					<rect x="14" y="12" width="7" height="9" />
					<rect x="3" y="16" width="7" height="5" /></svg>Dashboard</a>
			<div class="nav-group">Catalogue</div>
			<a href="/flowers"><svg class="i" viewBox="0 0 24 24">
					<circle cx="12" cy="12" r="2.5" />
					<path
						d="M12 9.5C10 6 10.5 3 12 2c1.5 1 2 4 0 7.5zM14.5 12c3.5-2 6.5-1.5 7.5 0-1 1.5-4 2-7.5 0zM12 14.5c2 3.5 1.5 6.5 0 7.5-1.5-1-2-4 0-7.5zM9.5 12C6 14 3 13.5 2 12c1-1.5 4-2 7.5 0z" /></svg>Flowers</a>
			<a href="/flower-rates"><svg class="i" viewBox="0 0 24 24">
					<path
						d="M20.6 13.4l-7.2 7.2a2 2 0 0 1-2.8 0L2 12V2h10l8.6 8.6a2 2 0 0 1 0 2.8z" />
					<circle cx="7" cy="7" r="1.5" /></svg>Flower rates</a> <a
				href="/flower-stocks"><svg class="i" viewBox="0 0 24 24">
					<path d="M21 8l-9-5-9 5v8l9 5 9-5z" />
					<path d="M3 8l9 5 9-5M12 13v8" /></svg>Flower stock</a>
			
			<div class="nav-group">Sales</div>
			<a href="/customers"><svg class="i" viewBox="0 0 24 24">
					<path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2" />
					<circle cx="9" cy="7" r="4" />
					<path d="M23 21v-2a4 4 0 0 0-3-3.87M16 3.13a4 4 0 0 1 0 7.75" /></svg>Customers</a>
			<a href="/sales"><svg class="i" viewBox="0 0 24 24">
					<circle cx="9" cy="21" r="1" />
					<circle cx="20" cy="21" r="1" />
					<path
						d="M1 1h4l2.7 13.4a2 2 0 0 0 2 1.6h9.7a2 2 0 0 0 2-1.6L23 6H6" /></svg>Sales</a>
			<a href="/sale-items"><svg class="i" viewBox="0 0 24 24">
					<path d="M8 6h13M8 12h13M8 18h13M3 6h.01M3 12h.01M3 18h.01" /></svg>Sale
				items</a> <a href="/payments"><svg class="i" viewBox="0 0 24 24">
					<rect x="1" y="4" width="22" height="16" rx="2" />
					<path d="M1 10h22" /></svg>Payments</a>
		</nav>
	</aside>

	<div class="main">
		<!-- Header -->
		<header class="topbar">
			<button class="menu-btn" id="menuBtn" aria-label="Open menu">
				<svg class="i" viewBox="0 0 24 24">
					<path d="M3 12h18M3 6h18M3 18h18" /></svg>
			</button>
			<h1>Dashboard</h1>
			<div class="user">
				<div class="avatar">A</div>
				<span>Admin<small>Administrator</small></span>
			</div>
			<a class="btn logout" href="/logout"><svg class="i"
					viewBox="0 0 24 24">
					<path
						d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4M16 17l5-5-5-5M21 12H9" /></svg>Logout</a>
		</header>