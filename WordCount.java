public class WordCount {
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        
        // Trim leading/trailing spaces and split by one or more spaces
        String[] words = str.trim().split("\\s+");
        
        int count = words.length;
        
        System.out.println("Input String: " + str);
        System.out.println("Number of words: " + count);
    }
}
