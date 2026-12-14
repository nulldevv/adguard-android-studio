package lowered.com.fasterxml.jackson.databind.exc;

/** com.fasterxml.jackson.databind.exc.InvalidNullException */
public final class InvalidNullException {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _propertyName;

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/String;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getParser();
        ((api.com.fasterxml.jackson.databind.exc.MismatchedInputException) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.exc.InvalidNullException) self)._propertyName = arg3;
        return;
    }

    /** from(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/exc/InvalidNullException; */
    public static Object from(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<UNKNOWN>";
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.quotedOr(arg2, o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Invalid `null` value encountered for property %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    o1 = api.com.fasterxml.jackson.databind.exc.InvalidNullException.$allocate();
                    ((api.com.fasterxml.jackson.databind.exc.InvalidNullException) o1).$init(arg1, o0, arg2);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.exc.MismatchedInputException) o1).setTargetType(arg3);
                case 2:
                    return o1;
            }
        }
    }

    /** getPropertyName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getPropertyName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.exc.InvalidNullException) self)._propertyName;
        return o0;
    }
}
