package lowered.com.fasterxml.jackson.databind.ser.std;

/** com.fasterxml.jackson.databind.ser.std.NumberSerializers$1 */
public final class NumberSerializers$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.ser.std.NumberSerializers$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape = o0;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }
}
