package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD */
public final class StdKeyDeserializer$DelegatingKD {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegate;
    /** Ljava/lang/Class; */
    public Object _keyClass;

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.KeyDeserializer) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._keyClass = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._delegate = arg2;
        return;
    }

    /** deserializeKey(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeKey(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getParser();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(o1, arg2);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeString(arg1);
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser();
                        ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                        o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._delegate;
                        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(o0, arg2);
                        if (o0 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        return o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._keyClass;
                        o1 = "not a valid representation";
                        i2 = 0;
                        o2 = null;
                        o2 = new api.java.lang.Object[i2];
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o0, arg1, o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    o0 = caughtError;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._keyClass;
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "not a valid representation: %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o1, arg1, o2, o0);
                    return arg1;
            }
        }
    }

    /** getKeyClass()Ljava/lang/Class; */
    public static Object getKeyClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$DelegatingKD) self)._keyClass;
        return o0;
    }
}
