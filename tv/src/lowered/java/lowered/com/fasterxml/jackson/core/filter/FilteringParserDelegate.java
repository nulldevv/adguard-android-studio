package lowered.com.fasterxml.jackson.core.filter;

/** FilteringParserDelegate.java (com.fasterxml.jackson.core.filter.FilteringParserDelegate) */
public final class FilteringParserDelegate {
    public boolean _allowMultipleMatches;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public Object _currToken;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public Object _exposedContext;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilterContext; */
    public Object _headContext;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion; */
    public Object _inclusion;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object _itemFilter;
    /** Lcom/fasterxml/jackson/core/JsonToken; */
    public Object _lastClearedToken;
    public int _matchCount;
    /** Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public Object rootFilter;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/filter/TokenFilter;Lcom/fasterxml/jackson/core/filter/TokenFilter$Inclusion;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).$init(arg1);
        ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).rootFilter = arg2;
        ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = arg2;
        arg1 = api.com.fasterxml.jackson.core.filter.TokenFilterContext.createRootContext(arg2);
        ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = arg1;
        ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion = arg3;
        ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._allowMultipleMatches = arg4;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/core/filter/TokenFilter;ZZ)V */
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
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).$init(arg1, arg2, oA3, arg4);
                    return;
            }
        }
    }

    /** _nextBuffered(Lcom/fasterxml/jackson/core/filter/TokenFilterContext;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _nextBuffered(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext = arg1;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).nextTokenToRead();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    if (arg1 == o0) { block = 7; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).findChildOf(arg1);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).nextTokenToRead();
                    if (o0 == null) { block = 2; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = "Unexpected problem: chain of filtered context broken";
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = "Internal error: failed to locate expected buffered tokens";
                    arg1 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _verifyAllowedMatches()Z */
    public static int _verifyAllowedMatches(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._matchCount;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._allowMultipleMatches;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 4:
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._matchCount = i0;
                    return i1;
            }
        }
    }

    /** _filterContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object _filterContext(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    return o0;
            }
        }
    }

    /** _nextToken2()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _nextToken2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 49; continue; }
                case 3:
                    i4 = 2;
                    if (i1 == i4) { block = 44; continue; }
                case 4:
                    i4 = 3;
                    if (i1 == i4) { block = 28; continue; }
                case 5:
                    i2 = 4;
                    if (i1 == i2) { block = 44; continue; }
                case 6:
                    i2 = 5;
                    if (i1 == i2) { block = 15; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o2) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 9:
                    if (o1 == null) { block = 0; continue; }
                case 10:
                    o3 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o3).checkValue(o1);
                    if (o1 == o2) { block = 13; continue; }
                case 11:
                    if (o1 == null) { block = 0; continue; }
                case 12:
                    o2 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    i1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).includeValue(o2);
                    if (i1 == 0) { block = 0; continue; }
                case 13:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i1 == 0) { block = 0; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 15:
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o1).getCurrentName();
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).setFieldName(o1);
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o2 != o3) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o2;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 17:
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 19:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o2).includeProperty(o1);
                    if (o1 != null) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 21:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o3) { block = 25; continue; }
                case 22:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i1 == 0) { block = 0; continue; }
                case 23:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 0; continue; }
                case 24:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 25:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL;
                    if (o0 == o1) { block = 0; continue; }
                case 26:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 0; continue; }
                case 27:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 28:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o4) { block = 30; continue; }
                case 29:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 30:
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 32:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o1);
                    if (o1 != null) { block = 34; continue; }
                case 33:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 34:
                    if (o1 == o4) { block = 36; continue; }
                case 35:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).filterStartArray();
                case 36:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o4) { block = 38; continue; }
                case 37:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 38:
                    if (o1 == null) { block = 41; continue; }
                case 39:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o5 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o4 != o5) { block = 41; continue; }
                case 40:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 41:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 0; continue; }
                case 42:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 0; continue; }
                case 43:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 44:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    i1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).isStartHandled();
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getFilter();
                    if (o2 == null) { block = 47; continue; }
                case 45:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o2 == o3) { block = 47; continue; }
                case 46:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilter) o2).filterFinishArray();
                case 47:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getParent();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o2;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getFilter();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o2;
                    if (i1 == 0) { block = 0; continue; }
                case 48:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 49:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o4) { block = 51; continue; }
                case 50:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 51:
                    if (o1 != null) { block = 53; continue; }
                case 52:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 53:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o1);
                    if (o1 != null) { block = 55; continue; }
                case 54:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 55:
                    if (o1 == o4) { block = 57; continue; }
                case 56:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).filterStartObject();
                case 57:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o4) { block = 59; continue; }
                case 58:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 59:
                    if (o1 == null) { block = 62; continue; }
                case 60:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o5 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o4 != o5) { block = 62; continue; }
                case 61:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 62:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildObjectContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 0; continue; }
                case 63:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 0; continue; }
                case 64:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
            }
        }
    }

    /** _nextTokenWithBuffering(Lcom/fasterxml/jackson/core/filter/TokenFilterContext;)Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object _nextTokenWithBuffering(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 43; continue; }
                case 3:
                    i4 = 2;
                    if (i1 == i4) { block = 35; continue; }
                case 4:
                    i4 = 3;
                    if (i1 == i4) { block = 25; continue; }
                case 5:
                    i4 = 4;
                    if (i1 == i4) { block = 35; continue; }
                case 6:
                    i0 = 5;
                    if (i1 == i0) { block = 15; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 9:
                    if (o0 == null) { block = 0; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).checkValue(o0);
                    if (o0 == o1) { block = 13; continue; }
                case 11:
                    if (o0 == null) { block = 0; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).includeValue(o1);
                    if (i0 == 0) { block = 0; continue; }
                case 13:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i0 == 0) { block = 0; continue; }
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 15:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getCurrentName();
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).setFieldName(o0);
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o2) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 17:
                    if (o1 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 19:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).includeProperty(o0);
                    if (o1 != null) { block = 21; continue; }
                case 20:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 21:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o2) { block = 0; continue; }
                case 22:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 24:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).setFieldName(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o0;
                    block = 0; continue;
                case 25:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).checkValue(o1);
                    if (o0 != null) { block = 27; continue; }
                case 26:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 27:
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 == o1) { block = 29; continue; }
                case 28:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartArray();
                case 29:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o0;
                    if (o0 != o1) { block = 31; continue; }
                case 30:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 31:
                    if (o0 == null) { block = 34; continue; }
                case 32:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o1 != o4) { block = 34; continue; }
                case 33:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 34:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    block = 0; continue;
                case 35:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).getFilter();
                    if (o1 == null) { block = 38; continue; }
                case 36:
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 == o4) { block = 38; continue; }
                case 37:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).filterFinishArray();
                case 38:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    if (o1 != arg1) { block = 41; continue; }
                case 39:
                    i1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).isStartHandled();
                    if (i1 == 0) { block = 41; continue; }
                case 40:
                    i2 = i3;
                case 41:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).getParent();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).getFilter();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (i2 == 0) { block = 0; continue; }
                case 42:
                    return o0;
                case 43:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o4) { block = 45; continue; }
                case 44:
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) arg1).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = arg1;
                    return o0;
                case 45:
                    if (o1 != null) { block = 47; continue; }
                case 46:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 47:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).checkValue(o1);
                    if (o0 != null) { block = 49; continue; }
                case 48:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 0; continue;
                case 49:
                    if (o0 == o4) { block = 51; continue; }
                case 50:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o0).filterStartObject();
                case 51:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o0;
                    if (o0 != o4) { block = 53; continue; }
                case 52:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 53:
                    if (o0 == null) { block = 56; continue; }
                case 54:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o1 != o4) { block = 56; continue; }
                case 55:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildArrayContext(o0, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    arg1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextBuffered(arg1);
                    return arg1;
                case 56:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).createChildObjectContext(o0, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    block = 0; continue;
            }
        }
    }

    /** clearCurrentToken()V */
    public static void clearCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._lastClearedToken = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                case 2:
                    return;
            }
        }
    }

    /** currentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object currentToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
        return o0;
    }

    /** currentTokenId()I */
    public static int currentTokenId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                case 3:
                    return i0;
            }
        }
    }

    /** getBigIntegerValue()Ljava/math/BigInteger; */
    public static Object getBigIntegerValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getBigIntegerValue();
        return o0;
    }

    /** getBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;)[B */
    public static Object getBinaryValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getBinaryValue(arg1);
        return arg1;
    }

    /** getBooleanValue()Z */
    public static int getBooleanValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getBooleanValue();
        return i0;
    }

    /** getByteValue()B */
    public static int getByteValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getByteValue();
        return i0;
    }

    /** getCurrentLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getCurrentLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getCurrentLocation();
        return o0;
    }

    /** getCurrentName()Ljava/lang/String; */
    public static Object getCurrentName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._filterContext();
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o1 == o2) { block = 4; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getCurrentName();
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getParent();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).getCurrentName();
                case 7:
                    return o0;
            }
        }
    }

    /** getCurrentToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object getCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
        return o0;
    }

    /** getCurrentTokenId()I */
    public static int getCurrentTokenId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).currentTokenId();
        return i0;
    }

    /** getDecimalValue()Ljava/math/BigDecimal; */
    public static Object getDecimalValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getDecimalValue();
        return o0;
    }

    /** getDoubleValue()D */
    public static double getDoubleValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) o0).getDoubleValue());
        return Double.longBitsToDouble(l0);
    }

    /** getEmbeddedObject()Ljava/lang/Object; */
    public static Object getEmbeddedObject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getEmbeddedObject();
        return o0;
    }

    /** getFilter()Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object getFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).rootFilter;
        return o0;
    }

    /** getFloatValue()F */
    public static float getFloatValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = Float.floatToRawIntBits(((api.com.fasterxml.jackson.core.JsonParser) o0).getFloatValue());
        return Float.intBitsToFloat(i0);
    }

    /** getIntValue()I */
    public static int getIntValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getIntValue();
        return i0;
    }

    /** getLastClearedToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object getLastClearedToken(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._lastClearedToken;
        return o0;
    }

    /** getLongValue()J */
    public static long getLongValue(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        l0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getLongValue();
        return l0;
    }

    /** getMatchCount()I */
    public static int getMatchCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._matchCount;
        return i0;
    }

    /** getNumberType()Lcom/fasterxml/jackson/core/JsonParser$NumberType; */
    public static Object getNumberType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getNumberType();
        return o0;
    }

    /** getNumberValue()Ljava/lang/Number; */
    public static Object getNumberValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getNumberValue();
        return o0;
    }

    /** getParsingContext()Lcom/fasterxml/jackson/core/JsonStreamContext; */
    public static Object getParsingContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._filterContext();
        return o0;
    }

    /** getShortValue()S */
    public static int getShortValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getShortValue();
        return i0;
    }

    /** getText()Ljava/lang/String; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getText();
        return o0;
    }

    /** getTextCharacters()[C */
    public static Object getTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getTextCharacters();
        return o0;
    }

    /** getTextLength()I */
    public static int getTextLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getTextLength();
        return i0;
    }

    /** getTextOffset()I */
    public static int getTextOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getTextOffset();
        return i0;
    }

    /** getTokenLocation()Lcom/fasterxml/jackson/core/JsonLocation; */
    public static Object getTokenLocation(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getTokenLocation();
        return o0;
    }

    /** getValueAsBoolean()Z */
    public static int getValueAsBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsBoolean();
        return i0;
    }

    /** getValueAsBoolean(Z)Z */
    public static int getValueAsBoolean$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsBoolean(arg1);
        return arg1;
    }

    /** getValueAsDouble()D */
    public static double getValueAsDouble(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        l0 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsDouble());
        return Double.longBitsToDouble(l0);
    }

    /** getValueAsDouble(D)D */
    public static double getValueAsDouble$2(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        bits1 = Double.doubleToRawLongBits(((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsDouble(Double.longBitsToDouble(bits1)));
        return Double.longBitsToDouble(bits1);
    }

    /** getValueAsInt()I */
    public static int getValueAsInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsInt();
        return i0;
    }

    /** getValueAsInt(I)I */
    public static int getValueAsInt$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsInt(arg1);
        return arg1;
    }

    /** getValueAsLong()J */
    public static long getValueAsLong(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        l0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsLong();
        return l0;
    }

    /** getValueAsLong(J)J */
    public static long getValueAsLong$2(Object self, long arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsLong(arg1);
        return arg1;
    }

    /** getValueAsString()Ljava/lang/String; */
    public static Object getValueAsString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsString();
        return o0;
    }

    /** getValueAsString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getValueAsString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        arg1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getValueAsString(arg1);
        return arg1;
    }

    /** hasCurrentToken()Z */
    public static int hasCurrentToken(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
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

    /** hasTextCharacters()Z */
    public static int hasTextCharacters(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        i0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).hasTextCharacters();
        return i0;
    }

    /** hasToken(Lcom/fasterxml/jackson/core/JsonToken;)Z */
    public static int hasToken(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasTokenId(I)Z */
    public static int hasTokenId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    if (i0 != arg1) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** isExpectedStartArrayToken()Z */
    public static int isExpectedStartArrayToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 != o1) { block = 2; continue; }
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

    /** isExpectedStartObjectToken()Z */
    public static int isExpectedStartObjectToken(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 != o1) { block = 2; continue; }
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

    /** nextToken()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextToken(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._allowMultipleMatches;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext;
                    if (o2 != null) { block = 8; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.core.JsonToken) o0).isScalarValue();
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    i0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).isStartHandled();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL;
                    if (o0 != o2) { block = 8; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o1;
                    return o1;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext;
                    if (o0 == null) { block = 17; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).nextTokenToRead();
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o2;
                    return o2;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    if (o0 != o2) { block = 14; continue; }
                case 12:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext = o1;
                    i0 = ((api.com.fasterxml.jackson.core.JsonStreamContext) o0).inArray();
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).getCurrentToken();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 14:
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).findChildOf(o0);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._exposedContext = o0;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    block = 9; continue;
                case 16:
                    o0 = "Unexpected problem: chain of filtered context broken";
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) self)._constructError(o0);
                    throw (Throwable) o0;
                case 17:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o0 = ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 19:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o0).id();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == i3) { block = 67; continue; }
                case 20:
                    i4 = 2;
                    if (i1 == i4) { block = 62; continue; }
                case 21:
                    i4 = 3;
                    if (i1 == i4) { block = 46; continue; }
                case 22:
                    i2 = 4;
                    if (i1 == i2) { block = 62; continue; }
                case 23:
                    i2 = 5;
                    if (i1 == i2) { block = 32; continue; }
                case 24:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o2) { block = 26; continue; }
                case 25:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 26:
                    if (o1 == null) { block = 83; continue; }
                case 27:
                    o3 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o3).checkValue(o1);
                    if (o1 == o2) { block = 30; continue; }
                case 28:
                    if (o1 == null) { block = 83; continue; }
                case 29:
                    o2 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    i1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).includeValue(o2);
                    if (i1 == 0) { block = 83; continue; }
                case 30:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i1 == 0) { block = 83; continue; }
                case 31:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 32:
                    o1 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    o1 = ((api.com.fasterxml.jackson.core.JsonParser) o1).getCurrentName();
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).setFieldName(o1);
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o2 != o3) { block = 34; continue; }
                case 33:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o2;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 34:
                    if (o2 != null) { block = 36; continue; }
                case 35:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 36:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o2).includeProperty(o1);
                    if (o1 != null) { block = 38; continue; }
                case 37:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 38:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o3) { block = 43; continue; }
                case 39:
                    i1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._verifyAllowedMatches();
                    if (i1 == 0) { block = 42; continue; }
                case 40:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 43; continue; }
                case 41:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 42:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).nextToken();
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                case 43:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o1 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.ONLY_INCLUDE_ALL;
                    if (o0 == o1) { block = 83; continue; }
                case 44:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 83; continue; }
                case 45:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 46:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o4) { block = 48; continue; }
                case 47:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 48:
                    if (o1 != null) { block = 50; continue; }
                case 49:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 50:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o1);
                    if (o1 != null) { block = 52; continue; }
                case 51:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 52:
                    if (o1 == o4) { block = 54; continue; }
                case 53:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).filterStartArray();
                case 54:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o4) { block = 56; continue; }
                case 55:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 56:
                    if (o1 == null) { block = 59; continue; }
                case 57:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o5 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o4 != o5) { block = 59; continue; }
                case 58:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildArrayContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 59:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildArrayContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 83; continue; }
                case 60:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 83; continue; }
                case 61:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 62:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    i1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o1).isStartHandled();
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getFilter();
                    if (o2 == null) { block = 65; continue; }
                case 63:
                    o3 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o2 == o3) { block = 65; continue; }
                case 64:
                    ((api.com.fasterxml.jackson.core.filter.TokenFilter) o2).filterFinishArray();
                case 65:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getParent();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o2;
                    o2 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).getFilter();
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o2;
                    if (i1 == 0) { block = 83; continue; }
                case 66:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 67:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter;
                    o4 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    if (o1 != o4) { block = 69; continue; }
                case 68:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 69:
                    if (o1 != null) { block = 71; continue; }
                case 70:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 71:
                    o5 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o5).checkValue(o1);
                    if (o1 != null) { block = 73; continue; }
                case 72:
                    o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
                    ((api.com.fasterxml.jackson.core.JsonParser) o0).skipChildren();
                    block = 83; continue;
                case 73:
                    if (o1 == o4) { block = 75; continue; }
                case 74:
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilter) o1).filterStartObject();
                case 75:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._itemFilter = o1;
                    if (o1 != o4) { block = 77; continue; }
                case 76:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 77:
                    if (o1 == null) { block = 80; continue; }
                case 78:
                    o4 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o5 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_NON_NULL;
                    if (o4 != o5) { block = 80; continue; }
                case 79:
                    o2 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o1 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o2).createChildObjectContext(o1, i3);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o1;
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 80:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext;
                    o0 = ((api.com.fasterxml.jackson.core.filter.TokenFilterContext) o0).createChildObjectContext(o1, i2);
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._headContext = o0;
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._inclusion;
                    o2 = api.com.fasterxml.jackson.core.filter.TokenFilter$Inclusion.INCLUDE_ALL_AND_PATH;
                    if (o1 != o2) { block = 83; continue; }
                case 81:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextTokenWithBuffering(o0);
                    if (o0 == null) { block = 83; continue; }
                case 82:
                    ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken = o0;
                    return o0;
                case 83:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._nextToken2();
                    return o0;
            }
        }
    }

    /** nextValue()Lcom/fasterxml/jackson/core/JsonToken; */
    public static Object nextValue(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).nextToken();
                    o1 = api.com.fasterxml.jackson.core.JsonToken.FIELD_NAME;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).nextToken();
                case 2:
                    return o0;
            }
        }
    }

    /** overrideCurrentName(Ljava/lang/String;)V */
    public static void overrideCurrentName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Can not currently override name during filtering read";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** readBinaryValue(Lcom/fasterxml/jackson/core/Base64Variant;Ljava/io/OutputStream;)I */
    public static int readBinaryValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.JsonParserDelegate) self).delegate;
        iA1 = ((api.com.fasterxml.jackson.core.JsonParser) o0).readBinaryValue(arg1, arg2);
        return iA1;
    }

    /** skipChildren()Lcom/fasterxml/jackson/core/JsonParser; */
    public static Object skipChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self)._currToken;
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_OBJECT;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.core.JsonToken.START_ARRAY;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    i0 = 1;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.core.filter.FilteringParserDelegate) self).nextToken();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    i2 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructStart();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                    block = 4; continue;
                case 8:
                    i1 = ((api.com.fasterxml.jackson.core.JsonToken) o1).isStructEnd();
                    if (i1 == 0) { block = 4; continue; }
                case 9:
                    i0 = i0 + -1;
                    if (i0 != 0) { block = 4; continue; }
                case 10:
                    return self;
            }
        }
    }
}
