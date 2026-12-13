package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.UpdateChannelFragment;
import com.adguard.android.storage.UpdateChannel;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.Iterator;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p133N2.ExportViewModel;
import p152P1.BackButtonTelemetryTrackingFragment;
import p255Z4.NavigationFragment;
import p278b2.RelatedToImportExportSettings;
import p278b2.RelatedToImportExportSettingsExtensions8;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p397l4.InterfaceC9494c;
import p411m7.EnumEntries;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.UpdateChannelViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1387y;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.UpdatesSettingsCatalog2;

/* JADX INFO: compiled from: UpdateChannelFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 72\u00020\u00012\u00020\u0002:\u000289B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u0006<²\u0006\f\u0010;\u001a\u00020:8\nX\u008a\u0084\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;", "LP1/j;", "Lb2/w;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/c0$a;", "configurationHolder", "LN4/Q;", "L", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/adguard/android/storage/UpdateChannel;", "channel", "K", "(Lcom/adguard/android/storage/UpdateChannel;)V", "", "channelName", "M", "(Ljava/lang/String;)V", "LI2/c0;", "m", "Le7/g;", "I", "()LI2/c0;", "vm", "Ll4/c;", "n", "H", "()Ll4/c;", "fsAdapter", "o", "LN4/Q;", "recyclerAssistant", "p", "a", "b", "LN2/a;", "expVm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateChannelFragment extends BackButtonTelemetryTrackingFragment implements RelatedToImportExportSettings {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$a;", "LN4/y;", "Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;", "Lcom/adguard/android/storage/UpdateChannel;", "channel", "", "selected", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;Lcom/adguard/android/storage/UpdateChannel;Z)V", "g", "Lcom/adguard/android/storage/UpdateChannel;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/UpdateChannel;", "h", "Z", "j", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5385a extends C1387y<C5385a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final UpdateChannel channel;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdateChannelFragment f18942i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$a */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateChannel f18943e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f18944i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UpdateChannelFragment f18945j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateChannelFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11237a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UpdateChannelFragment f18946e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UpdateChannel f18947i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11237a(UpdateChannelFragment updateChannelFragment, UpdateChannel updateChannel) {
                    super(1);
                    this.f18946e = updateChannelFragment;
                    this.f18947i = updateChannel;
                }

                /* JADX INFO: renamed from: a */
                public final void m19550a(boolean z9) {
                    this.f18946e.m19545K(this.f18947i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19550a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdateChannel updateChannel, boolean z9, UpdateChannelFragment updateChannelFragment) {
                super(3);
                this.f18943e = updateChannel;
                this.f18944i = z9;
                this.f18945j = updateChannelFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19549a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int iM35716c = UpdatesSettingsCatalog2.m35716c(this.f18943e);
                view.setMiddleTitle(iM35716c);
                view.setMiddleSummary(UpdatesSettingsCatalog2.m35715b(this.f18943e));
                view.setCompoundButtonTalkback(iM35716c);
                view.m24380v(this.f18944i, new C11237a(this.f18945j, this.f18943e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m19549a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$b */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5385a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateChannel f18948e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateChannel updateChannel) {
                super(1);
                this.f18948e = updateChannel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5385a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f18948e == it.getChannel());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$a$c */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/UpdateChannelFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5385a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f18949e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9) {
                super(1);
                this.f18949e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5385a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f18949e == it.getSelected());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5385a(UpdateChannelFragment updateChannelFragment, UpdateChannel channel, boolean z9) {
            super(new a(channel, z9, updateChannelFragment), null, new b(channel), new c(z9), false, 18, null);
            Intrinsics3.m34267g(channel, "channel");
            this.f18942i = updateChannelFragment;
            this.channel = channel;
            this.selected = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final UpdateChannel getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$c */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5387c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18950e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5387c(String str) {
            super(0);
            this.f18950e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18950e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$d */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5388d extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18951e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5388d(Fragment fragment) {
            super(0);
            this.f18951e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18951e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5389e extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18952e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5389e(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18952e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18952e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5390f extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18953e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5390f(Lazy5 lazy5) {
            super(0);
            this.f18953e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18953e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5391g extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18954e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18955i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5391g(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18954e = interfaceC10177a;
            this.f18955i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18954e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18955i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$h */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5392h extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5392h(Object obj) {
            super(1, obj, UpdateChannelFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19553a(int i10) {
            NavigationFragment.m14040p((UpdateChannelFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19553a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$i */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/c0$a;", "config", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5393i extends Lambda implements Function1<OptionalHolder<UpdateChannelViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f18957i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5393i(RecyclerView recyclerView) {
            super(1);
            this.f18957i = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19554a(OptionalHolder<UpdateChannelViewModel.Configuration> config) {
            Intrinsics3.m34267g(config, "config");
            UpdateChannelViewModel.Configuration configurationM1363a = config.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            String strM23996e = FragmentExtensions.m23996e(UpdateChannelFragment.this, UpdatesSettingsCatalog2.m35716c(configurationM1363a.getSelectedChannel()), new Object[0], null, 4, null);
            if (configurationM1363a.getShowBackupDialog()) {
                UpdateChannelFragment.this.m19546M(strM23996e);
                UpdateChannelFragment.this.m19544I().m5543h();
            }
            RecyclerAssistant recyclerAssistant = UpdateChannelFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            UpdateChannelFragment updateChannelFragment = UpdateChannelFragment.this;
            RecyclerView recyclerView = this.f18957i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            updateChannelFragment.recyclerAssistant = updateChannelFragment.m19543L(recyclerView, config);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<UpdateChannelViewModel.Configuration> optionalHolder) {
            m19554a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$j */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5394j implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18958a;

        public C5394j(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18958a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18958a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18958a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5395k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UpdateChannelViewModel.Configuration> f18959e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdateChannelFragment f18960i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$k$a */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<UpdateChannelViewModel.Configuration> f18961e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpdateChannelFragment f18962i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<UpdateChannelViewModel.Configuration> optionalHolder, UpdateChannelFragment updateChannelFragment) {
                super(1);
                this.f18961e = optionalHolder;
                this.f18962i = updateChannelFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                UpdateChannelViewModel.Configuration configurationM1363a = this.f18961e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                EnumEntries<UpdateChannel> entries = UpdateChannel.getEntries();
                UpdateChannelFragment updateChannelFragment = this.f18962i;
                Iterator<UpdateChannel> it = entries.iterator();
                while (it.hasNext()) {
                    UpdateChannel next = it.next();
                    entities.add(new C5385a(updateChannelFragment, next, next == configurationM1363a.getSelectedChannel()));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5395k(OptionalHolder<UpdateChannelViewModel.Configuration> optionalHolder, UpdateChannelFragment updateChannelFragment) {
            super(1);
            this.f18959e = optionalHolder;
            this.f18960i = updateChannelFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19555a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f18959e, this.f18960i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19555a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l */
    /* JADX INFO: compiled from: UpdateChannelFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5396l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18963e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdateChannelFragment f18964i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$a */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18965e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f18965e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                String string = context.getString(C7996l.f29734cE, this.f18965e);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b */
        /* JADX INFO: compiled from: UpdateChannelFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateChannelFragment f18966e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$a */
            /* JADX INFO: compiled from: UpdateChannelFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UpdateChannelFragment f18967e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UpdateChannelFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11238a extends FunctionReferenceImpl implements InterfaceC10177a<String> {
                    public C11238a(Object obj) {
                        super(0, obj, UpdateChannelViewModel.class, "generateFileNameToExport", "generateFileNameToExport()Ljava/lang/String;", 0);
                    }

                    @Override // p488t7.InterfaceC10177a
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return ((UpdateChannelViewModel) this.receiver).m5540e();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UpdateChannelFragment updateChannelFragment) {
                    super(1);
                    this.f18967e = updateChannelFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19560c(UpdateChannelFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                    RelatedToImportExportSettingsExtensions8.m15341n(this$0, this$0, 1911, new C11238a(this$0.m19544I()));
                }

                /* JADX INFO: renamed from: b */
                public final void m19561b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29692bE);
                    final UpdateChannelFragment updateChannelFragment = this.f18967e;
                    positive.m1757e(new DialogInterface.b() { // from class: W1.T0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UpdateChannelFragment.C5396l.b.a.m19560c(updateChannelFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19561b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$l$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdateChannelFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11239b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11239b f18968e = new C11239b();

                public C11239b() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m19564c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19565b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29777dE);
                    neutral.m1757e(new DialogInterface.b() { // from class: W1.U0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UpdateChannelFragment.C5396l.b.C11239b.m19564c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19565b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateChannelFragment updateChannelFragment) {
                super(1);
                this.f18966e = updateChannelFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19558a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f18966e));
                buttons.m1770o(C11239b.f18968e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19558a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5396l(String str, UpdateChannelFragment updateChannelFragment) {
            super(1);
            this.f18963e = str;
            this.f18964i = updateChannelFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19556a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29820eE);
            defaultDialog.m1281o().m1317i(new a(this.f18963e));
            defaultDialog.m1296A(new b(this.f18964i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19556a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$m */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5397m extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18969e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5397m(String str) {
            super(0);
            this.f18969e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, l4.c] */
        @Override // p488t7.InterfaceC10177a
        public final InterfaceC9494c invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(InterfaceC9494c.class), this.f18969e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$n */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5398n extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18970e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5398n(String str) {
            super(0);
            this.f18970e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18970e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5399o extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18971e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5399o(Fragment fragment) {
            super(0);
            this.f18971e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18971e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5400p extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18972e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5400p(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18972e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18972e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5401q extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18973e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5401q(Lazy5 lazy5) {
            super(0);
            this.f18973e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18973e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.UpdateChannelFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5402r extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18974e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18975i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5402r(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18974e = interfaceC10177a;
            this.f18975i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18974e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18975i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public UpdateChannelFragment() {
        C5398n c5398n = new C5398n(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5400p(new C5399o(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(UpdateChannelViewModel.class), new C5401q(lazy5M27661a), new C5402r(null, lazy5M27661a), c5398n);
        DI di = DI.f41138a;
        this.fsAdapter = LazyJVM.m27662b(new C5397m(null));
    }

    /* JADX INFO: renamed from: H */
    private final InterfaceC9494c m19541H() {
        return (InterfaceC9494c) this.fsAdapter.getValue();
    }

    /* JADX INFO: renamed from: J */
    public static final ExportViewModel m19542J(Lazy5<ExportViewModel> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final RecyclerAssistant m19543L(RecyclerView recyclerView, OptionalHolder<UpdateChannelViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5395k(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: I */
    public final UpdateChannelViewModel m19544I() {
        return (UpdateChannelViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final void m19545K(UpdateChannel channel) {
        m19544I().m5545k(channel);
    }

    /* JADX INFO: renamed from: M */
    public final void m19546M(String channelName) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Back up settings", null, null, new C5396l(channelName, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        String strMo9408e;
        super.onActivityResult(requestCode, resultCode, data);
        FragmentActivity activity = getActivity();
        if (activity == null || resultCode != -1 || data == null || (data2 = data.getData()) == null || (strMo9408e = m19541H().mo9408e(data2)) == null || requestCode != 1911) {
            return;
        }
        C5387c c5387c = new C5387c(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5389e(new C5388d(this)));
        RelatedToImportExportSettingsExtensions8.m15338k(this, activity, m19542J(FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExportViewModel.class), new C5390f(lazy5M27661a), new C5391g(null, lazy5M27661a), c5387c)), data2, new C5392h(this), strMo9408e);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28395o2, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(C7990f.f28133z9)).setText(C7996l.f29387U4);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<UpdateChannelViewModel.Configuration>> realTimeLiveDataM5541f = m19544I().m5541f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5541f.observe(viewLifecycleOwner, new C5394j(new C5393i(recyclerView)));
        m19544I().m5544i();
    }
}
