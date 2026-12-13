package p472s2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.p562lifecycle.LifecycleOwner;
import p032D1.Links;
import p094J3.EventEntity2;
import p094J3.EventRefPage;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p343g5.Navigation2;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s2.f, reason: use source file name */
/* JADX INFO: compiled from: MorePrivacyToolsStoryFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"Ls2/f;", "LZ4/k;", "Ls2/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LD1/h;", "j", "Le7/g;", "y", "()LD1/h;", "links", "LJ3/t;", "k", "x", "()LJ3/t;", "eventsManager", "Lz/e;", "l", "Lz/e;", "z", "()Lz/e;", "page", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MorePrivacyToolsStoryFragment extends NavigationFragment implements StoryPage {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 eventsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventRefererPage page;

    /* JADX INFO: renamed from: s2.f$a */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.f39703e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f39703e);
        }
    }

    /* JADX INFO: renamed from: s2.f$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<EventsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39704e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f39704e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [J3.t, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final EventsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(EventsManager.class), this.f39704e);
        }
    }

    public MorePrivacyToolsStoryFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new a(null));
        this.eventsManager = LazyJVM.m27662b(new b(null));
        this.page = EventRefererPage.CrossPromoStoryModal;
    }

    /* JADX INFO: renamed from: A */
    public static final void m37899A(MorePrivacyToolsStoryFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m37901x().mo6794c(new EventEntity2(EventName2.CrossPromoStoryViewAllClick.getEventName(), this$0.mo37895d().getTitle()));
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m37902y().mo1660q(EventRefererPage.MorePrivacyToolsStory.getTitle()), null, false, 12, null);
    }

    /* JADX INFO: renamed from: x */
    private final EventsManager m37901x() {
        return (EventsManager) this.eventsManager.getValue();
    }

    /* JADX INFO: renamed from: y */
    private final Links m37902y() {
        return (Links) this.links.getValue();
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        StoryPage.a.m37933c(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: c */
    public EventRefPage mo9433c() {
        return StoryPage.a.m37931a(this);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        StoryPage.a.m37932b(this, telemetryViewModel, eventRefPage);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        View viewInflate = inflater.inflate(C7991g.f28310c1, container, false);
        Intrinsics3.m34266f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((Button) view.findViewById(C7990f.f27902e9)).setOnClickListener(new View.OnClickListener() { // from class: s2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MorePrivacyToolsStoryFragment.m37899A(this.f39699e, view2);
            }
        });
    }

    @Override // p472s2.StoryPage
    /* JADX INFO: renamed from: z, reason: from getter and merged with bridge method [inline-methods] */
    public EventRefererPage mo37895d() {
        return this.page;
    }
}
