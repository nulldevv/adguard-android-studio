package com.fasterxml.jackson.databind.ser.std;

/** StdArraySerializers.java */
public class StdArraySerializers {
    protected static final java.util.HashMap _arraySerializers;

    static {
        java.util.HashMap hashMap = new java.util.HashMap();
        _arraySerializers = hashMap;
        Class type = boolean[].class;
        String text = type.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer booleanArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$BooleanArraySerializer();
        hashMap.put((Object) text, (Object) booleanArraySerializer);
        Class type2 = byte[].class;
        String text2 = type2.getName();
        com.fasterxml.jackson.databind.ser.std.ByteArraySerializer byteArraySerializer = new com.fasterxml.jackson.databind.ser.std.ByteArraySerializer();
        hashMap.put((Object) text2, (Object) byteArraySerializer);
        Class type3 = char[].class;
        String text3 = type3.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer charArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$CharArraySerializer();
        hashMap.put((Object) text3, (Object) charArraySerializer);
        Class type4 = short[].class;
        String text4 = type4.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$ShortArraySerializer shortArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$ShortArraySerializer();
        hashMap.put((Object) text4, (Object) shortArraySerializer);
        Class type5 = int[].class;
        String text5 = type5.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$IntArraySerializer intArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$IntArraySerializer();
        hashMap.put((Object) text5, (Object) intArraySerializer);
        Class type6 = long[].class;
        String text6 = type6.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$LongArraySerializer longArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$LongArraySerializer();
        hashMap.put((Object) text6, (Object) longArraySerializer);
        Class type7 = float[].class;
        String text7 = type7.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$FloatArraySerializer floatArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$FloatArraySerializer();
        hashMap.put((Object) text7, (Object) floatArraySerializer);
        Class type8 = double[].class;
        String text8 = type8.getName();
        com.fasterxml.jackson.databind.ser.std.StdArraySerializers$DoubleArraySerializer doubleArraySerializer = new com.fasterxml.jackson.databind.ser.std.StdArraySerializers$DoubleArraySerializer();
        hashMap.put((Object) text8, (Object) doubleArraySerializer);
    }

    public StdArraySerializers() {}

    public static com.fasterxml.jackson.databind.JsonSerializer findStandardImpl(Class type) {
        java.util.HashMap hashMap = com.fasterxml.jackson.databind.ser.std.StdArraySerializers._arraySerializers;
        String text = type.getName();
        Object object = hashMap.get((Object) text);
        return (com.fasterxml.jackson.databind.JsonSerializer) object;
    }
}
