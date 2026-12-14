package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$1 implements com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember {
    final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder this$0;

    public POJOPropertyBuilder$1(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder) {
        this.this$0 = pOJOPropertyBuilder;
    }

    public Object withMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        Class[] array = this.withMemberTyped(annotatedMember);
        return array;
    }

    public Class[] withMemberTyped(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = pOJOPropertyBuilder._annotationIntrospector;
        return annotationIntrospector.findViews((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
    }
}
