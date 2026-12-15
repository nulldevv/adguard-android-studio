package lowered.com.fasterxml.jackson.databind.util;

/** StdConverter.java (com.fasterxml.jackson.databind.util.StdConverter) */
public abstract class StdConverter {

    /** convert(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object convert(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _findConverterType(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _findConverterType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructType(o0);
                    o0 = api.com.fasterxml.jackson.databind.util.Converter.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).findSuperType(o0);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).containedTypeCount();
                    i1 = 2;
                    if (i0 < i1) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot find OUT type parameter for Converter of type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getInputType(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getInputType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.util.StdConverter) self)._findConverterType(arg1);
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).containedType(i0);
        return arg1;
    }

    /** getOutputType(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getOutputType(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.com.fasterxml.jackson.databind.util.StdConverter) self)._findConverterType(arg1);
        i0 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).containedType(i0);
        return arg1;
    }
}
