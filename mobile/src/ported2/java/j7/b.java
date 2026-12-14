package j7;

/** CoroutineContextImpl.kt */
public abstract class b implements j7.g$c {
    public final kotlin.jvm.functions.Function1 e;
    public final j7.g$c i;

    public b(j7.g$c baseKey, kotlin.jvm.functions.Function1 safeCast) {
        kotlin.jvm.internal.p.g((Object) baseKey, "baseKey");
        kotlin.jvm.internal.p.g((Object) safeCast, "safeCast");
        this.e = safeCast;
        boolean flag = baseKey instanceof j7.b;
        if (!flag) {
            this.i = baseKey;
            return;
        }
        j7.b item = (j7.b) baseKey;
        j7.g$c item2 = item.i;
        this.i = item2;
    }

    public final boolean a(j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        if (key == this) {
            return true;
        }
        j7.g$c item = this.i;
        if (item != key) {
            return false;
        }
        return true;
    }

    public final j7.g$b b(j7.g$b element) {
        kotlin.jvm.internal.p.g((Object) element, "element");
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) element);
        return (j7.g$b) object;
    }
}
