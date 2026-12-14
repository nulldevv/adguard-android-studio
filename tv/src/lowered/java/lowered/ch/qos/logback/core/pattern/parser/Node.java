package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.Node */
public final class Node {
    public static final int COMPOSITE_KEYWORD = 2;
    public static final int LITERAL = 0;
    public static final int SIMPLE_KEYWORD = 1;
    /** Lch/qos/logback/core/pattern/parser/Node; */
    public Object next;
    public int type;
    /** Ljava/lang/Object; */
    public Object value;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.pattern.parser.Node) self).$init(arg1, o0);
        return;
    }

    /** <init>(ILjava/lang/Object;)V */
    public static void initialize$2(Object self, int arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.pattern.parser.Node) self).type = arg1;
        ((api.ch.qos.logback.core.pattern.parser.Node) self).value = arg2;
        return;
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
                    i1 = (arg1 instanceof api.ch.qos.logback.core.pattern.parser.Node ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.parser.Node.class);
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).type;
                    i3 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).type;
                    if (i1 != i3) { block = 14; continue; }
                case 5:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    o3 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).value;
                    i1 = ((api.java.lang.Object) o1).$equals(o3);
                    if (i1 == 0) { block = 14; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).value;
                    if (o1 != null) { block = 14; continue; }
                case 9:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).next;
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.Node) arg1).next;
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.ch.qos.logback.core.pattern.parser.Node) o1).$equals(arg1);
                    if (iA1 == 0) { block = 14; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i2;
                case 15:
                    return i0;
            }
        }
    }

    /** getNext()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object getNext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.Node) self).next;
        return o0;
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.parser.Node) self).type;
        return i0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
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
                    i0 = ((api.ch.qos.logback.core.pattern.parser.Node) self).type;
                    i0 = i0 * 31;
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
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

    /** printNext()Ljava/lang/String; */
    public static Object printNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.parser.Node) self).next;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = " -> ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).next;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
                case 2:
                    o0 = "";
                    return o0;
            }
        }
    }

    /** setNext(Lch/qos/logback/core/pattern/parser/Node;)V */
    public static void setNext(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.parser.Node) self).next = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).type;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.java.lang.Object) self).$parent$$toString();
                case 2:
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "LITERAL(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 2; continue;
                case 4:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).printNext();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
