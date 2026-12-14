```java
import java.util.ArrayList;
import java.util.List;

public static boolean isPossible(List<Integer> arr, int n, int m, int maxAllowedTime) {
    int painters = 1, time = 0;

    for(int i = 0; i < n; i++) {
        if(time + arr.get(i) <= maxAllowedTime) {
            time += arr.get(i);
        } else {
            painters++;
            time = arr.get(i);
        }
    }
    return painters <= m;
 
}

public static int minTimetoPaint(ArrayList<Integer> arr, int n, int m) {
    int sum = 0, maxVal = Integer.MIN_VALUE;
    for(int i = 0; i < n; i++) {
        sum += arr.get(i);
        maxVal = Math.max(maxVal, arr.get(i));
    }

    int st = maxVal, end = sum, ans = -1;

    while (st <= end) {
        int mid = st + (end - st) / 2;

        if (isPossible(arr, n, m, mid)) {
            ans = mid;
            end = mid - 1;
        } else { //right
            st = mid + 1;
        }
    }
    return ans;
}

public static void main(String[] args) {
    ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(40, 30, 10, 20));
    int n = 4, m = 2;

    System.out.println(minTimetoPaint(arr, n, m));
}
```