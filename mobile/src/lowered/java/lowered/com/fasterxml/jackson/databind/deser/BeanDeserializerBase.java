package lowered.com.fasterxml.jackson.databind.deser;

/** BeanDeserializerBase.java (com.fasterxml.jackson.databind.deser.BeanDeserializerBase) */
public abstract class BeanDeserializerBase {
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object TEMP_PROPERTY_NAME;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/deser/SettableAnyProperty; */
    public Object _anySetter;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _arrayDelegateDeserializer;
    /** Ljava/util/Map; */
    public Object _backRefs;
    /** Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public Object _beanProperties;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _beanType;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _delegateDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ExternalTypeHandler; */
    public Object _externalTypeIdHandler;
    /** Ljava/util/Set; */
    public Object _ignorableProps;
    public boolean _ignoreAllUnknown;
    /** Ljava/util/Set; */
    public Object _includableProps;
    /** [Lcom/fasterxml/jackson/databind/deser/impl/ValueInjector; */
    public Object[] _injectables;
    public boolean _needViewProcesing;
    public boolean _nonStandardCreation;
    /** Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public Object _objectIdReader;
    /** Lcom/fasterxml/jackson/databind/deser/impl/PropertyBasedCreator; */
    public Object _propertyBasedCreator;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public Object _serializationShape;
    /** Ljava/util/HashMap; */
    public transient Object _subDeserializers;
    /** Lcom/fasterxml/jackson/databind/deser/impl/UnwrappedPropertyHandler; */
    public Object _unwrappedPropertyHandler;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;
    public boolean _vanillaProcessing;

    /** _deserializeUsingPropertyBased(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object _deserializeUsingPropertyBased(Object arg1, Object arg2);

    /** asArrayDeserializer()Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public abstract Object asArrayDeserializer();

    /** deserializeFromObject(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object deserializeFromObject(Object arg1, Object arg2);

    /** unwrappingDeserializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public abstract Object unwrappingDeserializer(Object arg1);

    /** withByNameInclusion(Ljava/util/Set;Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public abstract Object withByNameInclusion(Object arg1, Object arg2);

    /** withIgnoreAllUnknown(Z)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public abstract Object withIgnoreAllUnknown(boolean arg1);

    /** withObjectIdReader(Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public abstract Object withObjectIdReader(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = "#temporary-name";
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase.TEMP_PROPERTY_NAME = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, i0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = o0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._backRefs;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignorableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._anySetter;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._injectables;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._nonStandardCreation;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._unwrappedPropertyHandler;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._needViewProcesing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._serializationShape;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = arg2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._vanillaProcessing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._valueInstantiator;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._delegateDeserializer;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._propertyBasedCreator;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._backRefs;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignorableProps;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._anySetter;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._injectables;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._nonStandardCreation;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._unwrappedPropertyHandler;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._needViewProcesing;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._serializationShape;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = o0;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = arg2;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg2;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._vanillaProcessing;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = iA1;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdValueProperty) o0).$init(arg2, o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).withProperty(o0);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = iA1;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/util/NameTransformer;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._valueInstantiator;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._delegateDeserializer;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._propertyBasedCreator;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._backRefs;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignorableProps;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = o0;
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i0;
                    block = 5; continue;
                case 4:
                    i1 = 1;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = i1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._anySetter;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._injectables;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = o1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._objectIdReader;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = o1;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._nonStandardCreation;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = i1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._unwrappedPropertyHandler;
                    if (arg2 == null) { block = 9; continue; }
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o1).renameAll(arg2);
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o2).renameAll(arg2);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg2;
                    block = 10; continue;
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg2;
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = o1;
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._needViewProcesing;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = iA2;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._serializationShape;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = i0;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Ljava/util/Set;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._backRefs;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = o0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = arg2;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignoreAllUnknown;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = i0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = arg3;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._anySetter;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._injectables;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._nonStandardCreation;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._unwrappedPropertyHandler;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._needViewProcesing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._serializationShape;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._vanillaProcessing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).withoutProperties(arg2, arg3);
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Z)V */
    public static void initialize$7(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanType;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._valueInstantiator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._delegateDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._propertyBasedCreator;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._beanProperties;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._backRefs;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._ignorableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = o0;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = arg2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._includableProps;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._anySetter;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._injectables;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._objectIdReader;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = oA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._nonStandardCreation;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = arg2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._unwrappedPropertyHandler;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = oA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._needViewProcesing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = arg2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._serializationShape;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = oA2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg1)._vanillaProcessing;
        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBuilder;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Ljava/util/Map;Ljava/util/Set;ZLjava/util/Set;Z)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA4 = 0, iA5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getValueInstantiator();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator = o0;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps = arg5;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown = arg6;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps = arg7;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getAnySetter();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = arg3;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getInjectables();
                    iA4 = 0;
                    arg4 = null;
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    iA5 = ((api.java.util.List) arg3).isEmpty();
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA5 = ((api.java.util.List) arg3).size();
                    arg5 = new api.com.fasterxml.jackson.databind.deser.impl.ValueInjector[iA5];
                    arg3 = ((api.java.util.List) arg3).toArray(arg5);
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.deser.impl.ValueInjector[].class);
                    block = 5; continue;
                case 4:
                    arg3 = arg4;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables = arg3;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder) arg1).getObjectIdReader();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader = arg1;
                    arg5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler;
                    arg6 = 1;
                    iA7 = 0;
                    arg7 = null;
                    if (arg5 != null) { block = 11; continue; }
                case 6:
                    iA5 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDelegate();
                    if (iA5 != 0) { block = 11; continue; }
                case 7:
                    iA5 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateFromObjectWith();
                    if (iA5 != 0) { block = 11; continue; }
                case 8:
                    iA5 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDefault();
                    if (iA5 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    iA5 = iA7;
                    block = 12; continue;
                case 11:
                    iA5 = arg6;
                case 12:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = iA5;
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findExpectedFormat(arg4);
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getShape();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing = arg8;
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation;
                    if (iA2 != 0) { block = 17; continue; }
                case 13:
                    if (arg3 != null) { block = 17; continue; }
                case 14:
                    if (arg8 != 0) { block = 17; continue; }
                case 15:
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg6 = iA7;
                case 18:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = arg6;
                    return;
            }
        }
    }

    /** _findDelegateDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findDelegateDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase.TEMP_PROPERTY_NAME;
                    i3 = 0;
                    o3 = null;
                    o5 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                    o0 = o6;
                    o2 = arg2;
                    o4 = arg3;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o0).$init(o1, o2, o3, o4, o5);
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getTypeHandler();
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer.class);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg3).findTypeDeserializer(arg2);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getValueHandler();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, arg2, o6);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, o6, arg2);
                case 5:
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).forProperty(o6);
                    arg3 = api.com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.TypeWrappedDeserializer) arg3).$init(arg2, arg1);
                    return arg3;
                case 7:
                    return arg1;
            }
        }
    }

    /** throwOrReturnThrowable(Ljava/lang/Throwable;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Throwable; */
    public static Object throwOrReturnThrowable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    if (arg2 == null) { block = 7; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA2 = 0;
                    arg2 = null;
                    block = 8; continue;
                case 7:
                    iA2 = 1;
                case 8:
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 9:
                    if (iA2 == 0) { block = 12; continue; }
                case 10:
                    iA2 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
                case 13:
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 15:
                    return arg1;
            }
        }
    }

    /** _convertObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Ljava/lang/Object; */
    public static Object _convertObjectId(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).$init(arg1, arg2);
                    iA1 = (arg3 instanceof api.java.lang.String ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.String.class);
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeString(arg3);
                    block = 7; continue;
                case 2:
                    iA1 = (arg3 instanceof api.java.lang.Long ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Long.class);
                    l1 = ((api.java.lang.Long) arg3).longValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeNumber(l1);
                    block = 7; continue;
                case 4:
                    iA1 = (arg3 instanceof api.java.lang.Integer ? 1 : 0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg3).intValue();
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeNumber(iA1);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).writeObject(arg3);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) o0).asParser();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg4).deserialize(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** _delegateDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _delegateDeserializer(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._arrayDelegateDeserializer;
                case 2:
                    return o0;
            }
        }
    }

    /** _findPropertyUnwrapper(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public static Object _findPropertyUnwrapper(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getMember();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findUnwrappingNameTransformer(o0);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.CreatorProperty ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueType();
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getName();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    o2 = "Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported";
                    arg2 = api.java.lang.String.format(o2, arg2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o1, arg2);
                case 4:
                    return o0;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findSubclassDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findSubclassDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._subDeserializers;
                        if (arg3 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 2:
                    try {
                        iA3 = 0;
                        arg3 = null;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                        o1 = ((api.java.lang.Object) arg2).$getClass();
                        ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(o1);
                        arg3 = ((api.java.util.HashMap) arg3).get(o0);
                        arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 5:
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    return arg3;
                case 7:
                    arg3 = ((api.java.lang.Object) arg2).$getClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(arg3);
                    if (arg1 == null) { block = 15; continue; }
                case 8:
                    bridge.Runtime.lock(self);
                case 9:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._subDeserializers;
                        if (arg3 != null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        arg3 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) arg3).$init();
                        ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._subDeserializers = arg3;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._subDeserializers;
                        o0 = api.com.fasterxml.jackson.databind.type.ClassKey.$allocate();
                        arg2 = ((api.java.lang.Object) arg2).$getClass();
                        ((api.com.fasterxml.jackson.databind.type.ClassKey) o0).$init(arg2);
                        ((api.java.util.HashMap) arg3).put(o0, arg1);
                        bridge.Runtime.unlock(self);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 14:
                    throw (Throwable) arg1;
                case 15:
                    return arg1;
                case 16:
                    arg1 = caughtError;
                case 17:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 18:
                    throw (Throwable) arg1;
            }
        }
    }

    /** _handleByNameInclusion(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object _handleByNameInclusion(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findPropertyIgnoralByName(arg1, arg4);
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).getIgnoreUnknown();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg3).withIgnoreAllUnknown(i1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).findIgnoredForDeserialization();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg3)._ignorableProps;
                    i2 = ((api.java.util.Set) o0).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = o1;
                    block = 9; continue;
                case 5:
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    i2 = ((api.java.util.Set) o1).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init(o1);
                    ((api.java.util.Set) o2).addAll(o0);
                    o0 = o2;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg3)._includableProps;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).findPropertyInclusionByName(arg1, arg4);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) arg1).getIncluded();
                    arg1 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.combineNamesToInclude(o2, arg1);
                    if (o0 != o1) { block = 11; continue; }
                case 10:
                    if (arg1 == o2) { block = 12; continue; }
                case 11:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) arg3).withByNameInclusion(o0, arg1);
                case 12:
                    return arg3;
            }
        }
    }

    /** _handleTypedObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _handleTypedObjectId(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).getDeserializer();
                    o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).handledType();
                    o2 = ((api.java.lang.Object) arg4).$getClass();
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._convertObjectId(arg1, arg2, arg4, o0);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).generator;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).resolver;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findObjectId(arg4, o0, arg1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg1).bindItem(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) arg1).idProperty;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).setAndReturn(arg3, arg4);
                    return arg1;
                case 5:
                    return arg3;
            }
        }
    }

    /** _replaceProperty(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void _replaceProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).replace(arg3, arg4);
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 2:
                    if (i0 >= iA1) { block = 6; continue; }
                case 3:
                    o1 = ((Object[]) arg2)[i0];
                    if (o1 != arg3) { block = 5; continue; }
                case 4:
                    ((Object[]) arg2)[i0] = arg4;
                    return;
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    return;
            }
        }
    }

    /** _resolveInnerClassValuedProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _resolveInnerClassValuedProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getValueDeserializer();
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase.class);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).getValueInstantiator();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateUsingDefault();
                    if (i0 != 0) { block = 12; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getType();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getOuterClass(o0);
                    if (o1 == null) { block = 12; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    if (o1 != o2) { block = 12; continue; }
                case 4:
                    o0 = ((api.java.lang.Class) o0).getConstructors();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    if (i4 >= i2) { block = 12; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i4];
                    o6 = ((api.java.lang.reflect.Constructor) o5).getParameterTypes();
                    i7 = java.lang.reflect.Array.getLength(o6);
                    i8 = 1;
                    if (i7 != i8) { block = 11; continue; }
                case 7:
                    o6 = ((Object[]) o6)[i3];
                    i6 = ((api.java.lang.Object) o1).$equals(o6);
                    if (i6 == 0) { block = 11; continue; }
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).canOverrideAccessModifiers();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o0);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(o5, iA1);
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.InnerClassProperty) arg1).$init(arg2, o5);
                    return arg1;
                case 11:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 12:
                    return arg2;
            }
        }
    }

    /** _resolveManagedReferenceProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _resolveManagedReferenceProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getManagedReferenceName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getValueDeserializer();
                    o1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).findBackReference(o0);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getType();
                    o4 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o4);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o4};
                    o4 = "Cannot handle managed/back reference %s: no back reference property found from type %s";
                    o3 = api.java.lang.String.format(o4, o3);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o2, o3);
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o1).getType();
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getType();
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isContainerType();
                    o5 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    i5 = ((api.java.lang.Class) o5).isAssignableFrom(o6);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o6 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o0);
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o3);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) o6, (api.java.lang.Object) o3, (api.java.lang.Object) o2};
                    o3 = "Cannot handle managed/back reference %s: back reference type (%s) not compatible with managed type (%s)";
                    o2 = api.java.lang.String.format(o3, o2);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o5, o2);
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty) arg1).$init(arg2, o0, o1, i4);
                    return arg1;
            }
        }
    }

    /** _resolveMergeAndNullSettings(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/PropertyMetadata;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _resolveMergeAndNullSettings(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) arg3).getMergeInfo();
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getValueDeserializer();
                    o2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).supportsUpdate(o2);
                    if (o2 != null) { block = 4; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo) o0).fromDefaults;
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    return arg2;
                case 4:
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i2 != 0) { block = 8; continue; }
                case 5:
                    iA3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo) o0).fromDefaults;
                    if (iA3 != 0) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleBadMerge(o1);
                case 7:
                    return arg2;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo) o0).getter;
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled(o1);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(i1);
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.impl.SetterlessProperty ? 1 : 0);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.MergingSettableBeanProperty.construct(arg2, o0);
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findValueNullProvider(arg1, arg2, arg3);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).withNullProvider(arg1);
                case 12:
                    return arg2;
            }
        }
    }

    /** _resolvedObjectIdProperty(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _resolvedObjectIdProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getObjectIdInfo();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getValueDeserializer();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).getObjectIdReader();
                case 3:
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return arg2;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReferenceProperty) o0).$init(arg2, arg1);
                    return o0;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    i2 = api.com.fasterxml.jackson.databind.deser.std.StdDeserializer._neitherNull(arg2, o1);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    block = 3; continue;
                case 2:
                    o2 = o3;
                case 3:
                    if (o2 == null) { block = 12; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findObjectIdInfo(o2);
                    if (o4 == null) { block = 12; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findObjectReferenceInfo(o2, o4);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getGeneratorType();
                    o10 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdResolverInstance(o2, o0);
                    o5 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator.class;
                    if (o4 != o5) { block = 10; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).findProperty(o4);
                    if (o5 != null) { block = 8; continue; }
                case 7:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o7 = api.com.fasterxml.jackson.databind.util.ClassUtil.nameOf(o7);
                    o4 = api.com.fasterxml.jackson.databind.util.ClassUtil.name(o4);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o7, (api.java.lang.Object) o4};
                    o7 = "Invalid Object Id definition for %s: cannot find property with name %s";
                    o4 = api.java.lang.String.format(o7, o4);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o6, o4);
                case 8:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getType();
                    o6 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getScope();
                    ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator) o6).$init(o7);
                    o9 = o5;
                    o7 = o6;
                case 9:
                    o5 = o4;
                    block = 11; continue;
                case 10:
                    o4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).constructType(o4);
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o6 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class;
                    o4 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o5).findTypeParameters(o4, o6);
                    i5 = 0;
                    o5 = null;
                    o4 = ((Object[]) o4)[i5];
                    o5 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdGeneratorInstance(o2, o0);
                    o9 = o3;
                    o7 = o5;
                    block = 9; continue;
                case 11:
                    o8 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findRootValueDeserializer(o5);
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader.construct(o5, o6, o7, o8, o9, o10);
                case 12:
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == o4) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).withObjectIdReader(o0);
                    block = 16; continue;
                case 15:
                    o0 = self;
                case 16:
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._handleByNameInclusion(arg1, o1, o0, o2);
                case 18:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findFormatOverrides(arg1, arg2, o1);
                    if (arg1 == null) { block = 24; continue; }
                case 19:
                    iA2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).hasShape();
                    if (iA2 == 0) { block = 21; continue; }
                case 20:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                case 21:
                    arg2 = api.com.fasterxml.jackson.annotation.JsonFormat$Feature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getFeature(arg2);
                    if (arg1 == null) { block = 24; continue; }
                case 22:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg2).withCaseInsensitivity(iA1);
                    if (arg1 == arg2) { block = 24; continue; }
                case 23:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).withBeanProperties(arg1);
                case 24:
                    if (o3 != null) { block = 26; continue; }
                case 25:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._serializationShape;
                case 26:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                    if (o3 != arg1) { block = 28; continue; }
                case 27:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) o0).asArrayDeserializer();
                case 28:
                    return o0;
            }
        }
    }

    /** creatorProperties()Ljava/util/Iterator; */
    public static Object creatorProperties(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    o0 = ((api.java.util.List) o0).iterator();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o0).properties();
                    o0 = ((api.java.util.Collection) o0).iterator();
                    return o0;
            }
        }
    }

    /** deserializeFromArray(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromArray(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromArray(arg1, arg2);
        return arg1;
    }

    /** deserializeFromBoolean(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromBoolean(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromBoolean();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 4:
                    return arg1;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                    if (arg1 != o0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromBoolean(arg2, iA1);
                    return arg1;
            }
        }
    }

    /** deserializeFromDouble(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromDouble(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.DOUBLE;
                    if (o0 == o1) { block = 11; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    o1 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                    if (o0 != o1) { block = 10; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromBigDecimal();
                    if (i1 != 0) { block = 9; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 8:
                    return arg1;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getDecimalValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromBigDecimal(arg2, arg1);
                    return arg1;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueInstantiator();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o4 = "no suitable creator method found to deserialize from Number value (%s)";
                    o0 = arg2;
                    o3 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleMissingInstantiator(o1, o2, o3, o4, o5);
                    return arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromDouble();
                    if (i1 != 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 15:
                    return arg1;
                case 16:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    l1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) arg1).getDoubleValue());
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromDouble(arg2, Double.longBitsToDouble(l1));
                    return arg1;
            }
        }
    }

    /** deserializeFromEmbedded(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromEmbedded(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromString();
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 6:
                    return arg1;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getEmbeddedObject();
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).isTypeOrSuperTypeOf(o2);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleWeirdNativeValue(o1, o0, arg1);
                case 10:
                    return o0;
            }
        }
    }

    /** deserializeFromNumber(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromNumber(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberType();
                    o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    if (o1 != o2) { block = 9; continue; }
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromInt();
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 7:
                    return arg1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getIntValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromInt(arg2, iA1);
                    return arg1;
                case 9:
                    o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                    if (o1 != o2) { block = 16; continue; }
                case 10:
                    if (o0 == null) { block = 15; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromInt();
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 14:
                    return arg1;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    l1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getLongValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromLong(arg2, l1);
                    return arg1;
                case 16:
                    o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                    if (o1 != o2) { block = 23; continue; }
                case 17:
                    if (o0 == null) { block = 22; continue; }
                case 18:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromBigInteger();
                    if (i1 != 0) { block = 22; continue; }
                case 19:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 21:
                    return arg1;
                case 22:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getBigIntegerValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createFromBigInteger(arg2, arg1);
                    return arg1;
                case 23:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handledType();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueInstantiator();
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getNumberValue();
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o4 = "no suitable creator method found to deserialize from Number value (%s)";
                    o0 = arg2;
                    o3 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o0).handleMissingInstantiator(o1, o2, o3, o4, o5);
                    return arg1;
            }
        }
    }

    /** deserializeFromObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObjectId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).readObjectReference(arg1, arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o1).generator;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o1).resolver;
                    arg2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).findObjectId(o0, o2, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.ReadableObjectId) arg2).resolve();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o1 = api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Could not resolve Object Id [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = "] (for ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ").";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getCurrentLocation();
                    ((api.com.fasterxml.jackson.databind.deser.UnresolvedForwardReference) o1).$init(arg1, o0, o2, arg2);
                    throw (Throwable) o1;
            }
        }
    }

    /** deserializeFromObjectUsingNonDefault(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromObjectUsingNonDefault(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._deserializeUsingPropertyBased(arg1, arg2);
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isNonStaticInnerClass(o2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o5 = "non-static inner classes like this can only by instantiated using default, no-argument constructor";
                    o6 = new api.java.lang.Object[i1];
                    i3 = 0;
                    o3 = null;
                    o1 = arg2;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).handleMissingInstantiator(o2, o3, o4, o5, o6);
                    return arg1;
                case 8:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getValueInstantiator();
                    o5 = "cannot deserialize from Object value (no delegate- or property-based Creator)";
                    o6 = new api.java.lang.Object[i1];
                    o1 = arg2;
                    o4 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) o1).handleMissingInstantiator(o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }

    /** deserializeFromString(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeFromString(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer();
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).canCreateFromString();
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o1).createUsingDelegate(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).injectValues(arg2, arg1);
                case 6:
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self)._deserializeFromString(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** deserializeWithObjectId(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserializeWithObjectId(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObject(arg1, arg2);
        return arg1;
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).canReadObjectId();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).getObjectId();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._handleTypedObjectId(arg1, arg2, arg3, o0);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentToken();
                    if (o0 == null) { block = 13; continue; }
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isScalarValue();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 7:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).nextToken();
                case 9:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 13; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).maySerializeAsObject();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).currentName();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.ObjectIdReader) o0).isValidReferencePropertyName(o1, arg1);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).deserializeFromObjectId(arg1, arg2);
                    return arg1;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromObject(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** findBackReference(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findBackReference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._backRefs;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
            }
        }
    }

    /** findConvertingDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findConvertingDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getMember();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializationConverter(o1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg2).getMember();
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).converterInstance(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.util.Converter) arg2).getInputType(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findNonContextualValueDeserializer(o0);
                    o1 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) o1).$init(arg2, o0, arg1);
                    return o1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findProperty(I)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findProperty(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).find(arg1);
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).findCreatorProperty(arg1);
                case 6:
                    return o0;
            }
        }
    }

    /** findProperty(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findProperty$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).findProperty$2(arg1);
        return arg1;
    }

    /** findProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object findProperty$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).find(arg1);
                case 3:
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator) o1).findCreatorProperty(arg1);
                case 6:
                    return o0;
            }
        }
    }

    /** getBeanClass()Ljava/lang/Class; */
    public static Object getBeanClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        return o0;
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.throwAsMappingException(arg1, o0);
                    return arg1;
            }
        }
    }

    /** getKnownPropertyNames()Ljava/util/Collection; */
    public static Object getKnownPropertyNames(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getName();
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL;
        return o0;
    }

    /** getObjectIdReader()Lcom/fasterxml/jackson/databind/deser/impl/ObjectIdReader; */
    public static Object getObjectIdReader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._objectIdReader;
        return o0;
    }

    /** getPropertyCount()I */
    public static int getPropertyCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).size();
        return i0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
        return o0;
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
        return o0;
    }

    /** handleIgnoredProperty(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void handleIgnoredProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES;
                    iA2 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    return;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).getKnownPropertyNames();
                    arg1 = api.com.fasterxml.jackson.databind.exc.IgnoredPropertyException.from(arg1, arg3, arg4, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** handlePolymorphic(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Ljava/lang/Object; */
    public static Object handlePolymorphic(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._findSubclassDeserializer(arg2, arg3, arg4);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (arg4 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).writeEndObject();
                    arg4 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg4).asParser();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg4).nextToken();
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg4, arg2, arg3);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                case 5:
                    return arg3;
                case 6:
                    if (arg4 == null) { block = 8; continue; }
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperties(arg2, arg3, arg4);
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    arg3 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).deserialize(arg1, arg2, arg3);
                case 10:
                    return arg3;
            }
        }
    }

    /** handleUnknownProperties(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/TokenBuffer;)Ljava/lang/Object; */
    public static Object handleUnknownProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).writeEndObject();
                    arg3 = ((api.com.fasterxml.jackson.databind.util.TokenBuffer) arg3).asParser();
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg3).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) arg3).currentName();
                    ((api.com.fasterxml.jackson.core.JsonParser) arg3).nextToken();
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperty(arg3, arg1, arg2, o0);
                    block = 1; continue;
                case 3:
                    return arg2;
            }
        }
    }

    /** handleUnknownProperty(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void handleUnknownProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignoreAllUnknown;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonParser) arg1).skipChildren();
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i0 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(arg4, o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, arg3, arg4);
                case 4:
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$parent$handleUnknownProperty(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** handleUnknownVanilla(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void handleUnknownVanilla(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i0 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(arg4, o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleIgnoredProperty(arg1, arg2, arg3, arg4);
                    block = 7; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o0).deserializeAndSet(arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).wrapAndThrow(arg1, arg3, arg4, arg2);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).handleUnknownProperty(arg1, arg2, arg3, arg4);
                case 7:
                    return;
            }
        }
    }

    /** handledType()Ljava/lang/Class; */
    public static Object handledType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
        return o0;
    }

    /** hasProperty(Ljava/lang/String;)Z */
    public static int hasProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).find(arg1);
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

    /** hasViews()Z */
    public static int hasViews(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._needViewProcesing;
        return i0;
    }

    /** injectValues(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void injectValues(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._injectables;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    ((api.com.fasterxml.jackson.databind.deser.impl.ValueInjector) o3).inject(arg1, arg2);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** isCachable()Z */
    public static int isCachable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isCaseInsensitive()Z */
    public static int isCaseInsensitive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).isCaseInsensitive();
        return i0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.POJO;
        return o0;
    }

    /** properties()Ljava/util/Iterator; */
    public static Object properties(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).iterator();
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Can only call after BeanDeserializer has been resolved";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** replaceProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void replaceProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).replace(arg1, arg2);
        return;
    }

    /** resolve(Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).canCreateFromObjectWith();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).getFromObjectArguments(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    if (o3 == null) { block = 9; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = i1;
                case 4:
                    if (i4 >= i3) { block = 9; continue; }
                case 5:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getName();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._ignorableProps;
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
                    i5 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o5, o6, o7);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i4];
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).markAsIgnorable();
                case 7:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 8:
                    o0 = o2;
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o3).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).hasValueDeserializer();
                    if (i5 != 0) { block = 10; continue; }
                case 12:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).findConvertingDeserializer(arg1, o4);
                    if (o5 != null) { block = 14; continue; }
                case 13:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).getType();
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findNonContextualValueDeserializer(o5);
                case 14:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o4).withValueDeserializer(o5);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._replaceProperty(o6, o0, o4, o5);
                    block = 10; continue;
                case 15:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o3).iterator();
                    o4 = o2;
                case 16:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 32; continue; }
                case 17:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getValueDeserializer();
                    o7 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).getType();
                    o6 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handlePrimaryContextualization(o6, o5, o7);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o5).withValueDeserializer(o6);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._resolveManagedReferenceProperty(arg1, o6);
                    i7 = (o6 instanceof api.com.fasterxml.jackson.databind.deser.impl.ManagedReferenceProperty ? 1 : 0);
                    if (i7 != 0) { block = 19; continue; }
                case 18:
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._resolvedObjectIdProperty(arg1, o6);
                case 19:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._findPropertyUnwrapper(arg1, o6);
                    if (o7 == null) { block = 25; continue; }
                case 20:
                    o8 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getValueDeserializer();
                    o7 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o8).unwrappingDeserializer(o7);
                    if (o7 == o8) { block = 25; continue; }
                case 21:
                    if (o7 == null) { block = 25; continue; }
                case 22:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).withValueDeserializer(o7);
                    if (o4 != null) { block = 24; continue; }
                case 23:
                    o4 = api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o4).$init();
                case 24:
                    ((api.com.fasterxml.jackson.databind.deser.impl.UnwrappedPropertyHandler) o4).addProperty(o5);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o6).remove(o5);
                    block = 16; continue;
                case 25:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) o6).getMetadata();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._resolveMergeAndNullSettings(arg1, o6, o7);
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._resolveInnerClassValuedProperty(arg1, o6);
                    if (o6 == o5) { block = 27; continue; }
                case 26:
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._replaceProperty(o7, o0, o5, o6);
                case 27:
                    i5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).hasValueTypeDeserializer();
                    if (i5 == 0) { block = 16; continue; }
                case 28:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o6).getValueTypeDeserializer();
                    o7 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o5).getTypeInclusion();
                    o8 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
                    if (o7 != o8) { block = 16; continue; }
                case 29:
                    if (o2 != null) { block = 31; continue; }
                case 30:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o2 = api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler.builder(o2);
                case 31:
                    ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) o2).addExternal(o6, o5);
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o5).remove(o6);
                    block = 16; continue;
                case 32:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    if (o3 == null) { block = 35; continue; }
                case 33:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o3).hasValueDeserializer();
                    if (i3 != 0) { block = 35; continue; }
                case 34:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o3).getType();
                    o6 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter;
                    o6 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o6).getProperty();
                    o5 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).findDeserializer(arg1, o5, o6);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.SettableAnyProperty) o3).withValueDeserializer(o5);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._anySetter = o3;
                case 35:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).canCreateUsingDelegate();
                    if (i3 == 0) { block = 39; continue; }
                case 36:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).getDelegateType(o5);
                    if (o3 != null) { block = 38; continue; }
                case 37:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o6 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o5);
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o7 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o7);
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6, (api.java.lang.Object) o7};
                    o7 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingDelegate()\', but null for \'getDelegateType()\'";
                    o6 = api.java.lang.String.format(o7, o6);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o5, o6);
                case 38:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o5).getDelegateCreator();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._findDelegateDeserializer(arg1, o3, o5);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._delegateDeserializer = o3;
                case 39:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).canCreateUsingArrayDelegate();
                    if (i3 == 0) { block = 43; continue; }
                case 40:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o5 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o3).getArrayDelegateType(o5);
                    if (o3 != null) { block = 42; continue; }
                case 41:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o6 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o5);
                    o7 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o7 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o7);
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6, (api.java.lang.Object) o7};
                    o7 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for \'canCreateUsingArrayDelegate()\', but null for \'getArrayDelegateType()\'";
                    o6 = api.java.lang.String.format(o7, o6);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(o5, o6);
                case 42:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o5).getArrayDelegateCreator();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._findDelegateDeserializer(arg1, o3, o5);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._arrayDelegateDeserializer = o3;
                case 43:
                    if (o0 == null) { block = 45; continue; }
                case 44:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._valueInstantiator;
                    o5 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator.construct(arg1, o3, o0, o5);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._propertyBasedCreator = arg1;
                case 45:
                    iA1 = 1;
                    if (o2 == null) { block = 47; continue; }
                case 46:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanProperties;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler$Builder) o2).build(o0);
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._externalTypeIdHandler = o0;
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = iA1;
                case 47:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._unwrappedPropertyHandler = o4;
                    if (o4 == null) { block = 49; continue; }
                case 48:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation = iA1;
                case 49:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing;
                    if (i0 == 0) { block = 52; continue; }
                case 50:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._nonStandardCreation;
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    i1 = iA1;
                case 52:
                    ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._vanillaProcessing = i1;
                    return;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        arg1 = api.java.lang.Boolean.TRUE;
        return arg1;
    }

    /** withBeanProperties(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withBeanProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Class ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " does not override `withBeanProperties()`, needs to";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** withIgnorableProperties(Ljava/util/Set;)Lcom/fasterxml/jackson/databind/deser/BeanDeserializerBase; */
    public static Object withIgnorableProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._includableProps;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).withByNameInclusion(arg1, o0);
        return arg1;
    }

    /** wrapAndThrow(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void wrapAndThrow(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self).throwOrReturnThrowable(arg1, arg4);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** wrapInstantiationProblem(Ljava/lang/Throwable;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object wrapInstantiationProblem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 4:
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).isEnabled$2(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.BeanDeserializerBase) self)._beanType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleInstantiationProblem(o0, o1, arg1);
                    return arg1;
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
            }
        }
    }
}
