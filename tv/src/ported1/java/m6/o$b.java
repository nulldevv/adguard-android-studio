package m6;

/** Result.kt */
public final class o$b implements java.io.Serializable {
    public final Throwable e;

    public o$b(Throwable exception) {
        kotlin.jvm.internal.p.f((Object) exception, "exception");
        this.e = exception;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof m6.o$b;
        if (!flag) {
            return false;
        }
        Throwable throwable = this.e;
        m6.o$b item = (m6.o$b) object;
        Throwable throwable2 = item.e;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) throwable, (Object) throwable2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Throwable throwable = this.e;
        return throwable.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failure(");
        Throwable throwable = this.e;
        stringBuilder.append((Object) throwable);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
