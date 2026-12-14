package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$3 implements com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember {
    final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder this$0;

    public POJOPropertyBuilder$3(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder) {
        this.this$0 = pOJOPropertyBuilder;
    }

    public Boolean withMemberTyped(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = pOJOPropertyBuilder._annotationIntrospector;
        return annotationIntrospector.isTypeId(annotatedMember);
    }

    public Object withMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        Boolean item = this.withMemberTyped(annotatedMember);
        return item;
    }
}
