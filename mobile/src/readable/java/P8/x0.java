package P8;

import U8.n;

/** MainCoroutineDispatcher.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0005\u00a2\u0006\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00008&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f"},
    d2 = {"LP8/x0;", "LP8/D;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "limitedParallelism", "(I)LP8/D;", "E0", "N", "()LP8/x0;", "immediate", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class x0 extends D {
    public final String E0() {
        x0 value = T.c();
        if (this == value) {
            return "Dispatchers.Main";
        } else {
            try {
                value = value.N();
            } catch (UnsupportedOperationException unsupportedOperationException) {
                value = null;
            }

            return this == value ? "Dispatchers.Main.immediate" : null;
        }
    }

    public abstract x0 N();

    public D limitedParallelism(int parallelism) {
        n.a(parallelism);
        return this;
    }

    public String toString() {
        String text = this.E0();
        String text2 = text;
        if (text == null) {
            StringBuilder builder = new StringBuilder();
            builder.append(K.a(this));
            builder.append('@');
            builder.append(K.b(this));
            text2 = builder.toString();
        }

        return text2;
    }
}
