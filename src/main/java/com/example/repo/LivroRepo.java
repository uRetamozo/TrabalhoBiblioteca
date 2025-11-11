package com.example.repo;

import com.example.model.Livro;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class LivroRepo {

    public void salvar(Livro livro) {
        EntityManager em = HibernateUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(livro);
        em.getTransaction().commit();
        em.close();
    }

    public Livro buscar(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Livro livro = em.find(Livro.class, id);
        em.close();
        return livro;
    }

    public List<Livro> listar() {
        EntityManager em = HibernateUtil.getEntityManager();
        TypedQuery<Livro> q = em.createQuery("from Livro", Livro.class);
        List<Livro> lista = q.getResultList();
        em.close();
        return lista;
    }

    public void remover(Long id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Livro livro = em.find(Livro.class, id);

        if (livro != null) {
            em.getTransaction().begin();
            em.remove(livro);
            em.getTransaction().commit();
        }

        em.close();
    }
}