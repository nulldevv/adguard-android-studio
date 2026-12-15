package lowered.a7;

/** AnnotationTypeQualifierResolver.kt (a7.d) */
public final class AnnotationTypeQualifierResolver {

    /** <init>(La7/x;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "javaTypeEnhancementState";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.a7.AbstractAnnotationTypeQualifierResolver) self).$init(arg1);
        return;
    }

    /** b(Ljava/lang/Object;Z)Ljava/lang/Iterable; */
    public static Object b(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        arg1 = ((api.a7.AnnotationTypeQualifierResolver) self).u(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/lang/Object;)Lq7/c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        arg1 = ((api.a7.AnnotationTypeQualifierResolver) self).v(arg1);
        return arg1;
    }

    /** j(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        arg1 = ((api.a7.AnnotationTypeQualifierResolver) self).w(arg1);
        return arg1;
    }

    /** k(Ljava/lang/Object;)Ljava/lang/Iterable; */
    public static Object k(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        arg1 = ((api.a7.AnnotationTypeQualifierResolver) self).x(arg1);
        return arg1;
    }

    /** u(LS6/c;Z)Ljava/lang/Iterable; */
    public static Object u(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.S6.AnnotationDescriptor) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.q7.Name.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.w7.g.class);
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    o3 = api.a7.JvmAnnotationNames$B.c;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o3);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.n6.q.m();
                    block = 7; continue;
                case 6:
                    o1 = ((api.a7.AnnotationTypeQualifierResolver) self).y(o1);
                case 7:
                    api.n6.q.C(o0, o1);
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** v(LS6/c;)Lq7/c; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.S6.AnnotationDescriptor) arg1).d();
        return arg1;
    }

    /** w(LS6/c;)Ljava/lang/Object; */
    public static Object w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.y7.DescriptorUtils.i(arg1);
        api.kotlin.jvm.internal.Intrinsics.c(arg1);
        return arg1;
    }

    /** x(LS6/c;)Ljava/lang/Iterable; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.y7.DescriptorUtils.i(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.S6.Annotations$a) arg1).getAnnotations();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.n6.q.m();
                case 4:
                    return arg1;
            }
        }
    }

    /** y(Lw7/g;)Ljava/util/List; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.w7.b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.b.class);
                    arg1 = ((api.w7.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.w7.g.class);
                    o1 = ((api.a7.AnnotationTypeQualifierResolver) self).y(o1);
                    api.n6.q.C(o0, o1);
                    block = 2; continue;
                case 4:
                    i0 = (arg1 instanceof api.w7.j ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.w7.j.class);
                    arg1 = ((api.w7.j) arg1).c();
                    arg1 = ((api.q7.Name) arg1).g();
                    o0 = api.n6.q.e(arg1);
                    block = 7; continue;
                case 6:
                    o0 = api.n6.q.m();
                case 7:
                    return o0;
            }
        }
    }
}
