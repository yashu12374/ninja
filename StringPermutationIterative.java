class StringPermutationIterative {
    static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void heapPermutation(char[] arr, int size) {
        if (size == 1) {
            System.out.println(new String(arr));
            return;
        }
        for (int i = 0; i < size; i++) {
            heapPermutation(arr, size - 1);
            if (size % 2 == 1) swap(arr, 0, size - 1);
            else swap(arr, i, size - 1);
        }
    }

    public static void main(String[] args) {
        String s = "ABC";
        System.out.println("Permutations (Iterative):");
        heapPermutation(s.toCharArray(), s.length());
    }
}
