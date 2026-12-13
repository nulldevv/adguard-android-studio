package p557N4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p145O4.PrimaryTransformStrategy;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.F, reason: use source file name */
/* JADX INFO: compiled from: CustomSettingsHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010 \u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010\"\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\n\u0010\u001a\"\u0004\b!\u0010\u001cR\"\u0010$\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0010\u0010\u001a\"\u0004\b#\u0010\u001c¨\u0006%"}, m34209d2 = {"LN4/F;", "LN4/Y;", "<init>", "()V", "Lkotlin/Function1;", "LN4/F$a;", "Le7/E;", "block", "g", "(Lkotlin/jvm/functions/Function1;)V", "a", "LN4/F$a;", "e", "()LN4/F$a;", "searchHandler", "LO4/b;", "b", "LO4/b;", "c", "()LO4/b;", IntegerTokenConverter.CONVERTER_KEY, "(LO4/b;)V", "primaryTransformStrategy", "", "Z", "f", "()Z", "setSynchronizationAllowed", "(Z)V", "synchronizationAllowed", DateTokenConverter.CONVERTER_KEY, "j", "resetCacheWhenSpaceBecomeInactive", "h", "addAnchor", "setImmediateScrollOnFocus", "immediateScrollOnFocus", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class CustomSettingsHandler extends CustomSettingsHandler2 {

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

    /* JADX INFO: renamed from: N4.F$a */
    /* JADX INFO: compiled from: CustomSettingsHandler.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0014\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\b\u0010\r\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, m34209d2 = {"LN4/F$a;", "LN4/Y;", "<init>", "()V", "LO4/b;", "a", "LO4/b;", "()LO4/b;", "c", "(LO4/b;)V", "primaryTransformStrategy", "", "b", "Z", "()Z", "setSynchronizationAllowed", "(Z)V", "synchronizationAllowed", "getResetCacheWhenSpaceBecomeInactive", DateTokenConverter.CONVERTER_KEY, "resetCacheWhenSpaceBecomeInactive", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends CustomSettingsHandler2 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public PrimaryTransformStrategy primaryTransformStrategy = PrimaryTransformStrategy.GetActual;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean synchronizationAllowed = true;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean resetCacheWhenSpaceBecomeInactive;

        /* JADX INFO: renamed from: a, reason: from getter */
        public PrimaryTransformStrategy getPrimaryTransformStrategy() {
            return this.primaryTransformStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getSynchronizationAllowed() {
            return this.synchronizationAllowed;
        }

        /* JADX INFO: renamed from: c */
        public void m8572c(PrimaryTransformStrategy primaryTransformStrategy) {
            Intrinsics3.m34267g(primaryTransformStrategy, "<set-?>");
            this.primaryTransformStrategy = primaryTransformStrategy;
        }

        /* JADX INFO: renamed from: d */
        public void m8573d(boolean z9) {
            this.resetCacheWhenSpaceBecomeInactive = z9;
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
    public final void m8566g(Function1<? super a, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        block.invoke(this.searchHandler);
    }

    /* JADX INFO: renamed from: h */
    public final void m8567h(boolean z9) {
        this.addAnchor = z9;
    }

    /* JADX INFO: renamed from: i */
    public void m8568i(PrimaryTransformStrategy primaryTransformStrategy) {
        Intrinsics3.m34267g(primaryTransformStrategy, "<set-?>");
        this.primaryTransformStrategy = primaryTransformStrategy;
    }

    /* JADX INFO: renamed from: j */
    public void m8569j(boolean z9) {
        this.resetCacheWhenSpaceBecomeInactive = z9;
    }
}
