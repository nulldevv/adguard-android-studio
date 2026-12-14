package U8;

/** ThreadContext.kt */
public final class L implements j7.g$c {
    public final ThreadLocal e;

    public L(ThreadLocal threadLocal) {
        this.e = threadLocal;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof U8.L;
            if (flag) {
                U8.L item = (U8.L) object;
                ThreadLocal threadLocal = this.e;
                ThreadLocal threadLocal2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) threadLocal, (Object) threadLocal2);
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
        ThreadLocal threadLocal = this.e;
        return threadLocal.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ThreadLocalKey(threadLocal=");
        ThreadLocal threadLocal = this.e;
        stringBuilder.append((Object) threadLocal);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
