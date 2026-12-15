package lowered.G7;

/** DeserializedClassDescriptor.kt (G7.d$b) */
public final class DeserializedClassDescriptor$b {
    /** LH7/i; */
    public Object d;
    /** LG7/d; */
    public Object e;

    /** <init>(LG7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.G7.DeserializedClassDescriptor$b) self).e = arg1;
        o0 = ((api.G7.DeserializedClassDescriptor) arg1).W0();
        o0 = ((api.E7.m) o0).h();
        ((api.I7.AbstractClassTypeConstructor) self).$init(o0);
        o0 = ((api.G7.DeserializedClassDescriptor) arg1).W0();
        o0 = ((api.E7.m) o0).h();
        o1 = api.G7.DeserializedClassDescriptor$b$a.$allocate();
        ((api.G7.DeserializedClassDescriptor$b$a) o1).$init(arg1);
        arg1 = ((api.H7.StorageManager) o0).a(o1);
        ((api.G7.DeserializedClassDescriptor$b) self).d = arg1;
        return;
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedClassDescriptor$b) self).d;
        o0 = ((api.B6.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o0 = ((api.G7.DeserializedClassDescriptor) o0).X0();
                    o1 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o1 = ((api.G7.DeserializedClassDescriptor) o1).W0();
                    o1 = ((api.E7.m) o1).j();
                    o0 = api.n7.f.o(o0, o1);
                    o1 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.l7.ProtoBuf$q.class);
                    o5 = ((api.G7.DeserializedClassDescriptor) o1).W0();
                    o5 = ((api.E7.m) o5).i();
                    o4 = ((api.E7.TypeDeserializer$E) o5).q(o4);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o0 = ((api.G7.DeserializedClassDescriptor) o0).W0();
                    o0 = ((api.E7.m) o0).c();
                    o0 = ((api.E7.k) o0).c();
                    o1 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o0 = ((api.T6.AdditionalClassPartsProvider) o0).b(o1);
                    o0 = api.n6.q.H0(o2, o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 10; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    o4 = ((api.I7.KotlinType$G) o4).J0();
                    o4 = ((api.I7.TypeConstructor) o4).q();
                    i5 = (o4 instanceof api.R6.NotFoundClasses$b ? 1 : 0);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o4 = bridge.Runtime.cast(o4, api.R6.NotFoundClasses$b.class);
                    block = 8; continue;
                case 7:
                    i4 = 0;
                    o4 = null;
                case 8:
                    if (o4 == null) { block = 4; continue; }
                case 9:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 4; continue;
                case 10:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 19; continue; }
                case 11:
                    o2 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o2 = ((api.G7.DeserializedClassDescriptor) o2).W0();
                    o2 = ((api.E7.m) o2).c();
                    o2 = ((api.E7.k) o2).j();
                    o4 = ((api.G7.DeserializedClassDescriptor$b) self).e;
                    o5 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o5).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 18; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.R6.NotFoundClasses$b.class);
                    o6 = api.y7.DescriptorUtils.k(o3);
                    if (o6 == null) { block = 16; continue; }
                case 14:
                    o6 = ((api.q7.ClassId) o6).b();
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o6 = ((api.q7.FqName) o6).b();
                    if (o6 != null) { block = 17; continue; }
                case 16:
                    o3 = ((api.U6.AbstractClassDescriptor) o3).getName();
                    o6 = ((api.q7.Name) o3).e();
                case 17:
                    ((api.java.util.Collection) o5).add(o6);
                    block = 12; continue;
                case 18:
                    ((api.E7.ErrorReporter) o2).a(o4, o5);
                case 19:
                    o0 = api.n6.q.Z0(o0);
                    return o0;
            }
        }
    }

    /** l()LR6/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.R6.SupertypeLoopChecker$a.a;
        return o0;
    }

    /** q()LR6/h; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedClassDescriptor$b) self).x();
        return o0;
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G7.DeserializedClassDescriptor$b) self).e;
        o0 = ((api.U6.AbstractClassDescriptor) o0).getName();
        o0 = ((api.q7.Name) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** w()LR6/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedClassDescriptor$b) self).x();
        return o0;
    }

    /** x()LG7/d; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G7.DeserializedClassDescriptor$b) self).e;
        return o0;
    }
}
