package lowered.l9;

/** TextNode.java (l9.p) */
public final class TextNode {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.l9.LeafNode) self).$init();
        ((api.l9.LeafNode) self).j = arg1;
        return;
    }

    /** Y(Ljava/lang/StringBuilder;)Z */
    public static int Y(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.StringBuilder) arg1).length();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.StringBuilder) arg1).length();
                    i1 = 1;
                    i0 = i0 - i1;
                    iA0 = ((api.java.lang.StringBuilder) arg1).charAt(i0);
                    i0 = 32;
                    if (iA0 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** U()Ll9/p; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Node) self).$parent$k();
        o0 = bridge.Runtime.cast(o0, api.l9.TextNode.class);
        return o0;
    }

    /** V()Ljava/lang/String; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.LeafNode) self).R();
        return o0;
    }

    /** W()Z */
    public static int W(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l9.LeafNode) self).R();
        i0 = api.k9.StringUtil.f(o0);
        return i0;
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
        o0 = ((api.l9.TextNode) self).U();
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
        o0 = ((api.l9.TextNode) self).U();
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
        o0 = "#text";
        return o0;
    }

    /** y(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void y(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.l9.Document$a) arg3).j();
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i1 = ((api.l9.Node) self).P();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.l9.Node) self).e;
                    i2 = (o1 instanceof api.l9.Element ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    o1 = ((api.l9.Element) o1).H0();
                    i1 = ((api.org.jsoup.parser.Tag) o1).b();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.l9.TextNode) self).W();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    i1 = ((api.l9.Document$a) arg3).h();
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.l9.Node) self).Q();
                    i1 = ((api.java.util.List) o1).size();
                    if (i1 <= 0) { block = 9; continue; }
                case 7:
                    i1 = ((api.l9.TextNode) self).W();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    ((api.l9.Node) self).s(arg1, arg2, arg3);
                case 9:
                    arg2 = 0;
                    oA2 = null;
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.l9.Node) self).e;
                    i2 = api.l9.Element.A0(o2);
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    i7 = i1;
                    block = 13; continue;
                case 12:
                    i7 = arg2;
                case 13:
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    o0 = ((api.l9.Node) self).e;
                    i0 = (o0 instanceof api.l9.Document ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i8 = i1;
                    block = 17; continue;
                case 16:
                    i8 = arg2;
                case 17:
                    o4 = ((api.l9.LeafNode) self).R();
                    i6 = 0;
                    o6 = null;
                    o3 = arg1;
                    o5 = arg3;
                    api.l9.Entities.e(o3, o4, o5, i6, i7, i8);
                    return;
            }
        }
    }

    /** z(Ljava/lang/Appendable;ILl9/f$a;)V */
    public static void z(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        return;
    }
}
