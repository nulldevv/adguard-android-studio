package lowered.androidx.emoji2.text.flatbuffer;

/** androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector */
public final class FlexBuffers$KeyVector {
    /** Landroidx/emoji2/text/flatbuffer/FlexBuffers$TypedVector; */
    public Object vec;

    /** <init>(Landroidx/emoji2/text/flatbuffer/FlexBuffers$TypedVector;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec = arg1;
        return;
    }

    /** get(I)Landroidx/emoji2/text/flatbuffer/FlexBuffers$Key; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).size();
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.access$700();
                    return oA1;
                case 2:
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
                    i1 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) o0).end;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) o0).byteWidth;
                    arg1 = arg1 * i0;
                    i1 = i1 + arg1;
                    oA1 = api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key.$allocate();
                    o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) o0).bb;
                    i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Object) o0).byteWidth;
                    i0 = api.androidx.emoji2.text.flatbuffer.FlexBuffers.access$200(o2, i1, i0);
                    i1 = 1;
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Key) oA1).$init(o2, i0, i1);
                    return oA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
        i0 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o0).size();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 91;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o2).size();
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector) o2).get(i1);
                    ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Reference) o2).$toString(o0);
                    o2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector) self).vec;
                    i2 = ((api.androidx.emoji2.text.flatbuffer.FlexBuffers$Vector) o2).size();
                    i2 = i2 + -1;
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
