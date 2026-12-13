package p023C2;

import android.content.Context;
import p195T4.Symbiote;
import p195T4.SymbioticActivity;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C2.d, reason: use source file name */
/* JADX INFO: compiled from: LocaleSymbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LC2/d;", "LT4/a;", "LC2/c;", "localeSwitchAssistant", "<init>", "(LC2/c;)V", "LT4/d;", "activity", "Landroid/content/Context;", "baseContext", "a", "(LT4/d;Landroid/content/Context;)Landroid/content/Context;", "Le7/E;", "g", "(LT4/d;)V", "LC2/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocaleSymbiote extends Symbiote {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocaleSwitchAssistant3 localeSwitchAssistant;

    public LocaleSymbiote(LocaleSwitchAssistant3 localeSwitchAssistant) {
        Intrinsics3.m34267g(localeSwitchAssistant, "localeSwitchAssistant");
        this.localeSwitchAssistant = localeSwitchAssistant;
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: a */
    public Context mo1108a(SymbioticActivity activity, Context baseContext) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(baseContext, "baseContext");
        return this.localeSwitchAssistant.m1093i(baseContext);
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: g */
    public void mo1109g(SymbioticActivity activity) {
        Intrinsics3.m34267g(activity, "activity");
        super.mo1109g(activity);
        this.localeSwitchAssistant.m1101q();
    }
}
