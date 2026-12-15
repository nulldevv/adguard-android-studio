package lowered.T2;

/** HttpRequestBody.kt (T2.g$a) */
public final class HttpRequestBody$a {
    /** LT2/g$a; */
    public static Object a;
    public static String contentType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T2.HttpRequestBody$a.$allocate();
        ((api.T2.HttpRequestBody$a) o0).$init();
        api.T2.HttpRequestBody$a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = (other instanceof api.T2.HttpRequestBody$a ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    other = null;
                    return iA1;
                case 4:
                    return i0;
            }
        }
    }

    /** getContentType()Ljava/lang/String; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.T2.HttpRequestBody$a.contentType;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x27705c04;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Empty";
        return o0;
    }
}
