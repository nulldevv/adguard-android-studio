package lowered.com.fasterxml.jackson.databind.deser.std;

/** StdKeyDeserializer.java (com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) */
public final class StdKeyDeserializer$EnumKD {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public Object _byNameResolver;
    /** Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public Object _byToStringResolver;
    /** Ljava/lang/Enum; */
    public Object _enumDefaultValue;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public Object _factory;

    /** <init>(Lcom/fasterxml/jackson/databind/util/EnumResolver;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).getEnumClass();
        i1 = -1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self).$init(i1, o0);
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._byNameResolver = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._factory = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) arg1).getDefaultValue();
        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._enumDefaultValue = arg1;
        return;
    }

    /** _getToStringResolver(Lcom/fasterxml/jackson/databind/DeserializationContext;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object _getToStringResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._byToStringResolver;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                        o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._byNameResolver;
                        o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).getEnumClass();
                        o0 = api.com.fasterxml.jackson.databind.util.EnumResolver.constructUsingToString(arg1, o0);
                        ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._byToStringResolver = o0;
                        bridge.Runtime.unlock(self);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    throw (Throwable) arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** _parse(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object _parse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._factory;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).call1(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    api.com.fasterxml.jackson.databind.util.ClassUtil.unwrapAndThrowAsIAE(o0);
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_ENUMS_USING_TO_STRING;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._getToStringResolver(arg2);
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._byNameResolver;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).findEnum(arg1);
                    if (o1 != null) { block = 13; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._enumDefaultValue;
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer$EnumKD) self)._enumDefaultValue;
                    block = 13; continue;
                case 11:
                    o2 = api.com.fasterxml.jackson.databind.DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL;
                    i2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o2);
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializer) self)._keyClass;
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumResolver) o0).getEnumIds();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "not one of the values accepted for Enum class: %s";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdKey(o1, arg1, o2, o0);
                    return arg1;
                case 13:
                    return o1;
            }
        }
    }
}
