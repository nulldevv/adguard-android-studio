package lowered.com.fasterxml.jackson.databind.ext;

/** com.fasterxml.jackson.databind.ext.Java7Handlers */
public abstract class Java7Handlers {
    /** Lcom/fasterxml/jackson/databind/ext/Java7Handlers; */
    public static Object IMPL;

    /** getClassJavaNioFilePath()Ljava/lang/Class; */
    public abstract Object getClassJavaNioFilePath();

    /** getDeserializerForJavaNioFilePath(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public abstract Object getDeserializerForJavaNioFilePath(Object arg1);

    /** getSerializerForJavaNioFilePath(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object getSerializerForJavaNioFilePath(Object arg1);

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
                        o0 = api.com.fasterxml.jackson.databind.ext.Java7HandlersImpl.class;
                        i1 = 0;
                        o1 = null;
                        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(o0, i1);
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ext.Java7Handlers.class);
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
                    api.com.fasterxml.jackson.databind.ext.Java7Handlers.IMPL = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** instance()Lcom/fasterxml/jackson/databind/ext/Java7Handlers; */
    public static Object instance() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ext.Java7Handlers.IMPL;
        return o0;
    }
}
