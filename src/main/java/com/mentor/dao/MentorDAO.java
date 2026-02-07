package com.mentor.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mentor.entity.Mentor;
import com.mentor.util.HibernateUtil;

public class MentorDAO {

    // CREATE
    public void saveMentor(Mentor mentor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(mentor);

        tx.commit();
        session.close();
        System.out.println("Mentor saved successfully");
    }

    // READ BY ID
    public Mentor getMentorById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Mentor mentor = session.get(Mentor.class, id);
        session.close();
        return mentor;
    }

    // READ ALL
    public List<Mentor> getAllMentors() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Mentor> list = session.createQuery("from Mentor", Mentor.class).list();
        session.close();
        return list;
    }

    // UPDATE
    public void updateMentor(Mentor mentor) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.merge(mentor);

        tx.commit();
        session.close();
        System.out.println("Mentor updated successfully");
    }

    // DELETE
    public void deleteMentor(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Mentor mentor = session.get(Mentor.class, id);
        if (mentor != null) {
            session.remove(mentor);
            System.out.println("Mentor deleted successfully");
        } else {
            System.out.println("Mentor not found");
        }

        tx.commit();
        session.close();
    }
}
