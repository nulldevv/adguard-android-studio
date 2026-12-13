package p528x3;

import java.util.Collection;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.g, reason: use source file name */
/* JADX INFO: compiled from: CollectionExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0003\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0001*\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"!\u0010\b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00018F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m34209d2 = {"T", "", "C", "b", "(Ljava/util/Collection;)Ljava/util/Collection;", "", "a", "(Ljava/util/Collection;)Z", "isNotEmpty", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class CollectionExtensions {
    /* JADX INFO: renamed from: a */
    public static final <T> boolean m39814a(Collection<? extends T> collection) {
        Intrinsics3.m34267g(collection, "<this>");
        return !collection.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public static final <T, C extends Collection<? extends T>> C m39815b(C c10) {
        if (c10 == null || c10.isEmpty()) {
            return null;
        }
        return c10;
    }
}
