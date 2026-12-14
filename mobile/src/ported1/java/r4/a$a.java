package r4;

/** AndroidZipper.kt */
public final class a$a {
    private a$a() {}

    public static boolean a(r4.a item, java.util.List list, android.net.Uri uri, r4.h item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: zip");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            int value3 = (value & 8);
            if (value3 == 0) {
                return item.b(list, uri, item2, function1);
            }
            return item.b(list, uri, item2, (kotlin.jvm.functions.Function1) null);
        }
        r4.h item3 = r4.h.Default;
        int value4 = (value & 8);
        if (value4 == 0) {
            return item.b(list, uri, item3, function1);
        }
        return item.b(list, uri, item3, (kotlin.jvm.functions.Function1) null);
    }

    public static boolean b(r4.a item, String text, android.net.Uri uri, String text2, r4.h item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: zipDirectory");
            throw unsupportedOperationException;
        }
        int value2 = (value & 4);
        if (value2 == 0) {
            int value3 = (value & 8);
            if (value3 == 0) {
                int value4 = (value & 16);
                if (value4 == 0) {
                    return item.e(text, uri, text2, item2, function1);
                }
                return item.e(text, uri, text2, item2, (kotlin.jvm.functions.Function1) null);
            }
            r4.h item3 = r4.h.Default;
            int value5 = (value & 16);
            if (value5 == 0) {
                return item.e(text, uri, text2, item3, function1);
            }
            return item.e(text, uri, text2, item3, (kotlin.jvm.functions.Function1) null);
        }
        int value6 = (value & 8);
        if (value6 == 0) {
            int value7 = (value & 16);
            if (value7 == 0) {
                return item.e(text, uri, "", item2, function1);
            }
            return item.e(text, uri, "", item2, (kotlin.jvm.functions.Function1) null);
        }
        r4.h item4 = r4.h.Default;
        int value8 = (value & 16);
        if (value8 == 0) {
            return item.e(text, uri, "", item4, function1);
        }
        return item.e(text, uri, "", item4, (kotlin.jvm.functions.Function1) null);
    }
}
