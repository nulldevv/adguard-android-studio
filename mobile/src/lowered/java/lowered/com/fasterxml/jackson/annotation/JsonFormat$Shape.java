package lowered.com.fasterxml.jackson.annotation;

/** JsonFormat.java (com.fasterxml.jackson.annotation.JsonFormat$Shape) */
public final class JsonFormat$Shape {
    /** [Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object ANY;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object ARRAY;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object BINARY;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object BOOLEAN;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object NATURAL;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object NUMBER;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object NUMBER_FLOAT;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object NUMBER_INT;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object OBJECT;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object SCALAR;
    /** Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object STRING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o1 = "ANY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o2 = "NATURAL";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NATURAL = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o3 = "SCALAR";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.SCALAR = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o4 = "ARRAY";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY = o3;
        o4 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o5 = "OBJECT";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT = o4;
        o5 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o6 = "NUMBER";
        i7 = 5;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o5).$init(o6, i7);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER = o5;
        o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o7 = "NUMBER_FLOAT";
        i8 = 6;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o6).$init(o7, i8);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_FLOAT = o6;
        o7 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o8 = "NUMBER_INT";
        i9 = 7;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o7).$init(o8, i9);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT = o7;
        o8 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o9 = "STRING";
        i10 = 8;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o8).$init(o9, i10);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING = o8;
        o9 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o10 = "BOOLEAN";
        i11 = 9;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o9).$init(o10, i11);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.BOOLEAN = o9;
        o10 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$allocate();
        o11 = "BINARY";
        i12 = 10;
        ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o10).$init(o11, i12);
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.BINARY = o10;
        o0 = new api.com.fasterxml.jackson.annotation.JsonFormat$Shape[] {(api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o0, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o1, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o2, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o3, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o4, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o5, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o6, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o7, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o8, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o9, (api.com.fasterxml.jackson.annotation.JsonFormat$Shape) o10};
        api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonFormat$Shape.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonFormat$Shape; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonFormat$Shape$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonFormat$Shape[].class);
        return o0;
    }

    /** isNumeric()Z */
    public static int isNumeric(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER;
                    if (self == o0) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_INT;
                    if (self == o0) { block = 5; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NUMBER_FLOAT;
                    if (self != o0) { block = 4; continue; }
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

    /** isStructured()Z */
    public static int isStructured(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (self == o0) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                    if (self != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
