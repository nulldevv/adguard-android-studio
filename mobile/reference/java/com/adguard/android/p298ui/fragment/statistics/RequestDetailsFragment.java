package com.adguard.android.p298ui.fragment.statistics;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.RequestDetailsFragment;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.corelibs.proxy.RequestFailedReason;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.RequestStatus;
import com.adguard.dnslibs.proxy.DnsBlockingReason;
import com.adguard.filter.NativeFilterRule;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITT;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p046E5.Icon;
import p060G.FilteringLogEvents;
import p060G.TlsConnectionDetails;
import p066G5.C0661e;
import p070H.AbstractC0712w;
import p071H0.OriginalCertificateInfo;
import p139N8.StringsJVM;
import p193T2.FilterRuleAction;
import p193T2.RequestDetailsViewModel;
import p193T2.RuleType2;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p266a5.Snack;
import p281b5.DefaultSnackbarWrapper;
import p308d3.ResourceType;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p337g.OriginalCertificateInfoExtensions;
import p343g5.Clipboard;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p395l2.AddFilterRuleFragmentSetUpEvent;
import p395l2.FilterRuleActionSentEvent;
import p406m2.RequestDetailsExtensions;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p442p5.EndImage;
import p442p5.StartImage;
import p483t2.Traffic;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1335C;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.Shadows;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: RequestDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 Ï\u00012\u00020\u0001:\u0018Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001Ù\u0001«\u0001±\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\b2\b\b\u0001\u0010\u0013\u001a\u00020\u00062\b\b\u0001\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00060\u001cR\u00020\u0000*\u00020\b2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00060\u001fR\u00020\u0000*\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00060\u001fR\u00020\u0000*\u00020\rH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00060\u001fR\u00020\u0000*\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00060\u001fR\u00020\u0000*\u00020\r2\b\b\u0001\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b*\u0010)J\u001b\u0010,\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J%\u0010.\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\b2\b\b\u0001\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u0010)J\u001b\u00101\u001a\b\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b1\u0010)J\u001b\u00104\u001a\b\u0018\u000103R\u00020\u0000*\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u001b\u00108\u001a\b\u0018\u000107R\u00020\u0000*\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010;\u001a\u00020\u0015*\u00020:H\u0002¢\u0006\u0004\b;\u0010<J\u001d\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0>*\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010?*\u00020=H\u0002¢\u0006\u0004\bB\u0010CJ-\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020D2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020H2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bI\u0010JJ%\u0010L\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020K2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020N2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010PJ%\u0010R\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020Q2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bR\u0010SJ%\u0010U\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020T2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010VJ%\u0010X\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020W2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bX\u0010YJ%\u0010[\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020Z2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b[\u0010\\J%\u0010^\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020]2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020`H\u0002¢\u0006\u0004\ba\u0010bJ\u001d\u0010d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020cH\u0002¢\u0006\u0004\bd\u0010eJ\u001d\u0010g\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u001d\u0010j\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u001d\u0010m\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u001d\u0010p\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\u00020oH\u0002¢\u0006\u0004\bp\u0010qJ-\u0010v\u001a\b\u0012\u0002\b\u0003\u0018\u00010?*\u00020o2\b\u0010s\u001a\u0004\u0018\u00010r2\b\u0010u\u001a\u0004\u0018\u00010tH\u0002¢\u0006\u0004\bv\u0010wJ!\u0010z\u001a\b\u0012\u0002\b\u0003\u0018\u00010?*\u00020o2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0019\u0010|\u001a\b\u0012\u0002\b\u0003\u0018\u00010?*\u00020`H\u0002¢\u0006\u0004\b|\u0010}J&\u0010\u007f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0>*\u00020~2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J>\u0010\u0083\u0001\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?0E*\n\u0012\u0004\u0012\u00020r\u0018\u00010>2\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020t0\u0081\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J!\u0010\u0086\u0001\u001a\u00030\u0085\u0001*\u00020r2\b\u0010u\u001a\u0004\u0018\u00010tH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001JF\u0010\u008f\u0001\u001a\u00030\u008b\u00012\u0006\u0010s\u001a\u00020\b2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0015\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u00030\u008b\u00012\u0006\u0010s\u001a\u00020\b2\b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0015\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0090\u0001JE\u0010\u0096\u0001\u001a\u00030\u008b\u00012\t\b\u0001\u0010\u0092\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u0093\u0001\u001a\u00020\u00062\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J&\u0010\u0099\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0098\u0001\u001a\u0002022\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001b\u0010\u009b\u0001\u001a\u00030\u008b\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J7\u0010£\u0001\u001a\u0005\u0018\u00010\u008d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001J)\u0010¦\u0001\u001a\u00030\u008b\u00012\b\u0010¥\u0001\u001a\u00030\u008d\u00012\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0012\u0010¨\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0005\b¨\u0001\u0010\u0003J\u0012\u0010©\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0005\b©\u0001\u0010\u0003R!\u0010¯\u0001\u001a\u00030ª\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R!\u0010´\u0001\u001a\u00030°\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b±\u0001\u0010¬\u0001\u001a\u0006\b²\u0001\u0010³\u0001R.\u0010º\u0001\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030¶\u00010µ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010¬\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R!\u0010¿\u0001\u001a\u00030»\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0001\u0010¬\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R\u001a\u0010Ã\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0019\u0010Ê\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ú\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "LZ4/m;", "<init>", "()V", "LT2/g$b$b;", "configuration", "", "uid", "", "label", "LN4/Q;", "N0", "(LT2/g$b$b;ILjava/lang/String;)LN4/Q;", "", "bytesSent", "bytesReceived", "u0", "(JJ)Ljava/lang/String;", "valueId", "coloredValueId", "valueColorAttrRes", "", "w0", "(III)Ljava/lang/CharSequence;", "value", "x0", "(Ljava/lang/String;II)Ljava/lang/CharSequence;", "startTime", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;", "s0", "(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "a0", "(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "e0", "d0", "(I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "title", "Y", "(JI)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "c0", "(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "q0", "Ljava/net/InetSocketAddress;", "b0", "(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "Z", "(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "t0", "p0", "LH0/a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;", "n0", "(LH0/a;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;", "X", "(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;", "Lcom/adguard/corelibs/proxy/RequestStatus;", "V", "(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;", "LG/h;", "", "LN4/S;", "H0", "(LG/h;)[LN4/S;", "v0", "(LG/h;)LN4/S;", "LT2/g$b$b$a;", "", "y0", "(LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List;", "LT2/g$b$b$b;", "z0", "(LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$c;", "A0", "(LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$d;", "B0", "(LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$i;", "G0", "(LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$g;", "E0", "(LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$h;", "F0", "(LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$f;", "D0", "(LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List;", "LT2/g$b$b$e;", "C0", "(LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List;", "LG/h$k;", "g0", "(LG/h$k;)Ljava/util/List;", "LG/h$r;", "j0", "(LG/h$r;)Ljava/util/List;", "LG/h$d;", "f0", "(LG/h$d;)Ljava/util/List;", "LG/h$n;", "h0", "(LG/h$n;)Ljava/util/List;", "LG/h$s;", "k0", "(LG/h$s;)Ljava/util/List;", "LG/h$o;", "i0", "(LG/h$o;)Ljava/util/List;", "Lcom/adguard/filter/NativeFilterRule;", "rule", "LT2/c;", "filterRuleAction", "l0", "(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "o0", "(LG/h$o;Landroid/content/Context;)LN4/S;", "W", "(LG/h$k;)LN4/S;", "LG/h$c;", "I0", "(LG/h$c;I)[LN4/S;", "", "actionsByRule", "r0", "([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "m0", "(Lcom/adguard/filter/NativeFilterRule;LT2/c;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "LT2/k;", "ruleType", "Lkotlin/Function1;", "Le7/E;", "payload", "Landroid/view/View;", "sourceView", "R0", "(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V", "P0", "titleId", "messageId", "LH/w;", "strategy", "O0", "(IILH/w;ILandroid/view/View;)V", "originalCertificateInfo", "Q0", "(LH0/a;Landroid/view/View;)V", "M0", "(I)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lm3/e;", "k", "Le7/g;", "w", "()Lm3/e;", "bus", "Lm3/N;", "l", "K0", "()Lm3/N;", "threading", "Lx5/n;", "LE5/b;", "m", "J0", "()Lx5/n;", "iconsCache", "LT2/g;", "n", "L0", "()LT2/g;", "vm", "Landroidx/recyclerview/widget/RecyclerView;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "q", "J", "eventId", "Lb5/a;", "r", "Lb5/a;", "filterRuleSnack", "s", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RequestDetailsFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 iconsCache;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long eventId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public DefaultSnackbarWrapper filterRuleSnack;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$A */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6501A extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24100i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24101j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$A$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m22993b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m22993b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6501A(NativeFilterRule nativeFilterRule, RuleType2 ruleType2) {
            super(1);
            this.f24100i = nativeFilterRule;
            this.f24101j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22992a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24100i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, this.f24101j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m22992a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$B */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LT2/g$b;", "it", "Le7/E;", "a", "(LT2/g$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6502B extends Lambda implements Function1<RequestDetailsViewModel.b, Unit> {
        public C6502B() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22994a(RequestDetailsViewModel.b it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof RequestDetailsViewModel.b.a) {
                FragmentExtensions.m23993b(RequestDetailsFragment.this, false, null, 3, null);
            } else if (it instanceof RequestDetailsViewModel.b.C10983b) {
                RequestDetailsViewModel.b.C10983b c10983b = (RequestDetailsViewModel.b.C10983b) it;
                RequestDetailsFragment.this.m22956N0(c10983b, c10983b.getUid(), c10983b.getLabel());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestDetailsViewModel.b bVar) {
            m22994a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$C */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "messageId", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6503C extends Lambda implements Function1<Integer, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f24104i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6503C(View view) {
            super(1);
            this.f24104i = view;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m22995a(int i10) {
            DefaultSnackbarWrapper defaultSnackbarWrapper = RequestDetailsFragment.this.filterRuleSnack;
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m15549a();
            }
            RequestDetailsFragment.this.filterRuleSnack = ((Snack) new Snack(this.f24104i).m14363s(i10, null)).m14355j();
            DefaultSnackbarWrapper defaultSnackbarWrapper2 = RequestDetailsFragment.this.filterRuleSnack;
            if (defaultSnackbarWrapper2 != null) {
                defaultSnackbarWrapper2.m15552d();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m22995a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$D */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6504D implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24105a;

        public C6504D(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24105a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24105a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24105a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6505E extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequestDetailsViewModel.b.C10983b<?> f24107i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f24108j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f24109k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestDetailsFragment f24110e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RequestDetailsFragment requestDetailsFragment) {
                super(0);
                this.f24110e = requestDetailsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f24110e.progress;
                if (animationView == null) {
                    Intrinsics3.m34284x("progress");
                    animationView = null;
                }
                animationView.m24171e();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$b */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f24111e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22997a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C6527j.class), Reflection.m34216b(C6522e.class)));
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(C6527j.class), Reflection.m34216b(C6528k.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22997a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$c */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Shadows, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f24112e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22998a(Shadows shadows) {
                Intrinsics3.m34267g(shadows, "$this$shadows");
                shadows.m8682d(true);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                m22998a(shadows);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$E$d */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestDetailsFragment f24113e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RequestDetailsViewModel.b.C10983b<?> f24114i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f24115j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f24116k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(RequestDetailsFragment requestDetailsFragment, RequestDetailsViewModel.b.C10983b<?> c10983b, int i10, String str) {
                super(1);
                this.f24113e = requestDetailsFragment;
                this.f24114i = c10983b;
                this.f24115j = i10;
                this.f24116k = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                List listM22951G0;
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.add(this.f24113e.new C6525h());
                RequestDetailsViewModel.b.C10983b<?> c10983b = this.f24114i;
                if (c10983b instanceof RequestDetailsViewModel.b.C10983b.a) {
                    listM22951G0 = this.f24113e.m22990y0((RequestDetailsViewModel.b.C10983b.a) c10983b, this.f24115j, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.C10984b) {
                    listM22951G0 = this.f24113e.m22991z0((RequestDetailsViewModel.b.C10983b.C10984b) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.c) {
                    listM22951G0 = this.f24113e.m22945A0((RequestDetailsViewModel.b.C10983b.c) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.d) {
                    listM22951G0 = this.f24113e.m22946B0((RequestDetailsViewModel.b.C10983b.d) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.e) {
                    listM22951G0 = this.f24113e.m22947C0((RequestDetailsViewModel.b.C10983b.e) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.f) {
                    listM22951G0 = this.f24113e.m22948D0((RequestDetailsViewModel.b.C10983b.f) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.g) {
                    listM22951G0 = this.f24113e.m22949E0((RequestDetailsViewModel.b.C10983b.g) c10983b, this.f24116k);
                } else if (c10983b instanceof RequestDetailsViewModel.b.C10983b.h) {
                    listM22951G0 = this.f24113e.m22950F0((RequestDetailsViewModel.b.C10983b.h) c10983b, this.f24116k);
                } else {
                    listM22951G0 = c10983b instanceof RequestDetailsViewModel.b.C10983b.i ? this.f24113e.m22951G0((RequestDetailsViewModel.b.C10983b.i) c10983b, this.f24116k) : Collections4.m28624m();
                }
                entities.addAll(listM22951G0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6505E(RequestDetailsViewModel.b.C10983b<?> c10983b, int i10, String str) {
            super(1);
            this.f24107i = c10983b;
            this.f24108j = i10;
            this.f24109k = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m22996a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            Animation animation = Animation.f32811a;
            AnimationView animationView = RequestDetailsFragment.this.progress;
            RecyclerView recyclerView = null;
            if (animationView == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            }
            RecyclerView recyclerView2 = RequestDetailsFragment.this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            animation.m29572m(animationView, recyclerView, new a(RequestDetailsFragment.this));
            linearRecycler.m8718q(b.f24111e);
            linearRecycler.m8708N(c.f24112e);
            linearRecycler.m8719r(new d(RequestDetailsFragment.this, this.f24107i, this.f24108j, this.f24109k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22996a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6506F extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f24117e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f24118i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RequestDetailsFragment f24119j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC0712w f24120k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f24121l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestDetailsFragment f24122e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractC0712w f24123i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f24124j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$F$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11529a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RequestDetailsFragment f24125e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AbstractC0712w f24126i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f24127j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11529a(RequestDetailsFragment requestDetailsFragment, AbstractC0712w abstractC0712w, int i10) {
                    super(1);
                    this.f24125e = requestDetailsFragment;
                    this.f24126i = abstractC0712w;
                    this.f24127j = i10;
                }

                /* JADX INFO: renamed from: c */
                public static final void m23002c(RequestDetailsFragment this$0, AbstractC0712w strategy, int i10, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(strategy, "$strategy");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m22955L0().m11452m(strategy, i10);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m23003b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    final RequestDetailsFragment requestDetailsFragment = this.f24125e;
                    final AbstractC0712w abstractC0712w = this.f24126i;
                    final int i10 = this.f24127j;
                    positive.m1757e(new DialogInterface.b() { // from class: l2.q0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RequestDetailsFragment.C6506F.a.C11529a.m23002c(requestDetailsFragment, abstractC0712w, i10, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m23003b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RequestDetailsFragment requestDetailsFragment, AbstractC0712w abstractC0712w, int i10) {
                super(1);
                this.f24122e = requestDetailsFragment;
                this.f24123i = abstractC0712w;
                this.f24124j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m23000a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11529a(this.f24122e, this.f24123i, this.f24124j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m23000a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6506F(int i10, int i11, RequestDetailsFragment requestDetailsFragment, AbstractC0712w abstractC0712w, int i12) {
            super(1);
            this.f24117e = i10;
            this.f24118i = i11;
            this.f24119j = requestDetailsFragment;
            this.f24120k = abstractC0712w;
            this.f24121l = i12;
        }

        /* JADX INFO: renamed from: a */
        public final void m22999a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(this.f24117e);
            defaultDialog.m1281o().m1315g(this.f24118i);
            defaultDialog.m1296A(new a(this.f24119j, this.f24120k, this.f24121l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m22999a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6507G extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24128e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f24129i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RequestDetailsFragment f24130j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RuleType2 f24131k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24132e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f24132e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29716bw;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f24132e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f24133e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24134i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RequestDetailsFragment f24135j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ RuleType2 f24136k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$G$b$a */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<String, Unit> f24137e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f24138i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ RequestDetailsFragment f24139j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ RuleType2 f24140k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super String, Unit> function1, String str, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
                    super(1);
                    this.f24137e = function1;
                    this.f24138i = str;
                    this.f24139j = requestDetailsFragment;
                    this.f24140k = ruleType2;
                }

                /* JADX INFO: renamed from: c */
                public static final void m23008c(Function1 payload, String rule, RequestDetailsFragment this$0, RuleType2 ruleType, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(payload, "$payload");
                    Intrinsics3.m34267g(rule, "$rule");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(ruleType, "$ruleType");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    payload.invoke(rule);
                    dialog.dismiss();
                    this$0.m22955L0().m11464y(ruleType);
                }

                /* JADX INFO: renamed from: b */
                public final void m23009b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    final Function1<String, Unit> function1 = this.f24137e;
                    final String str = this.f24138i;
                    final RequestDetailsFragment requestDetailsFragment = this.f24139j;
                    final RuleType2 ruleType2 = this.f24140k;
                    positive.m1757e(new DialogInterface.b() { // from class: l2.r0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RequestDetailsFragment.C6507G.b.a.m23008c(function1, str, requestDetailsFragment, ruleType2, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m23009b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super String, Unit> function1, String str, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
                super(1);
                this.f24133e = function1;
                this.f24134i = str;
                this.f24135j = requestDetailsFragment;
                this.f24136k = ruleType2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23006a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f24133e, this.f24134i, this.f24135j, this.f24136k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m23006a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6507G(String str, Function1<? super String, Unit> function1, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
            super(1);
            this.f24128e = str;
            this.f24129i = function1;
            this.f24130j = requestDetailsFragment;
            this.f24131k = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23004a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29758cw);
            defaultDialog.m1281o().m1317i(new a(this.f24128e));
            defaultDialog.m1296A(new b(this.f24129i, this.f24128e, this.f24130j, this.f24131k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m23004a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6508H extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f24141e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OriginalCertificateInfo f24142i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f24143e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OriginalCertificateInfo f24144i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, OriginalCertificateInfo originalCertificateInfo) {
                super(1);
                this.f24143e = context;
                this.f24144i = originalCertificateInfo;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23012c(Context context, OriginalCertificateInfo originalCertificateInfo, View view, Dialog dialog) {
                Intrinsics3.m34267g(context, "$context");
                Intrinsics3.m34267g(originalCertificateInfo, "$originalCertificateInfo");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ((TextView) view.findViewById(C7990f.f27793V1)).setText(OriginalCertificateInfoExtensions.m28747d(context, originalCertificateInfo));
            }

            /* JADX INFO: renamed from: b */
            public final void m23013b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Context context = this.f24143e;
                final OriginalCertificateInfo originalCertificateInfo = this.f24144i;
                customView.m1806a(new ViewConfiguration() { // from class: l2.s0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RequestDetailsFragment.C6508H.a.m23012c(context, originalCertificateInfo, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m23013b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$b */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f24145e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$H$b$a */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f24146e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m23016c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m23017b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30627x5);
                    positive.m1757e(new DialogInterface.b() { // from class: l2.t0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RequestDetailsFragment.C6508H.b.a.m23016c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m23017b(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m23014a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f24146e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m23014a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6508H(Context context, OriginalCertificateInfo originalCertificateInfo) {
            super(1);
            this.f24141e = context;
            this.f24142i = originalCertificateInfo;
        }

        /* JADX INFO: renamed from: a */
        public final void m23010a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28704Dx);
            defaultDialog.m1298C(C7991g.f28180H, new a(this.f24141e, this.f24142i));
            defaultDialog.m1296A(b.f24145e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m23010a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6509I extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24147e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f24148i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RequestDetailsFragment f24149j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RuleType2 f24150k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24151e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f24151e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29801dw;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f24151e}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I$b */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f24152e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24153i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RequestDetailsFragment f24154j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ RuleType2 f24155k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$I$b$a */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<String, Unit> f24156e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f24157i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ RequestDetailsFragment f24158j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ RuleType2 f24159k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function1<? super String, Unit> function1, String str, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
                    super(1);
                    this.f24156e = function1;
                    this.f24157i = str;
                    this.f24158j = requestDetailsFragment;
                    this.f24159k = ruleType2;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m23022c(Function1 payload, String rule, RequestDetailsFragment this$0, RuleType2 ruleType, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(payload, "$payload");
                    Intrinsics3.m34267g(rule, "$rule");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(ruleType, "$ruleType");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    payload.invoke(rule);
                    dialog.dismiss();
                    this$0.m22955L0().m11463x(ruleType);
                }

                /* JADX INFO: renamed from: b */
                public final void m23023b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    final Function1<String, Unit> function1 = this.f24156e;
                    final String str = this.f24157i;
                    final RequestDetailsFragment requestDetailsFragment = this.f24158j;
                    final RuleType2 ruleType2 = this.f24159k;
                    positive.m1757e(new DialogInterface.b() { // from class: l2.u0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RequestDetailsFragment.C6509I.b.a.m23022c(function1, str, requestDetailsFragment, ruleType2, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m23023b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super String, Unit> function1, String str, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
                super(1);
                this.f24152e = function1;
                this.f24153i = str;
                this.f24154j = requestDetailsFragment;
                this.f24155k = ruleType2;
            }

            /* JADX INFO: renamed from: a */
            public final void m23020a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f24152e, this.f24153i, this.f24154j, this.f24155k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m23020a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6509I(String str, Function1<? super String, Unit> function1, RequestDetailsFragment requestDetailsFragment, RuleType2 ruleType2) {
            super(1);
            this.f24147e = str;
            this.f24148i = function1;
            this.f24149j = requestDetailsFragment;
            this.f24150k = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23018a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29844ew);
            defaultDialog.m1281o().m1317i(new a(this.f24147e));
            defaultDialog.m1296A(new b(this.f24148i, this.f24147e, this.f24149j, this.f24150k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m23018a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$J */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6510J extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24160e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6510J(String str) {
            super(0);
            this.f24160e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f24160e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$K */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6511K extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24161e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6511K(String str) {
            super(0);
            this.f24161e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f24161e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$L */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6512L extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6512L(String str) {
            super(0);
            this.f24162e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f24162e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$M */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6513M extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6513M(String str) {
            super(0);
            this.f24163e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f24163e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$N */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6514N extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f24164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6514N(Fragment fragment) {
            super(0);
            this.f24164e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f24164e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$O */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6515O extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6515O(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f24165e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f24165e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$P */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6516P extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24166e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6516P(Lazy5 lazy5) {
            super(0);
            this.f24166e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24166e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$Q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6517Q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24167e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24168i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6517Q(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24167e = interfaceC10177a;
            this.f24168i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24167e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24168i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "LT2/c;", "filterRuleAction", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6518a extends AbstractC1350S<C6518a> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ RequestDetailsFragment f24169g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterRuleAction f24170e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RequestDetailsFragment f24171i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11530a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RequestDetailsFragment f24172e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRuleAction f24173i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RequestDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11531a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11531a f24174e = new C11531a();

                    public C11531a() {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11530a(RequestDetailsFragment requestDetailsFragment, FilterRuleAction filterRuleAction) {
                    super(0);
                    this.f24172e = requestDetailsFragment;
                    this.f24173i = filterRuleAction;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    NavigationFragment.m14040p(this.f24172e, C7990f.f28123z, null, 2, null);
                    if (((AddFilterRuleFragmentSetUpEvent) ChannelExtensions.m35016a(this.f24172e.m22941w(), this.f24172e.m22929K0().getBackground(), 1000L, new KClass[]{Reflection.m34216b(AddFilterRuleFragmentSetUpEvent.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : C11531a.f24174e)) != null) {
                        this.f24172e.m22941w().mo35001a(Reflection.m34216b(FilterRuleActionSentEvent.class), new FilterRuleActionSentEvent(this.f24173i));
                    }
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$a$a$b */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f24175a;

                static {
                    int[] iArr = new int[RuleType2.values().length];
                    try {
                        iArr[RuleType2.Whitelist.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[RuleType2.Block.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f24175a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterRuleAction filterRuleAction, RequestDetailsFragment requestDetailsFragment) {
                super(3);
                this.f24170e = filterRuleAction;
                this.f24171i = requestDetailsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23025c(RequestDetailsFragment this$0, FilterRuleAction filterRuleAction, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(filterRuleAction, "$filterRuleAction");
                this$0.m22929K0().getBackground().mo34931d(new C11530a(this$0, filterRuleAction));
            }

            /* JADX INFO: renamed from: b */
            public final void m23026b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                int i10;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Button button = (Button) aVar.m8778b(C7990f.f27671K0);
                if (button != null) {
                    final FilterRuleAction filterRuleAction = this.f24170e;
                    final RequestDetailsFragment requestDetailsFragment = this.f24171i;
                    int i11 = b.f24175a[filterRuleAction.getRuleType().ordinal()];
                    if (i11 == 1) {
                        i10 = C7996l.f28745Ev;
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i10 = C7996l.f28788Fv;
                    }
                    button.setText(i10);
                    button.setOnClickListener(new View.OnClickListener() { // from class: l2.d0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RequestDetailsFragment.C6518a.a.m23025c(requestDetailsFragment, filterRuleAction, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23026b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6518a(RequestDetailsFragment requestDetailsFragment, FilterRuleAction filterRuleAction) {
            super(filterRuleAction.getRuleType() == RuleType2.Whitelist ? C7991g.f28320d4 : C7991g.f28327e4, new a(filterRuleAction, requestDetailsFragment), null, null, null, false, 60, null);
            Intrinsics3.m34267g(filterRuleAction, "filterRuleAction");
            this.f24169g = requestDetailsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "filteringRuleEntityConfiguration", "", "ruleText", "filterName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V", "g", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "h", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6522e extends AbstractC1350S<C6522e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final InterfaceC6523f filteringRuleEntityConfiguration;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String ruleText;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String filterName;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RequestDetailsFragment f24189j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "g", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC6523f f24190e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RequestDetailsFragment f24191i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24192j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f24193k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11532a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RequestDetailsFragment f24194e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FilterRuleAction f24195i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RequestDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11533a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ RequestDetailsFragment f24196e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FilterRuleAction f24197i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$e$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11534a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11534a f24198e = new C11534a();

                        public C11534a() {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11533a(RequestDetailsFragment requestDetailsFragment, FilterRuleAction filterRuleAction) {
                        super(0);
                        this.f24196e = requestDetailsFragment;
                        this.f24197i = filterRuleAction;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        NavigationFragment.m14040p(this.f24196e, C7990f.f28123z, null, 2, null);
                        if (((AddFilterRuleFragmentSetUpEvent) ChannelExtensions.m35016a(this.f24196e.m22941w(), this.f24196e.m22929K0().getBackground(), 1000L, new KClass[]{Reflection.m34216b(AddFilterRuleFragmentSetUpEvent.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : C11534a.f24198e)) != null) {
                            this.f24196e.m22941w().mo35001a(Reflection.m34216b(FilterRuleActionSentEvent.class), new FilterRuleActionSentEvent(this.f24197i));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11532a(RequestDetailsFragment requestDetailsFragment, FilterRuleAction filterRuleAction) {
                    super(0);
                    this.f24194e = requestDetailsFragment;
                    this.f24195i = filterRuleAction;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f24194e.m22929K0().getBackground().mo34931d(new C11533a(this.f24194e, this.f24195i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC6523f interfaceC6523f, RequestDetailsFragment requestDetailsFragment, String str, String str2) {
                super(3);
                this.f24190e = interfaceC6523f;
                this.f24191i = requestDetailsFragment;
                this.f24192j = str;
                this.f24193k = str2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: h */
            public static final void m23037h(String ruleText, View view) {
                Intrinsics3.m34267g(ruleText, "$ruleText");
                Clipboard clipboard = Clipboard.f32337a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Intrinsics3.m34264d(view);
                Clipboard.m28999b(clipboard, context, view, ruleText, 0, 8, null);
            }

            /* JADX INFO: renamed from: i */
            public static final void m23038i(InterfaceC6523f filteringRuleEntityConfiguration, View view) {
                Intrinsics3.m34267g(filteringRuleEntityConfiguration, "$filteringRuleEntityConfiguration");
                Function1<View, Unit> function1M23046b = ((InterfaceC6523f.g) filteringRuleEntityConfiguration).m23046b();
                Intrinsics3.m34264d(view);
                function1M23046b.invoke(view);
            }

            /* JADX INFO: renamed from: j */
            public static final void m23039j(InterfaceC6523f filteringRuleEntityConfiguration, View view) {
                Intrinsics3.m34267g(filteringRuleEntityConfiguration, "$filteringRuleEntityConfiguration");
                Function1<View, Unit> function1M23045a = ((InterfaceC6523f.g) filteringRuleEntityConfiguration).m23045a();
                Intrinsics3.m34264d(view);
                function1M23045a.invoke(view);
            }

            /* JADX INFO: renamed from: l */
            public static final void m23040l(InterfaceC6523f filteringRuleEntityConfiguration, View view) {
                Intrinsics3.m34267g(filteringRuleEntityConfiguration, "$filteringRuleEntityConfiguration");
                Function1<View, Unit> function1M23045a = ((InterfaceC6523f.g) filteringRuleEntityConfiguration).m23045a();
                Intrinsics3.m34264d(view);
                function1M23045a.invoke(view);
            }

            /* JADX INFO: renamed from: m */
            public static final void m23041m(InterfaceC10177a clickListener, View view) {
                Intrinsics3.m34267g(clickListener, "$clickListener");
                clickListener.invoke();
            }

            /* JADX INFO: renamed from: o */
            public static final void m23042o(InterfaceC10177a clickListener, View view) {
                Intrinsics3.m34267g(clickListener, "$clickListener");
                clickListener.invoke();
            }

            /* JADX INFO: renamed from: g */
            public final void m23043g(UniversalViewHolder.a bindViewHolder, View view, RecyclerAdapter.b bVar) {
                CharSequence charSequenceM22989x0;
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ConstructITI constructITI = (ConstructITI) bindViewHolder.m8778b(C7990f.f27718O3);
                Button button = (Button) bindViewHolder.m8778b(C7990f.f27617F1);
                Button button2 = (Button) bindViewHolder.m8778b(C7990f.f27595D1);
                Button button3 = (Button) bindViewHolder.m8778b(C7990f.f27606E1);
                InterfaceC6523f interfaceC6523f = this.f24190e;
                if ((interfaceC6523f instanceof InterfaceC6523f.b) || (interfaceC6523f instanceof InterfaceC6523f.c)) {
                    charSequenceM22989x0 = this.f24191i.m22989x0(this.f24192j, C7996l.f29168Ow, C7986b.f27273G);
                } else if (interfaceC6523f instanceof InterfaceC6523f.a) {
                    charSequenceM22989x0 = this.f24191i.m22989x0(this.f24192j, C7996l.f29126Nw, C7986b.f27275I);
                } else if (interfaceC6523f instanceof InterfaceC6523f.e) {
                    charSequenceM22989x0 = this.f24191i.m22989x0(this.f24192j, C7996l.f29210Pw, C7986b.f27271E);
                } else {
                    if (!(interfaceC6523f instanceof InterfaceC6523f.f)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    charSequenceM22989x0 = FragmentExtensions.m23996e(this.f24191i, C7996l.f29252Qw, new Object[]{this.f24192j}, null, 4, null);
                }
                if (constructITI != null) {
                    constructITI.m24298s(charSequenceM22989x0, this.f24193k);
                }
                if (constructITI != null) {
                    EndImage.a.m37252a(constructITI, C7989e.f27395R0, false, 2, null);
                }
                if (constructITI != null) {
                    final String str = this.f24193k;
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: l2.f0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RequestDetailsFragment.C6522e.a.m23037h(str, view2);
                        }
                    });
                }
                InterfaceC6523f interfaceC6523f2 = this.f24190e;
                if (interfaceC6523f2 instanceof InterfaceC6523f.g) {
                    if (button3 != null) {
                        button3.setVisibility(0);
                    }
                    if (button3 != null) {
                        button3.setText(C7996l.f29379Tx);
                    }
                    if (button3 != null) {
                        final InterfaceC6523f interfaceC6523f3 = this.f24190e;
                        button3.setOnClickListener(new View.OnClickListener() { // from class: l2.g0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                RequestDetailsFragment.C6522e.a.m23038i(interfaceC6523f3, view2);
                            }
                        });
                    }
                    InterfaceC6523f.g gVar = (InterfaceC6523f.g) this.f24190e;
                    if ((gVar instanceof InterfaceC6523f.g.b) || (gVar instanceof InterfaceC6523f.g.c) || (gVar instanceof InterfaceC6523f.g.d)) {
                        if (button != null) {
                            button.setVisibility(0);
                        }
                        if (button != null) {
                            button.setText(C7996l.f29887fw);
                        }
                        if (button != null) {
                            final InterfaceC6523f interfaceC6523f4 = this.f24190e;
                            button.setOnClickListener(new View.OnClickListener() { // from class: l2.h0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    RequestDetailsFragment.C6522e.a.m23039j(interfaceC6523f4, view2);
                                }
                            });
                        }
                        if (button2 != null) {
                            button2.setVisibility(8);
                        }
                        if (button2 != null) {
                            button2.setText(C7996l.f29887fw);
                        }
                        if (button2 != null) {
                            button2.setOnClickListener(null);
                            return;
                        }
                        return;
                    }
                    if (gVar instanceof InterfaceC6523f.g.a) {
                        if (button2 != null) {
                            button2.setVisibility(0);
                        }
                        if (button2 != null) {
                            button2.setText(C7996l.f29887fw);
                        }
                        if (button2 != null) {
                            final InterfaceC6523f interfaceC6523f5 = this.f24190e;
                            button2.setOnClickListener(new View.OnClickListener() { // from class: l2.i0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    RequestDetailsFragment.C6522e.a.m23040l(interfaceC6523f5, view2);
                                }
                            });
                        }
                        if (button != null) {
                            button.setVisibility(8);
                        }
                        if (button != null) {
                            button.setText(C7996l.f29887fw);
                        }
                        if (button != null) {
                            button.setOnClickListener(null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (interfaceC6523f2 instanceof InterfaceC6523f.d) {
                    if (button3 != null) {
                        button3.setVisibility(8);
                    }
                    if (button3 != null) {
                        button3.setOnClickListener(null);
                    }
                    FilterRuleAction filterRuleAction = ((InterfaceC6523f.d) this.f24190e).getFilterRuleAction();
                    if (filterRuleAction == null) {
                        if (button != null) {
                            button.setVisibility(8);
                        }
                        if (button != null) {
                            button.setOnClickListener(null);
                        }
                        if (button2 != null) {
                            button2.setVisibility(8);
                        }
                        if (button2 != null) {
                            button2.setOnClickListener(null);
                            return;
                        }
                        return;
                    }
                    final C11532a c11532a = new C11532a(this.f24191i, filterRuleAction);
                    InterfaceC6523f.d dVar = (InterfaceC6523f.d) this.f24190e;
                    if (dVar instanceof InterfaceC6523f.d.a) {
                        if (button != null) {
                            button.setVisibility(8);
                        }
                        if (button != null) {
                            button.setOnClickListener(null);
                        }
                        if (button2 != null) {
                            button2.setVisibility(0);
                        }
                        if (button2 != null) {
                            button2.setText(C7996l.f28788Fv);
                        }
                        if (button2 != null) {
                            button2.setOnClickListener(new View.OnClickListener() { // from class: l2.j0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    RequestDetailsFragment.C6522e.a.m23041m(c11532a, view2);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    if ((dVar instanceof InterfaceC6523f.d.b) || (dVar instanceof InterfaceC6523f.d.c) || (dVar instanceof InterfaceC6523f.d.C11535d) || (dVar instanceof InterfaceC6523f.d.e)) {
                        if (button2 != null) {
                            button2.setVisibility(8);
                        }
                        if (button2 != null) {
                            button2.setOnClickListener(null);
                        }
                        if (button != null) {
                            button.setVisibility(0);
                        }
                        if (button != null) {
                            button.setText(C7996l.f28745Ev);
                        }
                        if (button != null) {
                            button.setOnClickListener(new View.OnClickListener() { // from class: l2.k0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    RequestDetailsFragment.C6522e.a.m23042o(c11532a, view2);
                                }
                            });
                        }
                    }
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23043g(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6522e(RequestDetailsFragment requestDetailsFragment, InterfaceC6523f filteringRuleEntityConfiguration, String ruleText, String filterName) {
            super(C7991g.f28348h4, new a(filteringRuleEntityConfiguration, requestDetailsFragment, filterName, ruleText), null, null, null, false, 60, null);
            Intrinsics3.m34267g(filteringRuleEntityConfiguration, "filteringRuleEntityConfiguration");
            Intrinsics3.m34267g(ruleText, "ruleText");
            Intrinsics3.m34267g(filterName, "filterName");
            this.f24189j = requestDetailsFragment;
            this.filteringRuleEntityConfiguration = filteringRuleEntityConfiguration;
            this.ruleText = ruleText;
            this.filterName = filterName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$e;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6523f {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface a extends InterfaceC6523f {
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$b */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface b extends InterfaceC6523f {
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$c */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0001\u0002¨\u0006\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface c extends InterfaceC6523f {
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\t\n\u000b\fB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "a", "LT2/c;", "()LT2/c;", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class d implements InterfaceC6523f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final FilterRuleAction filterRuleAction;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$a */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$a;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends d implements a {
                public a(FilterRuleAction filterRuleAction) {
                    super(filterRuleAction, null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$b */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$b;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends d implements b {
                public b(FilterRuleAction filterRuleAction) {
                    super(filterRuleAction, null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$c */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$c;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends d implements c {
                public c(FilterRuleAction filterRuleAction) {
                    super(filterRuleAction, null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$d, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$e;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11535d extends d implements e {
                public C11535d(FilterRuleAction filterRuleAction) {
                    super(filterRuleAction, null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$d$e */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$f;", "LT2/c;", "filterRuleAction", "<init>", "(LT2/c;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class e extends d implements f {
                public e(FilterRuleAction filterRuleAction) {
                    super(filterRuleAction, null);
                }
            }

            public /* synthetic */ d(FilterRuleAction filterRuleAction, DefaultConstructorMarker defaultConstructorMarker) {
                this(filterRuleAction);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final FilterRuleAction getFilterRuleAction() {
                return this.filterRuleAction;
            }

            public d(FilterRuleAction filterRuleAction) {
                this.filterRuleAction = filterRuleAction;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$e */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$e;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface e extends InterfaceC6523f {
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$f */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public interface f extends InterfaceC6523f {
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\t\u000b\r\u000eB1\b\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f\u0082\u0001\u0004\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "removeRulePayload", "disableRulePayload", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class g implements InterfaceC6523f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Function1<View, Unit> removeRulePayload;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final Function1<View, Unit> disableRulePayload;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$a */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$a;", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "removeRulePayload", "disableRulePayload", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends g implements a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Function1<? super View, Unit> removeRulePayload, Function1<? super View, Unit> disableRulePayload) {
                    super(removeRulePayload, disableRulePayload, null);
                    Intrinsics3.m34267g(removeRulePayload, "removeRulePayload");
                    Intrinsics3.m34267g(disableRulePayload, "disableRulePayload");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$b */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$b;", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "removeRulePayload", "disableRulePayload", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends g implements b {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Function1<? super View, Unit> removeRulePayload, Function1<? super View, Unit> disableRulePayload) {
                    super(removeRulePayload, disableRulePayload, null);
                    Intrinsics3.m34267g(removeRulePayload, "removeRulePayload");
                    Intrinsics3.m34267g(disableRulePayload, "disableRulePayload");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$c */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$e;", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "removeRulePayload", "disableRulePayload", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends g implements e {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Function1<? super View, Unit> removeRulePayload, Function1<? super View, Unit> disableRulePayload) {
                    super(removeRulePayload, disableRulePayload, null);
                    Intrinsics3.m34267g(removeRulePayload, "removeRulePayload");
                    Intrinsics3.m34267g(disableRulePayload, "disableRulePayload");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$f$g$d */
            /* JADX INFO: compiled from: RequestDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$d;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$f;", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "removeRulePayload", "disableRulePayload", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class d extends g implements f {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(Function1<? super View, Unit> removeRulePayload, Function1<? super View, Unit> disableRulePayload) {
                    super(removeRulePayload, disableRulePayload, null);
                    Intrinsics3.m34267g(removeRulePayload, "removeRulePayload");
                    Intrinsics3.m34267g(disableRulePayload, "disableRulePayload");
                }
            }

            public /* synthetic */ g(Function1 function1, Function1 function2, DefaultConstructorMarker defaultConstructorMarker) {
                this(function1, function2);
            }

            /* JADX INFO: renamed from: a */
            public final Function1<View, Unit> m23045a() {
                return this.disableRulePayload;
            }

            /* JADX INFO: renamed from: b */
            public final Function1<View, Unit> m23046b() {
                return this.removeRulePayload;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public g(Function1<? super View, Unit> function1, Function1<? super View, Unit> function2) {
                this.removeRulePayload = function1;
                this.disableRulePayload = function2;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", "messageId", "uid", "", "globalRule", "LH/w;", "firewallBlockingStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V", "g", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "Z", "j", "LH/w;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6524g extends AbstractC1350S<C6524g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int messageId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean globalRule;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final AbstractC0712w firewallBlockingStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RequestDetailsFragment f24206k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f24207e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f24208i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RequestDetailsFragment f24209j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AbstractC0712w f24210k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f24211l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, boolean z9, RequestDetailsFragment requestDetailsFragment, AbstractC0712w abstractC0712w, int i11) {
                super(3);
                this.f24207e = i10;
                this.f24208i = z9;
                this.f24209j = requestDetailsFragment;
                this.f24210k = abstractC0712w;
                this.f24211l = i11;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23048c(RequestDetailsFragment this$0, boolean z9, AbstractC0712w firewallBlockingStrategy, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(firewallBlockingStrategy, "$firewallBlockingStrategy");
                int i11 = z9 ? C7996l.f30016ix : C7996l.f29888fx;
                int i12 = z9 ? C7996l.f29974hx : C7996l.f29845ex;
                Intrinsics3.m34264d(view);
                this$0.m22957O0(i11, i12, firewallBlockingStrategy, i10, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23049b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ConstructITI constructITI = (ConstructITI) aVar.m8778b(C7990f.f28044r8);
                if (constructITI != null) {
                    int i10 = this.f24207e;
                    Context context = constructITI.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27273G), false);
                    Context context2 = constructITI.getContext();
                    Intrinsics3.m34266f(context2, "getContext(...)");
                    constructITI.setMiddleTitle(StringExtensions4.m40387a(context2, C7996l.f30059jx, strM40367c));
                    constructITI.setMiddleSummary(i10);
                }
                Button button = (Button) aVar.m8778b(C7990f.f27584C1);
                if (button != null) {
                    final boolean z9 = this.f24208i;
                    final RequestDetailsFragment requestDetailsFragment = this.f24209j;
                    final AbstractC0712w abstractC0712w = this.f24210k;
                    final int i11 = this.f24211l;
                    button.setText(z9 ? C7996l.f29931gx : C7996l.f29802dx);
                    button.setOnClickListener(new View.OnClickListener() { // from class: l2.l0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RequestDetailsFragment.C6524g.a.m23048c(requestDetailsFragment, z9, abstractC0712w, i11, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23049b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6524g(@StringRes RequestDetailsFragment requestDetailsFragment, int i10, int i11, boolean z9, AbstractC0712w firewallBlockingStrategy) {
            super(C7991g.f28355i4, new a(i10, z9, requestDetailsFragment, firewallBlockingStrategy, i11), null, null, null, false, 60, null);
            Intrinsics3.m34267g(firewallBlockingStrategy, "firewallBlockingStrategy");
            this.f24206k = requestDetailsFragment;
            this.messageId = i10;
            this.uid = i11;
            this.globalRule = z9;
            this.firewallBlockingStrategy = firewallBlockingStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$h */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$h;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6525h extends AbstractC1350S<C6525h> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$h$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RequestDetailsFragment f24213e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RequestDetailsFragment requestDetailsFragment) {
                super(3);
                this.f24213e = requestDetailsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23051c(RequestDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23052b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final RequestDetailsFragment requestDetailsFragment = this.f24213e;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: l2.m0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RequestDetailsFragment.C6525h.a.m23051c(requestDetailsFragment, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23052b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6525h() {
            super(C7991g.f28362j4, new a(RequestDetailsFragment.this), null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V", "g", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6527j extends AbstractC1350S<C6527j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$j$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f24226e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f24226e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m23056a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f24226e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23056a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6527j(int i10) {
            super(C7991g.f28369k4, new a(i10), null, null, null, false, 60, null);
            this.titleId = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$k */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$k;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V", "g", "I", "getTitleId", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6528k extends AbstractC1350S<C6528k> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$k$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f24229e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f24229e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m23057a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f24229e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m23057a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6528k(int i10) {
            super(C7991g.f28376l4, new a(i10), null, null, null, false, 60, null);
            this.titleId = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;", "LN4/C;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "Landroid/graphics/drawable/Drawable;", "appIcon", "", "appName", "", "timestamp", "", "uid", "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILjava/lang/String;)V", "g", "Landroid/graphics/drawable/Drawable;", "getAppIcon", "()Landroid/graphics/drawable/Drawable;", "h", "Ljava/lang/String;", "getAppName", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "J", "getTimestamp", "()J", "j", "getPackageName", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6529l extends C1335C<C6529l> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Drawable appIcon;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String appName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final long timestamp;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RequestDetailsFragment f24234k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$l$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITT, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Drawable f24235e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24236i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ long f24237j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f24238k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ RequestDetailsFragment f24239l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f24240m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable, String str, long j10, int i10, RequestDetailsFragment requestDetailsFragment, String str2) {
                super(3);
                this.f24235e = drawable;
                this.f24236i = str;
                this.f24237j = j10;
                this.f24238k = i10;
                this.f24239l = requestDetailsFragment;
                this.f24240m = str2;
            }

            /* JADX INFO: renamed from: d */
            public static final void m23060d(int i10, RequestDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                if (i10 == -1) {
                    return;
                }
                this$0.m22932M0(i10);
            }

            /* JADX INFO: renamed from: e */
            public static final boolean m23061e(String packageName, View view) {
                Intrinsics3.m34267g(packageName, "$packageName");
                Clipboard clipboard = Clipboard.f32337a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Intrinsics3.m34264d(view);
                Clipboard.m28999b(clipboard, context, view, packageName, 0, 8, null);
                return true;
            }

            /* JADX INFO: renamed from: c */
            public final void m23062c(UniversalViewHolder.a aVar, ConstructITT view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37261b(view, this.f24235e, false, 2, null);
                view.setMiddleTitle(this.f24236i);
                view.setEndTitle(new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date(this.f24237j)));
                final int i10 = this.f24238k;
                final RequestDetailsFragment requestDetailsFragment = this.f24239l;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.o0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RequestDetailsFragment.C6529l.a.m23060d(i10, requestDetailsFragment, view2);
                    }
                });
                final String str = this.f24240m;
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: l2.p0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return RequestDetailsFragment.C6529l.a.m23061e(str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITT constructITT, RecyclerAdapter.b bVar) {
                m23062c(aVar, constructITT, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6529l(RequestDetailsFragment requestDetailsFragment, Drawable drawable, String appName, long j10, int i10, String packageName) {
            super(C7991g.f28341g4, new a(drawable, appName, j10, i10, requestDetailsFragment, packageName), null, null, null, false, 60, null);
            Intrinsics3.m34267g(appName, "appName");
            Intrinsics3.m34267g(packageName, "packageName");
            this.f24234k = requestDetailsFragment;
            this.appIcon = drawable;
            this.appName = appName;
            this.timestamp = j10;
            this.packageName = packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$m */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6530m {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24241a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f24242b;

        static {
            int[] iArr = new int[RequestStatus.values().length];
            try {
                iArr[RequestStatus.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestStatus.MODIFIED_META.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestStatus.MODIFIED_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RequestStatus.ALLOWED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RequestStatus.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RequestStatus.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f24241a = iArr;
            int[] iArr2 = new int[RuleType2.values().length];
            try {
                iArr2[RuleType2.Whitelist.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[RuleType2.Block.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f24242b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6531n extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24244i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24245j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$n$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableDnsUserRule", "disableDnsUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23064b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11451l(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23064b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6531n(String str, RuleType2 ruleType2) {
            super(1);
            this.f24244i = str;
            this.f24245j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23063a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment.this.m22958P0(this.f24244i, this.f24245j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23063a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$o */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6532o extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24247i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24248j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$o$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeDnsUserRule", "removeDnsUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23066b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11444B(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23066b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6532o(String str, RuleType2 ruleType2) {
            super(1);
            this.f24247i = str;
            this.f24248j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23065a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment.this.m22960R0(this.f24247i, this.f24248j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23065a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$p */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6533p extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.BlockedByNetworkRuleRequest f24250i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$p$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23068b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23068b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6533p(FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest) {
            super(1);
            this.f24250i = blockedByNetworkRuleRequest;
        }

        /* JADX INFO: renamed from: a */
        public final void m23067a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24250i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23067a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$q */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6534q extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.BlockedByNetworkRuleRequest f24252i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$q$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23070b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23070b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6534q(FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest) {
            super(1);
            this.f24252i = blockedByNetworkRuleRequest;
        }

        /* JADX INFO: renamed from: a */
        public final void m23069a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24252i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23069a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$r */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6535r extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24254i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$r$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23072b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23072b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6535r(NativeFilterRule nativeFilterRule) {
            super(1);
            this.f24254i = nativeFilterRule;
        }

        /* JADX INFO: renamed from: a */
        public final void m23071a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24254i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23071a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6536s extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24256i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$s$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23074b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23074b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6536s(NativeFilterRule nativeFilterRule) {
            super(1);
            this.f24256i = nativeFilterRule;
        }

        /* JADX INFO: renamed from: a */
        public final void m23073a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24256i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23073a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$t */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6537t extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.WhitelistedByNetworkRuleRequest f24258i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$t$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23076b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23076b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6537t(FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest) {
            super(1);
            this.f24258i = whitelistedByNetworkRuleRequest;
        }

        /* JADX INFO: renamed from: a */
        public final void m23075a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24258i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, RuleType2.Whitelist, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23075a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$u */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6538u extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.WhitelistedByNetworkRuleRequest f24260i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$u$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23078b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23078b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6538u(FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest) {
            super(1);
            this.f24260i = whitelistedByNetworkRuleRequest;
        }

        /* JADX INFO: renamed from: a */
        public final void m23077a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24260i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, RuleType2.Whitelist, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23077a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6539v extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.RemovedHtmlElement f24262i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$v$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23080b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23080b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6539v(FilteringLogEvents.RemovedHtmlElement removedHtmlElement) {
            super(1);
            this.f24262i = removedHtmlElement;
        }

        /* JADX INFO: renamed from: a */
        public final void m23079a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24262i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23079a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$w */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6540w extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogEvents.RemovedHtmlElement f24264i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$w$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23082b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23082b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6540w(FilteringLogEvents.RemovedHtmlElement removedHtmlElement) {
            super(1);
            this.f24264i = removedHtmlElement;
        }

        /* JADX INFO: renamed from: a */
        public final void m23081a(View it) {
            Intrinsics3.m34267g(it, "it");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24264i.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, RuleType2.Block, new a(RequestDetailsFragment.this.m22955L0()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23081a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$x */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6541x extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24266i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24267j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$x$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23084b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23084b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6541x(NativeFilterRule nativeFilterRule, RuleType2 ruleType2) {
            super(1);
            this.f24266i = nativeFilterRule;
            this.f24267j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23083a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24266i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, this.f24267j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23083a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6542y extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24269i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24270j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$y$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "removeUserRule", "removeUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23086b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11445C(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23086b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6542y(NativeFilterRule nativeFilterRule, RuleType2 ruleType2) {
            super(1);
            this.f24269i = nativeFilterRule;
            this.f24270j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23085a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24269i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22960R0(ruleText, this.f24270j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23085a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$z */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6543z extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NativeFilterRule f24272i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RuleType2 f24273j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$z$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
            public a(Object obj) {
                super(1, obj, RequestDetailsViewModel.class, "disableUserRule", "disableUserRule(Ljava/lang/String;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m23088b(String p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((RequestDetailsViewModel) this.receiver).m11453n(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                m23088b(str);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6543z(NativeFilterRule nativeFilterRule, RuleType2 ruleType2) {
            super(1);
            this.f24272i = nativeFilterRule;
            this.f24273j = ruleType2;
        }

        /* JADX INFO: renamed from: a */
        public final void m23087a(View view) {
            Intrinsics3.m34267g(view, "view");
            RequestDetailsFragment requestDetailsFragment = RequestDetailsFragment.this;
            String ruleText = this.f24272i.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            requestDetailsFragment.m22958P0(ruleText, this.f24273j, new a(RequestDetailsFragment.this.m22955L0()), view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m23087a(view);
            return Unit.f31232a;
        }
    }

    public RequestDetailsFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6510J(null));
        this.threading = LazyJVM.m27662b(new C6511K(null));
        this.iconsCache = LazyJVM.m27662b(new C6512L(null));
        C6513M c6513m = new C6513M(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6515O(new C6514N(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(RequestDetailsViewModel.class), new C6516P(lazy5M27661a), new C6517Q(null, lazy5M27661a), c6513m);
        this.eventId = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final Threading m22929K0() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public final void m22932M0(int uid) {
        int i10 = C7990f.f27560A;
        Bundle bundle = new Bundle();
        bundle.putInt("uid", uid);
        BundleExtensions.m39803i(bundle, EventRefererPage.StatisticsScreen);
        Unit unit = Unit.f31232a;
        m14045o(i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final Bus m22941w() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: A0 */
    public final List<AbstractC1350S<?>> m22945A0(RequestDetailsViewModel.b.C10983b.c cVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(9);
        spreadBuilder.m34225a(m22984s0(cVar.m11466a().getPackageName(), cVar.m11466a().getCreationTime(), str, cVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, C7996l.f29589Yx, C7996l.f29675ay, C7986b.f27273G));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30617ww));
        spreadBuilder.m34225a(m22968c0(cVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(cVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(cVar.m11466a().getDestinationAddress()));
        spreadBuilder.m34225a(m22966a0(cVar.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(cVar.m11466a().getElapsedTime()));
        spreadBuilder.m34226b(m22952H0(cVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: B0 */
    public final List<AbstractC1350S<?>> m22946B0(RequestDetailsViewModel.b.C10983b.d dVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(10);
        spreadBuilder.m34225a(m22984s0(dVar.m11466a().getPackageName(), dVar.m11466a().getCreationTime(), str, dVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, C7996l.f29631Zx));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30617ww));
        spreadBuilder.m34225a(m22968c0(dVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(dVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(dVar.m11466a().getDestinationAddress()));
        spreadBuilder.m34225a(m22966a0(dVar.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(dVar.m11466a().getElapsedTime()));
        spreadBuilder.m34225a(m22985t0(m22986u0(dVar.m11466a().getSent(), dVar.m11466a().getReceived())));
        spreadBuilder.m34226b(m22952H0(dVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: C0 */
    public final List<AbstractC1350S<?>> m22947C0(RequestDetailsViewModel.b.C10983b.e eVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(13);
        spreadBuilder.m34225a(m22984s0(eVar.m11466a().getRequest().getPackageName(), eVar.m11466a().getRequest().getStartTime(), str, eVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, m22961V(eVar.m11466a().mo3360a())));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, FragmentExtensions.m23996e(this, C7996l.f30316pw, new Object[]{eVar.m11466a().getRequest().getRequestType()}, null, 4, null)));
        spreadBuilder.m34225a(m22962W(eVar.m11466a()));
        spreadBuilder.m34225a(m22968c0(RequestDetailsExtensions.m34923l(eVar.m11466a().getRequest().getDomain())));
        spreadBuilder.m34225a(m22965Z(eVar.m11466a().getRequest().getUpstream(), C7996l.f30445sw));
        spreadBuilder.m34225a(m22965Z(eVar.m11466a().getRequest().getRequestUrl(), C7996l.f29421Ux));
        spreadBuilder.m34225a(m22965Z(eVar.m11466a().getRequest().getAnswer(), C7996l.f29930gw));
        spreadBuilder.m34225a(m22965Z(eVar.m11466a().getRequest().getOriginalAnswer(), C7996l.f30359qw));
        spreadBuilder.m34225a(m22966a0(eVar.m11466a().getRequest().getStartTime()));
        spreadBuilder.m34225a(m22969d0(eVar.m11466a().getRequest().getElapsedTime()));
        spreadBuilder.m34225a(m22985t0(m22986u0(eVar.m11466a().getRequest().getSent(), eVar.m11466a().getRequest().getReceived())));
        spreadBuilder.m34226b(m22952H0(eVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: D0 */
    public final List<AbstractC1350S<?>> m22948D0(RequestDetailsViewModel.b.C10983b.f fVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(7);
        spreadBuilder.m34225a(m22984s0(fVar.m11466a().getPackageName(), fVar.m11466a().getCreationTime(), str, fVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, m22961V(RequestStatus.MODIFIED_META)));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30660xw));
        spreadBuilder.m34225a(m22968c0(fVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(fVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22966a0(fVar.m11466a().getCreationTime()));
        spreadBuilder.m34226b(m22952H0(fVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: E0 */
    public final List<AbstractC1350S<?>> m22949E0(RequestDetailsViewModel.b.C10983b.g gVar, String str) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(21);
        spreadBuilder.m34225a(m22984s0(gVar.m11466a().getRequest().getPackageName(), gVar.m11466a().getRequest().getCreationTime(), str, gVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, m22961V(gVar.m11466a().mo3363a())));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, RequestDetailsExtensions.m34919h(gVar.m11466a().getRequest().m3647z(), context)));
        spreadBuilder.m34225a(m22980o0(gVar.m11466a(), context));
        spreadBuilder.m34225a(m22968c0(gVar.m11466a().getRequest().getDomain()));
        spreadBuilder.m34225a(m22982q0(gVar.m11466a().getRequest().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(gVar.m11466a().getRequest().getDestinationAddress()));
        EnumSet<ModifiedMetaReason> enumSetM3633l = gVar.m11466a().getRequest().m3633l();
        spreadBuilder.m34225a(m22965Z(enumSetM3633l != null ? RequestDetailsExtensions.m34914c(enumSetM3633l, context) : null, C7996l.f30188mx));
        EnumSet<ModifiedContentReason> enumSetM3632k = gVar.m11466a().getRequest().m3632k();
        spreadBuilder.m34225a(m22965Z(enumSetM3632k != null ? RequestDetailsExtensions.m34913b(enumSetM3632k, context) : null, C7996l.f30145lx));
        spreadBuilder.m34225a(m22966a0(gVar.m11466a().getRequest().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(gVar.m11466a().getRequest().getElapsedTime()));
        spreadBuilder.m34225a(m22964Y(gVar.m11466a().getRequest().getSessionId(), C7996l.f29083Mv));
        spreadBuilder.m34225a(m22965Z(gVar.m11466a().getRequest().getHttpMethod(), C7996l.f30102kx));
        spreadBuilder.m34225a(m22965Z(gVar.m11466a().getRequest().getReferrerUrl(), C7996l.f29337Sx));
        spreadBuilder.m34225a(m22965Z(gVar.m11466a().getRequest().getRedirectUrl(), C7996l.f29295Rx));
        EnumSet<ResourceType> enumSetM3641t = gVar.m11466a().getRequest().m3641t();
        spreadBuilder.m34225a(m22965Z(enumSetM3641t != null ? RequestDetailsExtensions.m34917f(enumSetM3641t, context) : null, C7996l.f29125Nv));
        EnumSet<AppliedStealthmodeOptions> enumSetM3625d = gVar.m11466a().getRequest().m3625d();
        spreadBuilder.m34225a(m22965Z(enumSetM3625d != null ? RequestDetailsExtensions.m34912a(enumSetM3625d, context) : null, C7996l.f29975hy));
        spreadBuilder.m34225a(m22985t0(m22986u0(gVar.m11466a().getRequest().getSent(), gVar.m11466a().getRequest().getReceived())));
        TlsConnectionDetails tlsConnectionDetails = gVar.getTlsConnectionDetails();
        spreadBuilder.m34225a(m22965Z(tlsConnectionDetails != null ? RequestDetailsExtensions.m34920i(tlsConnectionDetails, context) : null, C7996l.f30619wy));
        spreadBuilder.m34225a(m22979n0(gVar.getOriginalCertificateInfo()));
        spreadBuilder.m34226b(m22952H0(gVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: F0 */
    public final List<AbstractC1350S<?>> m22950F0(RequestDetailsViewModel.b.C10983b.h hVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(8);
        spreadBuilder.m34225a(m22984s0(hVar.m11466a().getPackageName(), hVar.m11466a().getCreationTime(), str, hVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, m22961V(RequestStatus.MODIFIED_CONTENT)));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30703yw));
        spreadBuilder.m34225a(m22968c0(hVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(hVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22966a0(hVar.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22981p0(hVar.m11466a().getHtmlElement()));
        spreadBuilder.m34226b(m22952H0(hVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: G0 */
    public final List<AbstractC1350S<?>> m22951G0(RequestDetailsViewModel.b.C10983b.i iVar, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(10);
        spreadBuilder.m34225a(m22984s0(iVar.m11466a().getPackageName(), iVar.m11466a().getCreationTime(), str, iVar.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, C7996l.f29932gy, C7996l.f29675ay, C7986b.f27275I));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30617ww));
        spreadBuilder.m34225a(m22968c0(iVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(iVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(iVar.m11466a().getDestinationAddress()));
        spreadBuilder.m34225a(m22966a0(iVar.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(iVar.m11466a().getElapsedTime()));
        spreadBuilder.m34225a(m22985t0(m22986u0(iVar.m11466a().getSent(), iVar.m11466a().getReceived())));
        spreadBuilder.m34226b(m22952H0(iVar.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: H0 */
    public final AbstractC1350S<?>[] m22952H0(FilteringLogEvents filteringLogEvents) {
        List<AbstractC1350S<?>> listM28624m;
        List listM28198b1;
        if ((filteringLogEvents instanceof FilteringLogEvents.BlockedByFirewallRequest) || (filteringLogEvents instanceof FilteringLogEvents.BlockedGQuicRequest) || (filteringLogEvents instanceof FilteringLogEvents.BypassedRequest)) {
            listM28624m = Collections4.m28624m();
        } else if (filteringLogEvents instanceof FilteringLogEvents.ModifiedCookie) {
            listM28624m = m22973h0((FilteringLogEvents.ModifiedCookie) filteringLogEvents);
        } else if (filteringLogEvents instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            listM28624m = m22976k0((FilteringLogEvents.WhitelistedByNetworkRuleRequest) filteringLogEvents);
        } else if (filteringLogEvents instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            listM28624m = m22971f0((FilteringLogEvents.BlockedByNetworkRuleRequest) filteringLogEvents);
        } else if (filteringLogEvents instanceof FilteringLogEvents.k) {
            listM28624m = m22972g0((FilteringLogEvents.k) filteringLogEvents);
        } else if (filteringLogEvents instanceof FilteringLogEvents.RemovedHtmlElement) {
            listM28624m = m22975j0((FilteringLogEvents.RemovedHtmlElement) filteringLogEvents);
        } else {
            if (!(filteringLogEvents instanceof FilteringLogEvents.o)) {
                throw new NoWhenBranchMatchedException();
            }
            listM28624m = m22974i0((FilteringLogEvents.o) filteringLogEvents);
        }
        if (!(!listM28624m.isEmpty())) {
            listM28624m = null;
        }
        if (listM28624m != null && (listM28198b1 = _Collections.m28198b1(listM28624m)) != null) {
            listM28198b1.add(0, new C6527j(C7996l.f29294Rw));
            AbstractC1350S<?>[] abstractC1350SArr = (AbstractC1350S[]) listM28198b1.toArray(new AbstractC1350S[0]);
            if (abstractC1350SArr != null) {
                return abstractC1350SArr;
            }
        }
        return (AbstractC1350S[]) Collections4.m28629r(new C6527j(C7996l.f29294Rw), new C6528k(C7996l.f29336Sw), m22987v0(filteringLogEvents)).toArray(new AbstractC1350S[0]);
    }

    /* JADX INFO: renamed from: I0 */
    public final AbstractC1350S<?>[] m22953I0(FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest, int i10) {
        if (i10 == -1) {
            return new AbstractC1350S[0];
        }
        AbstractC0712w firewallBlockingStrategy = blockedByFirewallRequest.getFirewallBlockingStrategy();
        return firewallBlockingStrategy == null ? new AbstractC1350S[0] : (AbstractC1350S[]) Collections4.m28627p(new C6527j(C7996l.f29294Rw), new C6524g(this, RequestDetailsExtensions.m34918g(firewallBlockingStrategy), i10, RequestDetailsExtensions.m34924m(firewallBlockingStrategy), firewallBlockingStrategy)).toArray(new AbstractC1350S[0]);
    }

    /* JADX INFO: renamed from: J0 */
    public final MemCache<String, Icon> m22954J0() {
        return (MemCache) this.iconsCache.getValue();
    }

    /* JADX INFO: renamed from: L0 */
    public final RequestDetailsViewModel m22955L0() {
        return (RequestDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    public final RecyclerAssistant m22956N0(RequestDetailsViewModel.b.C10983b<?> configuration, int uid, String label) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6505E(configuration, uid, label), 2, null);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m22957O0(@StringRes int titleId, @StringRes int messageId, AbstractC0712w strategy, int uid, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable firewall blocking rule", null, sourceView, new C6506F(titleId, messageId, this, strategy, uid), 4, null);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m22958P0(String rule, RuleType2 ruleType, Function1<? super String, Unit> payload, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove filtering rule", null, sourceView, new C6507G(rule, payload, this, ruleType), 4, null);
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m22959Q0(OriginalCertificateInfo originalCertificateInfo, View sourceView) {
        Context context;
        FragmentActivity activity = getActivity();
        if (activity == null || (context = getContext()) == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Original certificate info", null, sourceView, new C6508H(context, originalCertificateInfo), 4, null);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m22960R0(String rule, RuleType2 ruleType, Function1<? super String, Unit> payload, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove filtering rule", null, sourceView, new C6509I(rule, payload, this, ruleType), 4, null);
    }

    /* JADX INFO: renamed from: V */
    public final CharSequence m22961V(RequestStatus requestStatus) {
        switch (C6530m.f24241a[requestStatus.ordinal()]) {
            case 1:
                return m22988w0(C7996l.f29889fy, C7996l.f29675ay, C7986b.f27297r);
            case 2:
                return m22988w0(C7996l.f29846ey, C7996l.f29675ay, C7986b.f27297r);
            case 3:
                return m22988w0(C7996l.f29803dy, C7996l.f29675ay, C7986b.f27271E);
            case 4:
                return m22988w0(C7996l.f29932gy, C7996l.f29675ay, C7986b.f27275I);
            case 5:
                return m22988w0(C7996l.f29589Yx, C7996l.f29675ay, C7986b.f27273G);
            case 6:
                return m22988w0(C7996l.f29760cy, C7996l.f29675ay, C7986b.f27273G);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: W */
    public final AbstractC1350S<?> m22962W(FilteringLogEvents.k kVar) {
        if (kVar instanceof FilteringLogEvents.BlockedDnsRequest) {
            return m22963X(((FilteringLogEvents.BlockedDnsRequest) kVar).getBlockingReason());
        }
        if ((kVar instanceof FilteringLogEvents.AllowedDnsRequest) || (kVar instanceof FilteringLogEvents.RegularDnsRequest)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: X */
    public final C6521d m22963X(DnsBlockingReason dnsBlockingReason) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        String strM34921j = dnsBlockingReason != null ? RequestDetailsExtensions.m34921j(dnsBlockingReason, context) : null;
        if (strM34921j != null) {
            return new C6521d(this, C7996l.f29973hw, strM34921j);
        }
        return null;
    }

    /* JADX INFO: renamed from: Y */
    public final C6519b m22964Y(long j10, @StringRes int i10) {
        return new C6519b(this, i10, String.valueOf(j10));
    }

    /* JADX INFO: renamed from: Z */
    public final C6519b m22965Z(String str, @StringRes int i10) {
        if (str != null) {
            return new C6519b(this, i10, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public final C6519b m22966a0(long j10) {
        int i10 = C7996l.f29505Wx;
        String str = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date(j10));
        Intrinsics3.m34266f(str, "format(...)");
        return new C6519b(this, i10, str);
    }

    /* JADX INFO: renamed from: b0 */
    public final C6519b m22967b0(InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress != null) {
            return new C6519b(this, C7996l.f29673aw, C0661e.f2609n.m3783z(inetSocketAddress));
        }
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final C6519b m22968c0(String str) {
        if (str != null) {
            return new C6519b(this, C7996l.f30488tw, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final C6519b m22969d0(int i10) {
        return new C6519b(this, C7996l.f30574vw, FragmentExtensions.m23996e(this, C7996l.f30531uw, new Object[]{Integer.valueOf(i10)}, null, 4, null));
    }

    /* JADX INFO: renamed from: e0 */
    public final C6519b m22970e0(long j10) {
        return new C6519b(this, C7996l.f30574vw, FragmentExtensions.m23996e(this, C7996l.f30531uw, new Object[]{Long.valueOf(j10)}, null, 4, null));
    }

    /* JADX INFO: renamed from: f0 */
    public final List<AbstractC1350S<?>> m22971f0(FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest) {
        C6522e c6522e;
        if (blockedByNetworkRuleRequest.getAppliedRule() == null || blockedByNetworkRuleRequest.getDestinationAddress() == null) {
            return Collections4.m28624m();
        }
        NativeFilterRule appliedRule = blockedByNetworkRuleRequest.getAppliedRule();
        String strM11456q = m22955L0().m11456q(getContext(), appliedRule.filterListId);
        if (strM11456q == null) {
            c6522e = null;
        } else {
            InterfaceC6523f bVar = appliedRule.filterListId == -1 ? new InterfaceC6523f.g.b(new C6533p(blockedByNetworkRuleRequest), new C6534q(blockedByNetworkRuleRequest)) : new InterfaceC6523f.d.b(m22955L0().m11457r(blockedByNetworkRuleRequest));
            String ruleText = blockedByNetworkRuleRequest.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            c6522e = new C6522e(this, bVar, ruleText, strM11456q);
        }
        return Collections4.m28628q(c6522e);
    }

    /* JADX INFO: renamed from: g0 */
    public final List<AbstractC1350S<?>> m22972g0(FilteringLogEvents.k kVar) {
        List listM28624m;
        InterfaceC6523f bVar;
        Map<Integer, List<String>> mapMo3362c = kVar.mo3362c();
        if (mapMo3362c != null) {
            if (!(!mapMo3362c.isEmpty())) {
                mapMo3362c = null;
            }
            if (mapMo3362c != null) {
                String domain = kVar.getRequest().getDomain();
                if (domain == null || StringsJVM.m8997y(domain)) {
                    return Collections4.m28624m();
                }
                boolean z9 = kVar instanceof FilteringLogEvents.BlockedDnsRequest;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<Integer, List<String>> entry : mapMo3362c.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    List<String> value = entry.getValue();
                    String strM11455p = m22955L0().m11455p(getContext(), iIntValue);
                    if (strM11455p == null) {
                        listM28624m = Collections4.m28624m();
                    } else {
                        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                        for (String str : value) {
                            if (iIntValue == -1) {
                                RuleType2 ruleType2 = z9 ? RuleType2.Block : RuleType2.Whitelist;
                                C6532o c6532o = new C6532o(str, ruleType2);
                                C6531n c6531n = new C6531n(str, ruleType2);
                                bVar = z9 ? new InterfaceC6523f.g.b(c6532o, c6531n) : new InterfaceC6523f.g.a(c6532o, c6531n);
                            } else {
                                bVar = z9 ? new InterfaceC6523f.d.b(m22955L0().m11457r(kVar)) : new InterfaceC6523f.d.a(m22955L0().m11457r(kVar));
                            }
                            arrayList2.add(new C6522e(this, bVar, str, strM11455p));
                        }
                        listM28624m = arrayList2;
                    }
                    MutableCollections.m28640C(arrayList, listM28624m);
                }
                return arrayList;
            }
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: h0 */
    public final List<AbstractC1350S<?>> m22973h0(FilteringLogEvents.ModifiedCookie modifiedCookie) {
        C6522e c6522e;
        NativeFilterRule[] appliedRules = modifiedCookie.getAppliedRules();
        if (appliedRules == null || appliedRules.length == 0) {
            return Collections4.m28624m();
        }
        NativeFilterRule[] appliedRules2 = modifiedCookie.getAppliedRules();
        ArrayList arrayList = new ArrayList();
        for (NativeFilterRule nativeFilterRule : appliedRules2) {
            String strM11456q = m22955L0().m11456q(getContext(), nativeFilterRule.filterListId);
            if (strM11456q == null) {
                c6522e = null;
            } else {
                InterfaceC6523f cVar = nativeFilterRule.filterListId == -1 ? new InterfaceC6523f.g.c(new C6535r(nativeFilterRule), new C6536s(nativeFilterRule)) : new InterfaceC6523f.d.C11535d(m22955L0().m11457r(modifiedCookie));
                String ruleText = nativeFilterRule.ruleText;
                Intrinsics3.m34266f(ruleText, "ruleText");
                c6522e = new C6522e(this, cVar, ruleText, strM11456q);
            }
            if (c6522e != null) {
                arrayList.add(c6522e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i0 */
    public final List<AbstractC1350S<?>> m22974i0(FilteringLogEvents.o oVar) {
        List listM28624m;
        List listM28624m2;
        RequestProcessedEvent.AppliedRules appliedRules = oVar.getRequest().getAppliedRules();
        if (appliedRules == null) {
            return Collections4.m28624m();
        }
        List<FilterRuleAction> listM11458s = m22955L0().m11458s(oVar);
        ArrayList arrayList = new ArrayList();
        for (FilterRuleAction filterRuleAction : listM11458s) {
            NativeFilterRule rule = filterRuleAction.getRule();
            Tuples tuplesM27680a = rule != null ? Tuples3.m27680a(rule, filterRuleAction) : null;
            if (tuplesM27680a != null) {
                arrayList.add(tuplesM27680a);
            }
        }
        Map<NativeFilterRule, ? extends FilterRuleAction> mapM28289s = Maps2.m28289s(arrayList);
        List<AbstractC1350S<?>> listM22983r0 = m22983r0(appliedRules.cookie, mapM28289s);
        List<AbstractC1350S<?>> listM22983r1 = m22983r0(appliedRules.stealth, mapM28289s);
        List<AbstractC1350S<?>> listM22983r2 = m22983r0(appliedRules.csp, mapM28289s);
        List<AbstractC1350S<?>> listM22983r3 = m22983r0(appliedRules.replace, mapM28289s);
        List<AbstractC1350S<?>> listM22983r4 = m22983r0(appliedRules.removeheader, mapM28289s);
        NativeFilterRule nativeFilterRule = appliedRules.url;
        AbstractC1350S<?> abstractC1350SM22977l0 = m22977l0(oVar, nativeFilterRule, mapM28289s.get(nativeFilterRule));
        NativeFilterRule nativeFilterRule2 = appliedRules.referrer;
        AbstractC1350S<?> abstractC1350SM22977l1 = m22977l0(oVar, nativeFilterRule2, mapM28289s.get(nativeFilterRule2));
        NativeFilterRule[] nativeFilterRuleArr = appliedRules.removeparam;
        if (nativeFilterRuleArr != null) {
            listM28624m = new ArrayList();
            int length = nativeFilterRuleArr.length;
            int i10 = 0;
            while (i10 < length) {
                NativeFilterRule nativeFilterRule3 = nativeFilterRuleArr[i10];
                NativeFilterRule[] nativeFilterRuleArr2 = nativeFilterRuleArr;
                AbstractC1350S<?> abstractC1350SM22977l2 = m22977l0(oVar, nativeFilterRule3, mapM28289s.get(nativeFilterRule3));
                if (abstractC1350SM22977l2 != null) {
                    listM28624m.add(abstractC1350SM22977l2);
                }
                i10++;
                nativeFilterRuleArr = nativeFilterRuleArr2;
            }
        } else {
            listM28624m = null;
        }
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        NativeFilterRule[] nativeFilterRuleArr3 = appliedRules.urltransform;
        if (nativeFilterRuleArr3 != null) {
            listM28624m2 = new ArrayList();
            int length2 = nativeFilterRuleArr3.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = length2;
                NativeFilterRule nativeFilterRule4 = nativeFilterRuleArr3[i11];
                NativeFilterRule[] nativeFilterRuleArr4 = nativeFilterRuleArr3;
                AbstractC1350S<?> abstractC1350SM22977l3 = m22977l0(oVar, nativeFilterRule4, mapM28289s.get(nativeFilterRule4));
                if (abstractC1350SM22977l3 != null) {
                    listM28624m2.add(abstractC1350SM22977l3);
                }
                i11++;
                length2 = i12;
                nativeFilterRuleArr3 = nativeFilterRuleArr4;
            }
        } else {
            listM28624m2 = null;
        }
        if (listM28624m2 == null) {
            listM28624m2 = Collections4.m28624m();
        }
        List<AbstractC1350S<?>> listM22983r5 = m22983r0(appliedRules.xmlprune, mapM28289s);
        NativeFilterRule nativeFilterRule5 = appliedRules.basicContent;
        List<AbstractC1350S<?>> listM22983r6 = m22983r0(nativeFilterRule5 != null ? new NativeFilterRule[]{nativeFilterRule5} : null, mapM28289s);
        List<AbstractC1350S<?>> listM22983r7 = m22983r0(appliedRules.extension, mapM28289s);
        List<AbstractC1350S<?>> listM22983r8 = m22983r0(appliedRules.jsonprune, mapM28289s);
        List<AbstractC1350S<?>> listM22983r9 = m22983r0(appliedRules.hls, mapM28289s);
        List<AbstractC1350S<?>> listM22983r10 = m22983r0(appliedRules.permissions, mapM28289s);
        List<AbstractC1350S<?>> listM22983r11 = m22983r0(appliedRules.referrerpolicy, mapM28289s);
        SpreadBuilder spreadBuilder = new SpreadBuilder(16);
        spreadBuilder.m34225a(abstractC1350SM22977l0);
        spreadBuilder.m34225a(abstractC1350SM22977l1);
        spreadBuilder.m34226b(listM28624m.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM28624m2.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r6.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r5.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r8.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r9.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r2.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r3.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r4.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r10.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r11.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r0.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r1.toArray(new AbstractC1350S[0]));
        spreadBuilder.m34226b(listM22983r7.toArray(new AbstractC1350S[0]));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: j0 */
    public final List<AbstractC1350S<?>> m22975j0(FilteringLogEvents.RemovedHtmlElement removedHtmlElement) {
        if (StringsJVM.m8997y(removedHtmlElement.getHtmlElement()) || removedHtmlElement.getAppliedRule() == null) {
            return Collections4.m28624m();
        }
        String strM11456q = m22955L0().m11456q(getContext(), removedHtmlElement.getAppliedRule().filterListId);
        if (strM11456q == null) {
            return Collections4.m28624m();
        }
        InterfaceC6523f cVar = removedHtmlElement.getAppliedRule().filterListId == -1 ? new InterfaceC6523f.g.c(new C6539v(removedHtmlElement), new C6540w(removedHtmlElement)) : new InterfaceC6523f.d.C11535d(m22955L0().m11457r(removedHtmlElement));
        String ruleText = removedHtmlElement.getAppliedRule().ruleText;
        Intrinsics3.m34266f(ruleText, "ruleText");
        return CollectionsJVM.m28616e(new C6522e(this, cVar, ruleText, strM11456q));
    }

    /* JADX INFO: renamed from: k0 */
    public final List<AbstractC1350S<?>> m22976k0(FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest) {
        C6522e c6522e;
        if (whitelistedByNetworkRuleRequest.getAppliedRule() == null || whitelistedByNetworkRuleRequest.getDestinationAddress() == null) {
            return Collections4.m28624m();
        }
        NativeFilterRule appliedRule = whitelistedByNetworkRuleRequest.getAppliedRule();
        String strM11456q = m22955L0().m11456q(getContext(), appliedRule.filterListId);
        if (strM11456q == null) {
            c6522e = null;
        } else {
            InterfaceC6523f aVar = appliedRule.filterListId == -1 ? new InterfaceC6523f.g.a(new C6537t(whitelistedByNetworkRuleRequest), new C6538u(whitelistedByNetworkRuleRequest)) : new InterfaceC6523f.d.a(m22955L0().m11457r(whitelistedByNetworkRuleRequest));
            String ruleText = whitelistedByNetworkRuleRequest.getAppliedRule().ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            c6522e = new C6522e(this, aVar, ruleText, strM11456q);
        }
        return Collections4.m28628q(c6522e);
    }

    /* JADX INFO: renamed from: l0 */
    public final AbstractC1350S<?> m22977l0(FilteringLogEvents.o oVar, NativeFilterRule nativeFilterRule, FilterRuleAction filterRuleAction) {
        String strM11456q;
        InterfaceC6523f cVar;
        if (nativeFilterRule == null || (strM11456q = m22955L0().m11456q(getContext(), nativeFilterRule.filterListId)) == null) {
            return null;
        }
        if (nativeFilterRule.filterListId == -1) {
            RuleType2 ruleType2 = oVar instanceof FilteringLogEvents.AllowedProxyRequest ? RuleType2.Whitelist : RuleType2.Block;
            C6542y c6542y = new C6542y(nativeFilterRule, ruleType2);
            C6541x c6541x = new C6541x(nativeFilterRule, ruleType2);
            int i10 = C6530m.f24242b[ruleType2.ordinal()];
            if (i10 == 1) {
                cVar = new InterfaceC6523f.g.a(c6542y, c6541x);
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                cVar = new InterfaceC6523f.g.b(c6542y, c6541x);
            }
        } else {
            if (oVar instanceof FilteringLogEvents.RegularProxyRequest) {
                return null;
            }
            if (oVar instanceof FilteringLogEvents.MetaModifiedProxyRequest) {
                cVar = new InterfaceC6523f.d.e(filterRuleAction);
            } else if (oVar instanceof FilteringLogEvents.ContentModifiedProxyRequest) {
                cVar = new InterfaceC6523f.d.C11535d(filterRuleAction);
            } else if (oVar instanceof FilteringLogEvents.AllowedProxyRequest) {
                cVar = new InterfaceC6523f.d.a(filterRuleAction);
            } else if (oVar instanceof FilteringLogEvents.BlockedProxyRequest) {
                cVar = new InterfaceC6523f.d.b(filterRuleAction);
            } else {
                if (!(oVar instanceof FilteringLogEvents.FailedProxyRequest)) {
                    throw new NoWhenBranchMatchedException();
                }
                cVar = new InterfaceC6523f.d.c(filterRuleAction);
            }
        }
        String ruleText = nativeFilterRule.ruleText;
        Intrinsics3.m34266f(ruleText, "ruleText");
        return new C6522e(this, cVar, ruleText, strM11456q);
    }

    /* JADX INFO: renamed from: m0 */
    public final InterfaceC6523f m22978m0(NativeFilterRule nativeFilterRule, FilterRuleAction filterRuleAction) {
        if (nativeFilterRule.filterListId != -1) {
            return nativeFilterRule.isContentModifyingRule() ? new InterfaceC6523f.d.C11535d(filterRuleAction) : new InterfaceC6523f.d.e(filterRuleAction);
        }
        RuleType2 ruleType2 = nativeFilterRule.isWhitelist ? RuleType2.Whitelist : RuleType2.Block;
        C6501A c6501a = new C6501A(nativeFilterRule, ruleType2);
        C6543z c6543z = new C6543z(nativeFilterRule, ruleType2);
        return nativeFilterRule.isContentModifyingRule() ? new InterfaceC6523f.g.c(c6501a, c6543z) : new InterfaceC6523f.g.d(c6501a, c6543z);
    }

    /* JADX INFO: renamed from: n0 */
    public final C6526i m22979n0(OriginalCertificateInfo originalCertificateInfo) {
        if (originalCertificateInfo != null) {
            return new C6526i(this, C7996l.f28704Dx, originalCertificateInfo.getIssuedByOrganization(), C7989e.f27547x1, originalCertificateInfo);
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final AbstractC1350S<?> m22980o0(FilteringLogEvents.o oVar, Context context) {
        if (oVar instanceof FilteringLogEvents.BlockedProxyRequest) {
            EnumSet<RequestBlockedReason> enumSetM3393h = ((FilteringLogEvents.BlockedProxyRequest) oVar).m3393h();
            return m22965Z(enumSetM3393h != null ? RequestDetailsExtensions.m34915d(enumSetM3393h, context) : null, C7996l.f28873Hv);
        }
        if (oVar instanceof FilteringLogEvents.FailedProxyRequest) {
            EnumSet<RequestFailedReason> enumSetM3484f = ((FilteringLogEvents.FailedProxyRequest) oVar).m3484f();
            return m22965Z(enumSetM3484f != null ? RequestDetailsExtensions.m34916e(enumSetM3484f, context) : null, C7996l.f28660Cw);
        }
        if ((oVar instanceof FilteringLogEvents.AllowedProxyRequest) || (oVar instanceof FilteringLogEvents.MetaModifiedProxyRequest) || (oVar instanceof FilteringLogEvents.ContentModifiedProxyRequest) || (oVar instanceof FilteringLogEvents.RegularProxyRequest)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28304b2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.filterRuleSnack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
        this.filterRuleSnack = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NavBackStackEntry currentBackStackEntry;
        SavedStateHandle savedStateHandle;
        super.onResume();
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        RuleType2 ruleType2 = (navControllerM23994c == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : (RuleType2) savedStateHandle.remove("filter_rule_added");
        if (ruleType2 != null) {
            m22955L0().m11462w(ruleType2);
        }
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Long lValueOf = Long.valueOf(arguments.getLong("event_id", -1L));
            if (lValueOf.longValue() == -1) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                this.eventId = lValueOf.longValue();
                RealTimeLiveData<RequestDetailsViewModel.b> realTimeLiveDataM11461v = m22955L0().m11461v();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                realTimeLiveDataM11461v.observe(viewLifecycleOwner, new C6504D(new C6502B()));
                RealTimeLiveData<Integer> realTimeLiveDataM11459t = m22955L0().m11459t();
                LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                realTimeLiveDataM11459t.observe(viewLifecycleOwner2, new C6504D(new C6503C(view)));
                m22955L0().m11443A(this.eventId);
                return;
            }
        }
        FragmentExtensions.m23993b(this, false, null, 3, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final C6519b m22981p0(String str) {
        if (str != null) {
            return new C6519b(this, C7996l.f30703yw, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public final C6519b m22982q0(String str) {
        if (str != null) {
            return new C6519b(this, C7996l.f29421Ux, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public final List<AbstractC1350S<?>> m22983r0(NativeFilterRule[] nativeFilterRuleArr, Map<NativeFilterRule, ? extends FilterRuleAction> map) {
        C6522e c6522e;
        if (nativeFilterRuleArr == null || nativeFilterRuleArr.length == 0) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        for (NativeFilterRule nativeFilterRule : nativeFilterRuleArr) {
            String strM11456q = m22955L0().m11456q(getContext(), nativeFilterRule.filterListId);
            if (strM11456q == null) {
                c6522e = null;
            } else {
                InterfaceC6523f interfaceC6523fM22978m0 = m22978m0(nativeFilterRule, map.get(nativeFilterRule));
                String ruleText = nativeFilterRule.ruleText;
                Intrinsics3.m34266f(ruleText, "ruleText");
                c6522e = new C6522e(this, interfaceC6523fM22978m0, ruleText, strM11456q);
            }
            if (c6522e != null) {
                arrayList.add(c6522e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s0 */
    public final C6529l m22984s0(String str, long j10, String str2, int i10) {
        Icon iconM39907i = m22954J0().m39907i(str);
        return new C6529l(this, iconM39907i != null ? iconM39907i.getDrawable() : null, str2, j10, i10, str);
    }

    /* JADX INFO: renamed from: t0 */
    public final C6519b m22985t0(String str) {
        if (str != null) {
            return new C6519b(this, C7996l.f29463Vx, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final String m22986u0(long bytesSent, long bytesReceived) {
        if (bytesSent == 0 && bytesReceived == 0) {
            return null;
        }
        Traffic.Companion companion = Traffic.INSTANCE;
        Traffic trafficM38048d = companion.m38048d(bytesReceived);
        Traffic trafficM38048d2 = companion.m38048d(bytesSent);
        return FragmentExtensions.m23996e(this, C7996l.f28619By, new Object[]{FragmentExtensions.m23996e(this, trafficM38048d.getUnit().getPlaceholderId(), new Object[]{Double.valueOf(trafficM38048d.getTraffic())}, null, 4, null), FragmentExtensions.m23996e(this, trafficM38048d2.getUnit().getPlaceholderId(), new Object[]{Double.valueOf(trafficM38048d2.getTraffic())}, null, 4, null)}, null, 4, null);
    }

    /* JADX INFO: renamed from: v0 */
    public final AbstractC1350S<?> m22987v0(FilteringLogEvents filteringLogEvents) {
        FilterRuleAction filterRuleActionM11457r = m22955L0().m11457r(filteringLogEvents);
        if (filterRuleActionM11457r != null) {
            return new C6518a(this, filterRuleActionM11457r);
        }
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public final CharSequence m22988w0(@StringRes int valueId, @StringRes int coloredValueId, @AttrRes int valueColorAttrRes) {
        return m22989x0(FragmentExtensions.m23996e(this, valueId, new Object[0], null, 4, null), coloredValueId, valueColorAttrRes);
    }

    /* JADX INFO: renamed from: x0 */
    public final CharSequence m22989x0(String value, @StringRes int coloredValueId, @AttrRes int valueColorAttrRes) {
        CharSequence charSequenceM40387a;
        Context context = getContext();
        return (context == null || (charSequenceM40387a = StringExtensions4.m40387a(context, coloredValueId, ColorExtensions.m40367c(ColorExtensions.m40365a(context, valueColorAttrRes), false), value)) == null) ? value : charSequenceM40387a;
    }

    /* JADX INFO: renamed from: y0 */
    public final List<AbstractC1350S<?>> m22990y0(RequestDetailsViewModel.b.C10983b.a aVar, int i10, String str) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(9);
        spreadBuilder.m34225a(m22984s0(aVar.m11466a().getPackageName(), aVar.m11466a().getCreationTime(), str, i10));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, C7996l.f29589Yx, C7996l.f29675ay, C7986b.f27273G));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30617ww));
        spreadBuilder.m34225a(m22968c0(aVar.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(aVar.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(aVar.m11466a().getDestinationAddress()));
        spreadBuilder.m34225a(m22966a0(aVar.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(aVar.m11466a().getElapsedTime()));
        spreadBuilder.m34226b(m22953I0(aVar.m11466a(), i10));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: z0 */
    public final List<AbstractC1350S<?>> m22991z0(RequestDetailsViewModel.b.C10983b.C10984b c10984b, String str) {
        Context context = getContext();
        if (context == null) {
            return Collections4.m28624m();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(10);
        spreadBuilder.m34225a(m22984s0(c10984b.m11466a().getPackageName(), c10984b.m11466a().getCreationTime(), str, c10984b.getUid()));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f29547Xx, C7996l.f29589Yx, C7996l.f29675ay, C7986b.f27273G));
        spreadBuilder.m34225a(new C6521d(this, C7996l.f30746zw, C7996l.f30617ww));
        EnumSet<RequestBlockedReason> enumSetM3380g = c10984b.m11466a().m3380g();
        spreadBuilder.m34225a(m22965Z(enumSetM3380g != null ? RequestDetailsExtensions.m34915d(enumSetM3380g, context) : null, C7996l.f28873Hv));
        spreadBuilder.m34225a(m22968c0(c10984b.m11466a().getDomain()));
        spreadBuilder.m34225a(m22982q0(c10984b.m11466a().getRequestUrl()));
        spreadBuilder.m34225a(m22967b0(c10984b.m11466a().getDestinationAddress()));
        spreadBuilder.m34225a(m22966a0(c10984b.m11466a().getCreationTime()));
        spreadBuilder.m34225a(m22970e0(c10984b.m11466a().getElapsedTime()));
        spreadBuilder.m34226b(m22952H0(c10984b.m11466a()));
        return Collections4.m28629r(spreadBuilder.m34228d(new AbstractC1350S[spreadBuilder.m34227c()]));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u001b\b\u0016\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", Action.NAME_ATTRIBUTE, "value", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;Ljava/lang/String;)V", "", "nameId", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V", "g", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "h", "getValue", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6519b extends C1333A<C6519b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String value;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequestDetailsFragment f24178i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$b$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24179e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24180i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2) {
                super(3);
                this.f24179e = str;
                this.f24180i = str2;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23028c(String value, View view) {
                Intrinsics3.m34267g(value, "$value");
                Clipboard clipboard = Clipboard.f32337a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Intrinsics3.m34264d(view);
                Clipboard.m28999b(clipboard, context, view, value, 0, 8, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m23029b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24298s(this.f24179e, this.f24180i);
                EndImage.a.m37252a(view, C7989e.f27395R0, false, 2, null);
                final String str = this.f24180i;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.e0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RequestDetailsFragment.C6519b.a.m23028c(str, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23029b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6519b(RequestDetailsFragment requestDetailsFragment, String name, String value) {
            super(C7991g.f28334f4, new a(name, value), null, null, null, false, 60, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(value, "value");
            this.f24178i = requestDetailsFragment;
            this.name = name;
            this.value = value;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C6519b(@StringRes RequestDetailsFragment requestDetailsFragment, int i10, String value) {
            this(requestDetailsFragment, FragmentExtensions.m23996e(requestDetailsFragment, i10, new Object[0], null, 4, null), value);
            Intrinsics3.m34267g(value, "value");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0092\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\u000bB\u001d\b\u0016\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\rB1\b\u0016\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\t\u0012\b\b\u0001\u0010\u000e\u001a\u00020\t\u0012\b\b\u0001\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;", "LN4/C;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", Action.NAME_ATTRIBUTE, "", "value", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;Ljava/lang/CharSequence;)V", "", "nameId", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V", "valueId", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V", "coloredValueId", "valueColorAttrRes", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V", "g", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "h", "Ljava/lang/CharSequence;", "getValue", "()Ljava/lang/CharSequence;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public class C6521d extends C1335C<C6521d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final CharSequence value;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequestDetailsFragment f24183i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$d$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITT, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24184e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CharSequence f24185i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, CharSequence charSequence) {
                super(3);
                this.f24184e = str;
                this.f24185i = charSequence;
            }

            /* JADX INFO: renamed from: a */
            public final void m23030a(UniversalViewHolder.a aVar, ConstructITT view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f24184e);
                view.setEndTitle(this.f24185i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITT constructITT, RecyclerAdapter.b bVar) {
                m23030a(aVar, constructITT, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6521d(RequestDetailsFragment requestDetailsFragment, String name, CharSequence value) {
            super(C7991g.f28341g4, new a(name, value), null, null, null, false, 60, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(value, "value");
            this.f24183i = requestDetailsFragment;
            this.name = name;
            this.value = value;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C6521d(@StringRes RequestDetailsFragment requestDetailsFragment, int i10, CharSequence value) {
            this(requestDetailsFragment, FragmentExtensions.m23996e(requestDetailsFragment, i10, new Object[0], null, 4, null), value);
            Intrinsics3.m34267g(value, "value");
        }

        public C6521d(@StringRes RequestDetailsFragment requestDetailsFragment, @StringRes int i10, int i11) {
            this(requestDetailsFragment, FragmentExtensions.m23996e(requestDetailsFragment, i10, new Object[0], null, 4, null), FragmentExtensions.m23996e(requestDetailsFragment, i11, new Object[0], null, 4, null));
        }

        public C6521d(@StringRes RequestDetailsFragment requestDetailsFragment, @StringRes int i10, @StringRes int i11, @AttrRes int i12, int i13) {
            this(requestDetailsFragment, FragmentExtensions.m23996e(requestDetailsFragment, i10, new Object[0], null, 4, null), requestDetailsFragment.m22988w0(i11, i12, i13));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i */
    /* JADX INFO: compiled from: RequestDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB-\b\u0016\u0012\b\b\u0001\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;", "LN4/A;", "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;", "", Action.NAME_ATTRIBUTE, "value", "", "endIcon", "LH0/a;", "originalCertificateInfo", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;Ljava/lang/String;ILH0/a;)V", "nameId", "icon", "(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;ILH0/a;)V", "g", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "h", "getValue", IntegerTokenConverter.CONVERTER_KEY, "I", "getEndIcon", "()I", "j", "LH0/a;", "getOriginalCertificateInfo", "()LH0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6526i extends C1333A<C6526i> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int endIcon;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OriginalCertificateInfo originalCertificateInfo;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RequestDetailsFragment f24218k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$i$a */
        /* JADX INFO: compiled from: RequestDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24219e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24220i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f24221j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ RequestDetailsFragment f24222k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OriginalCertificateInfo f24223l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, int i10, RequestDetailsFragment requestDetailsFragment, OriginalCertificateInfo originalCertificateInfo) {
                super(3);
                this.f24219e = str;
                this.f24220i = str2;
                this.f24221j = i10;
                this.f24222k = requestDetailsFragment;
                this.f24223l = originalCertificateInfo;
            }

            /* JADX INFO: renamed from: c */
            public static final void m23054c(RequestDetailsFragment this$0, OriginalCertificateInfo originalCertificateInfo, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(originalCertificateInfo, "$originalCertificateInfo");
                Intrinsics3.m34264d(view);
                this$0.m22959Q0(originalCertificateInfo, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m23055b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24298s(this.f24219e, this.f24220i);
                EndImage.a.m37252a(view, this.f24221j, false, 2, null);
                final RequestDetailsFragment requestDetailsFragment = this.f24222k;
                final OriginalCertificateInfo originalCertificateInfo = this.f24223l;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.n0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RequestDetailsFragment.C6526i.a.m23054c(requestDetailsFragment, originalCertificateInfo, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m23055b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6526i(RequestDetailsFragment requestDetailsFragment, String name, @DrawableRes String value, int i10, OriginalCertificateInfo originalCertificateInfo) {
            super(C7991g.f28334f4, new a(name, value, i10, requestDetailsFragment, originalCertificateInfo), null, null, null, false, 60, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(value, "value");
            Intrinsics3.m34267g(originalCertificateInfo, "originalCertificateInfo");
            this.f24218k = requestDetailsFragment;
            this.name = name;
            this.value = value;
            this.endIcon = i10;
            this.originalCertificateInfo = originalCertificateInfo;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C6526i(@StringRes RequestDetailsFragment requestDetailsFragment, int i10, @DrawableRes String value, int i11, OriginalCertificateInfo originalCertificateInfo) {
            this(requestDetailsFragment, FragmentExtensions.m23996e(requestDetailsFragment, i10, new Object[0], null, 4, null), value, i11, originalCertificateInfo);
            Intrinsics3.m34267g(value, "value");
            Intrinsics3.m34267g(originalCertificateInfo, "originalCertificateInfo");
        }
    }
}
