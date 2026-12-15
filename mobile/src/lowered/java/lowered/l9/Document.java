package lowered.l9;

/** Document.java (l9.f) */
public final class Document {
    /** Ll9/f$a; */
    public Object q;
    /** Lorg/jsoup/parser/g; */
    public Object r;
    /** Ll9/f$b; */
    public Object s;
    public String t;
    public boolean u;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "#root";
        o1 = api.org.jsoup.parser.ParseSettings.c;
        o0 = api.org.jsoup.parser.Tag.o(o0, o1);
        ((api.l9.Element) self).$init(o0, arg1);
        o0 = api.l9.Document$a.$allocate();
        ((api.l9.Document$a) o0).$init();
        ((api.l9.Document) self).q = o0;
        o0 = api.l9.Document$b.noQuirks;
        ((api.l9.Document) self).s = o0;
        i0 = 0;
        o0 = null;
        ((api.l9.Document) self).u = i0;
        ((api.l9.Document) self).t = arg1;
        return;
    }

    /** L0()Ljava/nio/charset/Charset; */
    public static Object L0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).q;
        o0 = ((api.l9.Document$a) o0).a();
        return o0;
    }

    /** M0(Ljava/nio/charset/Charset;)V */
    public static void M0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.l9.Document) self).X0(i0);
        o0 = ((api.l9.Document) self).q;
        ((api.l9.Document$a) o0).c(arg1);
        ((api.l9.Document) self).O0();
        return;
    }

    /** N0()Ll9/f; */
    public static Object N0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l9.Element) self).$parent$d0();
        o0 = bridge.Runtime.cast(o0, api.l9.Document.class);
        o1 = ((api.l9.Document) self).q;
        o1 = ((api.l9.Document$a) o1).d();
        ((api.l9.Document) o0).q = o1;
        return o0;
    }

    /** O0()V */
    public static void O0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Document) self).u;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    o0 = ((api.l9.Document) self).R0();
                    o0 = ((api.l9.Document$a) o0).k();
                    o1 = api.l9.Document$a$a.html;
                    if (o0 != o1) { block = 7; continue; }
                case 2:
                    o0 = "meta[charset]";
                    o0 = ((api.l9.Element) self).E0(o0);
                    o0 = ((api.m9.Elements) o0).b();
                    o1 = "charset";
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.l9.Document) self).L0();
                    o2 = ((api.java.nio.charset.Charset) o2).displayName();
                    ((api.l9.Element) o0).Y(o1, o2);
                    block = 6; continue;
                case 4:
                    o0 = ((api.l9.Document) self).Q0();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = "meta";
                    o0 = ((api.l9.Element) o0).U(o2);
                    o2 = ((api.l9.Document) self).L0();
                    o2 = ((api.java.nio.charset.Charset) o2).displayName();
                    ((api.l9.Element) o0).Y(o1, o2);
                case 6:
                    o0 = "meta[name=charset]";
                    o0 = ((api.l9.Element) self).E0(o0);
                    ((api.m9.Elements) o0).d();
                    block = 14; continue;
                case 7:
                    o1 = api.l9.Document$a$a.xml;
                    if (o0 != o1) { block = 14; continue; }
                case 8:
                    o0 = ((api.l9.Node) self).j();
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.l9.Node.class);
                    i2 = (o0 instanceof api.l9.XmlDeclaration ? 1 : 0);
                    o3 = "1.0";
                    o4 = "encoding";
                    o5 = "xml";
                    o6 = "version";
                    if (i2 == 0) { block = 13; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.l9.XmlDeclaration.class);
                    o2 = ((api.l9.XmlDeclaration) o0).W();
                    i2 = ((api.java.lang.String) o2).$equals(o5);
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.l9.Document) self).L0();
                    o1 = ((api.java.nio.charset.Charset) o1).displayName();
                    ((api.l9.XmlDeclaration) o0).d(o4, o1);
                    o1 = ((api.l9.XmlDeclaration) o0).c(o6);
                    if (o1 == null) { block = 14; continue; }
                case 11:
                    ((api.l9.XmlDeclaration) o0).d(o6, o3);
                    block = 14; continue;
                case 12:
                    o0 = api.l9.XmlDeclaration.$allocate();
                    ((api.l9.XmlDeclaration) o0).$init(o5, i1);
                    ((api.l9.XmlDeclaration) o0).d(o6, o3);
                    o1 = ((api.l9.Document) self).L0();
                    o1 = ((api.java.nio.charset.Charset) o1).displayName();
                    ((api.l9.XmlDeclaration) o0).d(o4, o1);
                    ((api.l9.Element) self).z0(o0);
                    block = 14; continue;
                case 13:
                    o0 = api.l9.XmlDeclaration.$allocate();
                    ((api.l9.XmlDeclaration) o0).$init(o5, i1);
                    ((api.l9.XmlDeclaration) o0).d(o6, o3);
                    o1 = ((api.l9.Document) self).L0();
                    o1 = ((api.java.nio.charset.Charset) o1).displayName();
                    ((api.l9.XmlDeclaration) o0).d(o4, o1);
                    ((api.l9.Element) self).z0(o0);
                case 14:
                    return;
            }
        }
    }

    /** P0(Ljava/lang/String;Ll9/m;)Ll9/h; */
    public static Object P0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Node) arg2).u();
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.l9.Element.class);
                    return arg2;
                case 2:
                    i0 = ((api.l9.Node) arg2).i();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o2 = ((api.l9.Node) arg2).h(i1);
                    o2 = ((api.l9.Document) self).P0(arg1, o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** Q0()Ll9/h; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = "head";
        o0 = ((api.l9.Document) self).P0(o0, self);
        return o0;
    }

    /** R0()Ll9/f$a; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).q;
        return o0;
    }

    /** S0(Lorg/jsoup/parser/g;)Ll9/f; */
    public static Object S0(Object self, Object arg1) throws Throwable {
        ((api.l9.Document) self).r = arg1;
        return self;
    }

    /** T0()Lorg/jsoup/parser/g; */
    public static Object T0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).r;
        return o0;
    }

    /** U0()Ll9/f$b; */
    public static Object U0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).s;
        return o0;
    }

    /** V0(Ll9/f$b;)Ll9/f; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        ((api.l9.Document) self).s = arg1;
        return self;
    }

    /** W0()Ljava/lang/String; */
    public static Object W0(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "title";
                    o0 = ((api.l9.Element) self).l0(o0);
                    o0 = ((api.m9.Elements) o0).b();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l9.Element) o0).J0();
                    o0 = api.k9.StringUtil.l(o0);
                    o0 = ((api.java.lang.String) o0).trim();
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    return o0;
            }
        }
    }

    /** X0(Z)V */
    public static void X0(Object self, int arg1) throws Throwable {
        ((api.l9.Document) self).u = arg1;
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).N0();
        return o0;
    }

    /** d0()Ll9/h; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).N0();
        return o0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Document) self).N0();
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = "#document";
        return o0;
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Element) self).$parent$o0();
        return o0;
    }
}
