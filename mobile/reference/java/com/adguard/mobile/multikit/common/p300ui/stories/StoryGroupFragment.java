package com.adguard.mobile.multikit.common.p300ui.stories;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.Insets;
import androidx.core.os.Bundle2;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.p562lifecycle.LiveData;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.stories.StoryGroupFragment;
import java.util.List;
import p255Z4.NavigationFragment;
import p292c5.StoriesPlayer;
import p292c5.StoryPauseReason;
import p292c5.StoryPosition;
import p292c5.StoryTapListener;
import p310d5.StoryViewerCloseReason;
import p321e5.StoryGroupDescriptor;
import p321e5.StoryPageDescriptor;
import p321e5.StoryPlaybackSnapshot;
import p321e5.StoryViewerContent;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7._Collections;
import p363i3.C8499f;
import p363i3.C8500g;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b, reason: use source file name */
/* JADX INFO: compiled from: StoryGroupFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0019\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u0010;\u001a\u0004\u0018\u0001088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006>"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/b;", "LZ4/k;", "", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Le5/c;", "snapshot", "K", "(Le5/c;)V", "", "pageIndex", "L", "(I)V", "", "pageKey", "Landroidx/fragment/app/Fragment;", "G", "(Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;", "j", "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;", "progressView", "k", "Landroid/view/ViewGroup;", "contentContainer", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;", "l", "Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;", "overlay", "Lc5/p;", "m", "Lc5/p;", "lastRenderedPosition", "n", "Ljava/lang/Integer;", "shownPageIndex", "o", "I", "navigationBarsBottomInset", "E", "()I", "groupIndex", "Lc5/h;", "F", "()Lc5/h;", "player", "p", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StoryGroupFragment extends NavigationFragment {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public StoryProgressView progressView;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ViewGroup contentContainer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StoriesTouchOverlay overlay;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StoryPosition lastRenderedPosition;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Integer shownPageIndex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int navigationBarsBottomInset;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StoryGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/b$a;", "", "<init>", "()V", "", "groupIndex", "Landroid/os/Bundle;", "a", "(I)Landroid/os/Bundle;", "", "ARG_GROUP_INDEX", "Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Bundle m24135a(int groupIndex) {
            return Bundle2.bundleOf(Tuples3.m27680a("kit_story_group_index", Integer.valueOf(groupIndex)));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b$b */
    /* JADX INFO: compiled from: StoryGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/b$b", "Lc5/q;", "Le7/E;", "b", "()V", DateTokenConverter.CONVERTER_KEY, "a", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements StoryTapListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ StoriesTouchOverlay f25405b;

        public b(StoriesTouchOverlay storiesTouchOverlay) {
            this.f25405b = storiesTouchOverlay;
        }

        @Override // p292c5.StoryTapListener
        /* JADX INFO: renamed from: a */
        public void mo16194a() {
            StoriesPlayer storiesPlayerM24131F;
            if (StoryGroupFragment.this.isAdded() && StoryGroupFragment.this.overlay == this.f25405b && (storiesPlayerM24131F = StoryGroupFragment.this.m24131F()) != null) {
                storiesPlayerM24131F.mo16185l(StoryPauseReason.UserLongPress);
            }
        }

        @Override // p292c5.StoryTapListener
        /* JADX INFO: renamed from: b */
        public void mo16195b() {
            StoriesPlayer storiesPlayerM24131F;
            if (StoryGroupFragment.this.isAdded() && StoryGroupFragment.this.overlay == this.f25405b && (storiesPlayerM24131F = StoryGroupFragment.this.m24131F()) != null) {
                storiesPlayerM24131F.previous();
            }
        }

        @Override // p292c5.StoryTapListener
        /* JADX INFO: renamed from: c */
        public void mo16196c() {
            StoriesPlayer storiesPlayerM24131F;
            if (StoryGroupFragment.this.isAdded() && StoryGroupFragment.this.overlay == this.f25405b && (storiesPlayerM24131F = StoryGroupFragment.this.m24131F()) != null) {
                storiesPlayerM24131F.mo16183j(StoryPauseReason.UserLongPress);
            }
        }

        @Override // p292c5.StoryTapListener
        /* JADX INFO: renamed from: d */
        public void mo16197d() {
            StoriesPlayer storiesPlayerM24131F;
            if (StoryGroupFragment.this.isAdded() && StoryGroupFragment.this.overlay == this.f25405b && (storiesPlayerM24131F = StoryGroupFragment.this.m24131F()) != null) {
                storiesPlayerM24131F.next();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b$c */
    /* JADX INFO: compiled from: StoryGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le5/e;", "kotlin.jvm.PlatformType", "content", "Le7/E;", "a", "(Le5/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<StoryViewerContent, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StoriesPlayer f25407i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(StoriesPlayer storiesPlayer) {
            super(1);
            this.f25407i = storiesPlayer;
        }

        /* JADX INFO: renamed from: a */
        public final void m24136a(StoryViewerContent storyViewerContent) {
            List<StoryPageDescriptor> listM27617a;
            StoryProgressView storyProgressView = StoryGroupFragment.this.progressView;
            if (storyProgressView != null) {
                StoryGroupDescriptor storyGroupDescriptor = (StoryGroupDescriptor) _Collections.m28217o0(storyViewerContent.m27624a(), StoryGroupFragment.this.m24130E());
                storyProgressView.setSegmentsCount((storyGroupDescriptor == null || (listM27617a = storyGroupDescriptor.m27617a()) == null) ? 0 : listM27617a.size());
            }
            StoryGroupFragment.this.m24133K(this.f25407i.mo16174a().getValue());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryViewerContent storyViewerContent) {
            m24136a(storyViewerContent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b$d */
    /* JADX INFO: compiled from: StoryGroupFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le5/c;", "kotlin.jvm.PlatformType", "it", "Le7/E;", "a", "(Le5/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<StoryPlaybackSnapshot, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24137a(StoryPlaybackSnapshot storyPlaybackSnapshot) {
            StoryGroupFragment.this.m24133K(storyPlaybackSnapshot);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StoryPlaybackSnapshot storyPlaybackSnapshot) {
            m24137a(storyPlaybackSnapshot);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.b$e */
    /* JADX INFO: compiled from: StoryGroupFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f25409a;

        public e(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f25409a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f25409a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f25409a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: H */
    public static final void m24123H(StoryGroupFragment this$0, View view) {
        StoriesPlayer storiesPlayerM24131F;
        Intrinsics3.m34267g(this$0, "this$0");
        if (!this$0.isAdded() || (storiesPlayerM24131F = this$0.m24131F()) == null) {
            return;
        }
        storiesPlayerM24131F.mo16182i(StoryViewerCloseReason.CloseButton);
    }

    /* JADX INFO: renamed from: I */
    public static final WindowInsetsCompat m24124I(View topBar, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(topBar, "topBar");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        topBar.setPadding(topBar.getPaddingLeft(), insets2.top, topBar.getPaddingRight(), topBar.getPaddingBottom());
        return insets;
    }

    /* JADX INFO: renamed from: J */
    public static final WindowInsetsCompat m24125J(StoryGroupFragment this$0, ViewGroup container, View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(container, "$container");
        Intrinsics3.m34267g(view, "<anonymous parameter 0>");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        this$0.navigationBarsBottomInset = insets2.bottom;
        View childAt = container.getChildAt(0);
        if (childAt != null) {
            childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), this$0.navigationBarsBottomInset);
        }
        return insets;
    }

    /* JADX INFO: renamed from: E */
    public final int m24130E() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("kit_story_group_index");
        }
        return 0;
    }

    /* JADX INFO: renamed from: F */
    public final StoriesPlayer m24131F() {
        Fragment parentFragment = getParentFragment();
        StoryViewerFragment storyViewerFragment = parentFragment instanceof StoryViewerFragment ? (StoryViewerFragment) parentFragment : null;
        if (storyViewerFragment != null) {
            return storyViewerFragment.m24083D();
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public final Fragment m24132G(String pageKey) {
        ClassLoader classLoader = StoryGroupFragment.class.getClassLoader();
        if (classLoader == null) {
            return null;
        }
        try {
            return getChildFragmentManager().getFragmentFactory().instantiate(classLoader, pageKey);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m24133K(StoryPlaybackSnapshot snapshot) {
        StoryProgressView storyProgressView;
        StoriesPlayer storiesPlayerM24131F;
        if (snapshot == null) {
            return;
        }
        if (Intrinsics3.m34262b(snapshot.getState(), StoryPlaybackState.b.f25411a)) {
            StoryProgressView storyProgressView2 = this.progressView;
            if (storyProgressView2 != null) {
                storyProgressView2.m24068c();
                return;
            }
            return;
        }
        StoryPosition position = snapshot.getPosition();
        if (position == null || (storyProgressView = this.progressView) == null || (storiesPlayerM24131F = m24131F()) == null) {
            return;
        }
        if (position.getGroupIndex() != m24130E()) {
            if (this.shownPageIndex == null) {
                this.shownPageIndex = 0;
                m24134L(0);
                storyProgressView.setCurrent(0);
                return;
            }
            return;
        }
        if (!Intrinsics3.m34262b(position, this.lastRenderedPosition)) {
            this.lastRenderedPosition = position;
            Integer num = this.shownPageIndex;
            int pageIndex = position.getPageIndex();
            if (num == null || num.intValue() != pageIndex) {
                this.shownPageIndex = Integer.valueOf(position.getPageIndex());
                m24134L(position.getPageIndex());
            }
            storyProgressView.setCurrent(position.getPageIndex());
        }
        if (storiesPlayerM24131F.mo16174a().getValue() != snapshot) {
            return;
        }
        if (Intrinsics3.m34262b(snapshot.getState(), StoryPlaybackState.a.f25410a)) {
            storyProgressView.m24069d(storiesPlayerM24131F.mo16176c(), storiesPlayerM24131F.mo16179f());
        } else {
            storyProgressView.m24068c();
            storyProgressView.setProgress(storiesPlayerM24131F.mo16179f());
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m24134L(int pageIndex) {
        ViewGroup viewGroup;
        LiveData<StoryViewerContent> liveDataMo16180g;
        StoryViewerContent value;
        List<StoryGroupDescriptor> listM27624a;
        StoryGroupDescriptor storyGroupDescriptor;
        List<StoryPageDescriptor> listM27617a;
        StoryPageDescriptor storyPageDescriptor;
        View childAt;
        if (isAdded() && (viewGroup = this.contentContainer) != null) {
            int id = viewGroup.getId();
            StoriesPlayer storiesPlayerM24131F = m24131F();
            if (storiesPlayerM24131F == null || (liveDataMo16180g = storiesPlayerM24131F.mo16180g()) == null || (value = liveDataMo16180g.getValue()) == null || (listM27624a = value.m27624a()) == null || (storyGroupDescriptor = (StoryGroupDescriptor) _Collections.m28217o0(listM27624a, m24130E())) == null || (listM27617a = storyGroupDescriptor.m27617a()) == null || (storyPageDescriptor = (StoryPageDescriptor) _Collections.m28217o0(listM27617a, pageIndex)) == null) {
                return;
            }
            Fragment fragmentM24132G = m24132G(storyPageDescriptor.getPageKey());
            if (fragmentM24132G == null) {
                StoriesPlayer storiesPlayerM24131F2 = m24131F();
                if (storiesPlayerM24131F2 != null) {
                    storiesPlayerM24131F2.mo16182i(StoryViewerCloseReason.EmptyContent);
                    return;
                }
                return;
            }
            fragmentM24132G.setArguments(storyPageDescriptor.getArguments());
            getChildFragmentManager().beginTransaction().replace(id, fragmentM24132G).commitNowAllowingStateLoss();
            ViewGroup viewGroup2 = this.contentContainer;
            if (viewGroup2 == null || (childAt = viewGroup2.getChildAt(0)) == null) {
                return;
            }
            childAt.setPadding(childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), this.navigationBarsBottomInset);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C8500g.f33300z, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        StoryProgressView storyProgressView = this.progressView;
        if (storyProgressView != null) {
            storyProgressView.m24068c();
        }
        this.progressView = null;
        this.contentContainer = null;
        this.overlay = null;
        this.lastRenderedPosition = null;
        this.shownPageIndex = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        this.progressView = (StoryProgressView) view.findViewById(C8499f.f33214Y);
        this.contentContainer = (ViewGroup) view.findViewById(C8499f.f33211V);
        this.overlay = (StoriesTouchOverlay) view.findViewById(C8499f.f33212W);
        ImageView imageView = (ImageView) view.findViewById(C8499f.f33210U);
        StoryProgressView storyProgressView = this.progressView;
        imageView.setImageTintList(storyProgressView != null ? storyProgressView.getCloseIconTint() : null);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c5.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StoryGroupFragment.m24123H(this.f14749e, view2);
            }
        });
        final ViewGroup viewGroup = this.contentContainer;
        if (viewGroup == null) {
            StoriesPlayer storiesPlayerM24131F = m24131F();
            if (storiesPlayerM24131F != null) {
                storiesPlayerM24131F.mo16182i(StoryViewerCloseReason.EmptyContent);
                return;
            }
            return;
        }
        StoriesTouchOverlay storiesTouchOverlay = this.overlay;
        if (storiesTouchOverlay != null) {
            storiesTouchOverlay.setContentContainer(viewGroup);
        }
        if (storiesTouchOverlay != null) {
            storiesTouchOverlay.setTapListener(new b(storiesTouchOverlay));
        }
        ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(C8499f.f33215Z), new OnApplyWindowInsetsListener() { // from class: c5.j
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return StoryGroupFragment.m24124I(view2, windowInsetsCompat);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: c5.k
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return StoryGroupFragment.m24125J(this.f14750a, viewGroup, view2, windowInsetsCompat);
            }
        });
        StoriesPlayer storiesPlayerM24131F2 = m24131F();
        if (storiesPlayerM24131F2 == null) {
            return;
        }
        storiesPlayerM24131F2.mo16180g().observe(getViewLifecycleOwner(), new e(new c(storiesPlayerM24131F2)));
        storiesPlayerM24131F2.mo16174a().observe(getViewLifecycleOwner(), new e(new d()));
    }
}
