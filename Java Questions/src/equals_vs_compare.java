public class equals_vs_compare {
    public static void main(String[] args) {

//        Explanation
//               1 . "==" compares refrences for objects (wheteher they point the same memory location) and compares.
//        2. .equals is a method that compares contents (by default from object it also compares refrences, but many classess
//            like String override it)
//        3. String pool: String created with " " go into the String pool can share the same refrence
//        4. new String() always crates a new object in heap, even if the content is same.
//
//        -> If i create my own class and don't override equals, it behaves like == to compare content, I must override both equals
//                and hashcode().

//        Implementation
        String s1 = "Java";
        String s2 = "Java";
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));

        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2);
        System.out.println(s1.equals(s2));


        String s3 = "Java";
        StringBuilder sb = new StringBuilder("Java");
        System.out.println(s3 == sb.toString());
        System.out.println(s3.equals(sb));
    }
}
