package Z6;

/** NotificationLite.java */
public final class b$b implements java.io.Serializable {
    public final Throwable e;

    public b$b(Throwable throwable) {
        this.e = throwable;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Z6.b$b;
        if (!flag) {
            return false;
        }
        Z6.b$b item = (Z6.b$b) object;
        Throwable throwable = this.e;
        Throwable throwable2 = item.e;
        return java.util.Objects.equals((Object) throwable, (Object) throwable2);
    }

    public int hashCode() {
        Throwable throwable = this.e;
        return throwable.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NotificationLite.Error[");
        Throwable throwable = this.e;
        stringBuilder.append((Object) throwable);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
