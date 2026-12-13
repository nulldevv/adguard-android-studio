package p472s2;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.LifecycleOwner;
import java.io.Serializable;
import p032D1.Links;
import p094J3.EventRefPage;
import p101K0.PlusManager;
import p126M5.TelemetryViewModel;
import p255Z4.NavigationFragment;
import p262a1.SettingsManager;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p337g.PlusStateExtensions2;
import p343g5.Navigation2;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: s2.w, reason: use source file name */
/* JADX INFO: compiled from: UnlockAdvancedFeaturesStoryFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00063"}, m34209d2 = {"Ls2/w;", "LZ4/k;", "Ls2/t;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "page", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/widget/Button;", "Ls2/x;", "variant", "x", "(Landroid/widget/Button;Ls2/x;)V", "z", "()Ls2/x;", "", "E", "(Ls2/x;)Ljava/lang/String;", "LD1/h;", "j", "Le7/g;", "A", "()LD1/h;", "links", "LK0/a;", "k", "C", "()LK0/a;", "plusManager", "La1/a;", "l", "D", "()La1/a;", "settingsManager", "Lz/e;", "m", "Lz/e;", "B", "()Lz/e;", "n", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UnlockAdvancedFeaturesStoryFragment extends NavigationFragment implements StoryPage {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 plusManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventRefererPage page;

    /* JADX INFO: renamed from: s2.w$b */
    /* JADX INFO: compiled from: UnlockAdvancedFeaturesStoryFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39748a;

        static {
            int[] iArr = new int[UnlockButtonVariant.values().length];
            try {
                iArr[UnlockButtonVariant.Trial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnlockButtonVariant.Buy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f39748a = iArr;
        }
    }

    /* JADX INFO: renamed from: s2.w$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39749e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f39749e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f39749e);
        }
    }

    /* JADX INFO: renamed from: s2.w$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<PlusManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39750e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f39750e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [K0.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PlusManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PlusManager.class), this.f39750e);
        }
    }

    /* JADX INFO: renamed from: s2.w$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f39751e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f39751e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f39751e);
        }
    }

    public UnlockAdvancedFeaturesStoryFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new c(null));
        this.plusManager = LazyJVM.m27662b(new d(null));
        this.settingsManager = LazyJVM.m27662b(new e(null));
        this.page = EventRefererPage.UnlockAdvancedFeaturesStory;
    }

    /* JADX INFO: renamed from: A */
    private final Links m37935A() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: D */
    private final SettingsManager m37936D() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: y */
    public static final void m37938y(UnlockAdvancedFeaturesStoryFragment this$0, UnlockButtonVariant variant, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(variant, "$variant");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m37941E(variant), null, false, 12, null);
    }

    @Override // p472s2.StoryPage
    /* JADX INFO: renamed from: B, reason: from getter and merged with bridge method [inline-methods] */
    public EventRefererPage mo37895d() {
        return this.page;
    }

    /* JADX INFO: renamed from: C */
    public final PlusManager m37940C() {
        return (PlusManager) this.plusManager.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final String m37941E(UnlockButtonVariant variant) {
        int i10 = b.f39748a[variant.ordinal()];
        if (i10 == 1) {
            return m37935A().mo1661r(m37936D().mo14248I4(), NotificationCompat.CATEGORY_PROMO);
        }
        if (i10 == 2) {
            return m37935A().mo1616F(PlusStateExtensions2.m28748a(m37940C().mo7015cb()), m37936D().mo14248I4(), m37936D().mo14258P3());
        }
        throw new NoWhenBranchMatchedException();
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
        View viewInflate = inflater.inflate(C7991g.f28388n2, container, false);
        Intrinsics3.m34266f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View page, Bundle savedInstanceState) {
        Intrinsics3.m34267g(page, "page");
        super.onViewCreated(page, savedInstanceState);
        View viewFindViewById = page.findViewById(C7990f.f27902e9);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m37942x((Button) viewFindViewById, m37943z());
    }

    /* JADX INFO: renamed from: x */
    public final void m37942x(Button button, final UnlockButtonVariant unlockButtonVariant) {
        button.setText(unlockButtonVariant.getTitleRes());
        button.setOnClickListener(new View.OnClickListener() { // from class: s2.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnlockAdvancedFeaturesStoryFragment.m37938y(this.f39741e, unlockButtonVariant, view);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public final UnlockButtonVariant m37943z() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("arg_unlock_button_variant") : null;
        UnlockButtonVariant unlockButtonVariant = serializable instanceof UnlockButtonVariant ? (UnlockButtonVariant) serializable : null;
        return unlockButtonVariant == null ? UnlockButtonVariant.Buy : unlockButtonVariant;
    }
}
