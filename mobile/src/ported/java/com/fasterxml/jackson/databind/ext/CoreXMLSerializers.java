package com.fasterxml.jackson.databind.ext;

/** CoreXMLSerializers.java */
public class CoreXMLSerializers extends com.fasterxml.jackson.databind.ser.Serializers$Base {
    public CoreXMLSerializers() {
        super();
    }

    public com.fasterxml.jackson.databind.JsonSerializer findSerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        Class type = javaType.getRawClass();
        Class type2 = javax.xml.datatype.Duration.class;
        boolean flag = type2.isAssignableFrom(type);
        if (flag) {
            com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
            return toStringSerializer;
        }
        Class type3 = javax.xml.namespace.QName.class;
        boolean flag2 = type3.isAssignableFrom(type);
        if (!flag2) {
            Class type4 = javax.xml.datatype.XMLGregorianCalendar.class;
            boolean flag3 = type4.isAssignableFrom(type);
            if (!flag3) {
                return null;
            }
            com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer xMLGregorianCalendarSerializer = com.fasterxml.jackson.databind.ext.CoreXMLSerializers$XMLGregorianCalendarSerializer.instance;
            return xMLGregorianCalendarSerializer;
        }
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer2 = com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
        return toStringSerializer2;
    }
}
