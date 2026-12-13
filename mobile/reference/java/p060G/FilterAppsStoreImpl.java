package p060G;

import java.util.Set;
import p002A1.FilteringLogStorage;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.d, reason: use source file name */
/* JADX INFO: compiled from: FilterAppsStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\r\u001a\u00020\f2\"\u0010\u000b\u001a\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LG/d;", "LG/c;", "LA1/c;", "storage", "<init>", "(LA1/c;)V", "", "", "b", "()Ljava/util/Set;", "Lkotlin/Function1;", "transform", "Le7/E;", "a", "(Lkotlin/jvm/functions/Function1;)V", "LA1/c;", "", "Ljava/lang/Object;", "sync", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilterAppsStoreImpl implements FilterAppsStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringLogStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    public FilterAppsStoreImpl(FilteringLogStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        this.storage = storage;
        this.sync = new Object();
    }

    @Override // p060G.FilterAppsStore
    /* JADX INFO: renamed from: a */
    public void mo3344a(Function1<? super Set<String>, ? extends Set<String>> transform) {
        Intrinsics3.m34267g(transform, "transform");
        synchronized (this.sync) {
            try {
                Set<String> setMo39U0 = this.storage.mo39U0();
                Set<String> setInvoke = transform.invoke(setMo39U0);
                if (!Intrinsics3.m34262b(setInvoke, setMo39U0)) {
                    this.storage.mo32D(setInvoke);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p060G.FilterAppsStore
    /* JADX INFO: renamed from: b */
    public Set<String> mo3345b() {
        Set<String> setMo39U0;
        synchronized (this.sync) {
            setMo39U0 = this.storage.mo39U0();
        }
        return setMo39U0;
    }
}
