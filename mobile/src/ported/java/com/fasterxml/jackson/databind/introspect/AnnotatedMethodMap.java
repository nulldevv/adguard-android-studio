package com.fasterxml.jackson.databind.introspect;

/** AnnotatedMethodMap.java */
public final class AnnotatedMethodMap implements Iterable {
    protected java.util.Map _methods;

    public AnnotatedMethodMap() {}

    public AnnotatedMethodMap(java.util.Map map) {
        this._methods = map;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod find(String text, Class[] array) {
        java.util.Map map = this._methods;
        if (map != null) {
            com.fasterxml.jackson.databind.introspect.MemberKey memberKey = new com.fasterxml.jackson.databind.introspect.MemberKey(text, array);
            Object object = map.get((Object) memberKey);
            return (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) object;
        }
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod find(java.lang.reflect.Method method) {
        java.util.Map map = this._methods;
        if (map != null) {
            com.fasterxml.jackson.databind.introspect.MemberKey memberKey = new com.fasterxml.jackson.databind.introspect.MemberKey(method);
            Object object = map.get((Object) memberKey);
            return (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) object;
        }
        return null;
    }

    public java.util.Iterator iterator() {
        java.util.Map map = this._methods;
        if (map != null) {
            java.util.Collection collection = map.values();
            return collection.iterator();
        }
        return java.util.Collections.emptyIterator();
    }

    public int size() {
        java.util.Map map = this._methods;
        if (map != null) {
            return map.size();
        }
        return 0;
    }
}
