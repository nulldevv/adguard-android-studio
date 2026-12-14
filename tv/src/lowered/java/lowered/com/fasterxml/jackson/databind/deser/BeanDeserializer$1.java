package lowered.com.fasterxml.jackson.databind.deser;

/** com.fasterxml.jackson.databind.deser.BeanDeserializer$1 */
public final class BeanDeserializer$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$core$JsonToken;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsEmpty;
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
                        o2 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                        o3 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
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
                        o3 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionAction;
                        o4 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o3 = api.com.fasterxml.jackson.core.JsonToken.values();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    o3 = new int[i3];
                    api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken = o3;
                case 7:
                    try {
                        o4 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_INT;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o1)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NUMBER_FLOAT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_EMBEDDED_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_TRUE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_FALSE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 7;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 8;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 9;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BeanDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
                        o1 = api.com.fasterxml.jackson.core.JsonToken.END_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 10;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    return;
            }
        }
    }
}
