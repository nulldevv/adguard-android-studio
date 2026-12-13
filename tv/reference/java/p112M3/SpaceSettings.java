package p112M3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p376m6.Unit;
import p511L3.RecyclerEntities3;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M3.g, reason: use source file name */
/* JADX INFO: compiled from: SpaceSettings.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u001e\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012&\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\r0\b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR/\u0010\f\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0014\u0010\u001fR7\u0010\u000e\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\r0\b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b \u0010$¨\u0006%"}, m19802d2 = {"LM3/g;", "", "LM3/e;", "id", "", Action.NAME_ATTRIBUTE, "LM3/b;", "primaryTransformStrategy", "Lkotlin/Function1;", "", "LL3/p;", "Lm6/E;", "beforeStockSaving", "", "secondaryTransformFunction", "", "synchronizeWithActualState", "resetCacheIfRecyclerStateBecomeInactive", "<init>", "(LM3/e;Ljava/lang/String;LM3/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "a", "LM3/e;", "b", "()LM3/e;", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "LM3/b;", DateTokenConverter.CONVERTER_KEY, "()LM3/b;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "f", "Z", "g", "()Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SpaceSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SpaceId id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PrimaryTransformStrategy primaryTransformStrategy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<List<RecyclerEntities3<?>>, Unit> beforeStockSaving;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<List<? extends RecyclerEntities3<?>>, List<RecyclerEntities3<?>>> secondaryTransformFunction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean synchronizeWithActualState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean resetCacheIfRecyclerStateBecomeInactive;

    /* JADX WARN: Multi-variable type inference failed */
    public SpaceSettings(SpaceId id, String name, PrimaryTransformStrategy primaryTransformStrategy, Function1<? super List<RecyclerEntities3<?>>, Unit> function1, Function1<? super List<? extends RecyclerEntities3<?>>, ? extends List<? extends RecyclerEntities3<?>>> secondaryTransformFunction, boolean z9, boolean z10) {
        Intrinsics.m19859f(id, "id");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(primaryTransformStrategy, "primaryTransformStrategy");
        Intrinsics.m19859f(secondaryTransformFunction, "secondaryTransformFunction");
        this.id = id;
        this.name = name;
        this.primaryTransformStrategy = primaryTransformStrategy;
        this.beforeStockSaving = function1;
        this.secondaryTransformFunction = secondaryTransformFunction;
        this.synchronizeWithActualState = z9;
        this.resetCacheIfRecyclerStateBecomeInactive = z10;
    }

    /* JADX INFO: renamed from: a */
    public final Function1<List<RecyclerEntities3<?>>, Unit> m4103a() {
        return this.beforeStockSaving;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SpaceId getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PrimaryTransformStrategy getPrimaryTransformStrategy() {
        return this.primaryTransformStrategy;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getResetCacheIfRecyclerStateBecomeInactive() {
        return this.resetCacheIfRecyclerStateBecomeInactive;
    }

    /* JADX INFO: renamed from: f */
    public final Function1<List<? extends RecyclerEntities3<?>>, List<RecyclerEntities3<?>>> m4108f() {
        return this.secondaryTransformFunction;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getSynchronizeWithActualState() {
        return this.synchronizeWithActualState;
    }
}
