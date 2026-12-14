package o2;

/** ToggleOutcome.kt */
public final class N0$e extends o2.N0 {
    public final Throwable a;

    public N0$e() {
        this((Throwable) null, 1, (kotlin.jvm.internal.h) null);
    }

    public N0$e(Throwable throwable) {
        super((kotlin.jvm.internal.h) null);
        this.a = throwable;
    }

    public N0$e(Throwable throwable, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : throwable));
    }

    public final Throwable a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.N0$e;
            if (flag) {
                o2.N0$e item = (o2.N0$e) object;
                Throwable throwable = this.a;
                Throwable throwable2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) throwable, (Object) throwable2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Throwable throwable = this.a;
        if (throwable != null) {
            return throwable.hashCode();
        }
        return 0;
    }

    public String toString() {
        Throwable throwable = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed(cause=");
        stringBuilder.append((Object) throwable);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
