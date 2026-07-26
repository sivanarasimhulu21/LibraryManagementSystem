document.addEventListener('DOMContentLoaded', function () {
    var toggle = document.getElementById('sidebarToggle');
    var sidebar = document.getElementById('sidebar');
    if (toggle && sidebar) {
        toggle.addEventListener('click', function () {
            sidebar.classList.toggle('show');
        });
    }

    // Bootstrap 5 client-side validation
    var forms = document.querySelectorAll('.needs-validation');
    Array.prototype.slice.call(forms).forEach(function (form) {
        form.addEventListener('submit', function (event) {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();
            }
            form.classList.add('was-validated');
        }, false);
    });

    // Auto-dismiss alerts after 6 seconds
    document.querySelectorAll('.alert').forEach(function (alertEl) {
        setTimeout(function () {
            var bsAlert = bootstrap.Alert.getOrCreateInstance(alertEl);
            bsAlert.close();
        }, 6000);
    });
});

/** Renders a simple bar/pie chart into a <canvas> given labels + values arrays (used by the dashboard). */
function renderLmsChart(canvasId, type, labels, values, label) {
    var ctx = document.getElementById(canvasId);
    if (!ctx || typeof Chart === 'undefined') {
        return;
    }
    new Chart(ctx, {
        type: type,
        data: {
            labels: labels,
            datasets: [{
                label: label,
                data: values,
                backgroundColor: ['#1f3c88', '#2e8b57', '#b8860b', '#6a3fa0', '#007b8f', '#b03a2e', '#3457a8', '#d9a521'],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            plugins: { legend: { display: type === 'pie' } }
        }
    });
}
