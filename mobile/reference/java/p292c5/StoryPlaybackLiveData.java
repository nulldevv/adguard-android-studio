package p292c5;

import androidx.p562lifecycle.Lifecycle;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.MutableLiveData;
import androidx.p562lifecycle.Observer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p321e5.StoryPlaybackSnapshot;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: c5.n, reason: use source file name */
/* JADX INFO: compiled from: StoryPlaybackLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R.\u0010\u0014\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00070\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lc5/n;", "Landroidx/lifecycle/MutableLiveData;", "Le5/c;", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Landroidx/lifecycle/Observer;", "observer", "Le7/E;", "observe", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "observeForever", "(Landroidx/lifecycle/Observer;)V", "removeObserver", "c", "(Landroidx/lifecycle/Observer;)Landroidx/lifecycle/Observer;", "", "a", "Ljava/util/Map;", "observers", "", "b", "I", "callbackDepth", "", "()Z", "isNotifying", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryPlaybackLiveData extends MutableLiveData<StoryPlaybackSnapshot> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Map<Observer<? super StoryPlaybackSnapshot>, Observer<StoryPlaybackSnapshot>> observers = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int callbackDepth;

    /* JADX INFO: renamed from: d */
    public static final void m16187d(StoryPlaybackLiveData this$0, Observer observer, StoryPlaybackSnapshot snapshot) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(observer, "$observer");
        Intrinsics3.m34267g(snapshot, "snapshot");
        this$0.callbackDepth++;
        try {
            observer.onChanged(snapshot);
        } finally {
            this$0.callbackDepth--;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m16188b() {
        return this.callbackDepth > 0;
    }

    /* JADX INFO: renamed from: c */
    public final Observer<StoryPlaybackSnapshot> m16189c(final Observer<? super StoryPlaybackSnapshot> observer) {
        Map<Observer<? super StoryPlaybackSnapshot>, Observer<StoryPlaybackSnapshot>> map = this.observers;
        Observer<StoryPlaybackSnapshot> observer2 = map.get(observer);
        if (observer2 == null) {
            observer2 = new Observer() { // from class: c5.m
                @Override // androidx.p562lifecycle.Observer
                public final void onChanged(Object obj) {
                    StoryPlaybackLiveData.m16187d(this.f14752a, observer, (StoryPlaybackSnapshot) obj);
                }
            };
            map.put(observer, observer2);
        }
        return observer2;
    }

    @Override // androidx.p562lifecycle.LiveData
    public void observe(LifecycleOwner owner, Observer<? super StoryPlaybackSnapshot> observer) {
        Intrinsics3.m34267g(owner, "owner");
        Intrinsics3.m34267g(observer, "observer");
        if (owner.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        super.observe(owner, m16189c(observer));
    }

    @Override // androidx.p562lifecycle.LiveData
    public void observeForever(Observer<? super StoryPlaybackSnapshot> observer) {
        Intrinsics3.m34267g(observer, "observer");
        super.observeForever(m16189c(observer));
    }

    @Override // androidx.p562lifecycle.LiveData
    public void removeObserver(Observer<? super StoryPlaybackSnapshot> observer) {
        Object next;
        Intrinsics3.m34267g(observer, "observer");
        Observer<StoryPlaybackSnapshot> observerRemove = this.observers.remove(observer);
        if (observerRemove != null) {
            super.removeObserver(observerRemove);
            return;
        }
        Iterator<T> it = this.observers.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Map.Entry) next).getValue() != observer);
        Map.Entry entry = (Map.Entry) next;
        Observer observer2 = entry != null ? (Observer) entry.getKey() : null;
        if (observer2 != null) {
            this.observers.remove(observer2);
        }
        super.removeObserver(observer);
    }
}
