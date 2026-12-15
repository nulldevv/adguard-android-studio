package lowered.com.fasterxml.jackson.annotation;

/** PropertyAccessor.java (com.fasterxml.jackson.annotation.PropertyAccessor) */
public final class PropertyAccessor {
    /** [Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object ALL;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object CREATOR;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object FIELD;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object GETTER;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object IS_GETTER;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object NONE;
    /** Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object SETTER;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o1 = "GETTER";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.GETTER = o0;
        o1 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o2 = "SETTER";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.SETTER = o1;
        o2 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o3 = "CREATOR";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.CREATOR = o2;
        o3 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o4 = "FIELD";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.FIELD = o3;
        o4 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o5 = "IS_GETTER";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.IS_GETTER = o4;
        o5 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o6 = "NONE";
        i7 = 5;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o5).$init(o6, i7);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.NONE = o5;
        o6 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$allocate();
        o7 = "ALL";
        i8 = 6;
        ((api.com.fasterxml.jackson.annotation.PropertyAccessor) o6).$init(o7, i8);
        api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL = o6;
        o0 = new api.com.fasterxml.jackson.annotation.PropertyAccessor[] {(api.com.fasterxml.jackson.annotation.PropertyAccessor) o0, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o1, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o2, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o3, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o4, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o5, (api.com.fasterxml.jackson.annotation.PropertyAccessor) o6};
        api.com.fasterxml.jackson.annotation.PropertyAccessor.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.PropertyAccessor.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/PropertyAccessor; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_PropertyAccessor$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.PropertyAccessor[].class);
        return o0;
    }

    /** creatorEnabled()Z */
    public static int creatorEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.CREATOR;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** fieldEnabled()Z */
    public static int fieldEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.FIELD;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** getterEnabled()Z */
    public static int getterEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.GETTER;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isGetterEnabled()Z */
    public static int isGetterEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.IS_GETTER;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** setterEnabled()Z */
    public static int setterEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.SETTER;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.PropertyAccessor.ALL;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
