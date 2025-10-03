package org.example.presentation;
import org.example.dao.DaoImpl;
import  org.example.dao.IDao;
import org.example.metier.IMetier;
import org.example.metier.MetierImpl;

import java.io.File;
import java.lang.reflect.Method;
import java.util.Scanner;

public class Presentation2 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(new File("config.txt"));
        String daoClassName = scanner.nextLine();

        Class<?> cDao = Class.forName(DaoImpl.class.getName());
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        String metierClassName = scanner.nextLine();
        Class<?> cMetier = Class.forName(MetierImpl.class.getName());
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

        Method setDaoMethod = cMetier.getMethod("setDao", IDao.class);
        setDaoMethod.invoke(metier, dao);

        System.out.println("Résultats = " + metier.calcul());

        scanner.close();
    }
}
