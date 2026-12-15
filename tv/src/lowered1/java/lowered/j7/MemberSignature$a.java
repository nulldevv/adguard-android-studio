package lowered.j7;

/** MemberSignature.kt (j7.w$a) */
public final class MemberSignature$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.j7.MemberSignature$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;)Lj7/w; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "desc";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.j7.MemberSignature.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        iA1 = 35;
        ((api.java.lang.StringBuilder) o1).append$2(iA1);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        iA2 = 0;
        arg2 = null;
        ((api.j7.MemberSignature) o0).$init(arg1, arg2);
        return o0;
    }

    /** b(Lp7/d;)Lj7/w; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "signature";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.p7.JvmMemberSignature$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.p7.JvmMemberSignature) arg1).c();
                    arg1 = ((api.p7.JvmMemberSignature) arg1).b();
                    arg1 = ((api.j7.MemberSignature$a) self).d(o0, arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.p7.JvmMemberSignature$a ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.p7.JvmMemberSignature) arg1).c();
                    arg1 = ((api.p7.JvmMemberSignature) arg1).b();
                    arg1 = ((api.j7.MemberSignature$a) self).a(o0, arg1);
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ln7/c;Lo7/a$c;)Lj7/w; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = "nameResolver";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = ((api.o7.JvmProtoBuf$c) arg2).x();
        o0 = ((api.n7.NameResolver) arg1).getString(i0);
        iA2 = ((api.o7.JvmProtoBuf$c) arg2).w();
        arg1 = ((api.n7.NameResolver) arg1).getString(iA2);
        arg1 = ((api.j7.MemberSignature$a) self).d(o0, arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Lj7/w; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "desc";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = api.j7.MemberSignature.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        iA2 = 0;
        arg2 = null;
        ((api.j7.MemberSignature) o0).$init(arg1, arg2);
        return o0;
    }

    /** e(Lj7/w;I)Lj7/w; */
    public static Object e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.j7.MemberSignature.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        arg1 = ((api.j7.MemberSignature) arg1).a();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        iA1 = 64;
        ((api.java.lang.StringBuilder) o1).append$2(iA1);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg2 = 0;
        oA2 = null;
        ((api.j7.MemberSignature) o0).$init(arg1, oA2);
        return o0;
    }
}
