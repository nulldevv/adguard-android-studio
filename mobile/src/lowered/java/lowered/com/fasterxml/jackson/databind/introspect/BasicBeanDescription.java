package lowered.com.fasterxml.jackson.databind.introspect;

/** BasicBeanDescription.java (com.fasterxml.jackson.databind.introspect.BasicBeanDescription) */
public final class BasicBeanDescription {
    /** [Ljava/lang/Class; */
    public static Object[] NO_VIEWS;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _annotationIntrospector;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public Object _classInfo;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** [Ljava/lang/Class; */
    public Object[] _defaultViews;
    public boolean _defaultViewsResolved;
    /** Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public Object _objectIdInfo;
    /** Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector; */
    public Object _propCollector;
    /** Ljava/util/List; */
    public Object _properties;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.java.lang.Class[i0];
        api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.NO_VIEWS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.BeanDescription) self).$init(arg2);
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config = arg1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector = arg2;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo = arg3;
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties = arg4;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg1).getType();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg1).getClassDef();
        ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).$init(arg1, o0, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg1).getObjectIdInfo();
        ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._objectIdInfo = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.BeanDescription) self).$init(arg2);
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) arg1).getConfig();
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config = arg1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo = arg3;
                    return;
            }
        }
    }

    /** forDeserialization(Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forDeserialization(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) o0).$init(arg1);
        return o0;
    }

    /** forOtherUse(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forOtherUse(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.$allocate();
        o1 = api.java.util.Collections.emptyList();
        ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) o0).$init(arg1, arg2, arg3, o1);
        return o0;
    }

    /** forSerialization(Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forSerialization(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) o0).$init(arg1);
        return o0;
    }

    /** _createConverter(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object _createConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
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
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.util.Converter ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.util.Converter.class);
                    return arg1;
                case 4:
                    i1 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    if (arg1 == o1) { block = 16; continue; }
                case 6:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 16; continue;
                case 8:
                    o1 = api.com.fasterxml.jackson.databind.util.Converter.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                    if (i1 == 0) { block = 15; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).converterInstance(o0, o2, arg1);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg1, i0);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.util.Converter.class);
                case 14:
                    return o0;
                case 15:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "; expected Class<Converter>";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 16:
                    return o0;
                case 17:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "AnnotationIntrospector returned Converter definition of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "; expected type Converter or Class<Converter> instead";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _findCreatorPropertyName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object _findCreatorPropertyName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findNameForDeserialization(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findImplicitPropertyName(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.lang.String) arg1).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** _findPropertyFields(Ljava/util/Collection;Z)Ljava/util/LinkedHashMap; */
    public static Object _findPropertyFields(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) oA2).$init();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getField();
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getName();
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i3 = ((api.java.util.Collection) arg1).contains(o1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    ((api.java.util.AbstractMap) oA2).put(o1, o2);
                    block = 1; continue;
                case 7:
                    return oA2;
            }
        }
    }

    /** _properties()Ljava/util/List; */
    public static Object _properties(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getProperties();
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties;
                    return o0;
            }
        }
    }

    /** addProperty(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;)Z */
    public static int addProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getFullName();
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).hasProperty(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
                    ((api.java.util.List) o0).add(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** bindingsForBeanType()Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object bindingsForBeanType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) self)._type;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getBindings();
        return o0;
    }

    /** findAnyGetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object findAnyGetter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getAnyGetterMethod();
                    o1 = api.java.util.Map.class;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getRawType();
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "Invalid \'any-getter\' annotation on method %s(): return type is not instance of java.util.Map";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getAnyGetterField();
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getRawType();
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "Invalid \'any-getter\' annotation on field \'%s\': type is not instance of java.util.Map";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 9:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** findAnySetterAccessor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object findAnySetterAccessor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getAnySetterMethod();
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getRawParameterType(i1);
                    o2 = api.java.lang.String.class;
                    if (o1 == o2) { block = 6; continue; }
                case 3:
                    o2 = api.java.lang.Object.class;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getName();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "Invalid \'any-setter\' annotation on method \'%s()\': first argument not of type String or Object, but %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.java.lang.IllegalArgumentException) o2).$init(o0);
                    throw (Throwable) o2;
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getAnySetterField();
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getRawType();
                    o2 = api.java.util.Map.class;
                    i1 = ((api.java.lang.Class) o2).isAssignableFrom(o1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getName();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o2 = "Invalid \'any-setter\' annotation on field \'%s\': type is not instance of java.util.Map";
                    o0 = api.java.lang.String.format(o2, o0);
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    throw (Throwable) o1;
                case 11:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** findBackReferenceProperties()Ljava/util/Map; */
    public static Object findBackReferenceProperties(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).findBackReferences();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o2).getName();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o2).getMutator();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** findBackReferences()Ljava/util/List; */
    public static Object findBackReferences(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o3).findReferenceType();
                    if (o4 == null) { block = 1; continue; }
                case 3:
                    i5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty) o4).isBackReference();
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty) o4).getName();
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init();
                    ((api.java.util.HashSet) o2).add(o4);
                    block = 8; continue;
                case 7:
                    i5 = ((api.java.util.HashSet) o2).add(o4);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    ((api.java.util.List) o1).add(o3);
                    block = 1; continue;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Multiple back-reference properties with name ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o4);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    return o1;
            }
        }
    }

    /** findClassDescription()Ljava/lang/String; */
    public static Object findClassDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findClassDescription(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** findDefaultConstructor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public static Object findDefaultConstructor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getDefaultConstructor();
        return o0;
    }

    /** findDefaultViews()[Ljava/lang/Class; */
    public static Object findDefaultViews(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._defaultViewsResolved;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._defaultViewsResolved = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 4; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findViews(o1);
                case 4:
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.DEFAULT_VIEW_INCLUSION;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.NO_VIEWS;
                case 7:
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._defaultViews = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._defaultViews;
                    return o0;
            }
        }
    }

    /** findDeserializationConverter()Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object findDeserializationConverter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializationConverter(o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._createConverter(o0);
                    return o0;
            }
        }
    }

    /** findExpectedFormat(Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findExpectedFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findFormat(o1);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = o0;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).withOverrides(o0);
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o1).getRawType();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getDefaultPropertyFormat(o1);
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = o0;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).withOverrides(o0);
                case 9:
                    return arg1;
            }
        }
    }

    /** findFactoryMethod([Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object findFactoryMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getFactoryMethods();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).isFactoryMethod(o1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterCount();
                    i3 = 1;
                    if (i2 != i3) { block = 1; continue; }
                case 4:
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getRawParameterType(i2);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                case 5:
                    if (i2 >= i4) { block = 1; continue; }
                case 6:
                    o5 = ((Object[]) arg1)[i2];
                    i5 = ((api.java.lang.Class) o3).isAssignableFrom(o5);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getAnnotated();
                    return arg1;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findInjectables()Ljava/util/Map; */
    public static Object findInjectables(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getInjectables();
                    return o0;
                case 2:
                    o0 = api.java.util.Collections.emptyMap();
                    return o0;
            }
        }
    }

    /** findJsonKeyAccessor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object findJsonKeyAccessor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getJsonKeyAccessor();
                case 3:
                    return o0;
            }
        }
    }

    /** findJsonValueAccessor()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object findJsonValueAccessor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getJsonValueAccessor();
                case 3:
                    return o0;
            }
        }
    }

    /** findJsonValueMethod()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object findJsonValueMethod(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getJsonValueMethod();
                case 3:
                    return o0;
            }
        }
    }

    /** findMethod(Ljava/lang/String;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object findMethod(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).findMethod(arg1, arg2);
        return arg1;
    }

    /** findPOJOBuilder()Ljava/lang/Class; */
    public static Object findPOJOBuilder(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPOJOBuilder(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** findPOJOBuilderConfig()Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder$Value; */
    public static Object findPOJOBuilderConfig(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPOJOBuilderConfig(o1);
                case 3:
                    return o0;
            }
        }
    }

    /** findProperties()Ljava/util/List; */
    public static Object findProperties(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
        return o0;
    }

    /** findProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object findProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).hasName(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findPropertyInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyInclusion(o1);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).withOverrides(o0);
                case 5:
                    return o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** findSerializationConverter()Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object findSerializationConverter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationConverter(o1);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._createConverter(o0);
                    return o0;
            }
        }
    }

    /** findSingleArgConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor; */
    public static Object findSingleArgConstructor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getConstructors();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).getParameterCount();
                    i3 = 1;
                    if (i2 != i3) { block = 1; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).getRawParameterType(i2);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                case 4:
                    if (i2 >= i4) { block = 1; continue; }
                case 5:
                    o5 = ((Object[]) arg1)[i2];
                    if (o5 != o3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o1).getAnnotated();
                    return arg1;
                case 7:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getClassAnnotations()Lcom/fasterxml/jackson/databind/util/Annotations; */
    public static Object getClassAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getAnnotations();
        return o0;
    }

    /** getClassInfo()Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object getClassInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        return o0;
    }

    /** getConstructors()Ljava/util/List; */
    public static Object getConstructors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getConstructors();
        return o0;
    }

    /** getFactoryMethods()Ljava/util/List; */
    public static Object getFactoryMethods(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getFactoryMethods();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).isFactoryMethod(o2);
                    if (i3 == 0) { block = 3; continue; }
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                case 7:
                    ((api.java.util.List) o1).add(o2);
                    block = 3; continue;
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 10:
                    return o1;
            }
        }
    }

    /** getIgnoredPropertyNames()Ljava/util/Set; */
    public static Object getIgnoredPropertyNames(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._propCollector;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).getIgnoredPropertyNames();
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.util.Collections.emptySet();
                case 5:
                    return o0;
            }
        }
    }

    /** getObjectIdInfo()Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object getObjectIdInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._objectIdInfo;
        return o0;
    }

    /** hasKnownClassAnnotations()Z */
    public static int hasKnownClassAnnotations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
        i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).hasAnnotations();
        return i0;
    }

    /** hasProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Z */
    public static int hasProperty(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self).findProperty(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** instantiateBean(Z)Ljava/lang/Object; */
    public static Object instantiateBean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).getDefaultConstructor();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) oA1).isEnabled(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(arg1);
                case 4:
                    try {
                        oA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getAnnotated();
                        oA1 = ((api.java.lang.reflect.Constructor) oA1).newInstance(o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return oA1;
                case 6:
                    oA1 = caughtError;
                case 7:
                    o0 = ((api.java.lang.Throwable) oA1).getCause();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    oA1 = ((api.java.lang.Throwable) oA1).getCause();
                    block = 7; continue;
                case 9:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(oA1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(oA1);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to instantiate bean of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._classInfo;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o2).getAnnotated();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ": (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Object) oA1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ") ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(oA1);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** isFactoryMethod(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int isFactoryMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawReturnType();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) self).getBeanClass();
                    i0 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._annotationIntrospector;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findCreatorAnnotation(o2, arg1);
                    i2 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (o0 == o3) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getName();
                    o3 = "valueOf";
                    i3 = ((api.java.lang.String) o3).$equals(o0);
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getParameterCount();
                    if (i3 != i2) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o3 = "fromString";
                    i0 = ((api.java.lang.String) o3).$equals(o0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getParameterCount();
                    if (i0 != i2) { block = 13; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg1).getRawParameterType(i1);
                    o0 = api.java.lang.String.class;
                    if (arg1 == o0) { block = 12; continue; }
                case 11:
                    o0 = api.java.lang.CharSequence.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    return i1;
            }
        }
    }

    /** removeProperty(Ljava/lang/String;)Z */
    public static int removeProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._properties();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getName();
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Iterator) o0).remove();
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** resolveType(Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) self)._config;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) self)._type;
        o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getBindings();
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).resolveMemberType(arg1, o1);
        return arg1;
    }
}
