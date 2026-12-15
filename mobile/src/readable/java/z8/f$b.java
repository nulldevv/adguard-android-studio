package z8;

import t7.a;
import z8.f$o;

/** LockBasedStorageManager.java */
public class f$b extends f$j {
    public final Object k;
    public final f l;

    public f$b(f value, f value2, a value3, Object value4) {
        super(value2, value3);
        this.l = value;
        this.k = value4;
    }

    private static void a(int number) {
        throw new IllegalStateException(
            String.format(
                "@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"
            )
        );
    }

    public f$o c(boolean flag) {
        f$o value = f$o.d(this.k);
        if (value == null) {
            a(0);
        }

        return value;
    }
}
