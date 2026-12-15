package lowered.c7;

/** util.kt (c7.h) */
public final class h {

    /** a(Ljava/util/Collection;Ljava/util/Collection;LR6/a;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newValueParameterTypes";
                    o1 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
                    o0 = "oldValueParameters";
                    o2 = arg2;
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    o0 = "newOwner";
                    o13 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
                    ((api.java.util.Collection) arg1).size();
                    ((api.java.util.Collection) arg2).size();
                    o0 = api.n6.q.h1(arg1, arg2);
                    o14 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(o0, i1);
                    ((api.java.util.ArrayList) o14).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.Tuples$n.class);
                    o2 = ((api.m6.Tuples$n) o1).a();
                    o7 = o2;
                    o7 = bridge.Runtime.cast(o7, api.I7.KotlinType$G.class);
                    o1 = ((api.m6.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.R6.ValueParameterDescriptor.class);
                    o15 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    i4 = ((api.R6.ValueParameterDescriptor) o1).f();
                    o5 = ((api.S6.Annotations$a) o1).getAnnotations();
                    o6 = ((api.R6.Named) o1).getName();
                    o2 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o2);
                    i8 = ((api.R6.ValueParameterDescriptor) o1).q0();
                    i9 = ((api.R6.ValueParameterDescriptor) o1).Y();
                    i10 = ((api.R6.ValueParameterDescriptor) o1).V();
                    o2 = ((api.R6.ValueParameterDescriptor) o1).g0();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = api.y7.DescriptorUtils.p(arg3);
                    o2 = ((api.R6.ModuleDescriptor) o2).n();
                    o2 = ((api.O6.KotlinBuiltIns) o2).k(o7);
                case 4:
                    o11 = o2;
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                    block = 4; continue;
                case 6:
                    o12 = ((api.R6.DeclarationDescriptorWithSource) o1).getSource();
                    o1 = "getSource(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o12, o1);
                    i3 = 0;
                    o3 = null;
                    o1 = o15;
                    o2 = arg3;
                    ((api.U6.ValueParameterDescriptorImpl) o1).$init(o2, o3, i4, o5, o6, o7, i8, i9, i10, o11, o12);
                    ((api.java.util.Collection) o14).add(o15);
                    block = 1; continue;
                case 7:
                    return o14;
            }
        }
    }

    /** b(LR6/e;)Le7/l; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.y7.DescriptorUtils.u(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.R6.ClassDescriptor) arg1).P();
                    i2 = (o1 instanceof api.e7.LazyJavaStaticClassScope ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = o1;
                    o0 = bridge.Runtime.cast(o0, api.e7.LazyJavaStaticClassScope.class);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.c7.h.b(arg1);
                case 6:
                    return o0;
            }
        }
    }
}
