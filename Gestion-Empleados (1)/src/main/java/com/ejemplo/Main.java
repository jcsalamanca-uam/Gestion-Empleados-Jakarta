package com.ejemplo;

import com.ejemplo.dao.EmpleadoDAO;
import com.ejemplo.modelo.Cargo;
import com.ejemplo.modelo.Empleado;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmpleadoDAO dao = new EmpleadoDAO();

        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el apellido del empleado: ");
        String apellido = sc.nextLine();

        System.out.print("Ingrese el cargo del empleado: ");
        String nombreCargo = sc.nextLine();

        Cargo cargo = new Cargo(nombreCargo);
        Empleado emp = new Empleado(nombre, apellido, cargo);
        dao.guardar(emp);

        System.out.println("\nLista de empleados registrados:");
        dao.listar().forEach(System.out::println);

        sc.close();
    }
}
