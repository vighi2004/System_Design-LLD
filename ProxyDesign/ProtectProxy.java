package ProxyDesign;

import java.util.HashMap;

public class ProtectProxy {
    public static class userInfo{
        HashMap<String,String> data=new HashMap<>();
        {
        data.put("vighnesh4","Takke@11");
        data.put("rakesh","BlueNeck");
        data.put("gaurav","NickFury");
        data.put("vaibhav","BroTakke");
        }
        public boolean isPremium(String user,String password){
            if(data.containsKey(user)){
                String pass=data.get(user);
                if(password.equalsIgnoreCase(pass)){
                    return true;
                }
            }
            return false;
        }
    }
    interface IDocReader{
         public void unlockPDF();
    }
    public static  class RealDocument{
        String  name;
        public RealDocument(String name){
            this.name=name;
        }
        public void unlockPDF(){
            System.out.println("welcome "+name+" back to premium you can access premium and are new tools!! ");
        }
    }
    public static class protectProxy implements IDocReader{
        String user;
        userInfo info;
        RealDocument RD;
        String password;
        boolean check;
        public protectProxy(String user,String password){
            this.user=user;
            this.password=password;
             this.info=new userInfo();
        }
       
        @Override 
        public void unlockPDF(){
            check=info.isPremium(user,password);
            if(check){
               RD=new RealDocument(user);
                RD.unlockPDF();
            }
            else{
                System.out.println("Sorry you cannot access pdf due to not our premium member! To unlock rs 99 pay!!");
            }
           
        }
    }

    public static void main(String[] args) {
        System.out.println("--protect proxy---");
       IDocReader id=new protectProxy("vighnesh", "Takke@11");
       id.unlockPDF();
    }
}
