package MultiThreading_refCode;

public class OwnThread implements A, B, C, Runnable {

	@Override
	public synchronized void run() {
		for (int i = 1; i <= 150; i++) {
			System.out.println("run method --> " + i);
//			try {
//				Thread.sleep(100);
//			} catch (InterruptedException e) {
//
//			}
		}

	}

	@Override
	public synchronized void m3() {
		for (int i = 51; i <= 250; i++) {
			System.out.println("m3 method --> " + i);
//			try {
//				Thread.sleep(300);
//			} catch (InterruptedException e) {
//
//			}
		}

	}

	@Override
	public synchronized void m2() {
		for (int i = 101; i <= 350; i++) {
			System.out.println("m2 method --> " + i);
//			try {
//				Thread.sleep(50);
//			} catch (InterruptedException e) {
//
//			}
		}

	}

	@Override
	public synchronized void m1() {
		for (int i = 151; i <= 400; i++) {
			System.out.println("m1 method --> " + i);
//			try {
//				Thread.sleep(300);
//			} catch (InterruptedException e) {
//
//			}
		}

	}

}
