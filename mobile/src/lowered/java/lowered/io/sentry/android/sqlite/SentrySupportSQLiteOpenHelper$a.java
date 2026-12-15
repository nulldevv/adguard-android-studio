package lowered.io.sentry.android.sqlite;

/** SentrySupportSQLiteOpenHelper.kt (io.sentry.android.sqlite.d$a) */
public final class SentrySupportSQLiteOpenHelper$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper$a) self).$init();
        return;
    }

    /** a(Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Landroidx/sqlite/db/SupportSQLiteOpenHelper; */
    public static Object a(Object self, Object delegate) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "delegate";
                    api.kotlin.jvm.internal.Intrinsics.g(delegate, o0);
                    i0 = (delegate instanceof api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.io.sentry.android.sqlite.SentrySupportSQLiteOpenHelper) o0).$init(delegate, o1);
                    delegate = o0;
                case 3:
                    return delegate;
            }
        }
    }
}
