package lowered.com.fasterxml.jackson.core;

/** com.fasterxml.jackson.core.JsonFactoryBuilder */
public final class JsonFactoryBuilder {
    /** Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public Object _characterEscapes;
    public int _maximumNonEscapedChar;
    public char _quoteChar;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object _rootValueSeparator;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self).$init();
        i0 = 34;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._quoteChar = i0;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._rootValueSeparator = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._maximumNonEscapedChar = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonFactory;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.fasterxml.jackson.core.TSFBuilder) self).$init(arg1);
        i0 = 34;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._quoteChar = i0;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1).getCharacterEscapes();
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._characterEscapes = o0;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._rootValueSeparator;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._rootValueSeparator = o0;
        iA1 = ((api.com.fasterxml.jackson.core.JsonFactory) arg1)._maximumNonEscapedChar;
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._maximumNonEscapedChar = iA1;
        return;
    }

    /** build()Lcom/fasterxml/jackson/core/JsonFactory; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.JsonFactory.$allocate();
        ((api.com.fasterxml.jackson.core.JsonFactory) o0).$init$2(self);
        return o0;
    }

    /** characterEscapes(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object characterEscapes(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._characterEscapes = arg1;
        return self;
    }

    /** characterEscapes()Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public static Object characterEscapes$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._characterEscapes;
        return o0;
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonReadFeature;Z)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object configure(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;Z)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object configure$2(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable$2(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable$2(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonReadFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$3(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).configure(arg1, arg2);
        return arg1;
    }

    /** configure(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;Z)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object configure$4(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).configure$2(arg1, arg2);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object disable(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyDisable(arg1);
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object disable$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyDisable(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object disable$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyDisable$2(arg1);
        return self;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object disable$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyDisable$2(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyDisable$2(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$5(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$6(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable(arg1, arg2);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$7(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable$2(arg1);
        return arg1;
    }

    /** disable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object disable$8(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).disable$2(arg1, arg2);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object enable(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
        ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable(arg1);
        return self;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object enable$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) arg1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable(o0);
                    ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonReadFeature) o1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object enable$3(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable$2(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object enable$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) arg1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable$2(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg2)[i0];
                    o1 = ((api.com.fasterxml.jackson.core.json.JsonWriteFeature) o1).mappedFeature();
                    ((api.com.fasterxml.jackson.core.TSFBuilder) self)._legacyEnable$2(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$5(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonReadFeature;[Lcom/fasterxml/jackson/core/json/JsonReadFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$6(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable(arg1, arg2);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$7(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable$2(arg1);
        return arg1;
    }

    /** enable(Lcom/fasterxml/jackson/core/json/JsonWriteFeature;[Lcom/fasterxml/jackson/core/json/JsonWriteFeature;)Lcom/fasterxml/jackson/core/TSFBuilder; */
    public static Object enable$8(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self).enable$2(arg1, arg2);
        return arg1;
    }

    /** highestNonEscapedChar()I */
    public static int highestNonEscapedChar(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._maximumNonEscapedChar;
        return i0;
    }

    /** highestNonEscapedChar(I)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object highestNonEscapedChar$2(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 > 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    block = 3; continue;
                case 2:
                    i0 = 127;
                    arg1 = api.java.lang.Math.max(i0, arg1);
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._maximumNonEscapedChar = arg1;
                    return self;
            }
        }
    }

    /** quoteChar()C */
    public static int quoteChar(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._quoteChar;
        return i0;
    }

    /** quoteChar(C)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object quoteChar$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 127;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._quoteChar = arg1;
                    return self;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Can only use Unicode characters up to 0x7F as quote characters";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** rootValueSeparator(Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object rootValueSeparator(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._rootValueSeparator = arg1;
        return self;
    }

    /** rootValueSeparator(Ljava/lang/String;)Lcom/fasterxml/jackson/core/JsonFactoryBuilder; */
    public static Object rootValueSeparator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._rootValueSeparator = arg1;
                    return self;
            }
        }
    }

    /** rootValueSeparator()Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object rootValueSeparator$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.JsonFactoryBuilder) self)._rootValueSeparator;
        return o0;
    }
}
