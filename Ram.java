class Box{
	private int x;
    private int y;
	
	void fun1(){
		x=12;
		y=15;
	}
	void fun2(){
		System.out.println(x);
		System.out.println(y);
	}
	
}


class Ram{
	public static void main(String[] args){
	Box B1=new Box();
	B1.fun2();
	B1.fun1();
	B1.fun2();
}
}