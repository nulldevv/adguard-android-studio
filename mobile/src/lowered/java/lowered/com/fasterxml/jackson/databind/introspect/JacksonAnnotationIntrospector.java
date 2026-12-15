package lowered.com.fasterxml.jackson.databind.introspect;

/** JacksonAnnotationIntrospector.java (com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) */
public final class JacksonAnnotationIntrospector {
    /** [Ljava/lang/Class; */
    public static Object[] ANNOTATIONS_TO_INFER_DESER;
    /** [Ljava/lang/Class; */
    public static Object[] ANNOTATIONS_TO_INFER_SER;
    /** Lcom/fasterxml/jackson/databind/ext/Java7Support; */
    public static Object _java7Helper;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/LRUMap; */
    public transient Object _annotationsInside;
    public boolean _cfgConstructorPropertiesImpliesCreator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.com.fasterxml.jackson.annotation.JsonBackReference.class;
                    o7 = api.com.fasterxml.jackson.annotation.JsonManagedReference.class;
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    o1 = api.com.fasterxml.jackson.annotation.JsonView.class;
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat.class;
                    o3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo.class;
                    o4 = api.com.fasterxml.jackson.annotation.JsonRawValue.class;
                    o5 = api.com.fasterxml.jackson.annotation.JsonUnwrapped.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
                    api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.ANNOTATIONS_TO_INFER_SER = o0;
                    o7 = api.com.fasterxml.jackson.annotation.JsonManagedReference.class;
                    o8 = api.com.fasterxml.jackson.annotation.JsonMerge.class;
                    o1 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    o2 = api.com.fasterxml.jackson.annotation.JsonView.class;
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat.class;
                    o4 = api.com.fasterxml.jackson.annotation.JsonTypeInfo.class;
                    o5 = api.com.fasterxml.jackson.annotation.JsonUnwrapped.class;
                    o6 = api.com.fasterxml.jackson.annotation.JsonBackReference.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8};
                    api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.ANNOTATIONS_TO_INFER_DESER = o0;
                case 1:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ext.Java7Support.instance();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._java7Helper = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self).$init();
        o0 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
        i1 = 48;
        ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).$init(i1, i1);
        ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._annotationsInside = o0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._cfgConstructorPropertiesImpliesCreator = i0;
        return;
    }

    /** _findSortAlpha(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object _findSortAlpha(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonPropertyOrder.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonPropertyOrder.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonPropertyOrder) arg1).alphabetic();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _primitiveAndWrapper(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Z */
    public static int _primitiveAndWrapper(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isPrimitive();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.primitiveType(arg2);
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).hasRawClass(arg2);
                    return iA1;
                case 2:
                    i0 = ((api.java.lang.Class) arg2).isPrimitive();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.primitiveType(arg1);
                    if (arg2 != arg1) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** _primitiveAndWrapper(Ljava/lang/Class;Ljava/lang/Class;)Z */
    public static int _primitiveAndWrapper$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.primitiveType(arg2);
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    return i1;
                case 5:
                    i0 = ((api.java.lang.Class) arg2).isPrimitive();
                    if (i0 == 0) { block = 10; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.primitiveType(arg1);
                    if (arg2 != arg1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
                case 10:
                    return i2;
            }
        }
    }

    /** _refinePropertyInclusion(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object _refinePropertyInclusion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector$1.$SwitchMap$com$fasterxml$jackson$databind$annotation$JsonSerialize$Inclusion;
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).include();
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 2;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 3;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 4;
                    if (iA1 == i0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withValueInclusion(arg1);
                    return arg1;
                case 7:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_DEFAULT;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withValueInclusion(arg1);
                    return arg1;
                case 8:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_NULL;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withValueInclusion(arg1);
                    return arg1;
                case 9:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withValueInclusion(arg1);
                    return arg1;
                case 10:
                    return arg2;
            }
        }
    }

    /** _classIfExplicit(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object _classIfExplicit(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _classIfExplicit(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object _classIfExplicit$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** _constructNoTypeResolverBuilder()Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object _constructNoTypeResolverBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder.noTypeInfoBuilder();
        return o0;
    }

    /** _constructStdTypeResolverBuilder()Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object _constructStdTypeResolverBuilder(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o0).$init();
        return o0;
    }

    /** _constructVirtualProperty(Lcom/fasterxml/jackson/databind/annotation/JsonAppend$Attr;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object _constructVirtualProperty(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Attr) arg1).required();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Attr) arg1).value();
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Attr) arg1).propName();
                    o3 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Attr) arg1).propNamespace();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._propertyName(o2, o3);
                    i3 = ((api.com.fasterxml.jackson.databind.PropertyName) o2).hasSimpleName();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.PropertyName.construct(o1);
                case 5:
                    o3 = api.com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember.$allocate();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg3).getRawType();
                    ((api.com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember) o3).$init(arg3, o4, o1, arg4);
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Attr) arg1).include();
                    arg1 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.construct(arg2, o3, o2, o0, arg1);
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg3).getAnnotations();
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.AttributePropertyWriter.construct(o1, arg1, arg2, arg4);
                    return arg1;
            }
        }
    }

    /** _constructVirtualProperty(Lcom/fasterxml/jackson/databind/annotation/JsonAppend$Prop;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object _constructVirtualProperty$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).required();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).name();
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).namespace();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._propertyName(o1, o2);
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).type();
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).constructType(o2);
                    o3 = api.com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember.$allocate();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg3).getRawType();
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyName) o1).getSimpleName();
                    ((api.com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember) o3).$init(arg3, o4, o5, o2);
                    o4 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).include();
                    o0 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.construct(arg2, o3, o1, o0, o4);
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend$Prop) arg1).value();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getHandlerInstantiator();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).virtualPropertyWriterInstance(arg2, arg1);
                case 6:
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg1, i1);
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter.class);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter) o1).withConfig(arg2, arg3, o0, o2);
                    return arg1;
            }
        }
    }

    /** _findConstructorName(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object _findConstructorName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter) arg1).getOwner();
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._java7Helper;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.Java7Support) o0).findConstructorName(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findTypeResolver(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object _findTypeResolver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonTypeInfo.class);
                    o1 = api.com.fasterxml.jackson.databind.annotation.JsonTypeResolver.class;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o1);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.annotation.JsonTypeResolver.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.annotation.JsonTypeResolver) o1).value();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).typeResolverBuilderInstance(arg2, o1);
                    block = 9; continue;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).use();
                    o3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE;
                    if (o1 != o3) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._constructNoTypeResolverBuilder();
                    return arg1;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._constructStdTypeResolverBuilder();
                case 9:
                    o3 = api.com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver.class;
                    o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o3);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver.class);
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver) o3).value();
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).typeIdResolverInstance(arg2, o2);
                case 12:
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeIdResolver) o2).init(arg3);
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).use();
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).init(arg1, o2);
                    arg3 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).include();
                    o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
                    if (arg3 != o1) { block = 17; continue; }
                case 15:
                    iA2 = (arg2 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedClass ? 1 : 0);
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    arg3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.PROPERTY;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).inclusion(arg3);
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).property();
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).typeProperty(arg2);
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).defaultImpl();
                    arg3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$None.class;
                    if (arg2 == arg3) { block = 20; continue; }
                case 18:
                    iA3 = ((api.java.lang.Class) arg2).isAnnotation();
                    if (iA3 != 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).defaultImpl(arg2);
                case 20:
                    iA2 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo) o0).visible();
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).typeIdVisibility(iA2);
                    return arg1;
            }
        }
    }

    /** _isIgnorable(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z */
    public static int _isIgnorable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnore.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonIgnore.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonIgnore) o0).value();
                    return iA1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._java7Helper;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.Java7Support) o0).findTransient(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _propertyName(Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object _propertyName(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg2).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1, arg2);
                    return arg1;
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
                    return arg1;
            }
        }
    }

    /** findAndAddVirtualProperties(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Ljava/util/List;)V */
    public static void findAndAddVirtualProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonAppend.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonAppend.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend) o0).prepend();
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend) o0).attrs();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = i4;
                case 3:
                    if (i6 >= i3) { block = 10; continue; }
                case 4:
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o5 = api.java.lang.Object.class;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).constructType(o5);
                case 6:
                    o7 = ((Object[]) o2)[i6];
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._constructVirtualProperty(o7, arg1, arg2, o5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg3).add(i6, o7);
                    block = 9; continue;
                case 8:
                    ((api.java.util.List) arg3).add(o7);
                case 9:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.annotation.JsonAppend) o0).props();
                    i2 = java.lang.reflect.Array.getLength(o0);
                case 11:
                    if (i4 >= i2) { block = 16; continue; }
                case 12:
                    o3 = ((Object[]) o0)[i4];
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._constructVirtualProperty(o3, arg1, arg2);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    ((api.java.util.List) arg3).add(i4, o3);
                    block = 15; continue;
                case 14:
                    ((api.java.util.List) arg3).add(o3);
                case 15:
                    i4 = i4 + 1;
                    block = 11; continue;
                case 16:
                    return;
            }
        }
    }

    /** findAutoDetectVisibility(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;)Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object findAutoDetectVisibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAutoDetect.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.VisibilityChecker) arg2).with(arg1);
                case 3:
                    return arg2;
            }
        }
    }

    /** findClassDescription(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/String; */
    public static Object findClassDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonClassDescription.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonClassDescription.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonClassDescription) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findContentDeserializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findContentDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).contentUsing();
                    o0 = api.com.fasterxml.jackson.databind.JsonDeserializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findContentSerializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findContentSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).contentUsing();
                    o0 = api.com.fasterxml.jackson.databind.JsonSerializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findCreatorAnnotation(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object findCreatorAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) o0).mode();
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._cfgConstructorPropertiesImpliesCreator;
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 4:
                    iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._java7Helper;
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.Java7Support) arg1).hasCreatorAnnotation(arg2);
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.PROPERTIES;
                    return arg1;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findCreatorBinding(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonCreator$Mode; */
    public static Object findCreatorBinding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) arg1).mode();
                case 3:
                    return arg1;
            }
        }
    }

    /** findDefaultEnumValue(Ljava/lang/Class;)Ljava/lang/Enum; */
    public static Object findDefaultEnumValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonEnumDefaultValue.class;
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findFirstAnnotatedEnumValue(arg1, o0);
        return arg1;
    }

    /** findDeserializationContentConverter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Object; */
    public static Object findDeserializationContentConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).contentConverter();
                    o0 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** findDeserializationContentType(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object findDeserializationContentType(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findDeserializationConverter(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findDeserializationConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).converter();
                    o0 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** findDeserializationKeyType(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object findDeserializationKeyType(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findDeserializationType(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object findDeserializationType(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findDeserializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).using();
                    o0 = api.com.fasterxml.jackson.databind.JsonDeserializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findEnumAliases(Ljava/lang/Class;[Ljava/lang/Enum;[[Ljava/lang/String;)V */
    public static void findEnumAliases(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i4 = ((api.java.lang.reflect.Field) o3).isEnumConstant();
                    if (i4 == 0) { block = 10; continue; }
                case 3:
                    o4 = api.com.fasterxml.jackson.annotation.JsonAlias.class;
                    o4 = ((api.java.lang.reflect.Field) o3).getAnnotation(o4);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.annotation.JsonAlias.class);
                    if (o4 == null) { block = 10; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonAlias) o4).value();
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 5:
                    o3 = ((api.java.lang.reflect.Field) o3).getName();
                    i5 = java.lang.reflect.Array.getLength(arg2);
                    i6 = i1;
                case 6:
                    if (i6 >= i5) { block = 10; continue; }
                case 7:
                    o7 = ((Object[]) arg2)[i6];
                    o7 = ((api.java.lang.Enum) o7).name();
                    i7 = ((api.java.lang.String) o3).$equals(o7);
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    ((Object[]) arg3)[i6] = o4;
                case 9:
                    i6 = i6 + 1;
                    block = 6; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** findEnumValue(Ljava/lang/Enum;)Ljava/lang/String; */
    public static Object findEnumValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Enum) arg1).getDeclaringClass();
                        o1 = ((api.java.lang.Enum) arg1).name();
                        o0 = ((api.java.lang.Class) o0).getField(o1);
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                        o0 = ((api.java.lang.reflect.Field) o0).getAnnotation(o1);
                        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o0).value();
                        if (o0 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i1 = ((api.java.lang.String) o0).isEmpty();
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    return arg1;
            }
        }
    }

    /** findEnumValues(Ljava/lang/Class;[Ljava/lang/Enum;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object findEnumValues(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 12; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i3];
                    i5 = ((api.java.lang.reflect.Field) o4).isEnumConstant();
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o5 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    o5 = ((api.java.lang.reflect.Field) o4).getAnnotation(o5);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o5).value();
                    i6 = ((api.java.lang.String) o5).isEmpty();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                case 10:
                    o4 = ((api.java.lang.reflect.Field) o4).getName();
                    ((api.java.util.HashMap) o1).put(o4, o5);
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    if (o1 == null) { block = 18; continue; }
                case 13:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                case 14:
                    if (i2 >= iA1) { block = 18; continue; }
                case 15:
                    o0 = ((Object[]) arg2)[i2];
                    o0 = ((api.java.lang.Enum) o0).name();
                    o0 = ((api.java.util.HashMap) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((Object[]) arg3)[i2] = o0;
                case 17:
                    i2 = i2 + 1;
                    block = 14; continue;
                case 18:
                    return arg3;
            }
        }
    }

    /** findFilterId(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findFilterId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFilter.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFilter.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFilter) arg1).value();
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFormat(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFormat.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.from(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** findImplicitPropertyName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/String; */
    public static Object findImplicitPropertyName(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._findConstructorName(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
                case 3:
                    return arg1;
            }
        }
    }

    /** findInjectableValue(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/annotation/JacksonInject$Value; */
    public static Object findInjectableValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JacksonInject.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JacksonInject.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JacksonInject$Value.from(o0);
                    i1 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) o0).hasId();
                    if (i1 != 0) { block = 9; continue; }
                case 3:
                    i1 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getRawType();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    block = 8; continue;
                case 5:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getParameterCount();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getRawType();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o1).getRawParameterType(iA1);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                case 8:
                    o0 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) o0).withId(arg1);
                case 9:
                    return o0;
            }
        }
    }

    /** findInjectableValueId(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Object; */
    public static Object findInjectableValueId(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self).findInjectableValue(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) arg1).getId();
                case 3:
                    return arg1;
            }
        }
    }

    /** findKeyDeserializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findKeyDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).keyUsing();
                    o0 = api.com.fasterxml.jackson.databind.KeyDeserializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findKeySerializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findKeySerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).keyUsing();
                    o0 = api.com.fasterxml.jackson.databind.JsonSerializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findMergeInfo(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object findMergeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonMerge.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonMerge.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonMerge) arg1).value();
                    arg1 = ((api.com.fasterxml.jackson.annotation.OptBoolean) arg1).asBoolean();
                case 3:
                    return arg1;
            }
        }
    }

    /** findNameForDeserialization(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findNameForDeserialization(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonSetter.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonSetter.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonSetter) o0).value();
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 5; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(o0);
                    return arg1;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o1);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 11; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o1).namespace();
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o1).value();
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1, o2);
                    return arg1;
                case 11:
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.ANNOTATIONS_TO_INFER_DESER;
                    iA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._hasOneOf(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return o2;
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return arg1;
            }
        }
    }

    /** findNameForSerialization(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findNameForSerialization(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonGetter.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonGetter.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonGetter) o0).value();
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(o0);
                    return arg1;
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o1);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 11; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o1).namespace();
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) o1).value();
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1, o2);
                    return arg1;
                case 11:
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector.ANNOTATIONS_TO_INFER_SER;
                    iA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._hasOneOf(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return o2;
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return arg1;
            }
        }
    }

    /** findNamingStrategy(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/Object; */
    public static Object findNamingStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonNaming.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonNaming.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonNaming) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findNullSerializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findNullSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).nullsUsing();
                    o0 = api.com.fasterxml.jackson.databind.JsonSerializer$None.class;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findObjectIdInfo(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object findObjectIdInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIdentityInfo.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIdentityInfo.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIdentityInfo) arg1).generator();
                    o1 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$None.class;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIdentityInfo) arg1).property();
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.construct(o0);
                    o1 = api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonIdentityInfo) arg1).scope();
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonIdentityInfo) arg1).generator();
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIdentityInfo) arg1).resolver();
                    ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o1).$init(o0, o2, o3, arg1);
                    return o1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findObjectReferenceInfo(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;)Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo; */
    public static Object findObjectReferenceInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIdentityReference.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIdentityReference.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo.empty();
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonIdentityReference) arg1).alwaysAsId();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) arg2).withAlwaysAsId(iA1);
                    return arg1;
            }
        }
    }

    /** findPOJOBuilder(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/Class; */
    public static Object findPOJOBuilder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) arg1).builder();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** findPOJOBuilderConfig(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/annotation/JsonPOJOBuilder$Value; */
    public static Object findPOJOBuilderConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value.$allocate();
                    ((api.com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** findPropertyAccess(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonProperty$Access; */
    public static Object findPropertyAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) arg1).access();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findPropertyAliases(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/util/List; */
    public static Object findPropertyAliases(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAlias.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAlias.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAlias) arg1).value();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i0) { block = 7; continue; }
                case 6:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = api.com.fasterxml.jackson.databind.PropertyName.construct(o3);
                    ((api.java.util.List) o1).add(o3);
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** findPropertyContentTypeResolver(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object findPropertyContentTypeResolver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getContentType();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._findTypeResolver(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Must call method with a container or reference type (got ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg3 = ")";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findPropertyDefaultValue(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/String; */
    public static Object findPropertyDefaultValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) arg1).defaultValue();
                    i1 = ((api.java.lang.String) arg1).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = arg1;
                case 5:
                    return o0;
            }
        }
    }

    /** findPropertyDescription(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/String; */
    public static Object findPropertyDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonPropertyDescription.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonPropertyDescription.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonPropertyDescription) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findPropertyIgnoralByName(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object findPropertyIgnoralByName(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIgnoreProperties.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.empty();
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.from(arg1);
                    return arg1;
            }
        }
    }

    /** findPropertyIgnorals(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object findPropertyIgnorals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self).findPropertyIgnoralByName(o0, arg1);
        return arg1;
    }

    /** findPropertyInclusion(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findPropertyInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonInclude.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.from(o0);
                case 3:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).getValueInclusion();
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._refinePropertyInclusion(arg1, o0);
                case 5:
                    return o0;
            }
        }
    }

    /** findPropertyInclusionByName(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object findPropertyInclusionByName(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIncludeProperties.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.all();
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.from(arg1);
                    return arg1;
            }
        }
    }

    /** findPropertyIndex(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Integer; */
    public static Object findPropertyIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) arg1).index();
                    i0 = -1;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findPropertyTypeResolver(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object findPropertyTypeResolver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isContainerType();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg3).isReferenceType();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._findTypeResolver(arg1, arg2, arg3);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findReferenceType(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/AnnotationIntrospector$ReferenceProperty; */
    public static Object findReferenceType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonManagedReference.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonManagedReference.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonManagedReference) o0).value();
                    arg1 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty.managed(arg1);
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonBackReference.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonBackReference.class);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonBackReference) arg1).value();
                    arg1 = api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty.back(arg1);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findRenameByField(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findRenameByField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findRootName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object findRootName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonRootName.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonRootName.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonRootName) arg1).namespace();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.java.lang.String) o1).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonRootName) arg1).value();
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1, o0);
                    return arg1;
            }
        }
    }

    /** findSerializationContentConverter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Object; */
    public static Object findSerializationContentConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).contentConverter();
                    o0 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** findSerializationContentType(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object findSerializationContentType(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findSerializationConverter(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findSerializationConverter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).converter();
                    o0 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(arg1, o0);
                case 3:
                    return arg1;
            }
        }
    }

    /** findSerializationKeyType(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Class; */
    public static Object findSerializationKeyType(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findSerializationPropertyOrder(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)[Ljava/lang/String; */
    public static Object findSerializationPropertyOrder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonPropertyOrder.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonPropertyOrder.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonPropertyOrder) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findSerializationSortAlphabetically(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object findSerializationSortAlphabetically(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._findSortAlpha(arg1);
        return arg1;
    }

    /** findSerializationType(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Class; */
    public static Object findSerializationType(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** findSerializationTyping(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/annotation/JsonSerialize$Typing; */
    public static Object findSerializationTyping(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) arg1).typing();
                case 3:
                    return arg1;
            }
        }
    }

    /** findSerializer(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Object; */
    public static Object findSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) o0).using();
                    o1 = api.com.fasterxml.jackson.databind.JsonSerializer$None.class;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o0 = api.com.fasterxml.jackson.annotation.JsonRawValue.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonRawValue.class);
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonRawValue) o0).value();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getRawType();
                    o0 = api.com.fasterxml.jackson.databind.ser.std.RawSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.RawSerializer) o0).$init(arg1);
                    return o0;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findSetterInfo(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/annotation/JsonSetter$Value; */
    public static Object findSetterInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonSetter.class;
        arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonSetter.class);
        arg1 = api.com.fasterxml.jackson.annotation.JsonSetter$Value.from(arg1);
        return arg1;
    }

    /** findSubtypes(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/util/List; */
    public static Object findSubtypes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonSubTypes.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonSubTypes.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonSubTypes) arg1).value();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 8; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i3];
                    o5 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonSubTypes$Type) o4).value();
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonSubTypes$Type) o4).name();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o5).$init(o6, o7);
                    ((api.java.util.ArrayList) o0).add(o5);
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonSubTypes$Type) o4).names();
                    i6 = java.lang.reflect.Array.getLength(o5);
                    i7 = i2;
                case 5:
                    if (i7 >= i6) { block = 7; continue; }
                case 6:
                    o8 = ((Object[]) o5)[i7];
                    o9 = api.com.fasterxml.jackson.databind.jsontype.NamedType.$allocate();
                    o10 = ((api.com.fasterxml.jackson.annotation.JsonSubTypes$Type) o4).value();
                    ((api.com.fasterxml.jackson.databind.jsontype.NamedType) o9).$init(o10, o8);
                    ((api.java.util.ArrayList) o0).add(o9);
                    i7 = i7 + 1;
                    block = 5; continue;
                case 7:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** findTypeName(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/String; */
    public static Object findTypeName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonTypeName.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonTypeName.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonTypeName) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findTypeResolver(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object findTypeResolver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._findTypeResolver(arg1, arg2, arg3);
        return arg1;
    }

    /** findUnwrappingNameTransformer(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public static Object findUnwrappingNameTransformer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonUnwrapped.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonUnwrapped.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonUnwrapped) arg1).enabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonUnwrapped) arg1).prefix();
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonUnwrapped) arg1).suffix();
                    arg1 = api.com.fasterxml.jackson.databind.util.NameTransformer.simpleTransformer(o0, arg1);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findValueInstantiator(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/Object; */
    public static Object findValueInstantiator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonValueInstantiator.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.annotation.JsonValueInstantiator.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.annotation.JsonValueInstantiator) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** findViews(Lcom/fasterxml/jackson/databind/introspect/Annotated;)[Ljava/lang/Class; */
    public static Object findViews(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonView.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonView.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonView) arg1).value();
                case 3:
                    return arg1;
            }
        }
    }

    /** hasAnyGetter(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object hasAnyGetter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAnyGetter.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAnyGetter.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonAnyGetter) arg1).enabled();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** hasAnyGetterAnnotation(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int hasAnyGetterAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonAnyGetter.class;
        iA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._hasAnnotation(arg1, o0);
        return iA1;
    }

    /** hasAnySetter(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object hasAnySetter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAnySetter.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAnySetter.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonAnySetter) arg1).enabled();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                case 3:
                    return arg1;
            }
        }
    }

    /** hasAnySetterAnnotation(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int hasAnySetterAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonAnySetter.class;
        iA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._hasAnnotation(arg1, o0);
        return iA1;
    }

    /** hasAsKey(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object hasAsKey(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonKey.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonKey.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonKey) arg1).value();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** hasAsValue(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Ljava/lang/Boolean; */
    public static Object hasAsValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonValue.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonValue.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonValue) arg1).value();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** hasAsValueAnnotation(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Z */
    public static int hasAsValueAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonValue.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonValue.class);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonValue) arg1).value();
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

    /** hasCreatorAnnotation(Lcom/fasterxml/jackson/databind/introspect/Annotated;)Z */
    public static int hasCreatorAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonCreator.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonCreator) o0).mode();
                    o0 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (arg1 == o0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._cfgConstructorPropertiesImpliesCreator;
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    i0 = (arg1 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector._java7Helper;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.ext.Java7Support) o0).hasCreatorAnnotation(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA1;
                case 9:
                    return i1;
            }
        }
    }

    /** hasIgnoreMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Z */
    public static int hasIgnoreMarker(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._isIgnorable(arg1);
        return iA1;
    }

    /** hasRequiredMarker(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean; */
    public static Object hasRequiredMarker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonProperty.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonProperty.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonProperty) arg1).required();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isAnnotationBundle(Ljava/lang/annotation/Annotation;)Z */
    public static int isAnnotationBundle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.annotation.Annotation) arg1).annotationType();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._annotationsInside;
                    o0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JacksonAnnotationsInside.class;
                    o0 = ((api.java.lang.Class) arg1).getAnnotation(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._annotationsInside;
                    ((api.com.fasterxml.jackson.databind.util.LRUMap) o1).putIfAbsent(arg1, o0);
                case 5:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
            }
        }
    }

    /** isIgnorableType(Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)Ljava/lang/Boolean; */
    public static Object isIgnorableType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreType.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg1, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIgnoreType.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreType) arg1).value();
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                case 3:
                    return arg1;
            }
        }
    }

    /** isTypeId(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Ljava/lang/Boolean; */
    public static Object isTypeId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeId.class;
        iA1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._hasAnnotation(arg1, o0);
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        return arg1;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._annotationsInside;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
                    i1 = 48;
                    ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).$init(i1, i1);
                    ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._annotationsInside = o0;
                case 2:
                    return self;
            }
        }
    }

    /** refineDeserializationType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refineDeserializationType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonDeserialize.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) o0).as();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o2);
                case 3:
                    if (o2 == null) { block = 9; continue; }
                case 4:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasRawClass(o2);
                    if (i3 != 0) { block = 9; continue; }
                case 5:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper(arg3, o2);
                    if (i3 != 0) { block = 9; continue; }
                case 6:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(arg3, o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o2 = ((api.java.lang.Class) o2).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o2, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Failed to narrow type %s with annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o1, arg2, arg1);
                    throw (Throwable) o0;
                case 9:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    if (i2 == 0) { block = 18; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    o3 = o1;
                    block = 13; continue;
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) o0).keyAs();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o3);
                case 13:
                    if (o3 == null) { block = 18; continue; }
                case 14:
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper(o2, o3);
                    if (i4 != 0) { block = 18; continue; }
                case 15:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(o2, o3);
                        o4 = arg3;
                        o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                        arg3 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) o4).withKeyType(o2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    block = 18; continue;
                case 17:
                    arg1 = caughtError;
                    o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o2 = ((api.java.lang.Class) o3).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o2, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Failed to narrow key type of %s with concrete-type annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o1, arg2, arg1);
                    throw (Throwable) o0;
                case 18:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getContentType();
                    if (o2 == null) { block = 27; continue; }
                case 19:
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    o0 = o1;
                    block = 22; continue;
                case 21:
                    o0 = ((api.com.fasterxml.jackson.databind.annotation.JsonDeserialize) o0).contentAs();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o0);
                case 22:
                    if (o0 == null) { block = 27; continue; }
                case 23:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper(o2, o0);
                    if (i3 != 0) { block = 27; continue; }
                case 24:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(o2, o0);
                        arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withContentType(arg1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    block = 27; continue;
                case 26:
                    arg1 = caughtError;
                    o2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o0 = ((api.java.lang.Class) o0).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o0, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Failed to narrow value type of %s with concrete-type annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o2).$init(o1, arg2, arg1);
                    throw (Throwable) o2;
                case 27:
                    return arg3;
            }
        }
    }

    /** refineSerializationType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object refineSerializationType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) self)._findAnnotation(arg2, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.annotation.JsonSerialize.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    block = 3; continue;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) o0).as();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o2);
                case 3:
                    if (o2 == null) { block = 16; continue; }
                case 4:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).hasRawClass(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withStaticTyping();
                    block = 16; continue;
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                case 7:
                    try {
                        i4 = ((api.java.lang.Class) o2).isAssignableFrom(o3);
                        if (i4 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructGeneralizedType(arg3, o2);
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.java.lang.Class) o3).isAssignableFrom(o2);
                        if (i4 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(arg3, o2);
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        i3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper$2(o3, o2);
                        if (i3 == 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withStaticTyping();
                        block = 16; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                        o0 = "Cannot refine serialization type %s into %s; types not related";
                        o3 = ((api.java.lang.Class) o2).getName();
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o3};
                        o0 = api.java.lang.String.format(o0, o3);
                        ((api.com.fasterxml.jackson.databind.JsonMappingException) arg1).$init(o1, o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o2 = ((api.java.lang.Class) o2).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o2, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Failed to widen type %s with annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o1, arg2, arg1);
                    throw (Throwable) o0;
                case 16:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    if (i2 == 0) { block = 34; continue; }
                case 17:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    o3 = o1;
                    block = 20; continue;
                case 19:
                    o3 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) o0).keyAs();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o3);
                case 20:
                    if (o3 == null) { block = 34; continue; }
                case 21:
                    i4 = ((api.com.fasterxml.jackson.databind.JavaType) o2).hasRawClass(o3);
                    if (i4 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).withStaticTyping();
                    block = 31; continue;
                case 23:
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                case 24:
                    try {
                        i5 = ((api.java.lang.Class) o3).isAssignableFrom(o4);
                        if (i5 == 0) { block = 27; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 25:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructGeneralizedType(o2, o3);
                        block = 31; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    try {
                        arg1 = caughtError;
                        block = 33; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 27:
                    try {
                        i5 = ((api.java.lang.Class) o4).isAssignableFrom(o3);
                        if (i5 == 0) { block = 29; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 28:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(o2, o3);
                        block = 31; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 29:
                    try {
                        i4 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper$2(o4, o3);
                        if (i4 == 0) { block = 32; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 30:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).withStaticTyping();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 31:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg3).withKeyType(o2);
                    block = 34; continue;
                case 32:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                        o0 = "Cannot refine serialization key type %s into %s; types not related";
                        o4 = ((api.java.lang.Class) o3).getName();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o4};
                        o0 = api.java.lang.String.format(o0, o2);
                        ((api.com.fasterxml.jackson.databind.JsonMappingException) arg1).$init(o1, o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 33:
                    o0 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o2 = ((api.java.lang.Class) o3).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o2, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Failed to widen key type of %s with concrete-type annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o0).$init(o1, arg2, arg1);
                    throw (Throwable) o0;
                case 34:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getContentType();
                    if (o2 == null) { block = 52; continue; }
                case 35:
                    if (o0 != null) { block = 37; continue; }
                case 36:
                    o0 = o1;
                    block = 38; continue;
                case 37:
                    o0 = ((api.com.fasterxml.jackson.databind.annotation.JsonSerialize) o0).contentAs();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._classIfExplicit(o0);
                case 38:
                    if (o0 == null) { block = 52; continue; }
                case 39:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).hasRawClass(o0);
                    if (i3 == 0) { block = 41; continue; }
                case 40:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).withStaticTyping();
                    block = 49; continue;
                case 41:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                case 42:
                    try {
                        i4 = ((api.java.lang.Class) o0).isAssignableFrom(o3);
                        if (i4 == 0) { block = 45; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 43:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructGeneralizedType(o2, o0);
                        block = 49; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 44:
                    try {
                        arg1 = caughtError;
                        block = 51; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 45:
                    try {
                        i4 = ((api.java.lang.Class) o3).isAssignableFrom(o0);
                        if (i4 == 0) { block = 47; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 46:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(o2, o0);
                        block = 49; continue;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 47:
                    try {
                        iA1 = ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._primitiveAndWrapper$2(o3, o0);
                        if (iA1 == 0) { block = 50; continue; }
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 48:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).withStaticTyping();
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 49:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withContentType(arg1);
                    block = 52; continue;
                case 50:
                    try {
                        arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                        o3 = "Cannot refine serialization content type %s into %s; types not related";
                        o4 = ((api.java.lang.Class) o0).getName();
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o4};
                        o2 = api.java.lang.String.format(o3, o2);
                        ((api.com.fasterxml.jackson.databind.JsonMappingException) arg1).$init(o1, o2);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 44; continue;
                    }
                case 51:
                    o2 = api.com.fasterxml.jackson.databind.JsonMappingException.$allocate();
                    o0 = ((api.java.lang.Class) o0).getName();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
                    o3 = ((api.java.lang.Throwable) arg1).getMessage();
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) o0, (api.java.lang.Object) arg2, (api.java.lang.Object) o3};
                    arg3 = "Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from \'%s\': %s";
                    arg2 = api.java.lang.String.format(arg3, arg2);
                    ((api.com.fasterxml.jackson.databind.JsonMappingException) o2).$init(o1, arg2, arg1);
                    throw (Throwable) o2;
                case 52:
                    return arg3;
            }
        }
    }

    /** resolveSetterConflict(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object resolveSetterConflict(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg2).getRawParameterType(iA1);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg3).getRawParameterType(iA1);
                    i1 = ((api.java.lang.Class) o0).isPrimitive();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    return arg2;
                case 3:
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    o1 = api.java.lang.String.class;
                    if (o0 != o1) { block = 8; continue; }
                case 6:
                    if (arg1 == o1) { block = 10; continue; }
                case 7:
                    return arg2;
                case 8:
                    if (arg1 != o1) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setConstructorPropertiesImpliesCreator(Z)Lcom/fasterxml/jackson/databind/introspect/JacksonAnnotationIntrospector; */
    public static Object setConstructorPropertiesImpliesCreator(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector) self)._cfgConstructorPropertiesImpliesCreator = arg1;
        return self;
    }

    /** version()Lcom/fasterxml/jackson/core/Version; */
    public static Object version(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.cfg.PackageVersion.VERSION;
        return o0;
    }
}
