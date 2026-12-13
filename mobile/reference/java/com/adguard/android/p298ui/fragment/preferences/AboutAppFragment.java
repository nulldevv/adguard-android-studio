package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.TransitionManager;
import com.adguard.android.p298ui.fragment.preferences.AboutAppFragment;
import com.adguard.corelibs.CoreLibs;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.ViewExtensions;
import p343g5.Clipboard;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.AboutAppViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;

/* JADX INFO: compiled from: AboutAppFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lz/e;", "J", "()Lz/e;", "", "versionTitle", "appVersionToUpdate", "M", "(Ljava/lang/String;Ljava/lang/String;)V", "K", "()Ljava/lang/String;", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "LI2/a;", "n", "Le7/g;", "L", "()LI2/a;", "vm", "LN4/Q;", "o", "LN4/Q;", "assistant", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;", "p", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;", "versionStrategy", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AboutAppFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5001c(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public InterfaceC5000b versionStrategy;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$a */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;", "", "versionTitle", "appVersionToUpdate", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4999a extends AbstractC1350S<C4999a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String versionTitle;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String appVersionToUpdate;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AboutAppFragment f17510i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$a */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AboutAppFragment f17511e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17512i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f17513j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AboutAppFragment aboutAppFragment, String str, String str2) {
                super(3);
                this.f17511e = aboutAppFragment;
                this.f17512i = str;
                this.f17513j = str2;
            }

            /* JADX INFO: renamed from: d */
            public static final void m18525d(View view, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Clipboard clipboard = Clipboard.f32337a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Intrinsics3.m34264d(view2);
                Clipboard.m28999b(clipboard, context, view2, ((TextView) view2).getText(), 0, 8, null);
            }

            /* JADX INFO: renamed from: e */
            public static final boolean m18526e(AboutAppFragment this$0, String versionTitle, String appVersionToUpdate, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(versionTitle, "$versionTitle");
                Intrinsics3.m34267g(appVersionToUpdate, "$appVersionToUpdate");
                this$0.m18520M(versionTitle, appVersionToUpdate);
                return true;
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0046  */
            /* JADX INFO: renamed from: c */
            public final void m18527c(UniversalViewHolder.a aVar, final View view, RecyclerAdapter.b bVar) {
                Spanned spannedFromHtml;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f27990m9);
                Spanned spannedFromHtml2 = null;
                if (textView != null) {
                    final AboutAppFragment aboutAppFragment = this.f17511e;
                    final String str = this.f17512i;
                    final String str2 = this.f17513j;
                    Context context = aboutAppFragment.getContext();
                    if (context != null) {
                        Intrinsics3.m34264d(context);
                        int i10 = C7996l.f29338Sy;
                        Object[] objArr = {aboutAppFragment.m18518K()};
                        if (i10 == 0) {
                            spannedFromHtml = null;
                        } else {
                            spannedFromHtml = HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArr, 1)), 63);
                        }
                    } else {
                        spannedFromHtml = null;
                    }
                    textView.setText(spannedFromHtml);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: W1.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            AboutAppFragment.C4999a.a.m18525d(view, view2);
                        }
                    });
                    textView.setOnLongClickListener(new View.OnLongClickListener() { // from class: W1.b
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            return AboutAppFragment.C4999a.a.m18526e(aboutAppFragment, str, str2, view2);
                        }
                    });
                }
                TextView textView2 = (TextView) view.findViewById(C7990f.f28115y2);
                if (textView2 == null) {
                    return;
                }
                Context context2 = this.f17511e.getContext();
                if (context2 != null) {
                    int i11 = C7996l.f29170Oy;
                    Object[] objArr2 = {String.valueOf(Calendar.getInstance().get(1))};
                    if (i11 != 0) {
                        spannedFromHtml2 = HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(objArr2, 1)), 63);
                    }
                }
                textView2.setText(spannedFromHtml2);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18527c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$b */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4999a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17514e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4999a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$a$c */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4999a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17515e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17516i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2) {
                super(1);
                this.f17515e = str;
                this.f17516i = str2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4999a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.versionTitle, this.f17515e) && Intrinsics3.m34262b(it.appVersionToUpdate, this.f17516i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4999a(AboutAppFragment aboutAppFragment, String versionTitle, String appVersionToUpdate) {
            super(C7991g.f28444v2, new a(aboutAppFragment, versionTitle, appVersionToUpdate), null, b.f17514e, new c(versionTitle, appVersionToUpdate), false, 36, null);
            Intrinsics3.m34267g(versionTitle, "versionTitle");
            Intrinsics3.m34267g(appVersionToUpdate, "appVersionToUpdate");
            this.f17510i = aboutAppFragment;
            this.versionTitle = versionTitle;
            this.appVersionToUpdate = appVersionToUpdate;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$b */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;", "", "a", "b", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC5000b {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a, reason: from toString */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;", "", "versionTitle", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class SimplifiedInfo implements InterfaceC5000b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String versionTitle;

            public SimplifiedInfo(String versionTitle) {
                Intrinsics3.m34267g(versionTitle, "versionTitle");
                this.versionTitle = versionTitle;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getVersionTitle() {
                return this.versionTitle;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SimplifiedInfo) && Intrinsics3.m34262b(this.versionTitle, ((SimplifiedInfo) other).versionTitle);
            }

            public int hashCode() {
                return this.versionTitle.hashCode();
            }

            public String toString() {
                return "SimplifiedInfo(versionTitle=" + this.versionTitle + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b, reason: from toString */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutAppFragment$b;", "", "versionTitle", "appVersionToUpdate", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class TechnicalInfo implements InterfaceC5000b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String versionTitle;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final String appVersionToUpdate;

            public TechnicalInfo(String versionTitle, String appVersionToUpdate) {
                Intrinsics3.m34267g(versionTitle, "versionTitle");
                Intrinsics3.m34267g(appVersionToUpdate, "appVersionToUpdate");
                this.versionTitle = versionTitle;
                this.appVersionToUpdate = appVersionToUpdate;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getAppVersionToUpdate() {
                return this.appVersionToUpdate;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getVersionTitle() {
                return this.versionTitle;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TechnicalInfo)) {
                    return false;
                }
                TechnicalInfo technicalInfo = (TechnicalInfo) other;
                return Intrinsics3.m34262b(this.versionTitle, technicalInfo.versionTitle) && Intrinsics3.m34262b(this.appVersionToUpdate, technicalInfo.appVersionToUpdate);
            }

            public int hashCode() {
                return (this.versionTitle.hashCode() * 31) + this.appVersionToUpdate.hashCode();
            }

            public String toString() {
                return "TechnicalInfo(versionTitle=" + this.versionTitle + ", appVersionToUpdate=" + this.appVersionToUpdate + ")";
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$c */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5001c extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5001c(Object obj) {
            super(2, obj, AboutAppFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18533b(int i10, Bundle bundle) {
            ((AboutAppFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m18533b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$d */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5002d extends Lambda implements InterfaceC10177a<Unit> {
        public C5002d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(AboutAppFragment.this, C7990f.f27870c, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$e */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/a$a;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5003e extends Lambda implements Function1<OptionalHolder<AboutAppViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f17522i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f17523j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f17524k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a */
        /* JADX INFO: compiled from: AboutAppFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AboutAppViewModel.Configuration> f17525e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AboutAppFragment f17526i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AboutAppFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11161a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<AboutAppViewModel.Configuration> f17527e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AboutAppFragment f17528i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11161a(OptionalHolder<AboutAppViewModel.Configuration> optionalHolder, AboutAppFragment aboutAppFragment) {
                    super(1);
                    this.f17527e = optionalHolder;
                    this.f17528i = aboutAppFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                    invoke2(list);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(List<AbstractC1350S<?>> entities) {
                    Intrinsics3.m34267g(entities, "$this$entities");
                    AboutAppViewModel.Configuration configurationM1363a = this.f17527e.m1363a();
                    if (configurationM1363a == null) {
                        return;
                    }
                    if (this.f17528i.versionStrategy == null) {
                        this.f17528i.versionStrategy = new InterfaceC5000b.SimplifiedInfo(configurationM1363a.getVersionTitle());
                    }
                    List listM28616e = CollectionsJVM.m28616e(new C4999a(this.f17528i, configurationM1363a.getVersionTitle(), configurationM1363a.getAppVersionToUpdate()));
                    List<CatalogRow> listM5367b = configurationM1363a.m5367b();
                    AboutAppFragment aboutAppFragment = this.f17528i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5367b, 10));
                    for (CatalogRow catalogRow : listM5367b) {
                        arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), aboutAppFragment.catalogHost, catalogRow.getSnapshot()));
                    }
                    entities.addAll(_Collections.m28174H0(listM28616e, arrayList));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$e$a$b */
            /* JADX INFO: compiled from: AboutAppFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f17529e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m18536a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                    divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C4999a.class)));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m18536a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AboutAppViewModel.Configuration> optionalHolder, AboutAppFragment aboutAppFragment) {
                super(1);
                this.f17525e = optionalHolder;
                this.f17526i = aboutAppFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18535a(LinearRecyclerPackager linearRecycler) {
                Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                linearRecycler.m8719r(new C11161a(this.f17525e, this.f17526i));
                linearRecycler.m8718q(b.f17529e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                m18535a(linearRecyclerPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5003e(RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f17522i = recyclerView;
            this.f17523j = animationView;
            this.f17524k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m18534a(OptionalHolder<AboutAppViewModel.Configuration> holder) {
            Intrinsics3.m34267g(holder, "holder");
            RecyclerAssistant recyclerAssistant = AboutAppFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            AboutAppFragment aboutAppFragment = AboutAppFragment.this;
            RecyclerView recyclerView = this.f17522i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            aboutAppFragment.assistant = LinearRecyclerPackager2.m8586d(recyclerView, null, new a(holder, AboutAppFragment.this), 2, null);
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f17523j;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f17522i, this.f17524k}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AboutAppViewModel.Configuration> optionalHolder) {
            m18534a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$f */
    /* JADX INFO: compiled from: AboutAppFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5004f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17530a;

        public C5004f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17530a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17530a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17530a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$g */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5005g extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17531e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5005g(String str) {
            super(0);
            this.f17531e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17531e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5006h extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17532e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5006h(Fragment fragment) {
            super(0);
            this.f17532e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17532e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5007i extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17533e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5007i(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17533e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17533e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5008j extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17534e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5008j(Lazy5 lazy5) {
            super(0);
            this.f17534e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17534e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AboutAppFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5009k extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17535e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17536i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5009k(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17535e = interfaceC10177a;
            this.f17536i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17535e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17536i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AboutAppFragment() {
        C5005g c5005g = new C5005g(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5007i(new C5006h(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AboutAppViewModel.class), new C5008j(lazy5M27661a), new C5009k(null, lazy5M27661a), c5005g);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AboutScreen;
    }

    /* JADX INFO: renamed from: K */
    public final String m18518K() {
        InterfaceC5000b interfaceC5000b = this.versionStrategy;
        if (interfaceC5000b instanceof InterfaceC5000b.SimplifiedInfo) {
            return "<b>" + ((InterfaceC5000b.SimplifiedInfo) interfaceC5000b).getVersionTitle() + "</b>";
        }
        if (!(interfaceC5000b instanceof InterfaceC5000b.TechnicalInfo)) {
            if (interfaceC5000b == null) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        CoreLibs.Versions coreLibsVersions = CoreLibs.getCoreLibsVersions();
        InterfaceC5000b.TechnicalInfo technicalInfo = (InterfaceC5000b.TechnicalInfo) interfaceC5000b;
        return "<b>" + technicalInfo.getVersionTitle() + " (" + technicalInfo.getAppVersionToUpdate() + ")</b><br><br>MultiKit v4.0.24<br>CoreLibs v" + coreLibsVersions.core + "<br>CoreLibs.ContentScript v" + coreLibsVersions.contentScript + "<br>CoreLibs.ScriptletsLibrary v" + coreLibsVersions.scriptletsLibrary + "<br>CoreLibs.StealthScript v" + coreLibsVersions.stealthScript + "<br>CoreLibs.UserScriptWrapper v" + coreLibsVersions.userScriptWrapper + "<br>DnsLibs v2.10.2";
    }

    /* JADX INFO: renamed from: L */
    public final AboutAppViewModel m18519L() {
        return (AboutAppViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m18520M(String versionTitle, String appVersionToUpdate) {
        InterfaceC5000b simplifiedInfo;
        InterfaceC5000b interfaceC5000b = this.versionStrategy;
        if (interfaceC5000b instanceof InterfaceC5000b.SimplifiedInfo) {
            simplifiedInfo = new InterfaceC5000b.TechnicalInfo(versionTitle, appVersionToUpdate);
        } else {
            if (!(interfaceC5000b instanceof InterfaceC5000b.TechnicalInfo)) {
                if (interfaceC5000b != null) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            simplifiedInfo = new InterfaceC5000b.SimplifiedInfo(versionTitle);
        }
        this.versionStrategy = simplifiedInfo;
        View view = getView();
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            TransitionManager.beginDelayedTransition(viewGroup);
        }
        RecyclerAssistant recyclerAssistant = this.assistant;
        if (recyclerAssistant != null) {
            recyclerAssistant.m8658a();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28282Y, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.assistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28133z9);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ViewExtensions.m28767c(viewFindViewById, 0, new C5002d(), 1, null);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9)))));
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<AboutAppViewModel.Configuration>> realTimeLiveDataM5365g = m18519L().m5365g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5365g.observe(viewLifecycleOwner, new C5004f(new C5003e(recyclerView, animationView, collapsingView)));
        m18519L().m6017f();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18519L(), null, 1, null);
    }
}
