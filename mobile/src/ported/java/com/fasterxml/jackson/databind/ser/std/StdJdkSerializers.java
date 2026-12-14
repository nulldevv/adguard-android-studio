package com.fasterxml.jackson.databind.ser.std;

/** StdJdkSerializers.java */
public class StdJdkSerializers {
    public StdJdkSerializers() {}

    public static java.util.Collection all() {
        java.util.HashMap hashMap = new java.util.HashMap();
        Class type = java.net.URL.class;
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer = new com.fasterxml.jackson.databind.ser.std.ToStringSerializer(type);
        hashMap.put((Object) type, (Object) toStringSerializer);
        Class type2 = java.net.URI.class;
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer2 = new com.fasterxml.jackson.databind.ser.std.ToStringSerializer(type2);
        hashMap.put((Object) type2, (Object) toStringSerializer2);
        Class type3 = java.util.Currency.class;
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer3 = new com.fasterxml.jackson.databind.ser.std.ToStringSerializer(type3);
        hashMap.put((Object) type3, (Object) toStringSerializer3);
        com.fasterxml.jackson.databind.ser.std.UUIDSerializer uUIDSerializer = new com.fasterxml.jackson.databind.ser.std.UUIDSerializer();
        Class type4 = java.util.UUID.class;
        hashMap.put((Object) type4, (Object) uUIDSerializer);
        Class type5 = java.util.regex.Pattern.class;
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer4 = new com.fasterxml.jackson.databind.ser.std.ToStringSerializer(type5);
        hashMap.put((Object) type5, (Object) toStringSerializer4);
        Class type6 = java.util.Locale.class;
        com.fasterxml.jackson.databind.ser.std.ToStringSerializer toStringSerializer5 = new com.fasterxml.jackson.databind.ser.std.ToStringSerializer(type6);
        hashMap.put((Object) type6, (Object) toStringSerializer5);
        Class type7 = java.util.concurrent.atomic.AtomicBoolean.class;
        Class type8 = com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicBooleanSerializer.class;
        hashMap.put((Object) type7, (Object) type8);
        Class type9 = java.util.concurrent.atomic.AtomicInteger.class;
        Class type10 = com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicIntegerSerializer.class;
        hashMap.put((Object) type9, (Object) type10);
        Class type11 = java.util.concurrent.atomic.AtomicLong.class;
        Class type12 = com.fasterxml.jackson.databind.ser.std.StdJdkSerializers$AtomicLongSerializer.class;
        hashMap.put((Object) type11, (Object) type12);
        Class type13 = java.io.File.class;
        Class type14 = com.fasterxml.jackson.databind.ser.std.FileSerializer.class;
        hashMap.put((Object) type13, (Object) type14);
        Class type15 = Class.class;
        Class type16 = com.fasterxml.jackson.databind.ser.std.ClassSerializer.class;
        hashMap.put((Object) type15, (Object) type16);
        com.fasterxml.jackson.databind.ser.std.NullSerializer nullSerializer = com.fasterxml.jackson.databind.ser.std.NullSerializer.instance;
        Class type17 = Void.class;
        hashMap.put((Object) type17, (Object) nullSerializer);
        Class type18 = Void.TYPE;
        hashMap.put((Object) type18, (Object) nullSerializer);
        java.util.Set set = hashMap.entrySet();
        return set;
    }
}
