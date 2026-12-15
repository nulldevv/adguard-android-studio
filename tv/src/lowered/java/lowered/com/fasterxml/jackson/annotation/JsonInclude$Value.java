package lowered.com.fasterxml.jackson.annotation;

/** JsonInclude.java (com.fasterxml.jackson.annotation.JsonInclude$Value) */
public final class JsonInclude$Value {
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object EMPTY;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Class; */
    public Object _contentFilter;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public Object _contentInclusion;
    /** Ljava/lang/Class; */
    public Object _valueFilter;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public Object _valueInclusion;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
        o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(o1, o1, o2, o2);
        api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;Lcom/fasterxml/jackson/annotation/JsonInclude$Include;Ljava/lang/Class;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                case 2:
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion = arg1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                case 4:
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion = arg2;
                    iA1 = 0;
                    arg1 = null;
                    arg2 = api.java.lang.Void.class;
                    if (arg3 != arg2) { block = 6; continue; }
                case 5:
                    arg3 = arg1;
                case 6:
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter = arg3;
                    if (arg4 != arg2) { block = 8; continue; }
                case 7:
                    arg4 = arg1;
                case 8:
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter = arg4;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonInclude;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).value();
        o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).content();
        o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).valueFilter();
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).contentFilter();
        ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self).$init(o0, o1, o2, arg1);
        return;
    }

    /** construct(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (arg1 == o0) { block = 2; continue; }
                case 1:
                    if (arg1 != null) { block = 5; continue; }
                case 2:
                    if (arg2 == o0) { block = 6; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(arg1, arg2, o1, o1);
                    return o0;
                case 6:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    return arg1;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;Lcom/fasterxml/jackson/annotation/JsonInclude$Include;Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = api.java.lang.Void.class;
                    if (arg3 != o1) { block = 2; continue; }
                case 1:
                    arg3 = o0;
                case 2:
                    if (arg4 != o1) { block = 4; continue; }
                case 3:
                    arg4 = o0;
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (arg1 == o0) { block = 6; continue; }
                case 5:
                    if (arg1 != null) { block = 11; continue; }
                case 6:
                    if (arg2 == o0) { block = 8; continue; }
                case 7:
                    if (arg2 != null) { block = 11; continue; }
                case 8:
                    if (arg3 != null) { block = 11; continue; }
                case 9:
                    if (arg4 != null) { block = 11; continue; }
                case 10:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    return arg1;
                case 11:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(arg1, arg2, arg3, arg4);
                    return o0;
            }
        }
    }

    /** empty()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/annotation/JsonInclude;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).value();
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).content();
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o0 != o2) { block = 5; continue; }
                case 3:
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    return arg1;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).valueFilter();
                    i3 = 0;
                    o3 = null;
                    o4 = api.java.lang.Void.class;
                    if (o2 != o4) { block = 7; continue; }
                case 6:
                    o2 = o3;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude) arg1).contentFilter();
                    if (arg1 != o4) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o3 = arg1;
                case 10:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).$init(o0, o1, o2, o3);
                    return arg1;
            }
        }
    }

    /** merge(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).withOverrides(arg2);
                case 3:
                    return arg2;
            }
        }
    }

    /** mergeAll([Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object mergeAll(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o1).withOverrides(o3);
                case 6:
                    o1 = o3;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonInclude$Value.class);
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._valueInclusion;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    if (o2 != o3) { block = 11; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._contentInclusion;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    if (o2 != o3) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._valueFilter;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    if (o2 != o3) { block = 11; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._contentFilter;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    if (arg1 != o2) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i0 = i1;
                case 12:
                    return i0;
            }
        }
    }

    /** getContentFilter()Ljava/lang/Class; */
    public static Object getContentFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
        return o0;
    }

    /** getContentInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object getContentInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
        return o0;
    }

    /** getValueFilter()Ljava/lang/Class; */
    public static Object getValueFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
        return o0;
    }

    /** getValueInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Include; */
    public static Object getValueInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 << 2;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o0 != o1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    if (o0 != o1) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    return o0;
                case 5:
                    return self;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 80;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "JsonInclude.Value(value=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ",content=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    o2 = ".class";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ",valueFilter=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 2:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ",contentFilter=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** valueFor()Ljava/lang/Class; */
    public static Object valueFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude.class;
        return o0;
    }

    /** withContentFilter(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object withContentFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.Void.class;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.CUSTOM;
                    block = 5; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.construct(o1, o0, o2, arg1);
                    return arg1;
            }
        }
    }

    /** withContentInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object withContentInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(o1, arg1, o2, o3);
                case 3:
                    return o0;
            }
        }
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 22; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.EMPTY;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._valueInclusion;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._contentInclusion;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._valueFilter;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1)._contentFilter;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (o0 == o3) { block = 6; continue; }
                case 4:
                    o6 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o0 == o6) { block = 6; continue; }
                case 5:
                    i6 = i5;
                    block = 7; continue;
                case 6:
                    i6 = i4;
                case 7:
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    if (o1 == o7) { block = 10; continue; }
                case 8:
                    o8 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o1 == o8) { block = 10; continue; }
                case 9:
                    i8 = i5;
                    block = 11; continue;
                case 10:
                    i8 = i4;
                case 11:
                    o9 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    if (o2 != o9) { block = 13; continue; }
                case 12:
                    if (arg1 == o9) { block = 14; continue; }
                case 13:
                    i4 = i5;
                case 14:
                    if (i6 == 0) { block = 18; continue; }
                case 15:
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    o3 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).$init(o0, o1, o2, arg1);
                    return o3;
                case 17:
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o1).$init(o0, o7, o2, arg1);
                    return o1;
                case 18:
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(o3, o1, o2, arg1);
                    return o0;
                case 20:
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(o3, o7, o2, arg1);
                    return o0;
                case 22:
                    return self;
            }
        }
    }

    /** withValueFilter(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object withValueFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.lang.Void.class;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.CUSTOM;
                    block = 5; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    arg1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.construct(o0, o1, arg1, o2);
                    return arg1;
            }
        }
    }

    /** withValueInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Include;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object withValueInclusion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueInclusion;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.$allocate();
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentInclusion;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._valueFilter;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) self)._contentFilter;
                    ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o0).$init(arg1, o1, o2, o3);
                case 3:
                    return o0;
            }
        }
    }
}
