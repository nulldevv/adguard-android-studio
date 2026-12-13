package com.adguard.android.p298ui.fragment.protection.firewall;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.OptionalHolder;
import p046E5.Icon;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p354h5.Animation;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p544z.EventRefererPage;
import p554I2.FirewallNotificationsSettingsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1383u;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0004=>?@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010\u0004R'\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020)0(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006A"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/D$e;", "configurationHolder", "LN4/Q;", "P", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "", "privacyUrl", "Landroid/view/View;", "sourceView", "Le7/E;", "R", "(Ljava/lang/String;Landroid/view/View;)V", "S", "(Landroid/view/View;)V", "Q", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "M", "()Lz/e;", "onResume", "onDestroyView", "Lx5/n;", "LE5/b;", "m", "Le7/g;", "N", "()Lx5/n;", "iconCache", "LI2/D;", "n", "O", "()LI2/D;", "vm", "o", "LN4/Q;", "recyclerAssistant", "p", "Landroidx/recyclerview/widget/RecyclerView;", "LA2/b;", "q", "LA2/b;", "transitiveWarningHandler", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallNotificationsSettingsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$a;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "LI2/D$c;", "app", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;LI2/D$c;)V", "g", "LI2/D$c;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/D$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6169a extends C1386x<C6169a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FirewallNotificationsSettingsViewModel.AppToShow app;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FirewallNotificationsSettingsFragment f22354h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22355e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppToShow f22356i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11431a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallNotificationsSettingsFragment f22357e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppToShow f22358i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11431a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppToShow appToShow) {
                    super(1);
                    this.f22357e = firewallNotificationsSettingsFragment;
                    this.f22358i = appToShow;
                }

                /* JADX INFO: renamed from: a */
                public final void m21809a(boolean z9) {
                    this.f22357e.m21806O().m4745p(this.f22358i.getUid(), z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21809a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppToShow appToShow) {
                super(3);
                this.f22355e = firewallNotificationsSettingsFragment;
                this.f22356i = appToShow;
            }

            /* JADX INFO: renamed from: a */
            public final void m21808a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22355e.m21800N(), this.f22356i.getPackageName(), this.f22356i.getColorStrategy()), false, 2, null);
                view.setMiddleTitle(this.f22356i.getName());
                if (this.f22356i.getTrafficRoutingEnabled()) {
                    view.setMiddleNote((String) null);
                } else {
                    view.setMiddleNote(FragmentExtensions.m23996e(this.f22355e, C7996l.f29445Vf, new Object[0], null, 4, null));
                }
                view.m24350w(this.f22356i.getNotificationEnabled(), new C11431a(this.f22355e, this.f22356i));
                ViewColorStrategyExtensions.m13527h(view, this.f22356i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21808a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$b */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6169a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppToShow f22359e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallNotificationsSettingsViewModel.AppToShow appToShow) {
                super(1);
                this.f22359e = appToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6169a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getApp().getUid() == this.f22359e.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$a$c */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6169a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppToShow f22360e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FirewallNotificationsSettingsViewModel.AppToShow appToShow) {
                super(1);
                this.f22360e = appToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6169a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getApp().getColorStrategy() == this.f22360e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6169a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppToShow app) {
            super(new a(firewallNotificationsSettingsFragment, app), null, new b(app), new c(app), false, 18, null);
            Intrinsics3.m34267g(app, "app");
            this.f22354h = firewallNotificationsSettingsFragment;
            this.app = app;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallNotificationsSettingsViewModel.AppToShow getApp() {
            return this.app;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$b;", "LN4/u;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "LI2/D$a;", "appGroup", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;LI2/D$a;)V", "g", "LI2/D$a;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/D$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6170b extends C1383u<C6170b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FirewallNotificationsSettingsViewModel.AppGroupToShow appGroup;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FirewallNotificationsSettingsFragment f22362h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22363e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppGroupToShow f22364i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11432a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallNotificationsSettingsFragment f22365e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppGroupToShow f22366i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11432a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow) {
                    super(1);
                    this.f22365e = firewallNotificationsSettingsFragment;
                    this.f22366i = appGroupToShow;
                }

                /* JADX INFO: renamed from: a */
                public final void m21816a(boolean z9) {
                    this.f22365e.m21806O().m4745p(this.f22366i.getUid(), z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21816a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow) {
                super(3);
                this.f22363e = firewallNotificationsSettingsFragment;
                this.f22364i = appGroupToShow;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21814c(FirewallNotificationsSettingsViewModel.AppGroupToShow appGroup, FirewallNotificationsSettingsFragment this$0, View view) {
                Intrinsics3.m34267g(appGroup, "$appGroup");
                Intrinsics3.m34267g(this$0, "this$0");
                if (appGroup.getOpened()) {
                    this$0.m21806O().m4738f(appGroup.getUid());
                } else {
                    this$0.m21806O().m4742k(appGroup.getUid());
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m21815b(UniversalViewHolder.a aVar, ConstructITIDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22363e.m21800N(), (String) _Collections.m28214l0(this.f22364i.m4752f()), this.f22364i.getColorStrategy()), false, 2, null);
                view.setMiddleTitle(this.f22364i.getName());
                view.setMiddleSummary(view.getContext().getString(C7996l.f30208na, Integer.valueOf(this.f22364i.m4747a().size())));
                if (this.f22364i.getTrafficRoutingEnabled()) {
                    view.setMiddleNote((String) null);
                } else {
                    view.setMiddleNote(FragmentExtensions.m23996e(this.f22363e, C7996l.f29445Vf, new Object[0], null, 4, null));
                }
                view.m24327u(this.f22364i.getNotificationEnabled(), new C11432a(this.f22363e, this.f22364i));
                ViewColorStrategyExtensions.m13527h(view, this.f22364i.getColorStrategy());
                MiddleImage.a.m37258a(view, this.f22364i.getOpened() ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                final FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow = this.f22364i;
                final FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.f22363e;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallNotificationsSettingsFragment.C6170b.a.m21814c(appGroupToShow, firewallNotificationsSettingsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDS constructITIDS, RecyclerAdapter.b bVar) {
                m21815b(aVar, constructITIDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$b */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6170b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppGroupToShow f22367e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow) {
                super(1);
                this.f22367e = appGroupToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6170b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getAppGroup().getUid() == this.f22367e.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$b$c */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6170b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppGroupToShow f22368e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow) {
                super(1);
                this.f22368e = appGroupToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6170b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getAppGroup().getColorStrategy() == this.f22368e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6170b(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppGroupToShow appGroup) {
            super(new a(firewallNotificationsSettingsFragment, appGroup), null, new b(appGroup), new c(appGroup), false, 18, null);
            Intrinsics3.m34267g(appGroup, "appGroup");
            this.f22362h = firewallNotificationsSettingsFragment;
            this.appGroup = appGroup;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallNotificationsSettingsViewModel.AppGroupToShow getAppGroup() {
            return this.appGroup;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR!\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "LI2/D$b;", "app", "LC5/b;", "appGroupHolder", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;LI2/D$b;LC5/b;)V", "g", "LI2/D$b;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/D$b;", "h", "LC5/b;", "getAppGroupHolder", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6171c extends C1384v<C6171c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FirewallNotificationsSettingsViewModel.AppInGroupToShow app;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final OptionalHolder<C6171c> appGroupHolder;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationsSettingsFragment f22371i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c$a */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppInGroupToShow f22372e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22373i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallNotificationsSettingsViewModel.AppInGroupToShow appInGroupToShow, FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment) {
                super(3);
                this.f22372e = appInGroupToShow;
                this.f22373i = firewallNotificationsSettingsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21820a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f22372e.getName());
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22373i.m21800N(), this.f22372e.getPackageName(), this.f22372e.getColorStrategy()), false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21820a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c$b */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "a", "()Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C6171c> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22374e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppInGroupToShow f22375i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ OptionalHolder<C6171c> f22376j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppInGroupToShow appInGroupToShow, OptionalHolder<C6171c> optionalHolder) {
                super(0);
                this.f22374e = firewallNotificationsSettingsFragment;
                this.f22375i = appInGroupToShow;
                this.f22376j = optionalHolder;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6171c invoke() {
                return new C6171c(this.f22374e, this.f22375i, new OptionalHolder(this.f22376j.m1363a()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c$c */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6171c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppInGroupToShow f22377e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FirewallNotificationsSettingsViewModel.AppInGroupToShow appInGroupToShow) {
                super(1);
                this.f22377e = appInGroupToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6171c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22377e.getPackageName(), it.getApp().getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$c$d */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C6171c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallNotificationsSettingsViewModel.AppInGroupToShow f22378e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(FirewallNotificationsSettingsViewModel.AppInGroupToShow appInGroupToShow) {
                super(1);
                this.f22378e = appInGroupToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6171c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getApp().getColorStrategy() == this.f22378e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6171c(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, FirewallNotificationsSettingsViewModel.AppInGroupToShow app, OptionalHolder<C6171c> appGroupHolder) {
            super(new a(app, firewallNotificationsSettingsFragment), new b(firewallNotificationsSettingsFragment, app, appGroupHolder), new c(app), new d(app), false, 16, null);
            Intrinsics3.m34267g(app, "app");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            this.f22371i = firewallNotificationsSettingsFragment;
            this.app = app;
            this.appGroupHolder = appGroupHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final FirewallNotificationsSettingsViewModel.AppInGroupToShow getApp() {
            return this.app;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "", "enabled", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;ZLX4/a;)V", "g", "Z", "getEnabled", "()Z", "h", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6172d extends AbstractC1350S<C6172d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean enabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationsSettingsFragment f22381i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f22382e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22383i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22384j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11433a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallNotificationsSettingsFragment f22385e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11433a(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment) {
                    super(1);
                    this.f22385e = firewallNotificationsSettingsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21828a(boolean z9) {
                    this.f22385e.m21806O().m4746q(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21828a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ColorStrategy colorStrategy, FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, boolean z9) {
                super(3);
                this.f22382e = colorStrategy;
                this.f22383i = firewallNotificationsSettingsFragment;
                this.f22384j = z9;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21826c(FirewallNotificationsSettingsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21827b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27797V5);
                if (imageView != null) {
                    ViewColorStrategyExtensions.m13526g(imageView, this.f22382e);
                }
                ImageView imageView2 = (ImageView) aVar.m8778b(C7990f.f27993n1);
                if (imageView2 != null) {
                    final FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.f22383i;
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: i2.l
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallNotificationsSettingsFragment.C6172d.a.m21826c(firewallNotificationsSettingsFragment, view2);
                        }
                    });
                }
                ConstructITS constructITS = (ConstructITS) aVar.m8778b(C7990f.f27831Y6);
                if (constructITS != null) {
                    boolean z9 = this.f22384j;
                    ColorStrategy colorStrategy = this.f22382e;
                    constructITS.m24350w(z9, new C11433a(this.f22383i));
                    StartImage.a.m37260a(constructITS, C7989e.f27501o0, false, 2, null);
                    constructITS.setStartIconTintByColorStrategy(colorStrategy);
                    ViewColorStrategyExtensions.m13527h(constructITS, colorStrategy);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21827b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$b */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6172d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22386e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6172d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$d$c */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallNotificationsSettingsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6172d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f22387e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f22387e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6172d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22387e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6172d(FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment, boolean z9, ColorStrategy colorStrategy) {
            super(C7991g.f28166E3, new a(colorStrategy, firewallNotificationsSettingsFragment, z9), null, b.f22386e, new c(colorStrategy), false, 36, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22381i = firewallNotificationsSettingsFragment;
            this.enabled = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$e */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "LI2/D$e;", "kotlin.jvm.PlatformType", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6173e extends Lambda implements Function1<OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22389i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6173e(View view) {
            super(1);
            this.f22389i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21831a(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder) {
            FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = FirewallNotificationsSettingsFragment.this;
            View view = this.f22389i;
            Intrinsics3.m34264d(optionalHolder);
            firewallNotificationsSettingsFragment.m21802Q(view, optionalHolder);
            TransitiveWarningHandler transitiveWarningHandler = FirewallNotificationsSettingsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            RecyclerAssistant recyclerAssistant = FirewallNotificationsSettingsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RecyclerView recyclerView = FirewallNotificationsSettingsFragment.this.recyclerView;
            if (recyclerView != null) {
                FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = FirewallNotificationsSettingsFragment.this;
                View view2 = this.f22389i;
                firewallNotificationsSettingsFragment2.recyclerAssistant = firewallNotificationsSettingsFragment2.m21801P(recyclerView, optionalHolder);
                Animation animation = Animation.f32811a;
                View viewFindViewById = view2.findViewById(C7990f.f28076u7);
                Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
                Animation.m29563p(animation, viewFindViewById, recyclerView, null, 4, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder) {
            m21831a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$f */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6174f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22390a;

        public C6174f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22390a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22390a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22390a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6175g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> f22391e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationsSettingsFragment f22392i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$a */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22393e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21833a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6171c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21833a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$g$b */
        /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> f22394e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallNotificationsSettingsFragment f22395i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder, FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment) {
                super(1);
                this.f22394e = optionalHolder;
                this.f22395i = firewallNotificationsSettingsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                FirewallNotificationsSettingsViewModel.Configuration configurationM1363a = this.f22394e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
                entities.add(new C6172d(this.f22395i, configurationM1363a.getNotificationsEnabled(), configurationM1363a.getColorStrategy()));
                List<FirewallNotificationsSettingsViewModel.AppGroupToShow> listM4765a = configurationM1363a.m4765a();
                FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = this.f22395i;
                for (FirewallNotificationsSettingsViewModel.AppGroupToShow appGroupToShow : listM4765a) {
                    entities.add(new C6170b(firewallNotificationsSettingsFragment, appGroupToShow));
                    if (appGroupToShow.getOpened()) {
                        List<FirewallNotificationsSettingsViewModel.AppInGroupToShow> listM4747a = appGroupToShow.m4747a();
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4747a, 10));
                        Iterator<T> it = listM4747a.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C6171c(firewallNotificationsSettingsFragment, (FirewallNotificationsSettingsViewModel.AppInGroupToShow) it.next(), optionalHolder));
                        }
                        entities.addAll(arrayList);
                    }
                }
                List<FirewallNotificationsSettingsViewModel.AppToShow> listM4766b = configurationM1363a.m4766b();
                FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment2 = this.f22395i;
                Iterator<T> it2 = listM4766b.iterator();
                while (it2.hasNext()) {
                    entities.add(new C6169a(firewallNotificationsSettingsFragment2, (FirewallNotificationsSettingsViewModel.AppToShow) it2.next()));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6175g(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder, FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment) {
            super(1);
            this.f22391e = optionalHolder;
            this.f22392i = firewallNotificationsSettingsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21832a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8718q(a.f22393e);
            linearRecycler.m8719r(new b(this.f22391e, this.f22392i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21832a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$h */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6176h extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> f22397i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6176h(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder) {
            super(1);
            this.f22397i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m21834a(View it) {
            Intrinsics3.m34267g(it, "it");
            TransitiveWarningHandler transitiveWarningHandler = FirewallNotificationsSettingsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m104b();
            }
            FirewallNotificationsSettingsViewModel.Configuration configurationM1363a = this.f22397i.m1363a();
            if (configurationM1363a != null) {
                FirewallNotificationsSettingsFragment firewallNotificationsSettingsFragment = FirewallNotificationsSettingsFragment.this;
                if (!configurationM1363a.getUsageAccessProvided()) {
                    firewallNotificationsSettingsFragment.m21803R(configurationM1363a.getPrivacyUrl(), it);
                } else {
                    if (configurationM1363a.getFirewallEnabled()) {
                        return;
                    }
                    firewallNotificationsSettingsFragment.m21806O().m4744o();
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21834a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$i */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6177i extends Lambda implements Function1<View, Unit> {
        public C6177i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21835a(View it) {
            Intrinsics3.m34267g(it, "it");
            FirewallNotificationsSettingsFragment.this.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), FirewallNotificationsSettingsFragment.this.mo9433c()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21835a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$j */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6178j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> f22399e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6178j(OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f22399e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FirewallNotificationsSettingsViewModel.Configuration configurationM1363a = this.f22399e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getFirewallEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$k */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6179k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22401i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6179k(View view) {
            super(0);
            this.f22401i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsFragment.this.m21804S(this.f22401i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$l */
    /* JADX INFO: compiled from: FirewallNotificationsSettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6180l extends Lambda implements InterfaceC10177a<Unit> {
        public C6180l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallNotificationsSettingsFragment.this.m21806O().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, FirewallNotificationsSettingsFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6181m extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6181m(String str) {
            super(0);
            this.f22403e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f22403e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$n */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6182n extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22404e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6182n(String str) {
            super(0);
            this.f22404e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22404e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6183o extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22405e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6183o(Fragment fragment) {
            super(0);
            this.f22405e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22405e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6184p extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6184p(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22406e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22406e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6185q extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22407e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6185q(Lazy5 lazy5) {
            super(0);
            this.f22407e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22407e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallNotificationsSettingsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6186r extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22408e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22409i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6186r(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22408e = interfaceC10177a;
            this.f22409i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22408e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22409i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FirewallNotificationsSettingsFragment() {
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6181m(null));
        C6182n c6182n = new C6182n(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6184p(new C6183o(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FirewallNotificationsSettingsViewModel.class), new C6185q(lazy5M27661a), new C6186r(null, lazy5M27661a), c6182n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final MemCache<String, Icon> m21800N() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final RecyclerAssistant m21801P(RecyclerView recyclerView, OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6175g(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m21802Q(View view, OptionalHolder<FirewallNotificationsSettingsViewModel.Configuration> optionalHolder) {
        Context context;
        if (this.transitiveWarningHandler != null || (context = view.getContext()) == null || optionalHolder.m1363a() == null) {
            return;
        }
        int i10 = C7996l.f30294pa;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f30251oa), (Function1) new C6176h(optionalHolder), (Function1) new C6177i(), (InterfaceC10177a) new C6178j(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m21803R(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6179k(sourceView), new C6180l(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m21804S(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.NotificationsFirewallScreen;
    }

    /* JADX INFO: renamed from: O */
    public final FirewallNotificationsSettingsViewModel m21806O() {
        return (FirewallNotificationsSettingsViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28241R0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m21806O().m4743l();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        m21806O().m4740h().observe(getViewLifecycleOwner(), new C6174f(new C6173e(view)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21806O(), null, 1, null);
    }
}
