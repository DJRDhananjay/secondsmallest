import java.util.*;
public class Main
{
	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList(Arrays.asList(1,2,4,5,7));
		int min=10;
		int second=10;
		for(int i=0;i<list.size();i++){
		    int num=list.get(i);
		    if(num<min){
		        second=min;
		        min=num;
		    }
		    if(num<second &&num!=min){
		        second=num;
		    }
		}
		System.out.print(second);
		}
	    
	}
