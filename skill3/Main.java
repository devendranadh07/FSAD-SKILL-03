import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Insert sample data
        session.save(new Product(){{
            setName("Phone"); setDescription("Electronics"); setPrice(20000); setQuantity(10);
        }});
        session.save(new Product(){{
            setName("Laptop"); setDescription("Electronics"); setPrice(50000); setQuantity(5);
        }});
        session.save(new Product(){{
            setName("Mouse"); setDescription("Accessories"); setPrice(500); setQuantity(50);
        }});

        tx.commit();

        // Sorting ASC
        List<Product> asc = session.createQuery("from Product order by price asc").list();
        // Sorting DESC
        List<Product> desc = session.createQuery("from Product order by price desc").list();

        // Pagination
        List<Product> page1 = session.createQuery("from Product").setFirstResult(0).setMaxResults(3).list();

        // Aggregates
        Long count = (Long) session.createQuery("select count(*) from Product").uniqueResult();

        System.out.println("Total Products: " + count);

        session.close();
        factory.close();
    }
}