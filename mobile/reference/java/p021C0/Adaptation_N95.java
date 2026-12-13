package p021C0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p320e4.StorageKeyImpl;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N95.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LC0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ln4/g;Landroid/content/Context;)V", "Ln4/b;", "a", "()Ln4/b;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Landroid/content/Context;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N95 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N95(InterfaceC9676g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        m1082d();
        return AdaptationResult.a.f37562a;
    }

    /* JADX INFO: renamed from: d */
    public final void m1082d() {
        PreferencesAdapter preferencesAdapterMo9080e = getAdapterFactory().mo9080e(new AbstractC9808c.a("base", this.context));
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("ad_blocking_enabled");
        Boolean bool = Boolean.TRUE;
        Boolean boolMo9397s = preferencesAdapterMo9080e.mo9397s(storageKeyImpl, bool);
        boolean zBooleanValue = boolMo9397s != null ? boolMo9397s.booleanValue() : true;
        Boolean boolMo9397s2 = preferencesAdapterMo9080e.mo9397s(new StorageKeyImpl("allow_list_enabled"), bool);
        boolean zBooleanValue2 = boolMo9397s2 != null ? boolMo9397s2.booleanValue() : true;
        Boolean boolMo9397s3 = preferencesAdapterMo9080e.mo9397s(new StorageKeyImpl("user_filter_enabled"), bool);
        boolean zBooleanValue3 = boolMo9397s3 != null ? boolMo9397s3.booleanValue() : true;
        preferencesAdapterMo9080e.mo9391m(new StorageKeyImpl("allow_list_enabled"), Boolean.valueOf(zBooleanValue && zBooleanValue2));
        preferencesAdapterMo9080e.mo9391m(new StorageKeyImpl("user_filter_enabled"), Boolean.valueOf(zBooleanValue && zBooleanValue3));
    }
}
