package A2;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.p;

/** CloseableExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"},
    d2 = {"Ljava/io/Closeable;", "Lm6/E;", "a", "(Ljava/io/Closeable;)V", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class f {
    private f() {}

    public static final void a(Closeable closeable) {
        p.f(closeable, "<this>");

        try {
            closeable.close();
        } catch (IOException iOException) {
            h.a().debug("Suppressing an error while closing a Closeable\n", iOException);
        }
    }
}
