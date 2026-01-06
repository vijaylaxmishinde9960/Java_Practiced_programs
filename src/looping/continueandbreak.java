package looping;

public class continueandbreak {

	public static void main(String[] args) {
		for(int j =1;j<=3;j++) {
			for(int i=1;i<=3;i++) {
				if(j==2) {
					continue;
				} 
				else {
					System.out.println("hello");
					break;
				}
			}
		}

	}

}
