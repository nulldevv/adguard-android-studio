package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlexBuffers$Map */
public final class FlexBuffers$Map {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$Map; */
    public static Object EMPTY_MAP;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map.$allocate();
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        i2 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) o0).$init(o1, i2, i2);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map.EMPTY_MAP = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).$init(arg1, arg2, arg3);
        return;
    }

    /** binarySearch(Landroidx/emoji2/text/flatbuffer/FlexBuffers$KeyVector;[B)I */
    public static int binarySearch(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) arg1).size();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 > i0) { block = 7; continue; }
                case 2:
                    i2 = i1 + i0;
                    i2 = i2 >>> 1;
                    o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) arg1).get(i2);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) o3).compareTo(arg2);
                    if (i3 >= 0) { block = 4; continue; }
                case 3:
                    i2 = i2 + 1;
                    i1 = i2;
                    block = 1; continue;
                case 4:
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    i2 = i2 + -1;
                    i0 = i2;
                    block = 1; continue;
                case 6:
                    return i2;
                case 7:
                    i1 = i1 + 1;
                    iA1 = -i1;
                    return iA1;
            }
        }
    }

    /** empty()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Map; */
    public static Object empty() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map.EMPTY_MAP;
        return o0;
    }

    /** get(Ljava/lang/String;)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.nio.charset.StandardCharsets.UTF_8;
        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
        arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) self).get(arg1);
        return arg1;
    }

    /** get([B)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) self).keys();
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) o0).size();
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) self).binarySearch(o0, arg1);
                    if (iA1 < 0) { block = 3; continue; }
                case 1:
                    if (iA1 >= i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).get(iA1);
                    return arg1;
                case 3:
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.access$600();
                    return arg1;
            }
        }
    }

    /** keys()Landroidx/emoji2/text/flatbuffer/FlexBuffers$KeyVector; */
    public static Object keys(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
        i1 = i1 * 3;
        i0 = i0 - i1;
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector.$allocate();
        o2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector.$allocate();
        o3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
        i4 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o3, i0, i4);
        o5 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i6 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
        i0 = i0 + i6;
        i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o5, i0, i6);
        i5 = 4;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector) o2).$init(o3, i4, i0, i5);
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) o1).$init(o2);
        return o1;
    }

    /** toString(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object $toString(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "{ ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) self).keys();
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) self).size();
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) self).values();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    i4 = 34;
                    ((api.java.lang.StringBuilder) arg1).append$3(i4);
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) o0).get(i3);
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) o4).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    o4 = "\" : ";
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o2).get(i3);
                    o4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o4).$toString();
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    i4 = i1 + -1;
                    if (i3 == i4) { block = 4; continue; }
                case 3:
                    o4 = ", ";
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    o0 = " }";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
            }
        }
    }

    /** values()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Vector; */
    public static Object values(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.$allocate();
        o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).bb;
        i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).end;
        i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) self).byteWidth;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).$init(o1, i2, i3);
        return o0;
    }
}
