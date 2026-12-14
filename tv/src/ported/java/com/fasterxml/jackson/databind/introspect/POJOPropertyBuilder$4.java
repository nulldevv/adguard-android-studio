package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
class POJOPropertyBuilder$4 implements com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$WithMember {
    final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder this$0;

    public POJOPropertyBuilder$4(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder) {
        this.this$0 = pOJOPropertyBuilder;
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo withMemberTyped(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = pOJOPropertyBuilder._annotationIntrospector;
        com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo = annotationIntrospector.findObjectIdInfo((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
        if (objectIdInfo == null) {
            return objectIdInfo;
        }
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder pOJOPropertyBuilder2 = this.this$0;
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector2 = pOJOPropertyBuilder2._annotationIntrospector;
        return annotationIntrospector2.findObjectReferenceInfo((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember, objectIdInfo);
    }

    public Object withMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo = this.withMemberTyped(annotatedMember);
        return objectIdInfo;
    }
}
