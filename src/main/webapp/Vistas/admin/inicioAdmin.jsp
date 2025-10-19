<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel de Administración - OdontoCore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .card-hover:hover {
            transform: scale(1.05);
            transition: 0.3s;
            box-shadow: 0 5px 15px rgba(0,0,0,0.3);
        }
    </style>
</head>
<body class="bg-light">

<div class="container-fluid">
    <div class="row py-3 bg-primary text-white">
        <div class="col">
            <h2>Bienvenido, Administrador</h2>
            <p class="mb-0">Panel de control de OdontoCore</p>
        </div>
    </div>

    <div class="container py-4">
        <div class="row g-3">
            <!-- Card Usuarios -->
            <div class="col-md-3">
                <div class="card card-hover text-center">
                    <div class="card-body">
                        <h5 class="card-title">Usuarios</h5>
                        <p class="card-text">10 registrados</p>
                        <a href="Vistas/admin/gestionarUsuarios.jsp" class="btn btn-primary btn-sm">Ver usuarios</a>
                    </div>
                </div>
            </div>

            <!-- Card Odontólogos -->
            <div class="col-md-3">
                <div class="card card-hover text-center">
                    <div class="card-body">
                        <h5 class="card-title">Odontólogos</h5>
                        <p class="card-text">5 activos</p>
                        <a href="Vistas/admin/gestionarOdontologos.jsp" class="btn btn-success btn-sm">Ver odontólogos</a>
                    </div>
                </div>
            </div>

            <!-- Card Pacientes -->
            <div class="col-md-3">
                <div class="card card-hover text-center">
                    <div class="card-body">
                        <h5 class="card-title">Pacientes</h5>
                        <p class="card-text">25 registrados</p>
                        <a href="#" class="btn btn-warning btn-sm">Ver pacientes</a>
                    </div>
                </div>
            </div>

            <!-- Card Citas -->
            <div class="col-md-3">
                <div class="card card-hover text-center">
                    <div class="card-body">
                        <h5 class="card-title">Citas</h5>
                        <p class="card-text">12 próximas</p>
                        <a href="#" class="btn btn-info btn-sm">Ver citas</a>
                    </div>
                </div>
            </div>
        </div>

        <!-- Sección de estadísticas estáticas -->
        <div class="row mt-5">
            <div class="col-12">
                <h4>Estadísticas del mes</h4>
                <ul>
                    <li>Pacientes nuevos: 8</li>
                    <li>Citas atendidas: 15</li>
                    <li>Ingresos totales: S/ 5,200</li>
                </ul>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
