package shop.domain;

/**
 * Абстрактный базовый класс пользователя системы.
 * Демонстрирует наследование и абстракцию (OCP, LSP).
 */
public abstract class AbstractUser {

    private int id;
    private String name;
    private String email;

    public AbstractUser(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + "{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
