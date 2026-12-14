package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.MetadataList */
public final class MetadataList {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.Table) self).$init();
        return;
    }

    /** ValidateVersion()V */
    public static void ValidateVersion() throws Throwable {
        api.androidx.emoji2.text.flatbuffer.Constants.FLATBUFFERS_1_12_0();
        return;
    }

    /** access$000(ILjava/nio/ByteBuffer;)I */
    public static int access$000(int arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.emoji2.text.flatbuffer.Table.__indirect(arg1, arg2);
        return arg1;
    }

    /** addList(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void addList(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addOffset(i0, arg2, i1);
        return;
    }

    /** addSourceSha(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void addSourceSha(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addOffset(i0, arg2, i1);
        return;
    }

    /** addVersion(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void addVersion(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addInt(i0, arg2, i0);
        return;
    }

    /** createListVector(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;[I)I */
    public static int createListVector(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 4;
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startVector(i1, i0, i1);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    i1 = ((int[]) arg2)[i0];
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addOffset(i1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).endVector();
                    return iA0;
            }
        }
    }

    /** createMetadataList(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;III)I */
    public static int createMetadataList(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = 3;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startTable(i0);
        api.androidx.emoji2.text.flatbuffer.MetadataList.addSourceSha(arg1, arg4);
        api.androidx.emoji2.text.flatbuffer.MetadataList.addList(arg1, arg3);
        api.androidx.emoji2.text.flatbuffer.MetadataList.addVersion(arg1, arg2);
        iA0 = api.androidx.emoji2.text.flatbuffer.MetadataList.endMetadataList(arg1);
        return iA0;
    }

    /** endMetadataList(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;)I */
    public static int endMetadataList(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).endTable();
        return iA0;
    }

    /** finishMetadataListBuffer(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void finishMetadataListBuffer(Object arg1, int arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).finish(arg2);
        return;
    }

    /** finishSizePrefixedMetadataListBuffer(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void finishSizePrefixedMetadataListBuffer(Object arg1, int arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).finishSizePrefixed(arg2);
        return;
    }

    /** getRootAsMetadataList(Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object getRootAsMetadataList(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.MetadataList.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.MetadataList) o0).$init();
        arg1 = api.androidx.emoji2.text.flatbuffer.MetadataList.getRootAsMetadataList(arg1, o0);
        return arg1;
    }

    /** getRootAsMetadataList(Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/MetadataList;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object getRootAsMetadataList$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(o0);
        i0 = ((api.java.nio.Buffer) arg1).position();
        i0 = ((api.java.nio.ByteBuffer) arg1).getInt(i0);
        i1 = ((api.java.nio.Buffer) arg1).position();
        i0 = i0 + i1;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) arg2).__assign(i0, arg1);
        return arg1;
    }

    /** startListVector(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void startListVector(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startVector(i0, arg2, i0);
        return;
    }

    /** startMetadataList(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;)V */
    public static void startMetadataList(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 3;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startTable(i0);
        return;
    }

    /** __assign(ILjava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object __assign(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.MetadataList) self).__init(arg1, arg2);
        return self;
    }

    /** __init(ILjava/nio/ByteBuffer;)V */
    public static void __init(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.Table) self).__reset(arg1, arg2);
        return;
    }

    /** list(I)Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object list(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.MetadataItem.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).$init();
        oA1 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) self).list(o0, arg1);
        return oA1;
    }

    /** list(Landroidx/emoji2/text/flatbuffer/MetadataItem;I)Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object list$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(i0);
                    arg2 = arg2 * 4;
                    i0 = i0 + arg2;
                    arg2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__indirect(i0);
                    o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) arg1).__assign(arg2, o0);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** listLength()I */
    public static int listLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_len(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** listVector()Landroidx/emoji2/text/flatbuffer/MetadataItem$Vector; */
    public static Object listVector(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.MetadataItem$Vector.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.MetadataItem$Vector) o0).$init();
        o0 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) self).listVector(o0);
        return o0;
    }

    /** listVector(Landroidx/emoji2/text/flatbuffer/MetadataItem$Vector;)Landroidx/emoji2/text/flatbuffer/MetadataItem$Vector; */
    public static Object listVector$2(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(i0);
                    i1 = 4;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem$Vector) arg1).__assign(i0, i1, o2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** sourceSha()Ljava/lang/String; */
    public static Object sourceSha(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i1;
                    o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__string(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** sourceShaAsByteBuffer()Ljava/nio/ByteBuffer; */
    public static Object sourceShaAsByteBuffer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 8;
        i1 = 1;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_as_bytebuffer(i0, i1);
        return o0;
    }

    /** sourceShaInByteBuffer(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer; */
    public static Object sourceShaInByteBuffer(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 8;
        i1 = 1;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_in_bytebuffer(arg1, i0, i1);
        return arg1;
    }

    /** version()I */
    public static int version(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i2;
                    i0 = ((api.java.nio.ByteBuffer) o1).getInt(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
