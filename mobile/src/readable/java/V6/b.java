package V6;

import P6.f;
import S6.c;
import b7.a;
import java.util.concurrent.atomic.AtomicReference;

/** LambdaObserver.java */
public final class b extends AtomicReference implements f,
Q6.b {
    public final c e;
    public final c i;
    public final S6.a j;
    public final c k;

    public b(c c3, c c4, S6.a a4, c c5) {
        this.e = c3;
        this.i = c4;
        this.j = a4;
        this.k = c5;
    }

    public void a() {
        if (!this.f()) {
            this.lazySet(T6.a.DISPOSED);
            try {
                this.j.run();
            }
            catch (Throwable throwable) {
                R6.b.b((Throwable)throwable);
                a.k(throwable);
            }
        }
    }

    public void b(Q6.b b4) {
        if (T6.a.setOnce(this, b4)) {
            try {
                this.k.accept(this);
            }
            catch (Throwable throwable) {
                R6.b.b((Throwable)throwable);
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
                R6.b.b((Throwable)throwable);
                ((Q6.b)this.get()).dispose();
                this.onError(throwable);
            }
        }
    }

    public void dispose() {
        T6.a.dispose(this);
    }

    public boolean f() {
        boolean bl = this.get() == T6.a.DISPOSED;
        return bl;
    }

    public void onError(Throwable throwable) {
        if (!this.f()) {
            this.lazySet(T6.a.DISPOSED);
            try {
                this.i.accept(throwable);
            }
            catch (Throwable throwable2) {
                R6.b.b((Throwable)throwable2);
                a.k(new R6.a(throwable, throwable2));
            }
        } else {
            a.k(throwable);
        }
    }
}
