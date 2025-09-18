class staticProgam
{
	static int a=10;
    static void play(){
        System.out.println("palying cricket");
    }
    void test(){
        System.out.println("testing ");
    }
	
	//static {
		//int a=10;
		//}
	public static void main(String[] args){
        staticProgam sp=new staticProgam();
        sp.test();
		System.out.println(staticProgam.a);
        staticProgam.play();
	}
	
}