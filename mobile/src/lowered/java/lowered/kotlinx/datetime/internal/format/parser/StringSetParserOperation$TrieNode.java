package lowered.kotlinx.datetime.internal.format.parser;

/** kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode */
public final class StringSetParserOperation$TrieNode {
    /** Ljava/util/List; */
    public Object children;
    public boolean isTerminal;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        i2 = 0;
        o2 = null;
        ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).$init(o2, i0, i1, o2);
        return;
    }

    /** <init>(Ljava/util/List;Z)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "children";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).children = arg1;
        ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).isTerminal = arg2;
        return;
    }

    /** <init>(Ljava/util/List;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA2 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg1).$init();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 0;
                    oA2 = null;
                case 4:
                    ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** getChildren()Ljava/util/List; */
    public static Object getChildren(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).children;
        return o0;
    }

    /** isTerminal()Z */
    public static int isTerminal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).isTerminal;
        return i0;
    }

    /** setTerminal(Z)V */
    public static void setTerminal(Object self, int arg1) throws Throwable {
        ((api.kotlinx.datetime.internal.format.parser.StringSetParserOperation$TrieNode) self).isTerminal = arg1;
        return;
    }
}
