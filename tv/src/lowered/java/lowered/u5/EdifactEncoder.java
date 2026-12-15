package lowered.u5;

/** EdifactEncoder.java (u5.f) */
public final class EdifactEncoder {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(CLjava/lang/StringBuilder;)V */
    public static void b(int arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 32;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    i0 = 63;
                    if (arg1 > i0) { block = 3; continue; }
                case 2:
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 7; continue;
                case 3:
                    i0 = 64;
                    if (arg1 < i0) { block = 6; continue; }
                case 4:
                    i1 = 94;
                    if (arg1 > i1) { block = 6; continue; }
                case 5:
                    arg1 = arg1 - i0;
                    arg1 = (char) arg1;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg1);
                    block = 7; continue;
                case 6:
                    api.u5.HighLevelEncoder.e(arg1);
                case 7:
                    return;
            }
        }
    }

    /** c(Ljava/lang/CharSequence;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = 2;
                    if (i0 < i3) { block = 3; continue; }
                case 2:
                    i4 = 1;
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i4);
                    block = 4; continue;
                case 3:
                    i4 = i1;
                case 4:
                    i5 = 3;
                    if (i0 < i5) { block = 6; continue; }
                case 5:
                    i6 = ((api.java.lang.CharSequence) arg1).charAt(i3);
                    block = 7; continue;
                case 6:
                    i6 = i1;
                case 7:
                    i7 = 4;
                    if (i0 < i7) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i5);
                case 9:
                    iA0 = i2 << 18;
                    i2 = i4 << 12;
                    iA0 = iA0 + i2;
                    i2 = i6 << 6;
                    iA0 = iA0 + i2;
                    iA0 = iA0 + i1;
                    i1 = iA0 >> 16;
                    i1 = i1 & 255;
                    i1 = (char) i1;
                    i2 = iA0 >> 8;
                    i2 = i2 & 255;
                    i2 = (char) i2;
                    iA0 = iA0 & 255;
                    iA0 = (char) iA0;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init(i5);
                    ((api.java.lang.StringBuilder) o4).append$2(i1);
                    if (i0 < i3) { block = 11; continue; }
                case 10:
                    ((api.java.lang.StringBuilder) o4).append$2(i2);
                case 11:
                    if (i0 < i5) { block = 13; continue; }
                case 12:
                    ((api.java.lang.StringBuilder) o4).append$2(iA0);
                case 13:
                    arg1 = ((api.java.lang.StringBuilder) o4).$toString();
                    return arg1;
                case 14:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "StringBuilder must not be empty";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Lu5/h;Ljava/lang/CharSequence;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = ((api.java.lang.CharSequence) arg2).length();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.u5.EncoderContext) arg1).o(i0);
                    return;
                case 4:
                    i2 = 2;
                    i3 = 1;
                    if (i1 != i3) { block = 12; continue; }
                case 5:
                    try {
                        ((api.u5.EncoderContext) arg1).p();
                        o4 = ((api.u5.EncoderContext) arg1).g();
                        i4 = ((api.u5.SymbolInfo) o4).a();
                        i5 = ((api.u5.EncoderContext) arg1).a();
                        i4 = i4 - i5;
                        i5 = ((api.u5.EncoderContext) arg1).f();
                        if (i5 <= i4) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.u5.EncoderContext) arg1).a();
                        i4 = i4 + i3;
                        ((api.u5.EncoderContext) arg1).q(i4);
                        o4 = ((api.u5.EncoderContext) arg1).g();
                        i4 = ((api.u5.SymbolInfo) o4).a();
                        i6 = ((api.u5.EncoderContext) arg1).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    i4 = i4 - i6;
                    block = 9; continue;
                case 8:
                    arg2 = caughtError;
                    block = 26; continue;
                case 9:
                    if (i5 > i4) { block = 12; continue; }
                case 10:
                    if (i4 > i2) { block = 12; continue; }
                case 11:
                    ((api.u5.EncoderContext) arg1).o(i0);
                    return;
                case 12:
                    i4 = 4;
                    if (i1 > i4) { block = 25; continue; }
                case 13:
                    i1 = i1 - i3;
                case 14:
                    try {
                        arg2 = api.u5.EdifactEncoder.c(arg2);
                        i4 = ((api.u5.EncoderContext) arg1).i();
                        i4 = i4 ^ i3;
                        if (i4 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        if (i1 > i2) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        i3 = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        if (i1 > i2) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i2 = ((api.u5.EncoderContext) arg1).a();
                        i2 = i2 + i1;
                        ((api.u5.EncoderContext) arg1).q(i2);
                        o2 = ((api.u5.EncoderContext) arg1).g();
                        i2 = ((api.u5.SymbolInfo) o2).a();
                        i4 = ((api.u5.EncoderContext) arg1).a();
                        i2 = i2 - i4;
                        i4 = 3;
                        if (i2 < i4) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        i1 = ((api.u5.EncoderContext) arg1).a();
                        i2 = ((api.java.lang.String) arg2).length();
                        i1 = i1 + i2;
                        ((api.u5.EncoderContext) arg1).q(i1);
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        if (i3 == 0) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        ((api.u5.EncoderContext) arg1).k();
                        iA1 = ((api.u5.EncoderContext) arg1).f;
                        iA1 = iA1 - i1;
                        ((api.u5.EncoderContext) arg1).f = iA1;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        ((api.u5.EncoderContext) arg1).s(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    ((api.u5.EncoderContext) arg1).o(i0);
                    return;
                case 25:
                    try {
                        arg2 = api.java.lang.IllegalStateException.$allocate();
                        o1 = "Count must not exceed 4";
                        ((api.java.lang.IllegalStateException) arg2).$init(o1);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    ((api.u5.EncoderContext) arg1).o(i0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** a(Lu5/h;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                case 1:
                    i1 = ((api.u5.EncoderContext) arg1).i();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = ((api.u5.EncoderContext) arg1).c();
                    api.u5.EdifactEncoder.b(i1, o0);
                    i1 = ((api.u5.EncoderContext) arg1).f;
                    i1 = i1 + 1;
                    ((api.u5.EncoderContext) arg1).f = i1;
                    i1 = ((api.java.lang.StringBuilder) o0).length();
                    i2 = 4;
                    if (i1 < i2) { block = 1; continue; }
                case 3:
                    o1 = api.u5.EdifactEncoder.c(o0);
                    ((api.u5.EncoderContext) arg1).s(o1);
                    i1 = 0;
                    o1 = null;
                    ((api.java.lang.StringBuilder) o0).delete(i1, i2);
                    o2 = ((api.u5.EncoderContext) arg1).d();
                    i3 = ((api.u5.EncoderContext) arg1).f;
                    i4 = ((api.u5.EdifactEncoder) self).d();
                    i2 = api.u5.HighLevelEncoder.n(o2, i3, i4);
                    i3 = ((api.u5.EdifactEncoder) self).d();
                    if (i2 == i3) { block = 1; continue; }
                case 4:
                    ((api.u5.EncoderContext) arg1).o(i1);
                case 5:
                    i1 = 31;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    api.u5.EdifactEncoder.e(arg1, o0);
                    return;
            }
        }
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = 4;
        return i0;
    }
}
