package lowered.L6;

/** KTypeImpl.kt (L6.C$a) */
public final class KTypeImpl$a {
    /** LL6/C; */
    public Object e;
    /** LB6/a; */
    public Object i;

    /** <init>(LL6/C;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L6.KTypeImpl$a) self).e = arg1;
        ((api.L6.KTypeImpl$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lm6/g;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.L6.KTypeImpl$a.b(arg1);
        return arg1;
    }

    /** b(Lm6/g;)Ljava/util/List; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.m6.Lazy$g) arg1).getValue();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KTypeImpl$a) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KTypeImpl$a) self).e;
                    o0 = ((api.L6.KTypeImpl) o0).n();
                    o0 = ((api.I7.KotlinType$G) o0).H0();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o1 = api.m6.Lazy$k.PUBLICATION;
                    o2 = api.L6.KTypeImpl$a$c.$allocate();
                    o3 = ((api.L6.KTypeImpl$a) self).e;
                    ((api.L6.KTypeImpl$a$c) o2).$init(o3);
                    o1 = api.m6.h.b(o1, o2);
                    o2 = ((api.L6.KTypeImpl$a) self).i;
                    o3 = ((api.L6.KTypeImpl$a) self).e;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o0, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i5 = 0;
                    o5 = null;
                case 3:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 19; continue; }
                case 4:
                    o6 = ((api.java.util.Iterator) o0).next();
                    i7 = i5 + 1;
                    if (i5 >= 0) { block = 6; continue; }
                case 5:
                    api.n6.q.w();
                case 6:
                    o6 = bridge.Runtime.cast(o6, api.I7.TypeProjection.class);
                    i8 = ((api.I7.TypeProjection) o6).b();
                    if (i8 == 0) { block = 8; continue; }
                case 7:
                    o5 = api.I6.KTypeProjection.c;
                    o5 = ((api.I6.KTypeProjection$a) o5).getSTAR();
                    block = 18; continue;
                case 8:
                    o8 = api.L6.KTypeImpl.$allocate();
                    o9 = ((api.I7.TypeProjection) o6).getType();
                    o10 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o9, o10);
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    i5 = 0;
                    o5 = null;
                    block = 11; continue;
                case 10:
                    o10 = api.L6.KTypeImpl$a$a.$allocate();
                    ((api.L6.KTypeImpl$a$a) o10).$init(o3, i5, o1);
                    o5 = o10;
                case 11:
                    ((api.L6.KTypeImpl) o8).$init(o9, o5);
                    o5 = ((api.I7.TypeProjection) o6).a();
                    o6 = api.L6.KTypeImpl$a$b.a;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i5 = ((int[]) o6)[i5];
                    i6 = 1;
                    if (i5 == i6) { block = 17; continue; }
                case 12:
                    i6 = 2;
                    if (i5 == i6) { block = 16; continue; }
                case 13:
                    i6 = 3;
                    if (i5 != i6) { block = 15; continue; }
                case 14:
                    o5 = api.I6.KTypeProjection.c;
                    o5 = ((api.I6.KTypeProjection$a) o5).b(o8);
                    block = 18; continue;
                case 15:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 16:
                    o5 = api.I6.KTypeProjection.c;
                    o5 = ((api.I6.KTypeProjection$a) o5).a(o8);
                    block = 18; continue;
                case 17:
                    o5 = api.I6.KTypeProjection.c;
                    o5 = ((api.I6.KTypeProjection$a) o5).d(o8);
                case 18:
                    ((api.java.util.Collection) o4).add(o5);
                    i5 = i7;
                    block = 3; continue;
                case 19:
                    return o4;
            }
        }
    }
}
