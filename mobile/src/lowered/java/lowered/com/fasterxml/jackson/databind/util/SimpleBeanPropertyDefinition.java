package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition */
public final class SimpleBeanPropertyDefinition {
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _annotationIntrospector;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _fullName;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public Object _inclusion;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _member;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public Object _metadata;

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/PropertyMetadata;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) self).$init();
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector = arg1;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member = arg2;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName = arg3;
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg4 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 2:
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata = arg4;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion = arg5;
                    return;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/util/SimpleBeanPropertyDefinition; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0;
        o6 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getName();
        o3 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
        i4 = 0;
        o4 = null;
        o5 = api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.EMPTY_INCLUDE;
        o0 = o6;
        o2 = arg2;
        ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/util/SimpleBeanPropertyDefinition; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.EMPTY_INCLUDE;
        arg1 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.construct$2(arg1, arg2, arg3, o0, o1);
        return arg1;
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/PropertyMetadata;Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/databind/util/SimpleBeanPropertyDefinition; */
    public static Object construct$3(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (arg5 != o0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    arg5 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.construct(arg5, o0);
                case 4:
                    o5 = arg5;
                    block = 6; continue;
                case 5:
                    arg5 = api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.EMPTY_INCLUDE;
                    block = 4; continue;
                case 6:
                    arg5 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o0 = arg5;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o0).$init(o1, o2, o3, o4, o5);
                    return arg5;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/PropertyMetadata;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/util/SimpleBeanPropertyDefinition; */
    public static Object construct$4(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        o0 = o6;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** findInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion;
        return o0;
    }

    /** getConstructorParameter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter; */
    public static Object getConstructorParameter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getConstructorParameters()Ljava/util/Iterator; */
    public static Object getConstructorParameters(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self).getConstructorParameter();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
                    return o0;
                case 2:
                    o0 = api.java.util.Collections.singleton(o0);
                    o0 = ((api.java.util.Set) o0).iterator();
                    return o0;
            }
        }
    }

    /** getField()Lcom/fasterxml/jackson/databind/introspect/AnnotatedField; */
    public static Object getField(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
        return o0;
    }

    /** getGetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getGetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterCount();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getInternalName()Ljava/lang/String; */
    public static Object getInternalName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self).getName();
        return o0;
    }

    /** getMetadata()Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object getMetadata(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).getSimpleName();
        return o0;
    }

    /** getPrimaryMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getPrimaryMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
        return o0;
    }

    /** getPrimaryType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getPrimaryType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getType();
                    return o0;
            }
        }
    }

    /** getRawPrimaryType()Ljava/lang/Class; */
    public static Object getRawPrimaryType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Object.class;
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o0).getRawType();
                    return o0;
            }
        }
    }

    /** getSetter()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object getSetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).getParameterCount();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getWrapperName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findWrapperName(o1);
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** hasConstructorParameter()Z */
    public static int hasConstructorParameter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
        i0 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedParameter ? 1 : 0);
        return i0;
    }

    /** hasField()Z */
    public static int hasField(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
        i0 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
        return i0;
    }

    /** hasGetter()Z */
    public static int hasGetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self).getGetter();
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

    /** hasName(Lcom/fasterxml/jackson/databind/PropertyName;)Z */
    public static int hasName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
        iA1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).$equals(arg1);
        return iA1;
    }

    /** hasSetter()Z */
    public static int hasSetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self).getSetter();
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

    /** isExplicitlyIncluded()Z */
    public static int isExplicitlyIncluded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** isExplicitlyNamed()Z */
    public static int isExplicitlyNamed(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** withInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o4 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
                    o5 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata;
                    o1 = o0;
                    o6 = arg1;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** withMetadata(Lcom/fasterxml/jackson/databind/PropertyMetadata;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withMetadata(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o4 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
                    o6 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion;
                    o1 = o0;
                    o5 = arg1;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).$equals(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o5 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata;
                    o6 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion;
                    o1 = o0;
                    o4 = arg1;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }

    /** withSimpleName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition; */
    public static Object withSimpleName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).hasSimpleName(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._fullName;
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).hasNamespace();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._annotationIntrospector;
                    o3 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._member;
                    o4 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    ((api.com.fasterxml.jackson.databind.PropertyName) o4).$init(arg1);
                    o5 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._metadata;
                    o6 = ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) self)._inclusion;
                    o1 = o0;
                    ((api.com.fasterxml.jackson.databind.util.SimpleBeanPropertyDefinition) o1).$init(o2, o3, o4, o5, o6);
                    return o0;
            }
        }
    }
}
