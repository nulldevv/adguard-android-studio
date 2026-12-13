package com.adguard.mobile.multikit.common.p300ui.stories;

import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import java.util.List;
import p255Z4.NavigationFragment;
import p292c5.StoriesPlayer;
import p292c5.StoryPauseReason;
import p292c5.StoryPosition;
import p292c5.StoryViewerViewModel;
import p310d5.StoryGroupChangeDirection;
import p310d5.StoryViewerCloseReason;
import p321e5.StoryGroupDescriptor;
import p321e5.StoryPlaybackSnapshot;
import p321e5.StoryViewerContent;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p363i3.C8499f;
import p363i3.C8500g;
import p506v3.FragmentExtensions2;
import p506v3.FragmentViewModelLazy5;
import p506v3.FragmentViewModelLazy6;
import p506v3.FragmentViewModelLazy7;
import p506v3.FragmentViewModelLazy8;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StoryViewerFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0016\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u0003J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006A"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment;", "LZ4/k;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;", "pager", "com/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b", "C", "(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b;", "", "index", "Landroid/widget/FrameLayout;", "I", "(ILandroid/widget/FrameLayout;)V", "H", "(Landroid/widget/FrameLayout;)V", "G", "Lc5/p;", "position", "J", "(Lc5/p;)V", "Lc5/s;", "j", "Le7/g;", "E", "()Lc5/s;", "vm", "k", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;", "pagerContainer", "Landroid/view/Window;", "l", "Landroid/view/Window;", "hostWindow", "m", "Ljava/lang/Integer;", "hostLayoutFlags", "", "n", "Ljava/lang/Boolean;", "hostLightStatusBars", "o", "hostLightNavigationBars", "Lc5/h;", "D", "()Lc5/h;", "player", "p", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryViewerFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StoriesPagerContainer pagerContainer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Window hostWindow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Integer hostLayoutFlags;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Boolean hostLightStatusBars;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Boolean hostLightNavigationBars;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$c */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ld5/b;", "it", "Le7/E;", "a", "(Ld5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6899c extends Lambda implements Function1<StoryViewerCloseReason, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StoriesPagerContainer f25347i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f25348j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6899c(StoriesPagerContainer storiesPagerContainer, Ref ref) {
            super(1);
            this.f25347i = storiesPagerContainer;
            this.f25348j = ref;
        }

        /* JADX INFO: renamed from: a */
        public final void m24089a(StoryViewerCloseReason it) {
            Intrinsics3.m34267g(it, "it");
            StoryViewerFragment.m24077F(StoryViewerFragment.this, this.f25347i, this.f25348j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryViewerCloseReason storyViewerCloseReason) {
            m24089a(storyViewerCloseReason);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$d */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ld5/a;", "direction", "Le7/E;", "a", "(Ld5/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6900d extends Lambda implements Function1<StoryGroupChangeDirection, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StoriesPagerContainer f25350i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6900d(StoriesPagerContainer storiesPagerContainer) {
            super(1);
            this.f25350i = storiesPagerContainer;
        }

        /* JADX INFO: renamed from: a */
        public final void m24090a(StoryGroupChangeDirection direction) {
            Intrinsics3.m34267g(direction, "direction");
            StoriesPagerContainer storiesPagerContainer = StoryViewerFragment.this.pagerContainer;
            StoriesPagerContainer storiesPagerContainer2 = this.f25350i;
            if (storiesPagerContainer != storiesPagerContainer2) {
                return;
            }
            storiesPagerContainer2.m24041n(direction == StoryGroupChangeDirection.Next ? -1 : 1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryGroupChangeDirection storyGroupChangeDirection) {
            m24090a(storyGroupChangeDirection);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$e */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le5/e;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(Le5/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6901e extends Lambda implements Function1<StoryViewerContent, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StoriesPagerContainer f25352i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f25353j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6901e(StoriesPagerContainer storiesPagerContainer, Ref ref) {
            super(1);
            this.f25352i = storiesPagerContainer;
            this.f25353j = ref;
        }

        /* JADX INFO: renamed from: a */
        public final void m24091a(StoryViewerContent storyViewerContent) {
            StoryPlaybackSnapshot value;
            if (StoryViewerFragment.this.pagerContainer == this.f25352i && (value = StoryViewerFragment.this.m24083D().mo16174a().getValue()) != null) {
                if (Intrinsics3.m34262b(value.getState(), StoryPlaybackState.b.f25411a)) {
                    StoryViewerFragment.m24077F(StoryViewerFragment.this, this.f25352i, this.f25353j);
                    return;
                }
                StoryPosition position = value.getPosition();
                if (position == null) {
                    return;
                }
                StoryViewerFragment.this.m24085G();
                StoryViewerFragment.this.m24087I(position.getGroupIndex(), this.f25352i.getCurrentPage());
                StoryViewerFragment.this.m24088J(position);
                StoryViewerFragment.this.m24083D().start();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryViewerContent storyViewerContent) {
            m24091a(storyViewerContent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$f */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le5/c;", "kotlin.jvm.PlatformType", "snapshot", "Le7/E;", "a", "(Le5/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6902f extends Lambda implements Function1<StoryPlaybackSnapshot, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StoriesPagerContainer f25355i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref f25356j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6902f(StoriesPagerContainer storiesPagerContainer, Ref ref) {
            super(1);
            this.f25355i = storiesPagerContainer;
            this.f25356j = ref;
        }

        /* JADX INFO: renamed from: a */
        public final void m24092a(StoryPlaybackSnapshot storyPlaybackSnapshot) {
            if (StoryViewerFragment.this.pagerContainer != this.f25355i) {
                return;
            }
            if (Intrinsics3.m34262b(storyPlaybackSnapshot.getState(), StoryPlaybackState.b.f25411a)) {
                StoryViewerFragment.m24077F(StoryViewerFragment.this, this.f25355i, this.f25356j);
            }
            StoryPosition position = storyPlaybackSnapshot.getPosition();
            if (position != null) {
                StoryViewerFragment.this.m24088J(position);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryPlaybackSnapshot storyPlaybackSnapshot) {
            m24092a(storyPlaybackSnapshot);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$g */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6903g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f25357a;

        public C6903g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f25357a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f25357a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f25357a.invoke(obj);
        }
    }

    public StoryViewerFragment() {
        FragmentExtensions2 fragmentExtensions2 = new FragmentExtensions2(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new FragmentViewModelLazy6(new FragmentViewModelLazy5(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(StoryViewerViewModel.class), new FragmentViewModelLazy7(lazy5M27661a), new FragmentViewModelLazy8(null, lazy5M27661a), fragmentExtensions2);
    }

    /* JADX INFO: renamed from: F */
    public static final void m24077F(StoryViewerFragment storyViewerFragment, StoriesPagerContainer storiesPagerContainer, Ref ref) {
        if (storyViewerFragment.pagerContainer != storiesPagerContainer || ref.f36704e) {
            return;
        }
        ref.f36704e = true;
        FragmentExtensions.m23993b(storyViewerFragment, false, null, 2, null);
    }

    /* JADX INFO: renamed from: C */
    public final C6898b m24082C(StoriesPagerContainer pager) {
        return new C6898b(pager);
    }

    /* JADX INFO: renamed from: D */
    public final StoriesPlayer m24083D() {
        return m24084E().getPlayer();
    }

    /* JADX INFO: renamed from: E */
    public final StoryViewerViewModel m24084E() {
        return (StoryViewerViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final void m24085G() {
        StoriesPagerContainer storiesPagerContainer = this.pagerContainer;
        m24086H(storiesPagerContainer != null ? storiesPagerContainer.getCurrentPage() : null);
        StoriesPagerContainer storiesPagerContainer2 = this.pagerContainer;
        m24086H(storiesPagerContainer2 != null ? storiesPagerContainer2.getAdjacentPage() : null);
    }

    /* JADX INFO: renamed from: H */
    public final void m24086H(FrameLayout container) {
        if (container != null) {
            Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(container.getId());
            if (fragmentFindFragmentById != null) {
                getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentById).commitNowAllowingStateLoss();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m24087I(int index, FrameLayout container) {
        List<StoryGroupDescriptor> listM27624a;
        StoryViewerContent value = m24083D().mo16180g().getValue();
        if (value == null || (listM27624a = value.m27624a()) == null) {
            return;
        }
        int size = listM27624a.size();
        if (index < 0 || index >= size || container == null) {
            return;
        }
        getChildFragmentManager().beginTransaction().replace(container.getId(), StoryGroupFragment.class, StoryGroupFragment.INSTANCE.m24135a(index)).commitNowAllowingStateLoss();
    }

    /* JADX INFO: renamed from: J */
    public final void m24088J(StoryPosition position) {
        StoriesPagerContainer storiesPagerContainer = this.pagerContainer;
        if (storiesPagerContainer != null) {
            storiesPagerContainer.setHasPrev(position.m16191b());
        }
        StoriesPagerContainer storiesPagerContainer2 = this.pagerContainer;
        if (storiesPagerContainer2 != null) {
            storiesPagerContainer2.setHasNext(position.m16190a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C8500g.f33247A, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        m24083D().mo16185l(StoryPauseReason.Lifecycle);
        StoriesPagerContainer storiesPagerContainer = this.pagerContainer;
        this.pagerContainer = null;
        if (storiesPagerContainer != null) {
            storiesPagerContainer.m24052y();
        }
        m24083D().mo16178e();
        m24083D().mo16183j(StoryPauseReason.PagerDrag);
        m24083D().mo16183j(StoryPauseReason.UserLongPress);
        Window window = this.hostWindow;
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowCompat.setDecorFitsSystemWindows(window, m24084E().getConfig().getHostDecorFitsSystemWindows());
            }
            Integer num = this.hostLayoutFlags;
            if (num != null) {
                window.getDecorView().setSystemUiVisibility(num.intValue() | (window.getDecorView().getSystemUiVisibility() & (-1793)));
            }
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
            Boolean bool = this.hostLightStatusBars;
            if (bool != null) {
                windowInsetsControllerCompat.setAppearanceLightStatusBars(bool.booleanValue());
            }
            Boolean bool2 = this.hostLightNavigationBars;
            if (bool2 != null) {
                windowInsetsControllerCompat.setAppearanceLightNavigationBars(bool2.booleanValue());
            }
        }
        this.hostWindow = null;
        this.hostLayoutFlags = null;
        this.hostLightStatusBars = null;
        this.hostLightNavigationBars = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        m24083D().mo16185l(StoryPauseReason.Lifecycle);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m24083D().mo16183j(StoryPauseReason.Lifecycle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m24083D().mo16185l(StoryPauseReason.Lifecycle);
        m24083D().mo16178e();
        m24083D().mo16183j(StoryPauseReason.PagerDrag);
        m24083D().mo16183j(StoryPauseReason.UserLongPress);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            this.hostWindow = window;
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(window, window.getDecorView());
            this.hostLightStatusBars = Boolean.valueOf(windowInsetsControllerCompat.isAppearanceLightStatusBars());
            this.hostLightNavigationBars = Boolean.valueOf(windowInsetsControllerCompat.isAppearanceLightNavigationBars());
            if (Build.VERSION.SDK_INT < 30) {
                this.hostLayoutFlags = Integer.valueOf(window.getDecorView().getSystemUiVisibility() & 1792);
            }
            WindowCompat.setDecorFitsSystemWindows(window, false);
            windowInsetsControllerCompat.setAppearanceLightStatusBars(false);
            windowInsetsControllerCompat.setAppearanceLightNavigationBars(false);
        }
        StoriesPagerContainer storiesPagerContainer = (StoriesPagerContainer) view.findViewById(C8499f.f33213X);
        this.pagerContainer = storiesPagerContainer;
        Intrinsics3.m34264d(storiesPagerContainer);
        storiesPagerContainer.setListener(m24082C(storiesPagerContainer));
        Ref ref = new Ref();
        RealTimeLiveData<StoryViewerCloseReason> realTimeLiveDataMo16177d = m24083D().mo16177d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataMo16177d.observe(viewLifecycleOwner, new C6903g(new C6899c(storiesPagerContainer, ref)));
        RealTimeLiveData<StoryGroupChangeDirection> realTimeLiveDataMo16175b = m24083D().mo16175b();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataMo16175b.observe(viewLifecycleOwner2, new C6903g(new C6900d(storiesPagerContainer)));
        m24083D().mo16180g().observe(getViewLifecycleOwner(), new C6903g(new C6901e(storiesPagerContainer, ref)));
        m24083D().mo16174a().observe(getViewLifecycleOwner(), new C6903g(new C6902f(storiesPagerContainer, ref)));
        m24083D().mo16181h(getArguments());
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryViewerFragment$b */
    /* JADX INFO: compiled from: StoryViewerFragment.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoryViewerFragment$b", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;", "", "direction", "Le7/E;", "f", "(I)V", "a", "e", "()V", "c", "b", "", "translationY", "progress", "g", "(FF)V", "", "commit", DateTokenConverter.CONVERTER_KEY, "(Z)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6898b implements StoriesPagerContainer.InterfaceC6885c {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StoriesPagerContainer f25345b;

        public C6898b(StoriesPagerContainer storiesPagerContainer) {
            this.f25345b = storiesPagerContainer;
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: a */
        public void mo24054a(int direction) {
            StoriesPagerContainer storiesPagerContainer = StoryViewerFragment.this.pagerContainer;
            StoriesPagerContainer storiesPagerContainer2 = this.f25345b;
            if (storiesPagerContainer != storiesPagerContainer2) {
                return;
            }
            storiesPagerContainer2.m24040K();
            StoryViewerFragment.this.m24086H(this.f25345b.getAdjacentPage());
            StoryViewerFragment.this.m24083D().mo16184k(direction == -1 ? StoryGroupChangeDirection.Next : StoryGroupChangeDirection.Previous);
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: b */
        public void mo24055b() {
            if (StoryViewerFragment.this.pagerContainer != this.f25345b) {
                return;
            }
            StoryViewerFragment.this.m24083D().mo16185l(StoryPauseReason.PagerDrag);
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: c */
        public void mo24056c(int direction) {
            if (StoryViewerFragment.this.pagerContainer != this.f25345b) {
                return;
            }
            StoryViewerFragment.this.m24083D().mo16182i(StoryViewerCloseReason.SwipeBeyondBoundary);
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: d */
        public void mo24057d(boolean commit) {
            if (StoryViewerFragment.this.pagerContainer != this.f25345b) {
                return;
            }
            if (commit) {
                StoryViewerFragment.this.m24083D().mo16182i(StoryViewerCloseReason.VerticalDismiss);
            } else {
                StoryViewerFragment.this.m24083D().mo16178e();
            }
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: e */
        public void mo24058e() {
            StoriesPagerContainer storiesPagerContainer = StoryViewerFragment.this.pagerContainer;
            StoriesPagerContainer storiesPagerContainer2 = this.f25345b;
            if (storiesPagerContainer != storiesPagerContainer2) {
                return;
            }
            StoryViewerFragment.this.m24086H(storiesPagerContainer2.getAdjacentPage());
            StoryViewerFragment.this.m24083D().mo16178e();
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: f */
        public void mo24059f(int direction) {
            StoryPosition position;
            if (StoryViewerFragment.this.pagerContainer != this.f25345b) {
                return;
            }
            StoryViewerFragment.this.m24083D().mo16185l(StoryPauseReason.PagerDrag);
            StoryPlaybackSnapshot value = StoryViewerFragment.this.m24083D().mo16174a().getValue();
            if (value == null || (position = value.getPosition()) == null) {
                return;
            }
            StoryViewerFragment.this.m24087I(direction == -1 ? position.getGroupIndex() + 1 : position.getGroupIndex() - 1, this.f25345b.getAdjacentPage());
        }

        @Override // com.adguard.mobile.multikit.common.p300ui.stories.StoriesPagerContainer.InterfaceC6885c
        /* JADX INFO: renamed from: g */
        public void mo24060g(float translationY, float progress) {
        }
    }
}
