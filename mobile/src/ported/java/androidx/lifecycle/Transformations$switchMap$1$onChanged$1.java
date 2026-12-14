package androidx.lifecycle;

/** Transformations.kt */
final class Transformations$switchMap$1$onChanged$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.lifecycle.MediatorLiveData $result;

    public Transformations$switchMap$1$onChanged$1(androidx.lifecycle.MediatorLiveData mediatorLiveData) {
        super(1);
        this.$result = mediatorLiveData;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        androidx.lifecycle.MediatorLiveData mediatorLiveData = this.$result;
        ((androidx.lifecycle.MutableLiveData) mediatorLiveData).setValue(object);
    }
}
