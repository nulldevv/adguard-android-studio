package androidx.constraintlayout.core.motion.utils;

/** TypedValues.java */
public interface TypedValues {
    public static final int BOOLEAN_MASK = 1;
    public static final int FLOAT_MASK = 4;
    public static final int INT_MASK = 2;
    public static final int STRING_MASK = 8;
    public static final String S_CUSTOM = "CUSTOM";
    public static final int TYPE_FRAME_POSITION = 100;
    public static final int TYPE_TARGET = 101;

    int getId(String text);

    boolean setValue(int value, float value2);

    boolean setValue(int value, int value2);

    boolean setValue(int value, String text);

    boolean setValue(int value, boolean flag);
}
