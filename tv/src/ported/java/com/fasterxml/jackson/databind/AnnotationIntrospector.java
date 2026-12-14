package com.fasterxml.jackson.databind;

/** AnnotationIntrospector.java */
public abstract class AnnotationIntrospector implements com.fasterxml.jackson.core.Versioned, java.io.Serializable {
    public AnnotationIntrospector() {}

    public static com.fasterxml.jackson.databind.AnnotationIntrospector nopInstance() {
        com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector nopAnnotationIntrospector = com.fasterxml.jackson.databind.introspect.NopAnnotationIntrospector.instance;
        return nopAnnotationIntrospector;
    }

    public static com.fasterxml.jackson.databind.AnnotationIntrospector pair(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2) {
        com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair annotationIntrospectorPair = new com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair(annotationIntrospector, annotationIntrospector2);
        return annotationIntrospectorPair;
    }

    public java.lang.annotation.Annotation _findAnnotation(com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return annotated.getAnnotation(type);
    }

    public boolean _hasAnnotation(com.fasterxml.jackson.databind.introspect.Annotated annotated, Class type) {
        return annotated.hasAnnotation(type);
    }

    public boolean _hasOneOf(com.fasterxml.jackson.databind.introspect.Annotated annotated, Class[] array) {
        return annotated.hasOneOf(array);
    }

    public java.util.Collection allIntrospectors() {
        java.util.List list = java.util.Collections.singletonList((Object) this);
        return list;
    }

    public java.util.Collection allIntrospectors(java.util.Collection collection) {
        collection.add((Object) this);
        return collection;
    }

    public void findAndAddVirtualProperties(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, java.util.List list) {

    }

    public com.fasterxml.jackson.databind.introspect.VisibilityChecker findAutoDetectVisibility(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.introspect.VisibilityChecker visibilityChecker) {
        return visibilityChecker;
    }

    public String findClassDescription(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Object findContentDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Object findContentSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonCreator$Mode findCreatorAnnotation(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        boolean flag = this.hasCreatorAnnotation(annotated);
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.annotation.JsonCreator$Mode mode = this.findCreatorBinding(annotated);
        if (mode != null) {
            return mode;
        }
        return com.fasterxml.jackson.annotation.JsonCreator$Mode.DEFAULT;
    }

    public com.fasterxml.jackson.annotation.JsonCreator$Mode findCreatorBinding(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Enum findDefaultEnumValue(Class type) {
        return null;
    }

    public Object findDeserializationContentConverter(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public Class findDeserializationContentType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public Object findDeserializationConverter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Class findDeserializationKeyType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public Class findDeserializationType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public Object findDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public void findEnumAliases(Class type, Enum[] array, String[][] array2) {

    }

    public String findEnumValue(Enum item) {
        return item.name();
    }

    public String[] findEnumValues(Class type, Enum[] array, String[] array2) {
        return array2;
    }

    public Object findFilterId(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findFormat(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return com.fasterxml.jackson.annotation.JsonFormat$Value.empty();
    }

    public Boolean findIgnoreUnknownProperties(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public String findImplicitPropertyName(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JacksonInject$Value findInjectableValue(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        Object object = this.findInjectableValueId(annotatedMember);
        if (object == null) {
            return null;
        }
        return com.fasterxml.jackson.annotation.JacksonInject$Value.forId(object);
    }

    public Object findInjectableValueId(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public Object findKeyDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Object findKeySerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Boolean findMergeInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName findNameForDeserialization(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName findNameForSerialization(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Object findNamingStrategy(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Object findNullSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo findObjectIdInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo findObjectReferenceInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo) {
        return objectIdInfo;
    }

    public Class findPOJOBuilder(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value findPOJOBuilderConfig(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public String[] findPropertiesToIgnore(com.fasterxml.jackson.databind.introspect.Annotated annotated, boolean flag) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonProperty$Access findPropertyAccess(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public java.util.List findPropertyAliases(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findPropertyContentTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public String findPropertyDefaultValue(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public String findPropertyDescription(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value findPropertyIgnoralByName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return this.findPropertyIgnorals(annotated);
    }

    public com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value findPropertyIgnorals(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.empty();
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
    }

    public com.fasterxml.jackson.annotation.JsonIncludeProperties$Value findPropertyInclusionByName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.all();
    }

    public Integer findPropertyIndex(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findPropertyTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty findReferenceType(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName findRenameByField(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField, com.fasterxml.jackson.databind.PropertyName propertyName) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName findRootName(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Object findSerializationContentConverter(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public Class findSerializationContentType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public Object findSerializationConverter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Include findSerializationInclusion(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.annotation.JsonInclude$Include include) {
        return include;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Include findSerializationInclusionForContent(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.annotation.JsonInclude$Include include) {
        return include;
    }

    public Class findSerializationKeyType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public String[] findSerializationPropertyOrder(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Boolean findSerializationSortAlphabetically(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Class findSerializationType(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing findSerializationTyping(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Object findSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value findSetterInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return com.fasterxml.jackson.annotation.JsonSetter$Value.empty();
    }

    public java.util.List findSubtypes(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public String findTypeName(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.JavaType javaType) {
        return null;
    }

    public com.fasterxml.jackson.databind.util.NameTransformer findUnwrappingNameTransformer(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public Object findValueInstantiator(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Class[] findViews(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName findWrapperName(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Boolean hasAnyGetter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        boolean flag = annotated instanceof com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod = (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) annotated;
        boolean flag2 = this.hasAnyGetterAnnotation(annotatedMethod);
        if (!flag2) {
            return null;
        }
        return Boolean.TRUE;
    }

    public boolean hasAnyGetterAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        return false;
    }

    public Boolean hasAnySetter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public boolean hasAnySetterAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        return false;
    }

    public Boolean hasAsKey(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return null;
    }

    public Boolean hasAsValue(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        boolean flag = annotated instanceof com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
        if (!flag) {
            return null;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod = (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) annotated;
        boolean flag2 = this.hasAsValueAnnotation(annotatedMethod);
        if (!flag2) {
            return null;
        }
        return Boolean.TRUE;
    }

    public boolean hasAsValueAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        return false;
    }

    public boolean hasCreatorAnnotation(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        return false;
    }

    public boolean hasIgnoreMarker(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return false;
    }

    public Boolean hasRequiredMarker(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public boolean isAnnotationBundle(java.lang.annotation.Annotation annotation) {
        return false;
    }

    public Boolean isIgnorableType(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        return null;
    }

    public Boolean isTypeId(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType refineDeserializationType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return javaType;
    }

    public com.fasterxml.jackson.databind.JavaType refineSerializationType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        return javaType;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod resolveSetterConflict(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod2) {
        return null;
    }

    public abstract com.fasterxml.jackson.core.Version version();
}
