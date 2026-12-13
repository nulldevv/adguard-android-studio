package p570o2;

import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import p026C5.Holder;
import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p557N4.C1379q;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.D, reason: use source file name */
/* JADX INFO: compiled from: GenericRows.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lo2/D;", "LN4/q;", "Lo2/D0;", "Lo2/y0;", "descriptor", "Lo2/z0;", "host", "Lo2/t0$b;", "behavior", "Lo2/s0;", "snapshot", "LC5/a;", "", "stateHolder", "<init>", "(Lo2/y0;Lo2/z0;Lo2/t0$b;Lo2/s0;LC5/a;)V", "g", "Lo2/y0;", "b", "()Lo2/y0;", "h", "Lo2/z0;", IntegerTokenConverter.CONVERTER_KEY, "Lo2/t0$b;", "j", "Lo2/s0;", "a", "()Lo2/s0;", "k", "LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GenericRows2 extends C1379q<GenericRows2> implements SettingRow {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SettingDescriptor descriptor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SettingHost host;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SettingBehavior.ActionWithToggle behavior;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RowSnapshot snapshot;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Holder<Boolean> stateHolder;

    /* JADX INFO: renamed from: o2.D$a */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f37698e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingDescriptor f37699i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RowSnapshot f37700j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SettingBehavior.ActionWithToggle f37701k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Holder<Boolean> f37702l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingHost settingHost, SettingDescriptor settingDescriptor, RowSnapshot rowSnapshot, SettingBehavior.ActionWithToggle actionWithToggle, Holder<Boolean> holder) {
            super(3);
            this.f37698e = settingHost;
            this.f37699i = settingDescriptor;
            this.f37700j = rowSnapshot;
            this.f37701k = actionWithToggle;
            this.f37702l = holder;
        }

        /* JADX INFO: renamed from: c */
        public static final void m35500c(SettingBehavior.ActionWithToggle behavior, SettingHost host, View view) {
            Intrinsics3.m34267g(behavior, "$behavior");
            Intrinsics3.m34267g(host, "$host");
            Function2<SettingHost, View, Unit> function2M36132a = behavior.getBodyAction().m36132a();
            Intrinsics3.m34264d(view);
            function2M36132a.mo40893invoke(host, view);
        }

        /* JADX INFO: renamed from: b */
        public final void m35501b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            GenericRows5.m35543h(view, this.f37698e, this.f37699i, this.f37700j);
            GenericRows5.m35550o(view, this.f37698e, this.f37699i.getKey(), this.f37701k.getSwitch(), this.f37700j, this.f37702l);
            GenericRows5.m35551p(view, this.f37699i.getTitle());
            final SettingBehavior.ActionWithToggle actionWithToggle = this.f37701k;
            final SettingHost settingHost = this.f37698e;
            view.setOnClickListener(new View.OnClickListener() { // from class: o2.C
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GenericRows2.a.m35500c(actionWithToggle, settingHost, view2);
                }
            });
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
            m35501b(aVar, constructITDS, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.D$b */
    /* JADX INFO: compiled from: GenericRows.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo2/D;", "it", "", "a", "(Lo2/D;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<GenericRows2, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f37703e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingDescriptor f37704i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Holder<Boolean> f37705j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SettingHost settingHost, SettingDescriptor settingDescriptor, Holder<Boolean> holder) {
            super(1);
            this.f37703e = settingHost;
            this.f37704i = settingDescriptor;
            this.f37705j = holder;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(GenericRows2 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(GenericRows5.m35556u(this.f37703e, this.f37704i.getKey(), this.f37705j, it.stateHolder, it.getSnapshot()));
        }
    }

    public /* synthetic */ GenericRows2(SettingDescriptor settingDescriptor, SettingHost settingHost, SettingBehavior.ActionWithToggle actionWithToggle, RowSnapshot rowSnapshot, Holder holder, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(settingDescriptor, settingHost, actionWithToggle, rowSnapshot, (i10 & 16) != 0 ? new Holder(Boolean.valueOf(Intrinsics3.m34262b(rowSnapshot.getState(), Boolean.TRUE))) : holder);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericRows2(SettingDescriptor descriptor, SettingHost host, SettingBehavior.ActionWithToggle behavior, RowSnapshot snapshot, Holder<Boolean> stateHolder) {
        super(new a(host, descriptor, snapshot, behavior, stateHolder), null, GenericRows5.m35555t(descriptor.getKey()), new b(host, descriptor, stateHolder), false, 18, null);
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(behavior, "behavior");
        Intrinsics3.m34267g(snapshot, "snapshot");
        Intrinsics3.m34267g(stateHolder, "stateHolder");
        this.descriptor = descriptor;
        this.host = host;
        this.behavior = behavior;
        this.snapshot = snapshot;
        this.stateHolder = stateHolder;
    }
}
