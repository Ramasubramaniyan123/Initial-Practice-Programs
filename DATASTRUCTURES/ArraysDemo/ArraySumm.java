class ArraySumm {
    public static void main(String[] args) {
        int[] iarr = {1,2,3,4,5};
        long[] larr = {1,2,3,4,5};
        double[] darr = {1,2,3,4,5};
	System.out.println("intarr = " +arrSum(iarr));
        System.out.println("longarr = " +arrSum(larr));
        System.out.println("doublearr = " +arrSum(darr));
    }

   static int arrSum(int[] arr) {
        int sum = 0;
        for (int x : arr){
            sum += x;
	}
        return sum;
    }

   static long arrSum(long[] arr) {
        long sum = 0;
        for (long x : arr){
            sum += x;
	}
        return sum;
    }

   static double arrSum(double[] arr) {
        double sum = 0;
        for (double x : arr){
            sum += x;

	}
        return sum;
    }
}
