package com.fasterxml.jackson.databind.introspect;

/** AnnotatedClass.java */
public final class AnnotatedClass extends com.fasterxml.jackson.databind.introspect.Annotated implements com.fasterxml.jackson.databind.introspect.TypeResolutionContext {
    private static final com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators NO_CREATORS;
    protected final com.fasterxml.jackson.databind.AnnotationIntrospector _annotationIntrospector;
    protected final com.fasterxml.jackson.databind.type.TypeBindings _bindings;
    protected final Class _class;
    protected final com.fasterxml.jackson.databind.util.Annotations _classAnnotations;
    protected final boolean _collectAnnotations;
    protected com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators _creators;
    protected java.util.List _fields;
    protected com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap _memberMethods;
    protected final com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver _mixInResolver;
    protected transient Boolean _nonStaticInnerClass;
    protected final Class _primaryMixIn;
    protected final java.util.List _superTypes;
    protected final com.fasterxml.jackson.databind.JavaType _type;
    protected final com.fasterxml.jackson.databind.type.TypeFactory _typeFactory;

    static {
        java.util.List list = java.util.Collections.emptyList();
        java.util.List list2 = java.util.Collections.emptyList();
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators = new com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators((com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) null, list, list2);
        NO_CREATORS = creators;
    }

    public AnnotatedClass(com.fasterxml.jackson.databind.JavaType javaType, Class type, java.util.List list, Class type2, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.type.TypeBindings typeBindings, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver, com.fasterxml.jackson.databind.type.TypeFactory typeFactory) {
        this(javaType, type, list, type2, annotations, typeBindings, annotationIntrospector, mixInResolver, typeFactory, true);
    }

    public AnnotatedClass(com.fasterxml.jackson.databind.JavaType javaType, Class type, java.util.List list, Class type2, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.type.TypeBindings typeBindings, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver, com.fasterxml.jackson.databind.type.TypeFactory typeFactory, boolean flag) {
        super();
        this._type = javaType;
        this._class = type;
        this._superTypes = list;
        this._primaryMixIn = type2;
        this._classAnnotations = annotations;
        this._bindings = typeBindings;
        this._annotationIntrospector = annotationIntrospector;
        this._mixInResolver = mixInResolver;
        this._typeFactory = typeFactory;
        this._collectAnnotations = flag;
    }

    public AnnotatedClass(Class type) {
        super();
        this._type = null;
        this._class = type;
        java.util.List list = java.util.Collections.emptyList();
        this._superTypes = list;
        this._primaryMixIn = null;
        com.fasterxml.jackson.databind.util.Annotations annotations = com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyAnnotations();
        this._classAnnotations = annotations;
        com.fasterxml.jackson.databind.type.TypeBindings typeBindings = com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        this._bindings = typeBindings;
        this._annotationIntrospector = null;
        this._mixInResolver = null;
        this._typeFactory = null;
        this._collectAnnotations = false;
    }

    private final com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators _creators() {
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators = this._creators;
        if (creators != null) {
            return creators;
        }
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        if (javaType != null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            Class type = this._primaryMixIn;
            boolean flag = this._collectAnnotations;
            com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators2 = com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector.collectCreators(annotationIntrospector, typeFactory, (com.fasterxml.jackson.databind.introspect.TypeResolutionContext) this, javaType, type, flag);
            this._creators = creators2;
            return creators2;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators3 = com.fasterxml.jackson.databind.introspect.AnnotatedClass.NO_CREATORS;
        this._creators = creators3;
        return creators3;
    }

    private final java.util.List _fields() {
        java.util.List list = this._fields;
        if (list != null) {
            return list;
        }
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        if (javaType != null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver = this._mixInResolver;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            boolean flag = this._collectAnnotations;
            java.util.List list2 = com.fasterxml.jackson.databind.introspect.AnnotatedFieldCollector.collectFields(annotationIntrospector, (com.fasterxml.jackson.databind.introspect.TypeResolutionContext) this, mixInResolver, typeFactory, javaType, flag);
            this._fields = list2;
            return list2;
        }
        java.util.List list3 = java.util.Collections.emptyList();
        this._fields = list3;
        return list3;
    }

    private final com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap _methods() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap = this._memberMethods;
        if (annotatedMethodMap != null) {
            return annotatedMethodMap;
        }
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        if (javaType != null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
            com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver = this._mixInResolver;
            com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
            java.util.List list = this._superTypes;
            Class type = this._primaryMixIn;
            boolean flag = this._collectAnnotations;
            com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap2 = com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector.collectMethods(annotationIntrospector, (com.fasterxml.jackson.databind.introspect.TypeResolutionContext) this, mixInResolver, typeFactory, javaType, list, type, flag);
            this._memberMethods = annotatedMethodMap2;
            return annotatedMethodMap2;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap3 = new com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap();
        this._memberMethods = annotatedMethodMap3;
        return annotatedMethodMap3;
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotatedClass construct(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        return com.fasterxml.jackson.databind.introspect.AnnotatedClass.construct(javaType, mapperConfig, (com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) mapperConfig);
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotatedClass construct(com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver) {
        return com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolve(mapperConfig, javaType, mixInResolver);
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotatedClass constructWithoutSuperTypes(Class type, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        return com.fasterxml.jackson.databind.introspect.AnnotatedClass.constructWithoutSuperTypes(type, mapperConfig, (com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) mapperConfig);
    }

    public static com.fasterxml.jackson.databind.introspect.AnnotatedClass constructWithoutSuperTypes(Class type, com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver mixInResolver) {
        return com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(mapperConfig, type, mixInResolver);
    }

    public Iterable annotations() {
        com.fasterxml.jackson.databind.util.Annotations annotations = this._classAnnotations;
        boolean flag = annotations instanceof com.fasterxml.jackson.databind.introspect.AnnotationMap;
        if (!flag) {
            boolean flag2 = annotations instanceof com.fasterxml.jackson.databind.introspect.AnnotationCollector$OneAnnotation;
            if (flag2) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("please use getAnnotations/ hasAnnotation to check for Annotations");
                throw unsupportedOperationException;
            }
            boolean flag3 = annotations instanceof com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations;
            if (flag3) {
                UnsupportedOperationException unsupportedOperationException2 = new UnsupportedOperationException("please use getAnnotations/ hasAnnotation to check for Annotations");
                throw unsupportedOperationException2;
            }
            java.util.List list = java.util.Collections.emptyList();
            return list;
        }
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = (com.fasterxml.jackson.databind.introspect.AnnotationMap) annotations;
        return annotationMap.annotations();
    }

    public boolean equals(Object object) {
        if (object != this) {
            Class type = com.fasterxml.jackson.databind.introspect.AnnotatedClass.class;
            boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.hasClass(object, type);
            if (flag) {
                com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass = (com.fasterxml.jackson.databind.introspect.AnnotatedClass) object;
                Class type2 = annotatedClass._class;
                Class type3 = this._class;
                if (type2 != type3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public Iterable fields() {
        java.util.List list = this._fields();
        return list;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod findMethod(String text, Class[] array) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap = this._methods();
        return annotatedMethodMap.find(text, array);
    }

    public Class getAnnotatedTyped() {
        return this._class;
    }

    public java.lang.reflect.AnnotatedElement getAnnotated() {
        Class type = this.getAnnotatedTyped();
        return type;
    }

    public java.lang.annotation.Annotation getAnnotation(Class type) {
        com.fasterxml.jackson.databind.util.Annotations annotations = this._classAnnotations;
        return annotations.get(type);
    }

    public com.fasterxml.jackson.databind.util.Annotations getAnnotations() {
        return this._classAnnotations;
    }

    public java.util.List getConstructors() {
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators = this._creators();
        return creators.constructors;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedConstructor getDefaultConstructor() {
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators = this._creators();
        return creators.defaultConstructor;
    }

    public java.util.List getFactoryMethods() {
        com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators creators = this._creators();
        return creators.creatorMethods;
    }

    public int getFieldCount() {
        java.util.List list = this._fields();
        return list.size();
    }

    public int getMemberMethodCount() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap = this._methods();
        return annotatedMethodMap.size();
    }

    public int getModifiers() {
        Class type = this._class;
        return type.getModifiers();
    }

    public String getName() {
        Class type = this._class;
        return type.getName();
    }

    public Class getRawType() {
        return this._class;
    }

    public java.util.List getStaticMethods() {
        return this.getFactoryMethods();
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public boolean hasAnnotation(Class type) {
        com.fasterxml.jackson.databind.util.Annotations annotations = this._classAnnotations;
        return annotations.has(type);
    }

    public boolean hasAnnotations() {
        com.fasterxml.jackson.databind.util.Annotations annotations = this._classAnnotations;
        int value = annotations.size();
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasOneOf(Class[] array) {
        com.fasterxml.jackson.databind.util.Annotations annotations = this._classAnnotations;
        return annotations.hasOneOf(array);
    }

    public int hashCode() {
        Class type = this._class;
        String text = type.getName();
        return text.hashCode();
    }

    public boolean isNonStaticInnerClass() {
        Boolean item = this._nonStaticInnerClass;
        if (item != null) {
            return item.booleanValue();
        }
        Class type = this._class;
        boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.isNonStaticInnerClass(type);
        Boolean item2 = Boolean.valueOf(flag);
        this._nonStaticInnerClass = item2;
        return item2.booleanValue();
    }

    public Iterable memberMethods() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap annotatedMethodMap = this._methods();
        return annotatedMethodMap;
    }

    public com.fasterxml.jackson.databind.JavaType resolveType(java.lang.reflect.Type type) {
        com.fasterxml.jackson.databind.type.TypeFactory typeFactory = this._typeFactory;
        com.fasterxml.jackson.databind.type.TypeBindings typeBindings = this._bindings;
        return typeFactory.resolveMemberType(type, typeBindings);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[AnnotedClass ");
        Class type = this._class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
