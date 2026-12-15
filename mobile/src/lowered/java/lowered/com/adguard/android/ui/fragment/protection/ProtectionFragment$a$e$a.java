package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) */
public final class ProtectionFragment$a$e$a {
    /** Lkotlin/jvm/functions/Function2; */
    public Object e;
    /** Lz/e; */
    public Object i;

    /** <init>(Lkotlin/jvm/functions/Function2;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) self).e;
        i1 = api.e.f.n0;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a) self).i;
        o2 = api.x3.BundleExtensions.i(o2, o3);
        ((api.kotlin.jvm.functions.Function2) o0).invoke(o1, o2);
        return;
    }
}
