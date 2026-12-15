package lowered.Q6;

/** mappingUtil.kt (Q6.m) */
public final class m {

    /** a(LR6/e;LR6/e;)LI7/i0; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "from";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "to";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.R6.ClassDescriptor) arg1).t();
                    ((api.java.util.List) o0).size();
                    o0 = ((api.R6.ClassDescriptor) arg2).t();
                    ((api.java.util.List) o0).size();
                    o0 = api.I7.TypeSubstitution$i0.c;
                    arg1 = ((api.R6.ClassDescriptor) arg1).t();
                    o1 = "getDeclaredTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(arg1, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.R6.TypeParameterDescriptor.class);
                    o4 = ((api.R6.TypeParameterDescriptor) o4).h();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.R6.ClassDescriptor) arg2).t();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg2 = api.java.util.ArrayList.$allocate();
                    i1 = api.n6.q.x(arg1, i3);
                    ((api.java.util.ArrayList) arg2).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.TypeParameterDescriptor.class);
                    o1 = ((api.R6.ClassifierDescriptor) o1).r();
                    o3 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o3);
                    o1 = api.N7.TypeUtils.a(o1);
                    ((api.java.util.Collection) arg2).add(o1);
                    block = 4; continue;
                case 6:
                    arg1 = api.n6.q.h1(o2, arg2);
                    arg1 = api.n6.L.s(arg1);
                    iA1 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    arg1 = api.I7.TypeSubstitution$a$i0$a.e(o0, arg1, i2, iA1, o1);
                    return arg1;
            }
        }
    }
}
