package lowered.O5;

/** CorePlugin.java (O5.a) */
public final class CorePlugin {
    /** Ljava/util/List; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.N5.AbstractMarkwonPlugin) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.O5.CorePlugin) self).a = o0;
        return;
    }

    /** A(LN5/l$b;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.SimpleBlockNodeVisitor.$allocate();
        ((api.O5.SimpleBlockNodeVisitor) o0).$init();
        o1 = api.m8.OrderedList.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** B(LN5/l$b;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$e.$allocate();
        ((api.O5.CorePlugin$e) o0).$init();
        o1 = api.m8.Paragraph.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** C(LN5/l$b;)V */
    public static void C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$c.$allocate();
        ((api.O5.CorePlugin$c) o0).$init();
        o1 = api.m8.SoftLineBreak.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** D(LN5/l$b;)V */
    public static void D(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$h.$allocate();
        ((api.O5.CorePlugin$h) o0).$init();
        o1 = api.m8.StrongEmphasis.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** F(LN5/l$b;)V */
    public static void F(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$a.$allocate();
        ((api.O5.CorePlugin$a) o0).$init();
        o1 = api.m8.ThematicBreak.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** G(LN5/l;Ljava/lang/String;Ljava/lang/String;Lm8/r;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        ((api.N5.MarkwonVisitor) arg1).w(arg4);
        i0 = ((api.N5.MarkwonVisitor) arg1).length();
        o1 = ((api.N5.MarkwonVisitor) arg1).builder();
        i2 = 160;
        o1 = ((api.N5.SpannableBuilder) o1).a(i2);
        i3 = 10;
        o1 = ((api.N5.SpannableBuilder) o1).a(i3);
        o3 = ((api.N5.MarkwonVisitor) arg1).p();
        o3 = ((api.N5.MarkwonConfiguration) o3).d();
        arg3 = ((api.T5.SyntaxHighlight) o3).a(arg2, arg3);
        ((api.N5.SpannableBuilder) o1).b(arg3);
        ((api.N5.MarkwonVisitor) arg1).v();
        arg3 = ((api.N5.MarkwonVisitor) arg1).builder();
        ((api.N5.SpannableBuilder) arg3).a(i2);
        arg3 = api.O5.CoreProps.g;
        o1 = ((api.N5.MarkwonVisitor) arg1).D();
        ((api.N5.Prop) arg3).d(o1, arg2);
        ((api.N5.MarkwonVisitor) arg1).C(arg4, i0);
        ((api.N5.MarkwonVisitor) arg1).s(arg4);
        return;
    }

    /** j(LO5/a;)Ljava/util/List; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.O5.CorePlugin) arg1).a;
        return arg1;
    }

    /** k(Lm8/r;)I */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O5.CorePlugin.z(arg1);
        return iA0;
    }

    /** l(Lm8/t;)Z */
    public static int l(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O5.CorePlugin.w(arg1);
        return iA0;
    }

    /** m(LN5/l$b;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$j.$allocate();
        ((api.O5.CorePlugin$j) o0).$init();
        o1 = api.m8.BlockQuote.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** n(LN5/l$b;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.SimpleBlockNodeVisitor.$allocate();
        ((api.O5.SimpleBlockNodeVisitor) o0).$init();
        o1 = api.m8.BulletList.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** o(LN5/l$b;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$k.$allocate();
        ((api.O5.CorePlugin$k) o0).$init();
        o1 = api.m8.Code.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** p()LO5/a; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.O5.CorePlugin.$allocate();
        ((api.O5.CorePlugin) o0).$init();
        return o0;
    }

    /** q(LN5/l$b;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$i.$allocate();
        ((api.O5.CorePlugin$i) o0).$init();
        o1 = api.m8.Emphasis.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** r(LN5/l$b;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$l.$allocate();
        ((api.O5.CorePlugin$l) o0).$init();
        o1 = api.m8.FencedCodeBlock.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** s(LN5/l$b;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$d.$allocate();
        ((api.O5.CorePlugin$d) o0).$init();
        o1 = api.m8.HardLineBreak.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** t(LN5/l$b;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$b.$allocate();
        ((api.O5.CorePlugin$b) o0).$init();
        o1 = api.m8.Heading.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** u(LN5/l$b;)V */
    public static void u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$n.$allocate();
        ((api.O5.CorePlugin$n) o0).$init();
        o1 = api.m8.Image.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** v(LN5/l$b;)V */
    public static void v(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$m.$allocate();
        ((api.O5.CorePlugin$m) o0).$init();
        o1 = api.m8.IndentedCodeBlock.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** w(Lm8/t;)Z */
    public static int w(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.Block) arg1).m();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.m8.Node) arg1).f();
                    i0 = (arg1 instanceof api.m8.ListBlock ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.m8.ListBlock.class);
                    iA0 = ((api.m8.ListBlock) arg1).n();
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** x(LN5/l$b;)V */
    public static void x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$f.$allocate();
        ((api.O5.CorePlugin$f) o0).$init();
        o1 = api.m8.Link.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** y(LN5/l$b;)V */
    public static void y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$o.$allocate();
        ((api.O5.CorePlugin$o) o0).$init();
        o1 = api.m8.ListItem.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** z(Lm8/r;)I */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.Node) arg1).f();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i1 = (arg1 instanceof api.m8.ListItem ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    arg1 = ((api.m8.Node) arg1).f();
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** E(LN5/l$b;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.CorePlugin$g.$allocate();
        ((api.O5.CorePlugin$g) o0).$init(self);
        o1 = api.m8.Text.class;
        ((api.N5.MarkwonVisitor$b) arg1).a(o1, o0);
        return;
    }

    /** a(LN5/j$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.P5.CodeBlockSpanFactory.$allocate();
        ((api.P5.CodeBlockSpanFactory) o0).$init();
        o1 = api.P5.StrongEmphasisSpanFactory.$allocate();
        ((api.P5.StrongEmphasisSpanFactory) o1).$init();
        o2 = api.m8.StrongEmphasis.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.P5.EmphasisSpanFactory.$allocate();
        ((api.P5.EmphasisSpanFactory) o1).$init();
        o2 = api.m8.Emphasis.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.P5.BlockQuoteSpanFactory.$allocate();
        ((api.P5.BlockQuoteSpanFactory) o1).$init();
        o2 = api.m8.BlockQuote.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.P5.CodeSpanFactory.$allocate();
        ((api.P5.CodeSpanFactory) o1).$init();
        o2 = api.m8.Code.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o2, o1);
        o1 = api.m8.FencedCodeBlock.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o1 = api.m8.IndentedCodeBlock.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.P5.ListItemSpanFactory.$allocate();
        ((api.P5.ListItemSpanFactory) o0).$init();
        o1 = api.m8.ListItem.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.P5.HeadingSpanFactory.$allocate();
        ((api.P5.HeadingSpanFactory) o0).$init();
        o1 = api.m8.Heading.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.P5.LinkSpanFactory.$allocate();
        ((api.P5.LinkSpanFactory) o0).$init();
        o1 = api.m8.Link.class;
        arg1 = ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        o0 = api.P5.ThematicBreakSpanFactory.$allocate();
        ((api.P5.ThematicBreakSpanFactory) o0).$init();
        o1 = api.m8.ThematicBreak.class;
        ((api.N5.MarkwonSpansFactory$a) arg1).a(o1, o0);
        return;
    }

    /** f(LN5/l$b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.O5.CorePlugin) self).E(arg1);
        api.O5.CorePlugin.D(arg1);
        api.O5.CorePlugin.q(arg1);
        api.O5.CorePlugin.m(arg1);
        api.O5.CorePlugin.o(arg1);
        api.O5.CorePlugin.r(arg1);
        api.O5.CorePlugin.v(arg1);
        api.O5.CorePlugin.u(arg1);
        api.O5.CorePlugin.n(arg1);
        api.O5.CorePlugin.A(arg1);
        api.O5.CorePlugin.y(arg1);
        api.O5.CorePlugin.F(arg1);
        api.O5.CorePlugin.t(arg1);
        api.O5.CorePlugin.C(arg1);
        api.O5.CorePlugin.s(arg1);
        api.O5.CorePlugin.B(arg1);
        api.O5.CorePlugin.x(arg1);
        return;
    }
}
