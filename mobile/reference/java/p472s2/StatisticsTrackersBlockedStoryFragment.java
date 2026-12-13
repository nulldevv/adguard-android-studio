package p472s2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.p562lifecycle.LifecycleOwner;
import p056F5.Localization;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p253Z2.DataConverters;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p337g.TupleDoubleDataUnitExtensions;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.BundleExtensions;
import p530x5.Tuple2;
import p540y5.DataConverter;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s2.l, reason: use source file name */
/* JADX INFO: compiled from: StatisticsTrackersBlockedStoryFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m34209d2 = {"Ls2/l;", "LZ4/k;", "Ls2/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LF5/f;", "j", "Le7/g;", "x", "()LF5/f;", "localization", "Lz/e;", "k", "Lz/e;", "y", "()Lz/e;", "page", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsTrackersBlockedStoryFragment extends NavigationFragment implements StoryPage {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventRefererPage page;

    /* JADX INFO: renamed from: s2.l$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39717e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.f39717e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f39717e);
        }
    }

    public StatisticsTrackersBlockedStoryFragment() {
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new b(null));
        this.page = EventRefererPage.StatisticsTrackersBlockedStory;
    }

    /* JADX INFO: renamed from: x */
    private final Localization m37912x() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: z */
    public static final void m37913z(StatisticsTrackersBlockedStoryFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m14045o(C7990f.f27561A0, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()));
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
        View viewInflate = inflater.inflate(C7991g.f28346h2, container, false);
        Intrinsics3.m34266f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        long j10 = arguments != null ? arguments.getLong("arg_count") : 0L;
        TextView textView = (TextView) view.findViewById(C7990f.f27842Z6);
        Tuple2 tuple2M40422b = DataConverter.m40422b(DataConverters.f12628a.m13957a(m37912x(), DataConverters.a.SinceMillions), j10, 0, 2, null);
        Context contextRequireContext = requireContext();
        Intrinsics3.m34266f(contextRequireContext, "requireContext(...)");
        textView.setText(TupleDoubleDataUnitExtensions.m28758b(tuple2M40422b, contextRequireContext));
        ((Button) view.findViewById(C7990f.f27902e9)).setOnClickListener(new View.OnClickListener() { // from class: s2.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StatisticsTrackersBlockedStoryFragment.m37913z(this.f39713e, view2);
            }
        });
    }

    @Override // p472s2.StoryPage
    /* JADX INFO: renamed from: y, reason: from getter and merged with bridge method [inline-methods] */
    public EventRefererPage mo37895d() {
        return this.page;
    }
}
