package lowered.com.fasterxml.jackson.databind;

/** DatabindContext.java (com.fasterxml.jackson.databind.DatabindContext) */
public abstract class DatabindContext {
    public static final int MAX_ERROR_STR_LEN = 500;

    /** canOverrideAccessModifiers()Z */
    public abstract boolean canOverrideAccessModifiers();

    /** constructSpecializedType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public abstract Object constructSpecializedType(Object arg1, Object arg2);

    /** getActiveView()Ljava/lang/Class; */
    public abstract Object getActiveView();

    /** getAnnotationIntrospector()Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public abstract Object getAnnotationIntrospector();

    /** getAttribute(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object getAttribute(Object arg1);

    /** getConfig()Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public abstract Object getConfig();

    /** getDefaultPropertyFormat(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public abstract Object getDefaultPropertyFormat(Object arg1);

    /** getLocale()Ljava/util/Locale; */
    public abstract Object getLocale();

    /** getTimeZone()Ljava/util/TimeZone; */
    public abstract Object getTimeZone();

    /** getTypeFactory()Lcom/fasterxml/jackson/databind/type/TypeFactory; */
    public abstract Object getTypeFactory();

    /** invalidTypeIdException(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException; */
    public abstract Object invalidTypeIdException(Object arg1, String arg2, String arg3);

    /** isEnabled(Lcom/fasterxml/jackson/databind/MapperFeature;)Z */
    public abstract boolean isEnabled(Object arg1);

    /** reportBadDefinition(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Ljava/lang/Object; */
    public abstract Object reportBadDefinition$(Object arg1, String arg2);

    /** setAttribute(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/DatabindContext; */
    public abstract Object setAttribute(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** _resolveAndValidateGeneric(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;I)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _resolveAndValidateGeneric(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getConfig();
                    i1 = 0;
                    o1 = null;
                    oA4 = ((api.java.lang.String) arg2).substring(i1, arg4);
                    oA4 = ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator) arg3).validateSubClassName(o0, arg1, oA4);
                    o1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
                    if (oA4 != o1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwSubtypeNameNotAllowed(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                    o1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1).constructFromCanonical(arg2);
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).isTypeOrSubTypeOf(o2);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwNotASubtype(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    if (oA4 == o2) { block = 7; continue; }
                case 5:
                    oA4 = ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator) arg3).validateSubType(o0, arg1, o1);
                    if (oA4 == o2) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwSubtypeClassNotAllowed(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 7:
                    return o1;
            }
        }
    }

    /** _colonConcat(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object _colonConcat(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ": ";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** _desc(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _desc(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[N/A]";
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._truncate(arg1);
                    return arg1;
            }
        }
    }

    /** _format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object _format(Object self, Object arg1, Object arg2) throws Throwable {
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
                    return arg1;
            }
        }
    }

    /** _quotedString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _quotedString(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "[N/A]";
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._truncate(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    o0 = "\"%s\"";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    return arg1;
            }
        }
    }

    /** _throwNotASubtype(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _throwNotASubtype(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "Not a subtype";
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, o0);
        throw (Throwable) arg1;
    }

    /** _throwSubtypeClassNotAllowed(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Ljava/lang/Object; */
    public static Object _throwSubtypeClassNotAllowed(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Configured `PolymorphicTypeValidator` (of type ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = ") denied resolution";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** _throwSubtypeNameNotAllowed(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Ljava/lang/Object; */
    public static Object _throwSubtypeNameNotAllowed(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Configured `PolymorphicTypeValidator` (of type ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg3);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = ") denied resolution";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, arg3);
        throw (Throwable) arg1;
    }

    /** _truncate(Ljava/lang/String;)Ljava/lang/String; */
    public static Object _truncate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 500;
                    if (i0 > i1) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i2 = 0;
                    o2 = null;
                    o2 = ((api.java.lang.String) arg1).substring(i2, i1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "]...[";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = ((api.java.lang.String) arg1).length();
                    i2 = i2 - i1;
                    arg1 = ((api.java.lang.String) arg1).substring(i2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** constructType(Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object constructType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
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
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructType(arg1);
                    return arg1;
            }
        }
    }

    /** converterInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object converterInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.util.Converter ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.util.Converter.class);
                    return arg2;
                case 4:
                    i1 = (arg2 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 5:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Class.class);
                    o1 = api.com.fasterxml.jackson.databind.util.Converter$None.class;
                    if (arg2 == o1) { block = 16; continue; }
                case 6:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg2);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 16; continue;
                case 8:
                    o1 = api.com.fasterxml.jackson.databind.util.Converter.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg2);
                    if (i1 == 0) { block = 15; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o2).converterInstance(o1, arg1, arg2);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.util.Converter.class);
                case 14:
                    return o0;
                case 15:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned Class ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected Class<Converter>";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    return o0;
                case 17:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector returned Converter definition of type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.Object) arg2).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "; expected type Converter or Class<Converter> instead";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** objectIdGeneratorInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;)Lcom/fasterxml/jackson/annotation/ObjectIdGenerator; */
    public static Object objectIdGeneratorInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) arg2).getGeneratorType();
                    o1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).getHandlerInstantiator();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o2).objectIdGeneratorInstance(o1, arg1, o0);
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(o0, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class);
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) arg2).getScope();
                    arg1 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator) arg1).forScope(arg2);
                    return arg1;
            }
        }
    }

    /** objectIdResolverInstance(Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/introspect/ObjectIdInfo;)Lcom/fasterxml/jackson/annotation/ObjectIdResolver; */
    public static Object objectIdResolverInstance(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) arg2).getResolverType();
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getHandlerInstantiator();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.HandlerInstantiator) o1).resolverIdGeneratorInstance(o0, arg1, arg2);
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg2, iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.ObjectIdResolver.class);
                case 5:
                    return arg1;
            }
        }
    }

    /** reportBadDefinition(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object reportBadDefinition(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).constructType(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).reportBadDefinition(arg1, arg2);
        return arg1;
    }

    /** resolveAndValidateSubType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveAndValidateSubType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 60;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._resolveAndValidateGeneric(arg1, arg2, arg3, i0);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator) arg3).validateSubClassName(o0, arg1, arg2);
                    o2 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
                    if (o1 != o2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwSubtypeNameNotAllowed(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 4:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                        o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o2).findClass(arg2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isTypeOrSuperTypeOf(o2);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwNotASubtype(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o3).constructSpecializedType(arg1, o2);
                    o3 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.INDETERMINATE;
                    if (o1 != o3) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator) arg3).validateSubType(o0, arg1, o2);
                    o1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    if (o0 == o1) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self)._throwSubtypeClassNotAllowed(arg1, arg2, arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JavaType.class);
                    return arg1;
                case 10:
                    return o2;
                case 11:
                    arg3 = caughtError;
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    o0 = ((api.java.lang.Class) o0).getName();
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg3);
                    arg3 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg3};
                    o0 = "problem: (%s) %s";
                    arg3 = api.java.lang.String.format(o0, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, arg3);
                    throw (Throwable) arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** resolveSubType(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object resolveSubType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 60;
                    i0 = ((api.java.lang.String) arg2).indexOf(i0);
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).constructFromCanonical(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isTypeOrSubTypeOf(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    return o0;
                case 3:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                        o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findClass(arg2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isTypeOrSuperTypeOf(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).getTypeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg2).constructSpecializedType(arg1, o0);
                    return arg1;
                case 6:
                    o0 = "Not a subtype";
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, o0);
                    throw (Throwable) arg1;
                case 7:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o0};
                    o1 = "problem: (%s) %s";
                    o0 = api.java.lang.String.format(o1, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) self).invalidTypeIdException(arg1, arg2, o0);
                    throw (Throwable) arg1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
