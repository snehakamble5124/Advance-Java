
import java.net.*;
public class urlclass{
	
    public static void testProtocol(String url){
	  try{
			URL u=new URL(url);
			System.out.println(u.getProtocol()+"  is supported");
			System.out.println("hii");
		}
		catch(MalformedURLException e){
		}
	}
	
    public static void main(String[] args){
        try {
		URL hp=new URL("http://www.yahoo.com:80/index");
		System.out.println(hp.getProtocol());
		System.out.println(hp.getPath());
		System.out.println(hp.getHost());
		System.out.println(hp.getFile());
		System.out.println(hp.getPort());
		}
		catch(MalformedURLException e){
		}
		
		testProtocol("http://www.google.com");
		
	}
}
