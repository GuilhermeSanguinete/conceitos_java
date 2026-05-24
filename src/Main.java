import users.Usuario;
 
public class Main {
    public static void main(String[] args) {
        Usuario user = new Usuario();
        user.setNome("Guilherme");
        user.setEmail("guilherme@gmail.com");
        user.setSenha("12345");
        user.setTelefone("1140028922");

        System.out.println(user.toString());
    }
}
