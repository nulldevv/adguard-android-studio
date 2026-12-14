package lowered.androidx.core.text;

/** androidx.core.text.BidiFormatter$DirectionalityEstimator */
public final class BidiFormatter$DirectionalityEstimator {
    /** [B */
    public static byte[] DIR_TYPE_CACHE;
    public static final int DIR_TYPE_CACHE_SIZE = 1792;
    public int charIndex;
    public boolean isHtml;
    public char lastChar;
    public int length;
    /** Ljava/lang/CharSequence; */
    public Object text;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1792;
                    o1 = new byte[i0];
                    api.androidx.core.text.BidiFormatter$DirectionalityEstimator.DIR_TYPE_CACHE = o1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.DIR_TYPE_CACHE;
                    i3 = api.java.lang.Character.getDirectionality(i1);
                    ((byte[]) o2)[i1] = (byte) i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/CharSequence;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text = arg1;
        ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).isHtml = arg2;
        iA1 = ((api.java.lang.CharSequence) arg1).length();
        ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length = iA1;
        return;
    }

    /** getCachedDirectionality(C)B */
    public static int getCachedDirectionality(int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1792;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.DIR_TYPE_CACHE;
                    arg1 = ((byte[]) o0)[arg1];
                    block = 3; continue;
                case 2:
                    arg1 = api.java.lang.Character.getDirectionality$2(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** skipEntityBackward()B */
    public static int skipEntityBackward(Object self) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                case 1:
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i2 = 59;
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = i1 + -1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i1;
                    i1 = ((api.java.lang.CharSequence) o3).charAt(i1);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i1;
                    i3 = 38;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    i0 = 12;
                    return i0;
                case 4:
                    if (i1 != i2) { block = 1; continue; }
                case 5:
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i2;
                    i0 = 13;
                    return i0;
            }
        }
    }

    /** skipEntityForward()B */
    public static int skipEntityForward(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length;
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i2 = i0 + 1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i2;
                    i0 = ((api.java.lang.CharSequence) o1).charAt(i0);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i0;
                    i1 = 59;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    i0 = 12;
                    return i0;
            }
        }
    }

    /** skipTagBackward()B */
    public static int skipTagBackward(Object self) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                case 1:
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i2 = 62;
                    if (i1 <= 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = i1 + -1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i1;
                    i1 = ((api.java.lang.CharSequence) o3).charAt(i1);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i1;
                    i3 = 60;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    i0 = 12;
                    return i0;
                case 4:
                    if (i1 != i2) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    i2 = 34;
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    i2 = 39;
                    if (i1 != i2) { block = 1; continue; }
                case 8:
                    i2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    if (i2 <= 0) { block = 1; continue; }
                case 9:
                    o3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i2 = i2 + -1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i2;
                    i2 = ((api.java.lang.CharSequence) o3).charAt(i2);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i2;
                    if (i2 == i1) { block = 1; continue; }
                case 10:
                    block = 8; continue;
                case 11:
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i2;
                    i0 = 13;
                    return i0;
            }
        }
    }

    /** skipTagForward()B */
    public static int skipTagForward(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                case 1:
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length;
                    if (i1 >= i2) { block = 9; continue; }
                case 2:
                    o2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i3 = i1 + 1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i3;
                    i1 = ((api.java.lang.CharSequence) o2).charAt(i1);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i1;
                    i2 = 62;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i0 = 12;
                    return i0;
                case 4:
                    i2 = 34;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    i2 = 39;
                    if (i1 != i2) { block = 1; continue; }
                case 6:
                    i2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length;
                    if (i2 >= i3) { block = 1; continue; }
                case 7:
                    o3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i4 = i2 + 1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i4;
                    i2 = ((api.java.lang.CharSequence) o3).charAt(i2);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i2;
                    if (i2 == i1) { block = 1; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    i0 = 60;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i0;
                    i0 = 13;
                    return i0;
            }
        }
    }

    /** dirTypeBackward()B */
    public static int dirTypeBackward(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i1 = i1 + -1;
                    i0 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i0;
                    i0 = api.java.lang.Character.isLowSurrogate(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i0 = api.java.lang.Character.codePointBefore(o0, i1);
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i2 = api.java.lang.Character.charCount(i0);
                    i1 = i1 - i2;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i1;
                    i0 = api.java.lang.Character.getDirectionality(i0);
                    return i0;
                case 2:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i0 = i0 + -1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar;
                    i0 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.getCachedDirectionality(i0);
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).isHtml;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar;
                    i2 = 62;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).skipTagBackward();
                    block = 7; continue;
                case 5:
                    i2 = 59;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).skipEntityBackward();
                case 7:
                    return i0;
            }
        }
    }

    /** dirTypeForward()B */
    public static int dirTypeForward(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i0 = ((api.java.lang.CharSequence) o0).charAt(i1);
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar = i0;
                    i0 = api.java.lang.Character.isHighSurrogate(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).text;
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i0 = api.java.lang.Character.codePointAt(o0, i1);
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i2 = api.java.lang.Character.charCount(i0);
                    i1 = i1 + i2;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i1;
                    i0 = api.java.lang.Character.getDirectionality(i0);
                    return i0;
                case 2:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i0 = i0 + 1;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar;
                    i0 = api.androidx.core.text.BidiFormatter$DirectionalityEstimator.getCachedDirectionality(i0);
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).isHtml;
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).lastChar;
                    i2 = 60;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).skipTagForward();
                    block = 7; continue;
                case 5:
                    i2 = 38;
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).skipEntityForward();
                case 7:
                    return i0;
            }
        }
    }

    /** getEntryDir()I */
    public static int getEntryDir(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    i1 = i0;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    i4 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    i5 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length;
                    i6 = -1;
                    i7 = 1;
                    if (i4 >= i5) { block = 17; continue; }
                case 2:
                    if (i1 != 0) { block = 17; continue; }
                case 3:
                    i4 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).dirTypeForward();
                    if (i4 == 0) { block = 14; continue; }
                case 4:
                    if (i4 == i7) { block = 12; continue; }
                case 5:
                    i5 = 2;
                    if (i4 == i5) { block = 12; continue; }
                case 6:
                    i5 = 9;
                    if (i4 == i5) { block = 1; continue; }
                case 7:
                    switch (i4) {
                        case 14: block = 11; continue;
                        case 15: block = 11; continue;
                        case 16: block = 10; continue;
                        case 17: block = 10; continue;
                        case 18: block = 9; continue;
                    }
                case 8:
                    block = 16; continue;
                case 9:
                    i3 = i3 + -1;
                    i2 = i0;
                    block = 1; continue;
                case 10:
                    i3 = i3 + 1;
                    i2 = i7;
                    block = 1; continue;
                case 11:
                    i3 = i3 + 1;
                    i2 = i6;
                    block = 1; continue;
                case 12:
                    if (i3 != 0) { block = 16; continue; }
                case 13:
                    return i7;
                case 14:
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    return i6;
                case 16:
                    i1 = i3;
                    block = 1; continue;
                case 17:
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    return i0;
                case 19:
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    return i2;
                case 21:
                    i2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    if (i2 <= 0) { block = 30; continue; }
                case 22:
                    i2 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).dirTypeBackward();
                    switch (i2) {
                        case 14: block = 28; continue;
                        case 15: block = 28; continue;
                        case 16: block = 25; continue;
                        case 17: block = 25; continue;
                        case 18: block = 24; continue;
                    }
                case 23:
                    block = 21; continue;
                case 24:
                    i3 = i3 + 1;
                    block = 21; continue;
                case 25:
                    if (i1 != i3) { block = 27; continue; }
                case 26:
                    return i7;
                case 27:
                    i3 = i3 + -1;
                    block = 21; continue;
                case 28:
                    if (i1 != i3) { block = 27; continue; }
                case 29:
                    return i6;
                case 30:
                    return i0;
            }
        }
    }

    /** getExitDir()I */
    public static int getExitDir(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).length;
                    ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex = i0;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = i1;
                case 2:
                    i3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).charIndex;
                    if (i3 <= 0) { block = 24; continue; }
                case 3:
                    i3 = ((api.androidx.core.text.BidiFormatter$DirectionalityEstimator) self).dirTypeBackward();
                    i4 = -1;
                    if (i3 == 0) { block = 20; continue; }
                case 4:
                    i5 = 1;
                    if (i3 == i5) { block = 16; continue; }
                case 5:
                    i6 = 2;
                    if (i3 == i6) { block = 16; continue; }
                case 6:
                    i6 = 9;
                    if (i3 == i6) { block = 2; continue; }
                case 7:
                    switch (i3) {
                        case 14: block = 14; continue;
                        case 15: block = 14; continue;
                        case 16: block = 11; continue;
                        case 17: block = 11; continue;
                        case 18: block = 10; continue;
                    }
                case 8:
                    if (i2 != 0) { block = 2; continue; }
                case 9:
                    block = 23; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 11:
                    if (i2 != i1) { block = 13; continue; }
                case 12:
                    return i5;
                case 13:
                    i1 = i1 + -1;
                    block = 2; continue;
                case 14:
                    if (i2 != i1) { block = 13; continue; }
                case 15:
                    return i4;
                case 16:
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i5;
                case 18:
                    if (i2 != 0) { block = 2; continue; }
                case 19:
                    block = 23; continue;
                case 20:
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i4;
                case 22:
                    if (i2 != 0) { block = 2; continue; }
                case 23:
                    block = 1; continue;
                case 24:
                    return i0;
            }
        }
    }
}
