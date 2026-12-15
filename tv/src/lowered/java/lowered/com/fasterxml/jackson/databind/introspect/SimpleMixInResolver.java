package lowered.com.fasterxml.jackson.databind.introspect;

/** SimpleMixInResolver.java (com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) */
public final class SimpleMixInResolver {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Map; */
    public Object _localMixIns;
    /** Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public Object _overrides;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns = arg2;
        return;
    }

    /** addLocalDefinition(Ljava/lang/Class;Ljava/lang/Class;)V */
    public static void addLocalDefinition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    o1 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o1).$init(arg1);
                    ((api.java.util.Map) o0).put(o1, arg2);
                    return;
            }
        }
    }

    /** copy()Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self).copy();
        return o0;
    }

    /** copy()Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver; */
    public static Object copy$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) o0).copy();
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = api.java.util.HashMap.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    ((api.java.util.HashMap) o1).$init(o2);
                case 6:
                    o2 = api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** findMixInClassFor(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object findMixInClassFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) o0).findMixInClassFor(arg1);
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(arg1);
                    arg1 = ((api.java.util.Map) o1).get(o0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                case 6:
                    return o0;
            }
        }
    }

    /** hasMixIns()Z */
    public static int hasMixIns(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.class);
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).hasMixIns();
                    return i0;
                case 5:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** localSize()I */
    public static int localSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.Map) o0).size();
                case 3:
                    return i0;
            }
        }
    }

    /** setLocalDefinitions(Ljava/util/Map;)V */
    public static void setLocalDefinitions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    ((api.java.util.HashMap) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    ((api.com.fasterxml.jackson.databind.type.ClassKey) o2).$init(o3);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 4; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns = o0;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns = arg1;
                case 8:
                    return;
            }
        }
    }

    /** withOverrides(Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._localMixIns;
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).$init(arg1, o1);
        return o0;
    }

    /** withoutLocalDefinitions()Lcom/fasterxml/jackson/databind/introspect/SimpleMixInResolver; */
    public static Object withoutLocalDefinitions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) self)._overrides;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).$init(o1, o2);
        return o0;
    }
}
