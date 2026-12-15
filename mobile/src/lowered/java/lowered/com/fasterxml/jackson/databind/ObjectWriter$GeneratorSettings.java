package lowered.com.fasterxml.jackson.databind;

/** ObjectWriter.java (com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) */
public final class ObjectWriter$GeneratorSettings {
    /** Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object empty;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/io/CharacterEscapes; */
    public Object characterEscapes;
    /** Lcom/fasterxml/jackson/core/PrettyPrinter; */
    public Object prettyPrinter;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object rootValueSeparator;
    /** Lcom/fasterxml/jackson/core/FormatSchema; */
    public Object schema;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(o1, o1, o1, o1);
        api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.empty = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/core/PrettyPrinter;Lcom/fasterxml/jackson/core/FormatSchema;Lcom/fasterxml/jackson/core/io/CharacterEscapes;Lcom/fasterxml/jackson/core/SerializableString;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter = arg1;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema = arg2;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes = arg3;
        ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator = arg4;
        return;
    }

    /** _rootValueSeparatorAsString()Ljava/lang/String; */
    public static Object _rootValueSeparatorAsString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.core.SerializableString) o0).getValue();
                case 3:
                    return o0;
            }
        }
    }

    /** initialize(Lcom/fasterxml/jackson/core/JsonGenerator;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.ObjectWriter.NULL_PRETTY_PRINTER;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setPrettyPrinter(o0);
                    block = 6; continue;
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.core.util.Instantiatable ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.util.Instantiatable.class);
                    o0 = ((api.com.fasterxml.jackson.core.util.Instantiatable) o0).createInstance();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.core.PrettyPrinter.class);
                case 5:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setPrettyPrinter(o0);
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setCharacterEscapes(o0);
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setSchema(o0);
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).setRootValueSeparator(o0);
                case 12:
                    return;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/FormatSchema;)Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object with(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(o1, arg1, o2, o3);
                case 3:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/PrettyPrinter;)Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object with$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter.NULL_PRETTY_PRINTER;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    o0 = self;
                    block = 5; continue;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(arg1, o1, o2, o3);
                case 5:
                    return o0;
            }
        }
    }

    /** with(Lcom/fasterxml/jackson/core/io/CharacterEscapes;)Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object with$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(o1, o2, arg1, o3);
                case 3:
                    return o0;
            }
        }
    }

    /** withRootValueSeparator(Lcom/fasterxml/jackson/core/SerializableString;)Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object withRootValueSeparator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    i3 = 0;
                    o3 = null;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) arg1).$init(o0, o1, o2, o3);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    i0 = ((api.java.lang.Object) arg1).$equals(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(o1, o2, o3, arg1);
                    return o0;
            }
        }
    }

    /** withRootValueSeparator(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ObjectWriter$GeneratorSettings; */
    public static Object withRootValueSeparator$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).rootValueSeparator;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    i3 = 0;
                    o3 = null;
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) arg1).$init(o0, o1, o2, o3);
                    return arg1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self)._rootValueSeparatorAsString();
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return self;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).prettyPrinter;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).schema;
                    o3 = ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) self).characterEscapes;
                    o4 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o4).$init(arg1);
                    ((api.com.fasterxml.jackson.databind.ObjectWriter$GeneratorSettings) o0).$init(o1, o2, o3, o4);
                    return o0;
            }
        }
    }
}
