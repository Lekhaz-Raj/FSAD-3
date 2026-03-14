package com.klu.fsad.exam;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

public static void main(String[] args) {

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

/* INSERT SAMPLE DATA */

session.save(new Product("Laptop","Gaming Laptop",90000,10));
session.save(new Product("Phone","Android Phone",20000,50));
session.save(new Product("Tablet","Android Tablet",30000,20));
session.save(new Product("Monitor","LED Monitor",15000,15));
session.save(new Product("Keyboard","Mechanical Keyboard",5000,30));

System.out.println("\nData Inserted\n");

/* ========================= */
/* 1. RETRIEVE ALL PRODUCTS  */
/* ========================= */

System.out.println("All Products:");

Query<Product> q1 = session.createQuery("from Product", Product.class);
List<Product> list1 = q1.list();

for(Product p : list1)
{
System.out.println(p);
}

/* ========================= */
/* 2. SORTING ASCENDING      */
/* ========================= */

System.out.println("\nSorted by Price ASC:");

Query<Product> q2 = session.createQuery("from Product order by price asc", Product.class);
List<Product> list2 = q2.list();

for(Product p : list2)
{
System.out.println(p);
}

/* ========================= */
/* 3. SORTING DESCENDING     */
/* ========================= */

System.out.println("\nSorted by Price DESC:");

Query<Product> q3 = session.createQuery("from Product order by price desc", Product.class);
List<Product> list3 = q3.list();

for(Product p : list3)
{
System.out.println(p);
}

/* ========================= */
/* 4. PAGINATION             */
/* ========================= */

System.out.println("\nPagination (First 3 Records):");

Query<Product> q4 = session.createQuery("from Product", Product.class);

q4.setFirstResult(0);
q4.setMaxResults(3);

List<Product> list4 = q4.list();

for(Product p : list4)
{
System.out.println(p);
}

/* ========================= */
/* 5. AGGREGATE FUNCTIONS    */
/* ========================= */

Query<Long> q5 = session.createQuery("select count(*) from Product", Long.class);
Long count = q5.uniqueResult();

System.out.println("\nTotal Products: " + count);

Query<Double> q6 = session.createQuery("select min(price) from Product", Double.class);
System.out.println("Minimum Price: " + q6.uniqueResult());

Query<Double> q7 = session.createQuery("select max(price) from Product", Double.class);
System.out.println("Maximum Price: " + q7.uniqueResult());

/* ========================= */
/* 6. FILTER BY PRICE RANGE  */
/* ========================= */

System.out.println("\nProducts between 10000 and 50000:");

Query<Product> q8 = session.createQuery(
"from Product where price between 10000 and 50000",
Product.class
);

List<Product> list5 = q8.list();

for(Product p : list5)
{
System.out.println(p);
}

/* ========================= */
/* 7. LIKE QUERIES           */
/* ========================= */

System.out.println("\nNames starting with 'L':");

Query<Product> q9 = session.createQuery(
"from Product where name like 'L%'",
Product.class
);

List<Product> list6 = q9.list();

for(Product p : list6)
{
System.out.println(p);
}

tx.commit();
session.close();

}

}