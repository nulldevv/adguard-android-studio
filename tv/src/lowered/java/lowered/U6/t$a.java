package lowered.U6;

/** U6.t$a */
public final class t$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.U6.t$a) self).$init();
        return;
    }

    /** a(LR6/e;LI7/o0;LJ7/g;)LB7/h; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "typeSubstitution";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = (arg1 instanceof api.U6.t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.U6.t.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.U6.t) o0).E(arg2, arg3);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.R6.e) arg1).D(arg2);
                    arg1 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.p.e(arg3, arg1);
                case 6:
                    return arg3;
            }
        }
    }

    /** b(LR6/e;LJ7/g;)LB7/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = (arg1 instanceof api.U6.t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.U6.t.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.U6.t) o0).n0(arg2);
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.R6.e) arg1).B0();
                    arg1 = "getUnsubstitutedMemberScope(...)";
                    api.kotlin.jvm.internal.p.e(arg2, arg1);
                case 6:
                    return arg2;
            }
        }
    }
}
