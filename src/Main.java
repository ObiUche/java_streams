import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main{

    public static boolean isPrime(long number){
        int num = (int) number;
        return  IntStream.range(2, num).anyMatch(i -> num % i !=0);

    }

    private static Stream<String> omitLongStrings(List<String> strings) {
       return strings.stream().filter(n -> n.length() < 4);
        // write your code here
    }

    private static List<Integer> pow2(List<Integer> numbers){
        return numbers.stream().filter(n -> n * n < 36).collect(Collectors.toList());
    }
    private static Stream<String> createBadWordsDetectingStream(String text,
                                                                List<String> badWords) {

        List<String> items = List.of(text.split(" "));
        Set<String> badwordset = new HashSet<>(badWords);

        return items.stream()
                .map(String::toLowerCase)
                .filter(badwordset::contains)
                .distinct()
                .sorted();
    }



    public static void main(String[] args) {
        List<Integer> primeNumbers = Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31);
        List<Integer> filterPrimeNumbers = primeNumbers.stream() //create a stream from the list
                .filter(n -> n >= 11 && n <= 23)//filter elements
                .toList();

        List<String> names = List.of("Patrick Ross", "Kelly Wood", "James Moore", "Janice Coleman", "Mary Carter");

        Long output = names.stream()
                .filter(name -> name.length() < 12)
                .filter(name -> name.startsWith("J"))
                .count();

        List<Integer> numbers = Arrays.asList(4, 5, 3, 8, 6, 2, 7);
        System.out.println(pow2(numbers));
    }
}