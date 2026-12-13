package p570o2;

import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p557N4.C1384v;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.F, reason: use source file name */
/* JADX INFO: compiled from: GenericRows.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lo2/F;", "LN4/v;", "Lo2/D0;", "Lo2/y0;", "descriptor", "Lo2/z0;", "host", "Lo2/B0;", "route", "Lo2/s0;", "snapshot", "<init>", "(Lo2/y0;Lo2/z0;Lo2/B0;Lo2/s0;)V", "g", "Lo2/y0;", "b", "()Lo2/y0;", "h", "Lo2/z0;", IntegerTokenConverter.CONVERTER_KEY, "Lo2/B0;", "j", "Lo2/s0;", "a", "()Lo2/s0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GenericRows3 extends C1384v<GenericRows3> implements SettingRow {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SettingDescriptor descriptor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SettingHost host;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SettingRoute route;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RowSnapshot snapshot;

    /* JADX INFO: renamed from: o2.F$a */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f37714e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingDescriptor f37715i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RowSnapshot f37716j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SettingRoute f37717k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingHost settingHost, SettingDescriptor settingDescriptor, RowSnapshot rowSnapshot, SettingRoute settingRoute) {
            super(3);
            this.f37714e = settingHost;
            this.f37715i = settingDescriptor;
            this.f37716j = rowSnapshot;
            this.f37717k = settingRoute;
        }

        /* JADX INFO: renamed from: c */
        public static final void m35505c(SettingHost host, SettingRoute route, View view) {
            Intrinsics3.m34267g(host, "$host");
            Intrinsics3.m34267g(route, "$route");
            host.mo36144f(route);
        }

        /* JADX INFO: renamed from: b */
        public final void m35506b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            GenericRows5.m35543h(view, this.f37714e, this.f37715i, this.f37716j);
            GenericRows5.m35548m(view, RowCustomization.m36046a(this.f37715i));
            final SettingHost settingHost = this.f37714e;
            final SettingRoute settingRoute = this.f37717k;
            view.setOnClickListener(new View.OnClickListener() { // from class: o2.E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GenericRows3.a.m35505c(settingHost, settingRoute, view2);
                }
            });
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
            m35506b(aVar, constructITI, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericRows3(SettingDescriptor descriptor, SettingHost host, SettingRoute route, RowSnapshot snapshot) {
        super(new a(host, descriptor, snapshot, route), null, GenericRows5.m35555t(descriptor.getKey()), GenericRows5.m35554s(snapshot), false, 18, null);
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(route, "route");
        Intrinsics3.m34267g(snapshot, "snapshot");
        this.descriptor = descriptor;
        this.host = host;
        this.route = route;
        this.snapshot = snapshot;
    }

    @Override // p570o2.SettingRow
    /* JADX INFO: renamed from: a, reason: from getter */
    public RowSnapshot getSnapshot() {
        return this.snapshot;
    }

    @Override // p570o2.SettingRow
    /* JADX INFO: renamed from: b, reason: from getter */
    public SettingDescriptor getDescriptor() {
        return this.descriptor;
    }
}
