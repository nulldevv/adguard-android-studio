package lowered.com.fasterxml.jackson.annotation;

/** JsonAutoDetect.java (com.fasterxml.jackson.annotation.JsonAutoDetect$Value) */
public final class JsonAutoDetect$Value {
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object DEFAULT_FIELD_VISIBILITY;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object NO_OVERRIDES;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _creatorVisibility;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _fieldVisibility;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _getterVisibility;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _isGetterVisibility;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public Object _setterVisibility;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PUBLIC_ONLY;
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.DEFAULT_FIELD_VISIBILITY = o5;
        o6 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.$allocate();
        o4 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.ANY;
        o0 = o6;
        o1 = o5;
        o2 = o5;
        o3 = o5;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) o0).$init(o1, o2, o3, o4, o5);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.DEFAULT = o6;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.$allocate();
        o12 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
        o7 = o0;
        o8 = o12;
        o9 = o12;
        o10 = o12;
        o11 = o12;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) o7).$init(o8, o9, o10, o11, o12);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.NO_OVERRIDES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility = arg1;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility = arg2;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility = arg3;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility = arg4;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility = arg5;
        return;
    }

    /** _equals(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Z */
    public static int _equals(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._fieldVisibility;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg2)._fieldVisibility;
                    if (o0 != o1) { block = 6; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._getterVisibility;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg2)._getterVisibility;
                    if (o0 != o1) { block = 6; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._isGetterVisibility;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg2)._isGetterVisibility;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._setterVisibility;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg2)._setterVisibility;
                    if (o0 != o1) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._creatorVisibility;
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg2)._creatorVisibility;
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return iA0;
            }
        }
    }

    /** _predefined(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object _predefined(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.DEFAULT_FIELD_VISIBILITY;
                    if (arg1 != o0) { block = 6; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.DEFAULT;
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._getterVisibility;
                    if (arg2 != o0) { block = 12; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._isGetterVisibility;
                    if (arg3 != arg2) { block = 12; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._setterVisibility;
                    if (arg4 != arg2) { block = 12; continue; }
                case 4:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._creatorVisibility;
                    if (arg5 != arg2) { block = 12; continue; }
                case 5:
                    return arg1;
                case 6:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (arg1 != o0) { block = 12; continue; }
                case 7:
                    if (arg2 != o0) { block = 12; continue; }
                case 8:
                    if (arg3 != o0) { block = 12; continue; }
                case 9:
                    if (arg4 != o0) { block = 12; continue; }
                case 10:
                    if (arg5 != o0) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.NO_OVERRIDES;
                    return arg1;
                case 12:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object construct(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value._predefined(arg1, arg2, arg3, arg4, arg5);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.$allocate();
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) o1).$init(o2, o3, o4, o5, o6);
                case 2:
                    return o0;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/annotation/PropertyAccessor;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object construct$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$PropertyAccessor;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o1)[iA0];
                    i1 = 1;
                    if (iA0 == i1) { block = 14; continue; }
                case 1:
                    i1 = 2;
                    if (iA0 == i1) { block = 13; continue; }
                case 2:
                    i1 = 3;
                    if (iA0 == i1) { block = 12; continue; }
                case 3:
                    i1 = 4;
                    if (iA0 == i1) { block = 11; continue; }
                case 4:
                    i1 = 6;
                    if (iA0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 7;
                    if (iA0 == i1) { block = 9; continue; }
                case 6:
                    arg1 = o0;
                    arg2 = arg1;
                case 7:
                    o1 = arg2;
                case 8:
                    o2 = o1;
                    block = 15; continue;
                case 9:
                    arg1 = arg2;
                    o0 = arg1;
                    o1 = o0;
                    block = 8; continue;
                case 10:
                    o1 = arg2;
                    arg1 = o0;
                    arg2 = arg1;
                    o2 = arg2;
                    block = 15; continue;
                case 11:
                    arg1 = arg2;
                    arg2 = o0;
                    block = 7; continue;
                case 12:
                    arg1 = o0;
                    o1 = arg1;
                    o2 = o1;
                    o0 = arg2;
                    arg2 = o2;
                    block = 15; continue;
                case 13:
                    arg1 = o0;
                    o1 = arg1;
                    block = 8; continue;
                case 14:
                    o2 = arg2;
                    arg1 = o0;
                    arg2 = arg1;
                    o1 = arg2;
                case 15:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(arg2, o0, arg1, o1, o2);
                    return arg1;
            }
        }
    }

    /** defaultVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object defaultVisibility() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.DEFAULT;
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/annotation/JsonAutoDetect;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).fieldVisibility();
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).getterVisibility();
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).isGetterVisibility();
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).setterVisibility();
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect) arg1).creatorVisibility();
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, o1, o2, o3, arg1);
        return arg1;
    }

    /** merge(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1).withOverrides(arg2);
                case 3:
                    return arg2;
            }
        }
    }

    /** noOverrides()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object noOverrides() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.NO_OVERRIDES;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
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
                    if (o2 != o3) { block = 7; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.class);
                    iA1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value._equals(self, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i1;
                case 8:
                    return i0;
            }
        }
    }

    /** getCreatorVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object getCreatorVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        return o0;
    }

    /** getFieldVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object getFieldVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        return o0;
    }

    /** getGetterVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object getGetterVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        return o0;
    }

    /** getIsGetterVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object getIsGetterVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        return o0;
    }

    /** getSetterVisibility()Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object getSetterVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        i0 = ((api.java.lang.Enum) o0).ordinal();
        i0 = i0 + 1;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        i1 = ((api.java.lang.Enum) o1).ordinal();
        i1 = i1 * 3;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        i2 = ((api.java.lang.Enum) o2).ordinal();
        i2 = i2 * 7;
        i1 = i1 - i2;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        i2 = ((api.java.lang.Enum) o2).ordinal();
        i2 = i2 * 11;
        i1 = i1 + i2;
        i0 = i0 ^ i1;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        i1 = ((api.java.lang.Enum) o1).ordinal();
        i1 = i1 * 13;
        i0 = i0 ^ i1;
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value._predefined(o0, o1, o2, o3, o4);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = self;
                case 2:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        o4 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
        o1 = "JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** valueFor()Ljava/lang/Class; */
    public static Object valueFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect.class;
        return o0;
    }

    /** withCreatorVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withCreatorVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, o1, o2, o3, arg1);
        return arg1;
    }

    /** withFieldVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withFieldVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(arg1, o0, o1, o2, o3);
        return arg1;
    }

    /** withGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withGetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, arg1, o1, o2, o3);
        return arg1;
    }

    /** withIsGetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withIsGetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, o1, arg1, o2, o3);
        return arg1;
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 17; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.NO_OVERRIDES;
                    if (arg1 == o0) { block = 17; continue; }
                case 2:
                    if (arg1 != self) { block = 4; continue; }
                case 3:
                    block = 17; continue;
                case 4:
                    i0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value._equals(self, arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._fieldVisibility;
                    o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._getterVisibility;
                    if (o2 != o1) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
                case 10:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._isGetterVisibility;
                    if (o3 != o1) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
                case 12:
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._setterVisibility;
                    if (o4 != o1) { block = 14; continue; }
                case 13:
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._setterVisibility;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) arg1)._creatorVisibility;
                    if (arg1 != o1) { block = 16; continue; }
                case 15:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
                case 16:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, o2, o3, o4, arg1);
                    return arg1;
                case 17:
                    return self;
            }
        }
    }

    /** withSetterVisibility(Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Value; */
    public static Object withSetterVisibility(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._fieldVisibility;
        o1 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._getterVisibility;
        o2 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._isGetterVisibility;
        o3 = ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value) self)._creatorVisibility;
        arg1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Value.construct(o0, o1, o2, arg1, o3);
        return arg1;
    }
}
