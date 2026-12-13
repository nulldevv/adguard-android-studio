package p320e4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e4.b, reason: use source file name */
/* JADX INFO: compiled from: StorageChanged.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Le4/b;", "", "Le4/c;", "storageKey", "<init>", "(Le4/c;)V", "a", "Le4/c;", "()Le4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StorageChanged {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StorageKey storageKey;

    public StorageChanged(StorageKey storageKey) {
        Intrinsics3.m34267g(storageKey, "storageKey");
        this.storageKey = storageKey;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StorageKey getStorageKey() {
        return this.storageKey;
    }
}
