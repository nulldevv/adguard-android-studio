package lowered.L6;

/** KClassImpl.kt (L6.k$a$q) */
public final class KClassImpl$a$q {
    /** LL6/k$a; */
    public Object e;
    /** LL6/k; */
    public Object i;

    /** <init>(LL6/k$a;LL6/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.L6.KClassImpl$a$q) self).e = arg1;
        ((api.L6.KClassImpl$a$q) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl$a$q) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl$a$q) self).e;
                    o0 = ((api.L6.KClassImpl$a) o0).n();
                    o0 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = ((api.I7.TypeConstructor) o0).o();
                    o1 = "getSupertypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.L6.KClassImpl$a$q) self).e;
                    o3 = ((api.L6.KClassImpl$a$q) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    o5 = api.L6.KTypeImpl.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o6 = api.L6.KClassImpl$a$q$a.$allocate();
                    ((api.L6.KClassImpl$a$q$a) o6).$init(o4, o2, o3);
                    ((api.L6.KTypeImpl) o5).$init(o4, o6);
                    ((api.java.util.Collection) o1).add(o5);
                    block = 1; continue;
                case 3:
                    o0 = ((api.L6.KClassImpl$a$q) self).e;
                    o0 = ((api.L6.KClassImpl$a) o0).n();
                    i0 = api.O6.KotlinBuiltIns.u0(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 4:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 7:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.L6.KTypeImpl.class);
                    o2 = ((api.L6.KTypeImpl) o2).n();
                    o2 = api.u7.DescriptorUtils.e(o2);
                    o2 = ((api.R6.ClassDescriptor) o2).j();
                    o3 = "getKind(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.R6.ClassKind.INTERFACE;
                    if (o2 == o3) { block = 7; continue; }
                case 9:
                    o3 = api.R6.ClassKind.ANNOTATION_CLASS;
                    if (o2 != o3) { block = 12; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    o0 = api.L6.KTypeImpl.$allocate();
                    o2 = ((api.L6.KClassImpl$a$q) self).e;
                    o2 = ((api.L6.KClassImpl$a) o2).n();
                    o2 = api.y7.DescriptorUtils.j(o2);
                    o2 = ((api.O6.KotlinBuiltIns) o2).i();
                    o3 = "getAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.L6.KClassImpl$a$q$b.e;
                    ((api.L6.KTypeImpl) o0).$init(o2, o3);
                    ((api.java.util.Collection) o1).add(o0);
                case 12:
                    o0 = api.S7.a.c(o1);
                    return o0;
            }
        }
    }
}
