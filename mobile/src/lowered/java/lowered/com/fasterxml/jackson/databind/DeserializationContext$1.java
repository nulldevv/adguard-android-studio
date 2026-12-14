package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.DeserializationContext$1 */
public final class DeserializationContext$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonToken.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken = o0;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 12;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.DeserializationContext$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.NOT_AVAILABLE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 13;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    return;
            }
        }
    }
}
