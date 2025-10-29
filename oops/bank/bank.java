package oops.bank;
class Account {
    public String name;
    protected String email;
    private String password;

    //getters and setters to access private 
    public String getPassword(){
        return this.password;
    }

    public void setPassword(String pass){
        this.password = pass;
    }

}

public class bank {
    public static void main (String arg []){
        Account account1 = new Account();
        account1.name = "vaishnai";
        account1.email = "";
        account1.setPassword("vaishnavi");
        System.out.println(account1.getPassword());
    }
}        

    

