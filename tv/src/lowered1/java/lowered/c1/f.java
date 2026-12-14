package lowered.c1;

/** c1.f */
public final class f {
    /** Lc1/i; */
    public Object a;
    /** LF2/n; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;

    /** <init>(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "kit";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "log";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "runCommand";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.c1.f) self).a = arg1;
        ((api.c1.f) self).b = arg2;
        ((api.c1.f) self).c = arg3;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c1.f) self).b;
                    o1 = "Request \'reset system IPv6 routes\' received";
                    ((api.F2.n) o0).info(o1);
                    o0 = ((api.c1.f) self).a;
                    o0 = ((api.c1.i) o0).d();
                    o0 = ((api.m2.a) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.c1.f) self).b;
                    o2 = "The \'ip6tables\' file is not found, can\'t reset routes";
                    ((api.F2.n) o0).error(o2);
                    return i1;
                case 2:
                    o2 = ((api.c1.f) self).a;
                    o2 = ((api.c1.i) o2).f();
                    o2 = ((api.m2.a) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.c1.f) self).b;
                    o2 = "The \'iproute\' file is not found, can\'t reset routes";
                    ((api.F2.n) o0).error(o2);
                    return i1;
                case 4:
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t nat -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t nat -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t nat -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -D OUTPUT -j ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -F ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -X ADGUARD_OUTPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -D PREROUTING -j ADGUARD_PREROUTING";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -F ADGUARD_PREROUTING";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -t mangle -X ADGUARD_PREROUTING";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -D INPUT -j ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o5 = " -F ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.c1.f) self).c;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = " -X ADGUARD_INPUT";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o0);
                case 5:
                    i0 = 8;
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    i0 = i1 + 8000;
                    i3 = i1 + 26;
                    o4 = ((api.c1.f) self).c;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o6 = " -6 rule del prio ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i0);
                    o0 = " from all fwmark ";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o0 = " lookup 800";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.kotlin.jvm.functions.Function1) o4).invoke(o0);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.c1.f) self).c;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " -6 route flush table 800";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    o0 = ((api.c1.f) self).b;
                    o1 = "System IPv6 routes have been reset successfully";
                    ((api.F2.n) o0).info(o1);
                    i0 = 1;
                    return i0;
            }
        }
    }
}
