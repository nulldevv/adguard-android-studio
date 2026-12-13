package p570o2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.l, reason: use source file name */
/* JADX INFO: compiled from: CatalogStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lo2/l;", "", "Lo2/h;", "choices", "Lo2/j;", "generations", "<init>", "(Lo2/h;Lo2/j;)V", "a", "Lo2/h;", "()Lo2/h;", "b", "Lo2/j;", "()Lo2/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CatalogStore {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CatalogChoices choices;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CatalogGenerations generations;

    public CatalogStore(CatalogChoices choices, CatalogGenerations generations) {
        Intrinsics3.m34267g(choices, "choices");
        Intrinsics3.m34267g(generations, "generations");
        this.choices = choices;
        this.generations = generations;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CatalogChoices getChoices() {
        return this.choices;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CatalogGenerations getGenerations() {
        return this.generations;
    }
}
