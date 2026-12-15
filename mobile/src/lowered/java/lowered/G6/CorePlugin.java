package lowered.G6;

/** CorePlugin.java (G6.a) */
public final class CorePlugin {
    /** Ljava/util/List; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.F6.AbstractMarkwonPlugin) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.G6.CorePlugin) self).a = o0;
        return;
    }

    /** A(LF6/l$b;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.SimpleBlockNodeVisitor.$allocate();
        ((api.G6.SimpleBlockNodeVisitor) o0).$init();
        o1 = api.e9.OrderedList.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** B(LF6/l$b;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$e.$allocate();
        ((api.G6.CorePlugin$e) o0).$init();
        o1 = api.e9.Paragraph.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** C(LF6/l$b;)V */
    public static void C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$c.$allocate();
        ((api.G6.CorePlugin$c) o0).$init();
        o1 = api.e9.SoftLineBreak.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** D(LF6/l$b;)V */
    public static void D(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$h.$allocate();
        ((api.G6.CorePlugin$h) o0).$init();
        o1 = api.e9.StrongEmphasis.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** F(LF6/l$b;)V */
    public static void F(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$a.$allocate();
        ((api.G6.CorePlugin$a) o0).$init();
        o1 = api.e9.ThematicBreak.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** G(LF6/l;Ljava/lang/String;Ljava/lang/String;Le9/r;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        ((api.F6.MarkwonVisitor) arg1).g(arg4);
        i0 = ((api.F6.MarkwonVisitor) arg1).length();
        o1 = ((api.F6.MarkwonVisitor) arg1).builder();
        i2 = 160;
        o1 = ((api.F6.SpannableBuilder) o1).a(i2);
        i3 = 10;
        o1 = ((api.F6.SpannableBuilder) o1).a(i3);
        o3 = ((api.F6.MarkwonVisitor) arg1).l();
        o3 = ((api.F6.MarkwonConfiguration) o3).d();
        arg3 = ((api.L6.SyntaxHighlight) o3).a(arg2, arg3);
        ((api.F6.SpannableBuilder) o1).b(arg3);
        ((api.F6.MarkwonVisitor) arg1).t();
        arg3 = ((api.F6.MarkwonVisitor) arg1).builder();
        ((api.F6.SpannableBuilder) arg3).a(i2);
        arg3 = api.G6.CoreProps.g;
        o1 = ((api.F6.MarkwonVisitor) arg1).A();
        ((api.F6.Prop) arg3).d(o1, arg2);
        ((api.F6.MarkwonVisitor) arg1).z(arg4, i0);
        ((api.F6.MarkwonVisitor) arg1).s(arg4);
        return;
    }

    /** j(LG6/a;)Ljava/util/List; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.G6.CorePlugin) arg1).a;
        return arg1;
    }

    /** k(Le9/r;)I */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.G6.CorePlugin.z(arg1);
        return iA0;
    }

    /** l(Le9/t;)Z */
    public static int l(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.G6.CorePlugin.w(arg1);
        return iA0;
    }

    /** m(LF6/l$b;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$j.$allocate();
        ((api.G6.CorePlugin$j) o0).$init();
        o1 = api.e9.BlockQuote.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** n(LF6/l$b;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.SimpleBlockNodeVisitor.$allocate();
        ((api.G6.SimpleBlockNodeVisitor) o0).$init();
        o1 = api.e9.BulletList.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** o(LF6/l$b;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$k.$allocate();
        ((api.G6.CorePlugin$k) o0).$init();
        o1 = api.e9.Code.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** p()LG6/a; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.G6.CorePlugin.$allocate();
        ((api.G6.CorePlugin) o0).$init();
        return o0;
    }

    /** q(LF6/l$b;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$i.$allocate();
        ((api.G6.CorePlugin$i) o0).$init();
        o1 = api.e9.Emphasis.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** r(LF6/l$b;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$l.$allocate();
        ((api.G6.CorePlugin$l) o0).$init();
        o1 = api.e9.FencedCodeBlock.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** s(LF6/l$b;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$d.$allocate();
        ((api.G6.CorePlugin$d) o0).$init();
        o1 = api.e9.HardLineBreak.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** t(LF6/l$b;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$b.$allocate();
        ((api.G6.CorePlugin$b) o0).$init();
        o1 = api.e9.Heading.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** u(LF6/l$b;)V */
    public static void u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$n.$allocate();
        ((api.G6.CorePlugin$n) o0).$init();
        o1 = api.e9.Image.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** v(LF6/l$b;)V */
    public static void v(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$m.$allocate();
        ((api.G6.CorePlugin$m) o0).$init();
        o1 = api.e9.IndentedCodeBlock.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** w(Le9/t;)Z */
    public static int w(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.Block) arg1).m();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.e9.Node) arg1).f();
                    i0 = (arg1 instanceof api.e9.ListBlock ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.e9.ListBlock.class);
                    iA0 = ((api.e9.ListBlock) arg1).n();
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** x(LF6/l$b;)V */
    public static void x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$f.$allocate();
        ((api.G6.CorePlugin$f) o0).$init();
        o1 = api.e9.Link.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** y(LF6/l$b;)V */
    public static void y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$o.$allocate();
        ((api.G6.CorePlugin$o) o0).$init();
        o1 = api.e9.ListItem.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** z(Le9/r;)I */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.Node) arg1).f();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i1 = (arg1 instanceof api.e9.ListItem ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    arg1 = ((api.e9.Node) arg1).f();
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** E(LF6/l$b;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.CorePlugin$g.$allocate();
        ((api.G6.CorePlugin$g) o0).$init(self);
        o1 = api.e9.Text.class;
        ((api.F6.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** a(LF6/l$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.G6.CorePlugin) self).E(arg1);
        api.G6.CorePlugin.D(arg1);
        api.G6.CorePlugin.q(arg1);
        api.G6.CorePlugin.m(arg1);
        api.G6.CorePlugin.o(arg1);
        api.G6.CorePlugin.r(arg1);
        api.G6.CorePlugin.v(arg1);
        api.G6.CorePlugin.u(arg1);
        api.G6.CorePlugin.n(arg1);
        api.G6.CorePlugin.A(arg1);
        api.G6.CorePlugin.y(arg1);
        api.G6.CorePlugin.F(arg1);
        api.G6.CorePlugin.t(arg1);
        api.G6.CorePlugin.C(arg1);
        api.G6.CorePlugin.s(arg1);
        api.G6.CorePlugin.B(arg1);
        api.G6.CorePlugin.x(arg1);
        return;
    }

    /** f(LF6/j$a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.H6.CodeBlockSpanFactory.$allocate();
        ((api.H6.CodeBlockSpanFactory) o0).$init();
        o1 = api.H6.StrongEmphasisSpanFactory.$allocate();
        ((api.H6.StrongEmphasisSpanFactory) o1).$init();
        o2 = api.e9.StrongEmphasis.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.H6.EmphasisSpanFactory.$allocate();
        ((api.H6.EmphasisSpanFactory) o1).$init();
        o2 = api.e9.Emphasis.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.H6.BlockQuoteSpanFactory.$allocate();
        ((api.H6.BlockQuoteSpanFactory) o1).$init();
        o2 = api.e9.BlockQuote.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.H6.CodeSpanFactory.$allocate();
        ((api.H6.CodeSpanFactory) o1).$init();
        o2 = api.e9.Code.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.e9.FencedCodeBlock.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o1 = api.e9.IndentedCodeBlock.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.H6.ListItemSpanFactory.$allocate();
        ((api.H6.ListItemSpanFactory) o0).$init();
        o1 = api.e9.ListItem.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.H6.HeadingSpanFactory.$allocate();
        ((api.H6.HeadingSpanFactory) o0).$init();
        o1 = api.e9.Heading.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.H6.LinkSpanFactory.$allocate();
        ((api.H6.LinkSpanFactory) o0).$init();
        o1 = api.e9.Link.class;
        arg1 = ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.H6.ThematicBreakSpanFactory.$allocate();
        ((api.H6.ThematicBreakSpanFactory) o0).$init();
        o1 = api.e9.ThematicBreak.class;
        ((api.F6.MarkwonSpansFactory$a) arg1).a(o1, o0);
        return;
    }
}
