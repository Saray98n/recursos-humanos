# Recursos Humanos - Evidencia 1

Aplicación de escritorio en **Java Swing** para la gestión de funcionarios, desarrollada como evidencia del curso **Desarrollo de Software Seguro**.  
Implementa el patrón **DAO** y el manejo de **excepciones**, conectándose a **SQL Server** mediante JDBC.

## Requisitos
- Java 11 o superior  
- Maven  
- Microsoft SQL Server  

## Instrucciones
1. Ejecutar los scripts ubicados en la carpeta `scripts`:
   - `01_create_db.sql`
   - `02_insert_data.sql`
2. Configurar las credenciales de conexión en:  
   `src/main/java/com/ri/util/DBConnection.java`
3. Ejecutar la aplicación desde NetBeans o con el siguiente comando:
   ```bash
   mvn exec:java -Dexec.mainClass="com.ri.ui.FuncionarioForm"

## Contenido

Código fuente: src/main/java

Scripts SQL: scripts

Archivo de configuración Maven: pom.xml

## Notas

La fecha de nacimiento se ingresa en formato YYYY-MM-DD.

Los menús desplegables TipoDocumento y EstadoCivil se cargan automáticamente desde la base de datos.

## Autora

Sara Angulo García
Institución Universitaria Digital de Antioquia
Curso: Desarrollo de Software Seguro