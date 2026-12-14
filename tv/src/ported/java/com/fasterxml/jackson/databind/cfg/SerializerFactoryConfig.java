package com.fasterxml.jackson.databind.cfg;

/** SerializerFactoryConfig.java */
public final class SerializerFactoryConfig implements java.io.Serializable {
    protected static final com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] NO_MODIFIERS;
    protected static final com.fasterxml.jackson.databind.ser.Serializers[] NO_SERIALIZERS;
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.ser.Serializers[] _additionalKeySerializers;
    protected final com.fasterxml.jackson.databind.ser.Serializers[] _additionalSerializers;
    protected final com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] _modifiers;

    static {
        com.fasterxml.jackson.databind.ser.Serializers[] array = new com.fasterxml.jackson.databind.ser.Serializers[0];
        NO_SERIALIZERS = array;
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array2 = new com.fasterxml.jackson.databind.ser.BeanSerializerModifier[0];
        NO_MODIFIERS = array2;
    }

    public SerializerFactoryConfig() {
        this((com.fasterxml.jackson.databind.ser.Serializers[]) null, (com.fasterxml.jackson.databind.ser.Serializers[]) null, (com.fasterxml.jackson.databind.ser.BeanSerializerModifier[]) null);
    }

    public SerializerFactoryConfig(com.fasterxml.jackson.databind.ser.Serializers[] array, com.fasterxml.jackson.databind.ser.Serializers[] array2, com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array3) {
        if (array != null) {
            this._additionalSerializers = array;
            if (array2 != null) {
                this._additionalKeySerializers = array2;
                if (array3 != null) {
                    this._modifiers = array3;
                    return;
                }
                com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array4 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_MODIFIERS;
                this._modifiers = array4;
                return;
            }
            com.fasterxml.jackson.databind.ser.Serializers[] array5 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_SERIALIZERS;
            this._additionalKeySerializers = array5;
            if (array3 != null) {
                this._modifiers = array3;
                return;
            }
            com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array6 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_MODIFIERS;
            this._modifiers = array6;
            return;
        }
        com.fasterxml.jackson.databind.ser.Serializers[] array7 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_SERIALIZERS;
        this._additionalSerializers = array7;
        if (array2 != null) {
            this._additionalKeySerializers = array2;
            if (array3 != null) {
                this._modifiers = array3;
                return;
            }
            com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array8 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_MODIFIERS;
            this._modifiers = array8;
            return;
        }
        com.fasterxml.jackson.databind.ser.Serializers[] array9 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_SERIALIZERS;
        this._additionalKeySerializers = array9;
        if (array3 != null) {
            this._modifiers = array3;
            return;
        }
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array10 = com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.NO_MODIFIERS;
        this._modifiers = array10;
    }

    public boolean hasKeySerializers() {
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalKeySerializers;
        int length = array.length;
        if (length <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasSerializerModifiers() {
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array = this._modifiers;
        int length = array.length;
        if (length <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasSerializers() {
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalSerializers;
        int length = array.length;
        if (length <= 0) {
            return false;
        }
        return true;
    }

    public Iterable keySerializers() {
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalKeySerializers;
        com.fasterxml.jackson.databind.util.ArrayIterator arrayIterator = new com.fasterxml.jackson.databind.util.ArrayIterator((Object[]) array);
        return arrayIterator;
    }

    public Iterable serializerModifiers() {
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array = this._modifiers;
        com.fasterxml.jackson.databind.util.ArrayIterator arrayIterator = new com.fasterxml.jackson.databind.util.ArrayIterator((Object[]) array);
        return arrayIterator;
    }

    public Iterable serializers() {
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalSerializers;
        com.fasterxml.jackson.databind.util.ArrayIterator arrayIterator = new com.fasterxml.jackson.databind.util.ArrayIterator((Object[]) array);
        return arrayIterator;
    }

    public com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig withAdditionalKeySerializers(com.fasterxml.jackson.databind.ser.Serializers serializers) {
        if (serializers == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot pass null Serializers");
            throw illegalArgumentException;
        }
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalKeySerializers;
        Object[] array2 = com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup((Object[]) array, (Object) serializers);
        com.fasterxml.jackson.databind.ser.Serializers[] array3 = (com.fasterxml.jackson.databind.ser.Serializers[]) array2;
        com.fasterxml.jackson.databind.ser.Serializers[] array4 = this._additionalSerializers;
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array5 = this._modifiers;
        return new com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig(array4, array3, array5);
    }

    public com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig withAdditionalSerializers(com.fasterxml.jackson.databind.ser.Serializers serializers) {
        if (serializers == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot pass null Serializers");
            throw illegalArgumentException;
        }
        com.fasterxml.jackson.databind.ser.Serializers[] array = this._additionalSerializers;
        Object[] array2 = com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup((Object[]) array, (Object) serializers);
        com.fasterxml.jackson.databind.ser.Serializers[] array3 = (com.fasterxml.jackson.databind.ser.Serializers[]) array2;
        com.fasterxml.jackson.databind.ser.Serializers[] array4 = this._additionalKeySerializers;
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array5 = this._modifiers;
        return new com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig(array3, array4, array5);
    }

    public com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig withSerializerModifier(com.fasterxml.jackson.databind.ser.BeanSerializerModifier beanSerializerModifier) {
        if (beanSerializerModifier == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot pass null modifier");
            throw illegalArgumentException;
        }
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array = this._modifiers;
        Object[] array2 = com.fasterxml.jackson.databind.util.ArrayBuilders.insertInListNoDup((Object[]) array, (Object) beanSerializerModifier);
        com.fasterxml.jackson.databind.ser.BeanSerializerModifier[] array3 = (com.fasterxml.jackson.databind.ser.BeanSerializerModifier[]) array2;
        com.fasterxml.jackson.databind.ser.Serializers[] array4 = this._additionalSerializers;
        com.fasterxml.jackson.databind.ser.Serializers[] array5 = this._additionalKeySerializers;
        return new com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig(array4, array5, array3);
    }
}
