import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class userClassHibernate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    // Required by Hibernate
    public userClassHibernate() {
    }

    // Constructor for creating new object
    public userClassHibernate(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    // Optional: Usually not used with IDENTITY
    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}