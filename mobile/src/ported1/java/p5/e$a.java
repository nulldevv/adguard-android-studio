package p5;

/** EndTextBlock.kt */
public final class e$a {
    private e$a() {}

    public static void a(p5.e item, String text, String text2, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setEndTexts");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                item.d(text, text2);
                return;
            }
            item.d(text, (String) null);
            return;
        }
        int value4 = (value & 2);
        if (value4 == 0) {
            item.d((String) null, text2);
            return;
        }
        item.d((String) null, (String) null);
    }
}
