package g6;

/** TrampolineScheduler.java */
public final class m$b implements Comparable {
    public final Runnable e;
    public final long i;
    public final int j;
    public volatile boolean k;

    public m$b(Runnable runnable, Long item, int value) {
        this.e = runnable;
        long value2 = item.longValue();
        this.i = value2;
        this.j = value;
    }

    public int compareTo(Object object) {
        g6.m$b item = (g6.m$b) object;
        return this.d(item);
    }

    public int d(g6.m$b item) {
        long value = this.i;
        long value2 = item.i;
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return value3;
        }
        int value4 = this.j;
        int value5 = item.j;
        return Integer.compare(value4, value5);
    }
}
