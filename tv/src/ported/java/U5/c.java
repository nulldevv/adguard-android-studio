package U5;

/** LeadingMarginUtils.java */
public abstract class c {
    private c() {}

    public static boolean a(int value, CharSequence charSequence, Object object) {
        boolean flag = charSequence instanceof android.text.Spanned;
        if (!flag) {
            return false;
        }
        android.text.Spanned spanned = (android.text.Spanned) charSequence;
        int value2 = spanned.getSpanEnd(object);
        if (value2 != value) {
            return false;
        }
        return true;
    }

    public static boolean b(int value, CharSequence charSequence, Object object) {
        boolean flag = charSequence instanceof android.text.Spanned;
        if (!flag) {
            return false;
        }
        android.text.Spanned spanned = (android.text.Spanned) charSequence;
        int value2 = spanned.getSpanStart(object);
        if (value2 != value) {
            return false;
        }
        return true;
    }
}
