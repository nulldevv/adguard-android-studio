package com.fasterxml.jackson.databind.introspect;

/** AnnotationIntrospectorPair.java */
public class AnnotationIntrospectorPair extends com.fasterxml.jackson.databind.AnnotationIntrospector implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.AnnotationIntrospector _primary;
    protected final com.fasterxml.jackson.databind.AnnotationIntrospector _secondary;

    public AnnotationIntrospectorPair(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2) {
        super();
        this._primary = annotationIntrospector;
        this._secondary = annotationIntrospector2;
    }

    public static com.fasterxml.jackson.databind.AnnotationIntrospector create(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector, com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2) {
        if (annotationIntrospector != null) {
            if (annotationIntrospector2 != null) {
                com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair annotationIntrospectorPair = new com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair(annotationIntrospector, annotationIntrospector2);
                return annotationIntrospectorPair;
            }
            return annotationIntrospector;
        }
        return annotationIntrospector2;
    }

    public Object _explicitClassOrOb(Object object, Class type) {
        if (object == null) {
            return null;
        }
        if (object != type) {
            boolean flag = object instanceof Class;
            if (!flag) {
                return object;
            }
            Class type2 = (Class) object;
            boolean flag2 = com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(type2);
            if (!flag2) {
                return object;
            }
            return null;
        }
        return null;
    }

    public boolean _isExplicitClassOrOb(Object object, Class type) {
        if (object == null) {
            return false;
        }
        if (object != type) {
            boolean flag = object instanceof Class;
            if (!flag) {
                return true;
            }
            Class type2 = (Class) object;
            boolean flag2 = com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(type2);
            return (flag2 ^ true);
        }
        return false;
    }

    public java.util.Collection allIntrospectors() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        return this.allIntrospectors((java.util.Collection) arrayList);
    }

    public java.util.Collection allIntrospectors(java.util.Collection collection) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        annotationIntrospector.allIntrospectors(collection);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        annotationIntrospector2.allIntrospectors(collection);
        return collection;
    }

    public void findAndAddVirtualProperties(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, java.util.List list) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        annotationIntrospector.findAndAddVirtualProperties(mapperConfig, annotatedClass, list);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        annotationIntrospector2.findAndAddVirtualProperties(mapperConfig, annotatedClass, list);
    }

    public com.fasterxml.jackson.databind.introspect.VisibilityChecker findAutoDetectVisibility(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.introspect.VisibilityChecker visibilityChecker) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.databind.introspect.VisibilityChecker visibilityChecker2 = annotationIntrospector.findAutoDetectVisibility(annotatedClass, visibilityChecker);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findAutoDetectVisibility(annotatedClass, visibilityChecker2);
    }

    public String findClassDescription(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findClassDescription(annotatedClass);
        if (text == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            return annotationIntrospector2.findClassDescription(annotatedClass);
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        return annotationIntrospector3.findClassDescription(annotatedClass);
    }

    public Object findContentDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findContentDeserializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonDeserializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findContentDeserializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public Object findContentSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findContentSerializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonSerializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findContentSerializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public com.fasterxml.jackson.annotation.JsonCreator$Mode findCreatorAnnotation(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.annotation.JsonCreator$Mode mode = annotationIntrospector.findCreatorAnnotation(mapperConfig, annotated);
        if (mode != null) {
            return mode;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findCreatorAnnotation(mapperConfig, annotated);
    }

    public com.fasterxml.jackson.annotation.JsonCreator$Mode findCreatorBinding(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.annotation.JsonCreator$Mode mode = annotationIntrospector.findCreatorBinding(annotated);
        if (mode == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            return annotationIntrospector2.findCreatorBinding(annotated);
        }
        return mode;
    }

    public Enum findDefaultEnumValue(Class type) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Enum item = annotationIntrospector.findDefaultEnumValue(type);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findDefaultEnumValue(type);
    }

    public Object findDeserializationContentConverter(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findDeserializationContentConverter(annotatedMember);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findDeserializationContentConverter(annotatedMember);
    }

    public Class findDeserializationContentType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findDeserializationContentType(annotated, javaType);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findDeserializationContentType(annotated, javaType);
    }

    public Object findDeserializationConverter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findDeserializationConverter(annotated);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findDeserializationConverter(annotated);
    }

    public Class findDeserializationKeyType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findDeserializationKeyType(annotated, javaType);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findDeserializationKeyType(annotated, javaType);
    }

    public Class findDeserializationType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findDeserializationType(annotated, javaType);
        if (type == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            return annotationIntrospector2.findDeserializationType(annotated, javaType);
        }
        return type;
    }

    public Object findDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findDeserializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonDeserializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findDeserializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public void findEnumAliases(Class type, Enum[] array, String[][] array2) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        annotationIntrospector.findEnumAliases(type, array, array2);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        annotationIntrospector2.findEnumAliases(type, array, array2);
    }

    public String findEnumValue(Enum item) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findEnumValue(item);
        if (text != null) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findEnumValue(item);
    }

    public String[] findEnumValues(Class type, Enum[] array, String[] array2) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        String[] array3 = annotationIntrospector.findEnumValues(type, array, array2);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findEnumValues(type, array, array3);
    }

    public Object findFilterId(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findFilterId(annotated);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findFilterId(annotated);
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findFormat(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.annotation.JsonFormat$Value value = annotationIntrospector.findFormat(annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        com.fasterxml.jackson.annotation.JsonFormat$Value value2 = annotationIntrospector2.findFormat(annotated);
        if (value2 != null) {
            return value2.withOverrides(value);
        }
        return value;
    }

    public Boolean findIgnoreUnknownProperties(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.findIgnoreUnknownProperties(annotatedClass);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findIgnoreUnknownProperties(annotatedClass);
    }

    public String findImplicitPropertyName(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findImplicitPropertyName(annotatedMember);
        if (text != null) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findImplicitPropertyName(annotatedMember);
    }

    public com.fasterxml.jackson.annotation.JacksonInject$Value findInjectableValue(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.annotation.JacksonInject$Value value = annotationIntrospector.findInjectableValue(annotatedMember);
        if (value != null) {
            return value;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findInjectableValue(annotatedMember);
    }

    public Object findInjectableValueId(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findInjectableValueId(annotatedMember);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findInjectableValueId(annotatedMember);
    }

    public Object findKeyDeserializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findKeyDeserializer(annotated);
        Class type = com.fasterxml.jackson.databind.KeyDeserializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findKeyDeserializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public Object findKeySerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findKeySerializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonSerializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findKeySerializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public Boolean findMergeInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.findMergeInfo(annotated);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findMergeInfo(annotated);
    }

    public com.fasterxml.jackson.databind.PropertyName findNameForDeserialization(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.PropertyName propertyName = annotationIntrospector.findNameForDeserialization(annotated);
        if (propertyName != null) {
            com.fasterxml.jackson.databind.PropertyName propertyName2 = com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
            if (propertyName != propertyName2) {
                return propertyName;
            }
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            com.fasterxml.jackson.databind.PropertyName propertyName3 = annotationIntrospector2.findNameForDeserialization(annotated);
            if (propertyName3 == null) {
                return propertyName;
            }
            return propertyName3;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        com.fasterxml.jackson.databind.PropertyName propertyName4 = annotationIntrospector3.findNameForDeserialization(annotated);
        return propertyName4;
    }

    public com.fasterxml.jackson.databind.PropertyName findNameForSerialization(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.PropertyName propertyName = annotationIntrospector.findNameForSerialization(annotated);
        if (propertyName != null) {
            com.fasterxml.jackson.databind.PropertyName propertyName2 = com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
            if (propertyName != propertyName2) {
                return propertyName;
            }
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            com.fasterxml.jackson.databind.PropertyName propertyName3 = annotationIntrospector2.findNameForSerialization(annotated);
            if (propertyName3 == null) {
                return propertyName;
            }
            return propertyName3;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        com.fasterxml.jackson.databind.PropertyName propertyName4 = annotationIntrospector3.findNameForSerialization(annotated);
        return propertyName4;
    }

    public Object findNamingStrategy(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findNamingStrategy(annotatedClass);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findNamingStrategy(annotatedClass);
    }

    public Object findNullSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findNullSerializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonSerializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findNullSerializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo findObjectIdInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo = annotationIntrospector.findObjectIdInfo(annotated);
        if (objectIdInfo != null) {
            return objectIdInfo;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findObjectIdInfo(annotated);
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo findObjectReferenceInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo2 = annotationIntrospector.findObjectReferenceInfo(annotated, objectIdInfo);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findObjectReferenceInfo(annotated, objectIdInfo2);
    }

    public Class findPOJOBuilder(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findPOJOBuilder(annotatedClass);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPOJOBuilder(annotatedClass);
    }

    public com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value findPOJOBuilderConfig(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value value = annotationIntrospector.findPOJOBuilderConfig(annotatedClass);
        if (value != null) {
            return value;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPOJOBuilderConfig(annotatedClass);
    }

    public String[] findPropertiesToIgnore(com.fasterxml.jackson.databind.introspect.Annotated annotated, boolean flag) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String[] array = annotationIntrospector.findPropertiesToIgnore(annotated, flag);
        if (array != null) {
            return array;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertiesToIgnore(annotated, flag);
    }

    public com.fasterxml.jackson.annotation.JsonProperty$Access findPropertyAccess(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.annotation.JsonProperty$Access access = annotationIntrospector.findPropertyAccess(annotated);
        if (access == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            com.fasterxml.jackson.annotation.JsonProperty$Access access2 = annotationIntrospector2.findPropertyAccess(annotated);
            if (access2 == null) {
                return com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO;
            }
            return access2;
        }
        com.fasterxml.jackson.annotation.JsonProperty$Access access3 = com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO;
        if (access == access3) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
            com.fasterxml.jackson.annotation.JsonProperty$Access access4 = annotationIntrospector3.findPropertyAccess(annotated);
            if (access4 == null) {
                return com.fasterxml.jackson.annotation.JsonProperty$Access.AUTO;
            }
            return access4;
        }
        return access;
    }

    public java.util.List findPropertyAliases(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        java.util.List list = annotationIntrospector.findPropertyAliases(annotated);
        if (list != null) {
            return list;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertyAliases(annotated);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findPropertyContentTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = annotationIntrospector.findPropertyContentTypeResolver(mapperConfig, annotatedMember, javaType);
        if (typeResolverBuilder != null) {
            return typeResolverBuilder;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertyContentTypeResolver(mapperConfig, annotatedMember, javaType);
    }

    public String findPropertyDefaultValue(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findPropertyDefaultValue(annotated);
        if (text == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            return annotationIntrospector2.findPropertyDefaultValue(annotated);
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        return annotationIntrospector3.findPropertyDefaultValue(annotated);
    }

    public String findPropertyDescription(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findPropertyDescription(annotated);
        if (text != null) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertyDescription(annotated);
    }

    public com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value findPropertyIgnoralByName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value = annotationIntrospector.findPropertyIgnoralByName(mapperConfig, annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value2 = annotationIntrospector2.findPropertyIgnoralByName(mapperConfig, annotated);
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value findPropertyIgnorals(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value = annotationIntrospector.findPropertyIgnorals(annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value2 = annotationIntrospector2.findPropertyIgnorals(annotated);
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonInclude$Value value = annotationIntrospector.findPropertyInclusion(annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        com.fasterxml.jackson.annotation.JsonInclude$Value value2 = annotationIntrospector2.findPropertyInclusion(annotated);
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public com.fasterxml.jackson.annotation.JsonIncludeProperties$Value findPropertyInclusionByName(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonIncludeProperties$Value value = annotationIntrospector.findPropertyInclusionByName(mapperConfig, annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        com.fasterxml.jackson.annotation.JsonIncludeProperties$Value value2 = annotationIntrospector2.findPropertyInclusionByName(mapperConfig, annotated);
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public Integer findPropertyIndex(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Integer integer = annotationIntrospector.findPropertyIndex(annotated);
        if (integer != null) {
            return integer;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertyIndex(annotated);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findPropertyTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = annotationIntrospector.findPropertyTypeResolver(mapperConfig, annotatedMember, javaType);
        if (typeResolverBuilder != null) {
            return typeResolverBuilder;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findPropertyTypeResolver(mapperConfig, annotatedMember, javaType);
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty findReferenceType(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty referenceProperty = annotationIntrospector.findReferenceType(annotatedMember);
        if (referenceProperty != null) {
            return referenceProperty;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findReferenceType(annotatedMember);
    }

    public com.fasterxml.jackson.databind.PropertyName findRenameByField(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField, com.fasterxml.jackson.databind.PropertyName propertyName) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.databind.PropertyName propertyName2 = annotationIntrospector.findRenameByField(mapperConfig, annotatedField, propertyName);
        if (propertyName2 != null) {
            return propertyName2;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findRenameByField(mapperConfig, annotatedField, propertyName);
    }

    public com.fasterxml.jackson.databind.PropertyName findRootName(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.PropertyName propertyName = annotationIntrospector.findRootName(annotatedClass);
        if (propertyName != null) {
            boolean flag = propertyName.hasSimpleName();
            if (!flag) {
                com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
                com.fasterxml.jackson.databind.PropertyName propertyName2 = annotationIntrospector2.findRootName(annotatedClass);
                if (propertyName2 != null) {
                    return propertyName2;
                }
                return propertyName;
            }
            return propertyName;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        return annotationIntrospector3.findRootName(annotatedClass);
    }

    public Object findSerializationContentConverter(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findSerializationContentConverter(annotatedMember);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationContentConverter(annotatedMember);
    }

    public Class findSerializationContentType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findSerializationContentType(annotated, javaType);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationContentType(annotated, javaType);
    }

    public Object findSerializationConverter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findSerializationConverter(annotated);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationConverter(annotated);
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Include findSerializationInclusion(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.annotation.JsonInclude$Include include) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonInclude$Include include2 = annotationIntrospector.findSerializationInclusion(annotated, include);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findSerializationInclusion(annotated, include2);
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Include findSerializationInclusionForContent(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.annotation.JsonInclude$Include include) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonInclude$Include include2 = annotationIntrospector.findSerializationInclusionForContent(annotated, include);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.findSerializationInclusionForContent(annotated, include2);
    }

    public Class findSerializationKeyType(com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findSerializationKeyType(annotated, javaType);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationKeyType(annotated, javaType);
    }

    public String[] findSerializationPropertyOrder(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String[] array = annotationIntrospector.findSerializationPropertyOrder(annotatedClass);
        if (array != null) {
            return array;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationPropertyOrder(annotatedClass);
    }

    public Boolean findSerializationSortAlphabetically(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.findSerializationSortAlphabetically(annotated);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationSortAlphabetically(annotated);
    }

    public Class findSerializationType(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class type = annotationIntrospector.findSerializationType(annotated);
        if (type != null) {
            return type;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationType(annotated);
    }

    public com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing findSerializationTyping(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing typing = annotationIntrospector.findSerializationTyping(annotated);
        if (typing != null) {
            return typing;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findSerializationTyping(annotated);
    }

    public Object findSerializer(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findSerializer(annotated);
        Class type = com.fasterxml.jackson.databind.JsonSerializer$None.class;
        boolean flag = this._isExplicitClassOrOb(object, type);
        if (!flag) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            Object object2 = annotationIntrospector2.findSerializer(annotated);
            return this._explicitClassOrOb(object2, type);
        }
        return object;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value findSetterInfo(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.annotation.JsonSetter$Value value = annotationIntrospector.findSetterInfo(annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        com.fasterxml.jackson.annotation.JsonSetter$Value value2 = annotationIntrospector2.findSetterInfo(annotated);
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public java.util.List findSubtypes(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        java.util.List list = annotationIntrospector.findSubtypes(annotated);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        java.util.List list2 = annotationIntrospector2.findSubtypes(annotated);
        if (list == null) {
            return list2;
        }
        boolean flag = list.isEmpty();
        if (!flag) {
            if (list2 == null) {
                return list;
            }
            boolean flag2 = list2.isEmpty();
            if (!flag2) {
                int value = list.size();
                int value2 = list2.size();
                int value3 = (value + value2);
                java.util.ArrayList arrayList = new java.util.ArrayList(value3);
                arrayList.addAll((java.util.Collection) list);
                arrayList.addAll((java.util.Collection) list2);
                return arrayList;
            }
            return list;
        }
        return list2;
    }

    public String findTypeName(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        String text = annotationIntrospector.findTypeName(annotatedClass);
        if (text == null) {
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            return annotationIntrospector2.findTypeName(annotatedClass);
        }
        boolean flag = text.isEmpty();
        if (!flag) {
            return text;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        return annotationIntrospector3.findTypeName(annotatedClass);
    }

    public com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder findTypeResolver(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder typeResolverBuilder = annotationIntrospector.findTypeResolver(mapperConfig, annotatedClass, javaType);
        if (typeResolverBuilder != null) {
            return typeResolverBuilder;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findTypeResolver(mapperConfig, annotatedClass, javaType);
    }

    public com.fasterxml.jackson.databind.util.NameTransformer findUnwrappingNameTransformer(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.util.NameTransformer nameTransformer = annotationIntrospector.findUnwrappingNameTransformer(annotatedMember);
        if (nameTransformer != null) {
            return nameTransformer;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findUnwrappingNameTransformer(annotatedMember);
    }

    public Object findValueInstantiator(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Object object = annotationIntrospector.findValueInstantiator(annotatedClass);
        if (object != null) {
            return object;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findValueInstantiator(annotatedClass);
    }

    public Class[] findViews(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Class[] array = annotationIntrospector.findViews(annotated);
        if (array != null) {
            return array;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.findViews(annotated);
    }

    public com.fasterxml.jackson.databind.PropertyName findWrapperName(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.PropertyName propertyName = annotationIntrospector.findWrapperName(annotated);
        if (propertyName != null) {
            com.fasterxml.jackson.databind.PropertyName propertyName2 = com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
            if (propertyName != propertyName2) {
                return propertyName;
            }
            com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
            com.fasterxml.jackson.databind.PropertyName propertyName3 = annotationIntrospector2.findWrapperName(annotated);
            if (propertyName3 == null) {
                return propertyName;
            }
            return propertyName3;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector3 = this._secondary;
        com.fasterxml.jackson.databind.PropertyName propertyName4 = annotationIntrospector3.findWrapperName(annotated);
        return propertyName4;
    }

    public Boolean hasAnyGetter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.hasAnyGetter(annotated);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.hasAnyGetter(annotated);
    }

    public boolean hasAnyGetterAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.hasAnyGetterAnnotation(annotatedMethod);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.hasAnyGetterAnnotation(annotatedMethod);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Boolean hasAnySetter(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.hasAnySetter(annotated);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.hasAnySetter(annotated);
    }

    public boolean hasAnySetterAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.hasAnySetterAnnotation(annotatedMethod);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.hasAnySetterAnnotation(annotatedMethod);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Boolean hasAsValue(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.hasAsValue(annotated);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.hasAsValue(annotated);
    }

    public boolean hasAsValueAnnotation(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.hasAsValueAnnotation(annotatedMethod);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.hasAsValueAnnotation(annotatedMethod);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean hasCreatorAnnotation(com.fasterxml.jackson.databind.introspect.Annotated annotated) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.hasCreatorAnnotation(annotated);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.hasCreatorAnnotation(annotated);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean hasIgnoreMarker(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.hasIgnoreMarker(annotatedMember);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.hasIgnoreMarker(annotatedMember);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Boolean hasRequiredMarker(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.hasRequiredMarker(annotatedMember);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.hasRequiredMarker(annotatedMember);
    }

    public boolean isAnnotationBundle(java.lang.annotation.Annotation annotation) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        boolean flag = annotationIntrospector.isAnnotationBundle(annotation);
        if (flag) {
            return true;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        boolean flag2 = annotationIntrospector2.isAnnotationBundle(annotation);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Boolean isIgnorableType(com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.isIgnorableType(annotatedClass);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.isIgnorableType(annotatedClass);
    }

    public Boolean isTypeId(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        Boolean item = annotationIntrospector.isTypeId(annotatedMember);
        if (item != null) {
            return item;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.isTypeId(annotatedMember);
    }

    public com.fasterxml.jackson.databind.JavaType refineDeserializationType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.databind.JavaType javaType2 = annotationIntrospector.refineDeserializationType(mapperConfig, annotated, javaType);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.refineDeserializationType(mapperConfig, annotated, javaType2);
    }

    public com.fasterxml.jackson.databind.JavaType refineSerializationType(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.Annotated annotated, com.fasterxml.jackson.databind.JavaType javaType) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._secondary;
        com.fasterxml.jackson.databind.JavaType javaType2 = annotationIntrospector.refineSerializationType(mapperConfig, annotated, javaType);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._primary;
        return annotationIntrospector2.refineSerializationType(mapperConfig, annotated, javaType2);
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod resolveSetterConflict(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod, com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod2) {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod3 = annotationIntrospector.resolveSetterConflict(mapperConfig, annotatedMethod, annotatedMethod2);
        if (annotatedMethod3 != null) {
            return annotatedMethod3;
        }
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = this._secondary;
        return annotationIntrospector2.resolveSetterConflict(mapperConfig, annotatedMethod, annotatedMethod2);
    }

    public com.fasterxml.jackson.core.Version version() {
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = this._primary;
        return annotationIntrospector.version();
    }
}
