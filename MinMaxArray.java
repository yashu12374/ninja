class MinMaxArray {
    public static void main(String[] args) {
        int[] arr = {10, 4, 7, 99, 2, 45};
        int min = arr[0], max = arr[0];

        for (int i : arr) {
            if (i < min) min = i;
            if (i > max) max = i;
        }

        System.out.println("Smallest: " + min);
        System.out.println("Largest: " + max);
    }
}
