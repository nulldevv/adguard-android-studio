package p054G;

import p441t1.HomeStoryCardsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G.b, reason: use source file name */
/* JADX INFO: compiled from: HomeStoryCardsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, m19802d2 = {"LG/b;", "LG/a;", "Lt1/z;", "storage", "<init>", "(Lt1/z;)V", "a", "Lt1/z;", "", "b", "Ljava/lang/Object;", "lock", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HomeStoryCardsManagerImpl implements HomeStoryCardsManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HomeStoryCardsStorage storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object lock;

    public HomeStoryCardsManagerImpl(HomeStoryCardsStorage storage) {
        Intrinsics.m19859f(storage, "storage");
        this.storage = storage;
        this.lock = new Object();
    }
}
