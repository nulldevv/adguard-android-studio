package com.fasterxml.jackson.databind.ser.impl;

/** FilteredBeanPropertyWriter.java */
public abstract class FilteredBeanPropertyWriter {
    public FilteredBeanPropertyWriter() {}

    public static com.fasterxml.jackson.databind.ser.BeanPropertyWriter constructViewBased(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, Class[] array) {
        int length = array.length;
        if (length != 1) {
            com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView multiView = new com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$MultiView(beanPropertyWriter, array);
            return multiView;
        }
        Class type = array[0];
        com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$SingleView singleView = new com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter$SingleView(beanPropertyWriter, type);
        return singleView;
    }
}
