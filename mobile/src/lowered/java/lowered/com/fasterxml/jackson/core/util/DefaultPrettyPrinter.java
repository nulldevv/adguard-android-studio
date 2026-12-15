package lowered.com.fasterxml.jackson.core.util;

/** DefaultPrettyPrinter.java (com.fasterxml.jackson.core.util.DefaultPrettyPrinter) */
public final class DefaultPrettyPrinter {
    /** Lcom/fasterxml/jackson/core/io/SerializedString; */
    public static Object DEFAULT_ROOT_VALUE_SEPARATOR;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter; */
    public Object _arrayIndenter;
    public transient int _nesting;
    public String _objectFieldValueSeparatorWithSpaces;
    /** Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter; */
    public Object _objectIndenter;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object _rootSeparator;
    /** Lcom/fasterxml/jackson/core/util/Separators; */
    public Object _separators;
    public boolean _spacesInObjectEntries;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
        o1 = " ";
        ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(o1);
        api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).$init(o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$FixedSpaceIndenter.instance;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter = o0;
        o0 = api.com.fasterxml.jackson.core.util.DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter = o0;
        i0 = 1;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._spacesInObjectEntries = i0;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._rootSeparator = arg1;
        arg1 = api.com.fasterxml.jackson.core.PrettyPrinter.DEFAULT_SEPARATORS;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).withSeparators(arg1);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._rootSeparator;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter;Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$FixedSpaceIndenter.instance;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter = o0;
        o0 = api.com.fasterxml.jackson.core.util.DefaultIndenter.SYSTEM_LINEFEED_INSTANCE;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter = o0;
        i0 = 1;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._spacesInObjectEntries = i0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._arrayIndenter;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter = o0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._objectIndenter;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter = o0;
        i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._spacesInObjectEntries;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._spacesInObjectEntries = i0;
        i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._nesting;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting = i0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._separators;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._separators = o0;
        arg1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) arg1)._objectFieldValueSeparatorWithSpaces;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectFieldValueSeparatorWithSpaces = arg1;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._rootSeparator = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$5(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).$init(arg1);
                    return;
            }
        }
    }

    /** _withSpaces(Z)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object _withSpaces(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._spacesInObjectEntries;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init$2(self);
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0)._spacesInObjectEntries = arg1;
                    return o0;
            }
        }
    }

    /** beforeArrayValues(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void beforeArrayValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
        i1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).writeIndentation(arg1, i1);
        return;
    }

    /** beforeObjectEntries(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void beforeObjectEntries(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
        i1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).writeIndentation(arg1, i1);
        return;
    }

    /** createInstance()Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object createInstance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.class;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init$2(self);
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed `createInstance()`: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " does not override method; it has to";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** createInstance()Ljava/lang/Object; */
    public static Object createInstance$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).createInstance();
        return o0;
    }

    /** indentArraysWith(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter;)V */
    public static void indentArraysWith(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter.instance;
                case 2:
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter = arg1;
                    return;
            }
        }
    }

    /** indentObjectsWith(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter;)V */
    public static void indentObjectsWith(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter.instance;
                case 2:
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter = arg1;
                    return;
            }
        }
    }

    /** withArrayIndenter(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter;)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withArrayIndenter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter.instance;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init$2(self);
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0)._arrayIndenter = arg1;
                    return o0;
            }
        }
    }

    /** withObjectIndenter(Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter$Indenter;)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withObjectIndenter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$NopIndenter.instance;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init$2(self);
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0)._objectIndenter = arg1;
                    return o0;
            }
        }
    }

    /** withRootSeparator(Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withRootSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._rootSeparator;
                    if (o0 == arg1) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter.$allocate();
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) o0).$init(self, arg1);
                    return o0;
                case 5:
                    return self;
            }
        }
    }

    /** withRootSeparator(Ljava/lang/String;)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withRootSeparator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg1);
                    arg1 = o0;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self).withRootSeparator(arg1);
                    return arg1;
            }
        }
    }

    /** withSeparators(Lcom/fasterxml/jackson/core/util/Separators;)Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withSeparators(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._separators = arg1;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = " ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        iA1 = ((api.com.fasterxml.jackson.core.util.Separators) arg1).getObjectFieldValueSeparator();
        ((api.java.lang.StringBuilder) o0).append$3(iA1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectFieldValueSeparatorWithSpaces = arg1;
        return self;
    }

    /** withSpacesInObjectEntries()Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withSpacesInObjectEntries(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._withSpaces(i0);
        return o0;
    }

    /** withoutSpacesInObjectEntries()Lcom/fasterxml/jackson/core/util/DefaultPrettyPrinter; */
    public static Object withoutSpacesInObjectEntries(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._withSpaces(i0);
        return o0;
    }

    /** writeArrayValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeArrayValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._separators;
        i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getArrayValueSeparator();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
        i1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).writeIndentation(arg1, i1);
        return;
    }

    /** writeEndArray(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public static void writeEndArray(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).isInline();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    i0 = i0 + -1;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting = i0;
                case 2:
                    if (arg2 <= 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) oA2).writeIndentation(arg1, i0);
                    block = 5; continue;
                case 4:
                    arg2 = 32;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
                case 5:
                    arg2 = 93;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
                    return;
            }
        }
    }

    /** writeEndObject(Lcom/fasterxml/jackson/core/JsonGenerator;I)V */
    public static void writeEndObject(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).isInline();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    i0 = i0 + -1;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting = i0;
                case 2:
                    if (arg2 <= 0) { block = 4; continue; }
                case 3:
                    oA2 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) oA2).writeIndentation(arg1, i0);
                    block = 5; continue;
                case 4:
                    arg2 = 32;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
                case 5:
                    arg2 = 125;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(arg2);
                    return;
            }
        }
    }

    /** writeObjectEntrySeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeObjectEntrySeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._separators;
        i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getObjectEntrySeparator();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
        o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
        i1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
        ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).writeIndentation(arg1, i1);
        return;
    }

    /** writeObjectFieldValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeObjectFieldValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._spacesInObjectEntries;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectFieldValueSeparatorWithSpaces;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._separators;
                    i0 = ((api.com.fasterxml.jackson.core.util.Separators) o0).getObjectFieldValueSeparator();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
                case 3:
                    return;
            }
        }
    }

    /** writeRootValueSeparator(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeRootValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._rootSeparator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw$2(o0);
                case 2:
                    return;
            }
        }
    }

    /** writeStartArray(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeStartArray(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._arrayIndenter;
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) o0).isInline();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    i0 = i0 + 1;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting = i0;
                case 2:
                    i0 = 91;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
                    return;
            }
        }
    }

    /** writeStartObject(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void writeStartObject(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 123;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeRaw(i0);
                    arg1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._objectIndenter;
                    iA1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter$Indenter) arg1).isInline();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting;
                    iA1 = iA1 + 1;
                    ((api.com.fasterxml.jackson.core.util.DefaultPrettyPrinter) self)._nesting = iA1;
                case 2:
                    return;
            }
        }
    }
}
