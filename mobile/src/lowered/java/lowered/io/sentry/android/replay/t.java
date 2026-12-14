package lowered.io.sentry.android.replay;

/** io.sentry.android.replay.t */
public final class t {
    /** Lio/sentry/android/replay/t; */
    public static Object a;
    /** Landroidx/compose/ui/semantics/SemanticsPropertyKey; */
    public static Object b;
    public static int c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.io.sentry.android.replay.t.$allocate();
        ((api.io.sentry.android.replay.t) o0).$init();
        api.io.sentry.android.replay.t.a = o0;
        o0 = api.androidx.compose.ui.semantics.SemanticsPropertyKey.$allocate();
        o1 = "SentryPrivacy";
        o2 = api.io.sentry.android.replay.t$a.e;
        ((api.androidx.compose.ui.semantics.SemanticsPropertyKey) o0).$init(o1, o2);
        api.io.sentry.android.replay.t.b = o0;
        i0 = api.androidx.compose.ui.semantics.SemanticsPropertyKey.$stable;
        api.io.sentry.android.replay.t.c = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Landroidx/compose/ui/semantics/SemanticsPropertyKey; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.android.replay.t.b;
        return o0;
    }
}
