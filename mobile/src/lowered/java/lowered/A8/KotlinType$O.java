package lowered.A8;

/** KotlinType.kt (A8.O) */
public abstract class KotlinType$O {

    /** Q0(Z)LA8/O; */
    public abstract Object Q0(boolean arg1);

    /** R0(LA8/d0;)LA8/O; */
    public abstract Object R0(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.A8.KotlinType$w0) self).$init(o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o0 = ((api.A8.KotlinType$G) self).getAnnotations();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.K7.AnnotationDescriptor.class);
                    o2 = api.l8.c.j;
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    o1 = api.l8.c.s(o2, o1, o4, i3, o4);
                    o2 = "] ";
                    o3 = "[";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o1, (api.java.lang.String) o2};
                    api.N8.o.i(o10, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.A8.KotlinType$G) self).J0();
                    ((api.java.lang.StringBuilder) o10).append$2(o0);
                    o0 = ((api.A8.KotlinType$G) self).H0();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.A8.KotlinType$G) self).H0();
                    i8 = 112;
                    i9 = 0;
                    o9 = null;
                    o2 = ", ";
                    o3 = "<";
                    o4 = ">";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = o10;
                    api.f7.q.s0(o0, o1, o2, o3, o4, i5, o6, o7, i8, o9);
                case 5:
                    i0 = ((api.A8.KotlinType$G) self).K0();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = "?";
                    ((api.java.lang.StringBuilder) o10).append(o0);
                case 7:
                    o0 = ((api.java.lang.StringBuilder) o10).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }
}
