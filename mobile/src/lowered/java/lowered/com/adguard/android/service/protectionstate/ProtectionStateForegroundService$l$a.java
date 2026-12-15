package lowered.com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt (com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) */
public final class ProtectionStateForegroundService$l$a {
    /** Landroid/content/Intent; */
    public Object e;
    public int i;
    /** Lcom/adguard/android/service/protectionstate/ProtectionStateForegroundService; */
    public Object j;

    /** <init>(Landroid/content/Intent;ILcom/adguard/android/service/protectionstate/ProtectionStateForegroundService;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e = arg1;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).i = arg2;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.content.Intent) o0).getAction();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = "service state";
                    o2 = ((api.android.content.Intent) o2).getStringExtra(o3);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o3 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    o3 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.o(o3);
                    o4 = api.com.adguard.android.service.protectionstate.State.g;
                    o2 = ((api.X3.JsonSerializer) o3).b(o2, o4);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.service.protectionstate.State.class);
                    block = 7; continue;
                case 6:
                    o2 = o1;
                case 7:
                    o3 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    if (o3 == null) { block = 9; continue; }
                case 8:
                    o4 = "data changed event";
                    o3 = ((api.android.content.Intent) o3).getSerializableExtra(o4);
                    block = 10; continue;
                case 9:
                    o3 = o1;
                case 10:
                    i4 = (o3 instanceof api.g1.CurrentProtectionSessionStrategy$a ? 1 : 0);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o3 = bridge.Runtime.cast(o3, api.g1.CurrentProtectionSessionStrategy$a.class);
                    block = 13; continue;
                case 12:
                    o3 = o1;
                case 13:
                    o4 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    i5 = 0;
                    o5 = null;
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    o6 = "outbound proxy enabled";
                    i4 = ((api.android.content.Intent) o4).getBooleanExtra(o6, i5);
                    o4 = api.java.lang.Boolean.valueOf(i4);
                    block = 16; continue;
                case 15:
                    o4 = o1;
                case 16:
                    o6 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    if (o6 == null) { block = 18; continue; }
                case 17:
                    o7 = "outbound proxy name";
                    o6 = ((api.android.content.Intent) o6).getSerializableExtra(o7);
                    block = 19; continue;
                case 18:
                    o6 = o1;
                case 19:
                    i7 = (o6 instanceof api.java.lang.String ? 1 : 0);
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    block = 22; continue;
                case 21:
                    o6 = o1;
                case 22:
                    o7 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).e;
                    if (o7 == null) { block = 24; continue; }
                case 23:
                    o1 = "integration enabled";
                    i1 = ((api.android.content.Intent) o7).getBooleanExtra(o1, i5);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                case 24:
                    o5 = api.java.lang.Boolean.TRUE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$a.a;
                    block = 33; continue;
                case 26:
                    if (o6 == null) { block = 32; continue; }
                case 27:
                    i1 = ((api.java.lang.CharSequence) o6).length();
                    if (i1 != 0) { block = 29; continue; }
                case 28:
                    block = 32; continue;
                case 29:
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i1 != 0) { block = 31; continue; }
                case 30:
                    o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$c.a;
                    block = 33; continue;
                case 31:
                    o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d.$allocate();
                    ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$d) o1).$init(o6);
                    block = 33; continue;
                case 32:
                    o1 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$b$b.a;
                case 33:
                    o4 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
                    o4 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.p(o4);
                    i5 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).i;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Received command: action=";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o7 = " state=";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o2);
                    o7 = " startId=";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o4).info(o5);
                    o4 = ((api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a) self).j;
                    api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.h(o4, o0, o2, o3, o1);
                    return;
            }
        }
    }
}
