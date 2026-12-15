package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;

/** ArrayBuilders.java */
final class ArrayBuilders$1 {
    final Object val$defaultValue;
    final Class val$defaultValueType;
    final int val$length;

    public ArrayBuilders$1(Class val$defaultValueType, int val$length, Object val$defaultValue) {
        this.val$defaultValueType = val$defaultValueType;
        this.val$length = val$length;
        this.val$defaultValue = val$defaultValue;
    }

    public boolean equals(Object value) {
        if (value == this) {
            return true;
        } else if (!ClassUtil.hasClass(value, this.val$defaultValueType)) {
            return false;
        } else if (Array.getLength(value) != this.val$length) {
            return false;
        } else {
            for (int index = 0; index < this.val$length; index++) {
                Object value2 = Array.get(this.val$defaultValue, index);
                Object value3 = Array.get(value, index);
                if (value2 != value3 && value2 != null && !value2.equals(value3)) {
                    return false;
                }
            }

            return true;
        }
    }
}
