package com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializers.java */
public abstract class StdKeySerializers {
    protected static final com.fasterxml.jackson.databind.JsonSerializer DEFAULT_KEY_SERIALIZER;
    protected static final com.fasterxml.jackson.databind.JsonSerializer DEFAULT_STRING_SERIALIZER;

    static {
        com.fasterxml.jackson.databind.ser.std.StdKeySerializer stdKeySerializer = new com.fasterxml.jackson.databind.ser.std.StdKeySerializer();
        DEFAULT_KEY_SERIALIZER = stdKeySerializer;
        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$StringKeySerializer stringKeySerializer = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$StringKeySerializer();
        DEFAULT_STRING_SERIALIZER = stringKeySerializer;
    }

    public StdKeySerializers() {}

    public static com.fasterxml.jackson.databind.JsonSerializer getDefault() {
        return com.fasterxml.jackson.databind.ser.std.StdKeySerializers.DEFAULT_KEY_SERIALIZER;
    }

    public static com.fasterxml.jackson.databind.JsonSerializer getFallbackKeySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, Class type) {
        if (type == null) {
            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
            return item;
        }
        Class type2 = Enum.class;
        if (type != type2) {
            boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(type);
            if (!flag) {
                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item2 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
                return item2;
            }
            com.fasterxml.jackson.databind.util.EnumValues enumValues = com.fasterxml.jackson.databind.util.EnumValues.constructFromName((com.fasterxml.jackson.databind.cfg.MapperConfig) serializationConfig, type);
            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer enumKeySerializer = com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer.construct(type, enumValues);
            return enumKeySerializer;
        }
        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic dynamic = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic();
        return dynamic;
    }

    public static com.fasterxml.jackson.databind.JsonSerializer getStdKeySerializer(com.fasterxml.jackson.databind.SerializationConfig serializationConfig, Class type, boolean flag) {
        if (type == null) {
            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic dynamic = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic();
            return dynamic;
        }
        Class type2 = Object.class;
        if (type != type2) {
            Class type3 = String.class;
            if (type != type3) {
                boolean flag2 = type.isPrimitive();
                if (!flag2) {
                    Class type4 = Integer.class;
                    if (type != type4) {
                        Class type5 = Long.class;
                        if (type != type5) {
                            boolean flag3 = type.isPrimitive();
                            if (flag3) {
                                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
                                return item;
                            }
                            Class type6 = Number.class;
                            boolean flag4 = type6.isAssignableFrom(type);
                            if (!flag4) {
                                Class type7 = Class.class;
                                if (type != type7) {
                                    Class type8 = java.util.Date.class;
                                    boolean flag5 = type8.isAssignableFrom(type);
                                    if (!flag5) {
                                        Class type9 = java.util.Calendar.class;
                                        boolean flag6 = type9.isAssignableFrom(type);
                                        if (!flag6) {
                                            Class type10 = java.util.UUID.class;
                                            if (type != type10) {
                                                Class type11 = byte[].class;
                                                if (type != type11) {
                                                    if (!flag) {
                                                        return null;
                                                    }
                                                    com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item2 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
                                                    return item2;
                                                }
                                                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item3 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(7, type);
                                                return item3;
                                            }
                                            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item4 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
                                            return item4;
                                        }
                                        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item5 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(2, type);
                                        return item5;
                                    }
                                    com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item6 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(1, type);
                                    return item6;
                                }
                                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item7 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(3, type);
                                return item7;
                            }
                            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item8 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type);
                            return item8;
                        }
                        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item9 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(6, type);
                        return item9;
                    }
                    com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item10 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(5, type);
                    return item10;
                }
                Class type12 = com.fasterxml.jackson.databind.util.ClassUtil.wrapperType(type);
                Class type13 = Integer.class;
                if (type12 != type13) {
                    Class type14 = Long.class;
                    if (type12 != type14) {
                        boolean flag7 = type12.isPrimitive();
                        if (flag7) {
                            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item11 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type12);
                            return item11;
                        }
                        Class type15 = Number.class;
                        boolean flag8 = type15.isAssignableFrom(type12);
                        if (!flag8) {
                            Class type16 = Class.class;
                            if (type12 != type16) {
                                Class type17 = java.util.Date.class;
                                boolean flag9 = type17.isAssignableFrom(type12);
                                if (!flag9) {
                                    Class type18 = java.util.Calendar.class;
                                    boolean flag10 = type18.isAssignableFrom(type12);
                                    if (!flag10) {
                                        Class type19 = java.util.UUID.class;
                                        if (type12 != type19) {
                                            Class type20 = byte[].class;
                                            if (type12 != type20) {
                                                if (!flag) {
                                                    return null;
                                                }
                                                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item12 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type12);
                                                return item12;
                                            }
                                            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item13 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(7, type12);
                                            return item13;
                                        }
                                        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item14 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type12);
                                        return item14;
                                    }
                                    com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item15 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(2, type12);
                                    return item15;
                                }
                                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item16 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(1, type12);
                                return item16;
                            }
                            com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item17 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(3, type12);
                            return item17;
                        }
                        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item18 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(8, type12);
                        return item18;
                    }
                    com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item19 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(6, type12);
                    return item19;
                }
                com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default item20 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Default(5, type12);
                return item20;
            }
            return com.fasterxml.jackson.databind.ser.std.StdKeySerializers.DEFAULT_STRING_SERIALIZER;
        }
        com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic dynamic2 = new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$Dynamic();
        return dynamic2;
    }
}
