@Entity
public class User {
    @Id @GeneratedValue
    public Long id;
    public String username;
    public String password;
}