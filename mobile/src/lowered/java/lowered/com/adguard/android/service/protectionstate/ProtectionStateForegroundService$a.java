package lowered.com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt (com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) */
public final class ProtectionStateForegroundService$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.d4.AbstractServiceCompanion) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) self).$init();
        return;
    }

    /** l(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.d4.AbstractServiceCompanion) arg1).getACTION_START();
        return arg1;
    }

    /** m(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.d4.AbstractServiceCompanion) arg1).getACTION_STOP();
        return arg1;
    }

    /** n(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent; */
    public static Object n(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.d4.AbstractServiceCompanion) arg1).c(arg2, arg3);
        return arg1;
    }

    /** o(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LX3/c; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) arg1).getJsonSerializer();
        return arg1;
    }

    /** p(Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService$a;)LC3/a; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.d4.AbstractServiceCompanion) arg1).getLOG();
        return arg1;
    }

    /** q(Landroid/content/Context;Ljava/lang/String;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/content/Intent; */
    public static Object q(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.d4.AbstractServiceCompanion) self).c(arg1, arg2);
                    arg2 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    arg2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) arg2).getJsonSerializer();
                    arg2 = ((api.X3.JsonSerializer) arg2).c(arg3);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = "service state";
                    ((api.android.content.Intent) arg1).putExtra$2(arg3, arg2);
                case 2:
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    arg2 = "data changed event";
                    ((api.android.content.Intent) arg1).putExtra(arg2, arg4);
                case 4:
                    if (arg5 == null) { block = 6; continue; }
                case 5:
                    arg2 = "outbound proxy name";
                    ((api.android.content.Intent) arg1).putExtra$2(arg2, arg5);
                case 6:
                    if (arg6 == null) { block = 8; continue; }
                case 7:
                    iA2 = ((api.java.lang.Boolean) arg6).booleanValue();
                    arg3 = "outbound proxy enabled";
                    ((api.android.content.Intent) arg1).putExtra$2(arg3, iA2);
                case 8:
                    if (arg7 == null) { block = 10; continue; }
                case 9:
                    iA2 = ((api.java.lang.Boolean) arg7).booleanValue();
                    arg3 = "integration enabled";
                    ((api.android.content.Intent) arg1).putExtra$2(arg3, iA2);
                case 10:
                    return arg1;
            }
        }
    }

    /** r()LX3/c; */
    public static Object getJsonSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.c();
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.X3.JsonSerializer.class);
        return o0;
    }

    /** s(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;Lg1/a$a;Ljava/lang/String;ZZ)V */
    public static void s(Object self, Object context, Object state, Object dataChanged, Object proxyServerName, int outboundProxyEnabled, int integrationEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        o3 = ((api.d4.AbstractServiceCompanion) self).getACTION_START();
        o7 = api.java.lang.Boolean.valueOf(outboundProxyEnabled);
        o8 = api.java.lang.Boolean.valueOf(integrationEnabled);
        o1 = self;
        o2 = context;
        o4 = state;
        o5 = dataChanged;
        o6 = proxyServerName;
        state = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) o1).q(o2, o3, o4, o5, o6, o7, o8);
        ((api.d4.AbstractServiceCompanion) self).i(context, state);
        return;
    }

    /** t(Landroid/content/Context;Lcom/adguard/android/service/protectionstate/c;)V */
    public static void t(Object self, Object context, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        o3 = ((api.d4.AbstractServiceCompanion) self).getACTION_STOP();
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = self;
        o2 = context;
        o4 = state;
        state = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a) o1).q(o2, o3, o4, o5, o6, o7, o8);
        ((api.d4.AbstractServiceCompanion) self).f(context, state);
        return;
    }
}
