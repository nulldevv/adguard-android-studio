package lowered.org.jsoup.parser;

/** Tag.java (org.jsoup.parser.h) */
public final class Tag {
    /** Ljava/util/Map; */
    public static Object q;
    /** [Ljava/lang/String; */
    public static String[] r;
    /** [Ljava/lang/String; */
    public static String[] s;
    /** [Ljava/lang/String; */
    public static String[] t;
    /** [Ljava/lang/String; */
    public static String[] u;
    /** [Ljava/lang/String; */
    public static String[] v;
    /** [Ljava/lang/String; */
    public static String[] w;
    /** [Ljava/lang/String; */
    public static String[] x;
    public String e;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o32 = null, o33 = null, o34 = null, o35 = null, o36 = null, o37 = null, o38 = null, o39 = null, o40 = null, o41 = null, o42 = null, o43 = null, o44 = null, o45 = null, o46 = null, o47 = null, o48 = null, o49 = null, o50 = null, o51 = null, o52 = null, o53 = null, o54 = null, o55 = null, o56 = null, o57 = null, o58 = null, o59 = null, o60 = null, o61 = null, o62 = null, o63 = null, o64 = null, o65 = null, o66 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.org.jsoup.parser.Tag.q = o0;
                    o63 = "math";
                    o64 = "center";
                    o1 = "html";
                    o2 = "head";
                    o3 = "body";
                    o4 = "frameset";
                    o5 = "script";
                    o6 = "noscript";
                    o7 = "style";
                    o8 = "meta";
                    o9 = "link";
                    o10 = "title";
                    o11 = "frame";
                    o12 = "noframes";
                    o13 = "section";
                    o14 = "nav";
                    o15 = "aside";
                    o16 = "hgroup";
                    o17 = "header";
                    o18 = "footer";
                    o19 = "p";
                    o20 = "h1";
                    o21 = "h2";
                    o22 = "h3";
                    o23 = "h4";
                    o24 = "h5";
                    o25 = "h6";
                    o26 = "ul";
                    o27 = "ol";
                    o28 = "pre";
                    o29 = "div";
                    o30 = "blockquote";
                    o31 = "hr";
                    o32 = "address";
                    o33 = "figure";
                    o34 = "figcaption";
                    o35 = "form";
                    o36 = "fieldset";
                    o37 = "ins";
                    o38 = "del";
                    o39 = "dl";
                    o40 = "dt";
                    o41 = "dd";
                    o42 = "li";
                    o43 = "table";
                    o44 = "caption";
                    o45 = "thead";
                    o46 = "tfoot";
                    o47 = "tbody";
                    o48 = "colgroup";
                    o49 = "col";
                    o50 = "tr";
                    o51 = "th";
                    o52 = "td";
                    o53 = "video";
                    o54 = "audio";
                    o55 = "canvas";
                    o56 = "details";
                    o57 = "menu";
                    o58 = "plaintext";
                    o59 = "template";
                    o60 = "article";
                    o61 = "main";
                    o62 = "svg";
                    o0 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29, (api.java.lang.String) o30, (api.java.lang.String) o31, (api.java.lang.String) o32, (api.java.lang.String) o33, (api.java.lang.String) o34, (api.java.lang.String) o35, (api.java.lang.String) o36, (api.java.lang.String) o37, (api.java.lang.String) o38, (api.java.lang.String) o39, (api.java.lang.String) o40, (api.java.lang.String) o41, (api.java.lang.String) o42, (api.java.lang.String) o43, (api.java.lang.String) o44, (api.java.lang.String) o45, (api.java.lang.String) o46, (api.java.lang.String) o47, (api.java.lang.String) o48, (api.java.lang.String) o49, (api.java.lang.String) o50, (api.java.lang.String) o51, (api.java.lang.String) o52, (api.java.lang.String) o53, (api.java.lang.String) o54, (api.java.lang.String) o55, (api.java.lang.String) o56, (api.java.lang.String) o57, (api.java.lang.String) o58, (api.java.lang.String) o59, (api.java.lang.String) o60, (api.java.lang.String) o61, (api.java.lang.String) o62, (api.java.lang.String) o63, (api.java.lang.String) o64};
                    api.org.jsoup.parser.Tag.r = o0;
                    o65 = "bdi";
                    o66 = "s";
                    o1 = "object";
                    o2 = "base";
                    o3 = "font";
                    o4 = "tt";
                    o5 = "i";
                    o6 = "b";
                    o7 = "u";
                    o8 = "big";
                    o9 = "small";
                    o10 = "em";
                    o11 = "strong";
                    o12 = "dfn";
                    o13 = "code";
                    o14 = "samp";
                    o15 = "kbd";
                    o16 = "var";
                    o17 = "cite";
                    o18 = "abbr";
                    o19 = "time";
                    o20 = "acronym";
                    o21 = "mark";
                    o22 = "ruby";
                    o23 = "rt";
                    o24 = "rp";
                    o25 = "a";
                    o26 = "img";
                    o27 = "br";
                    o28 = "wbr";
                    o29 = "map";
                    o30 = "q";
                    o31 = "sub";
                    o32 = "sup";
                    o33 = "bdo";
                    o34 = "iframe";
                    o35 = "embed";
                    o36 = "span";
                    o37 = "input";
                    o38 = "select";
                    o39 = "textarea";
                    o40 = "label";
                    o41 = "button";
                    o42 = "optgroup";
                    o43 = "option";
                    o44 = "legend";
                    o45 = "datalist";
                    o46 = "keygen";
                    o47 = "output";
                    o48 = "progress";
                    o49 = "meter";
                    o50 = "area";
                    o51 = "param";
                    o52 = "source";
                    o53 = "track";
                    o54 = "summary";
                    o55 = "command";
                    o56 = "device";
                    o57 = "area";
                    o58 = "basefont";
                    o59 = "bgsound";
                    o60 = "menuitem";
                    o61 = "param";
                    o62 = "source";
                    o63 = "track";
                    o64 = "data";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29, (api.java.lang.String) o30, (api.java.lang.String) o31, (api.java.lang.String) o32, (api.java.lang.String) o33, (api.java.lang.String) o34, (api.java.lang.String) o35, (api.java.lang.String) o36, (api.java.lang.String) o37, (api.java.lang.String) o38, (api.java.lang.String) o39, (api.java.lang.String) o40, (api.java.lang.String) o41, (api.java.lang.String) o42, (api.java.lang.String) o43, (api.java.lang.String) o44, (api.java.lang.String) o45, (api.java.lang.String) o46, (api.java.lang.String) o47, (api.java.lang.String) o48, (api.java.lang.String) o49, (api.java.lang.String) o50, (api.java.lang.String) o51, (api.java.lang.String) o52, (api.java.lang.String) o53, (api.java.lang.String) o54, (api.java.lang.String) o55, (api.java.lang.String) o56, (api.java.lang.String) o57, (api.java.lang.String) o58, (api.java.lang.String) o59, (api.java.lang.String) o60, (api.java.lang.String) o61, (api.java.lang.String) o62, (api.java.lang.String) o63, (api.java.lang.String) o64, (api.java.lang.String) o65, (api.java.lang.String) o66};
                    api.org.jsoup.parser.Tag.s = o1;
                    o21 = "source";
                    o22 = "track";
                    o2 = "meta";
                    o3 = "link";
                    o4 = "base";
                    o5 = "frame";
                    o6 = "img";
                    o7 = "br";
                    o8 = "wbr";
                    o9 = "embed";
                    o10 = "hr";
                    o11 = "input";
                    o12 = "keygen";
                    o13 = "col";
                    o14 = "command";
                    o15 = "device";
                    o16 = "area";
                    o17 = "basefont";
                    o18 = "bgsound";
                    o19 = "menuitem";
                    o20 = "param";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22};
                    api.org.jsoup.parser.Tag.t = o1;
                    o19 = "del";
                    o20 = "s";
                    o2 = "title";
                    o3 = "a";
                    o4 = "p";
                    o5 = "h1";
                    o6 = "h2";
                    o7 = "h3";
                    o8 = "h4";
                    o9 = "h5";
                    o10 = "h6";
                    o11 = "pre";
                    o12 = "address";
                    o13 = "li";
                    o14 = "th";
                    o15 = "td";
                    o16 = "script";
                    o17 = "style";
                    o18 = "ins";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20};
                    api.org.jsoup.parser.Tag.u = o1;
                    o1 = "pre";
                    o2 = "plaintext";
                    o3 = "title";
                    o4 = "textarea";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4};
                    api.org.jsoup.parser.Tag.v = o1;
                    o11 = "select";
                    o12 = "textarea";
                    o5 = "button";
                    o6 = "fieldset";
                    o7 = "input";
                    o8 = "keygen";
                    o9 = "object";
                    o10 = "output";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12};
                    api.org.jsoup.parser.Tag.w = o1;
                    o1 = "object";
                    o2 = "select";
                    o3 = "input";
                    o5 = "keygen";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o3, (api.java.lang.String) o5, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o4};
                    api.org.jsoup.parser.Tag.x = o1;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.org.jsoup.parser.Tag.$allocate();
                    ((api.org.jsoup.parser.Tag) o5).$init(o4);
                    api.org.jsoup.parser.Tag.l(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o0 = api.org.jsoup.parser.Tag.s;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 4:
                    if (i3 >= i1) { block = 6; continue; }
                case 5:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.org.jsoup.parser.Tag.$allocate();
                    ((api.org.jsoup.parser.Tag) o5).$init(o4);
                    ((api.org.jsoup.parser.Tag) o5).j = i2;
                    ((api.org.jsoup.parser.Tag) o5).k = i2;
                    api.org.jsoup.parser.Tag.l(o5);
                    i3 = i3 + 1;
                    block = 4; continue;
                case 6:
                    o0 = api.org.jsoup.parser.Tag.t;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 7:
                    i4 = 1;
                    if (i3 >= i1) { block = 9; continue; }
                case 8:
                    o5 = ((Object[]) o0)[i3];
                    o6 = api.org.jsoup.parser.Tag.q;
                    o5 = ((api.java.util.Map) o6).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.org.jsoup.parser.Tag.class);
                    api.j9.Validate.j(o5);
                    ((api.org.jsoup.parser.Tag) o5).l = i4;
                    i3 = i3 + 1;
                    block = 7; continue;
                case 9:
                    o0 = api.org.jsoup.parser.Tag.u;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 10:
                    if (i3 >= i1) { block = 12; continue; }
                case 11:
                    o5 = ((Object[]) o0)[i3];
                    o6 = api.org.jsoup.parser.Tag.q;
                    o5 = ((api.java.util.Map) o6).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.org.jsoup.parser.Tag.class);
                    api.j9.Validate.j(o5);
                    ((api.org.jsoup.parser.Tag) o5).k = i2;
                    i3 = i3 + 1;
                    block = 10; continue;
                case 12:
                    o0 = api.org.jsoup.parser.Tag.v;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 13:
                    if (i3 >= i1) { block = 15; continue; }
                case 14:
                    o5 = ((Object[]) o0)[i3];
                    o6 = api.org.jsoup.parser.Tag.q;
                    o5 = ((api.java.util.Map) o6).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.org.jsoup.parser.Tag.class);
                    api.j9.Validate.j(o5);
                    ((api.org.jsoup.parser.Tag) o5).n = i4;
                    i3 = i3 + 1;
                    block = 13; continue;
                case 15:
                    o0 = api.org.jsoup.parser.Tag.w;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = i2;
                case 16:
                    if (i3 >= i1) { block = 18; continue; }
                case 17:
                    o5 = ((Object[]) o0)[i3];
                    o6 = api.org.jsoup.parser.Tag.q;
                    o5 = ((api.java.util.Map) o6).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.org.jsoup.parser.Tag.class);
                    api.j9.Validate.j(o5);
                    ((api.org.jsoup.parser.Tag) o5).o = i4;
                    i3 = i3 + 1;
                    block = 16; continue;
                case 18:
                    o0 = api.org.jsoup.parser.Tag.x;
                    i1 = java.lang.reflect.Array.getLength(o0);
                case 19:
                    if (i2 >= i1) { block = 21; continue; }
                case 20:
                    o3 = ((Object[]) o0)[i2];
                    o5 = api.org.jsoup.parser.Tag.q;
                    o3 = ((api.java.util.Map) o5).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.org.jsoup.parser.Tag.class);
                    api.j9.Validate.j(o3);
                    ((api.org.jsoup.parser.Tag) o3).p = i4;
                    i2 = i2 + 1;
                    block = 19; continue;
                case 21:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.org.jsoup.parser.Tag) self).j = i0;
        ((api.org.jsoup.parser.Tag) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.org.jsoup.parser.Tag) self).l = i0;
        ((api.org.jsoup.parser.Tag) self).m = i0;
        ((api.org.jsoup.parser.Tag) self).n = i0;
        ((api.org.jsoup.parser.Tag) self).o = i0;
        ((api.org.jsoup.parser.Tag) self).p = i0;
        ((api.org.jsoup.parser.Tag) self).e = arg1;
        arg1 = api.k9.Normalizer.a(arg1);
        ((api.org.jsoup.parser.Tag) self).i = arg1;
        return;
    }

    /** l(Lorg/jsoup/parser/h;)V */
    public static void l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.org.jsoup.parser.Tag.q;
        o1 = ((api.org.jsoup.parser.Tag) arg1).e;
        ((api.java.util.Map) o0).put(o1, arg1);
        return;
    }

    /** n(Ljava/lang/String;)Lorg/jsoup/parser/h; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.ParseSettings.d;
        arg1 = api.org.jsoup.parser.Tag.o(arg1, o0);
        return arg1;
    }

    /** o(Ljava/lang/String;Lorg/jsoup/parser/f;)Lorg/jsoup/parser/h; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.j9.Validate.j(arg1);
                    o0 = api.org.jsoup.parser.Tag.q;
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.org.jsoup.parser.Tag.class);
                    if (o1 != null) { block = 7; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.ParseSettings) arg2).c(arg1);
                    api.j9.Validate.h(arg1);
                    o1 = api.k9.Normalizer.a(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.org.jsoup.parser.Tag.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o1 = api.org.jsoup.parser.Tag.$allocate();
                    ((api.org.jsoup.parser.Tag) o1).$init(arg1);
                    iA0 = 0;
                    arg1 = null;
                    ((api.org.jsoup.parser.Tag) o1).j = iA0;
                    block = 7; continue;
                case 3:
                    iA1 = ((api.org.jsoup.parser.ParseSettings) arg2).e();
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.org.jsoup.parser.Tag) o0).a();
                    ((api.org.jsoup.parser.Tag) o1).e = arg1;
                    block = 7; continue;
                case 6:
                    o1 = o0;
                case 7:
                    return o1;
            }
        }
    }

    /** a()Lorg/jsoup/parser/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.org.jsoup.parser.Tag.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).k;
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tag) self).e;
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tag) self).a();
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).j;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).l;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.org.jsoup.parser.Tag ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.Tag.class);
                    o1 = ((api.org.jsoup.parser.Tag) self).e;
                    o3 = ((api.org.jsoup.parser.Tag) arg1).e;
                    i1 = ((api.java.lang.String) o1).$equals(o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.org.jsoup.parser.Tag) self).l;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).l;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.org.jsoup.parser.Tag) self).k;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).k;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.org.jsoup.parser.Tag) self).j;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).j;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.org.jsoup.parser.Tag) self).n;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).n;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.org.jsoup.parser.Tag) self).m;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).m;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.org.jsoup.parser.Tag) self).o;
                    i3 = ((api.org.jsoup.parser.Tag) arg1).o;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.org.jsoup.parser.Tag) self).p;
                    iA1 = ((api.org.jsoup.parser.Tag) arg1).p;
                    if (i1 != iA1) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i0 = i2;
                case 21:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).o;
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).j;
        i0 = i0 ^ 1;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.org.jsoup.parser.Tag.q;
        o1 = ((api.org.jsoup.parser.Tag) self).e;
        i0 = ((api.java.util.Map) o0).containsKey(o1);
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.org.jsoup.parser.Tag) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).j;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).k;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).l;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).m;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).n;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).o;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.org.jsoup.parser.Tag) self).p;
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Tag) self).l;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.org.jsoup.parser.Tag) self).m;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tag) self).i;
        return o0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.org.jsoup.parser.Tag) self).n;
        return i0;
    }

    /** m()Lorg/jsoup/parser/h; */
    public static Object m(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.org.jsoup.parser.Tag) self).m = i0;
        return self;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.org.jsoup.parser.Tag) self).e;
        return o0;
    }
}
