package P8;

/** EventLoop.common.kt */
public abstract class X extends P8.D {
    public long e;
    public boolean i;
    public f7.h j;

    public X() {
        super();
    }

    public static void E0(P8.X item, boolean flag, int value, Object object) {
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

    public static void S0(P8.X item, boolean flag, int value, Object object) {
        if (object != null) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
            throw unsupportedOperationException;
        }
        int value2 = (value & 1);
        if (value2 == 0) {
            item.R0(flag);
            return;
        }
        item.R0(false);
    }

    public final long I0(boolean flag) {
        if (!flag) {
            return 1L;
        }
        return 4294967296L;
    }

    public final void N(boolean flag) {
        long value = this.e;
        long value2 = this.I0(flag);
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

    public final void P0(P8.P item) {
        f7.h item2 = this.j;
        if (item2 != null) {
            item2.addLast((Object) item);
            return;
        }
        f7.h item3 = new f7.h();
        this.j = item3;
        item3.addLast((Object) item);
    }

    public long Q0() {
        f7.h item = this.j;
        if (item != null) {
            boolean flag = item.isEmpty();
            if (!flag) {
                return 0L;
            }
            return 9223372036854775807L;
        }
        return 9223372036854775807L;
    }

    public final void R0(boolean flag) {
        long value = this.e;
        long value2 = this.I0(flag);
        long value3 = (value + value2);
        this.e = value3;
        if (flag) {
            return;
        }
        this.i = true;
    }

    public final boolean T0() {
        long value = this.e;
        long value2 = this.I0(true);
        int value3 = Long.compare(value, value2);
        if (value3 < 0) {
            return false;
        }
        return true;
    }

    public final boolean U0() {
        f7.h item = this.j;
        if (item == null) {
            return true;
        }
        boolean flag = item.isEmpty();
        return flag;
    }

    public long V0() {
        boolean flag = this.W0();
        if (flag) {
            return 0L;
        }
        return 9223372036854775807L;
    }

    public final boolean W0() {
        f7.h item = this.j;
        if (item != null) {
            Object object = item.r();
            P8.P item2 = (P8.P) object;
            if (item2 != null) {
                item2.run();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean X0() {
        return false;
    }

    public final P8.D limitedParallelism(int value) {
        U8.n.a(value);
        return this;
    }

    public void shutdown() {

    }
}
