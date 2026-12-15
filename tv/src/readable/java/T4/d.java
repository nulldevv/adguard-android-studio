package T4;

/** JsonScope.java */
public final class d {
    private d() {}

    public static String a(int number, int[] indices, String[] strings, int[] indices2) {
        StringBuilder builder = new StringBuilder();
        builder.append('$');

        for (int index = 0; index < number; index++) {
            int number2 = indices[index];
            if (number2 == 1 || number2 == 2) {
                builder.append('[');
                builder.append(indices2[index]);
                builder.append(']');
            } else if (number2 == 3 || number2 == 4 || number2 == 5) {
                builder.append('.');
                String text = strings[index];
                if (text != null) {
                    builder.append(text);
                }
            }
        }

        return builder.toString();
    }
}
