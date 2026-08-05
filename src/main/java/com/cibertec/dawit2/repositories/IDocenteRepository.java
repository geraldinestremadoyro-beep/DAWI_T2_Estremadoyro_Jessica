package com.cibertec.dawit2.repositories;

import com.cibertec.dawit2.entities.DocenteEntity;
import org.springframework.data.jpa.repository.JpaRepository; //Abstrae el motor de base de datos
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IDocenteRepository extends JpaRepository<DocenteEntity, Long> {

    //Query Methods - Spring Data JPA arma el SQL a partir del nombre del metodo
    // findByEspecialidadContainingIgnoreCase -> where lower(especialidad) like lower('%?%')
    List<DocenteEntity> findByEspecialidadContainingIgnoreCase(String especialidad);

    // existsByCorreo -> select count(*) > 0 from docente where correo = ?
    boolean existsByCorreo(String correo);

    // existsByCorreoAndIdNot -> valida el correo duplicado sin contar al docente que se esta actualizando
    boolean existsByCorreoAndIdNot(String correo, Long id);

    //JPQL - consulta sobre la entidad (no sobre la tabla), portable a cualquier gestor de base de datos
    @Query("select d from DocenteEntity d " +
            "where lower(d.nombres) like lower(concat('%', :texto, '%')) " +
            "   or lower(d.apellidos) like lower(concat('%', :texto, '%')) " +
            "order by d.apellidos asc")
    List<DocenteEntity> buscarPorNombreOApellido(@Param("texto") String texto);
}
