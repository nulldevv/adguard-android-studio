package lowered.Z7;

/** Channel.kt (Z7.g) */
public final class Channel$g {

    /** a(ILZ7/a;Lkotlin/jvm/functions/Function1;)LZ7/d; */
    public static Object a(int arg1, Object arg2, Object onUndeliveredElement) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2;
                    i1 = 1;
                    if (arg1 == i0) { block = 15; continue; }
                case 1:
                    i0 = -1;
                    if (arg1 == i0) { block = 12; continue; }
                case 2:
                    if (arg1 == 0) { block = 8; continue; }
                case 3:
                    i0 = 0x7fffffff;
                    if (arg1 == i0) { block = 7; continue; }
                case 4:
                    o0 = api.Z7.BufferOverflow.SUSPEND;
                    if (arg2 != o0) { block = 6; continue; }
                case 5:
                    arg2 = api.Z7.b.$allocate();
                    ((api.Z7.b) arg2).$init(arg1, onUndeliveredElement);
                    block = 18; continue;
                case 6:
                    o0 = api.Z7.ConflatedBufferedChannel.$allocate();
                    ((api.Z7.ConflatedBufferedChannel) o0).$init(arg1, arg2, onUndeliveredElement);
                    arg2 = o0;
                    block = 18; continue;
                case 7:
                    arg2 = api.Z7.b.$allocate();
                    ((api.Z7.b) arg2).$init(i0, onUndeliveredElement);
                    block = 18; continue;
                case 8:
                    oA0 = api.Z7.BufferOverflow.SUSPEND;
                    if (arg2 != oA0) { block = 11; continue; }
                case 9:
                    oA0 = api.Z7.b.$allocate();
                    iA1 = 0;
                    arg2 = null;
                    ((api.Z7.b) oA0).$init(iA1, onUndeliveredElement);
                case 10:
                    arg2 = oA0;
                    block = 18; continue;
                case 11:
                    oA0 = api.Z7.ConflatedBufferedChannel.$allocate();
                    ((api.Z7.ConflatedBufferedChannel) oA0).$init(i1, arg2, onUndeliveredElement);
                    block = 10; continue;
                case 12:
                    oA0 = api.Z7.BufferOverflow.SUSPEND;
                    if (arg2 != oA0) { block = 14; continue; }
                case 13:
                    arg2 = api.Z7.ConflatedBufferedChannel.$allocate();
                    oA0 = api.Z7.BufferOverflow.DROP_OLDEST;
                    ((api.Z7.ConflatedBufferedChannel) arg2).$init(i1, oA0, onUndeliveredElement);
                    block = 18; continue;
                case 14:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "CONFLATED capacity cannot be used with non-default onBufferOverflow";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(arg2);
                    throw (Throwable) oA0;
                case 15:
                    oA0 = api.Z7.BufferOverflow.SUSPEND;
                    if (arg2 != oA0) { block = 17; continue; }
                case 16:
                    oA0 = api.Z7.b.$allocate();
                    arg2 = api.Z7.Channel$d.f;
                    iA1 = ((api.Z7.Channel$a$d$a) arg2).a();
                    ((api.Z7.b) oA0).$init(iA1, onUndeliveredElement);
                    block = 10; continue;
                case 17:
                    oA0 = api.Z7.ConflatedBufferedChannel.$allocate();
                    ((api.Z7.ConflatedBufferedChannel) oA0).$init(i1, arg2, onUndeliveredElement);
                    block = 10; continue;
                case 18:
                    return arg2;
            }
        }
    }

    /** b(ILZ7/a;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LZ7/d; */
    public static Object b(int arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object oA0 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                case 2:
                    iA4 = arg4 & 2;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.Z7.BufferOverflow.SUSPEND;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    iA2 = 0;
                    arg3 = null;
                case 6:
                    oA0 = api.Z7.Channel$g.a(arg1, arg2, arg3);
                    return oA0;
            }
        }
    }
}
