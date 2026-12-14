package lowered.a3;

/** a3.e */
public final class e {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/Date;LC3/n;Ljava/util/Locale;La3/b;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "date";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "log";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "locale";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "strategy";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                case 1:
                    try {
                        o0 = api.a3.e$a.a;
                        iA4 = ((api.java.lang.Enum) arg4).ordinal();
                        iA4 = ((int[]) o0)[iA4];
                        i0 = 1;
                        if (iA4 == i0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = 2;
                        if (iA4 == i0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = 3;
                        if (iA4 != i0) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg4 = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "d MMM yyyy";
                        ((api.java.text.SimpleDateFormat) arg4).$init(o0, arg3);
                        arg1 = ((api.java.text.DateFormat) arg4).format(arg1);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = api.e7.l.$allocate();
                        ((api.e7.l) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg4 = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "MMM d";
                        ((api.java.text.SimpleDateFormat) arg4).$init(o0, arg3);
                        arg1 = ((api.java.text.DateFormat) arg4).format(arg1);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg4 = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "dd MMM yyyy, HH:mm";
                        ((api.java.text.SimpleDateFormat) arg4).$init(o0, arg3);
                        arg1 = ((api.java.text.DateFormat) arg4).format(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    arg3 = "The error occurred while formatting the \'last time downloaded\' date";
                    ((api.C3.n) arg2).b(arg3, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    return arg1;
            }
        }
    }
}
