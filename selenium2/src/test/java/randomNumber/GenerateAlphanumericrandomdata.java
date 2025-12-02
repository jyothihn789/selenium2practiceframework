package randomNumber;

public class GenerateAlphanumericrandomdata {

	public static void main(String[] args) {
		int n=10;
		String alphanum = "ABCDEFGHIJKabcdefghi123456789";
		//Create string buffer size of alphanummeric string
		StringBuilder sb=new StringBuilder(n);
		for(int i=0;i<n;i++) {
	    //generate a random number b/n 0 to alphanumeric 
			int index = (int)(alphanum.length()*Math.random());
			sb.append(alphanum.charAt(index));
		}
		System.out.println(sb);

	}

}
