package com.fasterxml.jackson.databind.jdk14;

/** JDK14Util.java */
public class JDK14Util {
    public JDK14Util() {}

    public static com.fasterxml.jackson.databind.introspect.AnnotatedConstructor findRecordConstructor(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanDescription beanDescription, java.util.List list) {
        com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator creatorLocator = new com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator(deserializationContext, beanDescription);
        return creatorLocator.locate(list);
    }

    public static String[] getRecordFieldNames(Class type) {
        com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor recordAccessor = com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.instance();
        return recordAccessor.getRecordFieldNames(type);
    }
}
