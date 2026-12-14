package lowered.androidx.constraintlayout.core.parser;

/** androidx.constraintlayout.core.parser.CLContainer */
public final class CLContainer {
    /** Ljava/util/ArrayList; */
    public Object mElements;

    /** <init>([C)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.parser.CLElement) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements = arg1;
        return;
    }

    /** allocate([C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object allocate(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLContainer.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLContainer) o0).$init(arg1);
        return o0;
    }

    /** add(Landroidx/constraintlayout/core/parser/CLElement;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    i0 = api.androidx.constraintlayout.core.parser.CLParser.DEBUG;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "added element ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " to ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(arg1);
                case 2:
                    return;
            }
        }
    }

    /** get(I)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    return oA1;
                case 3:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no element at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** get(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o1).content();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLKey) o1).getValue();
                    return arg1;
                case 4:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no element for key <";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ">";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(arg1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getArray(I)Landroidx/constraintlayout/core/parser/CLArray; */
    public static Object getArray(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLArray ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLArray.class);
                    return o0;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no array at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getArray(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLArray; */
    public static Object getArray$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLArray ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLArray.class);
                    return o0;
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "no array found for key <";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(arg1, self);
                    throw (Throwable) o1;
            }
        }
    }

    /** getArrayOrNull(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLArray; */
    public static Object getArrayOrNull(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).getOrNull(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.parser.CLArray ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLArray.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getBoolean(I)Z */
    public static int getBoolean(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLToken ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLToken.class);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLToken) o0).getBoolean();
                    return arg1;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no boolean at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getBoolean(Ljava/lang/String;)Z */
    public static int getBoolean$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLToken ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLToken.class);
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLToken) o0).getBoolean();
                    return iA1;
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "no boolean found for key <";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(arg1, self);
                    throw (Throwable) o1;
            }
        }
    }

    /** getFloat(I)F */
    public static float getFloat(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) o0).getFloat());
                    return Float.intBitsToFloat(arg1);
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no float at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getFloat(Ljava/lang/String;)F */
    public static float getFloat$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) o0).getFloat());
                    return Float.intBitsToFloat(iA1);
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "no float found for key <";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(arg1, self);
                    throw (Throwable) o1;
            }
        }
    }

    /** getFloatOrNaN(Ljava/lang/String;)F */
    public static float getFloatOrNaN(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).getOrNull(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.parser.CLNumber ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.parser.CLElement) arg1).getFloat());
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = 0x7fc00000;
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getInt(I)I */
    public static int getInt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getInt();
                    return arg1;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no int at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getInt(Ljava/lang/String;)I */
    public static int getInt$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getInt();
                    return iA1;
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "no int found for key <";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(arg1, self);
                    throw (Throwable) o1;
            }
        }
    }

    /** getObject(I)Landroidx/constraintlayout/core/parser/CLObject; */
    public static Object getObject(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLObject.class);
                    return o0;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no object at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getObject(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLObject; */
    public static Object getObject$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLObject.class);
                    return o0;
                case 2:
                    o1 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "no object found for key <";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o1).$init(arg1, self);
                    throw (Throwable) o1;
            }
        }
    }

    /** getObjectOrNull(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLObject; */
    public static Object getObjectOrNull(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).getOrNull(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.parser.CLObject ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLObject.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getOrNull(I)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object getOrNull(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    return oA1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getOrNull(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object getOrNull$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o1).content();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLKey) o1).getValue();
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getString(I)Ljava/lang/String; */
    public static Object getString(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).content();
                    return oA1;
                case 2:
                    o0 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "no string at index ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o0).$init(oA1, self);
                    throw (Throwable) o0;
            }
        }
    }

    /** getString(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).get(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).content();
                    return arg1;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) o0).getStrClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.androidx.constraintlayout.core.parser.CLParsingException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "no string found for key <";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ">, found [";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    arg1 = "] : ";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.constraintlayout.core.parser.CLParsingException) o2).$init(arg1, self);
                    throw (Throwable) o2;
            }
        }
    }

    /** getStringOrNull(I)Ljava/lang/String; */
    public static Object getStringOrNull(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).getOrNull(arg1);
                    i0 = (oA1 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.core.parser.CLElement) oA1).content();
                    return oA1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getStringOrNull(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getStringOrNull$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).getOrNull(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.parser.CLString ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.parser.CLElement) arg1).content();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** has(Ljava/lang/String;)Z */
    public static int has(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.parser.CLKey ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o1 = ((api.androidx.constraintlayout.core.parser.CLElement) o1).content();
                    i1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (i1 == 0) { block = 1; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** names()Ljava/util/ArrayList; */
    public static Object names(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.parser.CLElement.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.parser.CLKey ? 1 : 0);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o2).content();
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** put(Ljava/lang/String;Landroidx/constraintlayout/core/parser/CLElement;)V */
    public static void put(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) o1).content();
                    i2 = ((api.java.lang.String) o2).$equals(arg1);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.parser.CLKey) o1).set(arg2);
                    return;
                case 4:
                    arg1 = api.androidx.constraintlayout.core.parser.CLKey.allocate(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.parser.CLKey.class);
                    arg2 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    ((api.java.util.ArrayList) arg2).add(arg1);
                    return;
            }
        }
    }

    /** putNumber(Ljava/lang/String;F)V */
    public static void putNumber(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLNumber.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLNumber) o0).$init(Float.intBitsToFloat(bits2));
        ((api.androidx.constraintlayout.core.parser.CLContainer) self).put(arg1, o0);
        return;
    }

    /** remove(Ljava/lang/String;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.parser.CLKey.class);
                    o3 = ((api.androidx.constraintlayout.core.parser.CLElement) o3).content();
                    i3 = ((api.java.lang.String) o3).$equals(arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o2);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.java.util.ArrayList) o0).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    ((api.java.util.ArrayList) o1).remove(o0);
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.parser.CLElement.class);
                    i3 = ((api.java.lang.StringBuilder) o0).length();
                    if (i3 <= 0) { block = 4; continue; }
                case 3:
                    o3 = "; ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    block = 1; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " = <";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = " >";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
