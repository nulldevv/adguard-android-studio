package lowered.l9;

/** Entities.java (l9.i$c) */
public final class Entities$c {
    /** [Ll9/i$c; */
    public static Object[] $VALUES;
    /** Ll9/i$c; */
    public static Object base;
    /** Ll9/i$c; */
    public static Object extended;
    /** Ll9/i$c; */
    public static Object xhtml;
    /** [I */
    public int[] codeKeys;
    /** [I */
    public int[] codeVals;
    /** [Ljava/lang/String; */
    public String[] nameKeys;
    /** [Ljava/lang/String; */
    public String[] nameVals;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = api.l9.Entities$c.$allocate();
        o1 = api.l9.EntitiesData.a;
        i2 = 4;
        o3 = "xhtml";
        i4 = 0;
        o4 = null;
        ((api.l9.Entities$c) o0).$init(o3, i4, o1, i2);
        api.l9.Entities$c.xhtml = o0;
        o1 = api.l9.Entities$c.$allocate();
        o2 = api.l9.EntitiesData.b;
        i3 = 106;
        o4 = "base";
        i5 = 1;
        ((api.l9.Entities$c) o1).$init(o4, i5, o2, i3);
        api.l9.Entities$c.base = o1;
        o2 = api.l9.Entities$c.$allocate();
        o3 = api.l9.EntitiesData.c;
        i4 = 2125;
        o5 = "extended";
        i6 = 2;
        ((api.l9.Entities$c) o2).$init(o5, i6, o3, i4);
        api.l9.Entities$c.extended = o2;
        o0 = new api.l9.Entities$c[] {(api.l9.Entities$c) o0, (api.l9.Entities$c) o1, (api.l9.Entities$c) o2};
        api.l9.Entities$c.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        api.l9.Entities.a(self, arg3, arg4);
        return;
    }

    /** access$100(Ll9/i$c;)[Ljava/lang/String; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.l9.Entities$c) arg1).nameKeys;
        return arg1;
    }

    /** access$102(Ll9/i$c;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.l9.Entities$c) arg1).nameKeys = arg2;
        return arg2;
    }

    /** access$200(Ll9/i$c;)[I */
    public static Object access$200(Object arg1) throws Throwable {
        arg1 = ((api.l9.Entities$c) arg1).codeVals;
        return arg1;
    }

    /** access$202(Ll9/i$c;[I)[I */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.l9.Entities$c) arg1).codeVals = arg2;
        return arg2;
    }

    /** access$300(Ll9/i$c;)[I */
    public static Object access$300(Object arg1) throws Throwable {
        arg1 = ((api.l9.Entities$c) arg1).codeKeys;
        return arg1;
    }

    /** access$302(Ll9/i$c;[I)[I */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.l9.Entities$c) arg1).codeKeys = arg2;
        return arg2;
    }

    /** access$400(Ll9/i$c;)[Ljava/lang/String; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.l9.Entities$c) arg1).nameVals;
        return arg1;
    }

    /** access$402(Ll9/i$c;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object access$402(Object arg1, Object arg2) throws Throwable {
        ((api.l9.Entities$c) arg1).nameVals = arg2;
        return arg2;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l9.Entities$c) self).nameKeys;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** valueOf(Ljava/lang/String;)Ll9/i$c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.l9.Entities$c.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.l9.Entities$c.class);
        return arg1;
    }

    /** values()[Ll9/i$c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.l9.Entities$c.$VALUES;
        o0 = ((api.arrays.api_l9_i$c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.l9.Entities$c[].class);
        return o0;
    }

    /** codepointForName(Ljava/lang/String;)I */
    public static int codepointForName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Entities$c) self).nameKeys;
                    iA1 = api.java.util.Arrays.binarySearch(o0, arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.l9.Entities$c) self).codeVals;
                    iA1 = ((int[]) o0)[iA1];
                    block = 3; continue;
                case 2:
                    iA1 = -1;
                case 3:
                    return iA1;
            }
        }
    }

    /** nameForCodepoint(I)Ljava/lang/String; */
    public static Object nameForCodepoint(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Entities$c) self).codeKeys;
                    i0 = api.java.util.Arrays.binarySearch(o0, arg1);
                    if (i0 < 0) { block = 6; continue; }
                case 1:
                    o1 = ((api.l9.Entities$c) self).nameVals;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 + -1;
                    if (i0 >= i2) { block = 4; continue; }
                case 2:
                    o2 = ((api.l9.Entities$c) self).codeKeys;
                    i3 = i0 + 1;
                    i2 = ((int[]) o2)[i3];
                    if (i2 != arg1) { block = 4; continue; }
                case 3:
                    oA1 = ((Object[]) o1)[i3];
                    block = 5; continue;
                case 4:
                    oA1 = ((Object[]) o1)[i0];
                case 5:
                    return oA1;
                case 6:
                    oA1 = "";
                    return oA1;
            }
        }
    }
}
