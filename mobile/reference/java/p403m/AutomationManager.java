package p403m;

import p170R.AutomationSettingsImpexParamsApplier;
import p170R.AutomationSettingsImpexParamsProvider;
import p414n.SuitableOptions;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: m.b, reason: use source file name */
/* JADX INFO: compiled from: AutomationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\bf\u0018\u00002\u00020\u00012\u00020\u0002J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH&¢\u0006\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0018\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"Lm/b;", "LR/c;", "LR/b;", "", "action", "password", "", "quiet", "Ln/b;", "suitableOptions", "Le7/E;", "Z3", "(Ljava/lang/String;Ljava/lang/String;ZLn/b;)V", "Lm/a;", "moduleAction", "K9", "(Ljava/lang/String;Lm/a;)V", "F9", "()V", "b9", "N2", "()Z", "G8", "(Z)V", "automationEnabled", "J", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "automationPinCode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface AutomationManager extends AutomationSettingsImpexParamsProvider, AutomationSettingsImpexParamsApplier {
    /* JADX INFO: renamed from: F9 */
    void mo34834F9();

    /* JADX INFO: renamed from: G8 */
    void mo34835G8(boolean z9);

    /* JADX INFO: renamed from: J */
    String mo34836J();

    /* JADX INFO: renamed from: K9 */
    void mo34837K9(String action, AutomatableModule moduleAction);

    /* JADX INFO: renamed from: N2 */
    boolean mo34838N2();

    /* JADX INFO: renamed from: Z3 */
    void mo34839Z3(String action, String password, boolean quiet, SuitableOptions suitableOptions);

    /* JADX INFO: renamed from: b9 */
    void mo34840b9();

    /* JADX INFO: renamed from: w */
    void mo34841w(String str);
}
