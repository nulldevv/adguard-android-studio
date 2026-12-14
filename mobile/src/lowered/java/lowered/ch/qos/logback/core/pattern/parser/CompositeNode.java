package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.CompositeNode */
public final class CompositeNode {
    /** Lch/qos/logback/core/pattern/parser/Node; */
    public Object childNode;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).$init(i0, arg1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).$parent$$equals(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.pattern.parser.CompositeNode ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.parser.CompositeNode.class);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) self).childNode;
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) arg1).childNode;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.ch.qos.logback.core.pattern.parser.Node) o0).$equals(arg1);
                    block = 8; continue;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** getChildNode()Lch/qos/logback/core/pattern/parser/Node; */
    public static Object getChildNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) self).childNode;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).$parent$$hashCode();
        return i0;
    }

    /** setChildNode(Lch/qos/logback/core/pattern/parser/Node;)V */
    public static void setChildNode(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.parser.CompositeNode) self).childNode = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) self).childNode;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "CompositeNode(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.ch.qos.logback.core.pattern.parser.CompositeNode) self).childNode;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = ")";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 4; continue;
                case 3:
                    o1 = "CompositeNode(no child)";
                    block = 2; continue;
                case 4:
                    o1 = ((api.ch.qos.logback.core.pattern.parser.Node) self).printNext();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
