//notification creating different chnannls and users.
package Practice;
import java.util.ArrayList;

public class NotificationSystem {
    interface Iobserver{
         void update(String m);
    }
    public static class User implements  Iobserver{
        String name;
        channel YT; 
        public User(String name,channel YT){
           this.name=name;
           this.YT=YT;
         }
         @Override 
         public void update(String message){
               System.out.println(name+" Recieved Noftification from "+YT.YTchannel+" message: "+message);
         }
    }
    interface IChannel{
        public void Subscribe(User name);
        public void UnSubscribe(User name);
        public void notifying(String message);
    }
    public static class channel implements IChannel{
        String  YTchannel;
        User name;
        Iobserver io;
        ArrayList<Iobserver> list=new ArrayList<>();
        public channel(String YTchannel){
              this.YTchannel=YTchannel;
        }
        @Override 
        public void Subscribe(User name){
        list.add(name);
         System.out.println(name.name+" has succesfully Subscribe to channel "+YTchannel);   
        }
        @Override 
        public void UnSubscribe(User name){
            list.remove(name);
            System.out.println(name.name+" has succesfully unSubscribe to channel "+YTchannel); 
        }
        @Override 
        public void notifying(String message){
            System.out.println("Notifying users of channel "+YTchannel);
            for(int i=0;i<list.size();i++){
                list.get(i).update(message);
            }
        }
    }
    public static void main(String[] args) {
        //client
        channel c1=new channel("APNA-COLLEGE");
        User user1=new User("Vighnesh",c1);
        User user2=new User("parth",c1);
        User user3=new User("sai",c1);
        c1.Subscribe(user1);
        c1.Subscribe(user2);
        c1.Subscribe(user3);
        c1.notifying("NEW YT COURSE FREE DSA WITH C++");
        c1.UnSubscribe(user3);
        c1.notifying("NEW Yt course launch system design!!!");
    }
}
