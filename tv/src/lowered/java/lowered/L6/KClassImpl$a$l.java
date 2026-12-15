package lowered.L6;

/** KClassImpl.kt (L6.k$a$l) */
public final class KClassImpl$a$l {
    /** LL6/k$a; */
    public Object e;

    /** <init>(LL6/k$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.L6.KClassImpl$a$l) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KClassImpl$a$l) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/List; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KClassImpl$a$l) self).e;
                    o0 = ((api.L6.KClassImpl$a) o0).n();
                    o0 = ((api.R6.ClassDescriptor) o0).w0();
                    o1 = "getUnsubstitutedInnerClassesScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o0 = api.B7.ResolutionScope$a.a(o0, o2, o2, i1, o2);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.R6.DeclarationDescriptor.class);
                    i4 = api.u7.DescriptorUtils.B(o4);
                    if (i4 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.DeclarationDescriptor.class);
                    i4 = (o3 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.R6.ClassDescriptor.class);
                    block = 9; continue;
                case 8:
                    o3 = o2;
                case 9:
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    o3 = api.L6.N.s(o3);
                    block = 12; continue;
                case 11:
                    o3 = o2;
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    o4 = api.L6.KClassImpl.$allocate();
                    ((api.L6.KClassImpl) o4).$init(o3);
                    block = 15; continue;
                case 14:
                    o4 = o2;
                case 15:
                    if (o4 == null) { block = 5; continue; }
                case 16:
                    ((api.java.util.Collection) o0).add(o4);
                    block = 5; continue;
                case 17:
                    return o0;
            }
        }
    }
}
