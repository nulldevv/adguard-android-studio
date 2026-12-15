package lowered.com.fasterxml.jackson.annotation;

/** JsonFormat.java (com.fasterxml.jackson.annotation.JsonFormat$Value) */
public final class JsonFormat$Value {
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object EMPTY;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public Object _features;
    /** Ljava/lang/Boolean; */
    public Object _lenient;
    /** Ljava/util/Locale; */
    public Object _locale;
    public String _pattern;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public Object _shape;
    /** Ljava/util/TimeZone; */
    public transient Object _timezone;
    public String _timezoneStr;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init();
        api.com.fasterxml.jackson.annotation.JsonFormat$Value.EMPTY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
        o5 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
        i6 = 0;
        o6 = null;
        o1 = "";
        o3 = "";
        o4 = "";
        o0 = self;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonFormat;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).pattern();
        o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).shape();
        o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).locale();
        o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).timezone();
        o5 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.construct(arg1);
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat) arg1).lenient();
        o6 = ((api.com.fasterxml.jackson.annotation.OptBoolean) arg1).asBoolean();
        o0 = self;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/lang/String;Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/lang/String;Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;Ljava/lang/Boolean;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i2 = 0, i4 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = arg4;
                    i2 = 0;
                    o2 = null;
                    o3 = "##default";
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i4 = ((api.java.lang.String) arg3).length();
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    i4 = ((api.java.lang.String) o3).$equals(o0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o4 = api.java.util.Locale.$allocate();
                    ((api.java.util.Locale) o4).$init(o0);
                    o8 = o4;
                    block = 6; continue;
                case 5:
                    o8 = o2;
                case 6:
                    if (o1 == null) { block = 11; continue; }
                case 7:
                    i0 = ((api.java.lang.String) arg4).length();
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    i0 = ((api.java.lang.String) o3).$equals(o1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o9 = o1;
                    block = 12; continue;
                case 11:
                    o9 = o2;
                case 12:
                    i10 = 0;
                    o10 = null;
                    o5 = self;
                    o6 = arg1;
                    o7 = arg2;
                    o11 = arg5;
                    o12 = arg6;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o5).$init(o6, o7, o8, o9, o10, o11, o12);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/util/Locale;Ljava/lang/String;Ljava/util/TimeZone;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i7 = 0;
        i7 = 0;
        o7 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/util/Locale;Ljava/lang/String;Ljava/util/TimeZone;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;Ljava/lang/Boolean;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern = arg1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                case 4:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape = arg2;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale = arg3;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone = arg5;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr = arg4;
                    if (arg6 != null) { block = 6; continue; }
                case 5:
                    arg6 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
                case 6:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features = arg6;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient = arg7;
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init$2(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;Ljava/util/Locale;Ljava/util/TimeZone;Lcom/fasterxml/jackson/annotation/JsonFormat$Features;Ljava/lang/Boolean;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern = arg1;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    arg2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                case 4:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape = arg2;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale = arg3;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone = arg4;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr = arg1;
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    arg5 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
                case 6:
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features = arg5;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient = arg6;
                    return;
            }
        }
    }

    /** _equal(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int _equal(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                case 3:
                    return i0;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    return iA0;
            }
        }
    }

    /** empty()Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.EMPTY;
        return o0;
    }

    /** forLeniency(Z)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object forLeniency(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
        o7 = api.java.lang.Boolean.valueOf(arg1);
        o1 = "";
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** forPattern(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object forPattern(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
        i7 = 0;
        o7 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        o1 = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** forShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object forShape(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Features.empty();
        i7 = 0;
        o7 = null;
        o1 = "";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o8;
        o2 = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** from(Lcom/fasterxml/jackson/annotation/JsonFormat;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.EMPTY;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** merge(Lcom/fasterxml/jackson/annotation/JsonFormat$Value;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).withOverrides(arg2);
                case 3:
                    return arg2;
            }
        }
    }

    /** mergeAll([Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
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
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).withOverrides(o3);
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
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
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
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFormat$Value.class);
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._shape;
                    if (o2 != o3) { block = 17; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._features;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o2).$equals(o3);
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    block = 17; continue;
                case 9:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._lenient;
                    i2 = api.com.fasterxml.jackson.annotation.JsonFormat$Value._equal(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._timezoneStr;
                    i2 = api.com.fasterxml.jackson.annotation.JsonFormat$Value._equal(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._pattern;
                    i2 = api.com.fasterxml.jackson.annotation.JsonFormat$Value._equal(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._timezone;
                    i2 = api.com.fasterxml.jackson.annotation.JsonFormat$Value._equal(o2, o3);
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._locale;
                    iA1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value._equal(o2, arg1);
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i0 = i1;
                case 16:
                    return i0;
                case 17:
                    return i1;
            }
        }
    }

    /** getFeature(Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Ljava/lang/Boolean; */
    public static Object getFeature(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o0).get(arg1);
        return arg1;
    }

    /** getFeatures()Lcom/fasterxml/jackson/annotation/JsonFormat$Features; */
    public static Object getFeatures(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        return o0;
    }

    /** getLenient()Ljava/lang/Boolean; */
    public static Object getLenient(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        return o0;
    }

    /** getLocale()Ljava/util/Locale; */
    public static Object getLocale(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
        return o0;
    }

    /** getPattern()Ljava/lang/String; */
    public static Object getPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
        return o0;
    }

    /** getShape()Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object getShape(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
        return o0;
    }

    /** getTimeZone()Ljava/util/TimeZone; */
    public static Object getTimeZone(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    o0 = api.java.util.TimeZone.getTimeZone(o0);
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone = o0;
                case 4:
                    return o0;
            }
        }
    }

    /** hasLenient()Z */
    public static int hasLenient(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    if (o0 == null) { block = 2; continue; }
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

    /** hasLocale()Z */
    public static int hasLocale(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    if (o0 == null) { block = 2; continue; }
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

    /** hasPattern()Z */
    public static int hasPattern(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** hasShape()Z */
    public static int hasShape(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                    if (o0 == o1) { block = 2; continue; }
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

    /** hasTimeZone()Z */
    public static int hasTimeZone(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 ^ i1;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.Boolean) o1).$hashCode();
                    i0 = i0 ^ i1;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.util.Locale) o1).$hashCode();
                    i0 = i0 + i1;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o1).$hashCode();
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** isLenient()Z */
    public static int isLenient(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.java.lang.Boolean.TRUE;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        i0 = ((api.java.lang.Boolean) o0).$equals(o1);
        return i0;
    }

    /** timeZoneAsString()Ljava/lang/String; */
    public static Object timeZoneAsString(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.util.TimeZone) o0).getID();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
        o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
        o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5};
        o1 = "JsonFormat.Value(pattern=%s,shape=%s,lenient=%s,locale=%s,timezone=%s,features=%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** valueFor()Ljava/lang/Class; */
    public static Object valueFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat.class;
        return o0;
    }

    /** withFeature(Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withFeature(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    arg1 = new api.com.fasterxml.jackson.annotation.JsonFormat$Feature[] {(api.com.fasterxml.jackson.annotation.JsonFormat$Feature) arg1};
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o0).with(arg1);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    if (o7 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o8 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                case 3:
                    return arg1;
            }
        }
    }

    /** withLenient(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withLenient(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    o1 = o0;
                    o8 = arg1;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }

    /** withLocale(Ljava/util/Locale;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withLocale(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
        o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
        o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
        o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        o0 = o8;
        o3 = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 27; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.EMPTY;
                    if (arg1 == o0) { block = 27; continue; }
                case 2:
                    if (arg1 != self) { block = 4; continue; }
                case 3:
                    block = 27; continue;
                case 4:
                    if (self != o0) { block = 6; continue; }
                case 5:
                    return arg1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._pattern;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = o0;
                    block = 11; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    block = 9; continue;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._shape;
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                    if (o0 != o1) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                case 13:
                    o3 = o0;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._locale;
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                case 15:
                    o4 = o0;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    if (o0 != null) { block = 18; continue; }
                case 16:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._features;
                case 17:
                    o7 = o0;
                    block = 19; continue;
                case 18:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._features;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o0).withOverrides(o1);
                    block = 17; continue;
                case 19:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._lenient;
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                case 21:
                    o8 = o0;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._timezoneStr;
                    if (o0 == null) { block = 25; continue; }
                case 22:
                    i1 = ((api.java.lang.String) o0).isEmpty();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1)._timezone;
                    o6 = arg1;
                    o5 = o0;
                    block = 26; continue;
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o5 = arg1;
                    o6 = o0;
                case 26:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return arg1;
                case 27:
                    return self;
            }
        }
    }

    /** withPattern(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withPattern(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
        o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
        o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
        o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        o0 = o8;
        o1 = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withShape(Lcom/fasterxml/jackson/annotation/JsonFormat$Shape;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withShape(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    o8 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    o1 = o0;
                    o3 = arg1;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }

    /** withTimeZone(Ljava/util/TimeZone;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withTimeZone(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i4 = 0;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
        o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
        o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
        o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
        i4 = 0;
        o4 = null;
        o0 = o8;
        o5 = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withoutFeature(Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object withoutFeature(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    arg1 = new api.com.fasterxml.jackson.annotation.JsonFormat$Feature[] {(api.com.fasterxml.jackson.annotation.JsonFormat$Feature) arg1};
                    o7 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Features) o0).without(arg1);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._features;
                    if (o7 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = self;
                    block = 3; continue;
                case 2:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.$allocate();
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._pattern;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._shape;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._locale;
                    o5 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezoneStr;
                    o6 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._timezone;
                    o8 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) self)._lenient;
                    o1 = arg1;
                    ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                case 3:
                    return arg1;
            }
        }
    }
}
