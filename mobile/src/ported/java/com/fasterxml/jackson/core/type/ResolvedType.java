package com.fasterxml.jackson.core.type;

/** ResolvedType.java */
public abstract class ResolvedType {
    public ResolvedType() {}

    public abstract com.fasterxml.jackson.core.type.ResolvedType containedType(int value);

    public abstract int containedTypeCount();

    public abstract String containedTypeName(int value);

    public abstract com.fasterxml.jackson.core.type.ResolvedType getContentType();

    public abstract com.fasterxml.jackson.core.type.ResolvedType getKeyType();

    public Class getParameterSource() {
        return null;
    }

    public abstract Class getRawClass();

    public abstract com.fasterxml.jackson.core.type.ResolvedType getReferencedType();

    public abstract boolean hasGenericTypes();

    public abstract boolean hasRawClass(Class type);

    public abstract boolean isAbstract();

    public abstract boolean isArrayType();

    public abstract boolean isCollectionLikeType();

    public abstract boolean isConcrete();

    public abstract boolean isContainerType();

    public abstract boolean isEnumType();

    public abstract boolean isFinal();

    public abstract boolean isInterface();

    public abstract boolean isMapLikeType();

    public abstract boolean isPrimitive();

    public boolean isReferenceType() {
        com.fasterxml.jackson.core.type.ResolvedType resolvedType = this.getReferencedType();
        if (resolvedType == null) {
            return false;
        }
        return true;
    }

    public abstract boolean isThrowable();

    public abstract String toCanonical();
}
