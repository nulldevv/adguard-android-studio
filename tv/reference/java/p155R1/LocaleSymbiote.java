package p155R1;

import android.content.Context;
import p148Q3.Symbiote;
import p148Q3.SymbioticActivity;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R1.c, reason: use source file name */
/* JADX INFO: compiled from: LocaleSymbiote.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"LR1/c;", "LQ3/a;", "LR1/b;", "localeSwitchAssistant", "<init>", "(LR1/b;)V", "LQ3/d;", "activity", "Landroid/content/Context;", "baseContext", "a", "(LQ3/d;Landroid/content/Context;)Landroid/content/Context;", "Lm6/E;", "g", "(LQ3/d;)V", "LR1/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LocaleSymbiote extends Symbiote {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocaleSwitchAssistant2 localeSwitchAssistant;

    public LocaleSymbiote(LocaleSwitchAssistant2 localeSwitchAssistant) {
        Intrinsics.m19859f(localeSwitchAssistant, "localeSwitchAssistant");
        this.localeSwitchAssistant = localeSwitchAssistant;
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: a */
    public Context mo5395a(SymbioticActivity activity, Context baseContext) {
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(baseContext, "baseContext");
        return this.localeSwitchAssistant.m5702g(baseContext);
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: g */
    public void mo5401g(SymbioticActivity activity) {
        Intrinsics.m19859f(activity, "activity");
        super.mo5401g(activity);
        this.localeSwitchAssistant.m5710o();
    }
}
