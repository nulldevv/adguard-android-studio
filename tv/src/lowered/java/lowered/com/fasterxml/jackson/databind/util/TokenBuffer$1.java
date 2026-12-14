package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.TokenBuffer$1 */
public final class TokenBuffer$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                        o3 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_INTEGER;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o2)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i2 = 3;
                case 5:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                        o4 = api.com.fasterxml.jackson.core.JsonParser$NumberType.BIG_DECIMAL;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i3 = 4;
                case 7:
                    try {
                        o4 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                        o5 = api.com.fasterxml.jackson.core.JsonParser$NumberType.FLOAT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o4)[i5] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i4 = 5;
                case 9:
                    try {
                        o5 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonParser$NumberType;
                        o6 = api.com.fasterxml.jackson.core.JsonParser$NumberType.LONG;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    o5 = api.com.fasterxml.jackson.core.JsonToken.values();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    o5 = new int[i5];
                    api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken = o5;
                case 11:
                    try {
                        o6 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o5 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o1)[i5] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 11;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.util.TokenBuffer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 12;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 23:
                    return;
            }
        }
    }
}
