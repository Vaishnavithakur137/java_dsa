package dsa_love.binarySearchAlgo;

//lec 47 
//single non duplicate element 
// in array all elements appears twice 
// only one element is single time find that number 
// do using binary search (even when we know it can be solved using xorsum)

//observation 
// 1. if a answer is present then to its left &  right all will be in pairs 
// so before it that is in left 
// starting index of all pairs is even and ending is odd
// after it that is in right 
// starting index of all pairs is odd and ending is even 

//e.g [1,1,2,2,4,4,5,6,6] here 5 is answer
// before 5: [1,1,2,2,4,4] -> 1=0,1  2=2,3  4=4 (starting even and ending odd)
// after 5: [6,6] -> 6=7,8 (starting odd and ending even)

public class b12 {
    public static int SingleNonDuplicate(int[] arr) {
        int n = arr.length;
        int start = 0;
        int end = n - 1;
        // check starting and ending index of pair
        // we will get to know if this pair is in right or left of answer
        // pair answer ke left me hai to right me move ho jao
        // ye pair answer ke right me hai to left me move ho jao

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (start == end) {
                return arr[mid];
            }
            if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1]) {
                return arr[mid];
            } else if (arr[mid] != arr[mid - 1] || arr[mid] == arr[mid + 1]) {
                // in this case mid is starting index and mid+1 is ending index
                // starting index even hui to move to right
                if (mid % 2 == 0) {
                    start = mid + 2;
                }
                // start index odd hui to move to left
                else {
                    end = mid - 1;
                }
            } else {
                // arr[mid] == arr[mid - 1] || arr[mid] != arr[mid + 1]
                // in this case mid -1 is starting index and mid is ending index
                // starting index even hui to move to right
                if ((mid - 1) % 2 == 0) {
                    start = mid + 1;
                } else {
                    end = mid - 2;
                }

            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 3, 3, 4, 4, 8, 8 };
        System.out.println(SingleNonDuplicate(arr));
    }

}
