package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer */
public abstract class DelegatingDeserializer {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegatee;

    /** newDelegatingInstance(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public abstract Object newDelegatingInstance(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg1).handledType();
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee = arg1;
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).handledType();
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o1, arg2, o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
                    if (arg1 != arg2) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self).newDelegatingInstance(arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
        return arg1;
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, arg3);
        return arg1;
    }

    /** findBackReference(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findBackReference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).findBackReference(arg1);
        return arg1;
    }

    /** getDelegatee()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getDelegatee(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getEmptyValue(arg1);
        return arg1;
    }

    /** getKnownPropertyNames()Ljava/util/Collection; */
    public static Object getKnownPropertyNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getKnownPropertyNames();
        return o0;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getNullAccessPattern();
        return o0;
    }

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getNullValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getNullValue(arg1);
        return arg1;
    }

    /** getObjectIdReader()Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public static Object getObjectIdReader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
        return o0;
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        i0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).isCachable();
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).logicalType();
        return o0;
    }

    /** replaceDelegatee(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object replaceDelegatee(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self).newDelegatingInstance(arg1);
                    return arg1;
            }
        }
    }

    /** resolve(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer) o0).resolve(arg1);
                case 2:
                    return;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer) self)._delegatee;
        arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).supportsUpdate(arg1);
        return arg1;
    }
}
