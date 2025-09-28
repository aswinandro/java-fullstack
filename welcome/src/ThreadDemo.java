class Thread1 extends Thread {

	public void run()
	{
		System.out.println("I'm a Thread");
	}
}

public class ThreadDemo{
	public static void main (String[] args) {
		Thread1 t = new Thread1();
		t.start();
	}
}




