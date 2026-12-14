package lowered.com.fasterxml.jackson.databind.deser;

/** com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1 */
public final class BasicDeserializerFactory$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.DELEGATING;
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
                        o2 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;
                        o3 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.PROPERTIES;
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
                        o3 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;
                        o4 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.REQUIRE_MODE;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$ConstructorDetector$SingleArgConstructor;
                        o4 = api.com.fasterxml.jackson.databind.cfg.ConstructorDetector$SingleArgConstructor.HEURISTIC;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 4;
                        ((int[]) o3)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.values();
                    i3 = java.lang.reflect.Array.getLength(o3);
                    o3 = new int[i3];
                    api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode = o3;
                case 8:
                    try {
                        o4 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DELEGATING;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o3)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
                        o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.PROPERTIES;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o1)[i3] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonCreator$Mode;
                        o1 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DEFAULT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    return;
            }
        }
    }
}
