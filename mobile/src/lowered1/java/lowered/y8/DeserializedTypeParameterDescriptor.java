package lowered.y8;

/** DeserializedTypeParameterDescriptor.kt (y8.m) */
public final class DeserializedTypeParameterDescriptor {
    /** Lw8/m; */
    public Object r;
    /** Ld8/s; */
    public Object s;
    /** Ly8/a; */
    public Object t;

    /** <init>(Lw8/m;Ld8/s;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, oA3 = null;
        int i1 = 0, i7 = 0, i8 = 0;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o2 = ((api.w8.m) arg1).h();
        o3 = ((api.w8.m) arg1).e();
        o0 = api.K7.Annotations$g.a;
        o4 = ((api.K7.Annotations$a$g$a) o0).b();
        o0 = ((api.w8.m) arg1).g();
        i1 = ((api.d8.ProtoBuf$s) arg2).N();
        o5 = api.w8.NameResolverUtil.b(o0, i1);
        o0 = api.w8.ProtoEnumFlags.a;
        o1 = ((api.d8.ProtoBuf$s) arg2).T();
        o6 = "getVariance(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o6);
        o6 = ((api.w8.ProtoEnumFlags) o0).d(o1);
        i7 = ((api.d8.ProtoBuf$s) arg2).O();
        o9 = api.J7.SourceElement.a;
        o10 = api.J7.SupertypeLoopChecker$a.a;
        o1 = self;
        i8 = arg3;
        ((api.M7.AbstractLazyTypeParameterDescriptor) o1).$init(o2, o3, o4, o5, o6, i7, i8, o9, o10);
        ((api.y8.DeserializedTypeParameterDescriptor) self).r = arg1;
        ((api.y8.DeserializedTypeParameterDescriptor) self).s = arg2;
        arg2 = api.y8.DeserializedAnnotations$a.$allocate();
        arg1 = ((api.w8.m) arg1).h();
        oA3 = api.y8.DeserializedTypeParameterDescriptor$a.$allocate();
        ((api.y8.DeserializedTypeParameterDescriptor$a) oA3).$init(self);
        ((api.y8.DeserializedAnnotations$a) arg2).$init(arg1, oA3);
        ((api.y8.DeserializedTypeParameterDescriptor) self).t = arg2;
        return;
    }

    /** J0(Ly8/m;)Lw8/m; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.y8.DeserializedTypeParameterDescriptor) arg1).r;
        return arg1;
    }

    /** H0(LA8/G;)V */
    public static void H0(Object self, Object arg1) throws Throwable {
        ((api.y8.DeserializedTypeParameterDescriptor) self).M0(arg1);
        return;
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedTypeParameterDescriptor) self).s;
                    o1 = ((api.y8.DeserializedTypeParameterDescriptor) self).r;
                    o1 = ((api.w8.m) o1).j();
                    o0 = api.f8.f.s(o0, o1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.q8.DescriptorUtils.j(self);
                    o0 = ((api.G7.KotlinBuiltIns) o0).y();
                    o0 = api.f7.q.e(o0);
                    return o0;
                case 2:
                    o1 = ((api.y8.DeserializedTypeParameterDescriptor) self).r;
                    o1 = ((api.w8.m) o1).i();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.d8.ProtoBuf$q.class);
                    o3 = ((api.w8.TypeDeserializer$E) o1).q(o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** K0()Ly8/a; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedTypeParameterDescriptor) self).t;
        return o0;
    }

    /** L0()Ld8/s; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedTypeParameterDescriptor) self).s;
        return o0;
    }

    /** M0(LA8/G;)Ljava/lang/Void; */
    public static Object M0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "There should be no cycles for deserialized type parameters, but found for: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(self);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y8.DeserializedTypeParameterDescriptor) self).K0();
        return o0;
    }
}
