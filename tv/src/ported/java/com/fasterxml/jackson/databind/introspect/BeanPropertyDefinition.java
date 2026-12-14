package com.fasterxml.jackson.databind.introspect;

/** BeanPropertyDefinition.java */
public abstract class BeanPropertyDefinition implements com.fasterxml.jackson.databind.util.Named {
    protected static final com.fasterxml.jackson.annotation.JsonInclude$Value EMPTY_INCLUDE;

    static {
        com.fasterxml.jackson.annotation.JsonInclude$Value value = com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
        EMPTY_INCLUDE = value;
    }

    public BeanPropertyDefinition() {}

    public boolean couldDeserialize() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this.getMutator();
        if (annotatedMember == null) {
            return false;
        }
        return true;
    }

    public boolean couldSerialize() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this.getAccessor();
        if (annotatedMember == null) {
            return false;
        }
        return true;
    }

    public abstract com.fasterxml.jackson.annotation.JsonInclude$Value findInclusion();

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo findObjectIdInfo() {
        return null;
    }

    public String findReferenceName() {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty referenceProperty = this.findReferenceType();
        if (referenceProperty != null) {
            return referenceProperty.getName();
        }
        return null;
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty findReferenceType() {
        return null;
    }

    public Class[] findViews() {
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getAccessor() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod = this.getGetter();
        if (annotatedMethod != null) {
            return annotatedMethod;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField = this.getField();
        return annotatedField;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedParameter getConstructorParameter();

    public java.util.Iterator getConstructorParameters() {
        return com.fasterxml.jackson.databind.util.ClassUtil.emptyIterator();
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedField getField();

    public abstract com.fasterxml.jackson.databind.PropertyName getFullName();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMethod getGetter();

    public abstract String getInternalName();

    public abstract com.fasterxml.jackson.databind.PropertyMetadata getMetadata();

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getMutator() {
        com.fasterxml.jackson.databind.introspect.AnnotatedParameter annotatedParameter = this.getConstructorParameter();
        if (annotatedParameter != null) {
            return annotatedParameter;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod = this.getSetter();
        if (annotatedMethod != null) {
            return annotatedMethod;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField = this.getField();
        return annotatedField;
    }

    public abstract String getName();

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getNonConstructorMutator() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod = this.getSetter();
        if (annotatedMethod != null) {
            return annotatedMethod;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField = this.getField();
        return annotatedField;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMember getPrimaryMember();

    public abstract com.fasterxml.jackson.databind.JavaType getPrimaryType();

    public abstract Class getRawPrimaryType();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMethod getSetter();

    public abstract com.fasterxml.jackson.databind.PropertyName getWrapperName();

    public abstract boolean hasConstructorParameter();

    public abstract boolean hasField();

    public abstract boolean hasGetter();

    public boolean hasName(com.fasterxml.jackson.databind.PropertyName propertyName) {
        com.fasterxml.jackson.databind.PropertyName propertyName2 = this.getFullName();
        return propertyName2.equals((Object) propertyName);
    }

    public abstract boolean hasSetter();

    public abstract boolean isExplicitlyIncluded();

    public boolean isExplicitlyNamed() {
        return this.isExplicitlyIncluded();
    }

    public boolean isRequired() {
        com.fasterxml.jackson.databind.PropertyMetadata propertyMetadata = this.getMetadata();
        return propertyMetadata.isRequired();
    }

    public boolean isTypeId() {
        return false;
    }

    public abstract com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition withName(com.fasterxml.jackson.databind.PropertyName propertyName);

    public abstract com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition withSimpleName(String text);
}
