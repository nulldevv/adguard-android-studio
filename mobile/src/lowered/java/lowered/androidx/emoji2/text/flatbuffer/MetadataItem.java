package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.MetadataItem */
public final class MetadataItem {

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

    /** addCodepoints(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void addCodepoints(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 6;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addOffset(i0, arg2, i1);
        return;
    }

    /** addCompatAdded(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;S)V */
    public static void addCompatAdded(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 3;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addShort(i0, arg2, i1);
        return;
    }

    /** addEmojiStyle(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;Z)V */
    public static void addEmojiStyle(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addBoolean(i0, arg2, i1);
        return;
    }

    /** addHeight(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;S)V */
    public static void addHeight(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 5;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addShort(i0, arg2, i1);
        return;
    }

    /** addId(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void addId(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addInt(i0, arg2, i0);
        return;
    }

    /** addSdkAdded(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;S)V */
    public static void addSdkAdded(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addShort(i0, arg2, i1);
        return;
    }

    /** addWidth(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;S)V */
    public static void addWidth(Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 4;
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addShort(i0, arg2, i1);
        return;
    }

    /** createCodepointsVector(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;[I)I */
    public static int createCodepointsVector(Object arg1, Object arg2) throws Throwable {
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
                    ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).addInt(i1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    iA0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).endVector();
                    return iA0;
            }
        }
    }

    /** createMetadataItem(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;IZSSSSI)I */
    public static int createMetadataItem(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = 7;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startTable(i0);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addCodepoints(arg1, arg8);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addId(arg1, arg2);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addHeight(arg1, arg7);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addWidth(arg1, arg6);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addCompatAdded(arg1, arg5);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addSdkAdded(arg1, arg4);
        api.androidx.emoji2.text.flatbuffer.MetadataItem.addEmojiStyle(arg1, arg3);
        iA0 = api.androidx.emoji2.text.flatbuffer.MetadataItem.endMetadataItem(arg1);
        return iA0;
    }

    /** endMetadataItem(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;)I */
    public static int endMetadataItem(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).endTable();
        return iA0;
    }

    /** getRootAsMetadataItem(Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object getRootAsMetadataItem(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.MetadataItem.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).$init();
        arg1 = api.androidx.emoji2.text.flatbuffer.MetadataItem.getRootAsMetadataItem(arg1, o0);
        return arg1;
    }

    /** getRootAsMetadataItem(Ljava/nio/ByteBuffer;Landroidx/emoji2/text/flatbuffer/MetadataItem;)Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object getRootAsMetadataItem$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        ((api.java.nio.ByteBuffer) arg1).order(o0);
        i0 = ((api.java.nio.Buffer) arg1).position();
        i0 = ((api.java.nio.ByteBuffer) arg1).getInt(i0);
        i1 = ((api.java.nio.Buffer) arg1).position();
        i0 = i0 + i1;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) arg2).__assign(i0, arg1);
        return arg1;
    }

    /** startCodepointsVector(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;I)V */
    public static void startCodepointsVector(Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startVector(i0, arg2, i0);
        return;
    }

    /** startMetadataItem(Landroidx/emoji2/text/flatbuffer/FlatBufferBuilder;)V */
    public static void startMetadataItem(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 7;
        ((api.androidx.emoji2.text.flatbuffer.FlatBufferBuilder) arg1).startTable(i0);
        return;
    }

    /** __assign(ILjava/nio/ByteBuffer;)Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object __assign(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.MetadataItem) self).__init(arg1, arg2);
        return self;
    }

    /** __init(ILjava/nio/ByteBuffer;)V */
    public static void __init(Object self, int arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.Table) self).__reset(arg1, arg2);
        return;
    }

    /** codepoints(I)I */
    public static int codepoints(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(i0);
                    arg1 = arg1 * 4;
                    i0 = i0 + arg1;
                    arg1 = ((api.java.nio.ByteBuffer) o1).getInt(i0);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** codepointsAsByteBuffer()Ljava/nio/ByteBuffer; */
    public static Object codepointsAsByteBuffer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 16;
        i1 = 4;
        o0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_as_bytebuffer(i0, i1);
        return o0;
    }

    /** codepointsInByteBuffer(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer; */
    public static Object codepointsInByteBuffer(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 16;
        i1 = 4;
        arg1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector_in_bytebuffer(arg1, i0, i1);
        return arg1;
    }

    /** codepointsLength()I */
    public static int codepointsLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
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

    /** codepointsVector()Landroidx/emoji2/text/flatbuffer/IntVector; */
    public static Object codepointsVector(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.flatbuffer.IntVector.$allocate();
        ((api.androidx.emoji2.text.flatbuffer.IntVector) o0).$init();
        o0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) self).codepointsVector(o0);
        return o0;
    }

    /** codepointsVector(Landroidx/emoji2/text/flatbuffer/IntVector;)Landroidx/emoji2/text/flatbuffer/IntVector; */
    public static Object codepointsVector$2(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__vector(i0);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    arg1 = ((api.androidx.emoji2.text.flatbuffer.IntVector) arg1).__assign(i0, o1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** compatAdded()S */
    public static int compatAdded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i2;
                    i0 = ((api.java.nio.ByteBuffer) o1).getShort(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** emojiStyle()Z */
    public static int emojiStyle(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i3 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i3;
                    i0 = ((api.java.nio.ByteBuffer) o2).get(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** height()S */
    public static int height(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 14;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i2;
                    i0 = ((api.java.nio.ByteBuffer) o1).getShort(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** id()I */
    public static int id(Object self) throws Throwable {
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

    /** sdkAdded()S */
    public static int sdkAdded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i2;
                    i0 = ((api.java.nio.ByteBuffer) o1).getShort(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** width()S */
    public static int width(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 12;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.Table) self).__offset(i0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.Table) self).bb_pos;
                    i0 = i0 + i2;
                    i0 = ((api.java.nio.ByteBuffer) o1).getShort(i0);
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
