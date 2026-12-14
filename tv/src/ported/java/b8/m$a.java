package b8;

/** ChannelFlow.kt */
public final class m$a {
    private m$a() {}

    public static a8.e a(b8.m item, r6.g item2, int value, Z7.a item3, int value2, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            throw unsupportedOperationException;
        }
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                int value5 = (value2 & 4);
                if (value5 == 0) {
                    return item.b(item2, value, item3);
                }
                Z7.a item4 = Z7.a.SUSPEND;
                return item.b(item2, value, item4);
            }
            int value6 = (value2 & 4);
            if (value6 == 0) {
                return item.b(item2, -3, item3);
            }
            Z7.a item5 = Z7.a.SUSPEND;
            return item.b(item2, -3, item5);
        }
        r6.h item6 = r6.h.e;
        int value7 = (value2 & 2);
        if (value7 == 0) {
            int value8 = (value2 & 4);
            if (value8 == 0) {
                return item.b((r6.g) item6, value, item3);
            }
            Z7.a item7 = Z7.a.SUSPEND;
            return item.b((r6.g) item6, value, item7);
        }
        int value9 = (value2 & 4);
        if (value9 == 0) {
            return item.b((r6.g) item6, -3, item3);
        }
        Z7.a item8 = Z7.a.SUSPEND;
        return item.b((r6.g) item6, -3, item8);
    }
}
