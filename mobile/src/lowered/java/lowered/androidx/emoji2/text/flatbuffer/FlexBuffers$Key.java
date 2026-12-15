package lowered.androidx.emoji2.text.flatbuffer;

/** FlexBuffers.java (androidx.emoji2.text.flatbuffer.FlexBuffers$Key) */
public final class FlexBuffers$Key {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$Key; */
    public static Object EMPTY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.$allocate();
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        i2 = 0;
        o2 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) o0).$init(o1, i2, i2);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.EMPTY = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).$init(arg1, arg2, arg3);
        return;
    }

    /** access$700()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Key; */
    public static Object access$700() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.EMPTY;
        return o0;
    }

    /** empty()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Key; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.EMPTY;
        return o0;
    }

    /** compareTo([B)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o2).get(i0);
                    i3 = ((byte[]) arg1)[i1];
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    i2 = i2 - i3;
                    return i2;
                case 3:
                    i0 = i0 + 1;
                    i1 = i1 + 1;
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 != i4) { block = 5; continue; }
                case 4:
                    i2 = i2 - i3;
                    return i2;
                case 5:
                    if (i2 == i3) { block = 1; continue; }
                case 6:
                    i2 = i2 - i3;
                    return i2;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.class);
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) arg1).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    if (i0 != i2) { block = 5; continue; }
                case 3:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) arg1).byteWidth;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
        i0 = i0 ^ i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o1).get(i0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    i0 = i0 - i1;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o2).getString(i1, i0);
                    return o0;
                case 3:
                    i0 = i0 + 1;
                    block = 1; continue;
            }
        }
    }

    /** toString(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object $toString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) self).$toString();
        ((api.java.lang.StringBuilder) arg1).append(o0);
        return arg1;
    }
}
