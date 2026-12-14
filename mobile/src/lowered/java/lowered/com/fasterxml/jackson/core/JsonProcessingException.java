package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.JsonProcessingException */
public final class JsonProcessingException {
    public static final long serialVersionUID = 123L;
    /** Lcom/fasterxml/jackson/core/JsonLocation; */
    public Object _location;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JacksonException) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.core.JacksonException) self).$init(arg1, arg3);
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(arg1, o0, arg2);
        return;
    }

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self).$init(o0, o0, arg1);
        return;
    }

    /** clearLocation()V */
    public static void clearLocation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location = o0;
        return;
    }

    /** getLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self)._location;
        return o0;
    }

    /** getMessage()Ljava/lang/String; */
    public static Object getMessage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) self).$parent$getMessage();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "N/A";
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self).getLocation();
                    o2 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self).getMessageSuffix();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    i4 = 100;
                    ((api.java.lang.StringBuilder) o3).$init(i4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.java.lang.StringBuilder) o3).append(o2);
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i0 = 10;
                    ((api.java.lang.StringBuilder) o3).append$3(i0);
                    o0 = " at ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.com.fasterxml.jackson.core.JsonLocation) o1).$toString();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 9:
                    return o0;
            }
        }
    }

    /** getMessageSuffix()Ljava/lang/String; */
    public static Object getMessageSuffix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getOriginalMessage()Ljava/lang/String; */
    public static Object getOriginalMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.lang.Throwable) self).$parent$getMessage();
        return o0;
    }

    /** getProcessor()Ljava/lang/Object; */
    public static Object getProcessor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.core.JsonProcessingException) self).getMessage();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
