package lowered.D7;

/** D7.A$d */
public final class A$d {
    /** [LA7/k; */
    public static Object[] p;
    /** LD7/H$a; */
    public Object n;
    /** Le7/g; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.D7.A$d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = "descriptor";
        o3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        i1 = 1;
        o1 = new api.A7.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.D7.A$d.p = o1;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.D7.A$a) self).$init();
        o0 = api.D7.A$d$b.$allocate();
        ((api.D7.A$d$b) o0).$init(self);
        o0 = api.D7.H.c(o0);
        ((api.D7.A$d) self).n = o0;
        o0 = api.e7.k.PUBLICATION;
        o1 = api.D7.A$d$a.$allocate();
        ((api.D7.A$d$a) o1).$init(self);
        o0 = api.e7.h.a(o0, o1);
        ((api.D7.A$d) self).o = o0;
        return;
    }

    /** C()LE7/e; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A$d) self).o;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.E7.e.class);
        return o0;
    }

    /** F()LJ7/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A$d) self).L();
        return o0;
    }

    /** J()LJ7/U; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.A$d) self).L();
        return o0;
    }

    /** L()LJ7/X; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.A$d) self).n;
        o1 = api.D7.A$d.p;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.H$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.X.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D7.A$d ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.D7.A$a) self).K();
                    arg1 = bridge.Runtime.cast(arg1, api.D7.A$d.class);
                    arg1 = ((api.D7.A$a) arg1).K();
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "<set-";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.D7.A$a) self).K();
        o1 = ((api.D7.A) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 62;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.D7.A$a) self).K();
        i0 = ((api.D7.A) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "setter of ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.D7.A$a) self).K();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
