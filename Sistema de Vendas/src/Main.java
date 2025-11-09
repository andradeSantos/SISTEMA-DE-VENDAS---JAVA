public class Main {
    public static void main(String[] args) {
        SalesSystem ss = new SalesSystem();
        ss.setRepositoryUsersLimit(1);
        ss.singUpUser("admin", "123");
        /*ss.singUpUser("user1", "123");
        ss.singUpUser("user2", "123");*/
        ss.loginUser("admim", "123");
        ss.loginUser("admin", "123");
        ss.setStockProductLimit(2);
        ss.getTotalProducts();
        ss.singUpProduct("Macarrão", 3.5, 10);
        ss.singUpProduct("Perâ", 1, 4);
        ss.singUpProduct("Leite", 7, 4);
        ss.getTotalProducts();
        ss.sellProduct(1,8);
        ss.sellProduct(1,1);
        ss.getTotalSales();
    }
}
