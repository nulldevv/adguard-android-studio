package T8;

/** ChannelFlow.kt */
public final class t implements j7.d, l7.e {
    public final j7.d e;
    public final j7.g i;

    public t(j7.d item, j7.g item2) {
        this.e = item;
        this.i = item2;
    }

    public l7.e getCallerFrame() {
        j7.d item = this.e;
        boolean flag = item instanceof l7.e;
        if (!flag) {
            return null;
        }
        l7.e item2 = (l7.e) item;
        return item2;
    }

    public j7.g getContext() {
        return this.i;
    }

    public void resumeWith(Object object) {
        j7.d item = this.e;
        item.resumeWith(object);
    }
}
