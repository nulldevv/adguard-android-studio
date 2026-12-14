package com.fasterxml.jackson.databind.ser.impl;

/** SimpleBeanPropertyFilter.java */
public class SimpleBeanPropertyFilter$SerializeExceptFilter extends com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter implements java.io.Serializable {
    static final com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter INCLUDE_ALL;
    private static final long serialVersionUID = 1L;
    protected final java.util.Set _propertiesToExclude;

    static {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter serializeExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter();
        INCLUDE_ALL = serializeExceptFilter;
    }

    public SimpleBeanPropertyFilter$SerializeExceptFilter() {
        super();
        java.util.Set set = java.util.Collections.emptySet();
        this._propertiesToExclude = set;
    }

    public SimpleBeanPropertyFilter$SerializeExceptFilter(java.util.Set set) {
        super();
        this._propertiesToExclude = set;
    }

    public boolean include(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter) {
        java.util.Set set = this._propertiesToExclude;
        String text = beanPropertyWriter.getName();
        boolean flag = set.contains((Object) text);
        return (flag ^ true);
    }

    public boolean include(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        java.util.Set set = this._propertiesToExclude;
        String text = propertyWriter.getName();
        boolean flag = set.contains((Object) text);
        return (flag ^ true);
    }
}
