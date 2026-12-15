package lowered.com.adguard.android.service.vpn;

/** SupportClasses.kt (com.adguard.android.service.vpn.b) */
public final class SupportClasses {
    /** Lcom/adguard/android/service/vpn/b$b; */
    public Object state;
    /** Lcom/adguard/android/service/vpn/b$a; */
    public Object cause;

    /** <init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;)V */
    public static void initialize(Object self, Object state, Object cause) throws Throwable {
        Object o0 = null;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        o0 = "cause";
        api.kotlin.jvm.internal.Intrinsics.g(cause, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.service.vpn.SupportClasses) self).state = state;
        ((api.com.adguard.android.service.vpn.SupportClasses) self).cause = cause;
        return;
    }

    /** <init>(Lcom/adguard/android/service/vpn/b$b;Lcom/adguard/android/service/vpn/b$a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.adguard.android.service.vpn.SupportClasses$a.Unknown;
                case 2:
                    ((api.com.adguard.android.service.vpn.SupportClasses) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/android/service/vpn/b$a; */
    public static Object getCause(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.SupportClasses) self).cause;
        return o0;
    }

    /** b()Lcom/adguard/android/service/vpn/b$b; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.service.vpn.SupportClasses) self).state;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.service.vpn.SupportClasses) self).state;
        o1 = ((api.com.adguard.android.service.vpn.SupportClasses) self).cause;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "[state=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = " cause=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = "]";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
