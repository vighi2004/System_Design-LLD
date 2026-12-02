//Studying composite design pattern on Files system.
import java.util.ArrayList;
public  class CompositeDesign{
public interface filesystem {
    public void ls();
    public void openAll();
    public int getSize();
    public filesystem cd(String name);
    public String getName();
    public boolean isFolder();
}

//leaf :file
static class file implements filesystem{
    String name;
    int size;
    public file(String name,int size){
        this.name=name;
        this.size=size;
    }
    @Override 
    public void ls(){
        System.out.println(name);
    }
    @Override 
    public int getSize(){
        return size;
    }
    @Override 
    public filesystem cd(String s){
        return null;
    }
    public String getName(){
        return name;
    }
    public boolean isFolder(){
        return false;
    }
    public void openAll(){
        System.out.println("   |");
        System.out.println("    --file:"+name);
    }
}
static class folder implements filesystem{
    String name;
    ArrayList<filesystem> list=new ArrayList<>();
    public folder(String name){
        this.name=name;
    }
    public void add(filesystem item){
        list.add(item);
    }
    @Override 
    public void ls(){
       for(int i=0;i<list.size();i++){
          list.get(i).openAll();
       }  
    }
    @Override 
    public void openAll(){
        System.out.println("folder name:"+name);
        for(int i=0;i<list.size();i++){
            list.get(i).openAll();
        }
    } 
    @Override
    public int getSize(){
       int total=0;
       for(int i=0;i<list.size();i++){
          total+=list.get(i).getSize();
       } 
       return total;
    } 


    @Override 
    public filesystem cd(String target){
        for(int i=0;i<list.size();i++){
         if(list.get(i).isFolder() && list.get(i).getName()==target){
            return list.get(i);
          }
        }
        return null;
    }
    @Override 
    public String getName(){
        return name;
    }

    @Override 
    public boolean isFolder(){
        return true;
    }
}  
public static void main(String args[]){
    

     folder root=new folder("root");
     root.add(new file("file1.txt", 1));
     root.add(new file("file2.txt", 1));

     folder docs =new folder("Docs");
     docs.add(new file("resume.pdf", 2));
     docs.add(new file("notes.txt", 2));
     root.add(docs);

     folder images=new folder("images");
     images.add(new file("photo.png", 10));
     root.add(images);
     System.out.println("----opening all -----");
     root.openAll();  
     System.out.println();
     System.out.println("--listing docs---");
     docs.ls();

     System.out.println();
     System.out.println("size from root---");
     System.out.print(root.getSize());

}
}
