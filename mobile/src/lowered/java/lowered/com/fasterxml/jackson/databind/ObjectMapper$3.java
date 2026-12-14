package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.ObjectMapper$3 */
public final class ObjectMapper$3 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping = o0;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.NON_CONCRETE_AND_ARRAYS;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;
                        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.OBJECT_AND_NON_CONCRETE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;
                        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.NON_FINAL;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;
                        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.EVERYTHING;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;
                        o1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.JAVA_LANG_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    return;
            }
        }
    }
}
