

public class trackingArray {
    public static void changeArr(int arr[], int i, int val){
        //base case
        if(i == arr.length){
            printArr(arr);
            return;
        }
        //recursion 
        arr[i] = val;
        changeArr(arr, i+1, val+1);
        arr[i] = arr[i] - 2;
    }

    public static void printArr(int arr[]) {
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i] +" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        changeArr(arr, 0,1);
        printArr(arr);


    }
        
    }

    

// //Understanding the Code Execution (Dry Run)
// The function changeArr(arr, 0, 1) is called in main().
// It follows recursion, modifying arr[i] and then calling changeArr(arr, i+1, val+1).
// After returning from recursion, it decrements arr[i] by 2.
// Let's analyze step by step for arr[] = {0, 0, 0, 0, 0} initially.

// Step	i	val	arr[] (Before Recursion)	Recursive Call (changeArr(i+1, val+1))	arr[] (After Recursion -2)
// 1	0	1	{1, 0, 0, 0, 0}	changeArr(1, 2)	{-1, 0, 0, 0, 0}
// 2	1	2	{1, 2, 0, 0, 0}	changeArr(2, 3)	{1, 0, 0, 0, 0}
// 3	2	3	{1, 2, 3, 0, 0}	changeArr(3, 4)	{1, 2, 1, 0, 0}
// 4	3	4	{1, 2, 3, 4, 0}	changeArr(4, 5)	{1, 2, 3, 2, 0}
// 5	4	5	{1, 2, 3, 4, 5}	changeArr(5, 6) (Base Case)	{1, 2, 3, 4, 3}
// First Print (printArr(arr), inside recursion base case)
// At this point, arr[] is {1, 2, 3, 4, 5} and is printed.

// Backtracking Process (-2 applied)
// As recursion starts returning, we decrement arr[i] by 2:

// arr[4] = 5 - 2 = 3
// arr[3] = 4 - 2 = 2
// arr[2] = 3 - 2 = 1
// arr[1] = 2 - 2 = 0
// arr[0] = 1 - 2 = -1
// Final Print (printArr(arr), in main() after recursion)
// After recursion completes, the final arr[] is:

// diff
// Copy code
// -1 0 1 2 3
// Final Output of the Program
// diff
// Copy code
// 1 2 3 4 5
// -1 0 1 2 3
// Key Observations
// The function modifies arr[i] with val, then calls recursion.
// Once recursion reaches the base case, arr[] is printed as {1, 2, 3, 4, 5}.
// Backtracking reduces each element by 2, producing { -1, 0, 1, 2, 3 } as the final result.
// The changeArr function works like:
// Assign val → Recursively call next index → Reduce current index by 2 during backtracking.
// Let me know if you need any further explanation! 🚀





