public class User {
    private String name;
    private String email;
    private int age;

    public String User(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;

        return "Usuário cadastrado com sucesso";
    }

}
