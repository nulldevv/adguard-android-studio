package lowered.com.fasterxml.jackson.databind.cfg;

/** MapperBuilder.java (com.fasterxml.jackson.databind.cfg.MapperBuilder) */
public final class MapperBuilder {
    /** Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public Object _mapper;

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper = arg1;
        return;
    }

    /** findModules()Ljava/util/List; */
    public static Object findModules() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.MapperBuilder.findModules(o0);
        return o0;
    }

    /** findModules(Ljava/lang/ClassLoader;)Ljava/util/List; */
    public static Object findModules$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.com.fasterxml.jackson.databind.Module.class;
                    arg1 = api.com.fasterxml.jackson.databind.cfg.MapperBuilder.secureGetServiceLoader(o1, arg1);
                    arg1 = ((api.java.util.ServiceLoader) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.Module.class);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** secureGetServiceLoader(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader; */
    public static Object secureGetServiceLoader(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.getSecurityManager();
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.java.util.ServiceLoader.load(arg1);
                    block = 4; continue;
                case 3:
                    arg1 = api.java.util.ServiceLoader.load(arg1, arg2);
                case 4:
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.cfg.MapperBuilder$1.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder$1) o0).$init(arg2, arg1);
                    arg1 = api.java.security.AccessController.doPrivileged(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ServiceLoader.class);
                    return arg1;
            }
        }
    }

    /** _this()Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object _this(Object self) throws Throwable {
        return self;
    }

    /** accessorNaming(Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy$Provider;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object accessorNaming(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$Provider) arg1).$init();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setAccessorNaming(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object activateDefaultTyping(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).activateDefaultTyping(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object activateDefaultTyping$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).activateDefaultTyping(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** activateDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object activateDefaultTyping$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).activateDefaultTyping(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** activateDefaultTypingAsProperty(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object activateDefaultTypingAsProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).activateDefaultTypingAsProperty(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** addHandler(Lcom/fasterxml/jackson/databind/deser/DeserializationProblemHandler;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object addHandler(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).addHandler(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** addMixIn(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object addMixIn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).addMixIn(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** addModule(Lcom/fasterxml/jackson/databind/Module;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object addModule(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).registerModule(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** addModules(Ljava/lang/Iterable;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object addModules(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.Module.class);
                    ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self).addModule(o0);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** addModules([Lcom/fasterxml/jackson/databind/Module;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object addModules$2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self).addModule(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** annotationIntrospector(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object annotationIntrospector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setAnnotationIntrospector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** build()Lcom/fasterxml/jackson/databind/ObjectMapper; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        return o0;
    }

    /** clearProblemHandlers()Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object clearProblemHandlers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).clearProblemHandlers();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return o0;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$2(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/JsonParser$Feature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$3(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/StreamReadFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        arg1 = ((api.com.fasterxml.jackson.core.StreamReadFeature) arg1).mappedFeature();
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$3(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/StreamWriteFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        arg1 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) arg1).mappedFeature();
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$2(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/databind/DeserializationFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$5(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$4(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/databind/MapperFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$6(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/databind/SerializationFeature;Z)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object configure$7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).configure$5(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** constructorDetector(Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object constructorDetector(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setConstructorDetector(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** deactivateDefaultTyping()Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object deactivateDefaultTyping(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).deactivateDefaultTyping();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return o0;
    }

    /** defaultBase64Variant(Lcom/fasterxml/jackson/core/Base64Variant;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultBase64Variant(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setBase64Variant(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultDateFormat(Ljava/text/DateFormat;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultDateFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDateFormat(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultLeniency(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultLeniency(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultLeniency(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultLocale(Ljava/util/Locale;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setLocale(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultMergeable(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultMergeable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultMergeable(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultPrettyPrinter(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultPrettyPrinter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultPrettyPrinter(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultPropertyInclusion(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultSetterInfo(Lcom/fasterxml/jackson/annotation/JsonSetter$Value;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultSetterInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultSetterInfo(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** defaultTimeZone(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object defaultTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setTimeZone(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** disable([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).disable(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** disable([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).disable$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** disable([Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o2 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$4(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o2 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$5(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable$3(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** disable([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).disable$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** disable([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object disable$7(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).disable$5(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).enable(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** enable([Lcom/fasterxml/jackson/core/JsonParser$Feature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).enable$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** enable([Lcom/fasterxml/jackson/core/StreamReadFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$3(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o2 = ((api.com.fasterxml.jackson.core.StreamReadFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonParser$Feature[] {(api.com.fasterxml.jackson.core.JsonParser$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable$2(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/core/StreamWriteFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$4(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    o2 = ((api.com.fasterxml.jackson.core.StreamWriteFeature) o2).mappedFeature();
                    o2 = new api.com.fasterxml.jackson.core.JsonGenerator$Feature[] {(api.com.fasterxml.jackson.core.JsonGenerator$Feature) o2};
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/databind/DeserializationFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$5(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable$3(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** enable([Lcom/fasterxml/jackson/databind/MapperFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$6(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).enable$4(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** enable([Lcom/fasterxml/jackson/databind/SerializationFeature;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object enable$7(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
                    ((api.com.fasterxml.jackson.databind.ObjectMapper) o3).enable$5(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
                    return arg1;
            }
        }
    }

    /** filterProvider(Lcom/fasterxml/jackson/databind/ser/FilterProvider;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object filterProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setFilterProvider(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** findAndAddModules()Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object findAndAddModules(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.MapperBuilder.findModules();
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self).addModules(o0);
        return o0;
    }

    /** handlerInstantiator(Lcom/fasterxml/jackson/databind/cfg/HandlerInstantiator;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object handlerInstantiator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setHandlerInstantiator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** injectableValues(Lcom/fasterxml/jackson/databind/InjectableValues;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object injectableValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setInjectableValues(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonGenerator$Feature;)Z */
    public static int isEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).isEnabled$3(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/core/JsonParser$Feature;)Z */
    public static int isEnabled$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).isEnabled$2(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/DeserializationFeature;)Z */
    public static int isEnabled$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).isEnabled(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public static int isEnabled$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).isEnabled$4(arg1);
        return iA1;
    }

    /** isEnabled(Lcom/fasterxml/jackson/databind/SerializationFeature;)Z */
    public static int isEnabled$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        iA1 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).isEnabled$5(arg1);
        return iA1;
    }

    /** nodeFactory(Lcom/fasterxml/jackson/databind/node/JsonNodeFactory;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object nodeFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setNodeFactory(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** polymorphicTypeValidator(Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object polymorphicTypeValidator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setPolymorphicTypeValidator(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** propertyNamingStrategy(Lcom/fasterxml/jackson/databind/PropertyNamingStrategy;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object propertyNamingStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setPropertyNamingStrategy(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** registerSubtypes(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object registerSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).registerSubtypes(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** registerSubtypes([Lcom/fasterxml/jackson/databind/jsontype/NamedType;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object registerSubtypes$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).registerSubtypes$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** registerSubtypes([Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object registerSubtypes$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).registerSubtypes$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** serializationInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object serializationInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setSerializationInclusion(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** serializerFactory(Lcom/fasterxml/jackson/databind/ser/SerializerFactory;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object serializerFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setSerializerFactory(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** setDefaultTyping(Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object setDefaultTyping(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setDefaultTyping(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** streamFactory()Lcom/fasterxml/jackson/core/TokenStreamFactory; */
    public static Object streamFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        o0 = ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).tokenStreamFactory();
        return o0;
    }

    /** subtypeResolver(Lcom/fasterxml/jackson/databind/jsontype/SubtypeResolver;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object subtypeResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setSubtypeResolver(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** typeFactory(Lcom/fasterxml/jackson/databind/type/TypeFactory;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object typeFactory(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setTypeFactory(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** visibility(Lcom/fasterxml/jackson/annotation/PropertyAccessor;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object visibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setVisibility(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }

    /** visibility(Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;)Lcom/fasterxml/jackson/databind/cfg/MapperBuilder; */
    public static Object visibility$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._mapper;
        ((api.com.fasterxml.jackson.databind.ObjectMapper) o0).setVisibility(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperBuilder) self)._this();
        return arg1;
    }
}
