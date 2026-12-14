package com.fasterxml.jackson.databind.ser;

/** FilterProvider.java */
public abstract class FilterProvider {
    public FilterProvider() {}

    public abstract com.fasterxml.jackson.databind.ser.BeanPropertyFilter findFilter(Object object);

    public com.fasterxml.jackson.databind.ser.PropertyFilter findPropertyFilter(Object object, Object object2) {
        com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter = this.findFilter(object);
        if (beanPropertyFilter != null) {
            return com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter.from(beanPropertyFilter);
        }
        return null;
    }
}
