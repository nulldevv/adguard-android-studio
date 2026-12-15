package lowered.androidx.emoji2.text.flatbuffer;

/** FlexBuffersBuilder.java (androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) */
public final class FlexBuffersBuilder$1 {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder; */
    public Object this$0;

    /** <init>(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** compare(Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;Landroidx/emoji2/text/flatbuffer/FlexBuffersBuilder$Value;)I */
    public static int compare(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg1).key;
                    iA2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value) arg2).key;
                case 1:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) self).this$0;
                    o0 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.access$000(o0);
                    i0 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o0).get(iA1);
                    o1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) self).this$0;
                    o1 = api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.access$000(o1);
                    i1 = ((api.androidx.emoji2.text.flatbuffer.ReadBuf) o1).get(iA2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = i0 - i1;
                    return i0;
                case 3:
                    iA1 = iA1 + 1;
                    iA2 = iA2 + 1;
                    if (i0 == i1) { block = 1; continue; }
                case 4:
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int compare$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$Value.class);
        iA1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffersBuilder$1) self).compare(arg1, arg2);
        return iA1;
    }
}
