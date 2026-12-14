package lowered.com.fasterxml.jackson.core.filter;

/** com.fasterxml.jackson.core.filter.JsonPointerBasedFilter */
public final class JsonPointerBasedFilter {
    /** Lcom/fasterxml/jackson/core/JsonPointer; */
    public Object _pathToMatch;

    /** <init>(Lcom/fasterxml/jackson/core/JsonPointer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.core.filter.TokenFilter) self).$init();
        ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self)._pathToMatch = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.core.JsonPointer.compile(arg1);
        ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self).$init(arg1);
        return;
    }

    /** _includeScalar()Z */
    public static int _includeScalar(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self)._pathToMatch;
        i0 = ((api.com.fasterxml.jackson.core.JsonPointer) o0).matches();
        return i0;
    }

    /** filterStartArray()Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object filterStartArray(Object self) throws Throwable {
        return self;
    }

    /** filterStartObject()Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object filterStartObject(Object self) throws Throwable {
        return self;
    }

    /** includeElement(I)Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object includeElement(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self)._pathToMatch;
                    oA1 = ((api.com.fasterxml.jackson.core.JsonPointer) o0).matchElement(arg1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) oA1).matches();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    return oA1;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter.$allocate();
                    ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) o0).$init(oA1);
                    return o0;
            }
        }
    }

    /** includeProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/core/filter/TokenFilter; */
    public static Object includeProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self)._pathToMatch;
                    arg1 = ((api.com.fasterxml.jackson.core.JsonPointer) o0).matchProperty(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.core.JsonPointer) arg1).matches();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.core.filter.TokenFilter.INCLUDE_ALL;
                    return arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter.$allocate();
                    ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[JsonPointerFilter at: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.core.filter.JsonPointerBasedFilter) self)._pathToMatch;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
