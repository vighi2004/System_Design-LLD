//file application which follws strategy design pattern + factory pattern.

package Practice;
import java.util.HashMap;
public class FileApp {
    interface filesystem{
        void execute(String name);
    }
    public static class open implements filesystem{
         @Override 
          public void execute(String name){
              System.out.println("file "+name+" is opened");
          }
          
        }
    public static class save implements filesystem{
        @Override 
        public void  execute(String name){
            System.out.println("file "+name+" is saved");
        }
        
    }
    public static class delete implements filesystem{
        @Override 
        public void execute(String name){
            System.out.println("file "+name+" is deleted");
        }
         
    }
    public static class copy implements filesystem{
        @Override 
        public void execute(String name){
            System.out.println("file "+name+" is copied");
        }
        
    }
    //new feature 
    public static class compress implements filesystem{
        @Override 
        public void execute(String name){
            System.out.println("file "+name+" is compress");
        }
        
    }
    public static class factory{
         HashMap<String, filesystem> map = new HashMap<>();
         public void register(String task, filesystem op) {
            map.put(task.toLowerCase(), op);
          }
         public void performOperation(String task,String name){
            if(map.containsKey(task.toLowerCase())){
                filesystem fl=map.get(task.toLowerCase());
                fl.execute(name);
            }
            else{
             throw new IllegalArgumentException("Invalid task: " + task);
            }
         }
    }
    public static void main(String[] args) {
        factory app=new factory();
        app.register("open", new open());
        app.register("save", new save());
        app.register("delete", new delete());
        app.register("copy", new copy());
        app.performOperation("open", "report.pdf");
        app.performOperation("copy", "report.pdf");
        //new feature added compresss.
        app.register("compress", new compress());
        app.performOperation("compress", "report.pdf");
        //error 
        app.performOperation("edit", "vighi.pdf");
      
    }
}
