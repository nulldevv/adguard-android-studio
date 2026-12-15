package lowered.V7;

/** StringNumberConversionsJVM.kt (V7.v) */
public final class StringNumberConversionsJVM$v {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.V7.StringBuilder) self).$init();
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/Double; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.V7.StringNumberConversionsJVM$n.b;
                        i1 = ((api.V7.Regex$k) o1).e(arg1);
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        l1 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                        o0 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }

    /** k(Ljava/lang/String;)Ljava/lang/Float; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.V7.StringNumberConversionsJVM$n.b;
                        i1 = ((api.V7.Regex$k) o1).e(arg1);
                        if (i1 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA0 = Float.floatToRawIntBits(api.java.lang.Float.parseFloat(arg1));
                        o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA0));
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }
}
