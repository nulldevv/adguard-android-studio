package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlexBuffers$Vector */
public final class FlexBuffers$Vector {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$Vector; */
    public static Object EMPTY_VECTOR;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.$allocate();
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        i2 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).$init(o1, i2, i2);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.EMPTY_VECTOR = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Sized) self).$init(arg1, arg2, arg3);
        return;
    }

    /** empty()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Vector; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.EMPTY_VECTOR;
        return o0;
    }

    /** get(I)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o2 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).size();
                    l0 = (long) i0;
                    l2 = (long) arg1;
                    i4 = Long.compare(l2, l0);
                    if (i4 < 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.access$600();
                    return oA1;
                case 2:
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    i5 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    l5 = (long) i5;
                    i7 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
                    l7 = (long) i7;
                    l0 = l0 * l7;
                    l5 = l5 + l0;
                    l5 = l5 + l2;
                    i0 = (int) l5;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o4).get(i0);
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned.byteToUnsignedInt(i0);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
                    arg1 = arg1 * i2;
                    i1 = i1 + arg1;
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.$allocate();
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) oA1).$init(o2, i1, i3, i0);
                    return oA1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.EMPTY_VECTOR;
                    if (self != o0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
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
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).$parent$$toString();
        return o0;
    }

    /** toString(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object $toString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "[ ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).get(i1);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o2).$toString(arg1);
                    i2 = i0 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = " ]";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }
}
