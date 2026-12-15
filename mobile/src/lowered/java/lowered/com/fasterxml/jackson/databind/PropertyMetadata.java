package lowered.com.fasterxml.jackson.databind;

/** PropertyMetadata.java (com.fasterxml.jackson.databind.PropertyMetadata) */
public final class PropertyMetadata {
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object STD_OPTIONAL;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object STD_REQUIRED;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object STD_REQUIRED_OR_OPTIONAL;
    public static final long serialVersionUID = -1L;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public Object _contentNulls;
    public String _defaultValue;
    public String _description;
    /** Ljava/lang/Integer; */
    public Object _index;
    /** Lcom/fasterxml/jackson/databind/PropertyMetadata$MergeInfo; */
    public transient Object _mergeInfo;
    /** Ljava/lang/Boolean; */
    public Object _required;
    /** Lcom/fasterxml/jackson/annotation/Nulls; */
    public Object _valueNulls;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o1 = api.java.lang.Boolean.TRUE;
        i6 = 0;
        o6 = null;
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
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED = o8;
        o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o10 = api.java.lang.Boolean.FALSE;
        i15 = 0;
        o15 = null;
        i16 = 0;
        o16 = null;
        i11 = 0;
        o11 = null;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o9 = o0;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o9).$init(o10, o11, o12, o13, o14, o15, o16);
        api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL = o0;
        o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        i8 = 0;
        o8 = null;
        o1 = o0;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/fasterxml/jackson/databind/PropertyMetadata$MergeInfo;Lcom/fasterxml/jackson/annotation/Nulls;Lcom/fasterxml/jackson/annotation/Nulls;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required = arg1;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description = arg2;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index = arg3;
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.String) arg4).isEmpty();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA4 = 0;
                    arg4 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue = arg4;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo = arg5;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls = arg6;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls = arg7;
                    return;
            }
        }
    }

    /** construct(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object construct(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 10; continue; }
                case 1:
                    if (arg3 != null) { block = 10; continue; }
                case 2:
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                    return arg1;
                case 6:
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    block = 9; continue;
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 9:
                    return arg1;
                case 10:
                    o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** construct(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object construct$2(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 8; continue; }
                case 1:
                    if (arg3 != null) { block = 8; continue; }
                case 2:
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    oA0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    block = 7; continue;
                case 6:
                    oA0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 7:
                    return oA0;
                case 8:
                    o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
                    o1 = api.java.lang.Boolean.valueOf(arg1);
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = o8;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return o8;
            }
        }
    }

    /** getContentNulls()Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object getContentNulls(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
        return o0;
    }

    /** getDefaultValue()Ljava/lang/String; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
        return o0;
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
        return o0;
    }

    /** getIndex()Ljava/lang/Integer; */
    public static Object getIndex(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
        return o0;
    }

    /** getMergeInfo()Lcom/fasterxml/jackson/databind/PropertyMetadata$MergeInfo; */
    public static Object getMergeInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
        return o0;
    }

    /** getRequired()Ljava/lang/Boolean; */
    public static Object getRequired(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
        return o0;
    }

    /** getValueNulls()Lcom/fasterxml/jackson/annotation/Nulls; */
    public static Object getValueNulls(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
        return o0;
    }

    /** hasDefaultValue()Z */
    public static int hasDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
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

    /** hasIndex()Z */
    public static int hasIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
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

    /** isRequired()Z */
    public static int isRequired(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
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

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
                    if (o0 != null) { block = 12; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
                    if (o0 != null) { block = 12; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
                    if (o0 != null) { block = 12; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
                    if (o0 != null) { block = 12; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
                    if (o0 != null) { block = 12; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
                    if (o0 != null) { block = 12; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
                    return o0;
                case 8:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
                    block = 11; continue;
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                case 11:
                    return o0;
                case 12:
                    return self;
            }
        }
    }

    /** withDefaultValue(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withDefaultValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o4 = arg1;
                    block = 9; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    return self;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
                    o3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
                    o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
                    o0 = arg1;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    return arg1;
            }
        }
    }

    /** withDescription(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
        o3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
        o4 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
        o5 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
        o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
        o7 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
        o0 = o8;
        o2 = arg1;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withIndex(Ljava/lang/Integer;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
        o2 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
        o4 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
        o5 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
        o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
        o7 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
        o0 = o8;
        o3 = arg1;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withMergeInfo(Lcom/fasterxml/jackson/databind/PropertyMetadata$MergeInfo;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withMergeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
        o2 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
        o3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
        o4 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
        o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
        o7 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
        o0 = o8;
        o5 = arg1;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withNulls(Lcom/fasterxml/jackson/annotation/Nulls;Lcom/fasterxml/jackson/annotation/Nulls;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withNulls(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
        o2 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
        o3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
        o4 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
        o5 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
        o0 = o8;
        o6 = arg1;
        o7 = arg2;
        ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** withRequired(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object withRequired(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._required;
                    i0 = ((api.java.lang.Boolean) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._description;
                    o4 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._index;
                    o5 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._defaultValue;
                    o6 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._mergeInfo;
                    o7 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._valueNulls;
                    o8 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) self)._contentNulls;
                    o1 = o0;
                    o2 = arg1;
                    ((api.com.fasterxml.jackson.databind.PropertyMetadata) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }
}
