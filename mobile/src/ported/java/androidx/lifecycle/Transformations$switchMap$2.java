package androidx.lifecycle;

/** Transformations.kt */
public final class Transformations$switchMap$2 implements androidx.lifecycle.Observer {
    final androidx.lifecycle.MediatorLiveData $result;
    final androidx.arch.core.util.Function $switchMapFunction;
    private androidx.lifecycle.LiveData liveData;

    public Transformations$switchMap$2(androidx.arch.core.util.Function function, androidx.lifecycle.MediatorLiveData mediatorLiveData) {
        this.$switchMapFunction = function;
        this.$result = mediatorLiveData;
    }

    public final androidx.lifecycle.LiveData getLiveData() {
        return this.liveData;
    }

    public void onChanged(Object object) {
        androidx.arch.core.util.Function function = this.$switchMapFunction;
        Object object2 = function.apply(object);
        androidx.lifecycle.LiveData liveData = (androidx.lifecycle.LiveData) object2;
        androidx.lifecycle.LiveData liveData2 = this.liveData;
        if (liveData2 != liveData) {
            if (liveData2 == null) {
                this.liveData = liveData;
                if (liveData == null) {
                    return;
                }
                androidx.lifecycle.MediatorLiveData mediatorLiveData = this.$result;
                kotlin.jvm.internal.p.d((Object) liveData);
                androidx.lifecycle.MediatorLiveData mediatorLiveData2 = this.$result;
                androidx.lifecycle.Transformations$switchMap$2$onChanged$1 item = new androidx.lifecycle.Transformations$switchMap$2$onChanged$1(mediatorLiveData2);
                androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item2 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item);
                mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item2);
                return;
            }
            androidx.lifecycle.MediatorLiveData mediatorLiveData3 = this.$result;
            kotlin.jvm.internal.p.d((Object) liveData2);
            mediatorLiveData3.removeSource(liveData2);
            this.liveData = liveData;
            if (liveData == null) {
                return;
            }
            androidx.lifecycle.MediatorLiveData mediatorLiveData4 = this.$result;
            kotlin.jvm.internal.p.d((Object) liveData);
            androidx.lifecycle.MediatorLiveData mediatorLiveData5 = this.$result;
            androidx.lifecycle.Transformations$switchMap$2$onChanged$1 item3 = new androidx.lifecycle.Transformations$switchMap$2$onChanged$1(mediatorLiveData5);
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item4 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item3);
            mediatorLiveData4.addSource(liveData, (androidx.lifecycle.Observer) item4);
            return;
        }
    }

    public final void setLiveData(androidx.lifecycle.LiveData liveData) {
        this.liveData = liveData;
    }
}
