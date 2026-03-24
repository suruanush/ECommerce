public interface UserRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

public interface ProductRepo extends JpaRepository<Product, Long> {}