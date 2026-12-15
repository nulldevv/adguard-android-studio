package lowered.a3;

/** AsianDatePrettyPrinter.kt (a3.a) */
public final class AsianDatePrettyPrinter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/Date;LC3/n;Ljava/util/Locale;La3/b;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object log, Object locale, Object strategy) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "date";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "log";
                    api.kotlin.jvm.internal.Intrinsics.g(log, o0);
                    o0 = "locale";
                    api.kotlin.jvm.internal.Intrinsics.g(locale, o0);
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.g(strategy, o0);
                case 1:
                    try {
                        o0 = api.a3.AsianDatePrettyPrinter$a.a;
                        iA4 = ((api.java.lang.Enum) strategy).ordinal();
                        iA4 = ((int[]) o0)[iA4];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    i0 = 1;
                    if (iA4 == i0) { block = 9; continue; }
                case 3:
                    i0 = 2;
                    o1 = "yyyy/M/dd";
                    if (iA4 == i0) { block = 8; continue; }
                case 4:
                    i0 = 3;
                    if (iA4 != i0) { block = 7; continue; }
                case 5:
                    try {
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        ((api.java.text.SimpleDateFormat) strategy).$init(o1, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                        ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        ((api.java.text.SimpleDateFormat) strategy).$init(o1, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "yyyy/M/dd HH:mm";
                        ((api.java.text.SimpleDateFormat) strategy).$init(o0, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    locale = "The error occurred while formatting the \'last time downloaded\' date";
                    ((api.C3.Logger) log).b(locale, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 12:
                    return arg1;
            }
        }
    }
}
