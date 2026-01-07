import java.rmi.Remote; 
import java.rmi.RemoteException; 
import java.rmi.server.UnicastRemoteObject; 
public class EchoImpl extends UnicastRemoteObject implements EchoInterface{ 
public EchoImpl() throws RemoteException{ 
} 
public String echo(String s1) 
{ 
System.out.println("REMOTE SERVICE: Remote Client Request Message is : "+s1); 
return s1; 
} 
} 