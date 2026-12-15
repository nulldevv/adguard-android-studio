package z5;

/** InformationQuantitySchema.kt */
@kotlin.Metadata(
    d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\n\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u00d6\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u00d6\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003\u00a2\u0006\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016"},
    d2 = {"Lz5/b$e;", "Lz5/b;", "<init>", "()V", "", "value", "", "a", "(J)Z", "", "c", "(J)D", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$e extends b {
    public static final b$e b = new b$e();

    public b$e() {
        super(c.Terabytes, null);
    }

    public boolean a(long value) {
        boolean flag = value < 1125899906842624L;

        return flag;
    }

    public double c(long value) {
        return (double)value / 1099511627776L;
    }

    public boolean equals(Object other) {
        return this == other ? true : other instanceof b$e;
    }

    public int hashCode() {
        return -890299942;
    }

    public String toString() {
        return "UpToPetabytesInTerabytes";
    }
}
