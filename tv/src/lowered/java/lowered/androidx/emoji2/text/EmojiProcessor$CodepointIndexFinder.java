package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiProcessor$CodepointIndexFinder */
public final class EmojiProcessor$CodepointIndexFinder {
    public static final int INVALID_INDEX = -1;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findIndexBackward(Ljava/lang/CharSequence;II)I */
    public static int findIndexBackward(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = -1;
                    if (arg2 < 0) { block = 22; continue; }
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    if (arg3 >= 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i2 = i0;
                case 7:
                    if (arg3 != 0) { block = 9; continue; }
                case 8:
                    return arg2;
                case 9:
                    arg2 = arg2 + -1;
                    if (arg2 >= 0) { block = 13; continue; }
                case 10:
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    return i0;
                case 13:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    if (i2 == 0) { block = 17; continue; }
                case 14:
                    i2 = api.java.lang.Character.isHighSurrogate(i3);
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg3 = arg3 + -1;
                    block = 6; continue;
                case 17:
                    i4 = api.java.lang.Character.isSurrogate(i3);
                    if (i4 != 0) { block = 19; continue; }
                case 18:
                    arg3 = arg3 + -1;
                    block = 7; continue;
                case 19:
                    i2 = api.java.lang.Character.isHighSurrogate(i3);
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    return i1;
                case 21:
                    i2 = 1;
                    block = 7; continue;
                case 22:
                    return i1;
            }
        }
    }

    /** findIndexForward(Ljava/lang/CharSequence;II)I */
    public static int findIndexForward(Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = -1;
                    if (arg2 < 0) { block = 22; continue; }
                case 1:
                    if (i0 >= arg2) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    if (arg3 >= 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    i3 = i2;
                case 7:
                    if (arg3 != 0) { block = 9; continue; }
                case 8:
                    return arg2;
                case 9:
                    if (arg2 < i0) { block = 13; continue; }
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    return i0;
                case 13:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(arg2);
                    if (i3 == 0) { block = 17; continue; }
                case 14:
                    i3 = api.java.lang.Character.isLowSurrogate(i4);
                    if (i3 != 0) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg3 = arg3 + -1;
                    arg2 = arg2 + 1;
                    block = 6; continue;
                case 17:
                    i5 = api.java.lang.Character.isSurrogate(i4);
                    if (i5 != 0) { block = 19; continue; }
                case 18:
                    arg3 = arg3 + -1;
                    arg2 = arg2 + 1;
                    block = 7; continue;
                case 19:
                    i3 = api.java.lang.Character.isLowSurrogate(i4);
                    if (i3 == 0) { block = 21; continue; }
                case 20:
                    return i1;
                case 21:
                    arg2 = arg2 + 1;
                    i3 = 1;
                    block = 7; continue;
                case 22:
                    return i1;
            }
        }
    }
}
