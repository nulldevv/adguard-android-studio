package lowered.l9;

/** Node.java (l9.m) */
public abstract class Node {
    /** Ll9/m; */
    public Object e;
    public int i;

    /** e()Ll9/b; */
    public abstract Object e();

    /** f()Ljava/lang/String; */
    public abstract String f();

    /** i()I */
    public abstract int i();

    /** m(Ljava/lang/String;)V */
    public abstract void m(String arg1);

    /** n()Ll9/m; */
    public abstract Object n();

    /** o()Ljava/util/List; */
    public abstract Object o();

    /** q()Z */
    public abstract boolean q();

    /** u()Ljava/lang/String; */
    public abstract String u();

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public abstract void y(Object arg1, int arg2, Object arg3);

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public abstract void z(Object arg1, int arg2, Object arg3);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** A()Ll9/f; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).K();
                    i1 = (o0 instanceof api.l9.Document ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.l9.Document.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** B()Ll9/m; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).e;
        return o0;
    }

    /** C()Ll9/m; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).e;
        return o0;
    }

    /** D()Ll9/m; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.l9.Node) self).i;
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.l9.Node) o0).o();
                    i1 = ((api.l9.Node) self).i;
                    i1 = i1 + -1;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.l9.Node.class);
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** E(I)V */
    public static void E(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).o();
                case 1:
                    i1 = ((api.java.util.List) o0).size();
                    if (arg1 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.l9.Node.class);
                    ((api.l9.Node) o1).O(arg1);
                    arg1 = arg1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).e;
        api.j9.Validate.j(o0);
        o0 = ((api.l9.Node) self).e;
        ((api.l9.Node) o0).G(self);
        return;
    }

    /** G(Ll9/m;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) arg1).e;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.d(i0);
                    i0 = ((api.l9.Node) arg1).i;
                    o1 = ((api.l9.Node) self).o();
                    ((api.java.util.List) o1).remove(i0);
                    ((api.l9.Node) self).E(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.l9.Node) arg1).e = o0;
                    return;
            }
        }
    }

    /** H(Ll9/m;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        ((api.l9.Node) arg1).M(self);
        return;
    }

    /** I(Ll9/m;Ll9/m;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) arg1).e;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.d(i0);
                    api.j9.Validate.j(arg2);
                    o0 = ((api.l9.Node) arg2).e;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.l9.Node) o0).G(arg2);
                case 5:
                    i0 = ((api.l9.Node) arg1).i;
                    o1 = ((api.l9.Node) self).o();
                    ((api.java.util.List) o1).set(i0, arg2);
                    ((api.l9.Node) arg2).e = self;
                    ((api.l9.Node) arg2).O(i0);
                    iA2 = 0;
                    arg2 = null;
                    ((api.l9.Node) arg1).e = arg2;
                    return;
            }
        }
    }

    /** J(Ll9/m;)V */
    public static void J(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        api.j9.Validate.j(arg1);
        o0 = ((api.l9.Node) self).e;
        api.j9.Validate.j(o0);
        o0 = ((api.l9.Node) self).e;
        ((api.l9.Node) o0).I(self, arg1);
        return;
    }

    /** K()Ll9/m; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                case 1:
                    o1 = ((api.l9.Node) o0).e;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = o1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** L(Ljava/lang/String;)V */
    public static void L(Object self, Object arg1) throws Throwable {
        api.j9.Validate.j(arg1);
        ((api.l9.Node) self).m(arg1);
        return;
    }

    /** M(Ll9/m;)V */
    public static void M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    o0 = ((api.l9.Node) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.l9.Node) o0).G(self);
                case 2:
                    ((api.l9.Node) self).e = arg1;
                    return;
            }
        }
    }

    /** O(I)V */
    public static void O(Object self, int arg1) throws Throwable {
        ((api.l9.Node) self).i = arg1;
        return;
    }

    /** P()I */
    public static int P(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.Node) self).i;
        return i0;
    }

    /** Q()Ljava/util/List; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 2:
                    o0 = ((api.l9.Node) o0).o();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    i2 = i2 + -1;
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Node.class);
                    if (o2 == self) { block = 3; continue; }
                case 5:
                    ((api.java.util.List) o1).add(o2);
                    block = 3; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.h(arg1);
                    i0 = ((api.l9.Node) self).p(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    o0 = ((api.l9.Node) self).f();
                    arg1 = ((api.l9.Node) self).c(arg1);
                    arg1 = api.k9.StringUtil.o(o0, arg1);
                    return arg1;
            }
        }
    }

    /** b(I[Ll9/m;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg2);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.l9.Node) self).o();
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) arg2)[i1];
                    o2 = ((api.l9.Node) o2).B();
                    if (o2 == null) { block = 13; continue; }
                case 3:
                    i3 = ((api.l9.Node) o2).i();
                    i4 = java.lang.reflect.Array.getLength(arg2);
                    if (i3 != i4) { block = 13; continue; }
                case 4:
                    o1 = ((api.l9.Node) o2).j();
                    i3 = java.lang.reflect.Array.getLength(arg2);
                case 5:
                    i4 = i3 + -1;
                    if (i3 <= 0) { block = 9; continue; }
                case 6:
                    o3 = ((Object[]) arg2)[i4];
                    o5 = ((api.java.util.List) o1).get(i4);
                    if (o3 == o5) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i3 = i4;
                    block = 5; continue;
                case 9:
                    ((api.l9.Node) o2).n();
                    o1 = api.java.util.Arrays.asList(arg2);
                    ((api.java.util.List) o0).addAll(arg1, o1);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                case 10:
                    i1 = i0 + -1;
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    o0 = ((Object[]) arg2)[i1];
                    ((api.l9.Node) o0).e = self;
                    i0 = i1;
                    block = 10; continue;
                case 12:
                    ((api.l9.Node) self).E(arg1);
                    return;
                case 13:
                    api.j9.Validate.f(arg2);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                case 14:
                    if (i1 >= i2) { block = 16; continue; }
                case 15:
                    o3 = ((Object[]) arg2)[i1];
                    ((api.l9.Node) self).H(o3);
                    i1 = i1 + 1;
                    block = 14; continue;
                case 16:
                    arg2 = api.java.util.Arrays.asList(arg2);
                    ((api.java.util.List) o0).addAll(arg1, arg2);
                    ((api.l9.Node) self).E(arg1);
                    return;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    i0 = ((api.l9.Node) self).q();
                    o1 = "";
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.l9.Node) self).e();
                    o0 = ((api.l9.Attributes) o0).q(arg1);
                    i2 = ((api.java.lang.String) o0).length();
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = "abs:";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 4;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    arg1 = ((api.l9.Node) self).a(arg1);
                    return arg1;
                case 6:
                    return o1;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).k();
        return o0;
    }

    /** d(Ljava/lang/String;Ljava/lang/String;)Ll9/m; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.l9.NodeUtils.b(self);
        o0 = ((api.org.jsoup.parser.Parser) o0).e();
        arg1 = ((api.org.jsoup.parser.ParseSettings) o0).a(arg1);
        o0 = ((api.l9.Node) self).e();
        ((api.l9.Attributes) o0).E(arg1, arg2);
        return self;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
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

    /** g(Ll9/m;)Ll9/m; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.j9.Validate.j(arg1);
        o0 = ((api.l9.Node) self).e;
        api.j9.Validate.j(o0);
        o0 = ((api.l9.Node) self).e;
        i1 = ((api.l9.Node) self).i;
        arg1 = new api.l9.Node[] {(api.l9.Node) arg1};
        ((api.l9.Node) o0).b(i1, arg1);
        return self;
    }

    /** h(I)Ll9/m; */
    public static Object h(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l9.Node) self).o();
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l9.Node.class);
        return oA1;
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).o();
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.l9.Node) self).l(o0);
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                    ((api.java.util.LinkedList) o1).add(o0);
                case 1:
                    i2 = ((api.java.util.AbstractCollection) o1).isEmpty();
                    if (i2 != 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.LinkedList) o1).remove();
                    o2 = bridge.Runtime.cast(o2, api.l9.Node.class);
                    i3 = ((api.l9.Node) o2).i();
                    i4 = 0;
                    o4 = null;
                case 3:
                    if (i4 >= i3) { block = 1; continue; }
                case 4:
                    o5 = ((api.l9.Node) o2).o();
                    o6 = ((api.java.util.List) o5).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.l9.Node.class);
                    o6 = ((api.l9.Node) o6).l(o2);
                    ((api.java.util.List) o5).set(i4, o6);
                    ((api.java.util.LinkedList) o1).add(o6);
                    i4 = i4 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** l(Ll9/m;)Ll9/m; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.l9.Node.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    ((api.l9.Node) o0).e = arg1;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    block = 4; continue;
                case 3:
                    iA1 = ((api.l9.Node) self).i;
                case 4:
                    ((api.l9.Node) o0).i = iA1;
                    return o0;
                case 5:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    o0 = "abs:";
                    i0 = ((api.java.lang.String) arg1).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = 4;
                    o0 = ((api.java.lang.String) arg1).substring(i0);
                    o1 = ((api.l9.Node) self).e();
                    i1 = ((api.l9.Attributes) o1).s(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.l9.Node) self).a(o0);
                    o1 = "";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    o0 = ((api.l9.Node) self).e();
                    iA1 = ((api.l9.Attributes) o0).s(arg1);
                    return iA1;
            }
        }
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).e;
                    if (o0 == null) { block = 2; continue; }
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

    /** s(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void s(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA3 = 0;
        i0 = 10;
        arg1 = ((api.java.lang.Appendable) arg1).append(i0);
        iA3 = ((api.l9.Document$a) arg3).g();
        arg2 = arg2 * iA3;
        oA2 = api.k9.StringUtil.m(arg2);
        ((api.java.lang.Appendable) arg1).append(oA2);
        return;
    }

    /** t()Ll9/m; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.l9.Node) o0).o();
                    i2 = ((api.l9.Node) self).i;
                    i2 = i2 + 1;
                    i3 = ((api.java.util.List) o0).size();
                    if (i3 <= i2) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.List) o0).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.l9.Node.class);
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).w();
        return o0;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        return;
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k9.StringUtil.b();
        ((api.l9.Node) self).x(o0);
        o0 = api.k9.StringUtil.n(o0);
        return o0;
    }

    /** x(Ljava/lang/Appendable;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l9.Node$a.$allocate();
        o1 = api.l9.NodeUtils.a(self);
        ((api.l9.Node$a) o0).$init(arg1, o1);
        api.m9.NodeTraversor.b(o0, self);
        return;
    }
}
