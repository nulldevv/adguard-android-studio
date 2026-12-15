package lowered.com.fasterxml.jackson.annotation;

/** OptBoolean.java (com.fasterxml.jackson.annotation.OptBoolean) */
public final class OptBoolean {
    /** [Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object FALSE;
    /** Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object TRUE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.com.fasterxml.jackson.annotation.OptBoolean.$allocate();
        o1 = "TRUE";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.OptBoolean) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.OptBoolean.TRUE = o0;
        o1 = api.com.fasterxml.jackson.annotation.OptBoolean.$allocate();
        o2 = "FALSE";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.OptBoolean) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.OptBoolean.FALSE = o1;
        o2 = api.com.fasterxml.jackson.annotation.OptBoolean.$allocate();
        o3 = "DEFAULT";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.OptBoolean) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.OptBoolean.DEFAULT = o2;
        o0 = new api.com.fasterxml.jackson.annotation.OptBoolean[] {(api.com.fasterxml.jackson.annotation.OptBoolean) o0, (api.com.fasterxml.jackson.annotation.OptBoolean) o1, (api.com.fasterxml.jackson.annotation.OptBoolean) o2};
        api.com.fasterxml.jackson.annotation.OptBoolean.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** equals(Ljava/lang/Boolean;Ljava/lang/Boolean;)Z */
    public static int $equals(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
                case 5:
                    iA0 = ((api.java.lang.Boolean) arg1).$equals(arg2);
                    return iA0;
            }
        }
    }

    /** fromBoolean(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object fromBoolean(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.OptBoolean.DEFAULT;
                    return arg1;
                case 2:
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.annotation.OptBoolean.TRUE;
                    block = 5; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.annotation.OptBoolean.FALSE;
                case 5:
                    return arg1;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.OptBoolean.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.OptBoolean.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/OptBoolean; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.OptBoolean.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_OptBoolean$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.OptBoolean[].class);
        return o0;
    }

    /** asBoolean()Ljava/lang/Boolean; */
    public static Object asBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.OptBoolean.DEFAULT;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.OptBoolean.TRUE;
                    if (self != o0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Boolean.TRUE;
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.Boolean.FALSE;
                case 5:
                    return o0;
            }
        }
    }

    /** asPrimitive()Z */
    public static int asPrimitive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.OptBoolean.TRUE;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
