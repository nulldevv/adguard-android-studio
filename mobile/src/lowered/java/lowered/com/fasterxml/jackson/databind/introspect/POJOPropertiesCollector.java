package lowered.com.fasterxml.jackson.databind.introspect;

/** POJOPropertiesCollector.java (com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) */
public final class POJOPropertiesCollector {
    /** Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy; */
    public Object _accessorNaming;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _annotationIntrospector;
    /** Ljava/util/LinkedList; */
    public Object _anyGetterField;
    /** Ljava/util/LinkedList; */
    public Object _anyGetters;
    /** Ljava/util/LinkedList; */
    public Object _anySetterField;
    /** Ljava/util/LinkedList; */
    public Object _anySetters;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public Object _classDef;
    public boolean _collected;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** Ljava/util/LinkedList; */
    public Object _creatorProperties;
    /** Ljava/util/Map; */
    public Object _fieldRenameMappings;
    public boolean _forSerialization;
    /** Ljava/util/HashSet; */
    public Object _ignoredPropertyNames;
    /** Ljava/util/LinkedHashMap; */
    public Object _injectables;
    /** Ljava/util/LinkedList; */
    public Object _jsonKeyAccessors;
    /** Ljava/util/LinkedList; */
    public Object _jsonValueAccessors;
    /** Ljava/util/LinkedHashMap; */
    public Object _properties;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;
    public boolean _useAnnotations;
    /** Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public Object _visibilityChecker;

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;ZLcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._type = arg3;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef = arg4;
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isAnnotationProcessingEnabled();
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._useAnnotations = arg2;
                    oA2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector = oA2;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._useAnnotations = arg2;
                    oA2 = api.com.fasterxml.jackson.databind.AnnotationIntrospector.nopInstance();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector = oA2;
                case 3:
                    oA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultVisibilityChecker(oA2, arg4);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._visibilityChecker = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming = arg5;
                    return;
            }
        }
    }

    /** _anyIndexed(Ljava/util/Collection;)Z */
    public static int _anyIndexed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).getMetadata();
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).hasIndex();
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _checkRenameByField(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _checkRenameByField(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._fieldRenameMappings;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._propNameFromSimple(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.PropertyName.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
                case 3:
                    return arg1;
            }
        }
    }

    /** _findNamingStrategy()Lcom/fasterxml/jackson/databind/PropertyNamingStrategy; */
    public static Object _findNamingStrategy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findNamingStrategy(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getPropertyNamingStrategy();
                    return o0;
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.PropertyNamingStrategy ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.PropertyNamingStrategy.class);
                    return o0;
                case 4:
                    i1 = (o0 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.PropertyNamingStrategy.class;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 7:
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 == null) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).namingStrategyInstance(o2, o3, o0);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).canOverrideAccessModifiers();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.PropertyNamingStrategy.class);
                    return o0;
                case 12:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "; expected Class<PropertyNamingStrategy>";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 13:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "AnnotationIntrospector returned PropertyNamingStrategy definition of type ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** _propNameFromSimple(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object _propNameFromSimple(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1, o0);
        return arg1;
    }

    /** _addCreatorParam(Ljava/util/Map;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)V */
    public static void _addCreatorParam(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findImplicitPropertyName(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findNameForDeserialization(arg2);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.PropertyName) o1).isEmpty();
                    if (i2 != 0) { block = 6; continue; }
                case 4:
                    i2 = 1;
                case 5:
                    i6 = i2;
                    block = 7; continue;
                case 6:
                    i2 = 0;
                    o2 = null;
                    block = 5; continue;
                case 7:
                    if (i6 != 0) { block = 14; continue; }
                case 8:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg2).getOwner();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findCreatorAnnotation(o2, o3);
                    if (o1 == null) { block = 15; continue; }
                case 11:
                    o2 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (o1 != o2) { block = 13; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    o1 = api.com.fasterxml.jackson.databind.PropertyName.construct(o0);
                case 14:
                    o5 = o1;
                    block = 16; continue;
                case 15:
                    return;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._checkRenameByField(o0);
                    if (i6 == 0) { block = 19; continue; }
                case 17:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._property(arg1, o5);
                    block = 20; continue;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._property$2(arg1, o0);
                case 20:
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    o3 = arg1;
                    o4 = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).addCtor(o4, o5, i6, i7, i8);
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    ((api.java.util.LinkedList) arg2).add(arg1);
                    return;
            }
        }
    }

    /** _addCreators(Ljava/util/Map;)V */
    public static void _addCreators(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._useAnnotations;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getConstructors();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o3).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties = o3;
                case 6:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).getParameterCount();
                case 7:
                    if (i2 >= i3) { block = 3; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o1).getParameter(i2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addCreatorParam(arg1, o4);
                    i2 = i2 + 1;
                    block = 7; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getFactoryMethods();
                    o0 = ((api.java.util.List) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    o3 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o3).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties = o3;
                case 13:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterCount();
                    i4 = i2;
                case 14:
                    if (i4 >= i3) { block = 10; continue; }
                case 15:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o1).getParameter(i4);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addCreatorParam(arg1, o5);
                    i4 = i4 + 1;
                    block = 14; continue;
                case 16:
                    return;
            }
        }
    }

    /** _addFields(Ljava/util/Map;)V */
    public static void _addFields(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o4 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_FINAL_FIELDS_AS_MUTATORS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o4);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                    block = 4; continue;
                case 3:
                    i1 = i3;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o5 = api.com.fasterxml.jackson.databind.MapperFeature.PROPAGATE_TRANSIENT_MARKER;
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o4).isEnabled(o5);
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o5).fields();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 62; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o8 = o6;
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o6 = api.java.lang.Boolean.TRUE;
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o7 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasAsKey(o7, o8);
                    i7 = ((api.java.lang.Boolean) o6).$equals(o7);
                    if (i7 == 0) { block = 10; continue; }
                case 7:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    if (o7 != null) { block = 9; continue; }
                case 8:
                    o7 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o7).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors = o7;
                case 9:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    ((api.java.util.LinkedList) o7).add(o8);
                case 10:
                    o7 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasAsValue(o8);
                    i7 = ((api.java.lang.Boolean) o6).$equals(o7);
                    if (i7 == 0) { block = 14; continue; }
                case 11:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    if (o6 != null) { block = 13; continue; }
                case 12:
                    o6 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o6).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors = o6;
                case 13:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    ((api.java.util.LinkedList) o6).add(o8);
                    block = 5; continue;
                case 14:
                    o7 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasAnyGetter(o8);
                    i7 = ((api.java.lang.Boolean) o6).$equals(o7);
                    o9 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasAnySetter(o8);
                    i6 = ((api.java.lang.Boolean) o6).$equals(o9);
                    if (i7 != 0) { block = 54; continue; }
                case 15:
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    block = 54; continue;
                case 17:
                    o6 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findImplicitPropertyName(o8);
                    if (o6 != null) { block = 19; continue; }
                case 18:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o8).getName();
                case 19:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o7).modifyFieldName(o8, o6);
                    if (o6 != null) { block = 21; continue; }
                case 20:
                    block = 5; continue;
                case 21:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._propNameFromSimple(o6);
                    o9 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o9 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findRenameByField(o9, o8, o7);
                    if (o9 == null) { block = 26; continue; }
                case 22:
                    i10 = ((api.com.fasterxml.jackson.databind.PropertyName) o9).$equals(o7);
                    if (i10 != 0) { block = 26; continue; }
                case 23:
                    o10 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._fieldRenameMappings;
                    if (o10 != null) { block = 25; continue; }
                case 24:
                    o10 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o10).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._fieldRenameMappings = o10;
                case 25:
                    o10 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._fieldRenameMappings;
                    ((api.java.util.Map) o10).put(o9, o7);
                case 26:
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    o7 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findNameForSerialization(o8);
                    block = 29; continue;
                case 28:
                    o7 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findNameForDeserialization(o8);
                case 29:
                    if (o7 == null) { block = 31; continue; }
                case 30:
                    i9 = i2;
                    block = 32; continue;
                case 31:
                    i9 = i3;
                case 32:
                    if (i9 == 0) { block = 35; continue; }
                case 33:
                    i10 = ((api.com.fasterxml.jackson.databind.PropertyName) o7).isEmpty();
                    if (i10 == 0) { block = 35; continue; }
                case 34:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._propNameFromSimple(o6);
                    i11 = i3;
                    o10 = o7;
                    block = 36; continue;
                case 35:
                    o10 = o7;
                    i11 = i9;
                case 36:
                    if (o10 == null) { block = 38; continue; }
                case 37:
                    i7 = i2;
                    block = 39; continue;
                case 38:
                    i7 = i3;
                case 39:
                    if (i7 != 0) { block = 41; continue; }
                case 40:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._visibilityChecker;
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o7).isFieldVisible(o8);
                case 41:
                    i12 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasIgnoreMarker(o8);
                    i13 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o8).isTransient();
                    if (i13 == 0) { block = 47; continue; }
                case 42:
                    if (i9 != 0) { block = 47; continue; }
                case 43:
                    if (i4 == 0) { block = 46; continue; }
                case 44:
                    i13 = i2;
                case 45:
                    i12 = i3;
                    block = 48; continue;
                case 46:
                    i13 = i12;
                    block = 45; continue;
                case 47:
                    i13 = i12;
                    i12 = i7;
                case 48:
                    if (i1 == 0) { block = 53; continue; }
                case 49:
                    if (o10 != null) { block = 53; continue; }
                case 50:
                    if (i13 != 0) { block = 53; continue; }
                case 51:
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedField) o8).getModifiers();
                    i7 = api.java.lang.reflect.Modifier.isFinal(i7);
                    if (i7 == 0) { block = 53; continue; }
                case 52:
                    block = 5; continue;
                case 53:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._property$2(arg1, o6);
                    o9 = o10;
                    i10 = i11;
                    i11 = i12;
                    i12 = i13;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o7).addField(o8, o9, i10, i11, i12);
                    block = 5; continue;
                case 54:
                    if (i7 == 0) { block = 58; continue; }
                case 55:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    if (o7 != null) { block = 57; continue; }
                case 56:
                    o7 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o7).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField = o7;
                case 57:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    ((api.java.util.LinkedList) o7).add(o8);
                case 58:
                    if (i6 == 0) { block = 5; continue; }
                case 59:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    if (o6 != null) { block = 61; continue; }
                case 60:
                    o6 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o6).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField = o6;
                case 61:
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    ((api.java.util.LinkedList) o6).add(o8);
                    block = 5; continue;
                case 62:
                    return;
            }
        }
    }

    /** _addGetterMethod(Ljava/util/Map;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)V */
    public static void _addGetterMethod(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getRawReturnType();
                    o1 = api.java.lang.Void.TYPE;
                    if (o0 == o1) { block = 38; continue; }
                case 1:
                    o1 = api.java.lang.Void.class;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_VOID_VALUED_PROPERTIES;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 38; continue;
                case 4:
                    o0 = api.java.lang.Boolean.TRUE;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasAnyGetter(arg2);
                    i1 = ((api.java.lang.Boolean) o0).$equals(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters = arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    ((api.java.util.LinkedList) arg1).add(arg2);
                    return;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasAsKey(o1, arg2);
                    i1 = ((api.java.lang.Boolean) o0).$equals(o1);
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors = arg1;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    ((api.java.util.LinkedList) arg1).add(arg2);
                    return;
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasAsValue(arg2);
                    i0 = ((api.java.lang.Boolean) o0).$equals(o1);
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    arg1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors = arg1;
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    ((api.java.util.LinkedList) arg1).add(arg2);
                    return;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findNameForSerialization(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    i3 = i2;
                    block = 19; continue;
                case 18:
                    i3 = i1;
                case 19:
                    if (i3 != 0) { block = 28; continue; }
                case 20:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findImplicitPropertyName(arg2);
                    if (o1 != null) { block = 22; continue; }
                case 21:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o1).findNameForRegularGetter(arg2, o2);
                case 22:
                    if (o1 != null) { block = 27; continue; }
                case 23:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o1).findNameForIsGetter(arg2, o2);
                    if (o1 != null) { block = 25; continue; }
                case 24:
                    return;
                case 25:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._visibilityChecker;
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o2).isIsGetterVisible(arg2);
                case 26:
                    o7 = o0;
                    i9 = i2;
                    i8 = i3;
                    block = 37; continue;
                case 27:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._visibilityChecker;
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o2).isGetterVisible(arg2);
                    block = 26; continue;
                case 28:
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findImplicitPropertyName(arg2);
                    if (o4 != null) { block = 31; continue; }
                case 29:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o4).findNameForRegularGetter(arg2, o5);
                    if (o4 != null) { block = 31; continue; }
                case 30:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o4).findNameForIsGetter(arg2, o5);
                case 31:
                    if (o4 != null) { block = 33; continue; }
                case 32:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                case 33:
                    i5 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    if (i5 == 0) { block = 35; continue; }
                case 34:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._propNameFromSimple(o4);
                    block = 36; continue;
                case 35:
                    i1 = i3;
                case 36:
                    o7 = o0;
                    i8 = i1;
                    i9 = i2;
                    o1 = o4;
                case 37:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._checkRenameByField(o1);
                    i10 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasIgnoreMarker(arg2);
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._property$2(arg1, o0);
                    o6 = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o5).addGetter(o6, o7, i8, i9, i10);
                case 38:
                    return;
            }
        }
    }

    /** _addInjectables(Ljava/util/Map;)V */
    public static void _addInjectables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).fields();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findInjectableValue(o1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._doAddInjectable(o2, o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).memberMethods();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterCount();
                    i3 = 1;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    block = 4; continue;
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findInjectableValue(o1);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._doAddInjectable(o2, o1);
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** _addMethods(Ljava/util/Map;)V */
    public static void _addMethods(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o1).memberMethods();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o2).getParameterCount();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addGetterMethod(arg1, o2, o0);
                    block = 1; continue;
                case 4:
                    i4 = 1;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addSetterMethod(arg1, o2, o0);
                    block = 1; continue;
                case 6:
                    i4 = 2;
                    if (i3 != i4) { block = 1; continue; }
                case 7:
                    if (o0 == null) { block = 1; continue; }
                case 8:
                    o3 = api.java.lang.Boolean.TRUE;
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).hasAnySetter(o2);
                    i3 = ((api.java.lang.Boolean) o3).$equals(o4);
                    if (i3 == 0) { block = 1; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    o3 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o3).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters = o3;
                case 11:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    ((api.java.util.LinkedList) o3).add(o2);
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** _addSetterMethod(Ljava/util/Map;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)V */
    public static void _addSetterMethod(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findNameForDeserialization(arg2);
                case 3:
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i4 = i3;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    if (i4 != 0) { block = 15; continue; }
                case 7:
                    if (arg3 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findImplicitPropertyName(arg2);
                case 10:
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o0).findNameForMutator(arg2, o5);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._visibilityChecker;
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o5).isSetterVisible(arg2);
                    o6 = o1;
                    i7 = i4;
                    i8 = i5;
                    block = 25; continue;
                case 15:
                    if (arg3 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findImplicitPropertyName(arg2);
                case 18:
                    if (o0 != null) { block = 20; continue; }
                case 19:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._accessorNaming;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy) o0).findNameForMutator(arg2, o5);
                case 20:
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getName();
                case 22:
                    i5 = ((api.com.fasterxml.jackson.databind.PropertyName) o1).isEmpty();
                    if (i5 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._propNameFromSimple(o0);
                    i4 = i2;
                case 24:
                    o6 = o1;
                    i8 = i3;
                    i7 = i4;
                case 25:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._checkRenameByField(o0);
                    if (arg3 == null) { block = 28; continue; }
                case 26:
                    iA3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasIgnoreMarker(arg2);
                    if (iA3 == 0) { block = 28; continue; }
                case 27:
                    i9 = i3;
                    block = 29; continue;
                case 28:
                    i9 = i2;
                case 29:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._property$2(arg1, o0);
                    o5 = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o4).addSetter(o5, o6, i7, i8, i9);
                    return;
            }
        }
    }

    /** _collectIgnorals(Ljava/lang/String;)V */
    public static void _collectIgnorals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._ignoredPropertyNames;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._ignoredPropertyNames = o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._ignoredPropertyNames;
                    ((api.java.util.HashSet) o0).add(arg1);
                case 5:
                    return;
            }
        }
    }

    /** _doAddInjectable(Lcom/fasterxml/jackson/annotation/JacksonInject$Value;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)V */
    public static void _doAddInjectable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) arg1).getId();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._injectables;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._injectables = o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._injectables;
                    o0 = ((api.java.util.AbstractMap) o0).put(arg1, arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    if (o0 == arg2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg2 = ((api.java.lang.Object) arg1).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Duplicate injectable value with id \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' (of type ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 8:
                    return;
            }
        }
    }

    /** _property(Ljava/util/Map;Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder; */
    public static Object _property(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) arg2).getSimpleName();
                    o1 = ((api.java.util.Map) arg1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).$init(o2, o3, i4, arg2);
                    ((api.java.util.Map) arg1).put(o0, o1);
                case 2:
                    return o1;
            }
        }
    }

    /** _property(Ljava/util/Map;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder; */
    public static Object _property$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    o4 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg2);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).$init(o1, o2, i3, o4);
                    ((api.java.util.Map) arg1).put(arg2, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** _removeUnwantedAccessor(Ljava/util/Map;)V */
    public static void _removeUnwantedAccessor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.INFER_PROPERTY_MUTATORS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    block = 5; continue;
                case 4:
                    o2 = self;
                case 5:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).removeNonVisible(i0, o2);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** _removeUnwantedProperties(Ljava/util/Map;)V */
    public static void _removeUnwantedProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.Map) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).anyVisible();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) arg1).remove();
                    block = 1; continue;
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).anyIgnorals();
                    if (i1 == 0) { block = 1; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).isExplicitlyIncluded();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    ((api.java.util.Iterator) arg1).remove();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).getName();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collectIgnorals(o0);
                    block = 1; continue;
                case 7:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).removeIgnored();
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).couldDeserialize();
                    if (i1 != 0) { block = 1; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).getName();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collectIgnorals(o0);
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** _renameProperties(Ljava/util/Map;)V */
    public static void _renameProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).findExplicitNames();
                    i4 = ((api.java.util.Collection) o3).isEmpty();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.java.util.Iterator) o0).remove();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                case 6:
                    i4 = ((api.java.util.Collection) o3).size();
                    i5 = 1;
                    if (i4 != i5) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Collection) o3).iterator();
                    o3 = ((api.java.util.Iterator) o3).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.PropertyName.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).withName(o3);
                    ((api.java.util.LinkedList) o1).add(o2);
                    block = 1; continue;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).explode(o3);
                    ((api.java.util.LinkedList) o1).addAll(o2);
                    block = 1; continue;
                case 9:
                    if (o1 == null) { block = 18; continue; }
                case 10:
                    o0 = ((api.java.util.AbstractCollection) o1).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).getName();
                    o3 = ((api.java.util.Map) arg1).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    ((api.java.util.Map) arg1).put(o2, o1);
                    block = 15; continue;
                case 14:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).addAll(o1);
                case 15:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._updateCreatorProperty(o1, o3);
                    if (i1 == 0) { block = 11; continue; }
                case 16:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._ignoredPropertyNames;
                    if (o1 == null) { block = 11; continue; }
                case 17:
                    ((api.java.util.HashSet) o1).remove(o2);
                    block = 11; continue;
                case 18:
                    return;
            }
        }
    }

    /** _renameUsing(Ljava/util/Map;Lcom/fasterxml/jackson/databind/PropertyNamingStrategy;)V */
    public static void _renameUsing(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).values();
                    i1 = ((api.java.util.Map) arg1).size();
                    o1 = new api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder[i1];
                    o0 = ((api.java.util.Collection) o0).toArray(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder[].class);
                    ((api.java.util.Map) arg1).clear();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 26; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getFullName();
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).isExplicitlyNamed();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_EXPLICIT_PROPERTY_RENAMING;
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o5).isEnabled(o6);
                    if (i5 == 0) { block = 17; continue; }
                case 4:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    if (i5 == 0) { block = 9; continue; }
                case 5:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasGetter();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getGetter();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForGetterMethod(o5, o6, o7);
                    block = 18; continue;
                case 7:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasField();
                    if (i5 == 0) { block = 17; continue; }
                case 8:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getField();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForField(o5, o6, o7);
                    block = 18; continue;
                case 9:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasSetter();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getSetter();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForSetterMethod(o5, o6, o7);
                    block = 18; continue;
                case 11:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasConstructorParameter();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getConstructorParameter();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForConstructorParameter(o5, o6, o7);
                    block = 18; continue;
                case 13:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasField();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getField();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForField(o5, o6, o7);
                    block = 18; continue;
                case 15:
                    i5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).hasGetter();
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getGetter();
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) arg2).nameForGetterMethod(o5, o6, o7);
                    block = 18; continue;
                case 17:
                    i5 = 0;
                    o5 = null;
                case 18:
                    if (o5 == null) { block = 21; continue; }
                case 19:
                    i6 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).hasSimpleName(o5);
                    if (i6 != 0) { block = 21; continue; }
                case 20:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).withSimpleName(o5);
                    block = 22; continue;
                case 21:
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyName) o4).getSimpleName();
                case 22:
                    o4 = ((api.java.util.Map) arg1).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o4 != null) { block = 24; continue; }
                case 23:
                    ((api.java.util.Map) arg1).put(o5, o3);
                    block = 25; continue;
                case 24:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o4).addAll(o3);
                case 25:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._updateCreatorProperty(o3, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 26:
                    return;
            }
        }
    }

    /** _renameWithWrappers(Ljava/util/Map;)V */
    public static void _renameWithWrappers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).getPrimaryMember();
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o4).findWrapperName(o3);
                    if (o3 == null) { block = 1; continue; }
                case 5:
                    i4 = ((api.com.fasterxml.jackson.databind.PropertyName) o3).hasSimpleName();
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).getFullName();
                    i4 = ((api.com.fasterxml.jackson.databind.PropertyName) o3).$equals(o4);
                    if (i4 != 0) { block = 1; continue; }
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o1).$init();
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).withName(o3);
                    ((api.java.util.LinkedList) o1).add(o2);
                    ((api.java.util.Iterator) o0).remove();
                    block = 1; continue;
                case 11:
                    if (o1 == null) { block = 17; continue; }
                case 12:
                    o0 = ((api.java.util.AbstractCollection) o1).iterator();
                case 13:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).getName();
                    o3 = ((api.java.util.Map) arg1).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    ((api.java.util.Map) arg1).put(o2, o1);
                    block = 13; continue;
                case 16:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).addAll(o1);
                    block = 13; continue;
                case 17:
                    return;
            }
        }
    }

    /** _sortProperties(Ljava/util/Map;)V */
    public static void _sortProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationSortAlphabetically(o1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).shouldSortPropertiesAlphabetically();
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                case 3:
                    o2 = ((api.java.util.Map) arg1).values();
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyIndexed(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationPropertyOrder(o3);
                    if (i1 != 0) { block = 8; continue; }
                case 4:
                    if (i2 != 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    if (o3 != null) { block = 8; continue; }
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    i3 = ((api.java.util.Map) arg1).size();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o4 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o4).$init();
                    block = 11; continue;
                case 10:
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    i5 = i3 + i3;
                    ((api.java.util.LinkedHashMap) o4).$init(i5);
                case 11:
                    o5 = ((api.java.util.Map) arg1).values();
                    o5 = ((api.java.util.Collection) o5).iterator();
                case 12:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o6).getName();
                    ((api.java.util.Map) o4).put(o7, o6);
                    block = 12; continue;
                case 14:
                    o5 = api.java.util.LinkedHashMap.$allocate();
                    i3 = i3 + i3;
                    ((api.java.util.LinkedHashMap) o5).$init(i3);
                    if (o0 == null) { block = 25; continue; }
                case 15:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i6 = 0;
                    o6 = null;
                case 16:
                    if (i6 >= i3) { block = 25; continue; }
                case 17:
                    o7 = ((Object[]) o0)[i6];
                    o8 = ((api.java.util.Map) o4).remove(o7);
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    if (o8 != null) { block = 22; continue; }
                case 18:
                    o9 = ((api.java.util.Map) arg1).values();
                    o9 = ((api.java.util.Collection) o9).iterator();
                case 19:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 22; continue; }
                case 20:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o11 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o10).getInternalName();
                    i11 = ((api.java.lang.String) o7).$equals(o11);
                    if (i11 == 0) { block = 19; continue; }
                case 21:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o10).getName();
                    o8 = o10;
                case 22:
                    if (o8 == null) { block = 24; continue; }
                case 23:
                    ((api.java.util.Map) o5).put(o7, o8);
                case 24:
                    i6 = i6 + 1;
                    block = 16; continue;
                case 25:
                    if (i2 == 0) { block = 33; continue; }
                case 26:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    o2 = ((api.java.util.Map) o4).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 27:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 30; continue; }
                case 28:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o3).getMetadata();
                    o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o6).getIndex();
                    if (o6 == null) { block = 27; continue; }
                case 29:
                    ((api.java.util.Map) o0).put(o6, o3);
                    ((api.java.util.Iterator) o2).remove();
                    block = 27; continue;
                case 30:
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 31:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 33; continue; }
                case 32:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).getName();
                    ((api.java.util.Map) o5).put(o3, o2);
                    block = 31; continue;
                case 33:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    if (o0 == null) { block = 46; continue; }
                case 34:
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.SORT_CREATOR_PROPERTIES_FIRST;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o2);
                    if (i0 == 0) { block = 46; continue; }
                case 36:
                    if (i1 == 0) { block = 41; continue; }
                case 37:
                    o0 = api.java.util.TreeMap.$allocate();
                    ((api.java.util.TreeMap) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                    o1 = ((api.java.util.AbstractCollection) o1).iterator();
                case 38:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 40; continue; }
                case 39:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).getName();
                    ((api.java.util.TreeMap) o0).put(o3, o2);
                    block = 38; continue;
                case 40:
                    o0 = ((api.java.util.TreeMap) o0).values();
                    block = 42; continue;
                case 41:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._creatorProperties;
                case 42:
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 43:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 46; continue; }
                case 44:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o1).getName();
                    i3 = ((api.java.util.Map) o4).containsKey(o2);
                    if (i3 == 0) { block = 43; continue; }
                case 45:
                    ((api.java.util.Map) o5).put(o2, o1);
                    block = 43; continue;
                case 46:
                    ((api.java.util.Map) o5).putAll(o4);
                    ((api.java.util.Map) arg1).clear();
                    ((api.java.util.Map) arg1).putAll(o5);
                    return;
            }
        }
    }

    /** _updateCreatorProperty(Lcom/fasterxml/jackson/databind/introspect/POJOPropertyBuilder;Ljava/util/List;)Z */
    public static int _updateCreatorProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1).getInternalName();
                    i2 = ((api.java.util.List) arg2).size();
                    i3 = i0;
                case 2:
                    if (i3 >= i2) { block = 6; continue; }
                case 3:
                    o4 = ((api.java.util.List) arg2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o4).getInternalName();
                    i4 = ((api.java.lang.String) o4).$equals(o1);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    ((api.java.util.List) arg2).set(i3, arg1);
                    iA1 = 1;
                    return iA1;
                case 5:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** collectAll()V */
    public static void collectAll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addFields(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addMethods(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o1).isNonStaticInnerClass();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addCreators(o0);
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._removeUnwantedProperties(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._removeUnwantedAccessor(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._renameProperties(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._addInjectables(o0);
                    o1 = ((api.java.util.LinkedHashMap) o0).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._forSerialization;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).mergeAnnotations(i3);
                    block = 3; continue;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._findNamingStrategy();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._renameUsing(o0, o1);
                case 7:
                    o1 = ((api.java.util.LinkedHashMap) o0).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o2).trimByVisibility();
                    block = 8; continue;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.USE_WRAPPER_NAME_AS_PROPERTY_NAME;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._renameWithWrappers(o0);
                case 12:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._sortProperties(o0);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._properties = o0;
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected = i0;
                    return;
            }
        }
    }

    /** findPOJOBuilderClass()Ljava/lang/Class; */
    public static Object findPOJOBuilderClass(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
        o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPOJOBuilder(o1);
        return o0;
    }

    /** getAnnotationIntrospector()Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public static Object getAnnotationIntrospector(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
        return o0;
    }

    /** getAnyGetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getAnyGetter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).getAnyGetterMethod();
        return o0;
    }

    /** getAnyGetterField()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getAnyGetterField(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.util.LinkedList) o0).get(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    o1 = ((api.java.util.LinkedList) o2).get(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Multiple \'any-getter\' fields defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o1, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetterField;
                    o0 = ((api.java.util.LinkedList) o0).getFirst();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getAnyGetterMethod()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getAnyGetterMethod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.util.LinkedList) o0).get(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    o1 = ((api.java.util.LinkedList) o2).get(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Multiple \'any-getter\' methods defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o1, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anyGetters;
                    o0 = ((api.java.util.LinkedList) o0).getFirst();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getAnySetterField()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getAnySetterField(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.util.LinkedList) o0).get(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    o1 = ((api.java.util.LinkedList) o2).get(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Multiple \'any-setter\' fields defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o1, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetterField;
                    o0 = ((api.java.util.LinkedList) o0).getFirst();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getAnySetterMethod()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getAnySetterMethod(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.java.util.LinkedList) o0).get(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    o1 = ((api.java.util.LinkedList) o2).get(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Multiple \'any-setter\' methods defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o1, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._anySetters;
                    o0 = ((api.java.util.LinkedList) o0).getFirst();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getClassDef()Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object getClassDef(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
        return o0;
    }

    /** getConfig()Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public static Object getConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._config;
        return o0;
    }

    /** getIgnoredPropertyNames()Ljava/util/Set; */
    public static Object getIgnoredPropertyNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._ignoredPropertyNames;
        return o0;
    }

    /** getInjectables()Ljava/util/Map; */
    public static Object getInjectables(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._injectables;
                    return o0;
            }
        }
    }

    /** getJsonKeyAccessor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getJsonKeyAccessor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= i2) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    o0 = ((api.java.util.LinkedList) o0).get(i1);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    o2 = ((api.java.util.LinkedList) o3).get(i2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o2 = "Multiple \'as-key\' properties defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o2, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonKeyAccessors;
                    o0 = ((api.java.util.LinkedList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getJsonValueAccessor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getJsonValueAccessor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.LinkedList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= i2) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    o0 = ((api.java.util.LinkedList) o0).get(i1);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    o2 = ((api.java.util.LinkedList) o3).get(i2);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o2 = "Multiple \'as-value\' properties defined (%s vs %s)";
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).reportProblem(o2, o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._jsonValueAccessors;
                    o0 = ((api.java.util.LinkedList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getJsonValueMethod()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getJsonValueMethod(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).getJsonValueAccessor();
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getObjectIdInfo()Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object getObjectIdInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findObjectIdInfo(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._annotationIntrospector;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findObjectReferenceInfo(o2, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getProperties()Ljava/util/List; */
    public static Object getProperties(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).getPropertyMap();
        o1 = api.java.util.ArrayList.$allocate();
        o0 = ((api.java.util.Map) o0).values();
        ((api.java.util.ArrayList) o1).$init(o0);
        return o1;
    }

    /** getPropertyMap()Ljava/util/Map; */
    public static Object getPropertyMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._collected;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self).collectAll();
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._properties;
                    return o0;
            }
        }
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._type;
        return o0;
    }

    /** reportProblem(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void reportProblem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.String.format(arg1, arg2);
                case 2:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Problem with definition of ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) self)._classDef;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
