package com.ligaamateur.Spec;

import com.ligaamateur.entity.Usuario;
import org.springframework.data.jpa.domain.Specification;

public class UsuarioEspecificacion {

    public static class UserSearchCreteria{
        private String nombres;
        private String email;
        private String rol;


        public String getNombre(){return nombres;}

        public void setNombre(String nombres){ this.nombres = nombres;}

        public String getEmail(){return email;}

        public  void setEmail(String email){ this.email = email;}

        public String getRol(){return rol;}

        public void setRol(String rol){this.rol =rol;}
    }

    public static Specification<Usuario> hasNombres(String nombres){
        return (root, query, criteriaBuilder) -> nombres == null || nombres.isEmpty()  ? null
                : criteriaBuilder.like(criteriaBuilder.lower(root.get("nombres")), "%" + nombres.toLowerCase() + "%");
    }

    public static Specification<Usuario> hasEmail(String email){
        return (root, query, criterialBuilder) -> email == null || email.isEmpty() ? null
                : criterialBuilder.like(criterialBuilder.lower(root.get("email")), "%" + email.toLowerCase() + "%");
    }

    public static Specification<Usuario> hasRol(String rol) {
        return (root, query, criteriaBuilder) -> rol == null || rol.isEmpty() ? null
                : criteriaBuilder.equal(root.get("role"), rol);
    }











}
