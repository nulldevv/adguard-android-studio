package lowered.com.fasterxml.jackson.databind.deser;

/** DefaultDeserializationContext.java (com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) */
public abstract class DefaultDeserializationContext {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/List; */
    public Object _objectIdResolvers;
    /** Ljava/util/LinkedHashMap; */
    public transient Object _objectIds;

    /** createDummyInstance(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public abstract Object createDummyInstance(Object arg1);

    /** createInstance(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public abstract Object createInstance(Object arg1, Object arg2, Object arg3);

    /** with(Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;)Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public abstract Object with(Object arg1);

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext;Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init$2(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/InjectableValues;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init$3(arg1, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/deser/DeserializerCache;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.DeserializationContext) self).$init(arg1, arg2);
        return;
    }

    /** _unwrapAndDeserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _unwrapAndDeserialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).findRootName(arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3};
                    o3 = "Current token not START_OBJECT (needed to unwrap root name %s), but %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportWrongTokenException$2(arg2, o2, o3, o1);
                case 2:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o2 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o1 == o2) { block = 4; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    o3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3};
                    o3 = "Current token not FIELD_NAME (to contain expected root name %s), but %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportWrongTokenException$2(arg2, o2, o3, o1);
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    i2 = ((api.java.lang.String) o0).$equals(o1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o1);
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    o4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
                    o3 = "Root name (%s) does not match expected (%s) for type %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportPropertyInputMismatch$2(arg2, o1, o3, o2);
                case 6:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, self);
                    block = 9; continue;
                case 8:
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, self, arg4);
                case 9:
                    arg4 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (arg4 == o1) { block = 11; continue; }
                case 10:
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg4, (api.java.lang.Object) arg1};
                    arg4 = "Current token not END_OBJECT (to match wrapper object with root name %s), but %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) self).reportWrongTokenException$2(arg2, o1, arg4, arg1);
                case 11:
                    return arg3;
            }
        }
    }

    /** checkUnresolvedObjectId()V */
    public static void checkUnresolvedObjectId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIds;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).isEnabled$2(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIds;
                    o0 = ((api.java.util.LinkedHashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.class);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o2).hasReferringProperties();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self).tryToResolveUnresolvedObjectId(o2);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self).getParser();
                    o4 = "Unresolved forward references for: ";
                    ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) o1).$init(o3, o4);
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o2).getKey();
                    o3 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) o3).key;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o2).referringProperties();
                case 13:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring.class);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring) o4).getBeanType();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId$Referring) o4).getLocation();
                    ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) o1).addUnresolvedId(o3, o5, o4);
                    block = 13; continue;
                case 15:
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    throw (Throwable) o1;
            }
        }
    }

    /** copy()Lcom/fasterxml/jackson/databind/deser/DefaultDeserializationContext; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = "DefaultDeserializationContext sub-class not overriding copy()";
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** createReadableObjectId(Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey;)Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId; */
    public static Object createReadableObjectId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) o0).$init(arg1);
        return o0;
    }

    /** deserializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object deserializerInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    block = 15; continue;
                case 4:
                    i1 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.JsonDeserializer$None.class;
                    if (arg2 == o1) { block = 19; continue; }
                case 6:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    o1 = api.com.fasterxml.jackson.databind.JsonDeserializer.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 18; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).deserializerInstance(o0, arg1, arg2);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    block = 15; continue;
                case 14:
                    arg2 = o0;
                case 15:
                    iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer ? 1 : 0);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer) arg1).resolve(self);
                case 17:
                    return arg2;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected Class<JsonDeserializer>";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 19:
                    return o0;
                case 20:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned deserializer definition of type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected type JsonDeserializer or Class<JsonDeserializer> instead";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findObjectId(Ljava/lang/Object;Lcom/fasterxml/jackson/annotation/ObjectIdGenerator;Lcom/fasterxml/jackson/annotation/ObjectIdResolver;)Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId; */
    public static Object findObjectId(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator) arg2).key(arg1);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIds;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg2).$init();
                    ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIds = arg2;
                    block = 6; continue;
                case 4:
                    arg2 = ((api.java.util.LinkedHashMap) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId.class);
                    if (arg2 == null) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIdResolvers;
                    if (arg2 != null) { block = 8; continue; }
                case 7:
                    arg2 = api.java.util.ArrayList.$allocate();
                    i1 = 8;
                    ((api.java.util.ArrayList) arg2).$init(i1);
                    ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIdResolvers = arg2;
                    block = 12; continue;
                case 8:
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.annotation.ObjectIdResolver.class);
                    i2 = ((api.com.fasterxml.jackson.annotation.ObjectIdResolver) o1).canUseFor(arg3);
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    o0 = o1;
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.annotation.ObjectIdResolver) arg3).newForDeserialization(self);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIdResolvers;
                    ((api.java.util.List) arg2).add(o0);
                case 14:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self).createReadableObjectId(arg1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).setResolver(o0);
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._objectIds;
                    ((api.java.util.AbstractMap) arg3).put(arg1, arg2);
                    return arg2;
            }
        }
    }

    /** keyDeserializerInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object keyDeserializerInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.KeyDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                    block = 15; continue;
                case 4:
                    i1 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.KeyDeserializer$None.class;
                    if (arg2 == o1) { block = 19; continue; }
                case 6:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    o1 = api.com.fasterxml.jackson.databind.KeyDeserializer.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 18; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).keyDeserializerInstance(o0, arg1, arg2);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                    block = 15; continue;
                case 14:
                    arg2 = o0;
                case 15:
                    iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer ? 1 : 0);
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer) arg1).resolve(self);
                case 17:
                    return arg2;
                case 18:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected Class<KeyDeserializer>";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 19:
                    return o0;
                case 20:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned key deserializer definition of type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected type KeyDeserializer or Class<KeyDeserializer> instead";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** readRootValue(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonDeserializer;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object readRootValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) self)._config;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).useRootWrapping();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DefaultDeserializationContext) self)._unwrapAndDeserialize(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, self);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, self, arg4);
                    return arg1;
            }
        }
    }

    /** tryToResolveUnresolvedObjectId(Lcom/fasterxml/jackson/databind/deser/impl/ReadableObjectId;)Z */
    public static int tryToResolveUnresolvedObjectId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg1).tryToResolveUnresolved(self);
        return iA1;
    }
}
