package lowered.com.fasterxml.jackson.annotation;

/** JsonIgnoreProperties.java (com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) */
public final class JsonIgnoreProperties$Value {
    /** Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object EMPTY;
    public static final long serialVersionUID = 1L;
    public boolean _allowGetters;
    public boolean _allowSetters;
    public boolean _ignoreUnknown;
    /** Ljava/util/Set; */
    public Object _ignored;
    public boolean _merge;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o6 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.$allocate();
        o1 = api.java.util.Collections.emptySet();
        i4 = 0;
        o4 = null;
        i5 = 1;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = o6;
        ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).$init(o1, i2, i3, i4, i5);
        api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY = o6;
        return;
    }

    /** <init>(Ljava/util/Set;ZZZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.util.Collections.emptySet();
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored = arg1;
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown = arg2;
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters = arg3;
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters = arg4;
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge = arg5;
                    return;
            }
        }
    }

    /** _asSet([Ljava/lang/String;)Ljava/util/Set; */
    public static Object _asSet(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.java.util.HashSet.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.HashSet) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.java.util.Set) o0).add(o3);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return o0;
                case 7:
                    arg1 = api.java.util.Collections.emptySet();
                    return arg1;
            }
        }
    }

    /** _empty(Ljava/util/Set;ZZZZ)Z */
    public static int _empty(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0)._ignoreUnknown;
                    i2 = 0;
                    o2 = null;
                    if (arg2 != i1) { block = 7; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0)._allowGetters;
                    if (arg3 != arg2) { block = 7; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0)._allowSetters;
                    if (arg4 != arg2) { block = 7; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0)._merge;
                    if (arg5 != arg2) { block = 7; continue; }
                case 4:
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA0 = ((api.java.util.Set) arg1).size();
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** _equals(Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;)Z */
    public static int _equals(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._ignoreUnknown;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg2)._ignoreUnknown;
                    if (i0 != i1) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._merge;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg2)._merge;
                    if (i0 != i1) { block = 6; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._allowGetters;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg2)._allowGetters;
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._allowSetters;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg2)._allowSetters;
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._ignored;
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg2)._ignored;
                    iA0 = ((api.java.util.Set) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 6; continue; }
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

    /** _merge(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set; */
    public static Object _merge(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    i0 = ((api.java.util.Set) arg2).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.java.util.HashSet.$allocate();
                    i1 = ((api.java.util.Set) arg1).size();
                    i2 = ((api.java.util.Set) arg2).size();
                    i1 = i1 + i2;
                    ((api.java.util.HashSet) o0).$init(i1);
                    ((api.java.util.AbstractCollection) o0).addAll(arg1);
                    ((api.java.util.AbstractCollection) o0).addAll(arg2);
                    return o0;
            }
        }
    }

    /** construct(Ljava/util/Set;ZZZZ)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object construct(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._empty(arg1, arg2, arg3, arg4, arg5);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    return arg1;
                case 2:
                    o6 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.$allocate();
                    o0 = o6;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).$init(o1, i2, i3, i4, i5);
                    return o6;
            }
        }
    }

    /** empty()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
        return o0;
    }

    /** forIgnoreUnknown(Z)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object forIgnoreUnknown(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    oA0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) oA0).withIgnoreUnknown();
                    block = 3; continue;
                case 2:
                    oA0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    oA0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) oA0).withoutIgnoreUnknown();
                case 3:
                    return oA0;
            }
        }
    }

    /** forIgnoredProperties(Ljava/util/Set;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object forIgnoredProperties(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
        arg1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).withIgnored(arg1);
        return arg1;
    }

    /** forIgnoredProperties([Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object forIgnoredProperties$2(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._asSet(arg1);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).withIgnored(arg1);
                    return arg1;
            }
        }
    }

    /** from(Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties) arg1).value();
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._asSet(o0);
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties) arg1).ignoreUnknown();
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties) arg1).allowGetters();
                    iA0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties) arg1).allowSetters();
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i2, iA0, i3);
                    return arg1;
            }
        }
    }

    /** merge(Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1).withOverrides(arg2);
                case 3:
                    return arg2;
            }
        }
    }

    /** mergeAll([Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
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
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o1).withOverrides(o3);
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
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.class);
                    iA1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._equals(self, arg1);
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

    /** findIgnoredForDeserialization()Ljava/util/Set; */
    public static Object findIgnoredForDeserialization(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    return o0;
            }
        }
    }

    /** findIgnoredForSerialization()Ljava/util/Set; */
    public static Object findIgnoredForSerialization(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    return o0;
            }
        }
    }

    /** getAllowGetters()Z */
    public static int getAllowGetters(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
        return i0;
    }

    /** getAllowSetters()Z */
    public static int getAllowSetters(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
        return i0;
    }

    /** getIgnoreUnknown()Z */
    public static int getIgnoreUnknown(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
        return i0;
    }

    /** getIgnored()Ljava/util/Set; */
    public static Object getIgnored(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
        return o0;
    }

    /** getMerge()Z */
    public static int getMerge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i0 = ((api.java.util.Set) o0).size();
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = -3;
                case 3:
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 3;
                    block = 6; continue;
                case 5:
                    i1 = -7;
                case 6:
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = 7;
                    block = 9; continue;
                case 8:
                    i1 = -11;
                case 9:
                    i0 = i0 + i1;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i1 = 11;
                    block = 12; continue;
                case 11:
                    i1 = -13;
                case 12:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    i0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._empty(o0, i1, i2, i3, i4);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    return o0;
                case 2:
                    return self;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
        i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
        o1 = api.java.lang.Boolean.valueOf(i1);
        i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
        o2 = api.java.lang.Boolean.valueOf(i2);
        i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
        o3 = api.java.lang.Boolean.valueOf(i3);
        i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
        o4 = api.java.lang.Boolean.valueOf(i4);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
        o1 = "JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** valueFor()Ljava/lang/Class; */
    public static Object valueFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties.class;
        return o0;
    }

    /** withAllowGetters()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withAllowGetters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    i4 = 1;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i4, i2, i3);
                case 3:
                    return o0;
            }
        }
    }

    /** withAllowSetters()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withAllowSetters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i3 = 1;
                    i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i2, i3, i4);
                case 3:
                    return o0;
            }
        }
    }

    /** withIgnoreUnknown()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withIgnoreUnknown(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    i4 = 1;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i4, i1, i2, i3);
                case 3:
                    return o0;
            }
        }
    }

    /** withIgnored(Ljava/util/Set;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withIgnored(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
        i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
        i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
        i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
        arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(arg1, i0, i1, i2, i3);
        return arg1;
    }

    /** withIgnored([Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withIgnored$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._asSet(arg1);
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
        i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
        i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
        i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
        arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(arg1, i0, i1, i2, i3);
        return arg1;
    }

    /** withMerge()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withMerge(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i4 = 1;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i2, i3, i4);
                case 3:
                    return o0;
            }
        }
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value;)Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 21; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.EMPTY;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 21; continue;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._merge;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    i0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._equals(self, arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return self;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._ignored;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value._merge(o0, o1);
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != 0) { block = 11; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._ignoreUnknown;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = i3;
                case 12:
                    i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    if (i4 != 0) { block = 16; continue; }
                case 13:
                    i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._allowGetters;
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i4 = i2;
                    block = 17; continue;
                case 16:
                    i4 = i3;
                case 17:
                    i5 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    if (i5 != 0) { block = 19; continue; }
                case 18:
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) arg1)._allowSetters;
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    i2 = i3;
                case 20:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i4, i2, i3);
                    return arg1;
                case 21:
                    return self;
            }
        }
    }

    /** withoutAllowGetters()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withoutAllowGetters(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    i4 = 0;
                    o4 = null;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i4, i2, i3);
                case 3:
                    return o0;
            }
        }
    }

    /** withoutAllowSetters()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withoutAllowSetters(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i3 = 0;
                    o3 = null;
                    i4 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i2, i3, i4);
                case 3:
                    return o0;
            }
        }
    }

    /** withoutIgnoreUnknown()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withoutIgnoreUnknown(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    i4 = 0;
                    o4 = null;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i4, i1, i2, i3);
                case 3:
                    return o0;
            }
        }
    }

    /** withoutIgnored()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withoutIgnored(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
        i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
        i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
        i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
        i4 = 0;
        o4 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o4, i0, i1, i2, i3);
        return o0;
    }

    /** withoutMerge()Lcom/fasterxml/jackson/annotation/JsonIgnoreProperties$Value; */
    public static Object withoutMerge(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._merge;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignored;
                    i1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._ignoreUnknown;
                    i2 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowGetters;
                    i3 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) self)._allowSetters;
                    i4 = 0;
                    o4 = null;
                    o0 = api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value.construct(o0, i1, i2, i3, i4);
                case 3:
                    return o0;
            }
        }
    }
}
