package lowered.L6;

/** KPropertyImpl.kt (L6.A$c) */
public final class KPropertyImpl$c {
    /** [LI6/k; */
    public static Object[] p;
    /** LL6/H$a; */
    public Object descriptor;
    /** Lm6/g; */
    public Object caller;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.L6.KPropertyImpl$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "descriptor";
        o3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.I6.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.L6.KPropertyImpl$c.p = o1;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        ((api.L6.KPropertyImpl$a) self).$init();
        o0 = api.L6.KPropertyImpl$c$b.$allocate();
        ((api.L6.KPropertyImpl$c$b) o0).$init(self);
        o0 = api.L6.ReflectProperties.b(o0);
        ((api.L6.KPropertyImpl$c) self).descriptor = o0;
        o0 = api.m6.Lazy$k.PUBLICATION;
        o1 = api.L6.KPropertyImpl$c$a.$allocate();
        ((api.L6.KPropertyImpl$c$a) o1).$init(self);
        o0 = api.m6.h.b(o0, o1);
        ((api.L6.KPropertyImpl$c) self).caller = o0;
        return;
    }

    /** C()LM6/e; */
    public static Object getCaller(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$c) self).caller;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.M6.Caller$e.class);
        return o0;
    }

    /** F()LR6/b; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$c) self).L();
        return o0;
    }

    /** J()LR6/U; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KPropertyImpl$c) self).L();
        return o0;
    }

    /** L()LR6/W; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.L6.KPropertyImpl$c) self).descriptor;
        o1 = api.L6.KPropertyImpl$c.p;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.R6.PropertyGetterDescriptor.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.L6.KPropertyImpl$c ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.L6.KPropertyImpl$a) self).K();
                    other = bridge.Runtime.cast(other, api.L6.KPropertyImpl$c.class);
                    other = ((api.L6.KPropertyImpl$a) other).K();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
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
        o1 = "<get-";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.L6.KPropertyImpl$a) self).K();
        o1 = ((api.L6.KPropertyImpl$A) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 62;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KPropertyImpl$a) self).K();
        i0 = ((api.L6.KPropertyImpl$A) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "getter of ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.L6.KPropertyImpl$a) self).K();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
