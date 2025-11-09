public class User {
    private Integer id;
    private String username;
    private String password;
    private Integer newId = 1;
    private Boolean active = false;

    public Integer getId() {
        return id;
    }

    public void setId() {
        this.id = newId++;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
    