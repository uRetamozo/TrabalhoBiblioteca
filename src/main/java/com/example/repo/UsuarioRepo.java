package com.example.repo;

import com.example.model.Usuario;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class UsuarioRepo {

    public void salvar(Usuario usuario) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(usuario);
        em.getTransaction().commit();
        em.close();
    }

    public Usuario buscar(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Usuario usuario = em.find(Usuario.class, id);
        em.close();
        return usuario;
    }

    public List<Usuario> listar() {
        EntityManager em = HibernateUtil.getEntityManager();
        TypedQuery<Usuario> q = em.createQuery("from Usuario", Usuario.class);
        List<Usuario> lista = q.getResultList();
        em.close();
        return lista;
    }

    public void remover(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Usuario usuario = em.find(Usuario.class, id);

        if (usuario != null) {
            em.getTransaction().begin();
            em.remove(usuario);
            em.getTransaction().commit();
        }

        em.close();
    }
}