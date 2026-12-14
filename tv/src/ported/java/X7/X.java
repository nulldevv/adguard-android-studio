package X7;

/** EventLoop.common.kt */
public abstract class X extends X7.D {
    public long e;
    public boolean i;
    public n6.h j;

    public X() {
        super();
    }

    public static void A0(X7.X item, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.N(flag);
            return;
        }
        item.N(false);
    }

    public static void N0(X7.X item, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.M0(flag);
            return;
        }
        item.M0(false);
    }

    public final long D0(boolean flag) {
        if (!flag) {
            return 1L;
        }
        return 4294967296L;
    }

    public final void H0(X7.P item) {
        n6.h item2 = this.j;
        if (item2 != null) {
            item2.addLast((Object) item);
            return;
        }
        n6.h item3 = new n6.h();
        this.j = item3;
        item3.addLast((Object) item);
    }

    public long L0() {
        n6.h item = this.j;
        if (item != null) {
            boolean flag = item.isEmpty();
            if (!flag) {
                return 0L;
            }
            return 9223372036854775807L;
        }
        return 9223372036854775807L;
    }

    public final void M0(boolean flag) {
        long value = this.e;
        long value2 = this.D0(flag);
        long value3 = (value + value2);
        this.e = value3;
        if (flag) {
            return;
        }
        this.i = true;
    }

    public final void N(boolean flag) {
        long value = this.e;
        long value2 = this.D0(flag);
        long value3 = (value - value2);
        this.e = value3;
        int value4 = Long.compare(value3, 0L);
        if (value4 <= 0) {
            boolean flag2 = this.i;
            if (!flag2) {
                return;
            }
            this.shutdown();
            return;
        }
    }

    public final boolean O0() {
        long value = this.e;
        long value2 = this.D0(true);
        int value3 = Long.compare(value, value2);
        if (value3 < 0) {
            return false;
        }
        return true;
    }

    public final boolean P0() {
        n6.h item = this.j;
        if (item == null) {
            return true;
        }
        boolean flag = item.isEmpty();
        return flag;
    }

    public long Q0() {
        boolean flag = this.R0();
        if (flag) {
            return 0L;
        }
        return 9223372036854775807L;
    }

    public final boolean R0() {
        n6.h item = this.j;
        if (item != null) {
            Object object = item.s();
            X7.P item2 = (X7.P) object;
            if (item2 != null) {
                item2.run();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean S0() {
        return false;
    }

    public final X7.D limitedParallelism(int value) {
        c8.n.a(value);
        return this;
    }

    public void shutdown() {

    }
}
