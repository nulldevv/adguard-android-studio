package S8;

/** SharedFlow.kt */
public final class v extends T8.c {
    public long a;
    public j7.d b;

    public v() {
        super();
        this.a = -1L;
    }

    public boolean a(Object object) {
        S8.t item = (S8.t) object;
        return this.c(item);
    }

    public j7.d[] b(Object object) {
        S8.t item = (S8.t) object;
        return this.d(item);
    }

    public boolean c(S8.t item) {
        long value = this.a;
        int value2 = Long.compare(value, 0L);
        if (value2 < 0) {
            long value3 = item.U();
            this.a = value3;
            return true;
        }
        return false;
    }

    public j7.d[] d(S8.t item) {
        long value = this.a;
        this.a = -1L;
        this.b = null;
        return item.T(value);
    }
}
