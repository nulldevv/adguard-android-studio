package lowered.l9;

/** Attributes.java (l9.b) */
public final class Attributes {
    /** [Ljava/lang/String; */
    public static String[] k;
    public int e;
    /** [Ljava/lang/String; */
    public String[] i;
    /** [Ljava/lang/String; */
    public String[] j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[i0];
        api.l9.Attributes.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.l9.Attributes) self).e = i0;
        o0 = api.l9.Attributes.k;
        ((api.l9.Attributes) self).i = o0;
        ((api.l9.Attributes) self).j = o0;
        return;
    }

    /** a(Ll9/b;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.l9.Attributes) arg1).e;
        return iA0;
    }

    /** b(Ll9/b;Ljava/lang/String;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.l9.Attributes) arg1).z(arg2);
        return iA0;
    }

    /** c(Ll9/b;I)V */
    public static void c(Object arg1, int arg2) throws Throwable {
        ((api.l9.Attributes) arg1).F(arg2);
        return;
    }

    /** j(Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    return arg1;
            }
        }
    }

    /** l([Ljava/lang/String;I)[Ljava/lang/String; */
    public static Object l(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = new api.java.lang.String[arg2];
        i1 = java.lang.reflect.Array.getLength(arg1);
        arg2 = api.java.lang.Math.min(i1, arg2);
        i1 = 0;
        o1 = null;
        api.java.lang.System.arraycopy(arg1, i1, o0, i1, arg2);
        return o0;
    }

    /** y(Ljava/lang/String;)Ljava/lang/String; */
    public static Object y(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 47;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.l9.Attributes) self).e;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.l9.Attributes) self).i;
                    o2 = ((Object[]) o1)[i0];
                    o2 = api.k9.Normalizer.a(o2);
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** B(Ljava/lang/String;Ljava/lang/String;)Ll9/b; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    i0 = ((api.l9.Attributes) self).w(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.l9.Attributes) self).j;
                    ((Object[]) arg1)[i0] = arg2;
                    block = 3; continue;
                case 2:
                    ((api.l9.Attributes) self).d(arg1, arg2);
                case 3:
                    return self;
            }
        }
    }

    /** C(Ll9/a;)Ll9/b; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        api.j9.Validate.j(arg1);
        o0 = ((api.l9.Attribute) arg1).b();
        o1 = ((api.l9.Attribute) arg1).c();
        ((api.l9.Attributes) self).B(o0, o1);
        ((api.l9.Attribute) arg1).j = self;
        return self;
    }

    /** E(Ljava/lang/String;Ljava/lang/String;)V */
    public static void E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).x(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    o1 = ((api.l9.Attributes) self).j;
                    ((Object[]) o1)[i0] = arg2;
                    arg2 = ((api.l9.Attributes) self).i;
                    arg2 = ((Object[]) arg2)[i0];
                    iA2 = ((api.java.lang.String) arg2).$equals(arg1);
                    if (iA2 != 0) { block = 4; continue; }
                case 2:
                    arg2 = ((api.l9.Attributes) self).i;
                    ((Object[]) arg2)[i0] = arg1;
                    block = 4; continue;
                case 3:
                    ((api.l9.Attributes) self).d(arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** F(I)V */
    public static void F(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).e;
                    i1 = 1;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.b(i0);
                    i0 = ((api.l9.Attributes) self).e;
                    i0 = i0 - arg1;
                    i0 = i0 - i1;
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.l9.Attributes) self).i;
                    i3 = arg1 + 1;
                    api.java.lang.System.arraycopy(o2, i3, o2, arg1, i0);
                    o2 = ((api.l9.Attributes) self).j;
                    api.java.lang.System.arraycopy(o2, i3, o2, arg1, i0);
                case 5:
                    arg1 = ((api.l9.Attributes) self).e;
                    arg1 = arg1 - i1;
                    ((api.l9.Attributes) self).e = arg1;
                    o0 = ((api.l9.Attributes) self).i;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[arg1] = o1;
                    o0 = ((api.l9.Attributes) self).j;
                    ((Object[]) o0)[arg1] = o1;
                    return;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attributes) self).k();
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Ll9/b; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.l9.Attributes) self).e;
        i0 = i0 + 1;
        ((api.l9.Attributes) self).h(i0);
        o0 = ((api.l9.Attributes) self).i;
        i1 = ((api.l9.Attributes) self).e;
        ((Object[]) o0)[i1] = arg1;
        arg1 = ((api.l9.Attributes) self).j;
        ((Object[]) arg1)[i1] = arg2;
        i1 = i1 + 1;
        ((api.l9.Attributes) self).e = i1;
        return self;
    }

    /** e(Ll9/b;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) arg1).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.l9.Attributes) self).e;
                    i1 = ((api.l9.Attributes) arg1).e;
                    i0 = i0 + i1;
                    ((api.l9.Attributes) self).h(i0);
                    arg1 = ((api.l9.Attributes) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.l9.Attribute.class);
                    ((api.l9.Attributes) self).C(o0);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    if (o1 == o2) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.l9.Attributes.class);
                    i1 = ((api.l9.Attributes) self).e;
                    i2 = ((api.l9.Attributes) arg1).e;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = ((api.l9.Attributes) self).i;
                    o2 = ((api.l9.Attributes) arg1).i;
                    i1 = api.java.util.Arrays.$equals(o1, o2);
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    o0 = ((api.l9.Attributes) self).j;
                    arg1 = ((api.l9.Attributes) arg1).j;
                    iA1 = api.java.util.Arrays.$equals(o0, arg1);
                    return iA1;
                case 10:
                    return i0;
            }
        }
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.l9.Attributes) self).e;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.l9.Attributes) self).e;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.l9.Attributes) self).i;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.l9.Attributes) self).z(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o2 = api.l9.Attribute.$allocate();
                    o3 = ((api.l9.Attributes) self).i;
                    o3 = ((Object[]) o3)[i1];
                    o4 = ((api.l9.Attributes) self).j;
                    o4 = ((Object[]) o4)[i1];
                    ((api.l9.Attribute) o2).$init(o3, o4, self);
                    ((api.java.util.ArrayList) o0).add(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    return o0;
            }
        }
    }

    /** h(I)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).e;
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.d(i0);
                    o0 = ((api.l9.Attributes) self).i;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < arg1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i2 = 2;
                    if (i1 < i2) { block = 7; continue; }
                case 6:
                    i1 = ((api.l9.Attributes) self).e;
                    i2 = i2 * i1;
                case 7:
                    if (arg1 <= i2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = i2;
                case 10:
                    o0 = api.l9.Attributes.l(o0, arg1);
                    ((api.l9.Attributes) self).i = o0;
                    o0 = ((api.l9.Attributes) self).j;
                    oA1 = api.l9.Attributes.l(o0, arg1);
                    ((api.l9.Attributes) self).j = oA1;
                    return;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.l9.Attributes) self).e;
        i0 = i0 * 31;
        o1 = ((api.l9.Attributes) self).i;
        i1 = api.java.util.Arrays.$hashCode(o1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.l9.Attributes) self).j;
        i1 = api.java.util.Arrays.$hashCode(o1);
        i0 = i0 + i1;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).e;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Attributes$a.$allocate();
        ((api.l9.Attributes$a) o0).$init(self);
        return o0;
    }

    /** k()Ll9/b; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.l9.Attributes.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    i1 = ((api.l9.Attributes) self).e;
                    ((api.l9.Attributes) o0).e = i1;
                    o1 = ((api.l9.Attributes) self).i;
                    i2 = ((api.l9.Attributes) self).e;
                    o1 = api.l9.Attributes.l(o1, i2);
                    ((api.l9.Attributes) self).i = o1;
                    o1 = ((api.l9.Attributes) self).j;
                    i2 = ((api.l9.Attributes) self).e;
                    o1 = api.l9.Attributes.l(o1, i2);
                    ((api.l9.Attributes) self).j = o1;
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** m(Lorg/jsoup/parser/f;)I */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA1 = ((api.org.jsoup.parser.ParseSettings) arg1).d();
                    i0 = i1;
                case 3:
                    o2 = ((api.l9.Attributes) self).i;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i2) { block = 15; continue; }
                case 4:
                    i2 = i1 + 1;
                    i3 = i2;
                case 5:
                    o4 = ((api.l9.Attributes) self).i;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i3 >= i5) { block = 14; continue; }
                case 6:
                    o5 = ((Object[]) o4)[i3];
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((Object[]) o4)[i1];
                    i4 = ((api.java.lang.String) o4).$equals(o5);
                    if (i4 != 0) { block = 12; continue; }
                case 10:
                    if (iA1 != 0) { block = 13; continue; }
                case 11:
                    o4 = ((api.l9.Attributes) self).i;
                    o5 = ((Object[]) o4)[i1];
                    o4 = ((Object[]) o4)[i3];
                    i4 = ((api.java.lang.String) o5).equalsIgnoreCase(o4);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    i0 = i0 + 1;
                    ((api.l9.Attributes) self).F(i3);
                    i3 = i3 + -1;
                case 13:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 14:
                    i1 = i2;
                    block = 3; continue;
                case 15:
                    return i0;
            }
        }
    }

    /** o(Ljava/lang/String;)Ljava/lang/String; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.l9.Attributes) self).w(arg1);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    o0 = ((api.l9.Attributes) self).j;
                    arg1 = ((Object[]) o0)[iA1];
                    arg1 = api.l9.Attributes.j(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/String;)Ljava/lang/String; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.l9.Attributes) self).x(arg1);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    block = 3; continue;
                case 2:
                    o0 = ((api.l9.Attributes) self).j;
                    arg1 = ((Object[]) o0)[iA1];
                    arg1 = api.l9.Attributes.j(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** r(Ljava/lang/String;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.l9.Attributes) self).w(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** s(Ljava/lang/String;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.l9.Attributes) self).x(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.l9.Attributes) self).e;
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.l9.Attributes) self).i;
                    o2 = ((Object[]) o2)[i0];
                    i2 = ((api.l9.Attributes) self).z(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** t()Ljava/lang/String; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                case 1:
                    try {
                        o1 = api.l9.Document.$allocate();
                        o2 = "";
                        ((api.l9.Document) o1).$init(o2);
                        o1 = ((api.l9.Document) o1).R0();
                        ((api.l9.Attributes) self).u(o0, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.k9.StringUtil.n(o0);
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.i9.SerializationException.$allocate();
                    ((api.i9.SerializationException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attributes) self).t();
        return o0;
    }

    /** u(Ljava/lang/Appendable;Ll9/f$a;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Attributes) self).e;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 9; continue; }
                case 2:
                    o2 = ((api.l9.Attributes) self).i;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.l9.Attributes) self).z(o2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o2 = ((api.l9.Attributes) self).i;
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.l9.Attributes) self).j;
                    o3 = ((Object[]) o3)[i1];
                    i4 = 32;
                    o4 = ((api.java.lang.Appendable) arg1).append(i4);
                    ((api.java.lang.Appendable) o4).append(o2);
                    i2 = api.l9.Attribute.i(o2, o3, arg2);
                    if (i2 != 0) { block = 8; continue; }
                case 5:
                    o2 = "=\"";
                    ((api.java.lang.Appendable) arg1).append(o2);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = "";
                case 7:
                    o5 = o3;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i7 = 1;
                    o4 = arg1;
                    o6 = arg2;
                    api.l9.Entities.e(o4, o5, o6, i7, i8, i9);
                    i2 = 34;
                    ((api.java.lang.Appendable) arg1).append(i2);
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** w(Ljava/lang/String;)I */
    public static int w(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.l9.Attributes) self).e;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.l9.Attributes) self).i;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** x(Ljava/lang/String;)I */
    public static int x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.l9.Attributes) self).e;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.l9.Attributes) self).i;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.java.lang.String) arg1).equalsIgnoreCase(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** z(Ljava/lang/String;)Z */
    public static int z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).length();
                    i2 = 1;
                    if (i1 <= i2) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.String) arg1).charAt(i0);
                    i1 = 47;
                    if (iA1 != i1) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    return i0;
            }
        }
    }
}
