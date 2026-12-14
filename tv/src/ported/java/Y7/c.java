package Y7;

/** HandlerDispatcher.kt */
public final class c extends Y7.d implements X7.N {
    private volatile Y7.c _immediate;
    public final android.os.Handler e;
    public final String i;
    public final boolean j;
    public final Y7.c k;

    public c(android.os.Handler handler, String text) {
        this(handler, text, false);
    }

    public c(android.os.Handler handler, String text, int value, kotlin.jvm.internal.h item) {
        this(handler, ((value & 2) != 0 ? null : text));
    }

    public c(android.os.Handler handler, String text, boolean flag) {
        super((kotlin.jvm.internal.h) null);
        this.e = handler;
        this.i = text;
        this.j = flag;
        if (!flag) {
            this._immediate = null;
            Y7.c item = this._immediate;
            if (item != null) {
                this.k = item;
                return;
            }
            Y7.c item2 = new Y7.c(handler, text, true);
            this._immediate = item2;
            this.k = item2;
            return;
        }
        this._immediate = this;
        Y7.c item3 = this._immediate;
        if (item3 != null) {
            this.k = item3;
            return;
        }
        Y7.c item4 = new Y7.c(handler, text, true);
        this._immediate = item4;
        this.k = item4;
    }

    public final void D0(r6.g item, Runnable runnable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The task was rejected, the handler underlying the dispatcher \'");
        stringBuilder.append((Object) this);
        stringBuilder.append("\' was closed");
        String text = stringBuilder.toString();
        java.util.concurrent.CancellationException cancellationException = new java.util.concurrent.CancellationException(text);
        X7.r0.c(item, cancellationException);
        X7.D item2 = X7.T.b();
        item2.dispatch(item, runnable);
    }

    public Y7.c H0() {
        return this.k;
    }

    public X7.x0 N() {
        Y7.c item = this.H0();
        return item;
    }

    public void dispatch(r6.g item, Runnable runnable) {
        android.os.Handler handler = this.e;
        boolean flag = handler.post(runnable);
        if (flag) {
            return;
        }
        this.D0(item, runnable);
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Y7.c;
        if (!flag) {
            return false;
        }
        Y7.c item = (Y7.c) object;
        android.os.Handler handler = item.e;
        android.os.Handler handler2 = this.e;
        if (handler != handler2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.os.Handler handler = this.e;
        return System.identityHashCode((Object) handler);
    }

    public boolean isDispatchNeeded(r6.g item) {
        boolean flag = this.j;
        if (!flag) {
            return true;
        }
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Handler handler = this.e;
        android.os.Looper looper2 = handler.getLooper();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) looper, (Object) looper2);
        if (flag2) {
            return false;
        }
        return true;
    }

    public String toString() {
        String text = this.A0();
        if (text != null) {
            return text;
        }
        String text2 = this.i;
        if (text2 != null) {
            boolean flag = this.j;
            if (!flag) {
                return text2;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text2);
            stringBuilder.append(".immediate");
            return stringBuilder.toString();
        }
        android.os.Handler handler = this.e;
        String text3 = handler.toString();
        boolean flag2 = this.j;
        if (!flag2) {
            return text3;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(text3);
        stringBuilder2.append(".immediate");
        return stringBuilder2.toString();
    }
}
