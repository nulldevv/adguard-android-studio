package lowered.l9;

/** Comment.java (l9.d) */
public final class Comment {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l9.LeafNode) self).$init();
        ((api.l9.LeafNode) self).j = arg1;
        return;
    }

    /** U()Ll9/q; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Comment) self).W();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "<";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.lang.String) o0).length();
                    i3 = 1;
                    i2 = i2 - i3;
                    o2 = ((api.java.lang.String) o0).substring(i3, i2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ">";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = ((api.l9.Comment) self).f();
                    o3 = api.org.jsoup.parser.Parser.f();
                    o1 = api.i9.Jsoup.b(o1, o2, o3);
                    o2 = ((api.l9.Element) o1).c0();
                    i2 = ((api.java.util.AbstractCollection) o2).size();
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.l9.Element) o1).a0(i2);
                    o3 = api.l9.XmlDeclaration.$allocate();
                    o1 = api.l9.NodeUtils.b(o1);
                    o1 = ((api.org.jsoup.parser.Parser) o1).e();
                    o4 = ((api.l9.Element) o2).I0();
                    o1 = ((api.org.jsoup.parser.ParseSettings) o1).c(o4);
                    o4 = "!";
                    i0 = ((api.java.lang.String) o0).startsWith(o4);
                    ((api.l9.XmlDeclaration) o3).$init(o1, i0);
                    o0 = ((api.l9.LeafNode) o3).e();
                    o1 = ((api.l9.Element) o2).e();
                    ((api.l9.Attributes) o0).e(o1);
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    return o3;
            }
        }
    }

    /** V()Ll9/d; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).$parent$k();
        o0 = bridge.Runtime.cast(o0, api.l9.Comment.class);
        return o0;
    }

    /** W()Ljava/lang/String; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).R();
        return o0;
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Comment) self).W();
                    i1 = ((api.java.lang.String) o0).length();
                    i2 = 1;
                    if (i1 <= i2) { block = 4; continue; }
                case 1:
                    o1 = "!";
                    i1 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    o1 = "?";
                    i0 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    return i2;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$a(arg1);
        return arg1;
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.l9.LeafNode) self).$parent$c(arg1);
        return arg1;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Comment) self).V();
        return o0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$f();
        return o0;
    }

    /** i()I */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.l9.LeafNode) self).$parent$i();
        return i0;
    }

    /** k()Ll9/m; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Comment) self).V();
        return o0;
    }

    /** n()Ll9/m; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).$parent$n();
        return o0;
    }

    /** p(Ljava/lang/String;)Z */
    public static int p(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.l9.LeafNode) self).$parent$p(arg1);
        return iA1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).w();
        return o0;
    }

    /** u()Ljava/lang/String; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = "#comment";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Document$a) arg3).j();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.l9.Node) self).P();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.l9.Node) self).e;
                    i1 = (o0 instanceof api.l9.Element ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                    o0 = ((api.l9.Element) o0).H0();
                    i0 = ((api.org.jsoup.parser.Tag) o0).b();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.l9.Document$a) arg3).h();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.l9.Node) self).s(arg1, arg2, arg3);
                case 6:
                    oA2 = "<!--";
                    arg1 = ((api.java.lang.Appendable) arg1).append(oA2);
                    oA2 = ((api.l9.Comment) self).W();
                    arg1 = ((api.java.lang.Appendable) arg1).append(oA2);
                    oA2 = "-->";
                    ((api.java.lang.Appendable) arg1).append(oA2);
                    return;
            }
        }
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}
