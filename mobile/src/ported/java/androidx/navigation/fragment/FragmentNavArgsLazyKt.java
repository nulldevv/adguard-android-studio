package androidx.navigation.fragment;

/** FragmentNavArgsLazy.kt */
public final class FragmentNavArgsLazyKt {
    private FragmentNavArgsLazyKt() {}

    public static final androidx.navigation.NavArgsLazy navArgs(androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.p.g((Object) fragment, "<this>");
        kotlin.jvm.internal.p.m(4, "Args");
        Class type = androidx.navigation.NavArgs.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        androidx.navigation.fragment.FragmentNavArgsLazyKt$navArgs$1 item = new androidx.navigation.fragment.FragmentNavArgsLazyKt$navArgs$1(fragment);
        return new androidx.navigation.NavArgsLazy(kClass, (t7.a) item);
    }
}
