package com.fasterxml.jackson.databind;

/** PropertyMetadata.java */
public final class PropertyMetadata$MergeInfo {
    public final boolean fromDefaults;
    public final com.fasterxml.jackson.databind.introspect.AnnotatedMember getter;

    public PropertyMetadata$MergeInfo(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, boolean flag) {
        this.getter = annotatedMember;
        this.fromDefaults = flag;
    }

    public static com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo createForDefaults(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return new com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo(annotatedMember, true);
    }

    public static com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo createForPropertyOverride(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return new com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo(annotatedMember, false);
    }

    public static com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo createForTypeOverride(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        return new com.fasterxml.jackson.databind.PropertyMetadata$MergeInfo(annotatedMember, false);
    }
}
