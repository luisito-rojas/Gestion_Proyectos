package com.lr.proyectos.mappers;

import com.lr.proyectos.model.Empleado;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmpleadoMapper {

    //se estara insertando un empleado
    @Insert("INSERT INTO Empleado (nombre,apellido, salario, departamento_id) VALUES(#{nombre}, #{apellido}, #{salario}, " +
            "#{departamento.id})")
    void insertEmpleado(Empleado empleado);

    //vamos a consultar un empleado por su id
    @Select("SELECT e.id as id, e.nombre as nombre, e.apellido as apellido, e.salario as salario " +
            "FROM Empleado e " +
            "WHERE e.id = #{id}")
    Empleado getEmpleadoById(int id);

    @Select("SELECT e.id as id, e.nombre as nombre, e.apellido as apellido, e.salario as salario, " +
            "d.id as departamento_id, d.nombre as departamento_nombre, d.ubicacion as dep_ubicacion " +
            "FROM empleado e " +
            "LEFT JOIN departamento d ON e.departamento_id = d.id")
    List<Empleado> getAllEmpleados();

    @Update("UPDATE Empleado SET nombre = #{nombre}, apellido = #{apellido}, salario = #{salario}, departamento_id = #{departamento.id} " +
            "WHERE id = #{id}")
    void updateEmpleado(Empleado empleado);

    @Delete("DELETE FROM empleado WHERE id = #{id}")
    void deleteEmpleado(int id);

    @Select("SELECT * FROM Empleado WHERE id NOT IN(SELECT empleado_id FROM proyecto_empleado WHERE proyecto_id = #{proyectoId})")
    List<Empleado> getEmpleadosNoAsignadosAProyecto(int proyectoId);

    @Select("SELECT e.* FROM Empleado e INNER JOIN proyecto_empleado pe ON e.id = pe.empleado_id WHERE pe.proyecto_id = #{proyectoId}")
    List<Empleado> getEmpleadosByProyectoId(int proyectoId);

    @Delete("DELETE FROM Empleado WHERE departamento_id = #{departamentId}")
    void deleteEmpleadosByDepartamentoId(int departamentId);

    @Delete("DELETE FROM proyecto_empleado WHERE empleado_id = #{empleadoId}")
    void deleteProyectoEmpleadoByEmpleadoId(int empleadoId);

    @Delete("DELETE FROM proyecto_empleado WHERE empleado_id IN (SELECT id FROM Empleado WHERE departamento_id = #{departamentoId})")
    void deleteProyectoEmpleadoByDepartamentoId(int departamentoId);
}
