package lowered.u9;

/** Mnemonic.java (u9.Y) */
public final class Mnemonic {
    /** [Ljava/lang/Integer; */
    public static Object[] h;
    /** Ljava/util/HashMap; */
    public Object a;
    /** Ljava/util/HashMap; */
    public Object b;
    public String c;
    public int d;
    public String e;
    public int f;
    public boolean g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 64;
                    o0 = new api.java.lang.Integer[i0];
                    api.u9.Mnemonic.h = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = api.u9.Mnemonic.h;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.Integer.$allocate();
                    ((api.java.lang.Integer) o2).$init(i0);
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.u9.Mnemonic) self).c = arg1;
        ((api.u9.Mnemonic) self).d = arg2;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.u9.Mnemonic) self).a = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.u9.Mnemonic) self).b = arg1;
        iA1 = 0x7fffffff;
        ((api.u9.Mnemonic) self).f = iA1;
        return;
    }

    /** j(I)Ljava/lang/Integer; */
    public static Object j(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = api.u9.Mnemonic.h;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    oA0 = ((Object[]) o0)[arg1];
                    return oA0;
                case 3:
                    o0 = api.java.lang.Integer.$allocate();
                    ((api.java.lang.Integer) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** a(ILjava/lang/String;)V */
    public static void a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.u9.Mnemonic) self).d(arg1);
        oA1 = api.u9.Mnemonic.j(arg1);
        arg2 = ((api.u9.Mnemonic) self).f(arg2);
        o0 = ((api.u9.Mnemonic) self).a;
        ((api.java.util.HashMap) o0).put(arg2, oA1);
        o0 = ((api.u9.Mnemonic) self).b;
        ((api.java.util.HashMap) o0).put(oA1, arg2);
        return;
    }

    /** b(ILjava/lang/String;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.u9.Mnemonic) self).d(arg1);
        oA1 = api.u9.Mnemonic.j(arg1);
        arg2 = ((api.u9.Mnemonic) self).f(arg2);
        o0 = ((api.u9.Mnemonic) self).a;
        ((api.java.util.HashMap) o0).put(arg2, oA1);
        return;
    }

    /** c(Lu9/Y;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Mnemonic) self).d;
                    i1 = ((api.u9.Mnemonic) arg1).d;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.u9.Mnemonic) self).a;
                    o1 = ((api.u9.Mnemonic) arg1).a;
                    ((api.java.util.HashMap) o0).putAll(o1);
                    o0 = ((api.u9.Mnemonic) self).b;
                    arg1 = ((api.u9.Mnemonic) arg1).b;
                    ((api.java.util.HashMap) o0).putAll(arg1);
                    return;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    arg1 = ((api.u9.Mnemonic) arg1).c;
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ": wordcases do not match";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.u9.Mnemonic) self).f;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = ((api.u9.Mnemonic) self).c;
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append$2(arg1);
                    oA1 = "is out of range";
                    ((api.java.lang.StringBuffer) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(I)Ljava/lang/String; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.u9.Mnemonic) self).d(arg1);
                    o0 = ((api.u9.Mnemonic) self).b;
                    o1 = api.u9.Mnemonic.j(arg1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    oA1 = api.java.lang.Integer.$toString(arg1);
                    o0 = ((api.u9.Mnemonic) self).e;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.Mnemonic) self).e;
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    ((api.java.lang.StringBuffer) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuffer) o0).$toString();
                case 4:
                    return oA1;
            }
        }
    }

    /** f(Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.Mnemonic) self).d;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).toUpperCase();
                    return arg1;
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                case 4:
                    return arg1;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        ((api.u9.Mnemonic) self).f = arg1;
        return;
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.u9.Mnemonic) self).g = arg1;
        return;
    }

    /** i(Ljava/lang/String;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        arg1 = ((api.u9.Mnemonic) self).f(arg1);
        ((api.u9.Mnemonic) self).e = arg1;
        return;
    }
}
