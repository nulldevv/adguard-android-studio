package p036E;

import java.util.Set;
import p376m6.Unit;
import p401p1.FilteringLogStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.d, reason: use source file name */
/* JADX INFO: compiled from: FilterAppsStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ3\u0010\r\u001a\u00020\f2\"\u0010\u000b\u001a\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"LE/d;", "LE/c;", "Lp1/c;", "storage", "<init>", "(Lp1/c;)V", "", "", "b", "()Ljava/util/Set;", "Lkotlin/Function1;", "transform", "Lm6/E;", "a", "(Lkotlin/jvm/functions/Function1;)V", "Lp1/c;", "", "Ljava/lang/Object;", "sync", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilterAppsStoreImpl implements FilterAppsStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringLogStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object sync;

    public FilterAppsStoreImpl(FilteringLogStorage storage) {
        Intrinsics.m19859f(storage, "storage");
        this.storage = storage;
        this.sync = new Object();
    }

    @Override // p036E.FilterAppsStore
    /* JADX INFO: renamed from: a */
    public void mo849a(Function1<? super Set<String>, ? extends Set<String>> transform) {
        Intrinsics.m19859f(transform, "transform");
        synchronized (this.sync) {
            try {
                Set<String> setMo22913f = this.storage.mo22913f();
                Set<String> setInvoke = transform.invoke(setMo22913f);
                if (!Intrinsics.m19854a(setInvoke, setMo22913f)) {
                    this.storage.mo22910c(setInvoke);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p036E.FilterAppsStore
    /* JADX INFO: renamed from: b */
    public Set<String> mo850b() {
        Set<String> setMo22913f;
        synchronized (this.sync) {
            setMo22913f = this.storage.mo22913f();
        }
        return setMo22913f;
    }
}
