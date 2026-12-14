package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$5 implements com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember {
    final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder this$0;

    public POJOPropertyBuilder$5(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder) {
        this.this$0 = pOJOPropertyBuilder;
    }

    public com.fasterxml.jackson.annotation.JsonProperty$Access withMemberTyped(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = pOJOPropertyBuilder._annotationIntrospector;
        return annotationIntrospector.findPropertyAccess((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
    }

    public Object withMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.annotation.JsonProperty$Access access = this.withMemberTyped(annotatedMember);
        return access;
    }
}
