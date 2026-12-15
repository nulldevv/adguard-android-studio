package J3;

import N8.a;
import kotlin.jvm.internal.p;
import x7.c;

/** EventsSyntheticIdGenerator.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"LJ3/y;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class y {
    public static final y a = new y();

    public final String a() {
        StringBuilder builder = new StringBuilder();

        for (int index = 0; index < 8; index++) {
            String text = Integer.toString(c.e.e(1, 15), N8.a.a(16));
            p.f(text, "toString(...)");
            builder.append(text);
        }

        String text2 = builder.toString();
        p.f(text2, "toString(...)");
        return text2;
    }
}
