package androidx.fragment.app;

/** FragmentTransaction.kt */
public final class FragmentTransactionKt {
    private FragmentTransactionKt() {}

    public static final androidx.fragment.app.FragmentTransaction add(androidx.fragment.app.FragmentTransaction fragmentTransaction, int value, String text, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.m(4, "F");
        Class type = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.add(value, type, bundle, text);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "add(containerViewId, F::class.java, args, tag)");
        return fragmentTransaction2;
    }

    public static final androidx.fragment.app.FragmentTransaction add(androidx.fragment.app.FragmentTransaction fragmentTransaction, String tag, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        kotlin.jvm.internal.p.m(4, "F");
        Class type = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.add(type, bundle, tag);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "add(F::class.java, args, tag)");
        return fragmentTransaction2;
    }

    public static androidx.fragment.app.FragmentTransaction add$default(androidx.fragment.app.FragmentTransaction fragmentTransaction, int value, String text, android.os.Bundle bundle, int value2, Object F) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
                kotlin.jvm.internal.p.m(4, "F");
                Class type = androidx.fragment.app.Fragment.class;
                androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.add(value, type, bundle, text);
                kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "add(containerViewId, F::class.java, args, tag)");
                return fragmentTransaction2;
            }
            kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
            kotlin.jvm.internal.p.m(4, "F");
            Class type2 = androidx.fragment.app.Fragment.class;
            androidx.fragment.app.FragmentTransaction fragmentTransaction3 = fragmentTransaction.add(value, type2, (android.os.Bundle) null, text);
            kotlin.jvm.internal.p.f((Object) fragmentTransaction3, "add(containerViewId, F::class.java, args, tag)");
            return fragmentTransaction3;
        }
        int value5 = (value2 & 4);
        if (value5 == 0) {
            kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
            kotlin.jvm.internal.p.m(4, "F");
            Class type3 = androidx.fragment.app.Fragment.class;
            androidx.fragment.app.FragmentTransaction fragmentTransaction4 = fragmentTransaction.add(value, type3, bundle, (String) null);
            kotlin.jvm.internal.p.f((Object) fragmentTransaction4, "add(containerViewId, F::class.java, args, tag)");
            return fragmentTransaction4;
        }
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.m(4, "F");
        Class type4 = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction5 = fragmentTransaction.add(value, type4, (android.os.Bundle) null, (String) null);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction5, "add(containerViewId, F::class.java, args, tag)");
        return fragmentTransaction5;
    }

    public static androidx.fragment.app.FragmentTransaction add$default(androidx.fragment.app.FragmentTransaction fragmentTransaction, String tag, android.os.Bundle bundle, int F, Object object) {
        int value = (F & 2);
        if (value == 0) {
            kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
            kotlin.jvm.internal.p.g((Object) tag, "tag");
            kotlin.jvm.internal.p.m(4, "F");
            Class type = androidx.fragment.app.Fragment.class;
            androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.add(type, bundle, tag);
            kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "add(F::class.java, args, tag)");
            return fragmentTransaction2;
        }
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        kotlin.jvm.internal.p.m(4, "F");
        Class type2 = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction3 = fragmentTransaction.add(type2, (android.os.Bundle) null, tag);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction3, "add(F::class.java, args, tag)");
        return fragmentTransaction3;
    }

    public static final androidx.fragment.app.FragmentTransaction replace(androidx.fragment.app.FragmentTransaction fragmentTransaction, int value, String text, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.m(4, "F");
        Class type = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.replace(value, type, bundle, text);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "replace(containerViewId, F::class.java, args, tag)");
        return fragmentTransaction2;
    }

    public static androidx.fragment.app.FragmentTransaction replace$default(androidx.fragment.app.FragmentTransaction fragmentTransaction, int value, String text, android.os.Bundle bundle, int value2, Object F) {
        int value3 = (value2 & 2);
        if (value3 == 0) {
            int value4 = (value2 & 4);
            if (value4 == 0) {
                kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
                kotlin.jvm.internal.p.m(4, "F");
                Class type = androidx.fragment.app.Fragment.class;
                androidx.fragment.app.FragmentTransaction fragmentTransaction2 = fragmentTransaction.replace(value, type, bundle, text);
                kotlin.jvm.internal.p.f((Object) fragmentTransaction2, "replace(containerViewId, F::class.java, args, tag)");
                return fragmentTransaction2;
            }
            kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
            kotlin.jvm.internal.p.m(4, "F");
            Class type2 = androidx.fragment.app.Fragment.class;
            androidx.fragment.app.FragmentTransaction fragmentTransaction3 = fragmentTransaction.replace(value, type2, (android.os.Bundle) null, text);
            kotlin.jvm.internal.p.f((Object) fragmentTransaction3, "replace(containerViewId, F::class.java, args, tag)");
            return fragmentTransaction3;
        }
        int value5 = (value2 & 4);
        if (value5 == 0) {
            kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
            kotlin.jvm.internal.p.m(4, "F");
            Class type3 = androidx.fragment.app.Fragment.class;
            androidx.fragment.app.FragmentTransaction fragmentTransaction4 = fragmentTransaction.replace(value, type3, bundle, (String) null);
            kotlin.jvm.internal.p.f((Object) fragmentTransaction4, "replace(containerViewId, F::class.java, args, tag)");
            return fragmentTransaction4;
        }
        kotlin.jvm.internal.p.g((Object) fragmentTransaction, "<this>");
        kotlin.jvm.internal.p.m(4, "F");
        Class type4 = androidx.fragment.app.Fragment.class;
        androidx.fragment.app.FragmentTransaction fragmentTransaction5 = fragmentTransaction.replace(value, type4, (android.os.Bundle) null, (String) null);
        kotlin.jvm.internal.p.f((Object) fragmentTransaction5, "replace(containerViewId, F::class.java, args, tag)");
        return fragmentTransaction5;
    }
}
