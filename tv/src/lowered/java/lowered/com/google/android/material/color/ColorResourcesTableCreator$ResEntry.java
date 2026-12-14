package lowered.com.google.android.material.color;

/** com.google.android.material.color.ColorResourcesTableCreator$ResEntry */
public final class ColorResourcesTableCreator$ResEntry {
    public static final byte DATA_TYPE_AARRGGBB = 28;
    public static final short ENTRY_SIZE = 8;
    public static final short FLAG_PUBLIC = 2;
    public static final int SIZE = 16;
    public static final short VALUE_SIZE = 8;
    public int data;
    public int keyStringIndex;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) self).keyStringIndex = arg1;
        ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) self).data = arg2;
        return;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 8;
        o1 = api.com.google.android.material.color.ColorResourcesTableCreator.access$600(i0);
        ((api.java.io.OutputStream) arg1).write(o1);
        i1 = 2;
        o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$600(i1);
        ((api.java.io.OutputStream) arg1).write(o2);
        i2 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) self).keyStringIndex;
        o2 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i2);
        ((api.java.io.OutputStream) arg1).write(o2);
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$600(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        o0 = new byte[i1];
        ((byte[]) o0)[0] = (byte) 0;
        ((byte[]) o0)[1] = (byte) 28;
        ((api.java.io.OutputStream) arg1).write(o0);
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResEntry) self).data;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        return;
    }
}
