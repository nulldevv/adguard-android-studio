package lowered.com.fasterxml.jackson.databind.ser;

/** com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1 */
public final class BasicSerializerFactory$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_DEFAULT;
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
                        o2 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o3 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_ABSENT;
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
                        o3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.CUSTOM;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 4;
                        ((int[]) o3)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_NULL;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 5;
                        ((int[]) o3)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 6;
                        ((int[]) o3)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.values();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    o3 = new int[i3];
                    api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape = o3;
                case 10:
                    try {
                        o4 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
                        o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o1)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
                        o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    return;
            }
        }
    }
}
