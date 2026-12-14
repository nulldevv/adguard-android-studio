package com.fasterxml.jackson.databind.ser.std;

/** NumberSerializers.java */
public class NumberSerializers {
    public NumberSerializers() {}

    public static void addAll(java.util.Map map) {
        Class type = Integer.class;
        String text = type.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer integerSerializer = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer(type);
        map.put((Object) text, (Object) integerSerializer);
        Class type2 = Integer.TYPE;
        String text2 = type2.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer integerSerializer2 = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntegerSerializer(type2);
        map.put((Object) text2, (Object) integerSerializer2);
        Class type3 = Long.class;
        String text3 = type3.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer longSerializer = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer(type3);
        map.put((Object) text3, (Object) longSerializer);
        Class type4 = Long.TYPE;
        String text4 = type4.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer longSerializer2 = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$LongSerializer(type4);
        map.put((Object) text4, (Object) longSerializer2);
        Class type5 = Byte.class;
        String text5 = type5.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer intLikeSerializer = com.fasterxml.jackson.databind.ser.std.NumberSerializers$IntLikeSerializer.instance;
        map.put((Object) text5, (Object) intLikeSerializer);
        Class type6 = Byte.TYPE;
        String text6 = type6.getName();
        map.put((Object) text6, (Object) intLikeSerializer);
        Class type7 = Short.class;
        String text7 = type7.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer shortSerializer = com.fasterxml.jackson.databind.ser.std.NumberSerializers$ShortSerializer.instance;
        map.put((Object) text7, (Object) shortSerializer);
        Class type8 = Short.TYPE;
        String text8 = type8.getName();
        map.put((Object) text8, (Object) shortSerializer);
        Class type9 = Double.class;
        String text9 = type9.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer doubleSerializer = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer(type9);
        map.put((Object) text9, (Object) doubleSerializer);
        Class type10 = Double.TYPE;
        String text10 = type10.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer doubleSerializer2 = new com.fasterxml.jackson.databind.ser.std.NumberSerializers$DoubleSerializer(type10);
        map.put((Object) text10, (Object) doubleSerializer2);
        Class type11 = Float.class;
        String text11 = type11.getName();
        com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer floatSerializer = com.fasterxml.jackson.databind.ser.std.NumberSerializers$FloatSerializer.instance;
        map.put((Object) text11, (Object) floatSerializer);
        Class type12 = Float.TYPE;
        String text12 = type12.getName();
        map.put((Object) text12, (Object) floatSerializer);
    }
}
