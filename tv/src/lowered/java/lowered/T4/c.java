package lowered.T4;

/** T4.c */
public abstract class c {
    /** [Ljava/lang/String; */
    public static String[] n;
    public int e;
    /** [I */
    public int[] i;
    /** [Ljava/lang/String; */
    public String[] j;
    /** [I */
    public int[] k;
    public boolean l;
    public boolean m;

    /** J()LT4/c$b; */
    public abstract Object J();

    /** O()D */
    public abstract double O();

    /** S(LT4/c$a;)I */
    public abstract int S(Object arg1);

    /** T()V */
    public abstract void T();

    /** Z()Ljava/lang/String; */
    public abstract String Z();

    /** e0()I */
    public abstract int e0();

    /** i()V */
    public abstract void i();

    /** j()V */
    public abstract void j();

    /** l()V */
    public abstract void l();

    /** m()V */
    public abstract void m();

    /** o()Z */
    public abstract boolean o();

    /** q()Ljava/lang/String; */
    public abstract String q();

    /** u()Z */
    public abstract boolean u();

    /** w()V */
    public abstract void w();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 128;
                    o0 = new api.java.lang.String[i0];
                    api.T4.c.n = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 31;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o1 = api.T4.c.n;
                    o2 = api.java.lang.Integer.valueOf(i0);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o3 = "\\u%04x";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.T4.c.n;
                    i1 = 34;
                    o2 = "\\\"";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 92;
                    o2 = "\\\\";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 9;
                    o2 = "\\t";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 8;
                    o2 = "\\b";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 10;
                    o2 = "\\n";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 13;
                    o2 = "\\r";
                    ((Object[]) o0)[i1] = o2;
                    i1 = 12;
                    o2 = "\\f";
                    ((Object[]) o0)[i1] = o2;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 32;
        o1 = new int[i0];
        ((api.T4.c) self).i = o1;
        o1 = new api.java.lang.String[i0];
        ((api.T4.c) self).j = o1;
        o0 = new int[i0];
        ((api.T4.c) self).k = o0;
        return;
    }

    /** B(Lh8/d;)LT4/c; */
    public static Object B(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.T4.e.$allocate();
        ((api.T4.e) o0).$init(arg1);
        return o0;
    }

    /** W(Lh8/c;Ljava/lang/String;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T4.c.n;
                    i1 = 34;
                    ((api.h8.c) arg1).I(i1);
                    i2 = ((api.java.lang.String) arg2).length();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i2) { block = 13; continue; }
                case 2:
                    i5 = ((api.java.lang.String) arg2).charAt(i3);
                    i6 = 128;
                    if (i5 >= i6) { block = 5; continue; }
                case 3:
                    o5 = ((Object[]) o0)[i5];
                    if (o5 != null) { block = 9; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    i6 = 8232;
                    if (i5 != i6) { block = 7; continue; }
                case 6:
                    o5 = "\\u2028";
                    block = 9; continue;
                case 7:
                    i6 = 8233;
                    if (i5 != i6) { block = 12; continue; }
                case 8:
                    o5 = "\\u2029";
                case 9:
                    if (i4 >= i3) { block = 11; continue; }
                case 10:
                    ((api.h8.c) arg1).j0(arg2, i4, i3);
                case 11:
                    ((api.h8.c) arg1).b0(o5);
                    i4 = i3 + 1;
                case 12:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 13:
                    if (i4 >= i2) { block = 15; continue; }
                case 14:
                    ((api.h8.c) arg1).j0(arg2, i4, i2);
                case 15:
                    ((api.h8.c) arg1).I(i1);
                    return;
            }
        }
    }

    /** f(Lh8/c;Ljava/lang/String;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        api.T4.c.W(arg1, arg2);
        return;
    }

    /** N(I)V */
    public static void N(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.T4.c) self).e;
                    o1 = ((api.T4.c) self).i;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 != i2) { block = 4; continue; }
                case 1:
                    i2 = 256;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.T4.c) self).i = o0;
                    o0 = ((api.T4.c) self).j;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    ((api.T4.c) self).j = o0;
                    o0 = ((api.T4.c) self).k;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.T4.c) self).k = o0;
                    block = 4; continue;
                case 3:
                    oA1 = api.T4.a.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Nesting too deep at ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.T4.c) self).getPath();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.T4.a) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    o0 = ((api.T4.c) self).i;
                    i1 = ((api.T4.c) self).e;
                    i2 = i1 + 1;
                    ((api.T4.c) self).e = i2;
                    ((int[]) o0)[i1] = arg1;
                    return;
            }
        }
    }

    /** g0(Ljava/lang/String;)LT4/b; */
    public static Object g0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.T4.b.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = " at path ";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.T4.c) self).getPath();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.T4.b) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** getPath()Ljava/lang/String; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = ((api.T4.c) self).e;
        o1 = ((api.T4.c) self).i;
        o2 = ((api.T4.c) self).j;
        o3 = ((api.T4.c) self).k;
        o0 = api.T4.d.a(i0, o1, o2, o3);
        return o0;
    }
}
