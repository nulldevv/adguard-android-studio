package lowered.com.fasterxml.jackson.core.sym;

/** com.fasterxml.jackson.core.sym.NameN */
public final class NameN {
    /** [I */
    public int[] q;
    public int q1;
    public int q2;
    public int q3;
    public int q4;
    public int qlen;

    /** <init>(Ljava/lang/String;IIIII[II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7, int arg8) throws Throwable {
        ((api.com.fasterxml.jackson.core.sym.Name) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.core.sym.NameN) self).q1 = arg3;
        ((api.com.fasterxml.jackson.core.sym.NameN) self).q2 = arg4;
        ((api.com.fasterxml.jackson.core.sym.NameN) self).q3 = arg5;
        ((api.com.fasterxml.jackson.core.sym.NameN) self).q4 = arg6;
        ((api.com.fasterxml.jackson.core.sym.NameN) self).q = arg7;
        ((api.com.fasterxml.jackson.core.sym.NameN) self).qlen = arg8;
        return;
    }

    /** _equals2([I)Z */
    public static int _equals2(Object self, Object arg1) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.NameN) self).qlen;
                    i0 = i0 + -4;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = i2 + 4;
                    i3 = ((int[]) arg1)[i3];
                    o4 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q;
                    i4 = ((int[]) o4)[i2];
                    if (i3 == i4) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** construct(Ljava/lang/String;I[II)Lcom/fasterxml/jackson/core/sym/NameN; */
    public static Object construct(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    if (arg4 < i0) { block = 6; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i5 = ((int[]) arg3)[i1];
                    i1 = 1;
                    i6 = ((int[]) arg3)[i1];
                    i1 = 2;
                    i7 = ((int[]) arg3)[i1];
                    i1 = 3;
                    i8 = ((int[]) arg3)[i1];
                    i1 = arg4 + -4;
                    if (i1 <= 0) { block = 4; continue; }
                case 2:
                    arg3 = api.java.util.Arrays.copyOfRange$3(arg3, i0, arg4);
                case 3:
                    o9 = arg3;
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    arg3 = null;
                    block = 3; continue;
                case 5:
                    arg3 = api.com.fasterxml.jackson.core.sym.NameN.$allocate();
                    o2 = arg3;
                    o3 = arg1;
                    i4 = arg2;
                    i10 = arg4;
                    ((api.com.fasterxml.jackson.core.sym.NameN) o2).$init(o3, i4, i5, i6, i7, i8, o9, i10);
                    return arg3;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** equals(I)Z */
    public static int $equals(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** equals(II)Z */
    public static int $equals$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** equals(III)Z */
    public static int $equals$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** equals([II)Z */
    public static int $equals$4(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.core.sym.NameN) self).qlen;
                    i1 = 0;
                    o1 = null;
                    if (arg2 == i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((int[]) arg1)[i1];
                    i2 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q1;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = 1;
                    i2 = ((int[]) arg1)[i0];
                    i3 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q2;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = 2;
                    i3 = ((int[]) arg1)[i2];
                    i4 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q3;
                    if (i3 == i4) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i3 = 3;
                    i4 = ((int[]) arg1)[i3];
                    i5 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q4;
                    if (i4 == i5) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    switch (arg2) {
                        case 4: block = 20; continue;
                        case 5: block = 18; continue;
                        case 6: block = 16; continue;
                        case 7: block = 14; continue;
                        case 8: block = 12; continue;
                    }
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.core.sym.NameN) self)._equals2(arg1);
                    return iA1;
                case 12:
                    arg2 = 7;
                    arg2 = ((int[]) arg1)[arg2];
                    o4 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q;
                    i3 = ((int[]) o4)[i3];
                    if (arg2 == i3) { block = 14; continue; }
                case 13:
                    return i1;
                case 14:
                    arg2 = 6;
                    arg2 = ((int[]) arg1)[arg2];
                    o3 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q;
                    i2 = ((int[]) o3)[i2];
                    if (arg2 == i2) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg2 = 5;
                    arg2 = ((int[]) arg1)[arg2];
                    o2 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q;
                    i2 = ((int[]) o2)[i0];
                    if (arg2 == i2) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    arg2 = 4;
                    iA1 = ((int[]) arg1)[arg2];
                    oA2 = ((api.com.fasterxml.jackson.core.sym.NameN) self).q;
                    arg2 = ((int[]) oA2)[i1];
                    if (iA1 == arg2) { block = 20; continue; }
                case 19:
                    return i1;
                case 20:
                    return i0;
            }
        }
    }
}
