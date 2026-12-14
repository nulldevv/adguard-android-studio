package c4;

/** RealTimeLiveData.kt */
public final class h extends androidx.lifecycle.MutableLiveData {
    public h() {
        super();
    }

    public void observe(androidx.lifecycle.LifecycleOwner owner, androidx.lifecycle.Observer observer) {
        kotlin.jvm.internal.p.f((Object) owner, "owner");
        kotlin.jvm.internal.p.f((Object) observer, "observer");
        this.setValue((Object) null);
        c4.h$a item = new c4.h$a(observer);
        c4.h$b item2 = new c4.h$b((kotlin.jvm.functions.Function1) item);
        super.observe(owner, (androidx.lifecycle.Observer) item2);
    }

    public void removeObserver(androidx.lifecycle.Observer observer) {
        kotlin.jvm.internal.p.f((Object) observer, "observer");
        super.removeObserver(observer);
    }
}
