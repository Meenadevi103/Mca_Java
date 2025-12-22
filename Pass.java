import java.util.Scanner;
class UDE extends Exception{
    String password;
    public UDE(){
        password="UNKNOWN ERROR";
    }
    public UDE(String s){
        password=s;
    }
    public String showError(){
        return password;
    }

}
class Pass{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        String pas=sc.nextLine();
        try {
        if(pas.length()<8){
            throw new UDE("Password should be 8 charcters");
        }
        boolean isAlphaNumeric = true;
        boolean sym = true;
        for (int i = 0; i < pas.length(); i++) {
            char ch = pas.charAt(i);
        
            if (((ch >= 'A' && ch <= 'Z') ||
                  (ch >= 'a' && ch <= 'z') ||
                  (ch >= '0' && ch <= '9'))) {
        
                isAlphaNumeric = false;
                continue;
            }
            if (ch=='*'||ch=='&'||ch=='@'||ch=='!'){
                sym=false;
            }
            else{
                throw new UDE("Password must be alphanumeric&& symbols");
            }
        }
        
        else if (!isAlphaNumeric) {
            throw new UDE("Password must be alphanumeric");
        }
    }
        catch(UDE p){
            System.out.println(p.showError());
        }

    }
}