package lowered.com.fasterxml.jackson.core;

/** JsonParseException.java (com.fasterxml.jackson.core.JsonParseException) */
public final class JsonParseException {
    public static final long serialVersionUID = 2L;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init(arg1, arg2, arg3);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init$2(arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init$3(arg1, arg2, arg3);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init$2(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Throwable;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$init$2(arg1, arg2, arg3);
        return;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$parent$getMessage();
        return o0;
    }

    /** getProcessor()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$parent$getProcessor();
        return o0;
    }

    /** getProcessor()Ljava/lang/Object; */
    public static Object getProcessor$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonParseException) self).getProcessor();
        return o0;
    }

    /** getRequestPayload()Lcom/fasterxml/jackson/core/util/RequestPayload; */
    public static Object getRequestPayload(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$parent$getRequestPayload();
        return o0;
    }

    /** getRequestPayloadAsString()Ljava/lang/String; */
    public static Object getRequestPayloadAsString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).$parent$getRequestPayloadAsString();
        return o0;
    }

    /** withParser(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/JsonParseException; */
    public static Object withParser(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._processor = arg1;
        return self;
    }

    /** withParser(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/exc/StreamReadException; */
    public static Object withParser$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonParseException) self).withParser(arg1);
        return arg1;
    }

    /** withRequestPayload(Lcom/fasterxml/jackson/core/util/RequestPayload;)Lcom/fasterxml/jackson/core/JsonParseException; */
    public static Object withRequestPayload(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._requestPayload = arg1;
        return self;
    }

    /** withRequestPayload(Lcom/fasterxml/jackson/core/util/RequestPayload;)Lcom/fasterxml/jackson/core/exc/StreamReadException; */
    public static Object withRequestPayload$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonParseException) self).withRequestPayload(arg1);
        return arg1;
    }
}
