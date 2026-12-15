package lowered.com.fasterxml.jackson.databind.$module;

/** SimpleModule.java (com.fasterxml.jackson.databind.module.SimpleModule) */
public final class SimpleModule {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/module/SimpleAbstractTypeResolver; */
    public Object _abstractTypes;
    /** Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier; */
    public Object _deserializerModifier;
    /** Lcom/fasterxml/jackson/databind/module/SimpleDeserializers; */
    public Object _deserializers;
    /** Lcom/fasterxml/jackson/databind/module/SimpleKeyDeserializers; */
    public Object _keyDeserializers;
    /** Lcom/fasterxml/jackson/databind/module/SimpleSerializers; */
    public Object _keySerializers;
    /** Ljava/util/HashMap; */
    public Object _mixins;
    public String _name;
    /** Lcom/fasterxml/jackson/databind/PropertyNamingStrategy; */
    public Object _namingStrategy;
    /** Lcom/fasterxml/jackson/databind/ser/BeanSerializerModifier; */
    public Object _serializerModifier;
    /** Lcom/fasterxml/jackson/databind/module/SimpleSerializers; */
    public Object _serializers;
    /** Ljava/util/LinkedHashSet; */
    public Object _subtypes;
    /** Lcom/fasterxml/jackson/databind/module/SimpleValueInstantiators; */
    public Object _valueInstantiators;
    /** Lcom/fasterxml/jackson/core/Version; */
    public Object _version;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.Module) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy = o0;
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.databind.$module.SimpleModule.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "SimpleModule-";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = api.java.lang.System.identityHashCode(self);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                case 3:
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._name = o0;
                    o0 = api.com.fasterxml.jackson.core.Version.unknownVersion();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._version = o0;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/core/Version;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.Module) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy = o0;
        o0 = ((api.com.fasterxml.jackson.core.Version) arg1).getArtifactId();
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._name = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._version = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.Version.unknownVersion();
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/Version;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.Module) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy = o0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._name = arg1;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._version = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/Version;Ljava/util/List;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(arg1, arg2, o0, arg3);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/Version;Ljava/util/Map;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/Version;Ljava/util/Map;Ljava/util/List;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.Module) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy = o0;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._name = arg1;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._version = arg2;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.$module.SimpleDeserializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) arg1).$init(arg3);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = arg1;
                case 2:
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.$module.SimpleSerializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) arg1).$init(arg4);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = arg1;
                case 4:
                    return;
            }
        }
    }

    /** _checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V */
    public static void _checkNotNull(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass `null` as %s";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg2 = api.java.lang.String.format(o0, arg2);
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** addAbstractTypeMapping(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addAbstractTypeMapping(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "abstract type to map";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "concrete type to map to";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleAbstractTypeResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleAbstractTypeResolver) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes;
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleAbstractTypeResolver) o0).addMapping(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = arg1;
                    return self;
            }
        }
    }

    /** addDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type to register deserializer for";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "deserializer";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleDeserializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) o0).addDeserializer(arg1, arg2);
                    return self;
            }
        }
    }

    /** addKeyDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/KeyDeserializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addKeyDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type to register key deserializer for";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "key deserializer";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleKeyDeserializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleKeyDeserializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleKeyDeserializers) o0).addDeserializer(arg1, arg2);
                    return self;
            }
        }
    }

    /** addKeySerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addKeySerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type to register key serializer for";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "key serializer";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleSerializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).addSerializer(arg1, arg2);
                    return self;
            }
        }
    }

    /** addSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "serializer";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleSerializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).addSerializer(arg1);
                    return self;
            }
        }
    }

    /** addSerializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addSerializer$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type to register serializer for";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "serializer";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleSerializers.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleSerializers) o0).addSerializer(arg1, arg2);
                    return self;
            }
        }
    }

    /** addValueInstantiator(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object addValueInstantiator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "class to register value instantiator for";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "value instantiator";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.$module.SimpleValueInstantiators.$allocate();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleValueInstantiators) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators;
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleValueInstantiators) o0).addValueInstantiator(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = arg1;
                    return self;
            }
        }
    }

    /** getModuleName()Ljava/lang/String; */
    public static Object getModuleName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._name;
        return o0;
    }

    /** getTypeId()Ljava/lang/Object; */
    public static Object getTypeId(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.databind.$module.SimpleModule.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.Module) self).$parent$getTypeId();
                    return o0;
            }
        }
    }

    /** registerSubtypes(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object registerSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
                case 2:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o1 = "subtype to register";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(o0, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    o2 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).$init(o0);
                    ((api.java.util.AbstractCollection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    return self;
            }
        }
    }

    /** registerSubtypes([Lcom/fasterxml/jackson/databind/jsontype/NamedType;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object registerSubtypes$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = "subtype to register";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(o2, o3);
                    o3 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    ((api.java.util.AbstractCollection) o3).add(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return self;
            }
        }
    }

    /** registerSubtypes([Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object registerSubtypes$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes = o0;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = "subtype to register";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(o2, o3);
                    o3 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    o4 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o4).$init(o2);
                    ((api.java.util.AbstractCollection) o3).add(o4);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return self;
            }
        }
    }

    /** setAbstractTypes(Lcom/fasterxml/jackson/databind/module/SimpleAbstractTypeResolver;)V */
    public static void setAbstractTypes(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes = arg1;
        return;
    }

    /** setDeserializerModifier(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object setDeserializerModifier(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier = arg1;
        return self;
    }

    /** setDeserializers(Lcom/fasterxml/jackson/databind/module/SimpleDeserializers;)V */
    public static void setDeserializers(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers = arg1;
        return;
    }

    /** setKeyDeserializers(Lcom/fasterxml/jackson/databind/module/SimpleKeyDeserializers;)V */
    public static void setKeyDeserializers(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers = arg1;
        return;
    }

    /** setKeySerializers(Lcom/fasterxml/jackson/databind/module/SimpleSerializers;)V */
    public static void setKeySerializers(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers = arg1;
        return;
    }

    /** setMixInAnnotation(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object setMixInAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "target type";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg1, o0);
                    o0 = "mixin class";
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._checkNotNull(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins;
                    ((api.java.util.HashMap) o0).put(arg1, arg2);
                    return self;
            }
        }
    }

    /** setNamingStrategy(Lcom/fasterxml/jackson/databind/PropertyNamingStrategy;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object setNamingStrategy(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy = arg1;
        return self;
    }

    /** setSerializerModifier(Lcom/fasterxml/jackson/databind/ser/BeanSerializerModifier;)Lcom/fasterxml/jackson/databind/module/SimpleModule; */
    public static Object setSerializerModifier(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier = arg1;
        return self;
    }

    /** setSerializers(Lcom/fasterxml/jackson/databind/module/SimpleSerializers;)V */
    public static void setSerializers(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers = arg1;
        return;
    }

    /** setValueInstantiators(Lcom/fasterxml/jackson/databind/module/SimpleValueInstantiators;)V */
    public static void setValueInstantiators(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators = arg1;
        return;
    }

    /** setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V */
    public static void setupModule(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializers;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addSerializers(o0);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializers;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addDeserializers(o0);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keySerializers;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addKeySerializers(o0);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._keyDeserializers;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addKeyDeserializers(o0);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._abstractTypes;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addAbstractTypeResolver(o0);
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._valueInstantiators;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addValueInstantiators(o0);
                case 12:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._deserializerModifier;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addBeanDeserializerModifier(o0);
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._serializerModifier;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).addBeanSerializerModifier(o0);
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    if (o0 == null) { block = 19; continue; }
                case 17:
                    i0 = ((api.java.util.AbstractCollection) o0).size();
                    if (i0 <= 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._subtypes;
                    i1 = ((api.java.util.AbstractCollection) o0).size();
                    o1 = new api.com.fasterxml.jackson.databind.jsontype.NamedType[i1];
                    o0 = ((api.java.util.AbstractCollection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsontype.NamedType[].class);
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).registerSubtypes(o0);
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._namingStrategy;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).setNamingStrategy(o0);
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._mixins;
                    if (o0 == null) { block = 25; continue; }
                case 22:
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 23:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    ((api.com.fasterxml.jackson.databind.Module$SetupContext) arg1).setMixInAnnotations(o2, o1);
                    block = 23; continue;
                case 25:
                    return;
            }
        }
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleModule) self)._version;
        return o0;
    }
}
