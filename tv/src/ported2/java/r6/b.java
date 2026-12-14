package r6;

/** CoroutineContextImpl.kt */
public abstract class b implements r6.g$c {
    public final kotlin.jvm.functions.Function1 e;
    public final r6.g$c i;

    public b(r6.g$c baseKey, kotlin.jvm.functions.Function1 safeCast) {
        kotlin.jvm.internal.p.f((Object) baseKey, "baseKey");
        kotlin.jvm.internal.p.f((Object) safeCast, "safeCast");
        this.e = safeCast;
        boolean flag = baseKey instanceof r6.b;
        if (!flag) {
            this.i = baseKey;
            return;
        }
        r6.b item = (r6.b) baseKey;
        r6.g$c item2 = item.i;
        this.i = item2;
    }

    public final boolean a(r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        if (key == this) {
            return true;
        }
        r6.g$c item = this.i;
        if (item != key) {
            return false;
        }
        return true;
    }

    public final r6.g$b b(r6.g$b element) {
        kotlin.jvm.internal.p.f((Object) element, "element");
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) element);
        return (r6.g$b) object;
    }
}
