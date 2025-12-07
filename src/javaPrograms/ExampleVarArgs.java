package javaPrograms;

public class ExampleVarArgs {
	static int sum(int... nums) {
		int total =0;
		for(int n :nums) {
			total += n;
		}
		return total;
	}
 public static void main(String args[]) {
	 System.out.println(sum(12,23,3444,556,455,555));
 }
}
