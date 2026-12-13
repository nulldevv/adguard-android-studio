package p349k;

import p117N.AutomationSettingsImpexParamsProvider;
import p359l.SuitableOptions;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: k.b, reason: use source file name */
/* JADX INFO: compiled from: AutomationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lk/b;", "LN/b;", "", "", "action", "password", "", "quiet", "Ll/b;", "suitableOptions", "Lm6/E;", "X0", "(Ljava/lang/String;Ljava/lang/String;ZLl/b;)V", "Lk/a;", "moduleAction", "T0", "(Ljava/lang/String;Lk/a;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface AutomationManager extends AutomationSettingsImpexParamsProvider {
    /* JADX INFO: renamed from: T0 */
    void mo19170T0(String action, AutomatableModule moduleAction);

    /* JADX INFO: renamed from: X0 */
    void mo19171X0(String action, String password, boolean quiet, SuitableOptions suitableOptions);
}
