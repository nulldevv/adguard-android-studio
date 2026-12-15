package lowered.com.fasterxml.jackson.databind.deser;

/** SettableBeanProperty.java (com.fasterxml.jackson.databind.deser.SettableBeanProperty) */
public abstract class SettableBeanProperty {
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object MISSING_VALUE_DESERIALIZER;
    /** Lcom/fasterxml/jackson/databind/util/Annotations; */
    public transient Object _contextAnnotations;
    public String _managedReferenceName;
    /** Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public Object _nullProvider;
    /** Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public Object _objectIdInfo;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _propName;
    public int _propertyIndex;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;
    /** Lcom/fasterxml/jackson/databind/util/ViewMatcher; */
    public Object _viewMatcher;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _wrapperName;

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public abstract void deserializeAndSet(Object arg1, Object arg2, Object arg3);

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object deserializeSetAndReturn(Object arg1, Object arg2, Object arg3);

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public abstract Object getAnnotation(Object arg1);

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public abstract Object getMember();

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public abstract void set(Object arg1, Object arg2);

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object setAndReturn(Object arg1, Object arg2);

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public abstract Object withName(Object arg1);

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public abstract Object withNullProvider(Object arg1);

    /** withValueDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public abstract Object withValueDeserializer(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.FailingDeserializer.$allocate();
        o1 = "No _valueDeserializer assigned";
        ((api.com.fasterxml.jackson.databind.deser.impl.FailingDeserializer) o0).$init(o1);
        api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyMetadata;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init(arg3);
                    iA3 = -1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = iA3;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.NO_NAME;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).internSimpleName();
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type = arg2;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = arg4;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider = arg4;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init(arg6);
                    iA6 = -1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = iA6;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.NO_NAME;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).internSimpleName();
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type = arg2;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName = arg3;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations = arg5;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg1;
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    arg4 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg4).forProperty(self);
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer = arg4;
                    arg1 = api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = arg1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init$2(arg1);
        i0 = -1;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._propName;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._type;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._wrapperName;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._contextAnnotations;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._valueTypeDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._managedReferenceName;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._managedReferenceName = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._propertyIndex;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._viewMatcher;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._nullProvider;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init$2(arg1);
                    i0 = -1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._propName;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._type;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._wrapperName;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._contextAnnotations;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._valueTypeDeserializer;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._managedReferenceName;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._managedReferenceName = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._propertyIndex;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = i0;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = arg2;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = arg2;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._viewMatcher;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER;
                    if (arg3 != arg1) { block = 5; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider = arg3;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$init$2(arg1);
        i0 = -1;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = i0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._type;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._wrapperName;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._contextAnnotations;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._valueTypeDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._managedReferenceName;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._managedReferenceName = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._propertyIndex;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = iA2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._viewMatcher;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1)._nullProvider;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getFullName();
        o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getWrapperName();
        o6 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getMetadata();
        o0 = self;
        o2 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** _throwAsIOE(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Exception;)Ljava/io/IOException; */
    public static Object _throwAsIOE(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfIOE(arg2);
        api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg2);
        arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getRootCause(arg2);
        o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$3(arg1, o0, arg2);
        throw (Throwable) arg1;
    }

    /** _throwAsIOE(Ljava/lang/Exception;)Ljava/io/IOException; */
    public static Object _throwAsIOE$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(o0, arg1);
        return arg1;
    }

    /** _throwAsIOE(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/Exception;Ljava/lang/Object;)V */
    public static void _throwAsIOE$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.IllegalArgumentException ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg3);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "Problem deserializing property \'";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\' (expected type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "; actual type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    o1 = ", problem: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    block = 4; continue;
                case 3:
                    arg3 = " (no error message provided)";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                case 4:
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$3(arg1, arg3, arg2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(arg1, arg2);
                    return;
            }
        }
    }

    /** _throwAsIOE(Ljava/lang/Exception;Ljava/lang/Object;)V */
    public static void _throwAsIOE$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._throwAsIOE(o0, arg1, arg2);
        return;
    }

    /** assignIndex(I)V */
    public static void assignIndex(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex = arg1;
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Property \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\' already had index (";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = "), trying to assign ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).isRequired();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor) arg1).property(self);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor) arg1).optionalProperty(self);
                case 3:
                    return;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                case 6:
                    return arg1;
            }
        }
    }

    /** deserializeWith(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeWith(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    i0 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    return arg3;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "Cannot merge polymorphic property \'%s\'";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(o0, o1);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2, arg3);
                    if (arg1 != null) { block = 10; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    iA1 = api.com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.isSkipper(arg1);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    return arg3;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.NullValueProvider) arg1).getNullValue(arg2);
                case 10:
                    return arg1;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getContextAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getContextAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._contextAnnotations;
        arg1 = ((api.com.fasterxml.jackson.databind.util.Annotations) o0).get(arg1);
        return arg1;
    }

    /** getCreatorIndex()I */
    public static int getCreatorIndex(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.IllegalStateException.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
        o2 = ((api.java.lang.Object) self).$getClass();
        o2 = ((api.java.lang.Class) o2).getName();
        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
        o2 = "Internal error: no creator index for property \'%s\' (of type %s)";
        o1 = api.java.lang.String.format(o2, o1);
        ((api.java.lang.IllegalStateException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** getDeclaringClass()Ljava/lang/Class; */
    public static Object getDeclaringClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getMember();
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
        return o0;
    }

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName;
        return o0;
    }

    /** getInjectableValueId()Ljava/lang/Object; */
    public static Object getInjectableValueId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getManagedReferenceName()Ljava/lang/String; */
    public static Object getManagedReferenceName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._managedReferenceName;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
        return o0;
    }

    /** getNullValueProvider()Lcom/fasterxml/jackson/databind/deser/NullValueProvider; */
    public static Object getNullValueProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
        return o0;
    }

    /** getObjectIdInfo()Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object getObjectIdInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo;
        return o0;
    }

    /** getPropertyIndex()I */
    public static int getPropertyIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propertyIndex;
        return i0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._type;
        return o0;
    }

    /** getValueDeserializer()Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object getValueDeserializer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    o1 = api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** getValueTypeDeserializer()Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object getValueTypeDeserializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
        return o0;
    }

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getWrapperName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._wrapperName;
        return o0;
    }

    /** hasValueDeserializer()Z */
    public static int hasValueDeserializer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.MISSING_VALUE_DESERIALIZER;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** hasValueTypeDeserializer()Z */
    public static int hasValueTypeDeserializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasViews()Z */
    public static int hasViews(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isIgnorable()Z */
    public static int isIgnorable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isInjectionOnly()Z */
    public static int isInjectionOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** markAsIgnorable()V */
    public static void markAsIgnorable(Object self) throws Throwable {
        return;
    }

    /** setManagedReferenceName(Ljava/lang/String;)V */
    public static void setManagedReferenceName(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._managedReferenceName = arg1;
        return;
    }

    /** setObjectIdInfo(Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;)V */
    public static void setObjectIdInfo(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._objectIdInfo = arg1;
        return;
    }

    /** setViews([Ljava/lang/Class;)V */
    public static void setViews(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.util.ViewMatcher.construct(arg1);
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher = arg1;
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[property \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\']";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** visibleInView(Ljava/lang/Class;)Z */
    public static int visibleInView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._viewMatcher;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.util.ViewMatcher) o0).isVisibleForView(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** withSimpleName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withSimpleName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).withSimpleName(arg1);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._propName;
                    if (o0 != arg1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).withName(o0);
                case 6:
                    return arg1;
            }
        }
    }
}
