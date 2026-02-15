class Fact{
	public static void main(String[] args){
		int result = 1;
		for(int i = 1; i<3; i++){
			result += i * result;
		}
		System.out.println(result);
	}
}