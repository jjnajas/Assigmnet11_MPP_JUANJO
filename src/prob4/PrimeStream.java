package prob4;


import java.util.stream.Stream;

public class PrimeStream {


    final Stream<Integer> primes =
            Stream.iterate(2, n -> nextPrime(n + 1));



    private static int nextPrime(int number) {

        while (!isPrime(number)) {
            number++;
        }

        return number;
    }



    private static boolean isPrime(int number) {

        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= number / i; i++) {

            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }



    public void printFirstNPrimes(long n) {

        Stream.iterate(2, number -> nextPrime(number + 1))
                .limit(n)
                .forEach(System.out::println);
    }


    public static void main(String[] args) {

        PrimeStream ps = new PrimeStream();

        ps.printFirstNPrimes(10);

        System.out.println("====");

        ps.printFirstNPrimes(5);
    }
}

