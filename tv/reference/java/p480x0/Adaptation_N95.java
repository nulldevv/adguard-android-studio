package p480x0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323h3.StorageKeyImpl;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p423r3.AbstractC7007c;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N95.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lx0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lq3/g;Landroid/content/Context;)V", "Lq3/b;", "a", "()Lq3/b;", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "Landroid/content/Context;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N95 extends Adaptation {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N95(InterfaceC6946g adapterFactory, Context context) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        m25712d();
        return AdaptationResult.a.f19660a;
    }

    /* JADX INFO: renamed from: d */
    public final void m25712d() {
        PreferencesAdapter preferencesAdapterMo21177a = getAdapterFactory().mo21177a(new AbstractC7007c.a("base", this.context));
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("ad_blocking_enabled");
        Boolean bool = Boolean.TRUE;
        Boolean boolMo18780a = preferencesAdapterMo21177a.mo18780a(storageKeyImpl, bool);
        boolean zBooleanValue = boolMo18780a != null ? boolMo18780a.booleanValue() : true;
        Boolean boolMo18780a2 = preferencesAdapterMo21177a.mo18780a(new StorageKeyImpl("allow_list_enabled"), bool);
        boolean zBooleanValue2 = boolMo18780a2 != null ? boolMo18780a2.booleanValue() : true;
        Boolean boolMo18780a3 = preferencesAdapterMo21177a.mo18780a(new StorageKeyImpl("user_filter_enabled"), bool);
        boolean zBooleanValue3 = boolMo18780a3 != null ? boolMo18780a3.booleanValue() : true;
        preferencesAdapterMo21177a.mo18796q(new StorageKeyImpl("allow_list_enabled"), Boolean.valueOf(zBooleanValue && zBooleanValue2));
        preferencesAdapterMo21177a.mo18796q(new StorageKeyImpl("user_filter_enabled"), Boolean.valueOf(zBooleanValue && zBooleanValue3));
    }
}
