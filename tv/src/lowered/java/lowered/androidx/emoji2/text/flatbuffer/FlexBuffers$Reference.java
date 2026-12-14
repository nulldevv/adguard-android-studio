package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlexBuffers$Reference */
public final class FlexBuffers$Reference {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object NULL_REFERENCE;
    /** Landroidx/emoji2/text/flatbuffer/ReadBuf; */
    public Object bb;
    public int byteWidth;
    public int end;
    public int parentWidth;
    public int type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.$allocate();
        o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$000();
        i2 = 0;
        o2 = null;
        i3 = 1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o0).$init(o1, i2, i3, i2);
        api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.NULL_REFERENCE = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;III)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        i0 = arg4 & 3;
        i1 = 1;
        i6 = i1 << i0;
        i7 = arg4 >> 2;
        o2 = self;
        o3 = arg1;
        i4 = arg2;
        i5 = arg3;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o2).$init(o3, i4, i5, i6, i7);
        return;
    }

    /** <init>(Landroidx/emoji2/text/flatbuffer/ReadBuf;IIII)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb = arg1;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end = arg2;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth = arg3;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth = arg4;
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type = arg5;
        return;
    }

    /** access$600()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Reference; */
    public static Object access$600() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference.NULL_REFERENCE;
        return o0;
    }

    /** asBlob()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Blob; */
    public static Object asBlob(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isBlob();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isString();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob.empty();
                    return o0;
                case 4:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) o0).$init(o1, i2, i3);
                    return o0;
            }
        }
    }

    /** asBoolean()Z */
    public static int asBoolean(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isBoolean();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).get(i3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    l3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asUInt();
                    l5 = 0L;
                    i0 = Long.compare(l3, l5);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
            }
        }
    }

    /** asFloat()D */
    public static double asFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    return Double.longBitsToDouble(l0);
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 17; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 16; continue; }
                case 4:
                    i1 = 5;
                    if (i0 == i1) { block = 15; continue; }
                case 5:
                    i1 = 6;
                    if (i0 == i1) { block = 14; continue; }
                case 6:
                    i1 = 7;
                    if (i0 == i1) { block = 13; continue; }
                case 7:
                    i1 = 8;
                    if (i0 == i1) { block = 12; continue; }
                case 8:
                    i1 = 10;
                    if (i0 == i1) { block = 11; continue; }
                case 9:
                    i1 = 26;
                    if (i0 == i1) { block = 16; continue; }
                case 10:
                    l0 = 0L;
                    return Double.longBitsToDouble(l0);
                case 11:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).size();
                    l0 = Double.doubleToRawLongBits((double) i0);
                    return Double.longBitsToDouble(l0);
                case 12:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    return Double.longBitsToDouble(l0);
                case 13:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    l0 = Double.doubleToRawLongBits((double) l0);
                    return Double.longBitsToDouble(l0);
                case 14:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    l0 = Double.doubleToRawLongBits((double) i0);
                    return Double.longBitsToDouble(l0);
                case 15:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asString();
                    l0 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o0));
                    return Double.longBitsToDouble(l0);
                case 16:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    l0 = Double.doubleToRawLongBits((double) l0);
                    return Double.longBitsToDouble(l0);
                case 17:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    l0 = Double.doubleToRawLongBits((double) i0);
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** asInt()I */
    public static int asInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    return i0;
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 18; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 17; continue; }
                case 4:
                    i1 = 5;
                    if (i0 == i1) { block = 16; continue; }
                case 5:
                    i1 = 6;
                    if (i0 == i1) { block = 15; continue; }
                case 6:
                    i1 = 7;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i1 = 8;
                    if (i0 == i1) { block = 13; continue; }
                case 8:
                    i1 = 10;
                    if (i0 == i1) { block = 12; continue; }
                case 9:
                    i1 = 26;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 11:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    return i0;
                case 12:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).size();
                    return i0;
                case 13:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    i0 = (int) Double.longBitsToDouble(l0);
                    return i0;
                case 14:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    i0 = (int) l0;
                    return i0;
                case 15:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    return i0;
                case 16:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asString();
                    i0 = api.java.lang.Integer.parseInt(o0);
                    return i0;
                case 17:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    i0 = (int) Double.longBitsToDouble(l0);
                    return i0;
                case 18:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    i0 = (int) l0;
                    return i0;
            }
        }
    }

    /** asKey()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Key; */
    public static Object asKey(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isKey();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) o0).$init(o1, i2, i3);
                    return o0;
                case 2:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.empty();
                    return o0;
            }
        }
    }

    /** asLong()J */
    public static long asLong(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(o0, i1, i2);
                    return l0;
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 20; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 19; continue; }
                case 4:
                    i1 = 5;
                    l2 = 0L;
                    if (i0 == i1) { block = 16; continue; }
                case 5:
                    i1 = 6;
                    if (i0 == i1) { block = 15; continue; }
                case 6:
                    i1 = 7;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i1 = 8;
                    if (i0 == i1) { block = 13; continue; }
                case 8:
                    i1 = 10;
                    if (i0 == i1) { block = 12; continue; }
                case 9:
                    i1 = 26;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    return l2;
                case 11:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    l0 = (long) i0;
                    return l0;
                case 12:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).size();
                    l0 = (long) i0;
                    return l0;
                case 13:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    return l0;
                case 14:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    return l0;
                case 15:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(o0, i1, i2);
                    return l0;
                case 16:
                    try {
                        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asString();
                        l0 = api.java.lang.Long.parseLong(o0);
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    return l0;
                case 18:
                    return l2;
                case 19:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    return l0;
                case 20:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    return l0;
            }
        }
    }

    /** asMap()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Map; */
    public static Object asMap(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isMap();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) o0).$init(o1, i2, i3);
                    return o0;
                case 2:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map.empty();
                    return o0;
            }
        }
    }

    /** asString()Ljava/lang/String; */
    public static Object asString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isString();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i3 = i0 - i2;
                    l1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o1, i3, i2);
                    i1 = (int) l1;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o2).getString(i0, i1);
                    return o0;
                case 2:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isKey();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i1 = i0;
                case 4:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o2).get(i1);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = i1 - i0;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o2).getString(i0, i1);
                    return o0;
                case 6:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 7:
                    o0 = "";
                    return o0;
            }
        }
    }

    /** asUInt()J */
    public static long asUInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    return l0;
                case 2:
                    i1 = 1;
                    if (i0 == i1) { block = 18; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 17; continue; }
                case 4:
                    i1 = 10;
                    if (i0 == i1) { block = 16; continue; }
                case 5:
                    i1 = 26;
                    if (i0 == i1) { block = 15; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 14; continue; }
                case 7:
                    i1 = 6;
                    if (i0 == i1) { block = 13; continue; }
                case 8:
                    i1 = 7;
                    if (i0 == i1) { block = 12; continue; }
                case 9:
                    i1 = 8;
                    if (i0 == i1) { block = 11; continue; }
                case 10:
                    l0 = 0L;
                    return l0;
                case 11:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    return l0;
                case 12:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$300(o0, i1, i2);
                    return l0;
                case 13:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o0, i1, i2);
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(o0, i1, i2);
                    return l0;
                case 14:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asString();
                    l0 = api.java.lang.Long.parseLong(o0);
                    return l0;
                case 15:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$100(o0, i1, i2);
                    l0 = (long) i0;
                    return l0;
                case 16:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).size();
                    l0 = (long) i0;
                    return l0;
                case 17:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = Double.doubleToRawLongBits(api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$400(o0, i1, i2));
                    l0 = (long) Double.longBitsToDouble(l0);
                    return l0;
                case 18:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    l0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$500(o0, i1, i2);
                    return l0;
            }
        }
    }

    /** asVector()Landroidx/emoji2/text/flatbuffer/FlexBuffers$Vector; */
    public static Object asVector(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isVector();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).$init(o1, i2, i3);
                    return o0;
                case 2:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 15;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i4 = 4;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector) o0).$init(o1, i2, i3, i4);
                    return o0;
                case 4:
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVector(i0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector.$allocate();
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).end;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).parentWidth;
                    i2 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o1, i2, i3);
                    i3 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).byteWidth;
                    i4 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i4 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.toTypedVectorElementType(i4);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector) o0).$init(o1, i2, i3, i4);
                    return o0;
                case 6:
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector.empty();
                    return o0;
            }
        }
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
        return i0;
    }

    /** isBlob()Z */
    public static int isBlob(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 25;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isBoolean()Z */
    public static int isBoolean(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 26;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isFloat()Z */
    public static int isFloat(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 3;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 8;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isInt()Z */
    public static int isInt(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 6;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** isIntOrUInt()Z */
    public static int isIntOrUInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isInt();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isUInt();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isKey()Z */
    public static int isKey(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 4;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isMap()Z */
    public static int isMap(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 9;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isNull()Z */
    public static int isNull(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    if (i0 != 0) { block = 2; continue; }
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

    /** isNumeric()Z */
    public static int isNumeric(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isIntOrUInt();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).isFloat();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isString()Z */
    public static int isString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 5;
                    if (i0 != i1) { block = 2; continue; }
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

    /** isTypedVector()Z */
    public static int isTypedVector(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
        i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.isTypedVector(i0);
        return i0;
    }

    /** isUInt()Z */
    public static int isUInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 7;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isVector()Z */
    public static int isVector(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 10;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 9;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 128;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).$toString(o0);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** toString(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public static Object $toString$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    i1 = 36;
                    if (i0 == i1) { block = 14; continue; }
                case 1:
                    i1 = 34;
                    switch (i0) {
                        case 0: block = 13; continue;
                        case 1: block = 12; continue;
                        case 2: block = 11; continue;
                        case 3: block = 10; continue;
                        case 4: block = 9; continue;
                        case 5: block = 8; continue;
                        case 6: block = 12; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 14; continue;
                        case 12: block = 14; continue;
                        case 13: block = 14; continue;
                        case 14: block = 14; continue;
                        case 15: block = 14; continue;
                        case 16: block = 5; continue;
                        case 17: block = 5; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                        case 21: block = 5; continue;
                        case 22: block = 5; continue;
                        case 23: block = 5; continue;
                        case 24: block = 5; continue;
                        case 25: block = 4; continue;
                        case 26: block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asBoolean();
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    return arg1;
                case 4:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asBlob();
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Blob) o0).$toString(arg1);
                    return arg1;
                case 5:
                    arg1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$FlexBufferException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "not_implemented:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).type;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$FlexBufferException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).$toString(arg1);
                    return arg1;
                case 7:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asMap();
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Map) o0).$toString(arg1);
                    return arg1;
                case 8:
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asString();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    return arg1;
                case 9:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asKey();
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) o0).$toString(arg1);
                    ((api.java.lang.StringBuilder) arg1).append$2(i1);
                    return arg1;
                case 10:
                    l0 = Double.doubleToRawLongBits(((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asFloat());
                    ((api.java.lang.StringBuilder) arg1).append(Double.longBitsToDouble(l0));
                    return arg1;
                case 11:
                    l0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asUInt();
                    ((api.java.lang.StringBuilder) arg1).append(l0);
                    return arg1;
                case 12:
                    l0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asLong();
                    ((api.java.lang.StringBuilder) arg1).append(l0);
                    return arg1;
                case 13:
                    o0 = "null";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    return arg1;
                case 14:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) self).asVector();
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    return arg1;
            }
        }
    }
}
