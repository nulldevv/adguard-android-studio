package c8;

/** ThreadContext.kt */
public final class L implements r6.g$c {
    public final ThreadLocal e;

    public L(ThreadLocal threadLocal) {
        this.e = threadLocal;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c8.L;
            if (flag) {
                c8.L item = (c8.L) object;
                ThreadLocal threadLocal = this.e;
                ThreadLocal threadLocal2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) threadLocal, (Object) threadLocal2);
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
