package lowered.com.google.android.material.color;

/** com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader */
public final class ColorResourcesTableCreator$ResChunkHeader {
    public int chunkSize;
    public short headerSize;
    public short type;

    /** <init>(SSI)V */
    public static void initialize(Object self, int arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).type = arg1;
        ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).headerSize = arg2;
        ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).chunkSize = arg3;
        return;
    }

    /** writeTo(Ljava/io/ByteArrayOutputStream;)V */
    public static void writeTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).type;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$600(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).headerSize;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$600(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        i0 = ((api.com.google.android.material.color.ColorResourcesTableCreator$ResChunkHeader) self).chunkSize;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.access$500(i0);
        ((api.java.io.OutputStream) arg1).write(o0);
        return;
    }
}
