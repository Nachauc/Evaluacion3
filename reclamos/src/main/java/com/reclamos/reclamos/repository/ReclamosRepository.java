package com.reclamos.reclamos.repository;


import com.reclamos.reclamos.model.Reclamos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReclamosRepository  extends JpaRepository<Reclamos, Long> {


}
