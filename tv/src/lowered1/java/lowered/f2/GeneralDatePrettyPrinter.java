package lowered.f2;

/** GeneralDatePrettyPrinter.kt (f2.e) */
public final class GeneralDatePrettyPrinter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/util/Date;LF2/n;Ljava/util/Locale;Lf2/b;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object log, Object locale, Object strategy) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "date";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "log";
                    api.kotlin.jvm.internal.Intrinsics.f(log, o0);
                    o0 = "locale";
                    api.kotlin.jvm.internal.Intrinsics.f(locale, o0);
                    o0 = "strategy";
                    api.kotlin.jvm.internal.Intrinsics.f(strategy, o0);
                case 1:
                    try {
                        o0 = api.f2.GeneralDatePrettyPrinter$a.a;
                        iA4 = ((api.java.lang.Enum) strategy).ordinal();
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
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "d MMM yyyy";
                        ((api.java.text.SimpleDateFormat) strategy).$init(o0, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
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
                        arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "MMM d";
                        ((api.java.text.SimpleDateFormat) strategy).$init(o0, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        strategy = api.java.text.SimpleDateFormat.$allocate();
                        o0 = "dd MMM yyyy, HH:mm";
                        ((api.java.text.SimpleDateFormat) strategy).$init(o0, locale);
                        arg1 = ((api.java.text.DateFormat) strategy).format(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    locale = "The error occurred while formatting the \'last time downloaded\' date";
                    ((api.F2.Logger) log).c(locale, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    return arg1;
            }
        }
    }
}
