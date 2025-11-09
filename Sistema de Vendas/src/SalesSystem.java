import java.util.LinkedList;

public class SalesSystem {

    LinkedList<Product> stockProduct = new LinkedList<>();
    private Integer limitOfStock;
    LinkedList<User> repositoryUsers = new LinkedList<>();
    private Integer limitOfUsers;
    LinkedList<Sales> repositorySales = new LinkedList<>();

    public void singUpProduct(String productName, double price, int quantity) {
        if((limitOfStock - 1) < stockProduct.size()) {
            System.out.println("[ERRO] tamanho do estoque excedido! ");
            return;
        }

        Product product = new Product();
        product.setProduct(productName, price, quantity);
        stockProduct.add(product);
        System.out.println("Produto cadastrado: " + product.getProductName());
    }
    
    public void singUpUser(String username, String password) {
        if(repositoryUsers.size() > limitOfUsers) {
            System.out.println("[ERRO] quantidade de usuários excedida! ");
            return;
        }
        
        User user = new User();
        user.setId();
        user.setUsername(username);
        user.setPassword(password);
        repositoryUsers.add(user);
        System.out.println("Usuario cadastrado: " + user.getUsername());
    }
    
    public void loginUser(String username, String password) {
        boolean userFound = false;
        
        for(User user : repositoryUsers) {
            /*if(user.getActive() == true){
                System.out.println("Usuário ");
            }*/
            if(user.getUsername().equals(username) && user.getPassword().equals(password)) {
                user.setActive(true);
                userFound = true;
                System.out.println("Usuario logado: " + user.getUsername());
                break;
            }
        }
        if(!userFound) {
            System.out.println("[ERRO] USUÁRIO INVLIDO!");
        }
    }
    
    public void sellProduct(int id, int quantity) {
        boolean productFound = false;
        
        for(Product product : stockProduct) {
            if(product.getProductID() == id && product.getProductQuantity() >= quantity) {
                product.setProductQuantity(product.getProductQuantity() - quantity);
                productFound = true;
                System.out.println("VENDA REALIZADA!");
                Sales sale = new Sales();
                sale.setSoldProduct(product.getProductName());
                sale.setQuantitySoldProduct(quantity);
                sale.setValorTotalsold(product.getProductPrice() * quantity);
                repositorySales.add(sale);
                System.out.println("Valor da venda: " + sale.getValorTotalsold());
                System.out.println("Produto atualizado:  " + product.getProductName() + " | Quantidade: " + product.getProductQuantity());
            }
        }
        
        if(!productFound) {
            System.out.println("[ERRO] PRODUTO INDISPONIVEL!");
        }
    }

    public void getTotalSales() {
        System.out.println("\nVENDAS...");

        if (repositorySales.isEmpty()) {
            System.out.println("Nenhuma venda foi realizada!");
            return;
        }else{
            double soma = 0;
            System.out.println("Quantidade total de vendas: " + repositorySales.size());
            for(Sales sale : repositorySales) {
                soma += sale.getValorTotalsold();
            }
            System.out.println("O valor total vendido: " + soma);
            

        }
    }


    /* public void setRepositorySalesLimit(int limitOfSales) {
         System.out.println("Estoque com capacidade para " +  limitOfStock + " proddutos!");
         this.limitOfSales = limitOfSales;
     }*/
    public void setStockProductLimit(int limitOfStock) {
        System.out.println("Estoque com capacidade para " + limitOfStock + " proddutos!");
        this.limitOfStock = limitOfStock;
    }

    public void setRepositoryUsersLimit(int limitOfUsers) {
        System.out.println("Sistema com capacidade para " + limitOfUsers + " usuários!");
        this.limitOfUsers = limitOfUsers;
    }
    
    public void getTotalProducts() {
        System.out.println("\nPRODUTOS CADASTRADOS...");

        if (stockProduct.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
            return;
        }
        
        for (Product product : stockProduct) {
            System.out.println("Id: "+ product.getProductID() +" | Nome: " + product.getProductName() + " | Preço: " + product.getProductPrice() + " | Quantidade disponível: " + product.getProductQuantity());
        }
    }

    /*public void getTotalUsers() {
        System.out.println("\nUSUÁRIOS CADASTRADOS...");

        if (repositoryUsers.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado!");
            return;
        }

        for (Object user : repositoryUsers) {
            System.out.println("Hello World");
        }
    }*/
}
