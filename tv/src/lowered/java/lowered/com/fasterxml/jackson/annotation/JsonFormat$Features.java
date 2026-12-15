package lowered.com.fasterxml.jackson.annotation;

/** JsonFormat.java (com.fasterxml.jackson.annotation.JsonFormat$Features) */
public final class JsonFormat$Features {
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object EMPTY;
    public int _disabled;
    public int _enabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o0).$init(i1, i1);
        api.com.fasterxml.jackson.annotation.JsonFormat$Features.EMPTY = o0;
        return;
    }

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled = arg2;
        return;
    }

    /** construct(Lcom/fasterxml/jackson/annotation/JsonFormat;)Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object construct(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).with();
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).without();
        arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.construct(o0, arg1);
        return arg1;
    }

    /** construct([Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;[Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object construct$2(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    i4 = 1;
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o5 = ((Object[]) arg1)[i2];
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i4 = i4 << i5;
                    i3 = i3 | i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i1;
                case 4:
                    if (i1 >= iA0) { block = 6; continue; }
                case 5:
                    o2 = ((Object[]) arg2)[i1];
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = i4 << i2;
                    i0 = i0 | i2;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1).$init(i3, i0);
                    return arg1;
            }
        }
    }

    /** empty()Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.EMPTY;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Object) self).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFormat$Features.class);
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1)._enabled;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    if (i2 != i3) { block = 9; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1)._disabled;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    if (iA1 != i2) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }

    /** get(Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Ljava/lang/Boolean; */
    public static Object get(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = i0 << iA1;
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    i0 = i0 & iA1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
        i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.EMPTY;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    o0 = "EMPTY";
                    return o0;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o1 = "(enabled=0x%x,disabled=0x%x)";
                    o0 = api.java.lang.String.format(o1, o0);
                    return o0;
            }
        }
    }

    /** with([Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i4 = 1;
                    i3 = i4 << i3;
                    i0 = i0 | i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.$allocate();
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1).$init(i0, i1);
                case 6:
                    return arg1;
            }
        }
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonFormat$Features;)Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1)._disabled;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1)._enabled;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    if (i2 != 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    iA1 = ~i0;
                    iA1 = iA1 & i2;
                    iA1 = iA1 | i1;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    i1 = ~i1;
                    i1 = i1 & i3;
                    i0 = i0 | i1;
                    if (iA1 != i2) { block = 11; continue; }
                case 9:
                    if (i0 != i3) { block = 11; continue; }
                case 10:
                    return self;
                case 11:
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o1).$init(iA1, i0);
                    return o1;
            }
        }
    }

    /** without([Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object without(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i4 = 1;
                    i3 = i4 << i3;
                    i0 = i0 | i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._disabled;
                    if (i0 != iA1) { block = 5; continue; }
                case 4:
                    arg1 = self;
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.$allocate();
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) self)._enabled;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) arg1).$init(i1, i0);
                case 6:
                    return arg1;
            }
        }
    }
}
