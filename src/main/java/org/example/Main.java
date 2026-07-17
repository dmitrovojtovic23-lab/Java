package org.example;

import org.example.entities.CategoryEntity;
import org.example.utils.HibernateHelper;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hibernate");
    try (var session = HibernateHelper.getSession()){
        session.beginTransaction();
//        CategoryEntity cat =
//                new CategoryEntity("Морозиво");
//        session.persist(cat);
        var list = session.createQuery("from CategoryEntity ",
                CategoryEntity.class).getResultList();
        for (var item : list)
            System.out.printf("%d\t%s\n",item.getId(),item.getName());
        session.getTransaction().commit();
    }
    catch (Exception e) {
        System.out.println("Помилка"+e.getMessage());
    }
    }

}
