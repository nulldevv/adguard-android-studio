package lowered.com.fasterxml.jackson.databind.exc;

/** com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException */
public final class UnrecognizedPropertyException {
    public static final long serialVersionUID = 1L;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Class;Ljava/lang/String;Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Class;Ljava/lang/String;Ljava/util/Collection;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self).$init(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** from(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Object;Ljava/lang/String;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/exc/UnrecognizedPropertyException; */
    public static Object from(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                case 2:
                    o5 = o0;
                    block = 4; continue;
                case 3:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    block = 2; continue;
                case 4:
                    o0 = ((api.java.lang.Class) o5).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o0};
                    o1 = "Unrecognized field \"%s\" (class %s), not marked as ignorable";
                    o3 = api.java.lang.String.format(o1, o0);
                    o0 = api.com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException.$allocate();
                    o4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentLocation();
                    o1 = o0;
                    o2 = arg1;
                    o6 = arg3;
                    o7 = arg4;
                    ((api.com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).prependPath(arg2, arg3);
                    return o0;
            }
        }
    }
}
