package lowered.I7;

/** KotlinType.kt (I7.G) */
public abstract class KotlinType$G {
    public int e;

    /** H0()Ljava/util/List; */
    public abstract Object H0();

    /** I0()LI7/d0; */
    public abstract Object I0();

    /** J0()LI7/h0; */
    public abstract Object J0();

    /** K0()Z */
    public abstract boolean K0();

    /** L0(LJ7/g;)LI7/G; */
    public abstract Object L0(Object arg1);

    /** M0()LI7/w0; */
    public abstract Object M0();

    /** o()LB7/h; */
    public abstract Object o();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I7.KotlinType$G) self).$init();
        return;
    }

    /** G0()I */
    public static int G0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.I7.KotlinType$I.a(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) self).$parent$$hashCode();
                    return i0;
                case 2:
                    o0 = ((api.I7.KotlinType$G) self).J0();
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.I7.KotlinType$G) self).H0();
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I7.KotlinType$G) self).K0();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I7.KotlinType$G ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.I7.KotlinType$G) self).K0();
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$G.class);
                    i3 = ((api.I7.KotlinType$G) arg1).K0();
                    if (i1 != i3) { block = 7; continue; }
                case 5:
                    o1 = api.J7.NewKotlinTypeChecker$r.a;
                    o3 = ((api.I7.KotlinType$G) self).M0();
                    arg1 = ((api.I7.KotlinType$G) arg1).M0();
                    iA1 = ((api.J7.NewKotlinTypeChecker$r) o1).a(o3, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.KotlinType$G) self).I0();
        o0 = api.I7.AnnotationsTypeAttribute$k.a(o0);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I7.KotlinType$G) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i0 = ((api.I7.KotlinType$G) self).G0();
                    ((api.I7.KotlinType$G) self).e = i0;
                    return i0;
            }
        }
    }
}
