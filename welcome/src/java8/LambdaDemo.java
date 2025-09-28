package java8;

@FunctionalInterface

interface Phone{
	void call();
}

//class AndroidPhone implements Phone{
//	@Override
//	public void call() {
//		System.out.println("Calling");
//	}
//	
//}

public class LambdaDemo {
	public static void main(String args[]) {
//		Phone p = new Phone() {
//			public void call() {
//				System.out.println("Calling");
//			}
//		};
		Phone p = (int no) -> System.out.println("Calling: "+ no);
		p.call(9999)
	}
	

}
