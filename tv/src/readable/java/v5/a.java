package v5;

/** CodaBarReader.java */
public final class a extends n {
    public static final char[] d = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] e = new int[]{3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    public static final char[] f = new char[]{'A', 'B', 'C', 'D'};
    public final StringBuilder a = new StringBuilder(20);
    public int[] b = new int[80];
    public int c = 0;

    public static boolean a(char[] characters, char character) {
        if (characters != null) {
            int number = characters.length;

            for (int index = 0; index < number; index++) {
                if (characters[index] == character) {
                    return true;
                }
            }
        }

        return false;
    }
}
