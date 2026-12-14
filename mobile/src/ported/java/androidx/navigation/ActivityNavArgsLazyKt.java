package androidx.navigation;

/** ActivityNavArgsLazy.kt */
public final class ActivityNavArgsLazyKt {
    private ActivityNavArgsLazyKt() {}

    public static final androidx.navigation.NavArgsLazy navArgs(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        kotlin.jvm.internal.p.m(4, "Args");
        Class type = androidx.navigation.NavArgs.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        androidx.navigation.ActivityNavArgsLazyKt$navArgs$1 item = new androidx.navigation.ActivityNavArgsLazyKt$navArgs$1(activity);
        return new androidx.navigation.NavArgsLazy(kClass, (t7.a) item);
    }
}
