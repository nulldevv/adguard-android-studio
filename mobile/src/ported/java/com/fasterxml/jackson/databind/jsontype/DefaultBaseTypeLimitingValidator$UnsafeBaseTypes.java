package com.fasterxml.jackson.databind.jsontype;

/** DefaultBaseTypeLimitingValidator.java */
final class DefaultBaseTypeLimitingValidator$UnsafeBaseTypes {
    public static final com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator$UnsafeBaseTypes instance;
    private final java.util.Set UNSAFE;

    static {
        com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator$UnsafeBaseTypes unsafeBaseTypes = new com.fasterxml.jackson.databind.jsontype.DefaultBaseTypeLimitingValidator$UnsafeBaseTypes();
        instance = unsafeBaseTypes;
    }

    private DefaultBaseTypeLimitingValidator$UnsafeBaseTypes() {
        java.util.HashSet hashSet = new java.util.HashSet();
        this.UNSAFE = hashSet;
        Class type = Object.class;
        String text = type.getName();
        ((java.util.Set) hashSet).add((Object) text);
        Class type2 = java.io.Closeable.class;
        String text2 = type2.getName();
        ((java.util.Set) hashSet).add((Object) text2);
        Class type3 = java.io.Serializable.class;
        String text3 = type3.getName();
        ((java.util.Set) hashSet).add((Object) text3);
        Class type4 = AutoCloseable.class;
        String text4 = type4.getName();
        ((java.util.Set) hashSet).add((Object) text4);
        Class type5 = Cloneable.class;
        String text5 = type5.getName();
        ((java.util.Set) hashSet).add((Object) text5);
        ((java.util.Set) hashSet).add((Object) "java.util.logging.Handler");
        ((java.util.Set) hashSet).add((Object) "javax.naming.Referenceable");
        ((java.util.Set) hashSet).add((Object) "javax.sql.DataSource");
    }

    public boolean isUnsafeBaseType(Class type) {
        java.util.Set set = this.UNSAFE;
        String text = type.getName();
        return set.contains((Object) text);
    }
}
