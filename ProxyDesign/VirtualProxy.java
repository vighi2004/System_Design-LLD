package ProxyDesign;
public class VirtualProxy{
   public  interface IDisplay{
        public void display();
    }
    public static class IDisplayService{
        String path;
        public IDisplayService(String path){
            this.path=path;
        }
        public void display(){
          System.out.println("This answer is fetching  is ready service :"+path);
        }
    }
    public static class ImageProxy implements IDisplay{
        String path;
        IDisplayService ids;
        public ImageProxy(String path){
            this.path=path;
        } 
        @Override
        public void display() {
            if(ids==null){
                System.out.println("---Doin heavy operation!!");
                ids=new IDisplayService(path);
            }
            ids.display();
        }
    }
    public static void main(String[] args) {
        System.out.println("---Virtual proxy---");
        IDisplay ds=new ImageProxy("I need image of cat");
        ds.display();
    }
}