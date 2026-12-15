package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.Deserializers$Base;
import com.fasterxml.jackson.databind.ext.CoreXMLDeserializers$Std;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.Duration;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

public class CoreXMLDeserializers extends Deserializers$Base {
    protected static final int TYPE_DURATION = 1;
    protected static final int TYPE_G_CALENDAR = 2;
    protected static final int TYPE_QNAME = 3;
    static final DatatypeFactory _dataTypeFactory;

    static {
        try {
            _dataTypeFactory = DatatypeFactory.newInstance();
        } catch (DatatypeConfigurationException datatypeConfigurationException) {
            throw new RuntimeException(datatypeConfigurationException);
        }
    }

    public JsonDeserializer findBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, BeanDescription beanDescription) {
        Class rawClass = javaType.getRawClass();
        if (rawClass == QName.class) {
            return new CoreXMLDeserializers$Std(rawClass, 3);
        } else if (rawClass == XMLGregorianCalendar.class) {
            return new CoreXMLDeserializers$Std(rawClass, 2);
        } else {
            return rawClass == Duration.class ? new CoreXMLDeserializers$Std(rawClass, 1) : null;
        }
    }

    public boolean hasDeserializerFor(DeserializationConfig deserializationConfig, Class type) {
        boolean flag;
        if (type != QName.class && type != XMLGregorianCalendar.class && type != Duration.class) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}
