package prob9;
import java.util.stream.IntStream;
public class Sol {


    public static void printSquares(int num) {
        IntStream.iterate(1, n -> n + 2)
                .limit(num)
                .forEach(new java.util.function.IntConsumer() {
                    int square = 1;

                    @Override
                    public void accept(int n) {
                        System.out.println(square);
                        square += n;
                    }
                });
    }
}
