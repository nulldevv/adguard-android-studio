package c8;

/** ThreadContext.kt */
public final class K implements X7.G0 {
    public final Object e;
    public final ThreadLocal i;
    public final r6.g$c j;

    public K(Object object, ThreadLocal threadLocal) {
        this.e = object;
        this.i = threadLocal;
        c8.L item = new c8.L(threadLocal);
        this.j = item;
    }

    public Object S(r6.g item) {
        ThreadLocal threadLocal = this.i;
        Object object = threadLocal.get();
        ThreadLocal threadLocal2 = this.i;
        Object object2 = this.e;
        threadLocal2.set(object2);
        return object;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return X7.G0$a.a((X7.G0) this, object, function2);
    }

    public r6.g$b get(r6.g$c item) {
        r6.g$c item2 = this.getKey();
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item);
        if (!flag) {
            return null;
        }
        kotlin.jvm.internal.p.d((Object) this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    public r6.g$c getKey() {
        return this.j;
    }

    public r6.g minusKey(r6.g$c item) {
        r6.g$c item2 = this.getKey();
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item);
        if (!flag) {
            return this;
        }
        r6.h item3 = r6.h.e;
        return item3;
    }

    public r6.g plus(r6.g item) {
        return X7.G0$a.b((X7.G0) this, item);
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

    public void v0(r6.g item, Object object) {
        ThreadLocal threadLocal = this.i;
        threadLocal.set(object);
    }
}
