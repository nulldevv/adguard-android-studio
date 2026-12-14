package lowered.l9;

/** l9.h */
public final class h {
    /** Ljava/util/List; */
    public static Object n;
    /** Ljava/util/regex/Pattern; */
    public static Object o;
    public static String p;
    /** Lorg/jsoup/parser/h; */
    public Object j;
    /** Ljava/lang/ref/WeakReference; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ll9/b; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        api.l9.h.n = o0;
        o0 = "\\s+";
        o0 = api.java.util.regex.Pattern.compile(o0);
        api.l9.h.o = o0;
        o0 = "baseUri";
        o0 = api.l9.b.y(o0);
        api.l9.h.p = o0;
        return;
    }

    /** <init>(Lorg/jsoup/parser/h;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.l9.h) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lorg/jsoup/parser/h;Ljava/lang/String;Ll9/b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.l9.m) self).$init();
                    api.j9.d.j(arg1);
                    o0 = api.l9.h.n;
                    ((api.l9.h) self).l = o0;
                    ((api.l9.h) self).m = arg3;
                    ((api.l9.h) self).j = arg1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.l9.m) self).L(arg2);
                case 2:
                    return;
            }
        }
    }

    /** A0(Ll9/m;)Z */
    public static int A0(Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.l9.h ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.l9.h.class);
                    i0 = i1;
                case 2:
                    o2 = ((api.l9.h) arg1).j;
                    i2 = ((api.org.jsoup.parser.h) o2).k();
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    arg1 = ((api.l9.h) arg1).y0();
                    i0 = i0 + i3;
                    i2 = 6;
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    if (arg1 != null) { block = 2; continue; }
                case 6:
                    return i1;
            }
        }
    }

    /** D0(Ll9/h;Ljava/lang/String;)Ljava/lang/String; */
    public static Object D0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.l9.h) arg1).q();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.l9.h) arg1).m;
                    i0 = ((api.l9.b) o0).r(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.l9.h) arg1).m;
                    arg1 = ((api.l9.b) arg1).o(arg2);
                    return arg1;
                case 4:
                    arg1 = ((api.l9.h) arg1).y0();
                    block = 0; continue;
                case 5:
                    arg1 = "";
                    return arg1;
            }
        }
    }

    /** R(Ljava/lang/StringBuilder;Ll9/p;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        api.l9.h.V(arg1, arg2);
        return;
    }

    /** S(Ll9/h;)Lorg/jsoup/parser/h; */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.l9.h) arg1).j;
        return arg1;
    }

    /** V(Ljava/lang/StringBuilder;Ll9/p;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.p) arg2).V();
                    o1 = ((api.l9.m) arg2).e;
                    i1 = api.l9.h.A0(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    iA1 = (arg2 instanceof api.l9.c ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = api.l9.p.Y(arg1);
                    api.k9.c.a(arg1, o0, iA1);
                    block = 5; continue;
                case 4:
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 5:
                    return;
            }
        }
    }

    /** W(Ll9/h;Ljava/lang/StringBuilder;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.h) arg1).j;
                    arg1 = ((api.org.jsoup.parser.h) arg1).c();
                    o0 = "br";
                    iA0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = api.l9.p.Y(arg2);
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = " ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                case 3:
                    return;
            }
        }
    }

    /** r0(Ll9/h;Ljava/util/List;)I */
    public static int r0(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg2).get(i2);
                    if (o3 != arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** B()Ll9/m; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).y0();
        return o0;
    }

    /** B0()Ll9/h; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.m) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.l9.h) self).y0();
                    o0 = ((api.l9.h) o0).b0();
                    i2 = api.l9.h.r0(self, o0);
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + -1;
                    o0 = ((api.java.util.List) o0).get(i2);
                    o0 = bridge.Runtime.cast(o0, api.l9.h.class);
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** C0()Ll9/h; */
    public static Object C0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.m) self).$parent$K();
        o0 = bridge.Runtime.cast(o0, api.l9.h.class);
        return o0;
    }

    /** E0(Ljava/lang/String;)Lm9/c; */
    public static Object E0(Object self, Object arg1) throws Throwable {
        arg1 = api.m9.i.a(arg1, self);
        return arg1;
    }

    /** F0(Ljava/lang/String;)Ll9/h; */
    public static Object F0(Object self, Object arg1) throws Throwable {
        arg1 = api.m9.i.c(arg1, self);
        return arg1;
    }

    /** G0()Lm9/c; */
    public static Object G0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.m) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.m9.c.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.m9.c) o0).$init(i1);
                    return o0;
                case 2:
                    o0 = ((api.l9.h) self).y0();
                    o0 = ((api.l9.h) o0).b0();
                    o1 = api.m9.c.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    i2 = i2 + -1;
                    ((api.m9.c) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.h.class);
                    if (o2 == self) { block = 3; continue; }
                case 5:
                    ((api.java.util.AbstractCollection) o1).add(o2);
                    block = 3; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** H0()Lorg/jsoup/parser/h; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).j;
        return o0;
    }

    /** I0()Ljava/lang/String; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).j;
        o0 = ((api.org.jsoup.parser.h) o0).c();
        return o0;
    }

    /** J0()Ljava/lang/String; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.k9.c.b();
        o1 = api.l9.h$a.$allocate();
        ((api.l9.h$a) o1).$init(self, o0);
        api.m9.f.b(o1, self);
        o0 = api.k9.c.n(o0);
        o0 = ((api.java.lang.String) o0).trim();
        return o0;
    }

    /** K()Ll9/m; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).C0();
        return o0;
    }

    /** K0()Ljava/util/List; */
    public static Object K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.l9.h) self).l;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.m.class);
                    i3 = (o2 instanceof api.l9.p ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.l9.p.class);
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                    return o0;
            }
        }
    }

    /** T(Ll9/m;)Ll9/h; */
    public static Object T(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        api.j9.d.j(arg1);
        ((api.l9.m) self).H(arg1);
        ((api.l9.h) self).o();
        o0 = ((api.l9.h) self).l;
        ((api.java.util.List) o0).add(arg1);
        o0 = ((api.l9.h) self).l;
        i0 = ((api.java.util.List) o0).size();
        i0 = i0 + -1;
        ((api.l9.m) arg1).O(i0);
        return self;
    }

    /** U(Ljava/lang/String;)Ll9/h; */
    public static Object U(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.l9.h.$allocate();
        o1 = api.l9.n.b(self);
        o1 = ((api.org.jsoup.parser.g) o1).e();
        arg1 = api.org.jsoup.parser.h.o(arg1, o1);
        o1 = ((api.l9.h) self).f();
        ((api.l9.h) o0).$init(arg1, o1);
        ((api.l9.h) self).T(o0);
        return o0;
    }

    /** Y(Ljava/lang/String;Ljava/lang/String;)Ll9/h; */
    public static Object Y(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l9.m) self).$parent$d(arg1, arg2);
        return self;
    }

    /** Z(Ll9/m;)Ll9/h; */
    public static Object Z(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.m) self).$parent$g(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l9.h.class);
        return arg1;
    }

    /** a0(I)Ll9/h; */
    public static Object a0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.l9.h) self).b0();
        oA1 = ((api.java.util.List) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.l9.h.class);
        return oA1;
    }

    /** b0()Ljava/util/List; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 8; continue; }
                case 2:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.l9.h) self).l;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.l9.m.class);
                    i4 = (o3 instanceof api.l9.h ? 1 : 0);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = bridge.Runtime.cast(o3, api.l9.h.class);
                    ((api.java.util.List) o1).add(o3);
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    o0 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o0).$init(o1);
                    ((api.l9.h) self).k = o0;
                    o0 = o1;
                case 8:
                    return o0;
            }
        }
    }

    /** c0()Lm9/c; */
    public static Object c0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m9.c.$allocate();
        o1 = ((api.l9.h) self).b0();
        ((api.m9.c) o0).$init(o1);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).d0();
        return o0;
    }

    /** d0()Ll9/h; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.m) self).$parent$k();
        o0 = bridge.Runtime.cast(o0, api.l9.h.class);
        return o0;
    }

    /** e()Ll9/b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.h) self).q();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.l9.b.$allocate();
                    ((api.l9.b) o0).$init();
                    ((api.l9.h) self).m = o0;
                case 2:
                    o0 = ((api.l9.h) self).m;
                    return o0;
            }
        }
    }

    /** e0()Ljava/lang/String; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.c.b();
                    o1 = ((api.l9.h) self).l;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.m.class);
                    i3 = (o2 instanceof api.l9.e ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.l9.e.class);
                    o2 = ((api.l9.e) o2).V();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 4:
                    i3 = (o2 instanceof api.l9.d ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.l9.d.class);
                    o2 = ((api.l9.d) o2).W();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 6:
                    i3 = (o2 instanceof api.l9.h ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.l9.h.class);
                    o2 = ((api.l9.h) o2).e0();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 8:
                    i3 = (o2 instanceof api.l9.c ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.l9.c.class);
                    o2 = ((api.l9.p) o2).V();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 10:
                    o0 = api.k9.c.n(o0);
                    return o0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.l9.h.p;
        o0 = api.l9.h.D0(self, o0);
        return o0;
    }

    /** g0(Ll9/m;)Ll9/h; */
    public static Object g0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.l9.m) self).$parent$l(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.l9.h.class);
                    o0 = ((api.l9.h) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l9.b) o0).k();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.l9.h) arg1).m = o0;
                    o0 = api.l9.h$b.$allocate();
                    o1 = ((api.l9.h) self).l;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.l9.h$b) o0).$init(arg1, i1);
                    ((api.l9.h) arg1).l = o0;
                    o1 = ((api.l9.h) self).l;
                    ((api.java.util.List) o0).addAll(o1);
                    o0 = ((api.l9.h) self).f();
                    ((api.l9.m) arg1).L(o0);
                    return arg1;
            }
        }
    }

    /** h0()I */
    public static int h0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).y0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.l9.h) self).y0();
                    o0 = ((api.l9.h) o0).b0();
                    i0 = api.l9.h.r0(self, o0);
                    return i0;
            }
        }
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l9.h) self).l;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** i0()Ll9/h; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).l;
        ((api.java.util.List) o0).clear();
        return self;
    }

    /** j0()Lm9/c; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.m9.d$a.$allocate();
        ((api.m9.d$a) o0).$init();
        o0 = api.m9.a.a(o0, self);
        return o0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).d0();
        return o0;
    }

    /** k0(Ljava/lang/String;Ljava/lang/String;)Lm9/c; */
    public static Object k0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.m9.d$e.$allocate();
        ((api.m9.d$e) o0).$init(arg1, arg2);
        arg1 = api.m9.a.a(o0, self);
        return arg1;
    }

    /** l(Ll9/m;)Ll9/m; */
    public static Object l(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.h) self).g0(arg1);
        return arg1;
    }

    /** l0(Ljava/lang/String;)Lm9/c; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        api.j9.d.h(arg1);
        arg1 = api.k9.b.b(arg1);
        o0 = api.m9.d$J.$allocate();
        ((api.m9.d$J) o0).$init(arg1);
        arg1 = api.m9.a.a(o0, self);
        return arg1;
    }

    /** m(Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l9.h) self).e();
        o1 = api.l9.h.p;
        ((api.l9.b) o0).B(o1, arg1);
        return;
    }

    /** m0(Ljava/lang/String;)Z */
    public static int m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.h) self).q();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.l9.h) self).m;
                    o2 = "class";
                    o0 = ((api.l9.b) o0).q(o2);
                    i2 = ((api.java.lang.String) o0).length();
                    i9 = ((api.java.lang.String) arg1).length();
                    if (i2 == 0) { block = 21; continue; }
                case 3:
                    if (i2 >= i9) { block = 5; continue; }
                case 4:
                    block = 21; continue;
                case 5:
                    if (i2 != i9) { block = 7; continue; }
                case 6:
                    iA1 = ((api.java.lang.String) arg1).equalsIgnoreCase(o0);
                    return iA1;
                case 7:
                    i3 = i1;
                    i10 = i3;
                    i11 = i10;
                case 8:
                    if (i11 >= i2) { block = 18; continue; }
                case 9:
                    i4 = ((api.java.lang.String) o0).charAt(i11);
                    i4 = api.java.lang.Character.isWhitespace(i4);
                    i12 = 1;
                    if (i4 == 0) { block = 15; continue; }
                case 10:
                    if (i3 == 0) { block = 17; continue; }
                case 11:
                    i3 = i11 - i10;
                    if (i3 != i9) { block = 14; continue; }
                case 12:
                    i4 = 1;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    i5 = i10;
                    o6 = arg1;
                    i8 = i9;
                    i3 = ((api.java.lang.String) o3).regionMatches(i4, i5, o6, i7, i8);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    return i12;
                case 14:
                    i3 = i1;
                    block = 17; continue;
                case 15:
                    if (i3 != 0) { block = 17; continue; }
                case 16:
                    i10 = i11;
                    i3 = i12;
                case 17:
                    i11 = i11 + 1;
                    block = 8; continue;
                case 18:
                    if (i3 == 0) { block = 21; continue; }
                case 19:
                    i2 = i2 - i10;
                    if (i2 != i9) { block = 21; continue; }
                case 20:
                    i4 = 1;
                    i7 = 0;
                    o7 = null;
                    o3 = o0;
                    i5 = i10;
                    o6 = arg1;
                    i8 = i9;
                    iA1 = ((api.java.lang.String) o3).regionMatches(i4, i5, o6, i7, i8);
                    return iA1;
                case 21:
                    return i1;
            }
        }
    }

    /** n()Ll9/m; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).i0();
        return o0;
    }

    /** n0(Ljava/lang/Appendable;)Ljava/lang/Appendable; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.l9.h) self).l;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.l9.m.class);
                    ((api.l9.m) o2).x(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** o()Ljava/util/List; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).l;
                    o1 = api.l9.h.n;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.l9.h$b.$allocate();
                    i1 = 4;
                    ((api.l9.h$b) o0).$init(self, i1);
                    ((api.l9.h) self).l = o0;
                case 2:
                    o0 = ((api.l9.h) self).l;
                    return o0;
            }
        }
    }

    /** o0()Ljava/lang/String; */
    public static Object o0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.c.b();
                    ((api.l9.h) self).n0(o0);
                    o0 = api.k9.c.n(o0);
                    o1 = api.l9.n.a(self);
                    i1 = ((api.l9.f$a) o1).j();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.String) o0).trim();
                case 2:
                    return o0;
            }
        }
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).m;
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

    /** q0()Ljava/lang/String; */
    public static Object q0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.h) self).q();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.l9.h) self).m;
                    o1 = "id";
                    o0 = ((api.l9.b) o0).q(o1);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** s0()Z */
    public static int s0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l9.h) self).j;
        i0 = ((api.org.jsoup.parser.h) o0).d();
        return i0;
    }

    /** t0(Ll9/f$a;)Z */
    public static int t0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).j;
                    i0 = ((api.org.jsoup.parser.h) o0).b();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.l9.h) self).y0();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.l9.h) self).y0();
                    o0 = ((api.l9.h) o0).H0();
                    i0 = ((api.org.jsoup.parser.h) o0).b();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.l9.f$a) arg1).h();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).j;
        o0 = ((api.org.jsoup.parser.h) o0).c();
        return o0;
    }

    /** u0(Ll9/f$a;)Z */
    public static int u0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).H0();
                    i0 = ((api.org.jsoup.parser.h) o0).g();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.l9.h) self).H0();
                    i0 = ((api.org.jsoup.parser.h) o0).e();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.l9.h) self).y0();
                    i0 = ((api.l9.h) o0).s0();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.l9.m) self).D();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    iA1 = ((api.l9.f$a) arg1).h();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.l9.m) self).$parent$v();
        i0 = 0;
        o0 = null;
        ((api.l9.h) self).k = o0;
        return;
    }

    /** v0()Ljava/lang/String; */
    public static Object v0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.h) self).j;
        o0 = ((api.org.jsoup.parser.h) o0).j();
        return o0;
    }

    /** w0()Ljava/lang/String; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.k9.c.b();
        ((api.l9.h) self).x0(o0);
        o0 = api.k9.c.n(o0);
        o0 = ((api.java.lang.String) o0).trim();
        return o0;
    }

    /** x0(Ljava/lang/StringBuilder;)V */
    public static void x0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).l;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l9.m.class);
                    i2 = (o1 instanceof api.l9.p ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.l9.p.class);
                    api.l9.h.V(arg1, o1);
                    block = 1; continue;
                case 4:
                    i2 = (o1 instanceof api.l9.h ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.l9.h.class);
                    api.l9.h.W(o1, arg1);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.f$a) arg3).j();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.l9.h) self).t0(arg3);
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.l9.h) self).u0(arg3);
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = (arg1 instanceof api.java.lang.StringBuilder ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.StringBuilder.class);
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 <= 0) { block = 7; continue; }
                case 5:
                    ((api.l9.m) self).s(arg1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    ((api.l9.m) self).s(arg1, arg2, arg3);
                case 7:
                    arg2 = 60;
                    oA2 = ((api.java.lang.Appendable) arg1).append(arg2);
                    o0 = ((api.l9.h) self).I0();
                    ((api.java.lang.Appendable) oA2).append(o0);
                    oA2 = ((api.l9.h) self).m;
                    if (oA2 == null) { block = 9; continue; }
                case 8:
                    ((api.l9.b) oA2).u(arg1, arg3);
                case 9:
                    oA2 = ((api.l9.h) self).l;
                    arg2 = ((api.java.util.List) oA2).isEmpty();
                    i0 = 62;
                    if (arg2 == 0) { block = 15; continue; }
                case 10:
                    oA2 = ((api.l9.h) self).j;
                    arg2 = ((api.org.jsoup.parser.h) oA2).i();
                    if (arg2 == 0) { block = 15; continue; }
                case 11:
                    oA2 = ((api.l9.f$a) arg3).k();
                    arg3 = api.l9.f$a$a.html;
                    if (oA2 != arg3) { block = 14; continue; }
                case 12:
                    oA2 = ((api.l9.h) self).j;
                    arg2 = ((api.org.jsoup.parser.h) oA2).e();
                    if (arg2 == 0) { block = 14; continue; }
                case 13:
                    ((api.java.lang.Appendable) arg1).append(i0);
                    block = 16; continue;
                case 14:
                    oA2 = " />";
                    ((api.java.lang.Appendable) arg1).append(oA2);
                    block = 16; continue;
                case 15:
                    ((api.java.lang.Appendable) arg1).append(i0);
                case 16:
                    return;
            }
        }
    }

    /** y0()Ll9/h; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.m) self).e;
        o0 = bridge.Runtime.cast(o0, api.l9.h.class);
        return o0;
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.l9.h) self).j;
                    i0 = ((api.org.jsoup.parser.h) o0).i();
                    if (i0 != 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.l9.f$a) arg3).j();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 4:
                    o0 = ((api.l9.h) self).j;
                    i0 = ((api.org.jsoup.parser.h) o0).b();
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = ((api.l9.f$a) arg3).h();
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 > i1) { block = 9; continue; }
                case 7:
                    o0 = ((api.l9.h) self).l;
                    i0 = ((api.java.util.List) o0).size();
                    if (i0 != i1) { block = 10; continue; }
                case 8:
                    o0 = ((api.l9.h) self).l;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    i0 = (o0 instanceof api.l9.p ? 1 : 0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    ((api.l9.m) self).s(arg1, arg2, arg3);
                case 10:
                    oA2 = "</";
                    arg1 = ((api.java.lang.Appendable) arg1).append(oA2);
                    oA2 = ((api.l9.h) self).I0();
                    arg1 = ((api.java.lang.Appendable) arg1).append(oA2);
                    arg2 = 62;
                    ((api.java.lang.Appendable) arg1).append(arg2);
                case 11:
                    return;
            }
        }
    }

    /** z0(Ll9/m;)Ll9/h; */
    public static Object z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        api.j9.d.j(arg1);
        i0 = 0;
        o0 = null;
        arg1 = new api.l9.m[] {(api.l9.m) arg1};
        ((api.l9.m) self).b(i0, arg1);
        return self;
    }
}
