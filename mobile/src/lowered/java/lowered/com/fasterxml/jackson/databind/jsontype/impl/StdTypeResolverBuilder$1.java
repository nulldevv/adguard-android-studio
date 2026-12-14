package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1 */
public final class StdTypeResolverBuilder$1 {
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
    /** [I */
    public static int[] $SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id = o0;
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.DEDUCTION;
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
                        o2 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                        o3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS;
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
                        o3 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                        o4 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.MINIMAL_CLASS;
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
                        o4 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                        o5 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NAME;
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
                        o5 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                        o6 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o5 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                        o6 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CUSTOM;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        i7 = 6;
                        ((int[]) o5)[i6] = i7;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    o5 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.values();
                    i5 = java.lang.reflect.Array.getLength(o5);
                    o5 = new int[i5];
                    api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As = o5;
                case 12:
                    try {
                        o6 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_ARRAY;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o5)[i6] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 13:
                    try {
                        o1 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                        o5 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.PROPERTY;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o1)[i5] = i0;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.WRAPPER_OBJECT;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXISTING_PROPERTY;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i4;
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
