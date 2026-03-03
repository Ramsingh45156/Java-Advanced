class First{
public static void main(String[] agrs){
	System.out.println("I Am main Class");
	fun1();
	fun2();
	Box.fun1();
	Box.fun2();
	
}
static void fun1(){
	System.out.println("Fun1");
}

static void fun2(){
	System.out.println("Fun2");
}
}

class Box{
	static void fun1(){
	System.out.println("Class Box Fun1");
}

	static void fun2(){
		System.out.println("class Box Fun2");
}
}

