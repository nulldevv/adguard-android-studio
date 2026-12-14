package com.fasterxml.jackson.databind.ser.impl;

/** SimpleBeanPropertyFilter.java */
public class SimpleBeanPropertyFilter implements com.fasterxml.jackson.databind.ser.BeanPropertyFilter, com.fasterxml.jackson.databind.ser.PropertyFilter {
    public SimpleBeanPropertyFilter() {}

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter filterOutAllExcept(java.util.Set set) {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter filterExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter(set);
        return filterExceptFilter;
    }

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter filterOutAllExcept(String[] array) {
        int length = array.length;
        java.util.HashSet hashSet = new java.util.HashSet(length);
        java.util.Collections.addAll((java.util.Collection) hashSet, (Object[]) array);
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter filterExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter((java.util.Set) hashSet);
        return filterExceptFilter;
    }

    public static com.fasterxml.jackson.databind.ser.PropertyFilter from(com.fasterxml.jackson.databind.ser.BeanPropertyFilter beanPropertyFilter) {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$1 item = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$1(beanPropertyFilter);
        return item;
    }

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter serializeAll() {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter serializeExceptFilter = com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter.INCLUDE_ALL;
        return serializeExceptFilter;
    }

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter serializeAll(java.util.Set set) {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter filterExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$FilterExceptFilter(set);
        return filterExceptFilter;
    }

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter serializeAllExcept(java.util.Set set) {
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter serializeExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter(set);
        return serializeExceptFilter;
    }

    public static com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter serializeAllExcept(String[] array) {
        int length = array.length;
        java.util.HashSet hashSet = new java.util.HashSet(length);
        java.util.Collections.addAll((java.util.Collection) hashSet, (Object[]) array);
        com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter serializeExceptFilter = new com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter$SerializeExceptFilter((java.util.Set) hashSet);
        return serializeExceptFilter;
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.include(beanPropertyWriter);
        if (!flag) {
            return;
        }
        beanPropertyWriter.depositSchemaProperty(jsonObjectFormatVisitor, serializerProvider);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter, com.fasterxml.jackson.databind.node.ObjectNode objectNode, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.include(beanPropertyWriter);
        if (!flag) {
            return;
        }
        beanPropertyWriter.depositSchemaProperty(objectNode, serializerProvider);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.include(propertyWriter);
        if (!flag) {
            return;
        }
        propertyWriter.depositSchemaProperty(jsonObjectFormatVisitor, serializerProvider);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter, com.fasterxml.jackson.databind.node.ObjectNode objectNode, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        boolean flag = this.include(propertyWriter);
        if (!flag) {
            return;
        }
        propertyWriter.depositSchemaProperty(objectNode, serializerProvider);
    }

    public boolean include(com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter) {
        return true;
    }

    public boolean include(com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        return true;
    }

    public boolean includeElement(Object object) {
        return true;
    }

    public void serializeAsElement(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        boolean flag = this.includeElement(object);
        if (!flag) {
            return;
        }
        propertyWriter.serializeAsElement(object, jsonGenerator, serializerProvider);
    }

    public void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.BeanPropertyWriter beanPropertyWriter) {
        boolean flag = this.include(beanPropertyWriter);
        if (!flag) {
            boolean flag2 = jsonGenerator.canOmitFields();
            if (flag2) {
                return;
            }
            beanPropertyWriter.serializeAsOmittedField(object, jsonGenerator, serializerProvider);
            return;
        }
        beanPropertyWriter.serializeAsField(object, jsonGenerator, serializerProvider);
    }

    public void serializeAsField(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider, com.fasterxml.jackson.databind.ser.PropertyWriter propertyWriter) {
        boolean flag = this.include(propertyWriter);
        if (!flag) {
            boolean flag2 = jsonGenerator.canOmitFields();
            if (flag2) {
                return;
            }
            propertyWriter.serializeAsOmittedField(object, jsonGenerator, serializerProvider);
            return;
        }
        propertyWriter.serializeAsField(object, jsonGenerator, serializerProvider);
    }
}
