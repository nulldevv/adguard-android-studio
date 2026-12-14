package com.fasterxml.jackson.databind.ser.impl;

/** PropertySerializerMap.java */
final class PropertySerializerMap$Multi extends com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap {
    private static final int MAX_ENTRIES = 8;
    private final com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] _entries;

    public PropertySerializerMap$Multi(com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap propertySerializerMap, com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] array) {
        super(propertySerializerMap);
        this._entries = array;
    }

    public com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap newWith(Class type, com.fasterxml.jackson.databind.JsonSerializer jsonSerializer) {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] array = this._entries;
        int length = array.length;
        if (length != 8) {
            int value = (length + 1);
            Object[] array2 = java.util.Arrays.copyOf((Object[]) array, value);
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] array3 = (com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[]) array2;
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer(type, jsonSerializer);
            array3[length] = typeAndSerializer;
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Multi multi = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Multi((com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) this, array3);
            return multi;
        }
        boolean flag = this._resetWhenFull;
        if (!flag) {
            return this;
        }
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Single single = new com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$Single((com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) this, type, jsonSerializer);
        return single;
    }

    public com.fasterxml.jackson.databind.JsonSerializer serializerFor(Class type) {
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer[] array = this._entries;
        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer = array[0];
        Class type2 = typeAndSerializer.type;
        if (type2 != type) {
            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer2 = array[1];
            Class type3 = typeAndSerializer2.type;
            if (type3 != type) {
                com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer3 = array[2];
                Class type4 = typeAndSerializer3.type;
                if (type4 != type) {
                    int length = array.length;
                    switch (length) {
                        case 4:
                        {
                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer4 = array[3];
                            Class type5 = typeAndSerializer4.type;
                            if (type5 != type) {
                                return null;
                            }
                            return typeAndSerializer4.serializer;
                        }
                        case 5:
                        {
                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer5 = array[4];
                            Class type6 = typeAndSerializer5.type;
                            if (type6 != type) {
                                com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer6 = array[3];
                                Class type7 = typeAndSerializer6.type;
                                if (type7 != type) {
                                    return null;
                                }
                                return typeAndSerializer6.serializer;
                            }
                            return typeAndSerializer5.serializer;
                        }
                        case 6:
                        {
                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer7 = array[5];
                            Class type8 = typeAndSerializer7.type;
                            if (type8 != type) {
                                com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer8 = array[4];
                                Class type9 = typeAndSerializer8.type;
                                if (type9 != type) {
                                    com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer9 = array[3];
                                    Class type10 = typeAndSerializer9.type;
                                    if (type10 != type) {
                                        return null;
                                    }
                                    return typeAndSerializer9.serializer;
                                }
                                return typeAndSerializer8.serializer;
                            }
                            return typeAndSerializer7.serializer;
                        }
                        case 7:
                        {
                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer10 = array[6];
                            Class type11 = typeAndSerializer10.type;
                            if (type11 != type) {
                                com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer11 = array[5];
                                Class type12 = typeAndSerializer11.type;
                                if (type12 != type) {
                                    com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer12 = array[4];
                                    Class type13 = typeAndSerializer12.type;
                                    if (type13 != type) {
                                        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer13 = array[3];
                                        Class type14 = typeAndSerializer13.type;
                                        if (type14 != type) {
                                            return null;
                                        }
                                        return typeAndSerializer13.serializer;
                                    }
                                    return typeAndSerializer12.serializer;
                                }
                                return typeAndSerializer11.serializer;
                            }
                            return typeAndSerializer10.serializer;
                        }
                        case 8:
                        {
                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer14 = array[7];
                            Class type15 = typeAndSerializer14.type;
                            if (type15 != type) {
                                com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer15 = array[6];
                                Class type16 = typeAndSerializer15.type;
                                if (type16 != type) {
                                    com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer16 = array[5];
                                    Class type17 = typeAndSerializer16.type;
                                    if (type17 != type) {
                                        com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer17 = array[4];
                                        Class type18 = typeAndSerializer17.type;
                                        if (type18 != type) {
                                            com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$TypeAndSerializer typeAndSerializer18 = array[3];
                                            Class type19 = typeAndSerializer18.type;
                                            if (type19 != type) {
                                                return null;
                                            }
                                            return typeAndSerializer18.serializer;
                                        }
                                        return typeAndSerializer17.serializer;
                                    }
                                    return typeAndSerializer16.serializer;
                                }
                                return typeAndSerializer15.serializer;
                            }
                            return typeAndSerializer14.serializer;
                        }
                    }
                    return null;
                }
                return typeAndSerializer3.serializer;
            }
            return typeAndSerializer2.serializer;
        }
        return typeAndSerializer.serializer;
    }
}
