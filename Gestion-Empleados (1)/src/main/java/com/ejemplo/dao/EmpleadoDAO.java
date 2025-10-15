package com.ejemplo.dao;

import com.ejemplo.modelo.Empleado;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    private List<Empleado> empleados = new ArrayList<>();

    public void guardar(Empleado e) {
        empleados.add(e);
    }

    public List<Empleado> listar() {
        return empleados;
    }
}
