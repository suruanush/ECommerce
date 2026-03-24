@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired UserRepo repo;
    @Autowired JwtUtil jwt;

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = repo.findByUsername(user.username).orElseThrow();
        if(u.password.equals(user.password)) {
            return jwt.generate(user.username);
        }
        throw new RuntimeException("Invalid");
    }
}