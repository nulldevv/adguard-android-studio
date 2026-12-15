package lowered.androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java (androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) */
public final class FlexBuffers$Blob {
    public static boolean $assertionsDisabled;
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$Blob; */
    public static Object EMPTY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob.$allocate();
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        i2 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) o0).$init(o1, i2, i2);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob.EMPTY = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Sized) self).$init(arg1, arg2, arg3);
        return;
    }

    /** empty()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Blob; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob.EMPTY;
        return o0;
    }

    /** data()Ljava/nio/ByteBuffer; */
    public static Object data(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).data();
        o0 = api.java.nio.ByteBuffer.wrap(o0);
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        ((api.java.nio.ByteBuffer) o0).position(i1);
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) self).size();
        i1 = i1 + i2;
        ((api.java.nio.ByteBuffer) o0).limit(i1);
        o0 = ((api.java.nio.ByteBuffer) o0).asReadOnlyBuffer();
        o0 = ((api.java.nio.ByteBuffer) o0).slice();
        return o0;
    }

    /** get(I)B */
    public static int get(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i1 = i1 + arg1;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).get(i1);
        return arg1;
    }

    /** getBytes()[B */
    public static Object getBytes(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) self).size();
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    i4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    i4 = i4 + i2;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o3).get(i4);
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Sized) self).$parent$size();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) self).size();
        o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).getString(i1, i2);
        return o0;
    }

    /** toString(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object $toString$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = 34;
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) self).size();
        o1 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o1).getString(i2, i3);
        ((api.java.lang.StringBuilder) arg1).append(o1);
        ((api.java.lang.StringBuilder) arg1).append$3(i0);
        return arg1;
    }
}
