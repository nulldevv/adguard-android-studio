package lowered.com.fasterxml.jackson.databind.ser.std;

/** com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1 */
public final class ReferenceTypeSerializer$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include = o0;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_DEFAULT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_ABSENT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.CUSTOM;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_NULL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 6;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    return;
            }
        }
    }
}
