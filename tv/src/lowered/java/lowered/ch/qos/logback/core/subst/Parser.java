package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.Parser */
public final class Parser {
    public int pointer;
    /** Ljava/util/List; */
    public Object tokenList;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.subst.Parser) self).pointer = i0;
        ((api.ch.qos.logback.core.subst.Parser) self).tokenList = arg1;
        return;
    }

    /** C()Lch/qos/logback/core/subst/Node; */
    public static Object C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    i1 = ((api.ch.qos.logback.core.subst.Parser) self).isDefaultToken(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o1 = ":-";
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).makeNewLiteralNode(o1);
                    ((api.ch.qos.logback.core.subst.Node) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    ((api.ch.qos.logback.core.subst.Node) o0).append(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** E()Lch/qos/logback/core/subst/Node; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).T();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).Eopt();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.subst.Node) o0).append(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** Eopt()Lch/qos/logback/core/subst/Node; */
    public static Object Eopt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    return o0;
            }
        }
    }

    /** T()Lch/qos/logback/core/subst/Node; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    o1 = api.ch.qos.logback.core.subst.Parser$1.$SwitchMap$ch$qos$logback$core$subst$Token$Type;
                    o2 = ((api.ch.qos.logback.core.subst.Token) o0).type;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i1 = ((int[]) o1)[i2];
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (i1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (i1 == i0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).V();
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    ((api.ch.qos.logback.core.subst.Parser) self).expectCurlyRight(o1);
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    return o0;
                case 5:
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).C();
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    ((api.ch.qos.logback.core.subst.Parser) self).expectCurlyRight(o1);
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o1 = api.ch.qos.logback.core.CoreConstants.LEFT_ACCOLADE;
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).makeNewLiteralNode(o1);
                    ((api.ch.qos.logback.core.subst.Node) o1).append(o0);
                    o0 = api.ch.qos.logback.core.CoreConstants.RIGHT_ACCOLADE;
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).makeNewLiteralNode(o0);
                    ((api.ch.qos.logback.core.subst.Node) o1).append(o0);
                    return o1;
                case 6:
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.subst.Token) o0).payload;
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).makeNewLiteralNode(o0);
                    return o0;
            }
        }
    }

    /** V()Lch/qos/logback/core/subst/Node; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    o1 = api.ch.qos.logback.core.subst.Node.$allocate();
                    o2 = api.ch.qos.logback.core.subst.Node$Type.VARIABLE;
                    ((api.ch.qos.logback.core.subst.Node) o1).$init(o2, o0);
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).peekAtCurentToken();
                    i0 = ((api.ch.qos.logback.core.subst.Parser) self).isDefaultToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.subst.Parser) self).advanceTokenPointer();
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    ((api.ch.qos.logback.core.subst.Node) o1).defaultPart = o0;
                case 2:
                    return o1;
            }
        }
    }

    /** isDefaultToken(Lch/qos/logback/core/subst/Token;)Z */
    public static int isDefaultToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.subst.Token) arg1).type;
                    o0 = api.ch.qos.logback.core.subst.Token$Type.DEFAULT;
                    if (arg1 != o0) { block = 3; continue; }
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

    /** makeNewLiteralNode(Ljava/lang/String;)Lch/qos/logback/core/subst/Node; */
    public static Object makeNewLiteralNode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.subst.Node.$allocate();
        o1 = api.ch.qos.logback.core.subst.Node$Type.LITERAL;
        ((api.ch.qos.logback.core.subst.Node) o0).$init(o1, arg1);
        return o0;
    }

    /** advanceTokenPointer()V */
    public static void advanceTokenPointer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.subst.Parser) self).pointer;
        i0 = i0 + 1;
        ((api.ch.qos.logback.core.subst.Parser) self).pointer = i0;
        return;
    }

    /** expectCurlyRight(Lch/qos/logback/core/subst/Token;)V */
    public static void expectCurlyRight(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "}";
                    ((api.ch.qos.logback.core.subst.Parser) self).expectNotNull(arg1, o0);
                    arg1 = ((api.ch.qos.logback.core.subst.Token) arg1).type;
                    o0 = api.ch.qos.logback.core.subst.Token$Type.CURLY_RIGHT;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.ch.qos.logback.core.spi.ScanException.$allocate();
                    o0 = "Expecting }";
                    ((api.ch.qos.logback.core.spi.ScanException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** expectNotNull(Lch/qos/logback/core/subst/Token;Ljava/lang/String;)V */
    public static void expectNotNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "All tokens consumed but was expecting \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** parse()Lch/qos/logback/core/subst/Node; */
    public static Object parse(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).tokenList;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).E();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** peekAtCurentToken()Lch/qos/logback/core/subst/Token; */
    public static Object peekAtCurentToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.subst.Parser) self).pointer;
                    o1 = ((api.ch.qos.logback.core.subst.Parser) self).tokenList;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.subst.Parser) self).tokenList;
                    i1 = ((api.ch.qos.logback.core.subst.Parser) self).pointer;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.subst.Token.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }
}
