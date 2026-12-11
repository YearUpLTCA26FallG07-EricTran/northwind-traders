package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

public class Program {

    public static void main(String[] args) {

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");

        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

    }

}
