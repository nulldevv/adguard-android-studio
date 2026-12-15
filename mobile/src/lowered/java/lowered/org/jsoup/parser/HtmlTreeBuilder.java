package lowered.org.jsoup.parser;

/** HtmlTreeBuilder.java (org.jsoup.parser.b) */
public final class HtmlTreeBuilder {
    /** [Ljava/lang/String; */
    public static String[] A;
    /** [Ljava/lang/String; */
    public static String[] B;
    /** [Ljava/lang/String; */
    public static String[] C;
    /** [Ljava/lang/String; */
    public static String[] D;
    /** [Ljava/lang/String; */
    public static String[] x;
    /** [Ljava/lang/String; */
    public static String[] y;
    /** [Ljava/lang/String; */
    public static String[] z;
    /** Lorg/jsoup/parser/c; */
    public Object k;
    /** Lorg/jsoup/parser/c; */
    public Object l;
    public boolean m;
    /** Ll9/h; */
    public Object n;
    /** Ll9/k; */
    public Object o;
    /** Ll9/h; */
    public Object p;
    /** Ljava/util/ArrayList; */
    public Object q;
    /** Ljava/util/List; */
    public Object r;
    /** Lorg/jsoup/parser/i$g; */
    public Object s;
    public boolean t;
    public boolean u;
    public boolean v;
    /** [Ljava/lang/String; */
    public String[] w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null, o64 = null, o65 = null, o66 = null, o67 = null, o68 = null, o69 = null, o70 = null, o71 = null, o72 = null, o73 = null, o74 = null, o75 = null, o76 = null, o77 = null, o78 = null, o79 = null;
        o6 = "td";
        o7 = "th";
        o0 = "applet";
        o1 = "caption";
        o2 = "html";
        o3 = "marquee";
        o4 = "object";
        o5 = "table";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7};
        api.org.jsoup.parser.HtmlTreeBuilder.x = o0;
        o0 = "ol";
        o1 = "ul";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.org.jsoup.parser.HtmlTreeBuilder.y = o0;
        o0 = "button";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        api.org.jsoup.parser.HtmlTreeBuilder.z = o0;
        o0 = "html";
        o1 = "table";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.org.jsoup.parser.HtmlTreeBuilder.A = o0;
        o0 = "optgroup";
        o1 = "option";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        api.org.jsoup.parser.HtmlTreeBuilder.B = o0;
        o7 = "rp";
        o8 = "rt";
        o1 = "dd";
        o2 = "dt";
        o3 = "li";
        o4 = "optgroup";
        o5 = "option";
        o6 = "p";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8};
        api.org.jsoup.parser.HtmlTreeBuilder.C = o0;
        o78 = "wbr";
        o79 = "xmp";
        o1 = "address";
        o2 = "applet";
        o3 = "area";
        o4 = "article";
        o5 = "aside";
        o6 = "base";
        o7 = "basefont";
        o8 = "bgsound";
        o9 = "blockquote";
        o10 = "body";
        o11 = "br";
        o12 = "button";
        o13 = "caption";
        o14 = "center";
        o15 = "col";
        o16 = "colgroup";
        o17 = "command";
        o18 = "dd";
        o19 = "details";
        o20 = "dir";
        o21 = "div";
        o22 = "dl";
        o23 = "dt";
        o24 = "embed";
        o25 = "fieldset";
        o26 = "figcaption";
        o27 = "figure";
        o28 = "footer";
        o29 = "form";
        o30 = "frame";
        o31 = "frameset";
        o32 = "h1";
        o33 = "h2";
        o34 = "h3";
        o35 = "h4";
        o36 = "h5";
        o37 = "h6";
        o38 = "head";
        o39 = "header";
        o40 = "hgroup";
        o41 = "hr";
        o42 = "html";
        o43 = "iframe";
        o44 = "img";
        o45 = "input";
        o46 = "isindex";
        o47 = "li";
        o48 = "link";
        o49 = "listing";
        o50 = "marquee";
        o51 = "menu";
        o52 = "meta";
        o53 = "nav";
        o54 = "noembed";
        o55 = "noframes";
        o56 = "noscript";
        o57 = "object";
        o58 = "ol";
        o59 = "p";
        o60 = "param";
        o61 = "plaintext";
        o62 = "pre";
        o63 = "script";
        o64 = "section";
        o65 = "select";
        o66 = "style";
        o67 = "summary";
        o68 = "table";
        o69 = "tbody";
        o70 = "td";
        o71 = "textarea";
        o72 = "tfoot";
        o73 = "th";
        o74 = "thead";
        o75 = "title";
        o76 = "tr";
        o77 = "ul";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29, (api.java.lang.String) o30, (api.java.lang.String) o31, (api.java.lang.String) o32, (api.java.lang.String) o33, (api.java.lang.String) o34, (api.java.lang.String) o35, (api.java.lang.String) o36, (api.java.lang.String) o37, (api.java.lang.String) o38, (api.java.lang.String) o39, (api.java.lang.String) o40, (api.java.lang.String) o41, (api.java.lang.String) o42, (api.java.lang.String) o43, (api.java.lang.String) o44, (api.java.lang.String) o45, (api.java.lang.String) o46, (api.java.lang.String) o47, (api.java.lang.String) o48, (api.java.lang.String) o49, (api.java.lang.String) o50, (api.java.lang.String) o51, (api.java.lang.String) o52, (api.java.lang.String) o53, (api.java.lang.String) o54, (api.java.lang.String) o55, (api.java.lang.String) o56, (api.java.lang.String) o57, (api.java.lang.String) o58, (api.java.lang.String) o59, (api.java.lang.String) o60, (api.java.lang.String) o61, (api.java.lang.String) o62, (api.java.lang.String) o63, (api.java.lang.String) o64, (api.java.lang.String) o65, (api.java.lang.String) o66, (api.java.lang.String) o67, (api.java.lang.String) o68, (api.java.lang.String) o69, (api.java.lang.String) o70, (api.java.lang.String) o71, (api.java.lang.String) o72, (api.java.lang.String) o73, (api.java.lang.String) o74, (api.java.lang.String) o75, (api.java.lang.String) o76, (api.java.lang.String) o77, (api.java.lang.String) o78, (api.java.lang.String) o79};
        api.org.jsoup.parser.HtmlTreeBuilder.D = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.org.jsoup.parser.TreeBuilder) self).$init();
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).w = o0;
        return;
    }

    /** A()Ll9/h; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).n;
        return o0;
    }

    /** A0(Ll9/h;)V */
    public static void A0(Object self, Object arg1) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).n = arg1;
        return;
    }

    /** B()Ljava/util/List; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).r;
        return o0;
    }

    /** B0()Lorg/jsoup/parser/c; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).k;
        return o0;
    }

    /** C()Ljava/util/ArrayList; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        return o0;
    }

    /** C0(Lorg/jsoup/parser/c;)V */
    public static void C0(Object self, Object arg1) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).k = arg1;
        return;
    }

    /** D(Ljava/lang/String;)Z */
    public static int D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.z;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).G(arg1, o0);
        return iA1;
    }

    /** E(Ljava/lang/String;)Z */
    public static int E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.y;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).G(arg1, o0);
        return iA1;
    }

    /** F(Ljava/lang/String;)Z */
    public static int F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).G(arg1, o0);
        return iA1;
    }

    /** G(Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.x;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).J(arg1, o0, arg2);
        return iA1;
    }

    /** H([Ljava/lang/String;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.x;
        i1 = 0;
        o1 = null;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).K(arg1, o0, o1);
        return iA1;
    }

    /** I(Ljava/lang/String;)Z */
    public static int I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    i2 = 0;
                    o2 = null;
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o3 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.l9.Element.class);
                    o3 = ((api.l9.Element) o3).v0();
                    i4 = ((api.java.lang.String) o3).$equals(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o4 = api.org.jsoup.parser.HtmlTreeBuilder.B;
                    i3 = api.k9.StringUtil.d(o3, o4);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    arg1 = "Should not be reachable";
                    api.j9.Validate.a(arg1);
                    return i2;
            }
        }
    }

    /** J(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int J(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).w;
        i1 = 0;
        o1 = null;
        ((Object[]) o0)[i1] = arg1;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).K(o0, arg2, arg3);
        return iA1;
    }

    /** K([Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)Z */
    public static int K(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = i0 + -1;
                    i2 = 100;
                    i3 = 0;
                    o3 = null;
                    if (i1 <= i2) { block = 2; continue; }
                case 1:
                    i0 = i0 + -101;
                    block = 3; continue;
                case 2:
                    i0 = i3;
                case 3:
                    if (i1 < i0) { block = 12; continue; }
                case 4:
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    o2 = ((api.l9.Element) o2).v0();
                    i4 = api.k9.StringUtil.d(o2, arg1);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    i4 = api.k9.StringUtil.d(o2, arg2);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    return i3;
                case 8:
                    if (arg3 == null) { block = 11; continue; }
                case 9:
                    i2 = api.k9.StringUtil.d(o2, arg3);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    i1 = i1 + -1;
                    block = 3; continue;
                case 12:
                    return i3;
            }
        }
    }

    /** L(Ljava/lang/String;)Z */
    public static int L(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.A;
        i1 = 0;
        o1 = null;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).J(arg1, o0, o1);
        return iA1;
    }

    /** M(Lorg/jsoup/parser/i$h;)Ll9/h; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.l9.Attributes) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    i0 = ((api.l9.Attributes) o0).m(o1);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = "Duplicate attribute";
                    ((api.org.jsoup.parser.TreeBuilder) self).c(o0);
                case 4:
                    i0 = ((api.org.jsoup.parser.Token$i) arg1).z();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).Q(arg1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).c;
                    o1 = api.org.jsoup.parser.TokeniserState.Data;
                    ((api.org.jsoup.parser.Tokeniser) o0).v(o1);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).c;
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).s;
                    o1 = ((api.org.jsoup.parser.Token$i) o1).E();
                    o2 = ((api.l9.Element) arg1).I0();
                    o1 = ((api.org.jsoup.parser.Token$i) o1).B(o2);
                    ((api.org.jsoup.parser.Tokeniser) o0).l(o1);
                    return arg1;
                case 6:
                    o0 = api.l9.Element.$allocate();
                    o1 = ((api.org.jsoup.parser.Token$i) arg1).A();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o1 = api.org.jsoup.parser.Tag.o(o1, o2);
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    arg1 = ((api.org.jsoup.parser.ParseSettings) o2).b(arg1);
                    i2 = 0;
                    o2 = null;
                    ((api.l9.Element) o0).$init(o1, o2, arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).N(o0);
                    return o0;
            }
        }
    }

    /** N(Ll9/h;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).U(arg1);
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** O(Lorg/jsoup/parser/i$c;)V */
    public static void O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).d;
                case 2:
                    o1 = ((api.l9.Element) o0).v0();
                    o2 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    iA1 = ((api.org.jsoup.parser.Token) arg1).f();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.l9.CDataNode.$allocate();
                    ((api.l9.CDataNode) arg1).$init(o2);
                    block = 9; continue;
                case 4:
                    arg1 = "script";
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 5:
                    arg1 = "style";
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.l9.TextNode.$allocate();
                    ((api.l9.TextNode) arg1).$init(o2);
                    block = 9; continue;
                case 8:
                    arg1 = api.l9.DataNode.$allocate();
                    ((api.l9.DataNode) arg1).$init(o2);
                case 9:
                    ((api.l9.Element) o0).T(arg1);
                    return;
            }
        }
    }

    /** P(Lorg/jsoup/parser/i$d;)V */
    public static void P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Comment.$allocate();
        arg1 = ((api.org.jsoup.parser.Token$d) arg1).s();
        ((api.l9.Comment) o0).$init(arg1);
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).U(o0);
        return;
    }

    /** Q(Lorg/jsoup/parser/i$h;)Ll9/h; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).A();
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o0 = api.org.jsoup.parser.Tag.o(o0, o1);
                    o1 = api.l9.Element.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o3 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    o2 = ((api.org.jsoup.parser.ParseSettings) o2).b(o3);
                    i3 = 0;
                    o3 = null;
                    ((api.l9.Element) o1).$init(o0, o3, o2);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).U(o1);
                    iA1 = ((api.org.jsoup.parser.Token$i) arg1).z();
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    iA1 = ((api.org.jsoup.parser.Tag) o0).h();
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.org.jsoup.parser.Tag) o0).e();
                    if (iA1 != 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).c;
                    o0 = "Tag cannot be self closing; not a void tag";
                    ((api.org.jsoup.parser.Tokeniser) arg1).r(o0);
                    block = 5; continue;
                case 4:
                    ((api.org.jsoup.parser.Tag) o0).m();
                case 5:
                    return o1;
            }
        }
    }

    /** R(Lorg/jsoup/parser/i$h;Z)Ll9/k; */
    public static Object R(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.Token$i) arg1).A();
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    o0 = api.org.jsoup.parser.Tag.o(o0, o1);
                    o1 = api.l9.FormElement.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).h;
                    arg1 = ((api.org.jsoup.parser.Token$i) arg1).j;
                    arg1 = ((api.org.jsoup.parser.ParseSettings) o2).b(arg1);
                    i2 = 0;
                    o2 = null;
                    ((api.l9.FormElement) o1).$init(o0, o2, arg1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).y0(o1);
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).U(o1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) arg1).add(o1);
                case 2:
                    return o1;
            }
        }
    }

    /** S(Ll9/m;)V */
    public static void S(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "table";
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).z(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o2 = ((api.l9.Element) o0).y0();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.l9.Element) o0).y0();
                    i2 = 1;
                    i3 = i2;
                    o2 = o1;
                    i1 = i3;
                    block = 5; continue;
                case 3:
                    o2 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).k(o0);
                    block = 5; continue;
                case 4:
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    api.j9.Validate.j(o0);
                    ((api.l9.Element) o0).Z(arg1);
                    block = 8; continue;
                case 7:
                    ((api.l9.Element) o2).T(arg1);
                case 8:
                    return;
            }
        }
    }

    /** T()V */
    public static void T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).add(o1);
        return;
    }

    /** U(Ll9/m;)V */
    public static void U(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).d;
                    ((api.l9.Element) o0).T(arg1);
                    block = 5; continue;
                case 2:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).Y();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).S(arg1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a();
                    ((api.l9.Element) o0).T(arg1);
                case 5:
                    i0 = (arg1 instanceof api.l9.Element ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.l9.Element.class);
                    o0 = ((api.l9.Element) arg1).H0();
                    i0 = ((api.org.jsoup.parser.Tag) o0).f();
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).o;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.l9.FormElement) o0).L0(arg1);
                case 9:
                    return;
            }
        }
    }

    /** V(Ll9/h;Ll9/h;)V */
    public static void V(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    iA1 = ((api.java.util.ArrayList) o0).lastIndexOf(arg1);
                    i0 = -1;
                    i1 = 1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.d(i0);
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    iA1 = iA1 + i1;
                    ((api.java.util.ArrayList) o0).add(iA1, arg2);
                    return;
            }
        }
    }

    /** W(Ljava/lang/String;)Ll9/h; */
    public static Object W(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.l9.Element.$allocate();
        o1 = ((api.org.jsoup.parser.TreeBuilder) self).h;
        arg1 = api.org.jsoup.parser.Tag.o(arg1, o1);
        i1 = 0;
        o1 = null;
        ((api.l9.Element) o0).$init(arg1, o1);
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).N(o0);
        return o0;
    }

    /** X(Ljava/util/ArrayList;Ll9/h;)Z */
    public static int X(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.ArrayList) arg1).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    if (o2 != arg2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).u;
        return i0;
    }

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).v;
        return i0;
    }

    /** a0(Ll9/h;)Z */
    public static int a0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).X(o0, arg1);
        return iA1;
    }

    /** b()Lorg/jsoup/parser/f; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.ParseSettings.c;
        return o0;
    }

    /** b0(Ll9/h;Ll9/h;)Z */
    public static int b0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Element) arg1).v0();
                    o1 = ((api.l9.Element) arg2).v0();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.l9.Element) arg1).e();
                    arg2 = ((api.l9.Element) arg2).e();
                    iA1 = ((api.l9.Attributes) arg1).$equals(arg2);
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

    /** c0(Ll9/h;)Z */
    public static int c0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.l9.Element) arg1).v0();
        o0 = api.org.jsoup.parser.HtmlTreeBuilder.D;
        iA1 = api.k9.StringUtil.d(arg1, o0);
        return iA1;
    }

    /** d(Ljava/io/Reader;Ljava/lang/String;Lorg/jsoup/parser/g;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.org.jsoup.parser.TreeBuilder) self).$parent$d(arg1, arg2, arg3);
        arg1 = api.org.jsoup.parser.HtmlTreeBuilderState.Initial;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).k = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).l = arg1;
        iA2 = 0;
        arg2 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).m = iA2;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).n = arg1;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).o = arg1;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).p = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).q = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).r = arg1;
        arg1 = api.org.jsoup.parser.Token$g.$allocate();
        ((api.org.jsoup.parser.Token$g) arg1).$init();
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).s = arg1;
        iA1 = 1;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).t = iA1;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).u = iA2;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).v = iA2;
        return;
    }

    /** d0()Ll9/h; */
    public static Object d0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** e0()V */
    public static void e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).k;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).l = o0;
        return;
    }

    /** f(Lorg/jsoup/parser/i;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.org.jsoup.parser.TreeBuilder) self).g = arg1;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).k;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState) o0).process(arg1, self);
        return iA1;
    }

    /** f0(Ll9/h;)V */
    public static void f0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).m;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "href";
                    arg1 = ((api.l9.Node) arg1).a(o0);
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.TreeBuilder) self).f = arg1;
                    i0 = 1;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).m = i0;
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).d;
                    ((api.l9.Node) o0).L(arg1);
                case 4:
                    return;
            }
        }
    }

    /** g0()V */
    public static void g0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).r = o0;
        return;
    }

    /** h0(Ll9/h;)Z */
    public static int h0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).X(o0, arg1);
        return iA1;
    }

    /** i(Ljava/lang/String;Ll9/b;)Z */
    public static int i(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.org.jsoup.parser.TreeBuilder) self).$parent$i(arg1, arg2);
        return iA1;
    }

    /** i0()Lorg/jsoup/parser/c; */
    public static Object i0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).l;
        return o0;
    }

    /** j0()Ll9/h; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        i0 = ((api.java.util.ArrayList) o0).size();
        o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        i0 = i0 + -1;
        o0 = ((api.java.util.ArrayList) o1).remove(i0);
        o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
        return o0;
    }

    /** k(Ll9/h;)Ll9/h; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    if (o1 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = i0 + -1;
                    arg1 = ((api.java.util.ArrayList) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.l9.Element.class);
                    return arg1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** k0(Ljava/lang/String;)V */
    public static void k0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o1 = ((api.l9.Element) o1).v0();
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o1).remove(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).t0();
                    if (o0 != null) { block = 0; continue; }
                case 2:
                    return;
            }
        }
    }

    /** l0(Ljava/lang/String;)Ll9/h; */
    public static Object l0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o2).remove(i0);
                    o2 = ((api.l9.Element) o1).v0();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** m([Ljava/lang/String;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.l9.Element) o1).v0();
                    i2 = api.k9.StringUtil.c(o2, arg1);
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.l9.Element) o1).v0();
                    o2 = "html";
                    i1 = ((api.java.lang.String) o1).$equals(o2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o1).remove(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** m0([Ljava/lang/String;)V */
    public static void m0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) o2).remove(i0);
                    o1 = ((api.l9.Element) o1).v0();
                    i1 = api.k9.StringUtil.d(o1, arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "thead";
        o1 = "template";
        o2 = "tbody";
        o3 = "tfoot";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o0, (api.java.lang.String) o1};
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).m(o0);
        return;
    }

    /** n0(Lorg/jsoup/parser/i;Lorg/jsoup/parser/c;)Z */
    public static int n0(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.org.jsoup.parser.TreeBuilder) self).g = arg1;
        iA1 = ((api.org.jsoup.parser.HtmlTreeBuilderState) arg2).process(arg1, self);
        return iA1;
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        o0 = "table";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).m(o0);
        return;
    }

    /** o0(Ll9/h;)V */
    public static void o0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "tr";
        o1 = "template";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1};
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).m(o0);
        return;
    }

    /** p0(Ll9/h;)V */
    public static void p0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i0 < 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i2 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).b0(arg1, o2);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i1 = i1 + 1;
                case 6:
                    i2 = 3;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    ((api.java.util.ArrayList) o1).remove(i0);
                    block = 9; continue;
                case 8:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 9:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** q(Lorg/jsoup/parser/c;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a;
                    o0 = ((api.org.jsoup.parser.Parser) o0).a();
                    i0 = ((api.org.jsoup.parser.ParseErrorList) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a;
                    o0 = ((api.org.jsoup.parser.Parser) o0).a();
                    o1 = api.org.jsoup.parser.ParseError.$allocate();
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).b;
                    i2 = ((api.org.jsoup.parser.CharacterReader) o2).H();
                    o3 = ((api.org.jsoup.parser.TreeBuilder) self).g;
                    o3 = ((api.org.jsoup.parser.Token) o3).o();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) arg1};
                    o3 = "Unexpected token [%s] when in state [%s]";
                    ((api.org.jsoup.parser.ParseError) o1).$init(i2, o3, arg1);
                    ((api.java.util.AbstractCollection) o0).add(o1);
                case 2:
                    return;
            }
        }
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).d0();
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).h0(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 1;
                    i1 = i1 - i2;
                    i3 = i1;
                case 4:
                    i4 = 0;
                    o4 = null;
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i3 = i3 + -1;
                    o0 = ((api.java.util.ArrayList) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i5 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).h0(o0);
                    if (i5 == 0) { block = 4; continue; }
                case 8:
                    i2 = i4;
                case 9:
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i3 = i3 + 1;
                    o0 = ((api.java.util.ArrayList) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                case 11:
                    api.j9.Validate.j(o0);
                    o2 = ((api.l9.Element) o0).v0();
                    o2 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).W(o2);
                    o5 = ((api.l9.Element) o2).e();
                    o6 = ((api.l9.Element) o0).e();
                    ((api.l9.Attributes) o5).e(o6);
                    o5 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    ((api.java.util.ArrayList) o5).set(i3, o2);
                    if (i3 != i1) { block = 8; continue; }
                case 12:
                    return;
            }
        }
    }

    /** r(Z)V */
    public static void r(Object self, int arg1) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).t = arg1;
        return;
    }

    /** r0(Ll9/h;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    if (o1 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    ((api.java.util.ArrayList) arg1).remove(i0);
                    block = 5; continue;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).t;
        return i0;
    }

    /** s0(Ll9/h;)Z */
    public static int s0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    if (o2 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    ((api.java.util.ArrayList) arg1).remove(i0);
                    return i1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).u(o0);
        return;
    }

    /** t0()Ll9/h; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = i0 + -1;
                    o0 = ((api.java.util.ArrayList) o1).remove(i0);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "TreeBuilder{currentToken=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.org.jsoup.parser.TreeBuilder) self).g;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", state=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).k;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", currentElement=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.org.jsoup.parser.TreeBuilder) self).a();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u(Ljava/lang/String;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a();
                    o0 = ((api.l9.Element) o0).v0();
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).a();
                    o0 = ((api.l9.Element) o0).v0();
                    o1 = api.org.jsoup.parser.HtmlTreeBuilder.C;
                    i0 = api.k9.StringUtil.d(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).j0();
                    block = 0; continue;
                case 4:
                    return;
            }
        }
    }

    /** u0(Ll9/h;Ll9/h;)V */
    public static void u0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).v0(o0, arg1, arg2);
        return;
    }

    /** v(Ljava/lang/String;)Ll9/h; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).q;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o2 = ((api.l9.Element) o1).v0();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** v0(Ljava/util/ArrayList;Ll9/h;Ll9/h;)V */
    public static void v0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.java.util.ArrayList) arg1).lastIndexOf(arg2);
                    i0 = -1;
                    if (iA2 == i0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.j9.Validate.d(i0);
                    ((api.java.util.ArrayList) arg1).set(iA2, arg3);
                    return;
            }
        }
    }

    /** w()Ljava/lang/String; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).f;
        return o0;
    }

    /** w0(Ll9/h;Ll9/h;)V */
    public static void w0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).v0(o0, arg1, arg2);
        return;
    }

    /** x()Ll9/f; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) self).d;
        return o0;
    }

    /** x0()V */
    public static void x0(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i0 < 0) { block = 35; continue; }
                case 2:
                    o3 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.l9.Element.class);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).p;
                    i2 = i1;
                case 4:
                    o3 = ((api.l9.Element) o3).v0();
                    o4 = "select";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InSelect;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 6:
                    o4 = "td";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 != 0) { block = 34; continue; }
                case 7:
                    o4 = "th";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 34; continue;
                case 10:
                    o4 = "tr";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InRow;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 12:
                    o4 = "tbody";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 != 0) { block = 33; continue; }
                case 13:
                    o4 = "thead";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 != 0) { block = 33; continue; }
                case 14:
                    o4 = "tfoot";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    block = 33; continue;
                case 16:
                    o4 = "caption";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InCaption;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 18:
                    o4 = "colgroup";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InColumnGroup;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 20:
                    o4 = "table";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTable;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 22:
                    o4 = "head";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 24:
                    o4 = "body";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 26:
                    o4 = "frameset";
                    i4 = ((api.java.lang.String) o4).$equals(o3);
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InFrameset;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 28:
                    o4 = "html";
                    i3 = ((api.java.lang.String) o4).$equals(o3);
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.BeforeHead;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 30:
                    if (i2 == 0) { block = 32; continue; }
                case 31:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 32:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 33:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InTableBody;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                    block = 35; continue;
                case 34:
                    o0 = api.org.jsoup.parser.HtmlTreeBuilderState.InCell;
                    ((api.org.jsoup.parser.HtmlTreeBuilder) self).C0(o0);
                case 35:
                    return;
            }
        }
    }

    /** y()Ll9/k; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.HtmlTreeBuilder) self).o;
        return o0;
    }

    /** y0(Ll9/k;)V */
    public static void y0(Object self, Object arg1) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).o = arg1;
        return;
    }

    /** z(Ljava/lang/String;)Ll9/h; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.org.jsoup.parser.TreeBuilder) self).e;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o2 = ((api.l9.Element) o1).v0();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** z0(Z)V */
    public static void z0(Object self, int arg1) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilder) self).u = arg1;
        return;
    }
}
