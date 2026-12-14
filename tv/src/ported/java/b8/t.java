package b8;

/** ChannelFlow.kt */
public final class t implements r6.d, t6.e {
    public final r6.d e;
    public final r6.g i;

    public t(r6.d item, r6.g item2) {
        this.e = item;
        this.i = item2;
    }

    public t6.e getCallerFrame() {
        r6.d item = this.e;
        boolean flag = item instanceof t6.e;
        if (!flag) {
            return null;
        }
        t6.e item2 = (t6.e) item;
        return item2;
    }

    public r6.g getContext() {
        return this.i;
    }

    public void resumeWith(Object object) {
        r6.d item = this.e;
        item.resumeWith(object);
    }
}
