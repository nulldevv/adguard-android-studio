package androidx.navigation.fragment;

/** FragmentNavArgsLazy.kt */
public final class FragmentNavArgsLazyKt {
    private FragmentNavArgsLazyKt() {}

    public static final androidx.navigation.NavArgsLazy navArgs(androidx.fragment.app.Fragment fragment) {
        kotlin.jvm.internal.p.f((Object) fragment, "<this>");
        kotlin.jvm.internal.p.l(4, "Args");
        Class type = androidx.navigation.NavArgs.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        androidx.navigation.fragment.FragmentNavArgsLazyKt$navArgs$1 item = new androidx.navigation.fragment.FragmentNavArgsLazyKt$navArgs$1(fragment);
        return new androidx.navigation.NavArgsLazy(kClass, (B6.a) item);
    }
}
