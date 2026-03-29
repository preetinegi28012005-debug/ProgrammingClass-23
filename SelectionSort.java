public class SelectionSort {

	public static void main(String[] args) {
		
		
		int[] arr = {6,3,0,1,2,3,0,4};
		
		for(int i=0; i<arr.length; i++) {
			int min=i;
			for(int j=i; j<arr.length; j++) {
				if(arr[j] < arr[min]) {
					min = j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}
for(int i: arr) {
	System.out.print(i + " ");
}

}

}