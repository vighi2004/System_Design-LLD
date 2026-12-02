//Making Application of logging handler log,error,critical.
public class LoggingHandler {
    abstract static class LogHandler{
        LogHandler nextHandler;
        public LogHandler(){
             this.nextHandler=null;
        }
        void setHandler(LogHandler next){
             nextHandler=next;
        }
        abstract void stage(String name,String message);
    }
    public static class info extends LogHandler{
        public info(){

        }
       @Override 
       void stage(String name, String message) {
           if(name.equals("INFO")){
              System.out.println("[ "+ name + " ] "+message);
              System.out.println("Saved message to log file...");  
           }
           else{
                nextHandler.stage(name, message);
           }
       }
    }
    public static class error extends LogHandler{
       public error(){
       } 
       @Override 
       void stage(String name, String message) {
           if(name.equals("ERROR")){
              System.out.println("[ "+ name + " ] "+message);
              System.out.println("ERROR saved to log file...");
              System.out.println("Administrator email sent");  
           }
           else{
                nextHandler.stage(name, message);
           }
       }
    }
    public static class critical extends LogHandler{
        public critical(){

        }
       @Override 
       void stage(String name, String message) {
           if(name.equals("CRITICAL")){
              System.out.println("[ "+ name + " ] "+message);
              System.out.println("CRITICAL saved to log file...");
              System.out.println("Administrator email sent");
              System.out.println("Emergency alert triggered");
           }
           else{
                throw new IllegalArgumentException("Unsupported logging severity");
           }
       }
    }
    
 public static void main(String[] args) {
    LogHandler l=new info();
    LogHandler e=new error();
    LogHandler c=new critical();
    l.setHandler(e);
    e.setHandler(c);   
    l.stage("INFO", "Application started");
    l.stage("ERROR", "Database connection failed");
    l.stage("CRITICAL", "Payment service crashed"); 
    l.stage("WARNING", "disk space finishing!!!"); 
 }   
}
