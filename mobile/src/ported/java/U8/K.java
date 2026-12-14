package U8;

/** ThreadContext.kt */
public final class K implements P8.G0 {
    public final Object e;
    public final ThreadLocal i;
    public final j7.g$c j;

    public K(Object object, ThreadLocal threadLocal) {
        this.e = object;
        this.i = threadLocal;
        U8.L item = new U8.L(threadLocal);
        this.j = item;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return P8.G0$a.a((P8.G0) this, object, function2);
    }

    public j7.g$b get(j7.g$c item) {
        j7.g$c item2 = this.getKey();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item);
        if (!flag) {
            return null;
        }
        kotlin.jvm.internal.p.e((Object) this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    public j7.g$c getKey() {
        return this.j;
    }

    public j7.g minusKey(j7.g$c item) {
        j7.g$c item2 = this.getKey();
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item);
        if (!flag) {
            return this;
        }
        j7.h item3 = j7.h.e;
        return item3;
    }

    public Object p(j7.g item) {
        ThreadLocal threadLocal = this.i;
        Object object = threadLocal.get();
        ThreadLocal threadLocal2 = this.i;
        Object object2 = this.e;
        threadLocal2.set(object2);
        return object;
    }

    public j7.g plus(j7.g item) {
        return P8.G0$a.b((P8.G0) this, item);
    }

    public void s0(j7.g item, Object object) {
        ThreadLocal threadLocal = this.i;
        threadLocal.set(object);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ThreadLocal(value=");
        Object object = this.e;
        stringBuilder.append(object);
        stringBuilder.append(", threadLocal = ");
        ThreadLocal threadLocal = this.i;
        stringBuilder.append((Object) threadLocal);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
