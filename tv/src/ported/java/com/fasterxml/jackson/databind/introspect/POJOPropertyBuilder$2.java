package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$2 implements com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember {
    final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder this$0;

    public POJOPropertyBuilder$2(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder) {
        this.this$0 = pOJOPropertyBuilder;
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty withMemberTyped(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = pOJOPropertyBuilder._annotationIntrospector;
        return annotationIntrospector.findReferenceType(annotatedMember);
    }

    public Object withMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty referenceProperty = this.withMemberTyped(annotatedMember);
        return referenceProperty;
    }
}
