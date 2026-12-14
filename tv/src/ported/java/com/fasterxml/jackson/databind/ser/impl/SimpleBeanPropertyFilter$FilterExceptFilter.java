package com.fasterxml.jackson.databind.ser.impl;

/** SimpleBeanPropertyFilter.java */
public class SimpleBeanPropertyFilter$FilterExceptFilter extends com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final java.util.Set _propertiesToInclude;

    public SimpleBeanPropertyFilter$FilterExceptFilter(java.util.Set set) {
        super();
        this._propertiesToInclude = set;
    }

    public boolean include(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter) {
        java.util.Set set = this._propertiesToInclude;
        String text = beanPropertyWriter.getName();
        return set.contains((Object) text);
    }

    public boolean include(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        java.util.Set set = this._propertiesToInclude;
        String text = propertyWriter.getName();
        return set.contains((Object) text);
    }
}
