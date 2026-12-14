package lowered.ch.qos.logback.core.pattern.parser;

/** ch.qos.logback.core.pattern.parser.SimpleKeywordNode */
public final class SimpleKeywordNode {
    /** Ljava/util/List; */
    public Object optionList;

    /** <init>(ILjava/lang/Object;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).$init(i0, arg1);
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
                    i0 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).$parent$$equals(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode.class);
                    o0 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).optionList;
                    arg1 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) arg1).optionList;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.java.util.List) o0).$equals(arg1);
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

    /** getOptions()Ljava/util/List; */
    public static Object getOptions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).optionList;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).$parent$$hashCode();
        return i0;
    }

    /** setOptions(Ljava/util/List;)V */
    public static void setOptions(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).optionList = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).optionList;
                    o2 = ")";
                    o3 = ",";
                    o4 = "KeyWord(";
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
                    ((api.java.lang.StringBuilder) o1).append$2(o4);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).formatInfo;
                case 2:
                    ((api.java.lang.StringBuilder) o1).append$2(o3);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 4; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = ((api.ch.qos.logback.core.pattern.parser.Node) self).value;
                    ((api.java.lang.StringBuilder) o1).append$2(o4);
                    o4 = ", ";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = ((api.ch.qos.logback.core.pattern.parser.FormattingNode) self).formatInfo;
                    ((api.java.lang.StringBuilder) o1).append$2(o4);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o3 = ((api.ch.qos.logback.core.pattern.parser.SimpleKeywordNode) self).optionList;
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
