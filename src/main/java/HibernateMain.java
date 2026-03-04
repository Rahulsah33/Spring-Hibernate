import org.hibernate.Session;

public class HibernateMain {

    public static void main (String args []) {

        Session session = HibernateUtils.getSession();

        try {
            userClassHibernate user = new userClassHibernate("Rahul");
            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();

            System.out.println("User Saved" + user.getId() );

        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            HibernateUtils.close ();
        }
    }
}
