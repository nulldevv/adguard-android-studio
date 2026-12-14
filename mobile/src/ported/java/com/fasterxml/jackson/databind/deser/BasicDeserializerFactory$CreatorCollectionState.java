package com.fasterxml.jackson.databind.deser;

/** BasicDeserializerFactory.java */
public class BasicDeserializerFactory$CreatorCollectionState {
    private int _explicitConstructorCount;
    private int _explicitFactoryCount;
    private java.util.List _implicitConstructorCandidates;
    private java.util.List _implicitFactoryCandidates;
    public final com.fasterxml.jackson.databind.BeanDescription beanDesc;
    public final com.fasterxml.jackson.databind.DeserializationContext context;
    public final java.util.Map creatorParams;
    public final com.fasterxml.jackson.databind.deser.impl.CreatorCollector creators;
    public final com.fasterxml.jackson.databind.introspect.VisibilityChecker vchecker;

    public BasicDeserializerFactory$CreatorCollectionState(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanDescription beanDescription, com.fasterxml.jackson.databind.introspect.VisibilityChecker visibilityChecker, com.fasterxml.jackson.databind.deser.impl.CreatorCollector creatorCollector, java.util.Map map) {
        this.context = deserializationContext;
        this.beanDesc = beanDescription;
        this.vchecker = visibilityChecker;
        this.creators = creatorCollector;
        this.creatorParams = map;
    }

    public void addImplicitConstructorCandidate(com.fasterxml.jackson.databind.deser.impl.CreatorCandidate creatorCandidate) {
        java.util.List list = this._implicitConstructorCandidates;
        if (list != null) {
            java.util.List list2 = this._implicitConstructorCandidates;
            list2.add((Object) creatorCandidate);
            return;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        this._implicitConstructorCandidates = linkedList;
        java.util.List list3 = this._implicitConstructorCandidates;
        list3.add((Object) creatorCandidate);
    }

    public void addImplicitFactoryCandidate(com.fasterxml.jackson.databind.deser.impl.CreatorCandidate creatorCandidate) {
        java.util.List list = this._implicitFactoryCandidates;
        if (list != null) {
            java.util.List list2 = this._implicitFactoryCandidates;
            list2.add((Object) creatorCandidate);
            return;
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        this._implicitFactoryCandidates = linkedList;
        java.util.List list3 = this._implicitFactoryCandidates;
        list3.add((Object) creatorCandidate);
    }

    public com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector() {
        com.fasterxml.jackson.databind.DeserializationContext deserializationContext = this.context;
        return deserializationContext.getAnnotationIntrospector();
    }

    public boolean hasExplicitConstructors() {
        int value = this._explicitConstructorCount;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasExplicitFactories() {
        int value = this._explicitFactoryCount;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasImplicitConstructorCandidates() {
        java.util.List list = this._implicitConstructorCandidates;
        if (list == null) {
            return false;
        }
        return true;
    }

    public boolean hasImplicitFactoryCandidates() {
        java.util.List list = this._implicitFactoryCandidates;
        if (list == null) {
            return false;
        }
        return true;
    }

    public java.util.List implicitConstructorCandidates() {
        return this._implicitConstructorCandidates;
    }

    public java.util.List implicitFactoryCandidates() {
        return this._implicitFactoryCandidates;
    }

    public void increaseExplicitConstructorCount() {
        int value = this._explicitConstructorCount;
        int value2 = (value + 1);
        this._explicitConstructorCount = value2;
    }

    public void increaseExplicitFactoryCount() {
        int value = this._explicitFactoryCount;
        int value2 = (value + 1);
        this._explicitFactoryCount = value2;
    }
}
