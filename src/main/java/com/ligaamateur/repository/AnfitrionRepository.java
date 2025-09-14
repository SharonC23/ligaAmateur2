package com.ligaamateur.repository;

import com.ligaamateur.entity.Anfitrion;
import com.ligaamateur.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnfitrionRepository extends JpaRepository<Anfitrion, Long> {
    public Anfitrion findByemail(String email);
}
