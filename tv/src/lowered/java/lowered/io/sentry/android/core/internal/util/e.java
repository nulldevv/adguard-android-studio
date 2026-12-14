package lowered.io.sentry.android.core.internal.util;

/** io.sentry.android.core.internal.util.e */
public final class e {
    /** Lio/sentry/android/core/T; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.io.sentry.android.core.T.$allocate();
        o1 = api.io.sentry.A0.e();
        ((api.io.sentry.android.core.T) o0).$init(o1);
        ((api.io.sentry.android.core.internal.util.e) self).$init(o0);
        return;
    }

    /** <init>(Lio/sentry/android/core/T;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.internal.util.e) self).a = arg1;
        return;
    }

    /** a(Landroid/content/ContentProvider;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.core.internal.util.e) self).a;
                    i0 = ((api.io.sentry.android.core.T) o0).d();
                    i1 = 26;
                    if (i0 < i1) { block = 6; continue; }
                case 1:
                    i1 = 28;
                    if (i0 > i1) { block = 6; continue; }
                case 2:
                    o0 = ((api.android.content.ContentProvider) arg1).getCallingPackage();
                    arg1 = ((api.android.content.ContentProvider) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.SecurityException.$allocate();
                    o0 = "Provider does not allow for granting of Uri permissions";
                    ((api.java.lang.SecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    return;
            }
        }
    }
}
