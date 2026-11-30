package MultiThreading_refCode;

public class MyThread extends Thread {

	@Override
	public void run() {
		for (int i = 1; i <= 100; i++) {
			System.out.println("run method --> " + i);
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {

			}
		}
	}

	public void m1() {
		for (int i = 111; i <= 211; i++) {
			System.out.println("m1 method --> " + i);
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {

			}
		}
	}
}
