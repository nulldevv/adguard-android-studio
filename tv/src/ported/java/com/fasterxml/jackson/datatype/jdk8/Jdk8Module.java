package com.fasterxml.jackson.datatype.jdk8;

/** Jdk8Module.java */
public class Jdk8Module extends com.fasterxml.jackson.databind.Module {
    protected boolean _cfgHandleAbsentAsNull;

    public Jdk8Module() {
        super();
        this._cfgHandleAbsentAsNull = false;
    }

    public com.fasterxml.jackson.datatype.jdk8.Jdk8Module configureAbsentsAsNulls(boolean flag) {
        this._cfgHandleAbsentAsNull = flag;
        return this;
    }

    public boolean equals(Object object) {
        if (this != object) {
            return false;
        }
        return true;
    }

    public String getModuleName() {
        return "Jdk8Module";
    }

    public int hashCode() {
        Class type = this.getClass();
        return type.hashCode();
    }

    public void setupModule(com.fasterxml.jackson.databind.Module$SetupContext setupContext) {
        com.fasterxml.jackson.datatype.jdk8.Jdk8Serializers jdk8Serializers = new com.fasterxml.jackson.datatype.jdk8.Jdk8Serializers();
        setupContext.addSerializers((com.fasterxml.jackson.databind.ser.Serializers) jdk8Serializers);
        com.fasterxml.jackson.datatype.jdk8.Jdk8Deserializers jdk8Deserializers = new com.fasterxml.jackson.datatype.jdk8.Jdk8Deserializers();
        setupContext.addDeserializers((com.fasterxml.jackson.databind.deser.Deserializers) jdk8Deserializers);
        com.fasterxml.jackson.datatype.jdk8.Jdk8TypeModifier jdk8TypeModifier = new com.fasterxml.jackson.datatype.jdk8.Jdk8TypeModifier();
        setupContext.addTypeModifier((com.fasterxml.jackson.databind.type.TypeModifier) jdk8TypeModifier);
        boolean flag = this._cfgHandleAbsentAsNull;
        if (!flag) {
            return;
        }
        com.fasterxml.jackson.datatype.jdk8.Jdk8BeanSerializerModifier jdk8BeanSerializerModifier = new com.fasterxml.jackson.datatype.jdk8.Jdk8BeanSerializerModifier();
        setupContext.addBeanSerializerModifier((com.fasterxml.jackson.databind.ser.BeanSerializerModifier) jdk8BeanSerializerModifier);
    }

    public com.fasterxml.jackson.core.Version version() {
        return com.fasterxml.jackson.datatype.jdk8.PackageVersion.VERSION;
    }
}
