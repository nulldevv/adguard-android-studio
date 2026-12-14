package lowered.androidx.constraintlayout.core.parser;

/** androidx.constraintlayout.core.parser.CLArray */
public final class CLArray {

    /** <init>([C)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.parser.CLContainer) self).$init(arg1);
        return;
    }

    /** allocate([C)Landroidx/constraintlayout/core/parser/CLElement; */
    public static Object allocate(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.parser.CLArray.$allocate();
        ((api.androidx.constraintlayout.core.parser.CLArray) o0).$init(arg1);
        return o0;
    }

    /** toFormattedJSON(II)Ljava/lang/String; */
    public static Object toFormattedJSON(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.parser.CLArray) self).toJSON();
                    if (arg2 > 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.java.lang.String) o1).length();
                    i2 = i2 + arg1;
                    i3 = api.androidx.constraintlayout.core.parser.CLElement.MAX_LINE;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 10; continue;
                case 3:
                    o1 = "[\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i2 = 1;
                    i3 = i2;
                case 4:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.parser.CLElement.class);
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    o5 = ",\n";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    block = 8; continue;
                case 7:
                    i3 = 0;
                    o3 = null;
                case 8:
                    i5 = api.androidx.constraintlayout.core.parser.CLElement.BASE_INDENT;
                    i5 = i5 + arg1;
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).addIndent(o0, i5);
                    i5 = api.androidx.constraintlayout.core.parser.CLElement.BASE_INDENT;
                    i5 = i5 + arg1;
                    i6 = arg2 + -1;
                    o4 = ((api.androidx.constraintlayout.core.parser.CLElement) o4).toFormattedJSON(i5, i6);
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 4; continue;
                case 9:
                    oA2 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.androidx.constraintlayout.core.parser.CLElement) self).addIndent(o0, arg1);
                    oA1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                case 10:
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA1;
            }
        }
    }

    /** toJSON()Ljava/lang/String; */
    public static Object toJSON(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.androidx.constraintlayout.core.parser.CLElement) self).getDebugName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    o4 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    if (i3 >= i4) { block = 6; continue; }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o4 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    o4 = ((api.androidx.constraintlayout.core.parser.CLContainer) self).mElements;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.parser.CLElement.class);
                    o4 = ((api.androidx.constraintlayout.core.parser.CLElement) o4).toJSON();
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
