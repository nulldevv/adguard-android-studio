package p155R1;

import p148Q3.SymbioticConfiguration;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: R1.f, reason: use source file name */
/* JADX INFO: compiled from: SymbioticConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m19802d2 = {"LR1/f;", "LQ3/f;", "Lcom/adguard/android/ui/symbiote/DefaultConfiguration;", "", "useThemeSymbiote", "useLocaleSymbiote", "useNotificationSupportSymbiote", "<init>", "(ZZZ)V", "a", "Z", "c", "()Z", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SymbioticConfiguration2 implements SymbioticConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean useThemeSymbiote;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean useLocaleSymbiote;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean useNotificationSupportSymbiote;

    public SymbioticConfiguration2() {
        this(false, false, false, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getUseLocaleSymbiote() {
        return this.useLocaleSymbiote;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getUseNotificationSupportSymbiote() {
        return this.useNotificationSupportSymbiote;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getUseThemeSymbiote() {
        return this.useThemeSymbiote;
    }

    public SymbioticConfiguration2(boolean z9, boolean z10, boolean z11) {
        this.useThemeSymbiote = z9;
        this.useLocaleSymbiote = z10;
        this.useNotificationSupportSymbiote = z11;
    }

    public /* synthetic */ SymbioticConfiguration2(boolean z9, boolean z10, boolean z11, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? true : z9, (i9 & 2) != 0 ? true : z10, (i9 & 4) != 0 ? true : z11);
    }
}
