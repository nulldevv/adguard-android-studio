package com.adguard.android.p298ui.fragment.preferences.network.proxy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.transition.TransitionManager;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.io.Serializable;
import java.util.Arrays;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p081I0.OutboundProxy;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.StringNumberConversions;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.ProxyServerEditViewModel;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p343g5.RealTimeLiveData;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 m2\u00020\u0001:\u0004nopqB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0003J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(JE\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010!*\u00020%2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00028\u00000)2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010*0)H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00101\u001a\u00020\u000e*\u00020\n2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J%\u00106\u001a\u00020%*\u00020\n2\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b6\u00107J%\u00109\u001a\u000208*\u00020\n2\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b9\u0010:J\u0013\u0010;\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\u00020\u000e*\u00020%H\u0002¢\u0006\u0004\b=\u0010(J\u0013\u0010>\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b>\u0010<R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010IR\u0018\u0010P\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010IR\u0018\u0010R\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010IR\u0018\u0010U\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010W\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u0018\u0010[\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010IR\u0018\u0010l\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006r"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "LI0/c;", "O", "()LI0/c;", "LC5/b;", "LS2/f$a;", "configurationHolder", "Z", "(Landroid/view/View;LC5/b;)V", "LS2/f$b;", "result", "b0", "(LS2/f$b;)V", "", "enabled", "T", "(Z)V", "P", "R", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "input", "c0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V", "Lkotlin/Function1;", "", "converter", "cleverValidator", "d0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;", "proxyType", "S", "(Landroid/view/View;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;)V", "", "id", "value", "M", "(Landroid/view/View;ILjava/lang/String;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "N", "(Landroid/view/View;ILjava/lang/Boolean;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "U", "(Landroid/view/View;)V", "Y", "a0", "LS2/f;", "m", "Le7/g;", "Q", "()LS2/f;", "vm", "n", "LI0/c;", "currentProxy", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "nameInput", "p", "hostInput", "q", "portInput", "r", "usernameInput", "s", "passwordInput", "t", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "filterDnsRequestsSwitch", "u", "trustAnyCertHttpsSwitch", "v", "udpThroughSocks5Switch", "w", "useFakeDnsSwitch", "Landroid/widget/Button;", "x", "Landroid/widget/Button;", "checkConnectionButton", "y", "saveButton", "z", "deleteButton", "LA2/b;", "A", "LA2/b;", "transitiveWarningHandler", "B", "proxyTypeInput", "C", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;", "selectedOutboundProxyType", "D", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerAddOrEditFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ConstructLEIT proxyTypeInput;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public EnumC5654b selectedOutboundProxyType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public OutboundProxy currentProxy;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT nameInput;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT hostInput;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructLEIT portInput;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructLEIT usernameInput;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructLEIT passwordInput;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ConstructITS filterDnsRequestsSwitch;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ConstructITS trustAnyCertHttpsSwitch;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ConstructITS udpThroughSocks5Switch;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ConstructITS useFakeDnsSwitch;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Button checkConnectionButton;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Button saveButton;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Button deleteButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;", "", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "type", "<init>", "(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;)V", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "getType", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", "Companion", "a", "HTTP", "HTTPS", "SOCKS4", "SOCKS5", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5654b {
        HTTP(OutboundProxyMode.HTTP_CONNECT),
        HTTPS(OutboundProxyMode.HTTPS_CONNECT),
        SOCKS4(OutboundProxyMode.SOCKS4),
        SOCKS5(OutboundProxyMode.SOCKS5);

        private final OutboundProxyMode type;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b$a;", "", "<init>", "()V", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;", "a", "(Lcom/adguard/corelibs/network/OutboundProxyMode;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final EnumC5654b m20446a(OutboundProxyMode outboundProxyMode) {
                Intrinsics3.m34267g(outboundProxyMode, "<this>");
                for (EnumC5654b enumC5654b : EnumC5654b.values()) {
                    if (enumC5654b.getType() == outboundProxyMode) {
                        return enumC5654b;
                    }
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        EnumC5654b(OutboundProxyMode outboundProxyMode) {
            this.type = outboundProxyMode;
        }

        public static EnumEntries<EnumC5654b> getEntries() {
            return $ENTRIES;
        }

        public final OutboundProxyMode getType() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$c */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$c;", "Landroid/view/View$OnTouchListener;", "LL4/b;", "popup", "<init>", "(LL4/b;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "LL4/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class ViewOnTouchListenerC5655c implements View.OnTouchListener {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final PopupInterface2 popup;

        public ViewOnTouchListenerC5655c(PopupInterface2 popup) {
            Intrinsics3.m34267g(popup, "popup");
            this.popup = popup;
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View v10, MotionEvent event) {
            if (event == null || event.getAction() != 0) {
                return false;
            }
            this.popup.show();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$d */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$d;", "Ljava/io/Serializable;", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "mode", "", "host", "", "port", "<init>", "(Lcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;I)V", "e", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "b", "()Lcom/adguard/corelibs/network/OutboundProxyMode;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "j", "I", "c", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5656d implements Serializable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final OutboundProxyMode mode;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String host;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int port;

        public C5656d(OutboundProxyMode mode, String host, int i10) {
            Intrinsics3.m34267g(mode, "mode");
            Intrinsics3.m34267g(host, "host");
            this.mode = mode;
            this.host = host;
            this.port = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final OutboundProxyMode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPort() {
            return this.port;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$e */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5657e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20403a;

        static {
            int[] iArr = new int[ProxyServerEditViewModel.b.C10972b.a.values().length];
            try {
                iArr[ProxyServerEditViewModel.b.C10972b.a.TcpFailed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProxyServerEditViewModel.b.C10972b.a.UdpFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProxyServerEditViewModel.b.C10972b.a.SomethingWentWrong.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20403a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$f */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5658f extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final C5658f f20404e = new C5658f();

        public C5658f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            return validateInputAndGetOrShowMistake;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$g */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5659g extends Lambda implements Function1<String, String> {
        public C5659g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            if (StringsJVM.m8997y(validateInputAndGetOrShowMistake)) {
                return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29323Sj, new Object[0], null, 4, null);
            }
            if (NetworkerCommonPart.m3784d(C0661e.f2609n, validateInputAndGetOrShowMistake, false, 2, null) || Patterns.DOMAIN_NAME.matcher(validateInputAndGetOrShowMistake).matches()) {
                return null;
            }
            return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29365Tj, new Object[0], null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$h */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5660h extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final C5660h f20406e = new C5660h();

        public C5660h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            return validateInputAndGetOrShowMistake;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$i */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5661i extends Lambda implements Function1<String, String> {
        public C5661i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            if (StringsJVM.m8997y(validateInputAndGetOrShowMistake)) {
                return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29323Sj, new Object[0], null, 4, null);
            }
            if (validateInputAndGetOrShowMistake.length() > 40) {
                return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29449Vj, new Object[0], null, 4, null);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$j */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5662j extends Lambda implements Function1<String, String> {

        /* JADX INFO: renamed from: e */
        public static final C5662j f20408e = new C5662j();

        public C5662j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            return validateInputAndGetOrShowMistake;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5663k extends Lambda implements Function1<String, String> {
        public C5663k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String validateInputAndGetOrShowMistake) {
            Intrinsics3.m34267g(validateInputAndGetOrShowMistake, "$this$validateInputAndGetOrShowMistake");
            if (StringsJVM.m8997y(validateInputAndGetOrShowMistake)) {
                return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29323Sj, new Object[0], null, 4, null);
            }
            if (C0661e.f2609n.m3800q(validateInputAndGetOrShowMistake)) {
                return null;
            }
            return FragmentExtensions.m23996e(ProxyServerAddOrEditFragment.this, C7996l.f29407Uj, new Object[0], null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$l */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LS2/f$b;", "it", "Le7/E;", "a", "(LS2/f$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5664l extends Lambda implements Function1<ProxyServerEditViewModel.b, Unit> {
        public C5664l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20456a(ProxyServerEditViewModel.b it) {
            Intrinsics3.m34267g(it, "it");
            ProxyServerAddOrEditFragment.this.m20443b0(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProxyServerEditViewModel.b bVar) {
            m20456a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$m */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/f$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5665m extends Lambda implements Function1<OptionalHolder<ProxyServerEditViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20412i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5665m(View view) {
            super(1);
            this.f20412i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20457a(OptionalHolder<ProxyServerEditViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            ProxyServerEditViewModel.Configuration configurationM1363a = it.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ConstructITS constructITS = ProxyServerAddOrEditFragment.this.udpThroughSocks5Switch;
            if (constructITS != null) {
                ViewColorStrategyExtensions.m13527h(constructITS, configurationM1363a.getColorStrategy());
            }
            ConstructITS constructITS2 = ProxyServerAddOrEditFragment.this.useFakeDnsSwitch;
            if (constructITS2 != null) {
                ViewColorStrategyExtensions.m13527h(constructITS2, configurationM1363a.getColorStrategy());
            }
            ProxyServerAddOrEditFragment.this.m20431Z(this.f20412i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ProxyServerEditViewModel.Configuration> optionalHolder) {
            m20457a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$n */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5666n implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20413a;

        public C5666n(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20413a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20413a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20413a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$o */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5667o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PopupInterface2 f20414e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5667o(PopupInterface2 popupInterface2) {
            super(0);
            this.f20414e = popupInterface2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f20414e.show();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5668p extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f20416i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$a */
        /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerAddOrEditFragment f20417e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConstructLEIT f20418i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11317a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProxyServerAddOrEditFragment f20419e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructLEIT f20420i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11317a(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                    super(0);
                    this.f20419e = proxyServerAddOrEditFragment;
                    this.f20420i = constructLEIT;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20419e.m20438S(this.f20420i, EnumC5654b.HTTP);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                super(1);
                this.f20417e = proxyServerAddOrEditFragment;
                this.f20418i = constructLEIT;
            }

            /* JADX INFO: renamed from: a */
            public final void m20459a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11317a(this.f20417e, this.f20418i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20459a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$b */
        /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerAddOrEditFragment f20421e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConstructLEIT f20422i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$b$a */
            /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProxyServerAddOrEditFragment f20423e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructLEIT f20424i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                    super(0);
                    this.f20423e = proxyServerAddOrEditFragment;
                    this.f20424i = constructLEIT;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20423e.m20438S(this.f20424i, EnumC5654b.HTTPS);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                super(1);
                this.f20421e = proxyServerAddOrEditFragment;
                this.f20422i = constructLEIT;
            }

            /* JADX INFO: renamed from: a */
            public final void m20460a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20421e, this.f20422i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20460a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$c */
        /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerAddOrEditFragment f20425e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConstructLEIT f20426i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$c$a */
            /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProxyServerAddOrEditFragment f20427e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructLEIT f20428i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                    super(0);
                    this.f20427e = proxyServerAddOrEditFragment;
                    this.f20428i = constructLEIT;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20427e.m20438S(this.f20428i, EnumC5654b.SOCKS4);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                super(1);
                this.f20425e = proxyServerAddOrEditFragment;
                this.f20426i = constructLEIT;
            }

            /* JADX INFO: renamed from: a */
            public final void m20461a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20425e, this.f20426i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20461a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$d */
        /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerAddOrEditFragment f20429e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConstructLEIT f20430i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$p$d$a */
            /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProxyServerAddOrEditFragment f20431e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructLEIT f20432i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                    super(0);
                    this.f20431e = proxyServerAddOrEditFragment;
                    this.f20432i = constructLEIT;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20431e.m20438S(this.f20432i, EnumC5654b.SOCKS5);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ProxyServerAddOrEditFragment proxyServerAddOrEditFragment, ConstructLEIT constructLEIT) {
                super(1);
                this.f20429e = proxyServerAddOrEditFragment;
                this.f20430i = constructLEIT;
            }

            /* JADX INFO: renamed from: a */
            public final void m20462a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20429e, this.f20430i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20462a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5668p(ConstructLEIT constructLEIT) {
            super(1);
            this.f20416i = constructLEIT;
        }

        /* JADX INFO: renamed from: a */
        public final void m20458a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27720O5, new a(ProxyServerAddOrEditFragment.this, this.f20416i));
            popup.m7708c(C7990f.f27731P5, new b(ProxyServerAddOrEditFragment.this, this.f20416i));
            popup.m7708c(C7990f.f27734P8, new c(ProxyServerAddOrEditFragment.this, this.f20416i));
            popup.m7708c(C7990f.f27745Q8, new d(ProxyServerAddOrEditFragment.this, this.f20416i));
            popup.m7710f(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m20458a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$q */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5669q extends Lambda implements InterfaceC10177a<Unit> {
        public C5669q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TransitiveWarningHandler transitiveWarningHandler = ProxyServerAddOrEditFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$r */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5670r extends Lambda implements InterfaceC10177a<Unit> {
        public C5670r() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerAddOrEditFragment.this.m20436Q().m10665l(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$s */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5671s extends Lambda implements InterfaceC10177a<Unit> {
        public C5671s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(ProxyServerAddOrEditFragment.this, C7990f.f27975l5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$t */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5672t extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ProxyServerEditViewModel.Configuration> f20436e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5672t(OptionalHolder<ProxyServerEditViewModel.Configuration> optionalHolder) {
            super(0);
            this.f20436e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            ProxyServerEditViewModel.Configuration configurationM1363a = this.f20436e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getOutboundProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(!z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$u */
    /* JADX INFO: compiled from: ProxyServerAddOrEditFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5673u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f20438i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5673u(ConstructLEIT constructLEIT) {
            super(0);
            this.f20438i = constructLEIT;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerAddOrEditFragment.this.m20444c0(this.f20438i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$v */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5674v extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20439e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5674v(String str) {
            super(0);
            this.f20439e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20439e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5675w extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20440e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5675w(Fragment fragment) {
            super(0);
            this.f20440e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20440e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5676x extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20441e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5676x(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20441e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20441e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5677y extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20442e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5677y(Lazy5 lazy5) {
            super(0);
            this.f20442e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20442e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5678z extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20443e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20444i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5678z(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20443e = interfaceC10177a;
            this.f20444i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20443e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20444i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ProxyServerAddOrEditFragment() {
        C5674v c5674v = new C5674v(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5676x(new C5675w(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ProxyServerEditViewModel.class), new C5677y(lazy5M27661a), new C5678z(null, lazy5M27661a), c5674v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V */
    public static final void m20428V(ProxyServerAddOrEditFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        OutboundProxy outboundProxyM20435P = this$0.m20435P();
        if (outboundProxyM20435P != null) {
            this$0.m20437R();
            Intrinsics3.m34264d(view);
            ((Snack) new Snack(view).m14362r(C7996l.f29796dr)).m14369y();
            this$0.m20439T(false);
            this$0.m20436Q().m10657c(outboundProxyM20435P);
        }
    }

    /* JADX INFO: renamed from: W */
    public static final void m20429W(ProxyServerAddOrEditFragment this$0, boolean z9, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        OutboundProxy outboundProxyM20435P = this$0.m20435P();
        if (outboundProxyM20435P == null) {
            return;
        }
        this$0.m20436Q().m10664k(outboundProxyM20435P, z9);
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: X */
    public static final void m20430X(OutboundProxy proxy, ProxyServerAddOrEditFragment this$0, View view) {
        Intrinsics3.m34267g(proxy, "$proxy");
        Intrinsics3.m34267g(this$0, "this$0");
        Integer id = proxy.getId();
        if (id != null) {
            this$0.m20436Q().m10663j(id.intValue());
        }
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final void m20431Z(View view, OptionalHolder<ProxyServerEditViewModel.Configuration> configurationHolder) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        C5669q c5669q = new C5669q();
        if (this.transitiveWarningHandler != null) {
            c5669q.invoke();
            return;
        }
        int i10 = C7996l.f29617Zj;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            c5669q.invoke();
        } else {
            this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(C7996l.f29575Yj), (InterfaceC10177a) new C5670r(), (InterfaceC10177a) new C5671s(), (InterfaceC10177a) new C5672t(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
            c5669q.invoke();
        }
    }

    /* JADX INFO: renamed from: M */
    public final ConstructLEIT m20432M(View view, int i10, String str) {
        View viewFindViewById = view.findViewById(i10);
        ConstructLEIT constructLEIT = (ConstructLEIT) viewFindViewById;
        if (str != null) {
            constructLEIT.setText(str);
        }
        Intrinsics3.m34266f(viewFindViewById, "apply(...)");
        return constructLEIT;
    }

    /* JADX INFO: renamed from: N */
    public final ConstructITS m20433N(View view, int i10, Boolean bool) {
        View viewFindViewById = view.findViewById(i10);
        ConstructITS constructITS = (ConstructITS) viewFindViewById;
        if (bool != null) {
            constructITS.setCheckedQuietly(bool.booleanValue());
        }
        Intrinsics3.m34266f(viewFindViewById, "also(...)");
        return constructITS;
    }

    /* JADX INFO: renamed from: O */
    public final OutboundProxy m20434O() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            OutboundProxy outboundProxyM10661g = m20436Q().m10661g(arguments.getInt("current_proxy_id"));
            if (outboundProxyM10661g != null) {
                return outboundProxyM10661g;
            }
        }
        Bundle arguments2 = getArguments();
        OutboundProxy outboundProxy = null;
        if (arguments2 != null && (serializable = arguments2.getSerializable("tor_config")) != null) {
            C5656d c5656d = serializable instanceof C5656d ? (C5656d) serializable : null;
            if (c5656d != null) {
                outboundProxy = new OutboundProxy(null, null, null, false, 15, null);
                outboundProxy.m4538k(true);
                outboundProxy.m4537j(FragmentExtensions.m23996e(this, C7996l.f29661ak, new Object[0], null, 4, null));
                outboundProxy.m4539l(new OutboundProxy.Settings(c5656d.getHost(), c5656d.getPort(), c5656d.getMode(), null, null, false, false, false, false, TypedValues.Position.TYPE_PERCENT_HEIGHT, null));
            }
        }
        return outboundProxy;
    }

    /* JADX INFO: renamed from: P */
    public final OutboundProxy m20435P() {
        String trimmedText;
        ConstructITS constructITS;
        ConstructITS constructITS2;
        ConstructITS constructITS3;
        String trimmedText2;
        String str;
        EnumC5654b enumC5654b = this.selectedOutboundProxyType;
        if (enumC5654b == null) {
            return null;
        }
        ConstructLEIT constructLEIT = this.portInput;
        Integer numM8974m = (constructLEIT == null || (str = (String) m20445d0(constructLEIT, C5662j.f20408e, new C5663k())) == null) ? null : StringNumberConversions.m8974m(str);
        ConstructLEIT constructLEIT2 = this.hostInput;
        String str2 = constructLEIT2 != null ? (String) m20445d0(constructLEIT2, C5658f.f20404e, new C5659g()) : null;
        ConstructLEIT constructLEIT3 = this.nameInput;
        String str3 = constructLEIT3 != null ? (String) m20445d0(constructLEIT3, C5660h.f20406e, new C5661i()) : null;
        if (str3 == null || str2 == null || numM8974m == null) {
            return null;
        }
        OutboundProxy outboundProxy = new OutboundProxy(null, null, null, false, 15, null);
        OutboundProxy outboundProxy2 = this.currentProxy;
        outboundProxy.m4536i(outboundProxy2 != null ? outboundProxy2.getId() : null);
        outboundProxy.m4537j(str3);
        OutboundProxy outboundProxy3 = this.currentProxy;
        boolean z9 = false;
        outboundProxy.m4538k(outboundProxy3 != null ? outboundProxy3.getOrbotIntegration() : false);
        outboundProxy.getSettings().m4555q(str2);
        outboundProxy.getSettings().m4557s(numM8974m.intValue());
        outboundProxy.getSettings().m4556r(enumC5654b.getType());
        OutboundProxy.Settings settings = outboundProxy.getSettings();
        ConstructLEIT constructLEIT4 = this.usernameInput;
        String str4 = "";
        if (constructLEIT4 == null || (trimmedText = constructLEIT4.getTrimmedText()) == null) {
            trimmedText = "";
        }
        settings.m4560v(trimmedText);
        OutboundProxy.Settings settings2 = outboundProxy.getSettings();
        ConstructLEIT constructLEIT5 = this.passwordInput;
        if (constructLEIT5 != null && (trimmedText2 = constructLEIT5.getTrimmedText()) != null) {
            str4 = trimmedText2;
        }
        settings2.m4554p(str4);
        OutboundProxy.Settings settings3 = outboundProxy.getSettings();
        ConstructITS constructITS4 = this.filterDnsRequestsSwitch;
        settings3.m4553o(constructITS4 != null && constructITS4.isChecked());
        outboundProxy.getSettings().m4558t(enumC5654b == EnumC5654b.HTTPS && (constructITS3 = this.trustAnyCertHttpsSwitch) != null && constructITS3.isChecked());
        outboundProxy.getSettings().m4559u(enumC5654b == EnumC5654b.SOCKS5 && (constructITS2 = this.udpThroughSocks5Switch) != null && constructITS2.isChecked());
        OutboundProxy.Settings settings4 = outboundProxy.getSettings();
        if (enumC5654b != EnumC5654b.SOCKS4 && (constructITS = this.useFakeDnsSwitch) != null && constructITS.isChecked()) {
            z9 = true;
        }
        settings4.m4552n(z9);
        return outboundProxy;
    }

    /* JADX INFO: renamed from: Q */
    public final ProxyServerEditViewModel m20436Q() {
        return (ProxyServerEditViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final void m20437R() {
        ConstructLEIT constructLEIT = this.portInput;
        if (constructLEIT != null) {
            constructLEIT.m24364v();
        }
        ConstructLEIT constructLEIT2 = this.hostInput;
        if (constructLEIT2 != null) {
            constructLEIT2.m24364v();
        }
        ConstructLEIT constructLEIT3 = this.nameInput;
        if (constructLEIT3 != null) {
            constructLEIT3.m24364v();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m20438S(View view, EnumC5654b enumC5654b) {
        ConstructLEIT constructLEIT = this.proxyTypeInput;
        if (constructLEIT != null) {
            constructLEIT.setText(enumC5654b.name());
        }
        this.selectedOutboundProxyType = enumC5654b;
        Intrinsics3.m34265e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) view);
        ConstructLEIT constructLEIT2 = this.usernameInput;
        if (constructLEIT2 != null) {
            constructLEIT2.setVisibility(enumC5654b == EnumC5654b.SOCKS4 ? 8 : 0);
        }
        ConstructLEIT constructLEIT3 = this.passwordInput;
        if (constructLEIT3 != null) {
            constructLEIT3.setVisibility(enumC5654b == EnumC5654b.SOCKS4 ? 8 : 0);
        }
        ConstructITS constructITS = this.udpThroughSocks5Switch;
        if (constructITS != null) {
            constructITS.setVisibility(enumC5654b != EnumC5654b.SOCKS5 ? 8 : 0);
        }
        ConstructITS constructITS2 = this.trustAnyCertHttpsSwitch;
        if (constructITS2 != null) {
            constructITS2.setVisibility(enumC5654b != EnumC5654b.HTTPS ? 8 : 0);
        }
        ConstructITS constructITS3 = this.useFakeDnsSwitch;
        if (constructITS3 == null) {
            return;
        }
        constructITS3.setVisibility(enumC5654b == EnumC5654b.SOCKS4 ? 8 : 0);
    }

    /* JADX INFO: renamed from: T */
    public final void m20439T(boolean enabled) {
        Button button = this.saveButton;
        if (button != null) {
            button.setEnabled(enabled);
        }
        Button button2 = this.deleteButton;
        if (button2 != null) {
            button2.setEnabled(enabled);
        }
        Button button3 = this.checkConnectionButton;
        if (button3 != null) {
            button3.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT = this.nameInput;
        if (constructLEIT != null) {
            constructLEIT.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT2 = this.hostInput;
        if (constructLEIT2 != null) {
            constructLEIT2.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT3 = this.portInput;
        if (constructLEIT3 != null) {
            constructLEIT3.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT4 = this.proxyTypeInput;
        if (constructLEIT4 != null) {
            constructLEIT4.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT5 = this.usernameInput;
        if (constructLEIT5 != null) {
            constructLEIT5.setEnabled(enabled);
        }
        ConstructLEIT constructLEIT6 = this.passwordInput;
        if (constructLEIT6 != null) {
            constructLEIT6.setEnabled(enabled);
        }
        ConstructITS constructITS = this.filterDnsRequestsSwitch;
        if (constructITS != null) {
            constructITS.setEnabled(enabled);
        }
        ConstructITS constructITS2 = this.trustAnyCertHttpsSwitch;
        if (constructITS2 != null) {
            constructITS2.setEnabled(enabled);
        }
        ConstructITS constructITS3 = this.udpThroughSocks5Switch;
        if (constructITS3 != null) {
            constructITS3.setEnabled(enabled);
        }
        ConstructITS constructITS4 = this.useFakeDnsSwitch;
        if (constructITS4 == null) {
            return;
        }
        constructITS4.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: U */
    public final void m20440U(View view) {
        Button button = (Button) view.findViewById(C7990f.f27837Z1);
        button.setOnClickListener(new View.OnClickListener() { // from class: a2.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProxyServerAddOrEditFragment.m20428V(this.f12855e, view2);
            }
        });
        this.checkConnectionButton = button;
        Button button2 = (Button) view.findViewById(C7990f.f28088v8);
        OutboundProxy outboundProxy = this.currentProxy;
        final boolean z9 = (outboundProxy != null ? outboundProxy.getId() : null) == null;
        button2.setText(z9 ? C7996l.f29446Vg : C7996l.f29491Wj);
        button2.setOnClickListener(new View.OnClickListener() { // from class: a2.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProxyServerAddOrEditFragment.m20429W(this.f12856e, z9, view2);
            }
        });
        this.saveButton = button2;
        Button button3 = (Button) view.findViewById(C7990f.f27684L2);
        this.deleteButton = button3;
        final OutboundProxy outboundProxy2 = this.currentProxy;
        if (outboundProxy2 != null) {
            if (button3 != null) {
                button3.setOnClickListener(new View.OnClickListener() { // from class: a2.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ProxyServerAddOrEditFragment.m20430X(outboundProxy2, this, view2);
                    }
                });
            }
        } else if (button3 != null) {
            button3.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m20441Y(ConstructLEIT constructLEIT) {
        PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(constructLEIT, C7992h.f28491p, new C5668p(constructLEIT));
        ViewOnTouchListenerC5655c viewOnTouchListenerC5655c = new ViewOnTouchListenerC5655c(popupInterface2M7711a);
        ConstructEditText editTextView = constructLEIT.getEditTextView();
        if (editTextView != null) {
            editTextView.setOnTouchListener(viewOnTouchListenerC5655c);
        }
        constructLEIT.setEndIconClickListener(new C5667o(popupInterface2M7711a));
        EnumC5654b enumC5654b = this.selectedOutboundProxyType;
        if (enumC5654b == null) {
            enumC5654b = EnumC5654b.SOCKS5;
        }
        m20438S(constructLEIT, enumC5654b);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m20442a0(View view) {
        ConstructITS constructITS;
        ((TextView) view.findViewById(C7990f.f28133z9)).setText(this.currentProxy == null ? C7996l.f29488Wg : C7996l.f29533Xj);
        OutboundProxy outboundProxy = this.currentProxy;
        OutboundProxy.Settings settings = outboundProxy != null ? outboundProxy.getSettings() : null;
        boolean filterDnsRequests = settings != null ? settings.getFilterDnsRequests() : true;
        int i10 = C7990f.f27678K7;
        OutboundProxy outboundProxy2 = this.currentProxy;
        this.nameInput = m20432M(view, i10, outboundProxy2 != null ? outboundProxy2.getName() : null);
        this.hostInput = m20432M(view, C7990f.f27667J7, settings != null ? settings.getProxyHost() : null);
        this.portInput = m20432M(view, C7990f.f27700M7, settings != null ? Integer.valueOf(settings.getProxyPort()).toString() : null);
        this.usernameInput = m20432M(view, C7990f.f27733P7, settings != null ? settings.getUsername() : null);
        ConstructLEIT constructLEITM20432M = m20432M(view, C7990f.f27689L7, settings != null ? settings.getPassword() : null);
        PasswordTransformationMethod passwordTransformationMethod = PasswordTransformationMethod.getInstance();
        Intrinsics3.m34266f(passwordTransformationMethod, "getInstance(...)");
        constructLEITM20432M.setTransformationMethod(passwordTransformationMethod);
        constructLEITM20432M.setEndIconClickListener(new C5673u(constructLEITM20432M));
        this.passwordInput = constructLEITM20432M;
        this.filterDnsRequestsSwitch = m20433N(view, C7990f.f27674K3, Boolean.valueOf(filterDnsRequests));
        this.trustAnyCertHttpsSwitch = m20433N(view, C7990f.f27786U5, settings != null ? Boolean.valueOf(settings.getTrustAnyCertificate()) : null);
        this.udpThroughSocks5Switch = m20433N(view, C7990f.f27669J9, settings != null ? Boolean.valueOf(settings.getUdpThroughSocks5Enabled()) : null);
        this.useFakeDnsSwitch = m20433N(view, C7990f.f27735P9, settings != null ? Boolean.valueOf(settings.getFakeDnsEnabled()) : null);
        if (m20436Q().m10658d() && (constructITS = this.filterDnsRequestsSwitch) != null) {
            constructITS.setVisibility(0);
        }
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27722O7);
        ConstructEditText editTextView = constructLEIT.getEditTextView();
        if (editTextView != null) {
            editTextView.setFocusable(false);
        }
        this.proxyTypeInput = constructLEIT;
        if (constructLEIT != null) {
            m20441Y(constructLEIT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b0 */
    public final void m20443b0(ProxyServerEditViewModel.b result) {
        int i10;
        View view = getView();
        if (view == null) {
            return;
        }
        Snack snack = new Snack(view);
        if (result instanceof ProxyServerEditViewModel.b.a) {
            i10 = C7996l.f29839er;
        } else {
            if (!(result instanceof ProxyServerEditViewModel.b.C10972b)) {
                throw new NoWhenBranchMatchedException();
            }
            int i11 = C5657e.f20403a[((ProxyServerEditViewModel.b.C10972b) result).getCause().ordinal()];
            if (i11 == 1) {
                i10 = C7996l.f29882fr;
            } else if (i11 == 2) {
                i10 = C7996l.f29925gr;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f29753cr;
            }
        }
        ((Snack) snack.m14362r(i10)).m14369y();
        m20439T(true);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m20444c0(ConstructLEIT input) {
        if (input.getTransformationMethod() instanceof PasswordTransformationMethod) {
            HideReturnsTransformationMethod hideReturnsTransformationMethod = HideReturnsTransformationMethod.getInstance();
            Intrinsics3.m34266f(hideReturnsTransformationMethod, "getInstance(...)");
            input.setTransformationMethod(hideReturnsTransformationMethod);
            EndImage.a.m37252a(input, C7989e.f27467h1, false, 2, null);
        } else {
            PasswordTransformationMethod passwordTransformationMethod = PasswordTransformationMethod.getInstance();
            Intrinsics3.m34266f(passwordTransformationMethod, "getInstance(...)");
            input.setTransformationMethod(passwordTransformationMethod);
            EndImage.a.m37252a(input, C7989e.f27462g1, false, 2, null);
        }
        Editable text = input.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d0 */
    public final <T> T m20445d0(ConstructLEIT constructLEIT, Function1<? super String, ? extends T> function1, Function1<? super T, String> function2) {
        T tInvoke;
        String trimmedText = constructLEIT.getTrimmedText();
        if (trimmedText != null && (tInvoke = function1.invoke(trimmedText)) != 0) {
            String strInvoke = function2.invoke(tInvoke);
            if (strInvoke == null) {
                return tInvoke;
            }
            constructLEIT.m24368z(strInvoke, 1);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28206L1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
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
        m20436Q().m10662h();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        OutboundProxy.Settings settings;
        OutboundProxyMode proxyMode;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OutboundProxy outboundProxyM20434O = m20434O();
        this.currentProxy = outboundProxyM20434O;
        this.selectedOutboundProxyType = (outboundProxyM20434O == null || (settings = outboundProxyM20434O.getSettings()) == null || (proxyMode = settings.getProxyMode()) == null) ? null : EnumC5654b.INSTANCE.m20446a(proxyMode);
        m20442a0(view);
        m20440U(view);
        RealTimeLiveData<ProxyServerEditViewModel.b> realTimeLiveDataM10659e = m20436Q().m10659e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10659e.observe(viewLifecycleOwner, new C5666n(new C5664l()));
        RealTimeLiveData<OptionalHolder<ProxyServerEditViewModel.Configuration>> realTimeLiveDataM10660f = m20436Q().m10660f();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10660f.observe(viewLifecycleOwner2, new C5666n(new C5665m(view)));
    }
}
