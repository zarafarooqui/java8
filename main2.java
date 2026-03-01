import java.util.ArrayList;

class main2 {
public static void main(String[] args) {
    ArrayList<Integer> numbers = new ArrayList<Integer>();
    numbers.add(25);
    numbers.add(30);
    numbers.add(37);
    numbers.add(47);
    numbers.add(56);

    numbers.forEach((x) -> {System.out.println(x);});
    numbers.forEach(n -> { if(n == 56) System.out.println("Found 56");});
}
    
}
