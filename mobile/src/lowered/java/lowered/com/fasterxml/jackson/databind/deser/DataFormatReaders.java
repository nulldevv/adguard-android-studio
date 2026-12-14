package lowered.com.fasterxml.jackson.databind.deser;

/** com.fasterxml.jackson.databind.deser.DataFormatReaders */
public final class DataFormatReaders {
    public static final int DEFAULT_MAX_INPUT_LOOKAHEAD = 64;
    public int _maxInputLookahead;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public Object _minimalMatch;
    /** Lcom/fasterxml/jackson/core/format/MatchStrength; */
    public Object _optimalMatch;
    /** [Lcom/fasterxml/jackson/databind/ObjectReader; */
    public Object[] _readers;

    /** <init>(Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.java.util.Collection) arg1).size();
        o0 = new api.com.fasterxml.jackson.databind.ObjectReader[i0];
        arg1 = ((api.java.util.Collection) arg1).toArray(o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ObjectReader[].class);
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self).$init(arg1);
        return;
    }

    /** <init>([Lcom/fasterxml/jackson/databind/ObjectReader;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.core.format.MatchStrength.SOLID_MATCH;
        o1 = api.com.fasterxml.jackson.core.format.MatchStrength.WEAK_MATCH;
        i2 = 64;
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self).$init(arg1, o0, o1, i2);
        return;
    }

    /** <init>([Lcom/fasterxml/jackson/databind/ObjectReader;Lcom/fasterxml/jackson/core/format/MatchStrength;Lcom/fasterxml/jackson/core/format/MatchStrength;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers = arg1;
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch = arg2;
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch = arg3;
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead = arg4;
        return;
    }

    /** _findFormat(Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$AccessorForReader;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match; */
    public static Object _findFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    o3 = o2;
                case 1:
                    if (i4 >= i1) { block = 12; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i4];
                    ((api.com.fasterxml.jackson.core.format.InputAccessor$Std) arg1).reset();
                    o6 = ((api.com.fasterxml.jackson.databind.ObjectReader) o5).getFactory();
                    o6 = ((api.com.fasterxml.jackson.core.JsonFactory) o6).hasFormat(arg1);
                    if (o6 == null) { block = 11; continue; }
                case 3:
                    i7 = ((api.java.lang.Enum) o6).ordinal();
                    o8 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    i8 = ((api.java.lang.Enum) o8).ordinal();
                    if (i7 >= i8) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    if (o2 == null) { block = 8; continue; }
                case 6:
                    i7 = ((api.java.lang.Enum) o3).ordinal();
                    i8 = ((api.java.lang.Enum) o6).ordinal();
                    if (i7 < i8) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    i2 = ((api.java.lang.Enum) o6).ordinal();
                    o3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    if (i2 < i3) { block = 10; continue; }
                case 9:
                    o2 = o5;
                    o3 = o6;
                    block = 12; continue;
                case 10:
                    o2 = o5;
                    o3 = o6;
                case 11:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader) arg1).createMatcher(o2, o3);
                    return arg1;
            }
        }
    }

    /** findFormat(Ljava/io/InputStream;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match; */
    public static Object findFormat(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader.$allocate();
        i1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
        o1 = new byte[i1];
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader) o0).$init(arg1, o1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._findFormat(o0);
        return arg1;
    }

    /** findFormat([B)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match; */
    public static Object findFormat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader) o0).$init(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._findFormat(o0);
        return arg1;
    }

    /** findFormat([BII)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders$Match; */
    public static Object findFormat$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders$AccessorForReader) o0).$init(arg1, arg2, arg3);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._findFormat(o0);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 <= 0) { block = 4; continue; }
                case 1:
                    i3 = 0;
                    o3 = null;
                    o1 = ((Object[]) o1)[i3];
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectReader) o1).getFactory();
                    o1 = ((api.com.fasterxml.jackson.core.JsonFactory) o1).getFormatName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 1;
                case 2:
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o3 = ((Object[]) o3)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) o3).getFactory();
                    o3 = ((api.com.fasterxml.jackson.core.JsonFactory) o3).getFormatName();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.com.fasterxml.jackson.databind.ObjectReader[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o3 = ((Object[]) o3)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) o3).with$3(arg1);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
                    ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) arg1).$init(o1, o0, o2, i3);
                    return arg1;
            }
        }
    }

    /** with([Lcom/fasterxml/jackson/databind/ObjectReader;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
        o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
        i3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
        ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).$init(arg1, o1, o2, i3);
        return o0;
    }

    /** withMaxInputLookahead(I)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object withMaxInputLookahead(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).$init(o1, o2, o3, arg1);
                    return o0;
            }
        }
    }

    /** withMinimalMatch(Lcom/fasterxml/jackson/core/format/MatchStrength;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object withMinimalMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
                    ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).$init(o1, o2, arg1, i3);
                    return o0;
            }
        }
    }

    /** withOptimalMatch(Lcom/fasterxml/jackson/core/format/MatchStrength;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object withOptimalMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
                    ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) o0).$init(o1, arg1, o2, i3);
                    return o0;
            }
        }
    }

    /** withType(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/deser/DataFormatReaders; */
    public static Object withType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = new api.com.fasterxml.jackson.databind.ObjectReader[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._readers;
                    o3 = ((Object[]) o3)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectReader) o3).forType(arg1);
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.deser.DataFormatReaders.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._optimalMatch;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._minimalMatch;
                    i3 = ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) self)._maxInputLookahead;
                    ((api.com.fasterxml.jackson.databind.deser.DataFormatReaders) arg1).$init(o1, o0, o2, i3);
                    return arg1;
            }
        }
    }
}
