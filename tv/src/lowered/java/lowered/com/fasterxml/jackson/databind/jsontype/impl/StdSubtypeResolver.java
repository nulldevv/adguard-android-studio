package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** StdSubtypeResolver.java (com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) */
public final class StdSubtypeResolver {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/LinkedHashSet; */
    public Object _registeredSubtypes;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) self).$init();
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/jsontype/impl/StdSubtypeResolver;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) self).$init();
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) arg1)._registeredSubtypes;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes = arg1;
                    return;
            }
        }
    }

    /** _collectAndResolve(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/jsontype/NamedType;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Ljava/util/HashMap;)V */
    public static void _collectAndResolve(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).hasName();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg4).findTypeName(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o1).$init(arg2, o0);
                    arg2 = o1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o0).$init(o1);
                    i1 = ((api.java.util.HashMap) arg5).containsKey(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).hasName();
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.java.util.HashMap) arg5).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    iA1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg1).hasName();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    ((api.java.util.HashMap) arg5).put(o0, arg2);
                case 7:
                    return;
                case 8:
                    ((api.java.util.HashMap) arg5).put(o0, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg4).findSubtypes(arg1);
                    if (arg1 == null) { block = 13; continue; }
                case 9:
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA2 != 0) { block = 13; continue; }
                case 10:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 11:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg3, arg2);
                    o0 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    block = 11; continue;
                case 13:
                    return;
            }
        }
    }

    /** _collectAndResolveByTypeId(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/jsontype/NamedType;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/util/Set;Ljava/util/Map;)V */
    public static void _collectAndResolveByTypeId(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg3).getAnnotationIntrospector();
                    i1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).hasName();
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findTypeName(arg1);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).$init(arg2, o1);
                    arg2 = o2;
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).hasName();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).getName();
                    ((api.java.util.Map) arg5).put(o1, arg2);
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) arg2).getType();
                    iA2 = ((api.java.util.Set) arg4).add(arg2);
                    if (iA2 == 0) { block = 11; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSubtypes(arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    iA2 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA2 != 0) { block = 11; continue; }
                case 8:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 9:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg3, arg2);
                    o0 = self;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolveByTypeId(o1, o2, o3, o4, o5);
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** _combineNamedAndUnnamed(Ljava/lang/Class;Ljava/util/Set;Ljava/util/Map;)Ljava/util/Collection; */
    public static Object _combineNamedAndUnnamed(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.java.util.Map) arg3).values();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    arg3 = ((api.java.util.Map) arg3).values();
                    arg3 = ((api.java.util.Collection) arg3).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg3).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o1).getType();
                    ((api.java.util.Set) arg2).remove(o1);
                    block = 1; continue;
                case 3:
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 9; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class.class);
                    if (arg3 != arg1) { block = 8; continue; }
                case 6:
                    i1 = ((api.java.lang.Class) arg3).getModifiers();
                    i1 = api.java.lang.reflect.Modifier.isAbstract(i1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o1 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o1).$init(arg3);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 4; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** collectAndResolveSubtypesByClass(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/util/Collection; */
    public static Object collectAndResolveSubtypesByClass(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o7 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o7).$init();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg2).getRawType();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    o9 = ((api.java.util.AbstractCollection) o0).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) o9).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) o9).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    i0 = ((api.java.lang.Class) o8).isAssignableFrom(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o0);
                    o0 = self;
                    o3 = arg1;
                    o4 = o6;
                    o5 = o7;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    block = 2; continue;
                case 5:
                    o2 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg2).getRawType();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).$init(o0, o1);
                    o0 = self;
                    o1 = arg2;
                    o3 = arg1;
                    o4 = o6;
                    o5 = o7;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    arg1 = api.java.util.ArrayList.$allocate();
                    arg2 = ((api.java.util.HashMap) o7).values();
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** collectAndResolveSubtypesByClass(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/util/Collection; */
    public static Object collectAndResolveSubtypesByClass$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getRawType();
                    block = 3; continue;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                case 3:
                    o7 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o7).$init();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o8 = ((api.java.util.AbstractCollection) o0).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) o8).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) o8).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    i0 = ((api.java.lang.Class) arg3).isAssignableFrom(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o0);
                    o0 = self;
                    o3 = arg1;
                    o4 = o6;
                    o5 = o7;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    block = 5; continue;
                case 8:
                    if (arg2 == null) { block = 13; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o6).findSubtypes(arg2);
                    if (arg2 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).getType();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o0);
                    o0 = self;
                    o3 = arg1;
                    o4 = o6;
                    o5 = o7;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    block = 11; continue;
                case 13:
                    o2 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o2).$init(arg3, arg2);
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, arg3);
                    o0 = self;
                    o3 = arg1;
                    o4 = o6;
                    o5 = o7;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0)._collectAndResolve(o1, o2, o3, o4, o5);
                    arg1 = api.java.util.ArrayList.$allocate();
                    arg2 = ((api.java.util.HashMap) o7).values();
                    ((api.java.util.ArrayList) arg1).$init(arg2);
                    return arg1;
            }
        }
    }

    /** collectAndResolveSubtypesByTypeId(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/util/Collection; */
    public static Object collectAndResolveSubtypesByTypeId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg2).getRawType();
                    o7 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o7).$init();
                    o8 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o8).$init();
                    o3 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).$init(o0, o1);
                    o1 = self;
                    o2 = arg2;
                    o4 = arg1;
                    o5 = o7;
                    o6 = o8;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o1)._collectAndResolveByTypeId(o2, o3, o4, o5, o6);
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.java.util.AbstractCollection) arg2).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    i1 = ((api.java.lang.Class) o0).isAssignableFrom(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o1);
                    o1 = self;
                    o4 = arg1;
                    o5 = o7;
                    o6 = o8;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o1)._collectAndResolveByTypeId(o2, o3, o4, o5, o6);
                    block = 2; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._combineNamedAndUnnamed(o0, o7, o8);
                    return arg1;
            }
        }
    }

    /** collectAndResolveSubtypesByTypeId(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/util/Collection; */
    public static Object collectAndResolveSubtypesByTypeId$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    o7 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o7).$init();
                    o8 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o8).$init();
                    o3 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).$init(arg3, o1);
                    o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, arg3);
                    o1 = self;
                    o4 = arg1;
                    o5 = o7;
                    o6 = o8;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o1)._collectAndResolveByTypeId(o2, o3, o4, o5, o6);
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSubtypes(arg2);
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o0);
                    o1 = self;
                    o4 = arg1;
                    o5 = o7;
                    o6 = o8;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o1)._collectAndResolveByTypeId(o2, o3, o4, o5, o6);
                    block = 3; continue;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    if (arg2 == null) { block = 10; continue; }
                case 6:
                    arg2 = ((api.java.util.AbstractCollection) arg2).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.jsontype.NamedType.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    i0 = ((api.java.lang.Class) arg3).isAssignableFrom(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).getType();
                    o2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, o0);
                    o1 = self;
                    o4 = arg1;
                    o5 = o7;
                    o6 = o8;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o1)._collectAndResolveByTypeId(o2, o3, o4, o5, o6);
                    block = 7; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._combineNamedAndUnnamed(arg3, o7, o8);
                    return arg1;
            }
        }
    }

    /** copy()Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver.$allocate();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) o0).$init(self);
        return o0;
    }

    /** registerSubtypes(Ljava/util/Collection;)V */
    public static void registerSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).size();
                    o0 = new api.com.fasterxml.jackson.databind.jsontype.NamedType[i0];
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Class.class);
                    i3 = i1 + 1;
                    o4 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o4).$init(o2);
                    ((Object[]) o0)[i1] = o4;
                    i1 = i3;
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self).registerSubtypes(o0);
                    return;
            }
        }
    }

    /** registerSubtypes([Lcom/fasterxml/jackson/databind/jsontype/NamedType;)V */
    public static void registerSubtypes$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes = o0;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self)._registeredSubtypes;
                    ((api.java.util.AbstractCollection) o3).add(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** registerSubtypes([Ljava/lang/Class;)V */
    public static void registerSubtypes$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new api.com.fasterxml.jackson.databind.jsontype.NamedType[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o4 = ((Object[]) arg1)[i2];
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o3).$init(o4);
                    ((Object[]) o0)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdSubtypeResolver) self).registerSubtypes(o0);
                    return;
            }
        }
    }
}
