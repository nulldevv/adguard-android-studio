package p481t0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N101.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lt0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Lo4/b;", "secretsAdapterProvider", "<init>", "(Ln4/g;Landroid/content/Context;Lt7/a;)V", "Ln4/b;", "a", "()Ln4/b;", "basePrefs", "secretsPrefs", "Lz1/p;", Action.KEY_ATTRIBUTE, "", DateTokenConverter.CONVERTER_KEY, "(Lo4/b;Lo4/b;Lz1/p;)Z", "Landroid/content/Context;", "e", "Lt7/a;", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N101 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC10177a<PreferencesAdapter> secretsAdapterProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Adaptation_N101(InterfaceC9676g adapterFactory, Context context, InterfaceC10177a<? extends PreferencesAdapter> secretsAdapterProvider) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(secretsAdapterProvider, "secretsAdapterProvider");
        this.context = context;
        this.secretsAdapterProvider = secretsAdapterProvider;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        PreferencesAdapter preferencesAdapterMo9080e = getAdapterFactory().mo9080e(new AbstractC9808c.a("base", this.context));
        PreferencesAdapter preferencesAdapterInvoke = this.secretsAdapterProvider.invoke();
        return (m38012d(preferencesAdapterMo9080e, preferencesAdapterInvoke, StorageKey2.CertKeyPairInPem) && m38012d(preferencesAdapterMo9080e, preferencesAdapterInvoke, StorageKey2.SecondaryCertKeyPairInPem)) ? AdaptationResult.a.f37562a : new AdaptationResult.c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m38012d(PreferencesAdapter basePrefs, PreferencesAdapter secretsPrefs, StorageKey2 key) {
        String strMo9392n = basePrefs.mo9392n(key, null);
        if (strMo9392n == null) {
            return true;
        }
        secretsPrefs.mo9388j(key, strMo9392n);
        boolean zM34262b = Intrinsics3.m34262b(secretsPrefs.mo9392n(key, null), strMo9392n);
        basePrefs.mo9388j(key, null);
        return zM34262b;
    }
}
