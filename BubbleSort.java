public class BubbleSort {

	public static void main(String[] args) {
		
		int[] arr = {70,78,71,76,72,75};
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length-i-1; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
//		for(int i=0; i<arr.length; i++) {
//			System.out.print(arr[i] + " ");
//		}
		for(int i: arr) {
			System.out.println(i);
		}

	}

}