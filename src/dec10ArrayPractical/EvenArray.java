package dec10ArrayPractical;

public class EvenArray {

	public void even(int arr[]) {
		System.out.println("even numbers from array are");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.println(arr[i]);

			}
		}
	}

}
