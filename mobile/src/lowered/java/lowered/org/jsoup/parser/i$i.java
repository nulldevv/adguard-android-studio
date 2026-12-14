package lowered.org.jsoup.parser;

/** org.jsoup.parser.i$i */
public final class i$i {
    public String b;
    public String c;
    public String d;
    /** Ljava/lang/StringBuilder; */
    public Object e;
    public String f;
    public boolean g;
    public boolean h;
    public boolean i;
    /** Ll9/b; */
    public Object j;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.i) self).$init(o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.org.jsoup.parser.i$i) self).e = o0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.i$i) self).g = i0;
        ((api.org.jsoup.parser.i$i) self).h = i0;
        ((api.org.jsoup.parser.i$i) self).i = i0;
        return;
    }

    /** A()Ljava/lang/String; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).b;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    api.j9.d.b(i0);
                    o0 = ((api.org.jsoup.parser.i$i) self).b;
                    return o0;
            }
        }
    }

    /** B(Ljava/lang/String;)Lorg/jsoup/parser/i$i; */
    public static Object B(Object self, Object arg1) throws Throwable {
        ((api.org.jsoup.parser.i$i) self).b = arg1;
        arg1 = api.k9.b.a(arg1);
        ((api.org.jsoup.parser.i$i) self).c = arg1;
        return self;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.l9.b.$allocate();
                    ((api.l9.b) o0).$init();
                    ((api.org.jsoup.parser.i$i) self).j = o0;
                case 2:
                    o0 = ((api.org.jsoup.parser.i$i) self).d;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o0 = ((api.java.lang.String) o0).trim();
                    ((api.org.jsoup.parser.i$i) self).d = o0;
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 <= 0) { block = 12; continue; }
                case 4:
                    i0 = ((api.org.jsoup.parser.i$i) self).h;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.org.jsoup.parser.i$i) self).e;
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.org.jsoup.parser.i$i) self).e;
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 11; continue;
                case 7:
                    o0 = ((api.org.jsoup.parser.i$i) self).f;
                    block = 11; continue;
                case 8:
                    i0 = ((api.org.jsoup.parser.i$i) self).g;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = "";
                    block = 11; continue;
                case 10:
                    o0 = o1;
                case 11:
                    o2 = ((api.org.jsoup.parser.i$i) self).j;
                    o3 = ((api.org.jsoup.parser.i$i) self).d;
                    ((api.l9.b) o2).d(o3, o0);
                case 12:
                    ((api.org.jsoup.parser.i$i) self).d = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.i$i) self).g = i0;
                    ((api.org.jsoup.parser.i$i) self).h = i0;
                    o0 = ((api.org.jsoup.parser.i$i) self).e;
                    api.org.jsoup.parser.i.n(o0);
                    ((api.org.jsoup.parser.i$i) self).f = o1;
                    return;
            }
        }
    }

    /** D()Ljava/lang/String; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.i$i) self).c;
        return o0;
    }

    /** E()Lorg/jsoup/parser/i$i; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.i$i) self).b = o0;
        ((api.org.jsoup.parser.i$i) self).c = o0;
        ((api.org.jsoup.parser.i$i) self).d = o0;
        o1 = ((api.org.jsoup.parser.i$i) self).e;
        api.org.jsoup.parser.i.n(o1);
        ((api.org.jsoup.parser.i$i) self).f = o0;
        i1 = 0;
        o1 = null;
        ((api.org.jsoup.parser.i$i) self).g = i1;
        ((api.org.jsoup.parser.i$i) self).h = i1;
        ((api.org.jsoup.parser.i$i) self).i = i1;
        ((api.org.jsoup.parser.i$i) self).j = o0;
        return self;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.org.jsoup.parser.i$i) self).g = i0;
        return;
    }

    /** m()Lorg/jsoup/parser/i; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.i$i) self).E();
        return o0;
    }

    /** p(C)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.String.valueOf$2(arg1);
        ((api.org.jsoup.parser.i$i) self).q(oA1);
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.String) o0).concat(arg1);
                case 3:
                    ((api.org.jsoup.parser.i$i) self).d = arg1;
                    return;
            }
        }
    }

    /** r(C)V */
    public static void r(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.org.jsoup.parser.i$i) self).w();
        o0 = ((api.org.jsoup.parser.i$i) self).e;
        ((api.java.lang.StringBuilder) o0).append$3(arg1);
        return;
    }

    /** s(Ljava/lang/String;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.i$i) self).w();
                    o0 = ((api.org.jsoup.parser.i$i) self).e;
                    i0 = ((api.java.lang.StringBuilder) o0).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.i$i) self).f = arg1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.org.jsoup.parser.i$i) self).e;
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 3:
                    return;
            }
        }
    }

    /** t([I)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.org.jsoup.parser.i$i) self).w();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    o3 = ((api.org.jsoup.parser.i$i) self).e;
                    ((api.java.lang.StringBuilder) o3).appendCodePoint(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** u(C)V */
    public static void u(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.String.valueOf$2(arg1);
        ((api.org.jsoup.parser.i$i) self).v(oA1);
        return;
    }

    /** v(Ljava/lang/String;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.String) o0).concat(arg1);
                case 3:
                    ((api.org.jsoup.parser.i$i) self).b = arg1;
                    arg1 = api.k9.b.a(arg1);
                    ((api.org.jsoup.parser.i$i) self).c = arg1;
                    return;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.org.jsoup.parser.i$i) self).h = i0;
                    o0 = ((api.org.jsoup.parser.i$i) self).f;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.i$i) self).e;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.org.jsoup.parser.i$i) self).f = o0;
                case 2:
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).d;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.org.jsoup.parser.i$i) self).C();
                case 2:
                    return;
            }
        }
    }

    /** y()Ll9/b; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.i$i) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.l9.b.$allocate();
                    ((api.l9.b) o0).$init();
                    ((api.org.jsoup.parser.i$i) self).j = o0;
                case 2:
                    o0 = ((api.org.jsoup.parser.i$i) self).j;
                    return o0;
            }
        }
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.i$i) self).i;
        return i0;
    }
}
