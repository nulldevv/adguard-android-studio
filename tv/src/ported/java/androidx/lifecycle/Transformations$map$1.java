package androidx.lifecycle;

/** Transformations.kt */
final class Transformations$map$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.lifecycle.MediatorLiveData $result;
    final kotlin.jvm.functions.Function1 $transform;

    public Transformations$map$1(androidx.lifecycle.MediatorLiveData mediatorLiveData, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.$result = mediatorLiveData;
        this.$transform = function1;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        androidx.lifecycle.MediatorLiveData mediatorLiveData = this.$result;
        kotlin.jvm.functions.Function1 function1 = this.$transform;
        Object object2 = function1.invoke(object);
        ((androidx.lifecycle.MutableLiveData) mediatorLiveData).setValue(object2);
    }
}
