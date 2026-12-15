package lowered.com.fasterxml.jackson.databind.util;

/** NameTransformer.java (com.fasterxml.jackson.databind.util.NameTransformer) */
public abstract class NameTransformer {
    /** Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public static Object NOP;

    /** reverse(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String reverse(String arg1);

    /** transform(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String transform(String arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.NameTransformer$NopTransformer.$allocate();
        ((api.com.fasterxml.jackson.databind.util.NameTransformer$NopTransformer) o0).$init();
        api.com.fasterxml.jackson.databind.util.NameTransformer.NOP = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** chainedTransformer(Lcom/fasterxml/jackson/databind/util/NameTransformer;Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public static Object chainedTransformer(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.NameTransformer$Chained.$allocate();
        ((api.com.fasterxml.jackson.databind.util.NameTransformer$Chained) o0).$init(arg1, arg2);
        return o0;
    }

    /** simpleTransformer(Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public static Object simpleTransformer(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.lang.String) arg1).isEmpty();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i2 = i1;
                    block = 4; continue;
                case 3:
                    i2 = i0;
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.java.lang.String) arg2).isEmpty();
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    if (i2 == 0) { block = 11; continue; }
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.util.NameTransformer$1.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.NameTransformer$1) o0).$init(arg1, arg2);
                    return o0;
                case 10:
                    arg2 = api.com.fasterxml.jackson.databind.util.NameTransformer$2.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.NameTransformer$2) arg2).$init(arg1);
                    return arg2;
                case 11:
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.util.NameTransformer$3.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.NameTransformer$3) arg1).$init(arg2);
                    return arg1;
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.util.NameTransformer.NOP;
                    return arg1;
            }
        }
    }
}
