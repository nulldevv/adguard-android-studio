package lowered.com.fasterxml.jackson.databind.deser.std;

/** ContainerDeserializerBase.java (com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) */
public abstract class ContainerDeserializerBase {
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _containerType;
    /** Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public Object _nullProvider;
    public boolean _skipNullValues;
    /** Ljava/lang/Boolean; */
    public Object _unwrapSingle;

    /** getContentDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public abstract Object getContentDeserializer();

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init(arg1, o0, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider = arg2;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg2);
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/ContainerDeserializerBase;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._nullProvider;
        o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._unwrapSingle;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).$init$2(arg1, o0, o1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/std/ContainerDeserializerBase;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;Ljava/lang/Boolean;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._containerType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) arg1)._containerType;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._nullProvider = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._unwrapSingle = arg3;
        iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg2);
        ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._skipNullValues = iA1;
        return;
    }

    /** findBackReference(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findBackReference(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).getContentDeserializer();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).findBackReference(arg1);
                    return arg1;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o1};
                    o1 = "Cannot handle managed/back reference \'%s\': type: container deserializer of type %s returned null for \'getContentDeserializer()\'";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getContentType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getContentType();
                    return o0;
            }
        }
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).getValueInstantiator();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDefault();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self).getValueType();
                    o2 = "Cannot create empty instance of %s, no default Creator";
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = api.java.lang.String.format(o2, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, o2);
                case 3:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    o0 = caughtError;
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsMappingException(arg1, o0);
                    return arg1;
            }
        }
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase) self)._containerType;
        return o0;
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.TRUE;
        return arg1;
    }

    /** wrapAndThrow(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object wrapAndThrow(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
                case 6:
                    o0 = "N/A";
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.nonNull(arg3, o0);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
                    throw (Throwable) arg1;
            }
        }
    }
}
