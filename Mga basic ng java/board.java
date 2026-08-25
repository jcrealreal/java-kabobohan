
class parts {
     String board;
     int size; 
    
    parts(String b, int s){
        board = b;
        size  = s;
    }
    void output(){
        System.out.println("type  " + board);
        System.out.println("size " + size);
        
        
    }
    
}
public class Main
{
	public static void main(String[] args) {
       parts car1  = new parts("board" ,1);
       car1.output();
		  
	}
}
