💻 Proyecto: Sistema de Gestión de Biblioteca Digital
Descripción del proyecto
Este proyecto es una API REST para la gestión de libros en una biblioteca digital. Permite realizar operaciones básicas de CRUD (Crear, Leer, Actualizar, Borrar) en la información de libros y sirve como un ejemplo práctico de una aplicación backend moderna.

El objetivo principal de este proyecto es demostrar el uso de tecnologías esenciales en el desarrollo de software, como Spring Boot para el backend, PostgreSQL como base de datos, y Docker con Docker Compose para la contenerización y el despliegue.

🚀 Tecnologías
Java 17: Lenguaje de programación.

Spring Boot: Framework para la construcción de la API REST.

Spring Data JPA: Para el acceso a la base de datos.

PostgreSQL: Base de datos relacional.

Maven: Herramienta de gestión de dependencias y construcción.

Docker: Para la contenerización de la aplicación y la base de datos.

Docker Compose: Para la orquestación de múltiples contenedores.

⚙️ Instrucciones de instalación y ejecución
Para levantar la aplicación, necesitas tener Docker y Docker Compose instalados en tu máquina. Sigue estos pasos:

Clona este repositorio:

Bash

git clone https://github.com/tu-usuario/nombre-del-repositorio.git
cd nombre-del-repositorio
Compila la aplicación:
Asegúrate de tener Java instalado para este paso. El comando de Maven generará el archivo .jar que Docker usará.

Bash

./mvnw clean package
Inicia los contenedores:
Este comando levantará tanto la base de datos de PostgreSQL como tu aplicación de Spring Boot. La base de datos se inicializará automáticamente.

Bash

docker compose up
Verifica los contenedores:
Abre una nueva terminal y ejecuta este comando para confirmar que los servicios app y db están en estado running.

Bash

docker compose ps
Si todo salió bien, ¡la API está lista para ser usada!

📖 Endpoints de la API
La API está disponible en http://localhost:8080/api/books. Aquí tienes los endpoints principales para interactuar con ella:

Método HTTP	Endpoint	Descripción	Cuerpo de la petición (JSON)
GET	/api/books	Obtiene la lista completa de libros.	N/A
GET	/api/books/{id}	Obtiene un libro por su ID.	N/A
POST	/api/books	Crea un nuevo libro.	{ "title": "...", "author": "...", "isbn": "..." }
DELETE	/api/books/{id}	Elimina un libro por su ID.	N/A
