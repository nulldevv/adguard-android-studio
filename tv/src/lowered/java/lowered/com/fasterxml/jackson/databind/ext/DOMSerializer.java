package lowered.com.fasterxml.jackson.databind.ext;

/** com.fasterxml.jackson.databind.ext.DOMSerializer */
public final class DOMSerializer {
    /** Lorg/w3c/dom/ls/DOMImplementationLS; */
    public Object _domImpl;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.org.w3c.dom.Node.class;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
                case 1:
                    try {
                        o0 = api.org.w3c.dom.bootstrap.DOMImplementationRegistry.newInstance();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = "LS";
                    o0 = ((api.org.w3c.dom.bootstrap.DOMImplementationRegistry) o0).getDOMImplementation(o1);
                    o0 = bridge.Runtime.cast(o0, api.org.w3c.dom.ls.DOMImplementationLS.class);
                    ((api.com.fasterxml.jackson.databind.ext.DOMSerializer) self)._domImpl = o0;
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not instantiate DOMImplementationRegistry: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectAnyFormat(arg2);
                case 2:
                    return;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg1 = "string";
        iA2 = 1;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, iA2);
        return arg1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.org.w3c.dom.Node.class);
        ((api.com.fasterxml.jackson.databind.ext.DOMSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Lorg/w3c/dom/Node;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.fasterxml.jackson.databind.ext.DOMSerializer) self)._domImpl;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.org.w3c.dom.ls.DOMImplementationLS) arg3).createLSSerializer();
                    arg1 = ((api.org.w3c.dom.ls.LSSerializer) arg3).writeToString(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Could not find DOM LS";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
