package Z7;

/** Channel.kt */
public final class h$a extends Z7.h$c {
    public final Throwable a;

    public h$a(Throwable throwable) {
        super();
        this.a = throwable;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Z7.h$a;
        if (!flag) {
            return false;
        }
        Throwable throwable = this.a;
        Z7.h$a item = (Z7.h$a) object;
        Throwable throwable2 = item.a;
        boolean flag2 = kotlin.jvm.internal.p.a((Object) throwable, (Object) throwable2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Throwable throwable = this.a;
        if (throwable == null) {
            return 0;
        }
        int value = throwable.hashCode();
        return value;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Closed(");
        Throwable throwable = this.a;
        stringBuilder.append((Object) throwable);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
