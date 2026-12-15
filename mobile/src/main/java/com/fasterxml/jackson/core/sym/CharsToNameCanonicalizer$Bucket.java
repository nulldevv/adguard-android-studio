package com.fasterxml.jackson.core.sym;

/** CharsToNameCanonicalizer.java */
final class CharsToNameCanonicalizer$Bucket {
    public final int length;
    public final CharsToNameCanonicalizer$Bucket next;
    public final String symbol;

    public CharsToNameCanonicalizer$Bucket(String symbol, CharsToNameCanonicalizer$Bucket next) {
        this.symbol = symbol;
        this.next = next;
        int number = 1;
        if (next != null) {
            number = 1 + next.length;
        }

        this.length = number;
    }

    public String has(char[] characters, int number, int number2) {
        if (this.symbol.length() != number2) {
            return null;
        } else {
            int number3 = 0;

            while (this.symbol.charAt(number3) == characters[number + number3]) {
                int number4 = number3 + 1;
                number3 = number4;
                if (number4 >= number2) {
                    return this.symbol;
                }
            }

            return null;
        }
    }
}
