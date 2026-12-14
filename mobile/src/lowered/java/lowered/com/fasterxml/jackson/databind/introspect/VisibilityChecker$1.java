package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.VisibilityChecker$1 */
public final class VisibilityChecker$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor = o0;
                case 1:
                    try {
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.GETTER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 1;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.SETTER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 2;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.CREATOR;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 3;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.FIELD;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 4;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.IS_GETTER;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i2 = 5;
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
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
