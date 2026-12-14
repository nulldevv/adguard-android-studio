package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.Token */
public final class Token {
    /** Lch/qos/logback/core/pattern/parser/Token; */
    public static Object BARE_COMPOSITE_KEYWORD_TOKEN;
    public static final int COMPOSITE_KEYWORD = 1005;
    public static final int CURLY_LEFT = 123;
    public static final int CURLY_RIGHT = 125;
    public static final int DOT = 46;
    public static final int EOF = 2147483647;
    /** Lch/qos/logback/core/pattern/parser/Token; */
    public static Object EOF_TOKEN;
    public static final int FORMAT_MODIFIER = 1002;
    public static final int LITERAL = 1000;
    public static final int MINUS = 45;
    public static final int OPTION = 1006;
    public static final int PERCENT = 37;
    /** Lch/qos/logback/core/pattern/parser/Token; */
    public static Object PERCENT_TOKEN;
    public static final int RIGHT_PARENTHESIS = 41;
    /** Lch/qos/logback/core/pattern/parser/Token; */
    public static Object RIGHT_PARENTHESIS_TOKEN;
    public static final int SIMPLE_KEYWORD = 1004;
    /** Ljava/util/List; */
    public Object optionsList;
    public int type;
    public String value;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
        i1 = 0x7fffffff;
        o2 = "EOF";
        ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init$2(i1, o2);
        api.ch.qos.logback.core.pattern.parser.Token.EOF_TOKEN = o0;
        o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
        i1 = 41;
        ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init(i1);
        api.ch.qos.logback.core.pattern.parser.Token.RIGHT_PARENTHESIS_TOKEN = o0;
        o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
        i1 = 1005;
        o2 = "BARE";
        ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init$2(i1, o2);
        api.ch.qos.logback.core.pattern.parser.Token.BARE_COMPOSITE_KEYWORD_TOKEN = o0;
        o0 = api.ch.qos.logback.core.pattern.parser.Token.$allocate();
        i1 = 37;
        ((api.ch.qos.logback.core.pattern.parser.Token) o0).$init(i1);
        api.ch.qos.logback.core.pattern.parser.Token.PERCENT_TOKEN = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.Token) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(ILjava/lang/String;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.Token) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(ILjava/lang/String;Ljava/util/List;)V */
    public static void initialize$3(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.pattern.parser.Token) self).type = arg1;
        ((api.ch.qos.logback.core.pattern.parser.Token) self).value = arg2;
        ((api.ch.qos.logback.core.pattern.parser.Token) self).optionsList = arg3;
        return;
    }

    /** <init>(ILjava/util/List;)V */
    public static void initialize$4(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.Token) self).$init(arg1, o0, arg2);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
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
                    i1 = (arg1 instanceof api.ch.qos.logback.core.pattern.parser.Token ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.parser.Token.class);
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Token) self).type;
                    i3 = ((api.ch.qos.logback.core.pattern.parser.Token) arg1).type;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Token) self).value;
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Token) arg1).value;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 != 0) { block = 11; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    return i0;
            }
        }
    }

    /** getOptionsList()Ljava/util/List; */
    public static Object getOptionsList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).optionsList;
        return o0;
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).type;
        return i0;
    }

    /** getValue()Ljava/lang/String; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).type;
                    i0 = i0 * 29;
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Token) self).value;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).type;
                    i1 = 37;
                    if (i0 == i1) { block = 12; continue; }
                case 1:
                    i1 = 41;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 1000;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 1002;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    switch (i0) {
                        case 1004: block = 8; continue;
                        case 1005: block = 7; continue;
                        case 1006: block = 6; continue;
                    }
                case 5:
                    o0 = "UNKNOWN";
                    block = 13; continue;
                case 6:
                    o0 = "OPTION";
                    block = 13; continue;
                case 7:
                    o0 = "COMPOSITE_KEYWORD";
                    block = 13; continue;
                case 8:
                    o0 = "SIMPLE_KEYWORD";
                    block = 13; continue;
                case 9:
                    o0 = "FormatModifier";
                    block = 13; continue;
                case 10:
                    o0 = "LITERAL";
                    block = 13; continue;
                case 11:
                    o0 = "RIGHT_PARENTHESIS";
                    block = 13; continue;
                case 12:
                    o0 = "%";
                case 13:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Token) self).value;
                    o2 = "Token(";
                    if (o1 != null) { block = 16; continue; }
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ")";
                case 15:
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 16:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ", \"";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Token) self).value;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\")";
                    block = 15; continue;
            }
        }
    }
}
