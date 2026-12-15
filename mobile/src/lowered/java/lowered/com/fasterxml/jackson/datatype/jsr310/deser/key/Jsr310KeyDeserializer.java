package lowered.com.fasterxml.jackson.datatype.jsr310.deser.key;

/** Jsr310KeyDeserializer.java (com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) */
public abstract class Jsr310KeyDeserializer {

    /** deserialize(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object deserialize(String arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.KeyDeserializer) self).$init();
        return;
    }

    /** _handleDateTimeException(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Class;Ljava/time/DateTimeException;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _handleDateTimeException(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "Failed to deserialize %s: (%s) %s";
                        o1 = ((api.java.lang.Class) arg2).getName();
                        o2 = ((api.java.lang.Object) arg3).$getClass();
                        o2 = ((api.java.lang.Class) o2).getName();
                        o3 = ((api.java.lang.Throwable) arg3).getMessage();
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleWeirdKey(arg2, arg4, o0, o1);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    ((api.java.lang.Throwable) arg1).initCause(arg3);
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.fromUnexpectedIOE(arg1);
                    throw (Throwable) arg1;
                case 7:
                    ((api.java.lang.Throwable) arg1).initCause(arg3);
                    throw (Throwable) arg1;
            }
        }
    }

    /** deserializeKey(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeKey(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.datatype.jsr310.deser.key.Jsr310KeyDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }
}
