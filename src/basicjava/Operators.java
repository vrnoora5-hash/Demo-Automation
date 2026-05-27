package basicjava;

public class Operators {

	public static void main(String[] args) {
		// Operators
		int a=10;
		int b=20;
		// Arithmetic operators
System.out.println("Value of a+b="+(a+b));
System.out.println("Value of a-b="+(a-b));
System.out.println("Value of a*b="+(a*b));
System.out.println("Value of a/b="+(a/b));
System.out.println("Value of a%b="+(a%b));
//Relational operators
int v1=25, v2=30;
System.out.println("Value of v1>v2="+(v1>v2));
System.out.println("Value of v1<v2="+(v1<v2));
System.out.println("Value of v1==v2="+(v1==v2));
System.out.println("Value of v1!=v2="+(v1!=v2));
System.out.println("Value of v1>=v2="+(v1>=v2));
System.out.println("Value of v1<=v2="+(v1<=v2));

//Assignment operators
System.out.println(a+=b);// a=a+b 10+20=30 a=30
System.out.println(a-=b);// a=a-b 10-20=-10 a=-10
System.out.println(a*=b);// a=a*b 10*20=200 a=200
System.out.println(a/=b);// a=a/b 10/20=10 a=10

//Logical operators
//A  B  A&&B  A!!B   !A  !B
//0  0    0     0     1   1
//1  0    0     1     0   1
//0  1    0     1     1   0
//1  1    1     1     0   0


String userName="Abc";
String passWord="abc123";
System.out.println((userName=="Abc")&&(passWord=="abc123"));
System.out.println((userName=="abc")||(passWord=="abc123"));
System.out.println(userName=="Abc1");

//Unary operators : ++ -- pre-increment & post-increment
int v3=4;
System.out.println(v3++);//4 5
System.out.println(++v3);//6
System.out.println(v3--);//6
System.out.println(--v3);//4

//Ternary operators
// variable name=condition?expression1:expression2
int c1=10,c2=20;
String s1=c1>c2?"c1 is greater":"c2 is greater";
System.out.println(s1);

//a=10, b=20
//swapping
int a1=20, b1=10;
a=a+b;
b=a-b;
a=a-b;
System.out.println("Value of a after swapping:"+a);
System.out.println("Value of b after swapping:"+b);

int x=25,y=35;
int temp;

temp=x;//0
x=y;//35
y=temp;//25
System.out.println("Value of x after swapping:"+x);
System.out.println("Value of y after swapping:"+y);
	}

}
