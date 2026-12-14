package lowered.M7;

/** M7.t$a */
public final class t$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.M7.t$a) self).$init();
        return;
    }

    /** a(LJ7/e;LA8/o0;LB8/g;)Lt8/h; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "typeSubstitution";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = (arg1 instanceof api.M7.t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.M7.t.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.M7.t) o0).G(arg2, arg3);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.J7.e) arg1).x(arg2);
                    arg1 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.p.f(arg3, arg1);
                case 6:
                    return arg3;
            }
        }
    }

    /** b(LJ7/e;LB8/g;)Lt8/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "kotlinTypeRefiner";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.M7.t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.M7.t.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg2 = ((api.M7.t) o0).u0(arg2);
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = ((api.J7.e) arg1).x0();
                    arg1 = "getUnsubstitutedMemberScope(...)";
                    api.kotlin.jvm.internal.p.f(arg2, arg1);
                case 6:
                    return arg2;
            }
        }
    }
}
