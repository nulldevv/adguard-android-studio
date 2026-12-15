package lowered.org.jsoup.parser;

/** HtmlTreeBuilderState.java (org.jsoup.parser.c) */
public abstract class HtmlTreeBuilderState {
    /** [Lorg/jsoup/parser/c; */
    public static Object[] $VALUES;
    /** Lorg/jsoup/parser/c; */
    public static Object AfterAfterBody;
    /** Lorg/jsoup/parser/c; */
    public static Object AfterAfterFrameset;
    /** Lorg/jsoup/parser/c; */
    public static Object AfterBody;
    /** Lorg/jsoup/parser/c; */
    public static Object AfterFrameset;
    /** Lorg/jsoup/parser/c; */
    public static Object AfterHead;
    /** Lorg/jsoup/parser/c; */
    public static Object BeforeHead;
    /** Lorg/jsoup/parser/c; */
    public static Object BeforeHtml;
    /** Lorg/jsoup/parser/c; */
    public static Object ForeignContent;
    /** Lorg/jsoup/parser/c; */
    public static Object InBody;
    /** Lorg/jsoup/parser/c; */
    public static Object InCaption;
    /** Lorg/jsoup/parser/c; */
    public static Object InCell;
    /** Lorg/jsoup/parser/c; */
    public static Object InColumnGroup;
    /** Lorg/jsoup/parser/c; */
    public static Object InFrameset;
    /** Lorg/jsoup/parser/c; */
    public static Object InHead;
    /** Lorg/jsoup/parser/c; */
    public static Object InHeadNoscript;
    /** Lorg/jsoup/parser/c; */
    public static Object InRow;
    /** Lorg/jsoup/parser/c; */
    public static Object InSelect;
    /** Lorg/jsoup/parser/c; */
    public static Object InSelectInTable;
    /** Lorg/jsoup/parser/c; */
    public static Object InTable;
    /** Lorg/jsoup/parser/c; */
    public static Object InTableBody;
    /** Lorg/jsoup/parser/c; */
    public static Object InTableText;
    /** Lorg/jsoup/parser/c; */
    public static Object Initial;
    /** Lorg/jsoup/parser/c; */
    public static Object Text;
    public static String nullString;

    /** process(Lorg/jsoup/parser/i;Lorg/jsoup/parser/b;)Z */
    public abstract boolean process(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null;
        int i0 = 0, i2 = 0, i4 = 0, i6 = 0, i8 = 0, i10 = 0, i12 = 0, i14 = 0;
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState$k.$allocate();
        o1 = "Initial";
        i2 = 0;
        o2 = null;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$k) o0).$init(o1, i2);
        api.org.jsoup.parser.HtmlTreeBuilderState.Initial = o0;
        o1 = api.org.jsoup.parser.HtmlTreeBuilderState$q.$allocate();
        o3 = "BeforeHtml";
        i4 = 1;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$q) o1).$init(o3, i4);
        api.org.jsoup.parser.HtmlTreeBuilderState.BeforeHtml = o1;
        o3 = api.org.jsoup.parser.HtmlTreeBuilderState$r.$allocate();
        o5 = "BeforeHead";
        i6 = 2;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$r) o3).$init(o5, i6);
        api.org.jsoup.parser.HtmlTreeBuilderState.BeforeHead = o3;
        o5 = api.org.jsoup.parser.HtmlTreeBuilderState$s.$allocate();
        o7 = "InHead";
        i8 = 3;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$s) o5).$init(o7, i8);
        api.org.jsoup.parser.HtmlTreeBuilderState.InHead = o5;
        o7 = api.org.jsoup.parser.HtmlTreeBuilderState$t.$allocate();
        o9 = "InHeadNoscript";
        i10 = 4;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$t) o7).$init(o9, i10);
        api.org.jsoup.parser.HtmlTreeBuilderState.InHeadNoscript = o7;
        o9 = api.org.jsoup.parser.HtmlTreeBuilderState$u.$allocate();
        o11 = "AfterHead";
        i12 = 5;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$u) o9).$init(o11, i12);
        api.org.jsoup.parser.HtmlTreeBuilderState.AfterHead = o9;
        o11 = api.org.jsoup.parser.HtmlTreeBuilderState$v.$allocate();
        o13 = "InBody";
        i14 = 6;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$v) o11).$init(o13, i14);
        api.org.jsoup.parser.HtmlTreeBuilderState.InBody = o11;
        o13 = api.org.jsoup.parser.HtmlTreeBuilderState$w.$allocate();
        o15 = "Text";
        i14 = 7;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$w) o13).$init(o15, i14);
        api.org.jsoup.parser.HtmlTreeBuilderState.Text = o13;
        o15 = api.org.jsoup.parser.HtmlTreeBuilderState$x.$allocate();
        o14 = "InTable";
        i12 = 8;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$x) o15).$init(o14, i12);
        api.org.jsoup.parser.HtmlTreeBuilderState.InTable = o15;
        o14 = api.org.jsoup.parser.HtmlTreeBuilderState$a.$allocate();
        o12 = "InTableText";
        i10 = 9;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$a) o14).$init(o12, i10);
        api.org.jsoup.parser.HtmlTreeBuilderState.InTableText = o14;
        o12 = api.org.jsoup.parser.HtmlTreeBuilderState$b.$allocate();
        o10 = "InCaption";
        i8 = 10;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$b) o12).$init(o10, i8);
        api.org.jsoup.parser.HtmlTreeBuilderState.InCaption = o12;
        o10 = api.org.jsoup.parser.HtmlTreeBuilderState$c.$allocate();
        o8 = "InColumnGroup";
        i6 = 11;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$c) o10).$init(o8, i6);
        api.org.jsoup.parser.HtmlTreeBuilderState.InColumnGroup = o10;
        o8 = api.org.jsoup.parser.HtmlTreeBuilderState$d.$allocate();
        o6 = "InTableBody";
        i4 = 12;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$d) o8).$init(o6, i4);
        api.org.jsoup.parser.HtmlTreeBuilderState.InTableBody = o8;
        o6 = api.org.jsoup.parser.HtmlTreeBuilderState$e.$allocate();
        o4 = "InRow";
        i2 = 13;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$e) o6).$init(o4, i2);
        api.org.jsoup.parser.HtmlTreeBuilderState.InRow = o6;
        o4 = api.org.jsoup.parser.HtmlTreeBuilderState$f.$allocate();
        o2 = "InCell";
        o16 = o6;
        i6 = 14;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$f) o4).$init(o2, i6);
        api.org.jsoup.parser.HtmlTreeBuilderState.InCell = o4;
        o2 = api.org.jsoup.parser.HtmlTreeBuilderState$g.$allocate();
        o6 = "InSelect";
        o17 = o4;
        i4 = 15;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$g) o2).$init(o6, i4);
        api.org.jsoup.parser.HtmlTreeBuilderState.InSelect = o2;
        o6 = api.org.jsoup.parser.HtmlTreeBuilderState$h.$allocate();
        o4 = "InSelectInTable";
        o18 = o2;
        i2 = 16;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$h) o6).$init(o4, i2);
        api.org.jsoup.parser.HtmlTreeBuilderState.InSelectInTable = o6;
        o4 = api.org.jsoup.parser.HtmlTreeBuilderState$i.$allocate();
        o2 = "AfterBody";
        o19 = o6;
        i6 = 17;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$i) o4).$init(o2, i6);
        api.org.jsoup.parser.HtmlTreeBuilderState.AfterBody = o4;
        o2 = api.org.jsoup.parser.HtmlTreeBuilderState$j.$allocate();
        o6 = "InFrameset";
        o20 = o4;
        i4 = 18;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$j) o2).$init(o6, i4);
        api.org.jsoup.parser.HtmlTreeBuilderState.InFrameset = o2;
        o6 = api.org.jsoup.parser.HtmlTreeBuilderState$l.$allocate();
        o4 = "AfterFrameset";
        o21 = o2;
        i2 = 19;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$l) o6).$init(o4, i2);
        api.org.jsoup.parser.HtmlTreeBuilderState.AfterFrameset = o6;
        o4 = api.org.jsoup.parser.HtmlTreeBuilderState$m.$allocate();
        o2 = "AfterAfterBody";
        o22 = o6;
        i6 = 20;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$m) o4).$init(o2, i6);
        api.org.jsoup.parser.HtmlTreeBuilderState.AfterAfterBody = o4;
        o2 = api.org.jsoup.parser.HtmlTreeBuilderState$n.$allocate();
        o6 = "AfterAfterFrameset";
        o23 = o4;
        i4 = 21;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$n) o2).$init(o6, i4);
        api.org.jsoup.parser.HtmlTreeBuilderState.AfterAfterFrameset = o2;
        o6 = api.org.jsoup.parser.HtmlTreeBuilderState$o.$allocate();
        o4 = "ForeignContent";
        o24 = o2;
        i2 = 22;
        ((api.org.jsoup.parser.HtmlTreeBuilderState$o) o6).$init(o4, i2);
        api.org.jsoup.parser.HtmlTreeBuilderState.ForeignContent = o6;
        i2 = 23;
        o2 = new api.org.jsoup.parser.HtmlTreeBuilderState[i2];
        i4 = 0;
        o4 = null;
        ((Object[]) o2)[i4] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        i0 = 2;
        ((Object[]) o2)[i0] = o3;
        i0 = 3;
        ((Object[]) o2)[i0] = o5;
        i0 = 4;
        ((Object[]) o2)[i0] = o7;
        i0 = 5;
        ((Object[]) o2)[i0] = o9;
        i0 = 6;
        ((Object[]) o2)[i0] = o11;
        i0 = 7;
        ((Object[]) o2)[i0] = o13;
        i0 = 8;
        ((Object[]) o2)[i0] = o15;
        i0 = 9;
        ((Object[]) o2)[i0] = o14;
        i0 = 10;
        ((Object[]) o2)[i0] = o12;
        i0 = 11;
        ((Object[]) o2)[i0] = o10;
        i0 = 12;
        ((Object[]) o2)[i0] = o8;
        i0 = 13;
        ((Object[]) o2)[i0] = o16;
        i0 = 14;
        ((Object[]) o2)[i0] = o17;
        i0 = 15;
        ((Object[]) o2)[i0] = o18;
        i0 = 16;
        ((Object[]) o2)[i0] = o19;
        i0 = 17;
        ((Object[]) o2)[i0] = o20;
        i0 = 18;
        ((Object[]) o2)[i0] = o21;
        i0 = 19;
        ((Object[]) o2)[i0] = o22;
        i0 = 20;
        ((Object[]) o2)[i0] = o23;
        i0 = 21;
        ((Object[]) o2)[i0] = o24;
        i0 = 22;
        ((Object[]) o2)[i0] = o6;
        api.org.jsoup.parser.HtmlTreeBuilderState.$VALUES = o2;
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.String.valueOf$2(i0);
        api.org.jsoup.parser.HtmlTreeBuilderState.nullString = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/String;ILorg/jsoup/parser/c$k;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.org.jsoup.parser.HtmlTreeBuilderState) self).$init(arg1, arg2);
        return;
    }

    /** access$100(Lorg/jsoup/parser/i;)Z */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.org.jsoup.parser.HtmlTreeBuilderState.isWhitespace(arg1);
        return iA0;
    }

    /** access$200(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V */
    public static void access$200(Object arg1, Object arg2) throws Throwable {
        api.org.jsoup.parser.HtmlTreeBuilderState.handleRcData(arg1, arg2);
        return;
    }

    /** access$300(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V */
    public static void access$300(Object arg1, Object arg2) throws Throwable {
        api.org.jsoup.parser.HtmlTreeBuilderState.handleRawtext(arg1, arg2);
        return;
    }

    /** access$400()Ljava/lang/String; */
    public static Object access$400() throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.nullString;
        return o0;
    }

    /** access$500(Ljava/lang/String;)Z */
    public static int access$500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.org.jsoup.parser.HtmlTreeBuilderState.isWhitespace$2(arg1);
        return iA0;
    }

    /** handleRawtext(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V */
    public static void handleRawtext(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).c;
        o1 = api.org.jsoup.parser.TokeniserState.Rawtext;
        ((api.org.jsoup.parser.Tokeniser) o0).v(o1);
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).e0();
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.Text;
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(arg1);
        return;
    }

    /** handleRcData(Lorg/jsoup/parser/i$h;Lorg/jsoup/parser/b;)V */
    public static void handleRcData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.org.jsoup.parser.TreeBuilder) arg2).c;
        o1 = api.org.jsoup.parser.TokeniserState.Rcdata;
        ((api.org.jsoup.parser.Tokeniser) o0).v(o1);
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).e0();
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.Text;
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).C0(o0);
        ((api.org.jsoup.parser.HtmlTreeBuilder) arg2).M(arg1);
        return;
    }

    /** isWhitespace(Ljava/lang/String;)Z */
    public static int isWhitespace(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.k9.StringUtil.f(arg1);
        return iA0;
    }

    /** isWhitespace(Lorg/jsoup/parser/i;)Z */
    public static int isWhitespace$2(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.org.jsoup.parser.Token) arg1).g();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.org.jsoup.parser.Token) arg1).a();
                    arg1 = ((api.org.jsoup.parser.Token$c) arg1).q();
                    iA0 = api.k9.StringUtil.f(arg1);
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lorg/jsoup/parser/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.org.jsoup.parser.HtmlTreeBuilderState.class);
        return arg1;
    }

    /** values()[Lorg/jsoup/parser/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.org.jsoup.parser.HtmlTreeBuilderState.$VALUES;
        o0 = ((api.arrays.api_org_jsoup_parser_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.org.jsoup.parser.HtmlTreeBuilderState[].class);
        return o0;
    }
}
