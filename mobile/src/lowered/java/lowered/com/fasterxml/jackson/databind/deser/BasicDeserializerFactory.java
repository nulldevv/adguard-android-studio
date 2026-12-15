package lowered.com.fasterxml.jackson.databind.deser;

/** BasicDeserializerFactory.java (com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) */
public abstract class BasicDeserializerFactory {
    /** Ljava/lang/Class; */
    public static Object CLASS_CHAR_SEQUENCE;
    /** Ljava/lang/Class; */
    public static Object CLASS_ITERABLE;
    /** Ljava/lang/Class; */
    public static Object CLASS_MAP_ENTRY;
    /** Ljava/lang/Class; */
    public static Object CLASS_OBJECT;
    /** Ljava/lang/Class; */
    public static Object CLASS_SERIALIZABLE;
    /** Ljava/lang/Class; */
    public static Object CLASS_STRING;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object UNWRAPPED_CREATOR_PARAM_NAME;
    /** Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public Object _factoryConfig;

    /** withConfig(Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public abstract Object withConfig(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Object.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_OBJECT = o0;
        o0 = api.java.lang.String.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_STRING = o0;
        o0 = api.java.lang.CharSequence.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_CHAR_SEQUENCE = o0;
        o0 = api.java.lang.Iterable.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_ITERABLE = o0;
        o0 = api.java.util.Map$Entry.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_MAP_ENTRY = o0;
        o0 = api.java.io.Serializable.class;
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_SERIALIZABLE = o0;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = "@JsonUnwrapped";
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.UNWRAPPED_CREATOR_PARAM_NAME = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig = arg1;
        return;
    }

    /** _checkIfCreatorPropertyBased(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;)Z */
    public static int _checkIfCreatorPropertyBased(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).isExplicitlyNamed();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getParameter(i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findInjectableValue(arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    if (arg3 == null) { block = 9; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).getName();
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    iA1 = ((api.java.lang.String) arg1).isEmpty();
                    if (iA1 != 0) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg3).couldSerialize();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    return i1;
            }
        }
    }

    /** _checkImplicitlyNamedConstructors(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Ljava/util/List;)V */
    public static void _checkImplicitlyNamedConstructors(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i14 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.List) arg6).iterator();
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                    o3 = o2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 13; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams.class);
                    o6 = arg3;
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o6).isCreatorVisible(o4);
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o4).getParameterCount();
                    o8 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i7];
                    i9 = i5;
                case 5:
                    if (i9 >= i7) { block = 10; continue; }
                case 6:
                    o15 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o4).getParameter(i9);
                    o14 = self;
                    o13 = arg4;
                    o16 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o14)._findParamName(o15, o13);
                    if (o16 == null) { block = 1; continue; }
                case 7:
                    i10 = ((api.com.fasterxml.jackson.databind.PropertyName) o16).isEmpty();
                    if (i10 == 0) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    i17 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) o15).getIndex();
                    i18 = 0;
                    o18 = null;
                    o10 = self;
                    o11 = arg1;
                    o12 = arg2;
                    o13 = o16;
                    i14 = i17;
                    o16 = o18;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o10).constructCreatorProperty(o11, o12, o13, i14, o15, o16);
                    ((Object[]) o8)[i9] = o10;
                    i9 = i9 + 1;
                    block = 5; continue;
                case 10:
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    o2 = o4;
                    o3 = o8;
                    block = 1; continue;
                case 13:
                    o1 = o2;
                case 14:
                    if (o1 == null) { block = 20; continue; }
                case 15:
                    o0 = arg5;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o0).addPropertyCreator(o1, i5, o3);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.class);
                    i1 = java.lang.reflect.Array.getLength(o3);
                case 16:
                    if (i5 >= i1) { block = 20; continue; }
                case 17:
                    o2 = ((Object[]) o3)[i5];
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getFullName();
                    i6 = ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) o0).hasProperty(o4);
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    o6 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getMember();
                    o2 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.construct(o6, o2, o4);
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) o0).addProperty(o2);
                case 19:
                    i5 = i5 + 1;
                    block = 16; continue;
                case 20:
                    return;
            }
        }
    }

    /** _createEnumKeyDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object _createEnumKeyDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspect(arg2);
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getClassInfo();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findKeyDeserializerFromAnnotation(arg1, o3);
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findCustomEnumDeserializer(o1, o0, o2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.constructDelegatingKeyDeserializer(o0, arg2, o3);
                    return arg1;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getClassInfo();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findDeserializerFromAnnotation(arg1, o3);
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.constructDelegatingKeyDeserializer(o0, arg2, o3);
                    return arg1;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).findJsonValueAccessor();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).constructEnumResolver(o1, o0, arg2);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getFactoryMethods();
                    o2 = ((api.java.util.List) o2).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i4 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._hasCreatorAnnotation(arg1, o3);
                    if (i4 == 0) { block = 7; continue; }
                case 9:
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getParameterCount();
                    i5 = 1;
                    if (i4 != i5) { block = 16; continue; }
                case 10:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getRawReturnType();
                    i4 = ((api.java.lang.Class) o4).isAssignableFrom(o1);
                    if (i4 == 0) { block = 16; continue; }
                case 11:
                    i4 = 0;
                    o4 = null;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getRawParameterType(i4);
                    o5 = api.java.lang.String.class;
                    if (o4 == o5) { block = 13; continue; }
                case 12:
                    block = 7; continue;
                case 13:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o3).getMember();
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, iA1);
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.constructEnumKeyDeserializer(arg2, o3);
                    return arg1;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Unsuitable method (";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(o3);
                    o0 = ") decorated with @JsonCreator (for Enum type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.constructEnumKeyDeserializer(arg2);
                    return arg1;
            }
        }
    }

    /** _findParamName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object _findParamName(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findNameForDeserialization(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findImplicitPropertyName(arg1);
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    iA2 = ((api.java.lang.String) arg1).isEmpty();
                    if (iA2 != 0) { block = 7; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
                    return arg1;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _mapAbstractType2(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _mapAbstractType2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasAbstractTypeResolvers();
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).abstractTypeResolvers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.AbstractTypeResolver.class);
                    o2 = ((api.com.fasterxml.jackson.databind.AbstractTypeResolver) o2).findTypeMapping(arg1, arg2);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).hasRawClass(o0);
                    if (i3 != 0) { block = 2; continue; }
                case 5:
                    return o2;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _addExplicitAnyCreator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate;)V */
    public static void _addExplicitAnyCreator(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
        o6 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getConstructorDetector();
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o1)._addExplicitAnyCreator(o2, o3, o4, o5, o6);
        return;
    }

    /** _addExplicitAnyCreator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate;Lcom/fasterxml/jackson/databind/cfg/ConstructorDetector;)V */
    public static void _addExplicitAnyCreator$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramCount();
                    i1 = 1;
                    if (i1 == i0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) arg5).singleArgCreatorDefaultsToProperties();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).findOnlyParamWithoutInjection();
                    if (i0 < 0) { block = 6; continue; }
                case 3:
                    iA5 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) arg5).singleArgCreatorDefaultsToDelegating();
                    if (iA5 != 0) { block = 5; continue; }
                case 4:
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramName(i0);
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitDelegatingCreator(arg1, arg2, arg3, arg4);
                    return;
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitPropertyCreator(arg1, arg2, arg3, arg4);
                    return;
                case 7:
                    i0 = 0;
                    o0 = null;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).parameter(i0);
                    o8 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).injection(i0);
                    o2 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;
                    arg5 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) arg5).singleArgMode();
                    iA5 = ((api.java.lang.Enum) arg5).ordinal();
                    iA5 = ((int[]) o2)[iA5];
                    if (iA5 == i1) { block = 24; continue; }
                case 8:
                    i2 = 2;
                    if (iA5 == i2) { block = 23; continue; }
                case 9:
                    i2 = 3;
                    if (iA5 == i2) { block = 22; continue; }
                case 10:
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).propertyDef(i0);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).explicitParamName(i0);
                    if (o2 != null) { block = 14; continue; }
                case 11:
                    if (o8 == null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i3 = i0;
                    block = 15; continue;
                case 14:
                    i3 = i1;
                case 15:
                    if (i3 != 0) { block = 21; continue; }
                case 16:
                    if (arg5 == null) { block = 21; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramName(i0);
                    if (o2 == null) { block = 20; continue; }
                case 18:
                    iA5 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg5).couldSerialize();
                    if (iA5 == 0) { block = 20; continue; }
                case 19:
                    i3 = i1;
                    block = 21; continue;
                case 20:
                    i3 = i0;
                case 21:
                    o5 = o2;
                    block = 25; continue;
                case 22:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
                    arg4 = "Single-argument constructor (%s) is annotated but no \'mode\' defined; `CreatorDetector`configured with `SingleArgConstructor.REQUIRE_MODE`";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg2, arg4, arg3);
                    return;
                case 23:
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramName(i0);
                    o5 = arg5;
                    i3 = i1;
                    block = 25; continue;
                case 24:
                    iA5 = 0;
                    arg5 = null;
                    o5 = arg5;
                    i3 = i0;
                case 25:
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    i6 = 0;
                    o6 = null;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2).constructCreatorProperty(o3, o4, o5, i6, o7, o8);
                    arg1 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[] {(api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1};
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg3).addPropertyCreator(arg2, i1, arg1);
                    return;
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._handleSingleArgumentCreator(arg3, arg1, i1, i1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).propertyDef(i0);
                    if (arg1 == null) { block = 29; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) arg1).removeConstructors();
                case 29:
                    return;
            }
        }
    }

    /** _addExplicitConstructorCreators(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/BasicDeserializerFactory$CreatorCollectionState;Z)V */
    public static void _addExplicitConstructorCreators(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).beanDesc;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).creators;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).annotationIntrospector();
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).vchecker;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).creatorParams;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o6).findDefaultConstructor();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o7).hasDefaultCreator();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._hasCreatorAnnotation(arg1, o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o7).setDefaultCreator(o0);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o6).getConstructors();
                    o11 = ((api.java.util.List) o0).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) o11).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) o11).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o8).findCreatorAnnotation(o1, o0);
                    o2 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (o2 != o1) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    if (o1 != null) { block = 12; continue; }
                case 9:
                    if (arg3 == 0) { block = 5; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o9).isCreatorVisible(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 11:
                    o1 = ((api.java.util.Map) o10).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).addImplicitConstructorCandidate(o0);
                    block = 5; continue;
                case 12:
                    o2 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 16; continue; }
                case 13:
                    i2 = 2;
                    if (i1 == i2) { block = 15; continue; }
                case 14:
                    o1 = ((api.java.util.Map) o10).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    o4 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getConstructorDetector();
                    o0 = self;
                    o1 = arg1;
                    o2 = o6;
                    o3 = o7;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0)._addExplicitAnyCreator(o1, o2, o3, o4, o5);
                    block = 17; continue;
                case 15:
                    o1 = ((api.java.util.Map) o10).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitPropertyCreator(arg1, o6, o7, o0);
                    block = 17; continue;
                case 16:
                    i1 = 0;
                    o1 = null;
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitDelegatingCreator(arg1, o6, o7, o0);
                case 17:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).increaseExplicitConstructorCount();
                    block = 5; continue;
                case 18:
                    return;
            }
        }
    }

    /** _addExplicitDelegatingCreator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate;)V */
    public static void _addExplicitDelegatingCreator(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i0 = 0, i3 = 0, i4 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg1;
                    o8 = arg2;
                    o9 = arg3;
                    o10 = arg4;
                    i11 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramCount();
                    o12 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i11];
                    i0 = -1;
                    i13 = 0;
                    o13 = null;
                    i14 = i0;
                    i15 = i13;
                case 1:
                    if (i15 >= i11) { block = 8; continue; }
                case 2:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o10).parameter(i15);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o10).injection(i15);
                    if (o6 == null) { block = 4; continue; }
                case 3:
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i4 = i15;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    ((Object[]) o12)[i15] = o0;
                    block = 7; continue;
                case 4:
                    if (i14 >= 0) { block = 6; continue; }
                case 5:
                    i14 = i15;
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.Integer.valueOf(i14);
                    o1 = api.java.lang.Integer.valueOf(i15);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o10};
                    o1 = "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o7).reportBadTypeDefinition(o8, o1, o0);
                case 7:
                    i15 = i15 + 1;
                    block = 1; continue;
                case 8:
                    if (i14 >= 0) { block = 10; continue; }
                case 9:
                    o0 = "No argument left as delegating for Creator %s: exactly one required";
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) arg4};
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o7).reportBadTypeDefinition(o8, o0, o1);
                case 10:
                    i0 = 1;
                    if (i11 != i0) { block = 14; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    o2 = self;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2)._handleSingleArgumentCreator(o9, o1, i0, i0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o10).propertyDef(i13);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).removeConstructors();
                case 13:
                    return;
                case 14:
                    o2 = self;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o9).addDelegatingCreator(o1, i0, o12, i14);
                    return;
            }
        }
    }

    /** _addExplicitFactoryCreators(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/BasicDeserializerFactory$CreatorCollectionState;Z)V */
    public static void _addExplicitFactoryCreators(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).beanDesc;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).creators;
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).annotationIntrospector();
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).vchecker;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).creatorParams;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o6).getFactoryMethods();
                    o11 = ((api.java.util.List) o0).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o11).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o11).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o8).findCreatorAnnotation(o1, o0);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterCount();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o1 != null) { block = 7; continue; }
                case 3:
                    if (arg3 == 0) { block = 1; continue; }
                case 4:
                    if (i2 != i4) { block = 1; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o9).isCreatorVisible(o0);
                    if (i1 == 0) { block = 1; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).addImplicitFactoryCandidate(o0);
                    block = 1; continue;
                case 7:
                    o5 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (o1 != o5) { block = 9; continue; }
                case 8:
                    block = 1; continue;
                case 9:
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o7).setDefaultCreator(o0);
                    block = 1; continue;
                case 11:
                    o2 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    if (i1 == i4) { block = 15; continue; }
                case 12:
                    i2 = 2;
                    if (i1 == i2) { block = 14; continue; }
                case 13:
                    o1 = ((api.java.util.Map) o10).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    o4 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    o5 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector.DEFAULT;
                    o0 = self;
                    o1 = arg1;
                    o2 = o6;
                    o3 = o7;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0)._addExplicitAnyCreator(o1, o2, o3, o4, o5);
                    block = 16; continue;
                case 14:
                    o1 = ((api.java.util.Map) o10).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o1);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitPropertyCreator(arg1, o6, o7, o0);
                    block = 16; continue;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.construct(o8, o0, o3);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitDelegatingCreator(arg1, o6, o7, o0);
                case 16:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).increaseExplicitFactoryCount();
                    block = 1; continue;
                case 17:
                    return;
            }
        }
    }

    /** _addExplicitPropertyCreator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Lcom/fasterxml/jackson/databind/deser/impl/CreatorCandidate;)V */
    public static void _addExplicitPropertyCreator(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramCount();
                    o1 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o9 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).injection(i2);
                    o8 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).parameter(i2);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).paramName(i2);
                    if (o3 != null) { block = 8; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findUnwrappingNameTransformer(o8);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._reportUnwrappedCreatorProperty(arg1, arg2, o8);
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).findImplicitParamName(i2);
                    if (o3 != null) { block = 8; continue; }
                case 6:
                    if (o9 != null) { block = 8; continue; }
                case 7:
                    o4 = api.java.lang.Integer.valueOf(i2);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) arg4};
                    o5 = "Argument #%d has no property name, is not Injectable: can not use as Creator %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg2, o5, o4);
                case 8:
                    o6 = o3;
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    i7 = i2;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o3).constructCreatorProperty(o4, o5, o6, i7, o8, o9);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) arg4).creator();
                    iA2 = 1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg3).addPropertyCreator(arg1, iA2, o1);
                    return;
            }
        }
    }

    /** _addImplicitConstructorCreators(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/BasicDeserializerFactory$CreatorCollectionState;Ljava/util/List;)V */
    public static void _addImplicitConstructorCreators(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null, o24 = null, o25 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    o0 = arg2;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).beanDesc;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creators;
                    o11 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).annotationIntrospector();
                    o12 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).vchecker;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o1).getConstructorDetector();
                    i13 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) o0).singleArgCreatorDefaultsToProperties();
                    o14 = ((api.java.util.List) arg3).iterator();
                    i16 = 0;
                    o16 = null;
                case 1:
                    i0 = ((api.java.util.Iterator) o14).hasNext();
                    if (i0 == 0) { block = 45; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o14).next();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.class);
                    i5 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).paramCount();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).creator();
                    i0 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i5 != i0) { block = 14; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).propertyDef(i3);
                    if (i13 != 0) { block = 9; continue; }
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._checkIfCreatorPropertyBased(o11, o4, o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o12).isCreatorVisible(o4);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._handleSingleArgumentCreator(o10, o4, i3, i1);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).removeConstructors();
                case 8:
                    o24 = o12;
                    i22 = i13;
                    o23 = o14;
                    block = 37; continue;
                case 9:
                    o17 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).injection(i3);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).paramName(i3);
                    if (o0 != null) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).findImplicitParamName(i3);
                    if (o0 != null) { block = 13; continue; }
                case 11:
                    if (o17 != null) { block = 13; continue; }
                case 12:
                    block = 8; continue;
                case 13:
                    o5 = o0;
                    i18 = 0;
                    o18 = null;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).parameter(i3);
                    o0 = self;
                    o1 = arg1;
                    o2 = o9;
                    i15 = i3;
                    o3 = o5;
                    o5 = o4;
                    i4 = i18;
                    o19 = o5;
                    o5 = o6;
                    o6 = o17;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    o0 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[] {(api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0};
                    o4 = o19;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).addPropertyCreator(o4, i15, o0);
                    block = 8; continue;
                case 14:
                    i15 = i3;
                    o3 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i5];
                    i0 = -1;
                    i2 = i0;
                    i1 = i15;
                    i17 = i1;
                    i18 = i17;
                case 15:
                    if (i1 >= i5) { block = 30; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o4).getParameter(i1);
                    o19 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o6).propertyDef(i1);
                    o20 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o11).findInjectableValue(o0);
                    if (o19 != null) { block = 18; continue; }
                case 17:
                    i21 = 0;
                    o21 = null;
                    block = 19; continue;
                case 18:
                    o21 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o19).getFullName();
                case 19:
                    if (o19 == null) { block = 23; continue; }
                case 20:
                    i19 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o19).isExplicitlyNamed();
                    if (i19 == 0) { block = 23; continue; }
                case 21:
                    i17 = i17 + 1;
                    arg3 = o0;
                    o0 = self;
                    i19 = i1;
                    o1 = arg1;
                    i15 = i2;
                    o2 = o9;
                    i22 = i13;
                    o13 = o3;
                    o3 = o21;
                    o23 = o14;
                    o14 = o4;
                    i4 = i19;
                    o24 = o12;
                    i12 = i5;
                    o5 = arg3;
                    o25 = o6;
                    o6 = o20;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    ((Object[]) o13)[i19] = o0;
                case 22:
                    i2 = i15;
                    block = 29; continue;
                case 23:
                    arg3 = o0;
                    i19 = i1;
                    i15 = i2;
                    o25 = o6;
                    o24 = o12;
                    i22 = i13;
                    o23 = o14;
                    o13 = o3;
                    o14 = o4;
                    i12 = i5;
                    if (o20 == null) { block = 25; continue; }
                case 24:
                    i18 = i18 + 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = o9;
                    o3 = o21;
                    i4 = i19;
                    o5 = arg3;
                    o6 = o20;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    ((Object[]) o13)[i19] = o0;
                    block = 22; continue;
                case 25:
                    o0 = arg3;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o11).findUnwrappingNameTransformer(o0);
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._reportUnwrappedCreatorProperty(o8, o9, o0);
                    block = 22; continue;
                case 27:
                    if (i15 >= 0) { block = 22; continue; }
                case 28:
                    i2 = i19;
                case 29:
                    i1 = i19 + 1;
                    i5 = i12;
                    o3 = o13;
                    o4 = o14;
                    i13 = i22;
                    o14 = o23;
                    o12 = o24;
                    o6 = o25;
                    i15 = 0;
                    o15 = null;
                    block = 15; continue;
                case 30:
                    i15 = i2;
                    o25 = o6;
                    o24 = o12;
                    i22 = i13;
                    o23 = o14;
                    o13 = o3;
                    o14 = o4;
                    i12 = i5;
                    if (i17 > 0) { block = 32; continue; }
                case 31:
                    if (i18 <= 0) { block = 41; continue; }
                case 32:
                    i0 = i17 + i18;
                    if (i0 != i12) { block = 34; continue; }
                case 33:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).addPropertyCreator(o14, i0, o13);
                    block = 37; continue;
                case 34:
                    i0 = 0;
                    o0 = null;
                    if (i17 != 0) { block = 38; continue; }
                case 35:
                    i1 = i18 + 1;
                    if (i1 != i12) { block = 38; continue; }
                case 36:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).addDelegatingCreator(o14, i0, o13, i0);
                case 37:
                    i13 = i22;
                    o14 = o23;
                    o12 = o24;
                    block = 1; continue;
                case 38:
                    o0 = o25;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o0).findImplicitParamName(i15);
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).isEmpty();
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o0 = api.java.lang.Integer.valueOf(i15);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o14};
                    o1 = "Argument #%d of constructor %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o8).reportBadTypeDefinition(o9, o1, o0);
                case 41:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).hasDefaultCreator();
                    if (i0 != 0) { block = 37; continue; }
                case 42:
                    if (o16 != null) { block = 44; continue; }
                case 43:
                    o16 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o16).$init();
                case 44:
                    o0 = o16;
                    ((api.java.util.List) o0).add(o14);
                    o16 = o0;
                    block = 37; continue;
                case 45:
                    o24 = o12;
                    if (o16 == null) { block = 49; continue; }
                case 46:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).hasDelegatingCreator();
                    if (i0 != 0) { block = 49; continue; }
                case 47:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).hasPropertyBasedCreator();
                    if (i0 != 0) { block = 49; continue; }
                case 48:
                    o0 = self;
                    o1 = arg1;
                    o2 = o9;
                    o3 = o24;
                    o4 = o11;
                    o5 = o10;
                    o6 = o16;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0)._checkImplicitlyNamedConstructors(o1, o2, o3, o4, o5, o6);
                case 49:
                    return;
            }
        }
    }

    /** _addImplicitFactoryCreators(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/BasicDeserializerFactory$CreatorCollectionState;Ljava/util/List;)V */
    public static void _addImplicitFactoryCreators(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null, o20 = null, o21 = null, o22 = null, o24 = null, o25 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i13 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i23 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    o0 = arg2;
                    o9 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).beanDesc;
                    o10 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creators;
                    o11 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) arg2).annotationIntrospector();
                    o12 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).vchecker;
                    o13 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creatorParams;
                    o14 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o14).hasNext();
                    if (i0 == 0) { block = 34; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o14).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate.class);
                    i15 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o0).paramCount();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o0).creator();
                    o1 = ((api.java.util.Map) o13).get(o6);
                    o16 = o1;
                    o16 = bridge.Runtime.cast(o16, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    i1 = 1;
                    if (i15 == i1) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i5 = 0;
                    o5 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCandidate) o0).propertyDef(i5);
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._checkIfCreatorPropertyBased(o11, o6, o0);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) o12).isCreatorVisible(o6);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._handleSingleArgumentCreator(o10, o6, i5, i1);
                    if (o0 == null) { block = 1; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.class);
                    ((api.com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder) o0).removeConstructors();
                    block = 1; continue;
                case 7:
                    o4 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i15];
                    i17 = 0;
                    o17 = null;
                    i3 = i5;
                    i18 = i3;
                    i19 = i18;
                    o20 = o17;
                case 8:
                    if (i3 >= i15) { block = 25; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o6).getParameter(i3);
                    if (o16 != null) { block = 11; continue; }
                case 10:
                    o0 = o17;
                    block = 12; continue;
                case 11:
                    o0 = ((Object[]) o16)[i3];
                case 12:
                    o21 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o11).findInjectableValue(o2);
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o22 = o17;
                    block = 15; continue;
                case 14:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o0).getFullName();
                    o22 = o1;
                case 15:
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o0).isExplicitlyNamed();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i18 = i18 + 1;
                    o0 = self;
                    o1 = arg1;
                    arg2 = o2;
                    o2 = o9;
                    i23 = i3;
                    o3 = o22;
                    o24 = o12;
                    o12 = o4;
                    i4 = i23;
                    o25 = o13;
                    i13 = i5;
                    o5 = arg2;
                    arg3 = o14;
                    o14 = o6;
                    o6 = o21;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    ((Object[]) o12)[i23] = o0;
                    block = 24; continue;
                case 18:
                    arg2 = o2;
                    i23 = i3;
                    o24 = o12;
                    o25 = o13;
                    arg3 = o14;
                    o12 = o4;
                    i13 = i5;
                    o14 = o6;
                    if (o21 == null) { block = 20; continue; }
                case 19:
                    i19 = i19 + 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = o9;
                    o3 = o22;
                    i4 = i23;
                    o5 = arg2;
                    o6 = o21;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0).constructCreatorProperty(o1, o2, o3, i4, o5, o6);
                    ((Object[]) o12)[i23] = o0;
                    block = 24; continue;
                case 20:
                    o0 = arg2;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o11).findUnwrappingNameTransformer(o0);
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._reportUnwrappedCreatorProperty(o8, o9, o0);
                    block = 24; continue;
                case 22:
                    if (o20 != null) { block = 24; continue; }
                case 23:
                    o20 = o0;
                case 24:
                    i3 = i23 + 1;
                    o4 = o12;
                    i5 = i13;
                    o6 = o14;
                    o12 = o24;
                    o13 = o25;
                    o14 = arg3;
                    block = 8; continue;
                case 25:
                    o24 = o12;
                    o25 = o13;
                    arg3 = o14;
                    o12 = o4;
                    i13 = i5;
                    o14 = o6;
                    if (i18 > 0) { block = 27; continue; }
                case 26:
                    if (i19 <= 0) { block = 33; continue; }
                case 27:
                    i0 = i18 + i19;
                    if (i0 != i15) { block = 29; continue; }
                case 28:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).addPropertyCreator(o14, i13, o12);
                    block = 33; continue;
                case 29:
                    if (i18 != 0) { block = 32; continue; }
                case 30:
                    i0 = i19 + 1;
                    if (i0 != i15) { block = 32; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o10).addDelegatingCreator(o14, i13, o12, i13);
                    block = 33; continue;
                case 32:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) o20).getIndex();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o14};
                    o1 = "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) o8).reportBadTypeDefinition(o9, o1, o0);
                case 33:
                    o14 = arg3;
                    o12 = o24;
                    o13 = o25;
                    block = 1; continue;
                case 34:
                    return;
            }
        }
    }

    /** _addRecordConstructor(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/BasicDeserializerFactory$CreatorCollectionState;Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;Ljava/util/List;)V */
    public static void _addRecordConstructor(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null;
        int i2 = 0, i5 = 0, i7 = 0, i10 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) arg3).getParameterCount();
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o4 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i2];
                    i5 = 0;
                    o5 = null;
                    i13 = i5;
                case 1:
                    if (i13 >= i2) { block = 9; continue; }
                case 2:
                    o11 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o1).getParameter(i13);
                    o12 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findInjectableValue(o11);
                    o6 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).findNameForDeserialization(o11);
                    if (o6 == null) { block = 4; continue; }
                case 3:
                    i7 = ((api.com.fasterxml.jackson.databind.PropertyName) o6).isEmpty();
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    o14 = arg4;
                    block = 7; continue;
                case 5:
                    o14 = arg4;
                case 6:
                    o9 = o6;
                    block = 8; continue;
                case 7:
                    o6 = ((api.java.util.List) o14).get(i13);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o6 = api.com.fasterxml.jackson.databind.PropertyName.construct(o6);
                    block = 6; continue;
                case 8:
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).beanDesc;
                    o6 = self;
                    o7 = arg1;
                    i10 = i13;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o6).constructCreatorProperty(o7, o8, o9, i10, o11, o12);
                    ((Object[]) o4)[i13] = o6;
                    i13 = i13 + 1;
                    block = 1; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creators;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o0).addPropertyCreator(o1, i5, o4);
                    return;
            }
        }
    }

    /** _constructDefaultValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object _constructDefaultValueInstantiator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o0).getDefaultVisibilityChecker(o1, o2);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).getConstructorDetector();
                    o7 = api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) o7).$init(arg2, o0);
                    o8 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findCreatorsFromProperties(arg1, arg2);
                    o0 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState.$allocate();
                    o3 = o0;
                    o4 = arg1;
                    o5 = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o3).$init(o4, o5, o6, o7, o8);
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) o1).requireCtorAnnotation();
                    i2 = i2 ^ 1;
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitFactoryCreators(arg1, o0, i2);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isConcrete();
                    if (i2 == 0) { block = 10; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isRecordType();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util.findRecordConstructor(arg1, arg2, o2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addRecordConstructor(arg1, o0, o3, o2);
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creators;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg2).constructValueInstantiator(arg1);
                    return arg1;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).isNonStaticInnerClass();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    iA2 = ((api.com.fasterxml.jackson.databind.cfg.ConstructorDetector) o1).shouldIntrospectorImplicitConstructors(arg2);
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addExplicitConstructorCreators(arg1, o0, iA2);
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasImplicitConstructorCandidates();
                    if (iA2 == 0) { block = 10; continue; }
                case 7:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasExplicitFactories();
                    if (iA2 != 0) { block = 10; continue; }
                case 8:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasExplicitConstructors();
                    if (iA2 != 0) { block = 10; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).implicitConstructorCandidates();
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addImplicitConstructorCreators(arg1, o0, arg2);
                case 10:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasImplicitFactoryCandidates();
                    if (iA2 == 0) { block = 14; continue; }
                case 11:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasExplicitFactories();
                    if (iA2 != 0) { block = 14; continue; }
                case 12:
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).hasExplicitConstructors();
                    if (iA2 != 0) { block = 14; continue; }
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).implicitFactoryCandidates();
                    ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._addImplicitFactoryCreators(arg1, o0, arg2);
                case 14:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$CreatorCollectionState) o0).creators;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg2).constructValueInstantiator(arg1);
                    return arg1;
            }
        }
    }

    /** _findCreatorsFromProperties(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;)Ljava/util/Map; */
    public static Object _findCreatorsFromProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyMap();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findProperties();
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o2).getConstructorParameters();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) o4).getOwner();
                    o6 = ((api.java.util.Map) o0).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[].class);
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) o4).getIndex();
                    if (o6 != null) { block = 8; continue; }
                case 5:
                    i6 = ((api.java.util.Map) o0).isEmpty();
                    if (i6 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                case 7:
                    i6 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) o5).getParameterCount();
                    o6 = new api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition[i6];
                    ((api.java.util.Map) o0).put(o5, o6);
                    block = 10; continue;
                case 8:
                    o7 = ((Object[]) o6)[i4];
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o7 = api.java.lang.Integer.valueOf(i4);
                    o8 = ((Object[]) o6)[i4];
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o7, (api.java.lang.Object) o5, (api.java.lang.Object) o8, (api.java.lang.Object) o2};
                    o7 = "Conflict: parameter #%d of %s bound to more than one property; %s vs %s";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg2, o7, o5);
                case 10:
                    ((Object[]) o6)[i4] = o2;
                    block = 3; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** _findCustomArrayDeserializer(Lcom/fasterxml/jackson/databind/type/ArrayType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomArrayDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findArrayDeserializer(o3, o4, o5, o6, o7);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomBeanDeserializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomBeanDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o1).findBeanDeserializer(arg1, arg2, arg3);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomCollectionDeserializer(Lcom/fasterxml/jackson/databind/type/CollectionType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomCollectionDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findCollectionDeserializer(o3, o4, o5, o6, o7);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomCollectionLikeDeserializer(Lcom/fasterxml/jackson/databind/type/CollectionLikeType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomCollectionLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findCollectionLikeDeserializer(o3, o4, o5, o6, o7);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomEnumDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomEnumDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o1).findEnumDeserializer(arg1, arg2, arg3);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomMapDeserializer(Lcom/fasterxml/jackson/databind/type/MapType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomMapDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findMapDeserializer(o3, o4, o5, o6, o7, o8);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomMapLikeDeserializer(Lcom/fasterxml/jackson/databind/type/MapLikeType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/KeyDeserializer;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomMapLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findMapLikeDeserializer(o3, o4, o5, o6, o7, o8);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomReferenceDeserializer(Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomReferenceDeserializer(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o2).findReferenceDeserializer(o3, o4, o5, o6, o7);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findCustomTreeNodeDeserializer(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCustomTreeNodeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).deserializers();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.Deserializers.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.Deserializers) o1).findTreeNodeDeserializer(arg1, arg2, arg3);
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findJsonValueFor(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object _findJsonValueFor(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).introspect(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg1).findJsonValueMethod();
                    return arg1;
            }
        }
    }

    /** _findRemappedType(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _findRemappedType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).constructType(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).mapAbstractType(arg1, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).hasRawClass(arg2);
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** _getSetterInfo(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/PropertyMetadata;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object _getSetterInfo(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 10; continue; }
                case 1:
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSetterInfo(o1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o0).nonDefaultValueNulls();
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) o0).nonDefaultContentNulls();
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getType();
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getConfigOverride(arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg2).getSetterInfo();
                    if (arg2 == null) { block = 11; continue; }
                case 6:
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg2).nonDefaultValueNulls();
                    o2 = o1;
                case 8:
                    if (o0 != null) { block = 11; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg2).nonDefaultContentNulls();
                    o0 = arg2;
                    block = 11; continue;
                case 10:
                    o0 = o2;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultSetterInfo();
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg1).nonDefaultValueNulls();
                case 13:
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonSetter$Value) arg1).nonDefaultContentNulls();
                case 15:
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg3).withNulls(o2, o0);
                case 18:
                    return arg3;
            }
        }
    }

    /** _handleSingleArgumentCreator(Lcom/fasterxml/jackson/databind/deser/impl/CreatorCollector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;ZZ)Z */
    public static int _handleSingleArgumentCreator(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams) arg2).getRawParameterType(i0);
                    o2 = api.java.lang.String.class;
                    i3 = 1;
                    if (o1 == o2) { block = 42; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_CHAR_SEQUENCE;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 42; continue;
                case 3:
                    o2 = api.java.lang.Integer.TYPE;
                    if (o1 == o2) { block = 38; continue; }
                case 4:
                    o2 = api.java.lang.Integer.class;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 38; continue;
                case 6:
                    o2 = api.java.lang.Long.TYPE;
                    if (o1 == o2) { block = 34; continue; }
                case 7:
                    o2 = api.java.lang.Long.class;
                    if (o1 != o2) { block = 9; continue; }
                case 8:
                    block = 34; continue;
                case 9:
                    o2 = api.java.lang.Double.TYPE;
                    if (o1 == o2) { block = 30; continue; }
                case 10:
                    o2 = api.java.lang.Double.class;
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    block = 30; continue;
                case 12:
                    o2 = api.java.lang.Boolean.TYPE;
                    if (o1 == o2) { block = 26; continue; }
                case 13:
                    o2 = api.java.lang.Boolean.class;
                    if (o1 != o2) { block = 15; continue; }
                case 14:
                    block = 26; continue;
                case 15:
                    o2 = api.java.math.BigInteger.class;
                    if (o1 != o2) { block = 19; continue; }
                case 16:
                    if (arg3 != 0) { block = 18; continue; }
                case 17:
                    if (arg4 == 0) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addBigIntegerCreator(arg2, arg3);
                case 19:
                    o2 = api.java.math.BigDecimal.class;
                    if (o1 != o2) { block = 23; continue; }
                case 20:
                    if (arg3 != 0) { block = 22; continue; }
                case 21:
                    if (arg4 == 0) { block = 23; continue; }
                case 22:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addBigDecimalCreator(arg2, arg3);
                case 23:
                    if (arg3 == 0) { block = 25; continue; }
                case 24:
                    arg4 = 0;
                    oA4 = null;
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addDelegatingCreator(arg2, arg3, oA4, i0);
                    return i3;
                case 25:
                    return i0;
                case 26:
                    if (arg3 != 0) { block = 28; continue; }
                case 27:
                    if (arg4 == 0) { block = 29; continue; }
                case 28:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addBooleanCreator(arg2, arg3);
                case 29:
                    return i3;
                case 30:
                    if (arg3 != 0) { block = 32; continue; }
                case 31:
                    if (arg4 == 0) { block = 33; continue; }
                case 32:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addDoubleCreator(arg2, arg3);
                case 33:
                    return i3;
                case 34:
                    if (arg3 != 0) { block = 36; continue; }
                case 35:
                    if (arg4 == 0) { block = 37; continue; }
                case 36:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addLongCreator(arg2, arg3);
                case 37:
                    return i3;
                case 38:
                    if (arg3 != 0) { block = 40; continue; }
                case 39:
                    if (arg4 == 0) { block = 41; continue; }
                case 40:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addIntCreator(arg2, arg3);
                case 41:
                    return i3;
                case 42:
                    if (arg3 != 0) { block = 44; continue; }
                case 43:
                    if (arg4 == 0) { block = 45; continue; }
                case 44:
                    ((api.com.fasterxml.jackson.databind.deser.impl.CreatorCollector) arg1).addStringCreator(arg2, arg3);
                case 45:
                    return i3;
            }
        }
    }

    /** _hasCreatorAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z */
    public static int _hasCreatorAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findCreatorAnnotation(arg1, arg2);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (arg1 == arg2) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** _mapAbstractCollectionType(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/type/CollectionType; */
    public static Object _mapAbstractCollectionType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$ContainerDefaultMappings.findCollectionFallback(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getTypeFactory();
                    i1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg2).constructSpecializedType(arg1, o0, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.CollectionType.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _mapAbstractMapType(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/type/MapType; */
    public static Object _mapAbstractMapType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$ContainerDefaultMappings.findMapFallback(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getTypeFactory();
                    i1 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg2).constructSpecializedType(arg1, o0, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.type.MapType.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _reportUnwrappedCreatorProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;)V */
    public static void _reportUnwrappedCreatorProperty(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        iA3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg3).getIndex();
        arg3 = api.java.lang.Integer.valueOf(iA3);
        arg3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3};
        o0 = "Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported";
        ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg2, o0, arg3);
        return;
    }

    /** _valueInstantiatorInstance(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object _valueInstantiatorInstance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg3 instanceof api.com.fasterxml.jackson.databind.deser.ValueInstantiator ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.deser.ValueInstantiator.class);
                    return arg3;
                case 4:
                    i1 = (arg3 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class.class);
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg3);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.deser.ValueInstantiator.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg3);
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getHandlerInstantiator();
                    if (o0 == null) { block = 11; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o0).valueInstantiatorInstance(arg1, arg2, arg3);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    return arg2;
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg3, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.ValueInstantiator.class);
                    return arg1;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = "; expected Class<ValueInstantiator>";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "AnnotationIntrospector returned key deserializer definition of type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg3 = ((api.java.lang.Object) arg3).$getClass();
                    arg3 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = "; expected type KeyDeserializer or Class<KeyDeserializer> instead";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** constructCreatorProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/PropertyName;ILcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;Lcom/fasterxml/jackson/annotation/JacksonInject$Value;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object constructCreatorProperty(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o11 = arg5;
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o2 != null) { block = 3; continue; }
                case 1:
                    o3 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                case 2:
                    o9 = o3;
                    block = 4; continue;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).hasRequiredMarker(o11);
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyDescription(o11);
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyIndex(o11);
                    o6 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findPropertyDefaultValue(o11);
                    o3 = api.com.fasterxml.jackson.databind.PropertyMetadata.construct(o3, o4, o5, o6);
                    block = 2; continue;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg5).getType();
                    o12 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, o11, o3);
                    o10 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    o5 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findWrapperName(o11);
                    o2 = o10;
                    o3 = arg3;
                    o4 = o12;
                    o6 = arg5;
                    o7 = o9;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o2).$init(o3, o4, o5, o6, o7);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o12).getTypeHandler();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(o8, o12);
                case 6:
                    o5 = o2;
                    o13 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._getSetterInfo(arg1, o10, o9);
                    o4 = ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o10).getWrapperName();
                    o6 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassAnnotations();
                    o2 = arg3;
                    o3 = o12;
                    o7 = arg5;
                    i8 = arg4;
                    o9 = arg6;
                    o10 = o13;
                    o2 = api.com.fasterxml.jackson.databind.deser.CreatorProperty.construct(o2, o3, o4, o5, o6, o7, i8, o9, o10);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findDeserializerFromAnnotation(arg1, o11);
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o12).getValueHandler();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                case 8:
                    if (o3 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handlePrimaryContextualization(o3, o2, o12);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).withValueDeserializer(o1);
                case 10:
                    return o2;
            }
        }
    }

    /** constructEnumResolver(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/util/EnumResolver; */
    public static Object constructEnumResolver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg3).getMember();
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).isEnabled(o1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o0, i1);
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.constructUsingMethod(arg2, arg1, arg3);
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.util.EnumResolver.constructFor(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** createArrayDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/ArrayType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createArrayDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o6 = ((api.com.fasterxml.jackson.databind.type.ArrayType) arg2).getContentType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getValueHandler();
                    o7 = o0;
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getTypeHandler();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, o6);
                case 2:
                    o8 = o0;
                    o0 = self;
                    o1 = arg2;
                    o2 = arg1;
                    o3 = arg3;
                    o4 = o8;
                    o5 = o7;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0)._findCustomArrayDeserializer(o1, o2, o3, o4, o5);
                    if (o0 != null) { block = 9; continue; }
                case 3:
                    if (o7 != null) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o6).getRawClass();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o6).isPrimitive();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers.forType(o0);
                    return arg1;
                case 6:
                    o1 = api.java.lang.String.class;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer.instance;
                    return arg1;
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer) o0).$init(arg2, o7, o8);
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasDeserializerModifiers();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).deserializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o2).modifyArrayDeserializer(arg1, arg2, arg3, o0);
                    block = 11; continue;
                case 13:
                    return o0;
            }
        }
    }

    /** createCollectionDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/CollectionType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createCollectionDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(o8, o0);
                case 2:
                    o9 = o2;
                    o2 = self;
                    o3 = arg2;
                    o4 = o8;
                    o5 = arg3;
                    o6 = o9;
                    o7 = o1;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2)._findCustomCollectionDeserializer(o3, o4, o5, o6, o7);
                    if (o2 != null) { block = 6; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o4 = api.java.util.EnumSet.class;
                    i3 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer) o2).$init(o0, o3);
                case 6:
                    if (o2 != null) { block = 24; continue; }
                case 7:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isInterface();
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (i3 == 0) { block = 14; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._mapAbstractCollectionType(arg2, o8);
                    if (o3 != null) { block = 13; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getTypeHandler();
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o2 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.constructForNonPOJO(arg3);
                    block = 14; continue;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Cannot find a deserializer for non-concrete Collection type ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o8).introspectForCreation(o3);
                    arg2 = o3;
                case 14:
                    if (o2 != null) { block = 24; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findValueInstantiator(arg1, arg3);
                    i3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o2).canCreateUsingDefault();
                    if (i3 != 0) { block = 20; continue; }
                case 16:
                    o3 = api.java.util.concurrent.ArrayBlockingQueue.class;
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(o3);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer) arg1).$init(arg2, o1, o9, o2);
                    return arg1;
                case 18:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.findForCollection(arg1, arg2);
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    return arg1;
                case 20:
                    arg1 = api.java.lang.String.class;
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(arg1);
                    if (iA1 == 0) { block = 23; continue; }
                case 21:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer) arg1).$init(arg2, o1, o2);
                case 22:
                    o2 = arg1;
                    block = 24; continue;
                case 23:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.CollectionDeserializer) arg1).$init(arg2, o1, o9, o2);
                    block = 22; continue;
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 28; continue; }
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 26:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o0).modifyCollectionDeserializer(o8, arg2, arg3, o2);
                    block = 26; continue;
                case 28:
                    return o2;
            }
        }
    }

    /** createCollectionLikeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/CollectionLikeType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createCollectionLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o7 = o1;
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, o0);
                    o6 = o0;
                    block = 3; continue;
                case 2:
                    o6 = o1;
                case 3:
                    o2 = self;
                    o3 = arg2;
                    o4 = arg1;
                    o5 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2)._findCustomCollectionLikeDeserializer(o3, o4, o5, o6, o7);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasDeserializerModifiers();
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).deserializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o2).modifyCollectionLikeDeserializer(arg1, arg2, arg3, o0);
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** createEnumDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createEnumDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findCustomEnumDeserializer(o1, o0, arg3);
                    if (o2 != null) { block = 16; continue; }
                case 1:
                    o3 = api.java.lang.Enum.class;
                    if (o1 != o3) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.constructForNonPOJO(arg3);
                    return arg1;
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._constructDefaultValueInstantiator(arg1, arg3);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    i4 = 0;
                    o4 = null;
                    block = 6; continue;
                case 5:
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).getFromObjectArguments(o4);
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getFactoryMethods();
                    o5 = ((api.java.util.List) o5).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i7 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._hasCreatorAnnotation(arg1, o6);
                    if (i7 == 0) { block = 7; continue; }
                case 9:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o6).getParameterCount();
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer.deserializerForNoArgsCreator(o0, o1, o6);
                    block = 14; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o6).getRawReturnType();
                    i2 = ((api.java.lang.Class) o2).isAssignableFrom(o1);
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o6).$toString();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                    o5 = "Invalid `@JsonCreator` annotated Enum factory method [%s]: needs to return compatible type";
                    o2 = api.java.lang.String.format(o5, o2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, o2);
                case 13:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer.deserializerForCreator(o0, o1, o6, o3, o4);
                case 14:
                    if (o2 != null) { block = 16; continue; }
                case 15:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findJsonValueAccessor();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).constructEnumResolver(o1, o0, arg1);
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumDeserializer) o2).$init(arg1, o1);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 20; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 18:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).modifyEnumDeserializer(o0, arg2, arg3, o2);
                    block = 18; continue;
                case 20:
                    return o2;
            }
        }
    }

    /** createKeyDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object createKeyDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasKeyDeserializers();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).introspectClassAnnotations$2(arg2);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o3).keyDeserializers();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 2:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o3).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.KeyDeserializers.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.KeyDeserializers) o2).findKeyDeserializer(arg2, o0, o1);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o2;
                case 6:
                    if (o2 != null) { block = 13; continue; }
                case 7:
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).introspectClassAnnotations(o1);
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findKeyDeserializerFromAnnotation(arg1, o1);
                    if (o2 != null) { block = 13; continue; }
                case 10:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isEnumType();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._createEnumKeyDeserializer(arg1, arg2);
                    block = 13; continue;
                case 12:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers.findStringBasedKeyDeserializer(o0, arg2);
                case 13:
                    if (o2 == null) { block = 18; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 18; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 16:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o1).modifyKeyDeserializer(o0, arg2, o2);
                    block = 16; continue;
                case 18:
                    return o2;
            }
        }
    }

    /** createMapDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/MapType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createMapDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    o9 = arg2;
                    o10 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o11 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg2).getKeyType();
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o16 = o1;
                    o16 = bridge.Runtime.cast(o16, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o11).getValueHandler();
                    o15 = o1;
                    o15 = bridge.Runtime.cast(o15, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7).findTypeDeserializer(o10, o0);
                    o17 = o0;
                    block = 3; continue;
                case 2:
                    o17 = o1;
                case 3:
                    o0 = self;
                    o1 = arg2;
                    o2 = o10;
                    o3 = arg3;
                    o4 = o15;
                    o5 = o17;
                    o6 = o16;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o0)._findCustomMapDeserializer(o1, o2, o3, o4, o5, o6);
                    if (o0 != null) { block = 36; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = api.java.util.EnumMap.class;
                    i3 = ((api.java.lang.Class) o2).isAssignableFrom(o1);
                    i18 = 0;
                    o18 = null;
                    if (i3 == 0) { block = 11; continue; }
                case 5:
                    if (o1 != o2) { block = 7; continue; }
                case 6:
                    o12 = arg3;
                    o2 = o18;
                    block = 8; continue;
                case 7:
                    o12 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7).findValueInstantiator(o8, o12);
                    o2 = o0;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o11).isEnumImplType();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o11 = api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer.$allocate();
                    i3 = 0;
                    o3 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = o11;
                    o1 = arg2;
                    o4 = o16;
                    o5 = o17;
                    ((api.com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer) o0).$init(o1, o2, o3, o4, o5, o6);
                    block = 12; continue;
                case 10:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Cannot construct EnumMap; generic (key) type not available";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 11:
                    o12 = arg3;
                case 12:
                    if (o0 != null) { block = 35; continue; }
                case 13:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isInterface();
                    if (i1 != 0) { block = 20; continue; }
                case 14:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 20; continue;
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.JavaUtilCollectionsDeserializers.findForMap(arg1, arg2);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    return o0;
                case 18:
                    o2 = o0;
                    o1 = o9;
                case 19:
                    o0 = o12;
                    block = 25; continue;
                case 20:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._mapAbstractMapType(o9, o10);
                    if (o1 == null) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o10).introspectForCreation(o1);
                    o12 = o2;
                    block = 24; continue;
                case 22:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getTypeHandler();
                    if (o0 == null) { block = 34; continue; }
                case 23:
                    o0 = api.com.fasterxml.jackson.databind.deser.AbstractDeserializer.constructForNonPOJO(arg3);
                    o1 = o9;
                case 24:
                    o2 = o0;
                    block = 19; continue;
                case 25:
                    if (o2 != null) { block = 33; continue; }
                case 26:
                    o14 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7).findValueInstantiator(o8, o0);
                    o2 = api.com.fasterxml.jackson.databind.deser.std.MapDeserializer.$allocate();
                    o12 = o2;
                    o13 = o1;
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o12).$init(o13, o14, o15, o16, o17);
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
                    o4 = api.java.util.Map.class;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o10).getDefaultPropertyIgnorals(o4, o3);
                    if (o3 != null) { block = 28; continue; }
                case 27:
                    o3 = o18;
                    block = 29; continue;
                case 28:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o3).findIgnoredForDeserialization();
                case 29:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o2).setIgnorableProperties(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o10).getDefaultPropertyInclusions(o4, o3);
                    if (o3 != null) { block = 31; continue; }
                case 30:
                    o3 = o18;
                    block = 32; continue;
                case 31:
                    o18 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o3).getIncluded();
                    block = 30; continue;
                case 32:
                    ((api.com.fasterxml.jackson.databind.deser.std.MapDeserializer) o2).setIncludableProperties(o3);
                case 33:
                    o12 = o0;
                    o0 = o2;
                    block = 37; continue;
                case 34:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find a deserializer for non-concrete Map type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o9);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 35:
                    o1 = o9;
                    block = 37; continue;
                case 36:
                    o12 = arg3;
                    block = 35; continue;
                case 37:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._factoryConfig;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).hasDeserializerModifiers();
                    if (i2 == 0) { block = 41; continue; }
                case 38:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o7)._factoryConfig;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).deserializerModifiers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 39:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 41; continue; }
                case 40:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o3).modifyMapDeserializer(o10, o1, o12, o0);
                    block = 39; continue;
                case 41:
                    return o0;
            }
        }
    }

    /** createMapLikeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/MapLikeType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createMapLikeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg2).getKeyType();
                    o1 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg2).getContentType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getValueHandler();
                    o8 = o2;
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getTypeHandler();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, o1);
                case 2:
                    o7 = o0;
                    o2 = self;
                    o3 = arg2;
                    o4 = arg1;
                    o5 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2)._findCustomMapLikeDeserializer(o3, o4, o5, o6, o7, o8);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).hasDeserializerModifiers();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o1).deserializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o2).modifyMapLikeDeserializer(arg1, arg2, arg3, o0);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** createReferenceDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createReferenceDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(o8, o0);
                case 2:
                    o0 = o2;
                    o2 = self;
                    o3 = arg2;
                    o4 = o8;
                    o5 = arg3;
                    o6 = o0;
                    o7 = o1;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) o2)._findCustomReferenceDeserializer(o3, o4, o5, o6, o7);
                    if (o2 != null) { block = 8; continue; }
                case 3:
                    o3 = api.java.util.concurrent.atomic.AtomicReference.class;
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isTypeOrSubTypeOf(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    if (o2 != o3) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findValueInstantiator(arg1, arg3);
                case 7:
                    arg3 = api.com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer) arg3).$init(arg2, arg1, o0, o1);
                    return arg3;
                case 8:
                    if (o2 == null) { block = 13; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).hasDeserializerModifiers();
                    if (iA1 == 0) { block = 13; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg1).deserializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerModifier) o0).modifyReferenceDeserializer(o8, arg2, arg3, o2);
                    block = 11; continue;
                case 13:
                    return o2;
            }
        }
    }

    /** createTreeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createTreeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findCustomTreeNodeDeserializer(arg2, arg1, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer.getDeserializer(arg2);
                    return arg1;
            }
        }
    }

    /** findContentDeserializerFromAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findContentDeserializerFromAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentDeserializer(arg2);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o0);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findDefaultDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findDefaultDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_OBJECT;
                    if (o0 == o1) { block = 29; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_SERIALIZABLE;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 29; continue;
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_STRING;
                    if (o0 == o1) { block = 28; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_CHAR_SEQUENCE;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    block = 28; continue;
                case 6:
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_ITERABLE;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != o1) { block = 13; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findTypeParameters(arg2, o1);
                    if (arg2 == null) { block = 11; continue; }
                case 8:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = ((Object[]) arg2)[i2];
                    block = 12; continue;
                case 11:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                case 12:
                    o1 = api.java.util.Collection.class;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructCollectionType$2(o1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).createCollectionDeserializer(arg1, arg2, arg3);
                    return arg1;
                case 13:
                    o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_MAP_ENTRY;
                    if (o0 != o1) { block = 17; continue; }
                case 14:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).containedTypeOrUnknown(i2);
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).containedTypeOrUnknown(i3);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, o0);
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getValueHandler();
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
                    o0 = api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer) o0).$init(arg2, arg3, arg1, o1);
                    return o0;
                case 17:
                    o1 = ((api.java.lang.Class) o0).getName();
                    i2 = ((api.java.lang.Class) o0).isPrimitive();
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    o2 = "java.";
                    i2 = ((api.java.lang.String) o1).startsWith(o2);
                    if (i2 == 0) { block = 23; continue; }
                case 19:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers.find(o0, o1);
                    if (o2 != null) { block = 21; continue; }
                case 20:
                    o2 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers.find(o0, o1);
                case 21:
                    if (o2 == null) { block = 23; continue; }
                case 22:
                    return o2;
                case 23:
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.class;
                    if (o0 != o2) { block = 25; continue; }
                case 24:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer) arg1).$init();
                    return arg1;
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findOptionalStdDeserializer(arg1, arg2, arg3);
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    return arg1;
                case 27:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers.find(o0, o1);
                    return arg1;
                case 28:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.StringDeserializer.instance;
                    return arg1;
                case 29:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    iA2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) arg2).hasAbstractTypeResolvers();
                    if (iA2 == 0) { block = 31; continue; }
                case 30:
                    arg2 = api.java.util.List.class;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findRemappedType(arg1, arg2);
                    arg3 = api.java.util.Map.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._findRemappedType(arg1, arg3);
                    block = 32; continue;
                case 31:
                    iA2 = 0;
                    arg2 = null;
                    arg1 = arg2;
                case 32:
                    arg3 = api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer) arg3).$init(arg2, arg1);
                    return arg3;
            }
        }
    }

    /** findDeserializerFromAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findDeserializerFromAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializer(arg2);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o0);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findKeyDeserializerFromAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object findKeyDeserializerFromAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeyDeserializer(arg2);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).keyDeserializerInstance(arg2, o0);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findOptionalStdDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findOptionalStdDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.instance;
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) o0).findDeserializer(arg2, arg1, arg3);
        return arg1;
    }

    /** findPropertyContentTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object findPropertyContentTypeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyContentTypeResolver(arg1, arg3, arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getContentType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, arg2);
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getSubtypeResolver();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o1).collectAndResolveSubtypesByTypeId(arg1, arg3, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o0).buildTypeDeserializer(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** findPropertyTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object findPropertyTypeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyTypeResolver(arg1, arg3, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findTypeDeserializer(arg1, arg2);
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getSubtypeResolver();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o1).collectAndResolveSubtypesByTypeId(arg1, arg3, arg2);
                case 3:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o0).buildTypeDeserializer(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    iA3 = 0;
                    arg3 = null;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    arg2 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg3, o0, arg2);
                    ((api.java.lang.Throwable) arg2).initCause(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** findTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object findTypeDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).introspectClassAnnotations(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findTypeResolver(arg1, o0, arg2);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultTyper(arg2);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o0 = o2;
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getSubtypeResolver();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o3).collectAndResolveSubtypesByTypeId(arg1, o0);
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).getDefaultImpl();
                    if (o3 != null) { block = 10; continue; }
                case 6:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).mapAbstractType(arg1, arg2);
                    if (o3 == null) { block = 10; continue; }
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o3).hasRawClass(o4);
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).defaultImpl(o3);
                case 10:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).buildTypeDeserializer(arg1, arg2, o0);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    return arg1;
                case 12:
                    arg1 = caughtError;
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg1);
                    arg2 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(o2, o0, arg2);
                    ((api.java.lang.Throwable) arg2).initCause(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** findValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object findValueInstantiator(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findValueInstantiator(o1);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._valueInstantiatorInstance(o0, o1, o2);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o1 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators.findStdValueInstantiator(o0, o1);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._constructDefaultValueInstantiator(arg1, arg2);
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).hasValueInstantiators();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o2).valueInstantiators();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.ValueInstantiators.class);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiators) o3).findValueInstantiator(o0, arg2, o1);
                    if (o1 != null) { block = 8; continue; }
                case 10:
                    o3 = ((api.java.lang.Object) o3).$getClass();
                    o3 = ((api.java.lang.Class) o3).getName();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o4 = "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadTypeDefinition(arg2, o4, o3);
                    block = 8; continue;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createContextual(arg1, arg2);
                case 13:
                    return o1;
            }
        }
    }

    /** getFactoryConfig()Lcom/fasterxml/jackson/databind/cfg/DeserializerFactoryConfig; */
    public static Object getFactoryConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        return o0;
    }

    /** hasExplicitDeserializerFor(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Z */
    public static int hasExplicitDeserializerFor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.lang.Class) arg2).isArray();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Class) arg2).getComponentType();
                    block = 0; continue;
                case 2:
                    arg1 = api.java.lang.Enum.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    i0 = 1;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    arg1 = ((api.java.lang.Class) arg2).getName();
                    o1 = "java.";
                    i1 = ((api.java.lang.String) arg1).startsWith(o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 24; continue; }
                case 5:
                    o1 = api.java.util.Collection.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o1 = api.java.util.Map.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    o1 = api.java.lang.Number.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 14; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers.find(arg2, arg1);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = i2;
                case 13:
                    return i0;
                case 14:
                    iA1 = api.com.fasterxml.jackson.databind.deser.std.JdkDeserializers.hasDeserializerFor(arg2);
                    if (iA1 != 0) { block = 23; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.CLASS_STRING;
                    if (arg2 == arg1) { block = 23; continue; }
                case 16:
                    arg1 = api.java.lang.Boolean.class;
                    if (arg2 == arg1) { block = 23; continue; }
                case 17:
                    arg1 = api.java.util.EnumMap.class;
                    if (arg2 == arg1) { block = 23; continue; }
                case 18:
                    arg1 = api.java.util.concurrent.atomic.AtomicReference.class;
                    if (arg2 != arg1) { block = 20; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    iA1 = api.com.fasterxml.jackson.databind.deser.std.DateDeserializers.hasDeserializerFor(arg2);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    return i0;
                case 22:
                    return i2;
                case 23:
                    return i0;
                case 24:
                    o1 = "com.fasterxml.";
                    iA1 = ((api.java.lang.String) arg1).startsWith(o1);
                    if (iA1 == 0) { block = 30; continue; }
                case 25:
                    arg1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA1 != 0) { block = 29; continue; }
                case 26:
                    arg1 = api.com.fasterxml.jackson.databind.util.TokenBuffer.class;
                    if (arg2 != arg1) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    i0 = i2;
                case 29:
                    return i0;
                case 30:
                    arg1 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.instance;
                    iA1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) arg1).hasDeserializerFor(arg2);
                    return iA1;
            }
        }
    }

    /** mapAbstractType(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object mapAbstractType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._mapAbstractType2(arg1, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    if (o1 == o2) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = o0;
                    block = 0; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid abstract type resolution from ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    arg2 = " to ";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    arg2 = ": latter is not a subtype of former";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** modifyTypeByAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object modifyTypeByAnnotation(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).refineDeserializationType(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** resolveMemberAndTypeAnnotations(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveMemberAndTypeAnnotations(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeyDeserializer(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).keyDeserializerInstance(arg2, o1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg3).withKeyValueHandler(o1);
                    ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                case 6:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasContentType();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentDeserializer(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o1);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withContentValueHandler(o1);
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findPropertyContentTypeDeserializer(o1, arg3, arg2);
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withContentTypeHandler(o1);
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).findPropertyTypeDeserializer(o1, arg3, arg2);
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withTypeHandler(o1);
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).refineDeserializationType(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** resolveType(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).resolveMemberAndTypeAnnotations(arg1, arg4, arg3);
        return arg1;
    }

    /** withAbstractTypeResolver(Lcom/fasterxml/jackson/databind/AbstractTypeResolver;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withAbstractTypeResolver(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).withAbstractTypeResolver(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withAdditionalDeserializers(Lcom/fasterxml/jackson/databind/deser/Deserializers;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withAdditionalDeserializers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).withAdditionalDeserializers(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withAdditionalKeyDeserializers(Lcom/fasterxml/jackson/databind/deser/KeyDeserializers;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withAdditionalKeyDeserializers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).withAdditionalKeyDeserializers(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withDeserializerModifier(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerModifier;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withDeserializerModifier(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).withDeserializerModifier(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withValueInstantiators(Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;)Lcom/fasterxml/jackson/databind/deser/DeserializerFactory; */
    public static Object withValueInstantiators(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig) o0).withValueInstantiators(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory) self).withConfig(arg1);
        return arg1;
    }
}
