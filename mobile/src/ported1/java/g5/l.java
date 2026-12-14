package g5;

/** RealTimeLiveData.kt */
public final class l extends androidx.lifecycle.MutableLiveData {
    public l() {
        super();
    }

    public void observe(androidx.lifecycle.LifecycleOwner owner, androidx.lifecycle.Observer observer) {
        kotlin.jvm.internal.p.g((Object) owner, "owner");
        kotlin.jvm.internal.p.g((Object) observer, "observer");
        this.setValue((Object) null);
        g5.l$a item = new g5.l$a(observer);
        g5.l$b item2 = new g5.l$b((kotlin.jvm.functions.Function1) item);
        super.observe(owner, (androidx.lifecycle.Observer) item2);
    }

    public void removeObserver(androidx.lifecycle.Observer observer) {
        kotlin.jvm.internal.p.g((Object) observer, "observer");
        super.removeObserver(observer);
    }
}
