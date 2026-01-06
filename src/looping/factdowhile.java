package looping;

public class factdowhile {

	public static void main(String[] args) {
		int n=5 ;
		int m=3;
		int fact =1;
		int factm=1;
		int i=1;
		do {
			fact = fact*i;
			i++;
		}while(i<=n);
		i=1;
		do {
			factm=factm*i;
			i++;
		}while(i<=m);
		System.out.println(fact);
		System.out.println(factm);

	}

}
