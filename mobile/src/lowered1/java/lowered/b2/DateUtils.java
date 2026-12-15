package lowered.b2;

/** DateUtils.kt (b2.p) */
public final class DateUtils {
    /** Lb2/p; */
    public static Object a;
    /** LC3/a; */
    public static Object log;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.b2.DateUtils.$allocate();
        ((api.b2.DateUtils) o0).$init();
        api.b2.DateUtils.a = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.b2.DateUtils.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.b2.DateUtils.log = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String; */
    public static Object a(Object self, Object context, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "date";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                case 1:
                    try {
                        context = api.android.text.format.DateFormat.getLongDateFormat(context);
                        context = ((api.java.text.DateFormat) context).format(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    context = caughtError;
                    arg2 = api.b2.DateUtils.log;
                    o0 = "Failed to get string with pretty date";
                    ((api.C3.AsyncLoggerDecorator) arg2).warn(o0, context);
                    iA1 = 0;
                    context = null;
                case 4:
                    return context;
            }
        }
    }

    /** b(Landroidx/fragment/app/Fragment;ILjava/util/Date;)Ljava/lang/String; */
    public static Object b(Object self, Object fragment, int stringId, Object date) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fragment";
                    api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
                    o0 = "date";
                    api.kotlin.jvm.internal.Intrinsics.g(date, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) fragment).getContext();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    date = ((api.b2.DateUtils) self).a(o0, date);
                    if (date == null) { block = 4; continue; }
                case 3:
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) date};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = fragment;
                    i3 = stringId;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                case 4:
                    return o1;
            }
        }
    }
}
