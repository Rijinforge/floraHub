// Opens and closes the sidebar on small screens.
document.getElementById('menuBtn').addEventListener('click', function () {
  document.getElementById('sidebar').classList.toggle('open');
});

// Select2 on every form dropdown. The search box only appears when a list has 6+ options.
$(function () {
  $('.field select').select2({ width: '100%', placeholder: 'Select', minimumResultsForSearch: 6 });
});
