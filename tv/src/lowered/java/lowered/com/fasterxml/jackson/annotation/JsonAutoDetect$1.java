package lowered.com.fasterxml.jackson.annotation;

/** com.fasterxml.jackson.annotation.JsonAutoDetect$1 */
public final class JsonAutoDetect$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.annotation.PropertyAccessor.CREATOR;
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
                        o2 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o3 = api.com.fasterxml.jackson.annotation.PropertyAccessor.FIELD;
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
                        o3 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o4 = api.com.fasterxml.jackson.annotation.PropertyAccessor.GETTER;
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
                        o4 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o5 = api.com.fasterxml.jackson.annotation.PropertyAccessor.IS_GETTER;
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
                        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o6 = api.com.fasterxml.jackson.annotation.PropertyAccessor.NONE;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o6 = api.com.fasterxml.jackson.annotation.PropertyAccessor.SETTER;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 6;
                        ((int[]) o5)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                        o6 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 7;
                        ((int[]) o5)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.values();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    o5 = new int[i5];
                    api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility = o5;
                case 13:
                    try {
                        o6 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.ANY;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
                        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o1)[i5] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
                        o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NON_PRIVATE;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
                        o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PROTECTED_AND_PUBLIC;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
                        o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PUBLIC_ONLY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    return;
            }
        }
    }
}
