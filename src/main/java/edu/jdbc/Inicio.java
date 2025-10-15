package edu.jdbc;

import java.sql.SQLException;

public class Inicio {
    // Leer credenciales desde variables de entorno con valores por defecto
    private static final String URL = getEnv("DB_URL", "jdbc:postgresql://localhost:5432/mydb");
    private static final String USER = getEnv("DB_USER", "myuser");
    private static final String PASS = getEnv("DB_PASS", "mypass");

    public static void main(String[] args) {
        PersonaJdbcDAO dao = new PersonaJdbcDAO(URL, USER, PASS);

        try {
            // Crear tabla si no existe
            dao.initTable();

            System.out.println("Conexión exitosa con JDBC. Demostrando operaciones CRUD.");

            // Añadir personas
            Persona a = dao.add("Ana", 30);
            Persona b = dao.add("Luis", 25);
            // Mostrar todas
            System.out.println("-- Después de insertar --");
            printAll(dao);

            // Actualizar: cambiar edad de Luis
            System.out.println("-- Actualizando edad de Luis --");
            int updated = dao.updateEdad(b.getId(), 26);
            System.out.println("Filas actualizadas: " + updated);
            printAll(dao);

            // Eliminar: borrar a Ana
            System.out.println("-- Eliminando a Ana --");
            int deleted = dao.deleteById(a.getId());
            System.out.println("Filas eliminadas: " + deleted);
            printAll(dao);

            // Buscar por nombre
            System.out.println("-- Buscar por nombre 'María' --");
            for (Persona p : dao.findByName("María")) {
                System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getEdad());
            }

        } catch (SQLException e) {
            System.out.println("Error en operaciones JDBC:");
            e.printStackTrace();
        }
    }

    private static void printAll(PersonaJdbcDAO dao) throws SQLException {
        for (Persona p : dao.findAll()) {
            System.out.println(p.getId() + " - " + p.getNombre() + " - " + p.getEdad());
        }
    }

    private static String getEnv(String name, String defaultValue) {
        String v = System.getenv(name);
        return (v == null || v.isEmpty()) ? defaultValue : v;
    }
}
