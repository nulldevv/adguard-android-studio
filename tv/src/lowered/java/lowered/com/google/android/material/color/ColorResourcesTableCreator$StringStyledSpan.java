package lowered.com.google.android.material.color;

/** com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan */
public final class ColorResourcesTableCreator$StringStyledSpan {
    public int firstCharacterIndex;
    public int lastCharacterIndex;
    public int nameReference;
    /** [B */
    public byte[] styleString;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$700(Lcom/google/android/material/color/ColorResourcesTableCreator$StringStyledSpan;)[B */
    public static Object access$700(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan) arg1).styleString;
        return arg1;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan) self).nameReference;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan) self).firstCharacterIndex;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$StringStyledSpan) self).lastCharacterIndex;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        return;
    }
}
