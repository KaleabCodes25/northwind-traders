package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/northwind";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "yearup26";

    public static void main(String[] args) throws SQLException {

        DataSource dataSource = createDataSource();
        Scanner scanner = new Scanner(System.in);

        SupplierDao supplierDao = new SupplierDao(dataSource);
        System.out.println("Show supplier with this id!");
        int id = scanner.nextInt();

        Supplier found = supplierDao.getById(id);
        System.out.println(found);


    }


    private static DataSource createDataSource() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl(URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);
        return dataSource;
    }
}
