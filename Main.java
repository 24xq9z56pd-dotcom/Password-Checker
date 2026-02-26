public class Main {
    public static boolean passwordChecker(String password) {
        if (password == null) {
            System.out.println("Password can't be empty");
            return false;
        }
        if (password.length() < 8) {
            System.out.println("Password has to be greater than 7 numbers");
            return false;
        }
        if (!password.matches(".*[^a-zA-Z0-9].*")) {
            System.out.println("Password must contain special characters");
            return false;
        }
        if(!password.matches(".*[0-9].*")){
            System.out.println("Password must contain numbers");
            return false;
        }
        if (!password.matches(".*[a-z].*")) {
            System.out.println("Password must contain lowercase characters");
            return false;
        }
        if (!password.matches(".*[A-Z].*")) {
            System.out.println("Password must contain uppercase letters");
            return false;
        }
        if (password.matches(".*\\s.*")) {
            System.out.println("Password must not contain white spaces");
            return false;
        }
        return true;
    }
    public static void main(String []args){
        String[] passw = {"Dawb1@ aaa","DAWB1@AAA","DAwb@aaa","Dawb1aaa"};
        for(String pwd:passw){
            System.out.println("Checking: "+ pwd);
            if(passwordChecker(pwd)){
                System.out.println("✅ Valid Password");
            }
            else{
                System.out.println("❌ Invalid Password!");
            }

        }
    }

}