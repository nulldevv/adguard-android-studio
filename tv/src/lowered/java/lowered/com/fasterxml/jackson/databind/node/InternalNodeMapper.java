package lowered.com.fasterxml.jackson.databind.node;

/** InternalNodeMapper.java (com.fasterxml.jackson.databind.node.InternalNodeMapper) */
public final class InternalNodeMapper {
    /** Lcom/fasterxml/jackson/databind/json/JsonMapper; */
    public static Object JSON_MAPPER;
    /** Lcom/fasterxml/jackson/databind/ObjectReader; */
    public static Object NODE_READER;
    /** Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object PRETTY_WRITER;
    /** Lcom/fasterxml/jackson/databind/ObjectWriter; */
    public static Object STD_WRITER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.json.JsonMapper.$allocate();
        ((api.com.fasterxml.jackson.databind.json.JsonMapper) o0).$init();
        api.com.fasterxml.jackson.databind.node.InternalNodeMapper.JSON_MAPPER = o0;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).writer();
        api.com.fasterxml.jackson.databind.node.InternalNodeMapper.STD_WRITER = o1;
        o1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).writer();
        o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) o1).withDefaultPrettyPrinter();
        api.com.fasterxml.jackson.databind.node.InternalNodeMapper.PRETTY_WRITER = o1;
        o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).readerFor(o1);
        api.com.fasterxml.jackson.databind.node.InternalNodeMapper.NODE_READER = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bytesToNode([B)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object bytesToNode(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.NODE_READER;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o0).readValue$9(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonNode.class);
        return arg1;
    }

    /** nodeToPrettyString(Lcom/fasterxml/jackson/databind/JsonNode;)Ljava/lang/String; */
    public static Object nodeToPrettyString(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.PRETTY_WRITER;
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).writeValueAsString(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** nodeToString(Lcom/fasterxml/jackson/databind/JsonNode;)Ljava/lang/String; */
    public static Object nodeToString(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.STD_WRITER;
                        arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter) o0).writeValueAsString(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** valueToBytes(Ljava/lang/Object;)[B */
    public static Object valueToBytes(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.node.InternalNodeMapper.JSON_MAPPER;
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).writeValueAsBytes(arg1);
        return arg1;
    }
}
