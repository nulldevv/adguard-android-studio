package lowered.com.fasterxml.jackson.core.filter;

/** FilteringGeneratorDelegate.java (com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) */
public final class FilteringGeneratorDelegate {
    public boolean _allowMultipleMatches;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public Object _filterContext;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public Object _inclusion;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object _itemFilter;
    public int _matchCount;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object rootFilter;

    /** <init>(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/core/filter/TokenFilter;Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).$init(arg1, i0);
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self).rootFilter = arg2;
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = arg2;
        arg1 = api.com.fasterxml.jackson.core.filter.TokenFilterContext.createRootContext(arg2);
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion = arg3;
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._allowMultipleMatches = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/core/filter/TokenFilter;ZZ)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    block = 3; continue;
                case 2:
                    oA3 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL;
                case 3:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self).$init(arg1, arg2, oA3, arg4);
                    return;
            }
        }
    }

    /** _checkBinaryWrite()Z */
    public static int _checkBinaryWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i3 = 1;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeBinary();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    return i3;
                case 6:
                    return i1;
            }
        }
    }

    /** _checkParentPath()V */
    public static void _checkParentPath(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath(i0);
        return;
    }

    /** _checkParentPath(Z)V */
    public static void _checkParentPath$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._matchCount;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._matchCount = i0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).writePath(o1);
                    block = 6; continue;
                case 4:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).ensureFieldNameWritten(o1);
                case 6:
                    if (arg1 == 0) { block = 9; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._allowMultipleMatches;
                    if (arg1 != 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) oA1).skipParentChecks();
                case 9:
                    return;
            }
        }
    }

    /** _checkPropertyParentPath()V */
    public static void _checkPropertyParentPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._matchCount;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._matchCount = i0;
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).writePath(o1);
                    block = 4; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).ensureFieldNameWritten(o1);
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._allowMultipleMatches;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).skipParentChecks();
                case 6:
                    return;
            }
        }
    }

    /** _checkRawValueWrite()Z */
    public static int _checkRawValueWrite(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i3 = 1;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    return i3;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeRawValue();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    return i3;
                case 6:
                    return i1;
            }
        }
    }

    /** getFilter()Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object getFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self).rootFilter;
        return o0;
    }

    /** getFilterContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getFilterContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
        return o0;
    }

    /** getMatchCount()I */
    public static int getMatchCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._matchCount;
        return i0;
    }

    /** getOutputContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getOutputContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
        return o0;
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/InputStream;I)I */
    public static int writeBinary(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkBinaryWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeBinary(arg1, arg2, arg3);
                    return iA1;
                case 2:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** writeBinary(Lcom/fasterxml/jackson/core/Base64Variant;[BII)V */
    public static void writeBinary$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkBinaryWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeBinary(arg1, arg2, arg3, arg4);
                case 2:
                    return;
            }
        }
    }

    /** writeBoolean(Z)V */
    public static void writeBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeBoolean(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeBoolean(arg1);
                    return;
            }
        }
    }

    /** writeEndArray()V */
    public static void writeEndArray(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).closeArray(o1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).getFilter();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 2:
                    return;
            }
        }
    }

    /** writeEndObject()V */
    public static void writeEndObject(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).closeObject(o1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).getFilter();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 2:
                    return;
            }
        }
    }

    /** writeFieldId(J)V */
    public static void writeFieldId(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.$toString(arg1);
        ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self).writeFieldName(oA1);
        return;
    }

    /** writeFieldName(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeFieldName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).setFieldName(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = arg1;
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeFieldName$2(arg1);
                    return;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeProperty(arg1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = arg1;
                    if (arg1 != o1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkPropertyParentPath();
                case 6:
                    return;
            }
        }
    }

    /** writeFieldName(Ljava/lang/String;)V */
    public static void writeFieldName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).setFieldName(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = arg1;
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeFieldName(arg1);
                    return;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeProperty(arg1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = arg1;
                    if (arg1 != o1) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkPropertyParentPath();
                case 6:
                    return;
            }
        }
    }

    /** writeNull()V */
    public static void writeNull(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNull();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNull();
                    return;
            }
        }
    }

    /** writeNumber(D)V */
    public static void writeNumber(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(Double.longBitsToDouble(bits1));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(Double.longBitsToDouble(bits1));
                    return;
            }
        }
    }

    /** writeNumber(F)V */
    public static void writeNumber$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** writeNumber(I)V */
    public static void writeNumber$3(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(arg1);
                    return;
            }
        }
    }

    /** writeNumber(J)V */
    public static void writeNumber$4(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(arg1);
                    return;
            }
        }
    }

    /** writeNumber(Ljava/lang/String;)V */
    public static void writeNumber$5(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeRawValue();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber$3(arg1);
                    return;
            }
        }
    }

    /** writeNumber(Ljava/math/BigDecimal;)V */
    public static void writeNumber$6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(arg1);
                    return;
            }
        }
    }

    /** writeNumber(Ljava/math/BigInteger;)V */
    public static void writeNumber$7(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber$2(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber$2(arg1);
                    return;
            }
        }
    }

    /** writeNumber(S)V */
    public static void writeNumber$8(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeNumber(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber$2(arg1);
                    return;
            }
        }
    }

    /** writeNumber([CII)V */
    public static void writeNumber$9(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeRawValue();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeNumber(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** writeObjectId(Ljava/lang/Object;)V */
    public static void writeObjectId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeObjectId(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeObjectRef(Ljava/lang/Object;)V */
    public static void writeObjectRef(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeObjectRef(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeOmittedField(Ljava/lang/String;)V */
    public static void writeOmittedField(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeOmittedField(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeRaw(C)V */
    public static void writeRaw(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRaw(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeRaw(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeRaw$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRaw$2(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;)V */
    public static void writeRaw$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRaw(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeRaw(Ljava/lang/String;II)V */
    public static void writeRaw$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRaw(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** writeRaw([CII)V */
    public static void writeRaw$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRaw$2(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** writeRawUTF8String([BII)V */
    public static void writeRawUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRawUTF8String(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** writeRawValue(Ljava/lang/String;)V */
    public static void writeRawValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRawValue(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeRawValue(Ljava/lang/String;II)V */
    public static void writeRawValue$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRawValue(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** writeRawValue([CII)V */
    public static void writeRawValue$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeRawValue$2(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** writeStartArray()V */
    public static void writeStartArray(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    return;
                case 2:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i4 = 1;
                    if (o0 != o3) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray();
                    return;
                case 4:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    return;
                case 6:
                    if (o0 == o3) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartArray();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != o3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray();
                    block = 14; continue;
                case 10:
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o1 != o3) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath(i2);
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray();
                    block = 14; continue;
                case 13:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                case 14:
                    return;
            }
        }
    }

    /** writeStartArray(I)V */
    public static void writeStartArray$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    oA1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) oA1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = oA1;
                    return;
                case 2:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i4 = 1;
                    if (o0 != o3) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1);
                    return;
                case 4:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    oA1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    oA1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) oA1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = oA1;
                    return;
                case 6:
                    if (o0 == o3) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartArray();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != o3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1);
                    block = 14; continue;
                case 10:
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o1 != o3) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath(i2);
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1);
                    block = 14; continue;
                case 13:
                    oA1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    oA1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) oA1).createChildArrayContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = oA1;
                case 14:
                    return;
            }
        }
    }

    /** writeStartArray(Ljava/lang/Object;)V */
    public static void writeStartArray$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 2:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i4 = 1;
                    if (o0 != o3) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1);
                    return;
                case 4:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 6:
                    if (o0 == o3) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartArray();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != o3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                case 11:
                    return;
            }
        }
    }

    /** writeStartArray(Ljava/lang/Object;I)V */
    public static void writeStartArray$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 2:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i4 = 1;
                    if (o0 != o3) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1, arg2);
                    return;
                case 4:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 6:
                    if (o0 == o3) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartArray();
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter = o0;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != o3) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i4);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartArray(arg1, arg2);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildArrayContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                case 11:
                    return;
            }
        }
    }

    /** writeStartObject()V */
    public static void writeStartObject(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    return;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i3 = 1;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject();
                    return;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o4).checkValue(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    if (o0 == o2) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartObject();
                case 8:
                    if (o0 != o2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject();
                    block = 14; continue;
                case 10:
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o2 != o4) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath(i1);
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject();
                    block = 14; continue;
                case 13:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                case 14:
                    return;
            }
        }
    }

    /** writeStartObject(Ljava/lang/Object;)V */
    public static void writeStartObject$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i3 = 1;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject(arg1);
                    return;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o4).checkValue(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    if (o0 == o2) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartObject();
                case 8:
                    if (o0 != o2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject(arg1);
                    block = 14; continue;
                case 10:
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._inclusion;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o2 != o4) { block = 13; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath(i1);
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject(arg1);
                    block = 14; continue;
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                case 14:
                    return;
            }
        }
    }

    /** writeStartObject(Ljava/lang/Object;I)V */
    public static void writeStartObject$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                    return;
                case 2:
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    i3 = 1;
                    if (o0 != o2) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject(arg1, arg2);
                    return;
                case 4:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o4).checkValue(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    if (o0 == o2) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartObject();
                case 8:
                    if (o0 != o2) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = o0;
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeStartObject(arg1, arg2);
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildObjectContext(o0, i1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext = arg1;
                case 11:
                    return;
            }
        }
    }

    /** writeString(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void writeString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) arg1).getValue();
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeString(o1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeString$2(arg1);
                    return;
            }
        }
    }

    /** writeString(Ljava/io/Reader;I)V */
    public static void writeString$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeString(arg1, arg2);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeString(arg1, arg2);
                    return;
            }
        }
    }

    /** writeString(Ljava/lang/String;)V */
    public static void writeString$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o0 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeString(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeString(arg1);
                    return;
            }
        }
    }

    /** writeString([CII)V */
    public static void writeString$4(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 9; continue; }
                case 3:
                    o0 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3);
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._filterContext;
                    o3 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o3);
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (o2 == o1) { block = 8; continue; }
                case 6:
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o2).includeString(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkParentPath();
                case 9:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeString(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** writeTypeId(Ljava/lang/Object;)V */
    public static void writeTypeId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._itemFilter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeTypeId(arg1);
                case 2:
                    return;
            }
        }
    }

    /** writeUTF8String([BII)V */
    public static void writeUTF8String(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringGeneratorDelegate) self)._checkRawValueWrite();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonGeneratorDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) o0).writeUTF8String(arg1, arg2, arg3);
                case 2:
                    return;
            }
        }
    }
}
