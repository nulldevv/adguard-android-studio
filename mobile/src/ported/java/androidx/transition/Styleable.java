package androidx.transition;

/** Styleable.java */
class Styleable {
    static final int[] ARC_MOTION;
    static final int[] CHANGE_BOUNDS;
    static final int[] CHANGE_TRANSFORM;
    static final int[] FADE;
    static final int[] PATTERN_PATH_MOTION;
    static final int[] SLIDE;
    static final int[] TRANSITION;
    static final int[] TRANSITION_MANAGER;
    static final int[] TRANSITION_SET;
    static final int[] TRANSITION_TARGET;
    static final int[] VISIBILITY_TRANSITION;

    static {
        int[] array = new int[6];
        array[0] = 0x101002f;
        array[1] = 0x10103dc;
        array[2] = 0x1010441;
        array[3] = 0x1010442;
        array[4] = 0x101044d;
        array[5] = 0x101044e;
        TRANSITION_TARGET = array;
        int[] array2 = new int[] {0x10103dd, 0x10103de, 0x10103df};
        TRANSITION_MANAGER = array2;
        int[] array3 = new int[] {0x1010141, 0x1010198, 0x10103e2, 0x101044f};
        TRANSITION = array3;
        int[] array4 = new int[] {0x10104cf};
        CHANGE_BOUNDS = array4;
        int[] array5 = new int[] {0x101047c};
        VISIBILITY_TRANSITION = array5;
        int[] array6 = new int[] {0x10103e1};
        FADE = array6;
        int[] array7 = new int[] {0x10104bc, 0x10104bd};
        CHANGE_TRANSFORM = array7;
        int[] array8 = new int[] {0x1010430};
        SLIDE = array8;
        int[] array9 = new int[] {0x10103e0};
        TRANSITION_SET = array9;
        int[] array10 = new int[] {0x101047d, 0x101047e, 0x101047f};
        ARC_MOTION = array10;
        int[] array11 = new int[] {0x10104ca};
        PATTERN_PATH_MOTION = array11;
    }

    private Styleable() {}
}
