import java.lang.String;
import java.util.*;
public class Caesar{
public static void main(String[] args)
{
int key=5;
Scanner sc=new Scanner(System.in);
System.out.println("Enter first word:");
String s1=sc.nextLine();

char arr1[]=s1.toCharArray();

char Result[]=new char[100];

for (int i=0;i<s1.length();i++){
Result[i]=(char)(arr1[i]+key);
}

for(int i=0;i<s1.length();i++){
System.out.println(Result[i]);
}
}
}