package androidx.core.database;

/** DatabaseUtilsCompat.java */
public final class DatabaseUtilsCompat {
    private DatabaseUtilsCompat() {}

    public static String[] appendSelectionArgs(String[] array, String[] array2) {
        if (array == null) {
            return array2;
        }
        int length = array.length;
        if (length != 0) {
            int length2 = array.length;
            int length3 = array2.length;
            int value = (length2 + length3);
            String[] array3 = new String[value];
            int length4 = array.length;
            System.arraycopy((Object) array, 0, (Object) array3, 0, length4);
            int length5 = array.length;
            int length6 = array2.length;
            System.arraycopy((Object) array2, 0, (Object) array3, length5, length6);
            return array3;
        }
        return array2;
    }

    public static String concatenateWhere(String text, String text2) {
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (!flag) {
            boolean flag2 = android.text.TextUtils.isEmpty((CharSequence) text2);
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("(");
                stringBuilder.append(text);
                stringBuilder.append(") AND (");
                stringBuilder.append(text2);
                stringBuilder.append(")");
                return stringBuilder.toString();
            }
            return text;
        }
        return text2;
    }
}
