package lowered.G7;

/** DeserializedTypeParameterDescriptor.kt (G7.m) */
public final class DeserializedTypeParameterDescriptor {
    /** LE7/m; */
    public Object r;
    /** Ll7/s; */
    public Object s;
    /** LG7/a; */
    public Object t;

    /** <init>(LE7/m;Ll7/s;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, oA3 = null;
        int i1 = 0, i7 = 0, i8 = 0;
        o0 = "c";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o2 = ((api.E7.m) arg1).h();
        o3 = ((api.E7.m) arg1).e();
        o0 = api.S6.Annotations$g.b;
        o4 = ((api.S6.Annotations$a$g$a) o0).b();
        o0 = ((api.E7.m) arg1).g();
        i1 = ((api.l7.ProtoBuf$s) arg2).N();
        o5 = api.E7.NameResolverUtil.b(o0, i1);
        o0 = api.E7.ProtoEnumFlags.a;
        o1 = ((api.l7.ProtoBuf$s) arg2).T();
        o6 = "getVariance(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o6);
        o6 = ((api.E7.ProtoEnumFlags) o0).d(o1);
        i7 = ((api.l7.ProtoBuf$s) arg2).O();
        o9 = api.R6.SourceElement.a;
        o10 = api.R6.SupertypeLoopChecker$a.a;
        o1 = self;
        i8 = arg3;
        ((api.U6.AbstractLazyTypeParameterDescriptor) o1).$init(o2, o3, o4, o5, o6, i7, i8, o9, o10);
        ((api.G7.DeserializedTypeParameterDescriptor) self).r = arg1;
        ((api.G7.DeserializedTypeParameterDescriptor) self).s = arg2;
        arg2 = api.G7.DeserializedAnnotations$a.$allocate();
        arg1 = ((api.E7.m) arg1).h();
        oA3 = api.G7.DeserializedTypeParameterDescriptor$a.$allocate();
        ((api.G7.DeserializedTypeParameterDescriptor$a) oA3).$init(self);
        ((api.G7.DeserializedAnnotations$a) arg2).$init(arg1, oA3);
        ((api.G7.DeserializedTypeParameterDescriptor) self).t = arg2;
        return;
    }

    /** J0(LG7/m;)LE7/m; */
    public static Object J0(Object arg1) throws Throwable {
        arg1 = ((api.G7.DeserializedTypeParameterDescriptor) arg1).r;
        return arg1;
    }

    /** H0(LI7/G;)V */
    public static void H0(Object self, Object arg1) throws Throwable {
        ((api.G7.DeserializedTypeParameterDescriptor) self).M0(arg1);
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
                    o0 = ((api.G7.DeserializedTypeParameterDescriptor) self).s;
                    o1 = ((api.G7.DeserializedTypeParameterDescriptor) self).r;
                    o1 = ((api.E7.m) o1).j();
                    o0 = api.n7.f.s(o0, o1);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.y7.DescriptorUtils.j(self);
                    o0 = ((api.O6.KotlinBuiltIns) o0).y();
                    o0 = api.n6.q.e(o0);
                    return o0;
                case 2:
                    o1 = ((api.G7.DeserializedTypeParameterDescriptor) self).r;
                    o1 = ((api.E7.m) o1).i();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$q.class);
                    o3 = ((api.E7.TypeDeserializer$E) o1).q(o3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 3; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** K0()LG7/a; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedTypeParameterDescriptor) self).t;
        return o0;
    }

    /** L0()Ll7/s; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedTypeParameterDescriptor) self).s;
        return o0;
    }

    /** M0(LI7/G;)Ljava/lang/Void; */
    public static Object M0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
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

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedTypeParameterDescriptor) self).K0();
        return o0;
    }
}
