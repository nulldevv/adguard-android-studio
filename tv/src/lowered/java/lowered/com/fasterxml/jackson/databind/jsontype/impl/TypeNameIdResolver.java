package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** TypeNameIdResolver.java (com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) */
public final class TypeNameIdResolver {
    public boolean _caseInsensitive;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** Ljava/util/Map; */
    public Object _idToType;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object _typeToId;

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/HashMap;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self).$init(arg2, o0);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._config = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._typeToId = arg3;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._idToType = arg4;
        arg2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(arg2);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._caseInsensitive = iA1;
        return;
    }

    /** _defaultTypeId(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object _defaultTypeId(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    i0 = 46;
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(i0);
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                case 3:
                    return arg1;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Collection;ZZ)Lcom/fasterxml/jackson/databind/jsontype/impl/TypeNameIdResolver; */
    public static Object construct(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == arg5) { block = 20; continue; }
                case 1:
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
                    i1 = 0;
                    o1 = null;
                    block = 4; continue;
                case 3:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
                    i2 = 4;
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).$init(i2);
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o2);
                    if (arg3 == null) { block = 19; continue; }
                case 5:
                    arg3 = ((api.java.util.Collection) arg3).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) arg3).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o4 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    i5 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).hasName();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getName();
                    block = 10; continue;
                case 9:
                    o3 = api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver._defaultTypeId(o4);
                case 10:
                    if (arg4 == 0) { block = 12; continue; }
                case 11:
                    o5 = ((api.java.lang.Class) o4).getName();
                    ((api.java.util.concurrent.ConcurrentHashMap) o0).put(o5, o3);
                case 12:
                    if (arg5 == 0) { block = 6; continue; }
                case 13:
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o3 = ((api.java.lang.String) o3).toLowerCase();
                case 15:
                    o5 = ((api.java.util.HashMap) o1).get(o3);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.JavaType.class);
                    if (o5 == null) { block = 18; continue; }
                case 16:
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o5).getRawClass();
                    i5 = ((api.java.lang.Class) o4).isAssignableFrom(o5);
                    if (i5 == 0) { block = 18; continue; }
                case 17:
                    block = 6; continue;
                case 18:
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).constructType(o4);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    block = 6; continue;
                case 19:
                    arg3 = api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) arg3).$init(arg1, arg2, o0, o1);
                    return arg3;
                case 20:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** _typeFromId(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _typeFromId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._caseInsensitive;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).toLowerCase();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._idToType;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
            }
        }
    }

    /** getDescForKnownTypeIds()Ljava/lang/String; */
    public static Object getDescForKnownTypeIds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.TreeSet.$allocate();
                    ((api.java.util.TreeSet) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._idToType;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JavaType.class);
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).isConcrete();
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o2 = ((api.java.util.Map$Entry) o2).getKey();
                    ((api.java.util.TreeSet) o0).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    return o0;
            }
        }
    }

    /** getMechanism()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object getMechanism(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NAME;
        return o0;
    }

    /** idFromClass(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object idFromClass(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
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
                    o0 = ((api.java.lang.Class) arg1).getName();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._typeToId;
                    o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 8; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._typeFactory;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).constructType(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._config;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).isAnnotationProcessingEnabled();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).introspectClassAnnotations(arg1);
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o2).getAnnotationIntrospector();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findTypeName(o1);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver._defaultTypeId(arg1);
                    o1 = arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._typeToId;
                    ((api.java.util.concurrent.ConcurrentHashMap) arg1).put(o0, o1);
                case 8:
                    return o1;
            }
        }
    }

    /** idFromValue(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object idFromValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self).idFromClass(arg1);
        return arg1;
    }

    /** idFromValueAndType(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String; */
    public static Object idFromValueAndType(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self).idFromClass(arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self).idFromValue(arg1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.java.lang.Object) self).$getClass();
        o0 = ((api.java.lang.Class) o0).getName();
        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._idToType;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        o1 = "[%s; id-to-type=%s]";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** typeFromId(Lcom/fasterxml/jackson/databind/DatabindContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object typeFromId(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver) self)._typeFromId(arg2);
        return arg1;
    }
}
