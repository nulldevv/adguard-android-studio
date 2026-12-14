package androidx.lifecycle;

/** Transformations.kt */
final class Transformations$distinctUntilChanged$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final kotlin.jvm.internal.D $firstTime;
    final androidx.lifecycle.MediatorLiveData $outputLiveData;

    public Transformations$distinctUntilChanged$1(androidx.lifecycle.MediatorLiveData mediatorLiveData, kotlin.jvm.internal.D item) {
        super(1);
        this.$outputLiveData = mediatorLiveData;
        this.$firstTime = item;
    }

    public Object invoke(Object object) {
        this.invokeTyped(object);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped(Object object) {
        androidx.lifecycle.MediatorLiveData mediatorLiveData = this.$outputLiveData;
        Object object2 = ((androidx.lifecycle.LiveData) mediatorLiveData).getValue();
        kotlin.jvm.internal.D item = this.$firstTime;
        boolean flag = item.e;
        if (flag) {
            kotlin.jvm.internal.D item2 = this.$firstTime;
            item2.e = false;
            androidx.lifecycle.MediatorLiveData mediatorLiveData2 = this.$outputLiveData;
            ((androidx.lifecycle.MutableLiveData) mediatorLiveData2).setValue(object);
            return;
        }
        if (object2 != null) {
            if (object2 == null) {
                return;
            }
            boolean flag2 = kotlin.jvm.internal.p.b(object2, object);
            if (flag2) {
                return;
            }
            kotlin.jvm.internal.D item3 = this.$firstTime;
            item3.e = false;
            androidx.lifecycle.MediatorLiveData mediatorLiveData3 = this.$outputLiveData;
            ((androidx.lifecycle.MutableLiveData) mediatorLiveData3).setValue(object);
            return;
        }
        if (object != null) {
            kotlin.jvm.internal.D item4 = this.$firstTime;
            item4.e = false;
            androidx.lifecycle.MediatorLiveData mediatorLiveData4 = this.$outputLiveData;
            ((androidx.lifecycle.MutableLiveData) mediatorLiveData4).setValue(object);
            return;
        }
        if (object2 == null) {
            return;
        }
        boolean flag3 = kotlin.jvm.internal.p.b(object2, object);
        if (flag3) {
            return;
        }
        kotlin.jvm.internal.D item5 = this.$firstTime;
        item5.e = false;
        androidx.lifecycle.MediatorLiveData mediatorLiveData5 = this.$outputLiveData;
        ((androidx.lifecycle.MutableLiveData) mediatorLiveData5).setValue(object);
    }
}
