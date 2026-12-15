package c4;

import kotlin.jvm.internal.h;

/** FileManagerWrapper.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"Lc4/b$a;", "", "<init>", "()V", "", "requestCode", "Lc4/b;", "a", "(I)Lc4/b;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a {
    public b$a() {
    }

    public b$a(h value) {
        this();
    }

    public final b a(int requestCode) {
        b[] values = b.values();
        int number = values.length;
        int number2 = 0;

        b value;
        while (true) {
            if (number2 >= number) {
                value = null;
                break;
            }

            value = values[number2];
            if (value.getRequestCode$common_release() == requestCode) {
                break;
            }

            number2++;
        }

        return value;
    }
}
