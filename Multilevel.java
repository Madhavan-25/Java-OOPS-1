import java.io.*;
class Multilevel2{
public int a,b,c;
public void initialize(){
a=10;
b=15;
}
public void add(){
c=a+b;
System.out.println(c);
}
}
class myclass extends Multilevel2{
public void sub(){
c=b-a;
System.out.println(c);
}
}
class myclass2 extends myclass{
public void multiple(){
c=a*b;
System.out.println(c);
}
}
class Multilevel{
public static void main(String []args){
myclass2 s1=new myclass2();
s1.initialize();
s1.add();
s1.sub();
s1.multiple();
}
}

