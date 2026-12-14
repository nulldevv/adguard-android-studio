package lowered.com.fasterxml.jackson.databind.$module;

/** com.fasterxml.jackson.databind.module.SimpleDeserializers */
public final class SimpleDeserializers {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/HashMap; */
    public Object _classMappings;
    public boolean _hasEnumDeserializer;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.deser.Deserializers$Base) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._hasEnumDeserializer = i0;
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.deser.Deserializers$Base) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._hasEnumDeserializer = i0;
        ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self).addDeserializers(arg1);
        return;
    }

    /** _find(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _find(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o1).$init(arg1);
                    arg1 = ((api.java.util.HashMap) o0).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
            }
        }
    }

    /** addDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void addDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings = o1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    ((api.java.util.HashMap) o1).put(o0, arg2);
                    arg2 = api.java.lang.Enum.class;
                    if (arg1 != arg2) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._hasEnumDeserializer = iA1;
                case 4:
                    return;
            }
        }
    }

    /** addDeserializers(Ljava/util/Map;)V */
    public static void addDeserializers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Class.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self).addDeserializer(o1, o0);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** findArrayDeserializer(Lcom/fasterxml/jackson/databind/type/ArrayType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findArrayDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findBeanDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findBeanDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findCollectionDeserializer(Lcom/fasterxml/jackson/databind/type/CollectionType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findCollectionDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findCollectionLikeDeserializer(Lcom/fasterxml/jackson/databind/type/CollectionLikeType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findCollectionLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findEnumDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findEnumDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg3).$init(arg1);
                    arg2 = ((api.java.util.HashMap) arg2).get(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (arg2 != null) { block = 6; continue; }
                case 3:
                    iA3 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._hasEnumDeserializer;
                    if (iA3 == 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.lang.Class) arg1).isEnum();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    arg2 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    arg3 = api.java.lang.Enum.class;
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg2).$init(arg3);
                    arg1 = ((api.java.util.HashMap) arg1).get(arg2);
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                case 6:
                    return arg2;
            }
        }
    }

    /** findMapDeserializer(Lcom/fasterxml/jackson/databind/type/MapType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findMapDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findMapLikeDeserializer(Lcom/fasterxml/jackson/databind/type/MapLikeType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findMapLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findReferenceDeserializer(Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findReferenceDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._find(arg1);
        return arg1;
    }

    /** findTreeNodeDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findTreeNodeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg3 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) arg3).$init(arg1);
                    arg1 = ((api.java.util.HashMap) arg2).get(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
            }
        }
    }

    /** hasDeserializerFor(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Z */
    public static int hasDeserializerFor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.$module.SimpleDeserializers) self)._classMappings;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(arg2);
                    iA1 = ((api.java.util.HashMap) arg1).containsKey(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
