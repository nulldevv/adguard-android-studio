package androidx.lifecycle;

/** Transformations.kt */
public final class Transformations {
    private Transformations() {}

    public static final androidx.lifecycle.LiveData distinctUntilChanged(androidx.lifecycle.LiveData liveData) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        kotlin.jvm.internal.D item = new kotlin.jvm.internal.D();
        item.e = true;
        boolean flag = liveData.isInitialized();
        if (!flag) {
            androidx.lifecycle.Transformations$distinctUntilChanged$1 item2 = new androidx.lifecycle.Transformations$distinctUntilChanged$1(mediatorLiveData, item);
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item3 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item2);
            mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item3);
            return mediatorLiveData;
        }
        Object object = liveData.getValue();
        ((androidx.lifecycle.MutableLiveData) mediatorLiveData).setValue(object);
        item.e = false;
        androidx.lifecycle.Transformations$distinctUntilChanged$1 item4 = new androidx.lifecycle.Transformations$distinctUntilChanged$1(mediatorLiveData, item);
        androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item5 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item4);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item5);
        return mediatorLiveData;
    }

    public static final androidx.lifecycle.LiveData map(androidx.lifecycle.LiveData liveData, androidx.arch.core.util.Function mapFunction) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        kotlin.jvm.internal.p.g((Object) mapFunction, "mapFunction");
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        androidx.lifecycle.Transformations$map$2 item = new androidx.lifecycle.Transformations$map$2(mediatorLiveData, mapFunction);
        androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item2 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item2);
        return mediatorLiveData;
    }

    public static final androidx.lifecycle.LiveData map(androidx.lifecycle.LiveData liveData, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        kotlin.jvm.internal.p.g((Object) transform, "transform");
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        androidx.lifecycle.Transformations$map$1 item = new androidx.lifecycle.Transformations$map$1(mediatorLiveData, transform);
        androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 item2 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0((kotlin.jvm.functions.Function1) item);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item2);
        return mediatorLiveData;
    }

    public static final androidx.lifecycle.LiveData switchMap(androidx.lifecycle.LiveData liveData, androidx.arch.core.util.Function switchMapFunction) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        kotlin.jvm.internal.p.g((Object) switchMapFunction, "switchMapFunction");
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        androidx.lifecycle.Transformations$switchMap$2 item = new androidx.lifecycle.Transformations$switchMap$2(switchMapFunction, mediatorLiveData);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item);
        return mediatorLiveData;
    }

    public static final androidx.lifecycle.LiveData switchMap(androidx.lifecycle.LiveData liveData, kotlin.jvm.functions.Function1 transform) {
        kotlin.jvm.internal.p.g((Object) liveData, "<this>");
        kotlin.jvm.internal.p.g((Object) transform, "transform");
        androidx.lifecycle.MediatorLiveData mediatorLiveData = new androidx.lifecycle.MediatorLiveData();
        androidx.lifecycle.Transformations$switchMap$1 item = new androidx.lifecycle.Transformations$switchMap$1(transform, mediatorLiveData);
        mediatorLiveData.addSource(liveData, (androidx.lifecycle.Observer) item);
        return mediatorLiveData;
    }
}
