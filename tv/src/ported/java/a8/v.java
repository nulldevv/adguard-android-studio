package a8;

/** SharedFlow.kt */
public final class v extends b8.c {
    public long a;
    public r6.d b;

    public v() {
        super();
        this.a = -1L;
    }

    public boolean a(Object object) {
        a8.t item = (a8.t) object;
        return this.c(item);
    }

    public r6.d[] b(Object object) {
        a8.t item = (a8.t) object;
        return this.d(item);
    }

    public boolean c(a8.t item) {
        long value = this.a;
        int value2 = Long.compare(value, 0L);
        if (value2 < 0) {
            long value3 = item.U();
            this.a = value3;
            return true;
        }
        return false;
    }

    public r6.d[] d(a8.t item) {
        long value = this.a;
        this.a = -1L;
        this.b = null;
        return item.T(value);
    }
}
