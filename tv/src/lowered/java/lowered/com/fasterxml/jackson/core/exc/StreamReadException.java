package lowered.com.fasterxml.jackson.core.exc;

/** StreamReadException.java (com.fasterxml.jackson.core.exc.StreamReadException) */
public abstract class StreamReadException {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/JsonParser; */
    public transient Object _processor;
    /** Lcom/fasterxml/jackson/core/util/RequestPayload; */
    public Object _requestPayload;

    /** withParser(Lcom/fasterxml/jackson/core/JsonParser;)Lcom/fasterxml/jackson/core/exc/StreamReadException; */
    public abstract Object withParser(Object arg1);

    /** withRequestPayload(Lcom/fasterxml/jackson/core/util/RequestPayload;)Lcom/fasterxml/jackson/core/exc/StreamReadException; */
    public abstract Object withRequestPayload(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentLocation();
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg2, o0);
                    ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._processor = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg2, arg3, o0);
        ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._processor = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentLocation();
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg2, o0, arg3);
                    ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._processor = arg1;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Throwable;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.Throwable) self).initCause(arg3);
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = arg2;
                    return;
            }
        }
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$parent$getMessage();
                    o1 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._requestPayload;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "\nRequest payload : ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._requestPayload;
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) o0).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    return o0;
            }
        }
    }

    /** getProcessor()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._processor;
        return o0;
    }

    /** getProcessor()Ljava/lang/Object; */
    public static Object getProcessor$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self).getProcessor();
        return o0;
    }

    /** getRequestPayload()Lcom/fasterxml/jackson/core/util/RequestPayload; */
    public static Object getRequestPayload(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._requestPayload;
        return o0;
    }

    /** getRequestPayloadAsString()Ljava/lang/String; */
    public static Object getRequestPayloadAsString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.exc.StreamReadException) self)._requestPayload;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.RequestPayload) o0).$toString();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }
}
