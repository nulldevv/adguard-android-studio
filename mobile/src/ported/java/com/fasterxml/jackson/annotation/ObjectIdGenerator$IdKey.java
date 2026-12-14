package com.fasterxml.jackson.annotation;

/** ObjectIdGenerator.java */
public final class ObjectIdGenerator$IdKey implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    private final int hashCode;
    public final Object key;
    public final Class scope;
    public final Class type;

    public ObjectIdGenerator$IdKey(Class type, Class type2, Object object) {
        if (object == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Can not construct IdKey for null key");
            throw illegalArgumentException;
        }
        this.type = type;
        this.scope = type2;
        this.key = object;
        int value = object.hashCode();
        String text = type.getName();
        int value2 = text.hashCode();
        int value3 = (value + value2);
        if (type2 == null) {
            this.hashCode = value3;
            return;
        }
        String text2 = type2.getName();
        int value4 = text2.hashCode();
        int value5 = (value3 ^ value4);
        this.hashCode = value5;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey.class;
                if (type == type2) {
                    com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey idKey = (com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) object;
                    Object object2 = idKey.key;
                    Object object3 = this.key;
                    boolean flag = object2.equals(object3);
                    if (!flag) {
                        return false;
                    }
                    Class type3 = idKey.type;
                    Class type4 = this.type;
                    if (type3 != type4) {
                        return false;
                    }
                    Class type5 = idKey.scope;
                    Class type6 = this.scope;
                    if (type5 != type6) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        Object object = this.key;
        Class type2 = this.type;
        if (type2 != null) {
            String text = type2.getName();
            Class type3 = this.scope;
            if (type3 != null) {
                String text2 = type3.getName();
                Object[] array = new Object[] {object, text, text2};
                return String.format("[ObjectId: key=%s, type=%s, scope=%s]", array);
            }
            Object[] array2 = new Object[] {object, text, "NONE"};
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", array2);
        }
        Class type4 = this.scope;
        if (type4 != null) {
            String text3 = type4.getName();
            Object[] array3 = new Object[] {object, "NONE", text3};
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", array3);
        }
        Object[] array4 = new Object[] {object, "NONE", "NONE"};
        return String.format("[ObjectId: key=%s, type=%s, scope=%s]", array4);
    }
}
