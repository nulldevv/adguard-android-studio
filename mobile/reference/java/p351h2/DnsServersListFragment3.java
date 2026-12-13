package p351h2;

import android.os.Bundle;
import com.adguard.android.p298ui.fragment.protection.dns.DnsServersListFragment;
import p315e.C7990f;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: h2.Q, reason: use source file name */
/* JADX INFO: compiled from: DnsServersListFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class DnsServersListFragment3 extends Lambda implements InterfaceC10177a<Unit> {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ DnsServersListFragment f32684e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsServersListFragment3(DnsServersListFragment dnsServersListFragment) {
        super(0);
        this.f32684e = dnsServersListFragment;
    }

    @Override // p488t7.InterfaceC10177a
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.f32684e.m14045o(C7990f.f28084v4, BundleExtensions.m39803i(new Bundle(), this.f32684e.mo9433c()));
    }
}
