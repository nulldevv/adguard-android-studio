package lowered.com.fasterxml.jackson.databind.ext;

/** com.fasterxml.jackson.databind.ext.Java7Support */
public abstract class Java7Support {
    /** Lcom/fasterxml/jackson/databind/ext/Java7Support; */
    public static Object IMPL;

    /** findConstructorName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public abstract Object findConstructorName(Object arg1);

    /** findTransient(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public abstract Object findTransient(Object arg1);

    /** hasCreatorAnnotation(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public abstract Object hasCreatorAnnotation(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ext.Java7SupportImpl.class;
                        i1 = 0;
                        o1 = null;
                        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(o0, i1);
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ext.Java7Support.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.com.fasterxml.jackson.databind.ext.Java7Support.IMPL = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** instance()Lcom/fasterxml/jackson/databind/ext/Java7Support; */
    public static Object instance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ext.Java7Support.IMPL;
        return o0;
    }
}
