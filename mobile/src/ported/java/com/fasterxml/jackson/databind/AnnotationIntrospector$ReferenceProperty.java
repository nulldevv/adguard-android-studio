package com.fasterxml.jackson.databind;

/** AnnotationIntrospector.java */
public class AnnotationIntrospector$ReferenceProperty {
    private final String _name;
    private final com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type _type;

    public AnnotationIntrospector$ReferenceProperty(com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type, String text) {
        this._type = type;
        this._name = text;
    }

    public static com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty back(String text) {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type = com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.BACK_REFERENCE;
        return new com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty(type, text);
    }

    public static com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty managed(String text) {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type = com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.MANAGED_REFERENCE;
        return new com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty(type, text);
    }

    public String getName() {
        return this._name;
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type getType() {
        return this._type;
    }

    public boolean isBackReference() {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type = this._type;
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type2 = com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.BACK_REFERENCE;
        if (type != type2) {
            return false;
        }
        return true;
    }

    public boolean isManagedReference() {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type = this._type;
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type type2 = com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty$Type.MANAGED_REFERENCE;
        if (type != type2) {
            return false;
        }
        return true;
    }
}
