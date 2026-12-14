package com.fasterxml.jackson.databind.util;

/** TokenBuffer.java */
public final class TokenBuffer$Segment {
    public static final int TOKENS_PER_SEGMENT = 16;
    private static final com.fasterxml.jackson.core.JsonToken[] TOKEN_TYPES_BY_INDEX;
    protected java.util.TreeMap _nativeIds;
    protected com.fasterxml.jackson.databind.util.TokenBuffer$Segment _next;
    protected long _tokenTypes;
    protected final Object[] _tokens;

    static {
        com.fasterxml.jackson.core.JsonToken[] array = new com.fasterxml.jackson.core.JsonToken[16];
        TOKEN_TYPES_BY_INDEX = array;
        com.fasterxml.jackson.core.JsonToken[] array2 = com.fasterxml.jackson.core.JsonToken.values();
        int length = array2.length;
        int value = (length - 1);
        int value2 = Math.min(15, value);
        System.arraycopy((Object) array2, 1, (Object) array, 1, value2);
    }

    public TokenBuffer$Segment() {
        Object[] array = new Object[16];
        this._tokens = array;
    }

    private final int _objectIdIndex(int value) {
        int value2 = (value + value);
        return (value2 + 1);
    }

    private final int _typeIdIndex(int value) {
        return (value + value);
    }

    private final void assignNativeIds(int value, Object object, Object object2) {
        java.util.TreeMap treeMap = this._nativeIds;
        if (treeMap != null) {
            if (object == null) {
                if (object2 == null) {
                    return;
                }
                java.util.TreeMap treeMap2 = this._nativeIds;
                int value2 = this._typeIdIndex(value);
                Integer integer = Integer.valueOf(value2);
                treeMap2.put((Object) integer, object2);
                return;
            }
            java.util.TreeMap treeMap3 = this._nativeIds;
            int value3 = this._objectIdIndex(value);
            Integer integer2 = Integer.valueOf(value3);
            treeMap3.put((Object) integer2, object);
            if (object2 == null) {
                return;
            }
            java.util.TreeMap treeMap4 = this._nativeIds;
            int value4 = this._typeIdIndex(value);
            Integer integer3 = Integer.valueOf(value4);
            treeMap4.put((Object) integer3, object2);
            return;
        }
        java.util.TreeMap treeMap5 = new java.util.TreeMap();
        this._nativeIds = treeMap5;
        if (object == null) {
            if (object2 == null) {
                return;
            }
            java.util.TreeMap treeMap6 = this._nativeIds;
            int value5 = this._typeIdIndex(value);
            Integer integer4 = Integer.valueOf(value5);
            treeMap6.put((Object) integer4, object2);
            return;
        }
        java.util.TreeMap treeMap7 = this._nativeIds;
        int value6 = this._objectIdIndex(value);
        Integer integer5 = Integer.valueOf(value6);
        treeMap7.put((Object) integer5, object);
        if (object2 == null) {
            return;
        }
        java.util.TreeMap treeMap8 = this._nativeIds;
        int value7 = this._typeIdIndex(value);
        Integer integer6 = Integer.valueOf(value7);
        treeMap8.put((Object) integer6, object2);
    }

    private void set(int value, com.fasterxml.jackson.core.JsonToken jsonToken) {
        int value2 = ((Enum) jsonToken).ordinal();
        long value3 = (long) value2;
        if (value <= 0) {
            long value4 = this._tokenTypes;
            long value5 = (value4 | value3);
            this._tokenTypes = value5;
            return;
        }
        int value6 = (value << 2);
        long value7 = (value3 << value6);
        long value8 = this._tokenTypes;
        long value9 = (value8 | value7);
        this._tokenTypes = value9;
    }

    private void set(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object) {
        Object[] array = this._tokens;
        array[value] = object;
        int value2 = ((Enum) jsonToken).ordinal();
        long value3 = (long) value2;
        if (value <= 0) {
            long value4 = this._tokenTypes;
            long value5 = (value4 | value3);
            this._tokenTypes = value5;
            return;
        }
        int value6 = (value << 2);
        long value7 = (value3 << value6);
        long value8 = this._tokenTypes;
        long value9 = (value8 | value7);
        this._tokenTypes = value9;
    }

    private void set(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object, Object object2) {
        int value2 = ((Enum) jsonToken).ordinal();
        long value3 = (long) value2;
        if (value <= 0) {
            long value4 = this._tokenTypes;
            long value5 = (value3 | value4);
            this._tokenTypes = value5;
            this.assignNativeIds(value, object, object2);
            return;
        }
        int value6 = (value << 2);
        long value7 = (value3 << value6);
        long value8 = this._tokenTypes;
        long value9 = (value7 | value8);
        this._tokenTypes = value9;
        this.assignNativeIds(value, object, object2);
    }

    private void set(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object, Object object2, Object object3) {
        Object[] array = this._tokens;
        array[value] = object;
        int value2 = ((Enum) jsonToken).ordinal();
        long value3 = (long) value2;
        if (value <= 0) {
            long value4 = this._tokenTypes;
            long value5 = (value3 | value4);
            this._tokenTypes = value5;
            this.assignNativeIds(value, object2, object3);
            return;
        }
        int value6 = (value << 2);
        long value7 = (value3 << value6);
        long value8 = this._tokenTypes;
        long value9 = (value7 | value8);
        this._tokenTypes = value9;
        this.assignNativeIds(value, object2, object3);
    }

    public com.fasterxml.jackson.databind.util.TokenBuffer$Segment append(int value, com.fasterxml.jackson.core.JsonToken jsonToken) {
        if (value >= 16) {
            com.fasterxml.jackson.databind.util.TokenBuffer$Segment segment = new com.fasterxml.jackson.databind.util.TokenBuffer$Segment();
            this._next = segment;
            segment.set(0, jsonToken);
            return this._next;
        }
        this.set(value, jsonToken);
        return null;
    }

    public com.fasterxml.jackson.databind.util.TokenBuffer$Segment append(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object) {
        if (value >= 16) {
            com.fasterxml.jackson.databind.util.TokenBuffer$Segment segment = new com.fasterxml.jackson.databind.util.TokenBuffer$Segment();
            this._next = segment;
            segment.set(0, jsonToken, object);
            return this._next;
        }
        this.set(value, jsonToken, object);
        return null;
    }

    public com.fasterxml.jackson.databind.util.TokenBuffer$Segment append(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object, Object object2) {
        if (value >= 16) {
            com.fasterxml.jackson.databind.util.TokenBuffer$Segment segment = new com.fasterxml.jackson.databind.util.TokenBuffer$Segment();
            this._next = segment;
            segment.set(0, jsonToken, object, object2);
            return this._next;
        }
        this.set(value, jsonToken, object, object2);
        return null;
    }

    public com.fasterxml.jackson.databind.util.TokenBuffer$Segment append(int value, com.fasterxml.jackson.core.JsonToken jsonToken, Object object, Object object2, Object object3) {
        if (value >= 16) {
            com.fasterxml.jackson.databind.util.TokenBuffer$Segment segment = new com.fasterxml.jackson.databind.util.TokenBuffer$Segment();
            this._next = segment;
            segment.set(0, jsonToken, object, object2, object3);
            return this._next;
        }
        this.set(value, jsonToken, object, object2, object3);
        return null;
    }

    public Object findObjectId(int value) {
        java.util.TreeMap treeMap = this._nativeIds;
        if (treeMap != null) {
            int value2 = this._objectIdIndex(value);
            Integer integer = Integer.valueOf(value2);
            return treeMap.get((Object) integer);
        }
        return null;
    }

    public Object findTypeId(int value) {
        java.util.TreeMap treeMap = this._nativeIds;
        if (treeMap != null) {
            int value2 = this._typeIdIndex(value);
            Integer integer = Integer.valueOf(value2);
            return treeMap.get((Object) integer);
        }
        return null;
    }

    public Object get(int value) {
        Object[] array = this._tokens;
        return array[value];
    }

    public boolean hasIds() {
        java.util.TreeMap treeMap = this._nativeIds;
        if (treeMap == null) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.util.TokenBuffer$Segment next() {
        return this._next;
    }

    public int rawType(int value) {
        long value2 = this._tokenTypes;
        if (value <= 0) {
            int value3 = (int) value2;
            return (value3 & 15);
        }
        int value4 = (value << 2);
        long value5 = (value2 >> value4);
        int value6 = (int) value5;
        return (value6 & 15);
    }

    public com.fasterxml.jackson.core.JsonToken type(int value) {
        long value2 = this._tokenTypes;
        if (value <= 0) {
            int value3 = (int) value2;
            int value4 = (value3 & 15);
            com.fasterxml.jackson.core.JsonToken[] array = com.fasterxml.jackson.databind.util.TokenBuffer$Segment.TOKEN_TYPES_BY_INDEX;
            return array[value4];
        }
        int value5 = (value << 2);
        long value6 = (value2 >> value5);
        int value7 = (int) value6;
        int value8 = (value7 & 15);
        com.fasterxml.jackson.core.JsonToken[] array2 = com.fasterxml.jackson.databind.util.TokenBuffer$Segment.TOKEN_TYPES_BY_INDEX;
        return array2[value8];
    }
}
