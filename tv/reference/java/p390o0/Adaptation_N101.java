package p390o0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p391o1.StorageKey2;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N101.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m19802d2 = {"Lo0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Lr3/b;", "secretsAdapterProvider", "<init>", "(Lq3/g;Landroid/content/Context;LB6/a;)V", "Lq3/b;", "a", "()Lq3/b;", "basePrefs", "secretsPrefs", "Lo1/p;", Action.KEY_ATTRIBUTE, "", DateTokenConverter.CONVERTER_KEY, "(Lr3/b;Lr3/b;Lo1/p;)Z", "Landroid/content/Context;", "e", "LB6/a;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N101 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC0107a<PreferencesAdapter> secretsAdapterProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Adaptation_N101(InterfaceC6946g adapterFactory, Context context, InterfaceC0107a<? extends PreferencesAdapter> secretsAdapterProvider) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(secretsAdapterProvider, "secretsAdapterProvider");
        this.context = context;
        this.secretsAdapterProvider = secretsAdapterProvider;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        PreferencesAdapter preferencesAdapterMo21177a = getAdapterFactory().mo21177a(new AbstractC7007c.a("base", this.context));
        PreferencesAdapter preferencesAdapterInvoke = this.secretsAdapterProvider.invoke();
        return (m22440d(preferencesAdapterMo21177a, preferencesAdapterInvoke, StorageKey2.CertKeyPairInPem) && m22440d(preferencesAdapterMo21177a, preferencesAdapterInvoke, StorageKey2.SecondaryCertKeyPairInPem)) ? AdaptationResult.a.f19660a : new AdaptationResult.c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m22440d(PreferencesAdapter basePrefs, PreferencesAdapter secretsPrefs, StorageKey2 key) {
        String strMo18782c = basePrefs.mo18782c(key, null);
        if (strMo18782c == null) {
            return true;
        }
        secretsPrefs.mo18797r(key, strMo18782c);
        boolean zM19854a = Intrinsics.m19854a(secretsPrefs.mo18782c(key, null), strMo18782c);
        basePrefs.mo18797r(key, null);
        return zM19854a;
    }
}
