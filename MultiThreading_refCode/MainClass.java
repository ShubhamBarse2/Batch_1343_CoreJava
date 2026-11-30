package MultiThreading_refCode;

public class MainClass {

	public static void main(String[] args) {

//		MyThread t = new MyThread();
//		t.start();
//		t.m1();

		OwnThread ot = new OwnThread();
		Thread t = new Thread(ot);
		t.start();
		ot.m1();
		ot.m2();
		ot.m3();

	}

}
