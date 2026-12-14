package com.fasterxml.jackson.databind.deser;

/** ValueInstantiator.java */
public abstract class ValueInstantiator {
    public ValueInstantiator() {}

    public Object _createFromStringFallbacks(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, String text) {
        boolean flag = text.isEmpty();
        if (!flag) {
            boolean flag2 = this.canCreateFromBoolean();
            if (!flag2) {
                Class type = this.getValueClass();
                com.fasterxml.jackson.core.JsonParser jsonParser = deserializationContext.getParser();
                Object[] array = new Object[] {text};
                return deserializationContext.handleMissingInstantiator(type, this, jsonParser, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array);
            }
            com.fasterxml.jackson.databind.type.LogicalType logicalType = com.fasterxml.jackson.databind.type.LogicalType.Boolean;
            Class type2 = Boolean.class;
            com.fasterxml.jackson.databind.cfg.CoercionInputShape coercionInputShape = com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
            com.fasterxml.jackson.databind.cfg.CoercionAction coercionAction = deserializationContext.findCoercionAction(logicalType, type2, coercionInputShape);
            com.fasterxml.jackson.databind.cfg.CoercionAction coercionAction2 = com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
            if (coercionAction != coercionAction2) {
                Class type3 = this.getValueClass();
                com.fasterxml.jackson.core.JsonParser jsonParser2 = deserializationContext.getParser();
                Object[] array2 = new Object[] {text};
                return deserializationContext.handleMissingInstantiator(type3, this, jsonParser2, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array2);
            }
            String text2 = text.trim();
            boolean flag3 = "true".equals((Object) text2);
            if (!flag3) {
                boolean flag4 = "false".equals((Object) text2);
                if (!flag4) {
                    Class type4 = this.getValueClass();
                    com.fasterxml.jackson.core.JsonParser jsonParser3 = deserializationContext.getParser();
                    Object[] array3 = new Object[] {text};
                    return deserializationContext.handleMissingInstantiator(type4, this, jsonParser3, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array3);
                }
                return this.createFromBoolean(deserializationContext, false);
            }
            return this.createFromBoolean(deserializationContext, true);
        }
        com.fasterxml.jackson.databind.DeserializationFeature deserializationFeature = com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT;
        boolean flag5 = deserializationContext.isEnabled(deserializationFeature);
        if (!flag5) {
            boolean flag6 = this.canCreateFromBoolean();
            if (!flag6) {
                Class type5 = this.getValueClass();
                com.fasterxml.jackson.core.JsonParser jsonParser4 = deserializationContext.getParser();
                Object[] array4 = new Object[] {text};
                return deserializationContext.handleMissingInstantiator(type5, this, jsonParser4, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array4);
            }
            com.fasterxml.jackson.databind.type.LogicalType logicalType2 = com.fasterxml.jackson.databind.type.LogicalType.Boolean;
            Class type6 = Boolean.class;
            com.fasterxml.jackson.databind.cfg.CoercionInputShape coercionInputShape2 = com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;
            com.fasterxml.jackson.databind.cfg.CoercionAction coercionAction3 = deserializationContext.findCoercionAction(logicalType2, type6, coercionInputShape2);
            com.fasterxml.jackson.databind.cfg.CoercionAction coercionAction4 = com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
            if (coercionAction3 != coercionAction4) {
                Class type7 = this.getValueClass();
                com.fasterxml.jackson.core.JsonParser jsonParser5 = deserializationContext.getParser();
                Object[] array5 = new Object[] {text};
                return deserializationContext.handleMissingInstantiator(type7, this, jsonParser5, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array5);
            }
            String text3 = text.trim();
            boolean flag7 = "true".equals((Object) text3);
            if (!flag7) {
                boolean flag8 = "false".equals((Object) text3);
                if (!flag8) {
                    Class type8 = this.getValueClass();
                    com.fasterxml.jackson.core.JsonParser jsonParser6 = deserializationContext.getParser();
                    Object[] array6 = new Object[] {text};
                    return deserializationContext.handleMissingInstantiator(type8, this, jsonParser6, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array6);
                }
                return this.createFromBoolean(deserializationContext, false);
            }
            return this.createFromBoolean(deserializationContext, true);
        }
        return null;
    }

    public boolean canCreateFromBigDecimal() {
        return false;
    }

    public boolean canCreateFromBigInteger() {
        return false;
    }

    public boolean canCreateFromBoolean() {
        return false;
    }

    public boolean canCreateFromDouble() {
        return false;
    }

    public boolean canCreateFromInt() {
        return false;
    }

    public boolean canCreateFromLong() {
        return false;
    }

    public boolean canCreateFromObjectWith() {
        return false;
    }

    public boolean canCreateFromString() {
        return false;
    }

    public boolean canCreateUsingArrayDelegate() {
        return false;
    }

    public boolean canCreateUsingDefault() {
        com.fasterxml.jackson.databind.introspect.AnnotatedWithParams annotatedWithParams = this.getDefaultCreator();
        if (annotatedWithParams == null) {
            return false;
        }
        return true;
    }

    public boolean canCreateUsingDelegate() {
        return false;
    }

    public boolean canInstantiate() {
        boolean flag = this.canCreateUsingDefault();
        if (flag) {
            return true;
        }
        boolean flag2 = this.canCreateUsingDelegate();
        if (flag2) {
            return true;
        }
        boolean flag3 = this.canCreateUsingArrayDelegate();
        if (flag3) {
            return true;
        }
        boolean flag4 = this.canCreateFromObjectWith();
        if (flag4) {
            return true;
        }
        boolean flag5 = this.canCreateFromString();
        if (flag5) {
            return true;
        }
        boolean flag6 = this.canCreateFromInt();
        if (flag6) {
            return true;
        }
        boolean flag7 = this.canCreateFromLong();
        if (flag7) {
            return true;
        }
        boolean flag8 = this.canCreateFromDouble();
        if (flag8) {
            return true;
        }
        boolean flag9 = this.canCreateFromBoolean();
        if (!flag9) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.databind.deser.ValueInstantiator createContextual(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.BeanDescription beanDescription) {
        return this;
    }

    public Object createFromBigDecimal(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, java.math.BigDecimal bigDecimal) {
        Class type = this.getValueClass();
        Object[] array = new Object[] {bigDecimal};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", array);
    }

    public Object createFromBigInteger(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, java.math.BigInteger bigInteger) {
        Class type = this.getValueClass();
        Object[] array = new Object[] {bigInteger};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", array);
    }

    public Object createFromBoolean(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, boolean flag) {
        Class type = this.getValueClass();
        Boolean item = Boolean.valueOf(flag);
        Object[] array = new Object[] {item};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", array);
    }

    public Object createFromDouble(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, double value) {
        Class type = this.getValueClass();
        Double item = Double.valueOf(value);
        Object[] array = new Object[] {item};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", array);
    }

    public Object createFromInt(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, int value) {
        Class type = this.getValueClass();
        Integer integer = Integer.valueOf(value);
        Object[] array = new Object[] {integer};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", array);
    }

    public Object createFromLong(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, long value) {
        Class type = this.getValueClass();
        Long item = Long.valueOf(value);
        Object[] array = new Object[] {item};
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", array);
    }

    public Object createFromObjectWith(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.deser.SettableBeanProperty[] array, com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer propertyValueBuffer) {
        Object[] array2 = propertyValueBuffer.getParameters(array);
        return this.createFromObjectWith(deserializationContext, array2);
    }

    public Object createFromObjectWith(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object[] array) {
        Class type = this.getValueClass();
        Object[] array2 = new Object[0];
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no creator with arguments specified", array2);
    }

    public Object createFromString(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, String text) {
        Class type = this.getValueClass();
        com.fasterxml.jackson.core.JsonParser jsonParser = deserializationContext.getParser();
        Object[] array = new Object[] {text};
        return deserializationContext.handleMissingInstantiator(type, this, jsonParser, "no String-argument constructor/factory method to deserialize from String value (\'%s\')", array);
    }

    public Object createUsingArrayDelegate(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        Class type = this.getValueClass();
        Object[] array = new Object[0];
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no array delegate creator specified", array);
    }

    public Object createUsingDefault(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        Class type = this.getValueClass();
        Object[] array = new Object[0];
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no default no-arguments constructor found", array);
    }

    public Object createUsingDelegate(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object object) {
        Class type = this.getValueClass();
        Object[] array = new Object[0];
        return deserializationContext.handleMissingInstantiator(type, this, (com.fasterxml.jackson.core.JsonParser) null, "no delegate creator specified", array);
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getArrayDelegateCreator() {
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType getArrayDelegateType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getDefaultCreator() {
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getDelegateCreator() {
        return null;
    }

    public com.fasterxml.jackson.databind.JavaType getDelegateType(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return null;
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty[] getFromObjectArguments(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        return null;
    }

    public Class getValueClass() {
        return Object.class;
    }

    public String getValueTypeDesc() {
        Class type = this.getValueClass();
        if (type != null) {
            return type.getName();
        }
        return "UNKNOWN";
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedWithParams getWithArgsCreator() {
        return null;
    }
}
