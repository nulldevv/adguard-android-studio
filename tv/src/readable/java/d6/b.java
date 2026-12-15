package d6;

import X5.f;
import Z5.a;
import a6.c;
import java.util.concurrent.atomic.AtomicReference;

/** LambdaObserver.java */
public final class b extends AtomicReference implements f,
Y5.b {
    public final c e;
    public final c i;
    public final a6.a j;
    public final c k;

    public b(c c3, c c4, a6.a a4, c c5) {
        this.e = c3;
        this.i = c4;
        this.j = a4;
        this.k = c5;
    }

    public void a() {
        if (!this.f()) {
            this.lazySet(b6.a.DISPOSED);
            try {
                this.j.run();
            }
            catch (Throwable throwable) {
                Z5.b.b((Throwable)throwable);
                j6.a.k(throwable);
            }
        }
    }

    public void b(Y5.b b4) {
        if (b6.a.setOnce(this, b4)) {
            try {
                this.k.accept(this);
            }
            catch (Throwable throwable) {
                Z5.b.b((Throwable)throwable);
                b4.dispose();
                this.onError(throwable);
            }
        }
    }

    public void c(Object object) {
        if (!this.f()) {
            try {
                this.e.accept(object);
            }
            catch (Throwable throwable) {
                Z5.b.b((Throwable)throwable);
                ((Y5.b)this.get()).dispose();
                this.onError(throwable);
            }
        }
    }

    public void dispose() {
        b6.a.dispose(this);
    }

    public boolean f() {
        boolean bl = this.get() == b6.a.DISPOSED;
        return bl;
    }

    public void onError(Throwable throwable) {
        if (!this.f()) {
            this.lazySet(b6.a.DISPOSED);
            try {
                this.i.accept(throwable);
            }
            catch (Throwable throwable2) {
                Z5.b.b((Throwable)throwable2);
                j6.a.k(new a(throwable, throwable2));
            }
        } else {
            j6.a.k(throwable);
        }
    }
}
