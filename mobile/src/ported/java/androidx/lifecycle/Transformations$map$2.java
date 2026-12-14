package androidx.lifecycle;

/** Transformations.kt */
final class Transformations$map$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.arch.core.util.Function $mapFunction;
    final androidx.lifecycle.MediatorLiveData $result;

    public Transformations$map$2(androidx.lifecycle.MediatorLiveData mediatorLiveData, androidx.arch.core.util.Function function) {
        super(1);
        this.$result = mediatorLiveData;
        this.$mapFunction = function;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        androidx.lifecycle.MediatorLiveData mediatorLiveData = this.$result;
        androidx.arch.core.util.Function function = this.$mapFunction;
        Object object2 = function.apply(object);
        ((androidx.lifecycle.MutableLiveData) mediatorLiveData).setValue(object2);
    }
}
