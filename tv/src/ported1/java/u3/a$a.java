package u3;

/** AndroidZipper.kt */
public final class a$a {
    private a$a() {}

    public static boolean a(u3.a item, java.util.List list, android.net.Uri uri, u3.f item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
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
        u3.f item3 = u3.f.Default;
        int value4 = (value & 8);
        if (value4 == 0) {
            return item.b(list, uri, item3, function1);
        }
        return item.b(list, uri, item3, (kotlin.jvm.functions.Function1) null);
    }

    public static boolean b(u3.a item, String text, android.net.Uri uri, String text2, u3.f item2, kotlin.jvm.functions.Function1 function1, int value, Object object) {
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
                    return item.a(text, uri, text2, item2, function1);
                }
                return item.a(text, uri, text2, item2, (kotlin.jvm.functions.Function1) null);
            }
            u3.f item3 = u3.f.Default;
            int value5 = (value & 16);
            if (value5 == 0) {
                return item.a(text, uri, text2, item3, function1);
            }
            return item.a(text, uri, text2, item3, (kotlin.jvm.functions.Function1) null);
        }
        int value6 = (value & 8);
        if (value6 == 0) {
            int value7 = (value & 16);
            if (value7 == 0) {
                return item.a(text, uri, "", item2, function1);
            }
            return item.a(text, uri, "", item2, (kotlin.jvm.functions.Function1) null);
        }
        u3.f item4 = u3.f.Default;
        int value8 = (value & 16);
        if (value8 == 0) {
            return item.a(text, uri, "", item4, function1);
        }
        return item.a(text, uri, "", item4, (kotlin.jvm.functions.Function1) null);
    }
}
