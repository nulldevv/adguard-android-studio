package p511L3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p112M3.PrimaryTransformStrategy;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: L3.i, reason: use source file name */
/* JADX INFO: compiled from: CustomSettingsHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0005\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015\"\u0004\b\u001e\u0010\u0017¨\u0006 "}, m19802d2 = {"LL3/i;", "LL3/u;", "<init>", "()V", "LL3/i$a;", "a", "LL3/i$a;", "e", "()LL3/i$a;", "searchHandler", "LM3/b;", "b", "LM3/b;", "c", "()LM3/b;", "setPrimaryTransformStrategy", "(LM3/b;)V", "primaryTransformStrategy", "", "Z", "f", "()Z", "setSynchronizationAllowed", "(Z)V", "synchronizationAllowed", DateTokenConverter.CONVERTER_KEY, "setResetCacheWhenSpaceBecomeInactive", "resetCacheWhenSpaceBecomeInactive", "setAddAnchor", "addAnchor", "g", "immediateScrollOnFocus", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class CustomSettingsHandler2 extends CustomSettingsHandler3 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean resetCacheWhenSpaceBecomeInactive;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean immediateScrollOnFocus;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final a searchHandler = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PrimaryTransformStrategy primaryTransformStrategy = PrimaryTransformStrategy.GetActual;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean synchronizationAllowed = true;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean addAnchor = true;

    /* JADX INFO: renamed from: L3.i$a */
    /* JADX INFO: compiled from: CustomSettingsHandler.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LL3/i$a;", "LL3/u;", "<init>", "()V", "LM3/b;", "a", "LM3/b;", "()LM3/b;", "setPrimaryTransformStrategy", "(LM3/b;)V", "primaryTransformStrategy", "", "b", "Z", "()Z", "setSynchronizationAllowed", "(Z)V", "synchronizationAllowed", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends CustomSettingsHandler3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public PrimaryTransformStrategy primaryTransformStrategy = PrimaryTransformStrategy.GetActual;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean synchronizationAllowed = true;

        /* JADX INFO: renamed from: a, reason: from getter */
        public PrimaryTransformStrategy getPrimaryTransformStrategy() {
            return this.primaryTransformStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getSynchronizationAllowed() {
            return this.synchronizationAllowed;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAddAnchor() {
        return this.addAnchor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getImmediateScrollOnFocus() {
        return this.immediateScrollOnFocus;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public PrimaryTransformStrategy getPrimaryTransformStrategy() {
        return this.primaryTransformStrategy;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getResetCacheWhenSpaceBecomeInactive() {
        return this.resetCacheWhenSpaceBecomeInactive;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final a getSearchHandler() {
        return this.searchHandler;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getSynchronizationAllowed() {
        return this.synchronizationAllowed;
    }

    /* JADX INFO: renamed from: g */
    public final void m3545g(boolean z9) {
        this.immediateScrollOnFocus = z9;
    }
}
