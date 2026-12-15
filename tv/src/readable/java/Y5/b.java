package Y5;

import java.util.Objects;

/** Disposable.java */
public interface b {
    static b d(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new e(runnable);
    }

    static b e() {
        return b6.b.INSTANCE;
    }

    void dispose();
}
