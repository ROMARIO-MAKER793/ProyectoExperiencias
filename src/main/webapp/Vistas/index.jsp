<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
response.setHeader("Pragma", "no-cache"); // HTTP 1.0
response.setDateHeader("Expires", 0); // Proxies
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Clínica Dental OdontoCore</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            padding-top: 50px;
            font-family: 'Poppins', sans-serif;
            background-color: #ffffff;
        }
        /* Navbar */
        .navbar {
            background-color: #fff;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .navbar a.nav-link {
            color: #0a3145;
            font-weight: 500;
        }
        .navbar a.nav-link:hover {
            color: #00AEEF;
        }

        /* Hero */
        .hero {
            position: relative;
            text-align: center;
            color: white;
        }
        .hero img {
            width: 100%;
            height: 80vh;
            object-fit: cover;
            filter: brightness(70%);
        }
        .hero-text {
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
        }
        .hero-text h1 {
            font-size: 3rem;
            font-weight: bold;
        }

        /* Secciones */
        .servicios, .opiniones, .nosotros {
            padding: 70px 0;
        }
        .servicios { background-color: #f8fbff; }
        .servicio-card { transition: transform .3s; }
        .servicio-card:hover { transform: translateY(-8px); }

        .opiniones { background-color: #fff; }
        .estrella { color: gold; }

        .nosotros { background-color: #f8fbff; }

        .ubicacion iframe {
            border: 0;
            width: 100%;
            height: 400px;
        }

        footer {
            background-color: #0a3145;
            color: white;
            padding: 40px 0;
        }
        footer a {
            color: #00AEEF;
            text-decoration: none;
        }
        footer a:hover { color: #fff; }
    </style>
</head>
<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg fixed-top">
    <div class="container">
        <a class="navbar-brand fw-bold text-primary" href="#">🦷 OdontoCore</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
            <ul class="navbar-nav">
                <li class="nav-item"><a class="nav-link active" href="#">🏠 Inicio</a></li>
                <li class="nav-item"><a class="nav-link" href="#">ℹ️ Nosotros</a></li>
                <li class="nav-item"><a class="nav-link" href="#">🧾 Servicios</a></li>
                <li class="nav-item"><a class="nav-link" href="#">👩‍⚕️ Especialistas</a></li>
                <li class="nav-item"><a class="nav-link btn btn-primary text-black px-3 ms-2" href="login.jsp">🔐 Iniciar sesión</a></li>
                <li class="nav-item"><a class="nav-link btn btn-success text-black px-3 ms-2" href="admin/gestionarUsuarios.jsp">📝 Registrar</a></li>
            </ul>
        </div>
    </div>
</nav>

<!-- HERO -->
<section class="hero">
    <img src="${pageContext.request.contextPath}/img/ImagenPrincipal.jpg" alt="Clínica Dental">
    <div class="hero-text">
        <h1>Tu sonrisa, nuestra prioridad 😁</h1>
        <p class="lead">Cuidamos tu salud bucal con tecnología y profesionales expertos 👩‍⚕️🦷</p>
        <a href="#" class="btn btn-primary mt-3">💙 Conoce nuestros servicios</a>
    </div>
</section>

<!-- SERVICIOS -->
<section class="servicios text-center">
    <div class="container">
        <h2 class="fw-bold mb-5 text-primary">🧾 Nuestros Servicios</h2>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <div class="col">
                <div class="card h-100 servicio-card border-0 shadow-sm">
                    <img src="${pageContext.request.contextPath}/img/ImagenLimpieza.jpg" class="card-img-top" alt="Limpieza dental">
                    <div class="card-body">
                        <h5 class="card-title">🪥 Limpieza Dental</h5>
                        <p class="card-text">Elimina el sarro y mejora la salud de tus encías con una limpieza profesional.</p>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card h-100 servicio-card border-0 shadow-sm">
                    <img src="${pageContext.request.contextPath}/img/ImagenOrtodoncia.jpg" class="card-img-top" alt="Ortodoncia">
                    <div class="card-body">
                        <h5 class="card-title">😬 Ortodoncia</h5>
                        <p class="card-text">Corrige la posición de tus dientes con brackets o alineadores invisibles.</p>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card h-100 servicio-card border-0 shadow-sm">
                    <img src="${pageContext.request.contextPath}/img/ImagenBlanqueamiento.jpg" class="card-img-top" alt="Blanqueamiento">
                    <div class="card-body">
                        <h5 class="card-title">✨ Blanqueamiento</h5>
                        <p class="card-text">Recupera el brillo de tu sonrisa con nuestros tratamientos estéticos.</p>
                    </div>
                </div>
            </div>
        </div>
        <a href="#" class="btn btn-primary mt-4 px-5">📅 Agendar tu cita</a>
    </div>
</section>

<!-- OPINIONES -->
<section class="opiniones text-center">
    <div class="container">
        <h2 class="fw-bold mb-5 text-primary">💬 Opiniones de Nuestros Pacientes</h2>
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <div class="col">
                <div class="card h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="mb-3">😊</div>
                        <h5 class="card-title">María López</h5>
                        <p class="card-text">"Excelente atención, mi sonrisa cambió completamente. ¡Gracias OdontoCore!"</p>
                        <div>⭐⭐⭐⭐⭐</div>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="mb-3">😁</div>
                        <h5 class="card-title">José Fernández</h5>
                        <p class="card-text">"Profesionales y amables. Me sentí muy cómodo durante todo el tratamiento."</p>
                        <div>⭐⭐⭐⭐⭐</div>
                    </div>
                </div>
            </div>
            <div class="col">
                <div class="card h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="mb-3">😄</div>
                        <h5 class="card-title">Ana Castillo</h5>
                        <p class="card-text">"Atención rápida y resultados visibles desde la primera cita."</p>
                        <div>⭐⭐⭐⭐⭐</div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</section>

<!-- NOSOTROS -->
<section class="nosotros">
    <div class="container">
        <div class="row align-items-center">
            <div class="col-md-6">
                <img src="${pageContext.request.contextPath}/img/Nosotros.jpg" class="img-fluid rounded shadow" alt="Nosotros">
            </div>
            <div class="col-md-6">
                <h2 class="fw-bold text-primary mb-3">👥 Sobre Nosotros</h2>
                <p>En OdontoCore nos dedicamos a brindar un servicio dental de alta calidad con un enfoque humano y tecnológico. Nuestro equipo está comprometido con cuidar tu sonrisa y tu bienestar general.</p>
                <a href="#" class="btn btn-outline-primary mt-3">ℹ️ Leer más</a>
            </div>
        </div>
    </div>
</section>

<!-- UBICACIÓN -->
<section class="ubicacion text-center bg-light py-5">
    <div class="container">
        <h2 class="fw-bold text-primary mb-4">📍 Ubícanos</h2>
        <p>🕒 Av. Los Dientes Felices 123, Lima, Perú | Lunes a Sábado: 9:00am - 8:00pm</p>
        <div class="ratio ratio-16x9">
            <iframe src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d31221.225864806056!2d-77.05283224582672!3d-11.998479277104384!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x9105cf7987bca625%3A0x8e3da4afebdb7aa1!2sCLINICA%20DENTAL%20ODONTO%20WORLD-SJL(Especialistas%20al%20cuidado%20de%20tu%20salud%20oral)!5e0!3m2!1ses!2spe!4v1760741226664!5m2!1ses!2spe" width="600" height="450" style="border:0;" allowfullscreen="" loading="lazy" referrerpolicy="no-referrer-when-downgrade"></iframe>
        </div>
    </div>
</section>

<!-- FOOTER -->
<footer class="text-center">
    <div class="container">
        <p>🦷 <strong>OdontoCore</strong> | Tu sonrisa, nuestra pasión</p>
        <p>🌐 Síguenos:
            <a href="#">📘</a>
            <a href="#">📸</a>
            <a href="#">💬</a>
        </p>
        <p class="small">© 2025 Clínica Dental OdontoCore. Todos los derechos reservados.</p>
    </div>
</footer>
<script>
    // Bloquea el botón "Atrás" después del logout
    if (window.history && window.history.pushState) {
        window.history.pushState(null, null, window.location.href);
        window.onpopstate = function () {
            window.history.go(1);
        };
    }
</script>

<script>
window.addEventListener('load', () => {
    const inputs = document.querySelectorAll('input[type="text"], input[type="password"]');
    inputs.forEach(input => input.value = '');
});
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
