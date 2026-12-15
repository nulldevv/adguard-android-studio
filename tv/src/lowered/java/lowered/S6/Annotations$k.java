package lowered.S6;

/** Annotations.kt (S6.k) */
public final class Annotations$k {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "delegates";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S6.Annotations$k) self).e = arg1;
        return;
    }

    /** <init>([LS6/g;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "delegates";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.n6.i.u0(arg1);
        ((api.S6.Annotations$k) self).$init$2(arg1);
        return;
    }

    /** T(Lq7/c;)Z */
    public static int T(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.S6.Annotations$k) self).e;
                    o0 = api.n6.q.Z(o0);
                    o0 = ((api.U7.Sequence) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.S6.Annotations$g.class);
                    i1 = ((api.S6.Annotations$g) o1).T(arg1);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** f(Lq7/c;)LS6/c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "fqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.S6.Annotations$k) self).e;
        o0 = api.n6.q.Z(o0);
        o1 = api.S6.Annotations$a$k$a.$allocate();
        ((api.S6.Annotations$a$k$a) o1).$init(arg1);
        arg1 = api.U7.k.z(o0, o1);
        arg1 = api.U7.k.r(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.S6.AnnotationDescriptor.class);
        return arg1;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S6.Annotations$k) self).e;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.S6.Annotations$g.class);
                    i1 = ((api.S6.Annotations$g) o1).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                case 7:
                    return i2;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S6.Annotations$k) self).e;
        o0 = api.n6.q.Z(o0);
        o1 = api.S6.Annotations$b$k$b.e;
        o0 = api.U7.k.s(o0, o1);
        o0 = ((api.U7.Sequence) o0).iterator();
        return o0;
    }
}
