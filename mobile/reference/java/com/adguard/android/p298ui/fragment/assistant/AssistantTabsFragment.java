package com.adguard.android.p298ui.fragment.assistant;

import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.adguard.android.p298ui.fragment.assistant.AssistantTabsFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.io.Serializable;
import p162Q1.AssistantAppTabFragment;
import p162Q1.AssistantWebsiteTabFragment;
import p225W4.ListenerExtensions;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AssistantTabsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001f !B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment;", "LZ4/m;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;", "B", "()Lcom/google/android/material/tabs/TabLayoutMediator$TabConfigurationStrategy;", "", "position", "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "D", "(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "", "screenPercentage", "A", "(Lcom/google/android/material/tabs/TabLayout;D)I", "a", "Mode", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantTabsFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "", "Lx5/e;", "", "position", "<init>", "(Ljava/lang/String;II)V", "I", "getPosition", "()I", "code", "getCode", "Companion", "App", "Website", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum Mode implements Countable {
        App(0),
        Website(1);

        private final int code;
        private final int position;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: AssistantTabsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode$Companion;", "Lx5/e$a;", "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion extends Countable.a<Mode> {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$Mode$Companion$a */
            /* JADX INFO: compiled from: AssistantTabsFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C4801a extends FunctionReferenceImpl implements InterfaceC10177a<Mode[]> {

                /* JADX INFO: renamed from: e */
                public static final C4801a f16998e = new C4801a();

                public C4801a() {
                    super(0, Mode.class, "values", "values()[Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", 0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Mode[] invoke() {
                    return Mode.values();
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(C4801a.f16998e);
            }
        }

        Mode(int i10) {
            this.position = i10;
            this.code = i10;
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        @Override // p530x5.Countable
        public int getCode() {
            return this.code;
        }

        public final int getPosition() {
            return this.position;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$a */
    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$a;", "", "<init>", "()V", "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "b", "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "a", "()Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "mode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4802a {

        /* JADX INFO: renamed from: a */
        public static final C4802a f16999a = new C4802a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Mode mode = Mode.App;

        /* JADX INFO: renamed from: a */
        public final Mode m18093a() {
            return mode;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$b */
    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Ljava/io/Serializable;", "strategy", "Landroidx/fragment/app/Fragment;", "fragment", "Lkotlin/Function1;", "", "Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", "resolveMode", "<init>", "(Ljava/io/Serializable;Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "()I", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "a", "Ljava/io/Serializable;", "b", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4803b extends FragmentStateAdapter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Serializable strategy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function1<Integer, Mode> resolveMode;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$b$a */
        /* JADX INFO: compiled from: AssistantTabsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f17003a;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.App.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.Website.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f17003a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4803b(Serializable serializable, Fragment fragment, Function1<? super Integer, ? extends Mode> resolveMode) {
            super(fragment);
            Intrinsics3.m34267g(fragment, "fragment");
            Intrinsics3.m34267g(resolveMode, "resolveMode");
            this.strategy = serializable;
            this.resolveMode = resolveMode;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment createFragment(int position) {
            int i10 = a.f17003a[this.resolveMode.invoke(Integer.valueOf(position)).ordinal()];
            if (i10 == 1) {
                AssistantAppTabFragment assistantAppTabFragment = new AssistantAppTabFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("navigate strategy", this.strategy);
                assistantAppTabFragment.setArguments(bundle);
                return assistantAppTabFragment;
            }
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            AssistantWebsiteTabFragment assistantWebsiteTabFragment = new AssistantWebsiteTabFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("navigate strategy", this.strategy);
            assistantWebsiteTabFragment.setArguments(bundle2);
            return assistantWebsiteTabFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return Mode.getEntries().size();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$c */
    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4804c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17004a;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.App.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.Website.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17004a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$d */
    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4805d extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TabLayout f17006i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4805d(TabLayout tabLayout) {
            super(1);
            this.f17006i = tabLayout;
        }

        /* JADX INFO: renamed from: a */
        public final void m18094a(View it) {
            Intrinsics3.m34267g(it, "it");
            ConstraintLayout constraintLayout = it instanceof ConstraintLayout ? (ConstraintLayout) it : null;
            if (constraintLayout != null) {
                AssistantTabsFragment assistantTabsFragment = AssistantTabsFragment.this;
                TabLayout tabLayout = this.f17006i;
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                int i10 = C7990f.f27779T9;
                Intrinsics3.m34264d(tabLayout);
                constraintSet.constrainMaxHeight(i10, assistantTabsFragment.m18089A(tabLayout, 0.7d));
                constraintSet.constrainMinHeight(C7990f.f27779T9, assistantTabsFragment.m18089A(tabLayout, 0.7d));
                constraintSet.applyTo(constraintLayout);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m18094a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.assistant.AssistantTabsFragment$e */
    /* JADX INFO: compiled from: AssistantTabsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4806e extends FunctionReferenceImpl implements Function1<Integer, Mode> {
        public C4806e(Object obj) {
            super(1, obj, AssistantTabsFragment.class, "resolveMode", "resolveMode(I)Lcom/adguard/android/ui/fragment/assistant/AssistantTabsFragment$Mode;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Mode m18095b(int i10) {
            return ((AssistantTabsFragment) this.receiver).m18091D(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Mode invoke(Integer num) {
            return m18095b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: C */
    public static final void m18085C(AssistantTabsFragment this$0, TabLayout.Tab tab, int i10) {
        int i11;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(tab, "tab");
        int i12 = C4804c.f17004a[this$0.m18091D(i10).ordinal()];
        if (i12 == 1) {
            i11 = C7996l.f29852f3;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = C7996l.f29895g3;
        }
        tab.setText(i11);
    }

    /* JADX INFO: renamed from: A */
    public final int m18089A(TabLayout tabLayout, double screenPercentage) {
        Rect rect = new Rect();
        tabLayout.getLocalVisibleRect(rect);
        int i10 = rect.bottom;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return ((int) (((double) displayMetrics.heightPixels) * screenPercentage)) - i10;
    }

    /* JADX INFO: renamed from: B */
    public final TabLayoutMediator.TabConfigurationStrategy m18090B() {
        return new TabLayoutMediator.TabConfigurationStrategy() { // from class: Q1.j
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i10) {
                AssistantTabsFragment.m18085C(this.f8606a, tab, i10);
            }
        };
    }

    /* JADX INFO: renamed from: D */
    public final Mode m18091D(int position) {
        Mode modeOfOrNull = Mode.INSTANCE.ofOrNull(position, "The position " + position + " is unknown, let's use the default assistant mode tab");
        return modeOfOrNull == null ? C4802a.f16999a.m18093a() : modeOfOrNull;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28386n0, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TabLayout tabLayout = (TabLayout) view.findViewById(C7990f.f28023p9);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(C7990f.f27779T9);
        ListenerExtensions.m13000b(view, new C4805d(tabLayout));
        Bundle arguments = getArguments();
        viewPager2.setAdapter(new C4803b(arguments != null ? arguments.getSerializable("navigate strategy") : null, this, new C4806e(this)));
        viewPager2.setCurrentItem(Mode.App.getPosition(), false);
        new TabLayoutMediator(tabLayout, viewPager2, m18090B()).attach();
    }
}
