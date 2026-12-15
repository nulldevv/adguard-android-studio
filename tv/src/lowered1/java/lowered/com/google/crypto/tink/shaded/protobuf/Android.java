package lowered.com.google.crypto.tink.shaded.protobuf;

/** Android.java (com.google.crypto.tink.shaded.protobuf.d) */
public final class Android {
    public static boolean a;
    /** Ljava/lang/Class; */
    public static Object b;
    public static boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "libcore.io.Memory";
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Android.a(o0);
                    api.com.google.crypto.tink.shaded.protobuf.Android.b = o0;
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.a;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = "org.robolectric.Robolectric";
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Android.a(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    api.com.google.crypto.tink.shaded.protobuf.Android.c = i0;
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object a(Object arg1) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** b()Ljava/lang/Class; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.Android.b;
        return o0;
    }

    /** c()Z */
    public static int c() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.a;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.Android.b;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Android.c;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }
}
