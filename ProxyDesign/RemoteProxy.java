package ProxyDesign;

public  class RemoteProxy {
    public interface IDataService{
       public void fetch();
    }
    public static class DataService implements IDataService{
       @Override 
       public void fetch(){
         System.out.println("Dog.png");
       }
    }
    public static class RemoteProxy1 implements IDataService{
        DataService ds;
        String data;
        public RemoteProxy1(String data){
            this.data=data;
        }
        @Override 
       public void fetch(){
         System.out.println("user prompt: "+data);
         System.out.println("---providng user output---");
         if(ds==null){
            ds=new DataService();
         }
         ds.fetch();
       }
    }
    public static void main(String[] args) {
        IDataService ids=new RemoteProxy1("Provide Dog image?");
        ids.fetch();
    }
}
