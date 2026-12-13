package com.adguard.android.p298ui.viewmodel.browser;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.core.text.HtmlCompat;
import androidx.p562lifecycle.DefaultLifecycleObserver;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.storage.Theme;
import com.adguard.corelibs.network.OutboundProxyConfig;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.kit.integration.WorkState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p020C.ExtensionsManager;
import p026C5.OptionalHolder;
import p056F5.Localization;
import p081I0.C0810a;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p103K2.BrowserHomeConfiguration;
import p103K2.BrowserProtectionConfiguration;
import p103K2.HomeTabAssistant;
import p103K2.SearchAndSuggestionsAssistant;
import p103K2.TabAssistant;
import p103K2.TabConfiguration;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p131N0.PlusStateChanged;
import p139N8.Strings2;
import p141O0.PrivateBrowserManager;
import p191T0.ProtectionManager;
import p191T0.StateInfo;
import p201U0.FilteringConfigProvider;
import p201U0.OutboundProxyConfigProvider;
import p234X3.JsonSerializer2;
import p262a1.SettingsManager;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p343g5.ThemeAssistant;
import p407m3.Bus;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p415n0.ProtectionFunctionalityState;
import p438p1.FilterWithMeta;
import p440p3.Subscription2;
import p452q4.InterfaceC9980a;
import p471s1.Tab;
import p488t7.InterfaceC10177a;
import p505v2.BrowserEngine;
import p505v2.FullscreenEventListener;
import p505v2.PrivateBrowserDialog;
import p505v2.SuggestionProvider;
import p528x3.CloseableExtensions;
import p528x3.MapExtensions;
import p546z1.StorageKey2;
import p552z7._Ranges;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u008f\u00022\u00020\u0001:\u0004´\u0001¶\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020\"2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\"2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\"2\u0006\u0010*\u001a\u000207H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b:\u0010,J\u001f\u0010=\u001a\u00020\"2\u0006\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020/H\u0002¢\u0006\u0004\b=\u00102J\u000f\u0010>\u001a\u00020\"H\u0002¢\u0006\u0004\b>\u0010$J\u000f\u0010?\u001a\u00020\"H\u0002¢\u0006\u0004\b?\u0010$J%\u0010E\u001a\u0004\u0018\u00010D2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\"2\u0006\u0010G\u001a\u00020-H\u0002¢\u0006\u0004\bH\u0010IJ\u001b\u0010K\u001a\u00020\"2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bK\u0010IJ\u000f\u0010L\u001a\u00020\"H\u0002¢\u0006\u0004\bL\u0010$J\u0017\u0010M\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002¢\u0006\u0004\bO\u0010NJ\u0017\u0010P\u001a\u00020&2\u0006\u0010G\u001a\u00020-H\u0002¢\u0006\u0004\bP\u0010NJ\u0019\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010G\u001a\u00020-H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\"H\u0002¢\u0006\u0004\bT\u0010$J\u000f\u0010U\u001a\u00020\"H\u0002¢\u0006\u0004\bU\u0010$J\u000f\u0010V\u001a\u00020\"H\u0002¢\u0006\u0004\bV\u0010$J!\u0010W\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\b\u0010J\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010Y\u001a\u00020&H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\"H\u0002¢\u0006\u0004\b\\\u0010$J\u0019\u0010^\u001a\u00020]2\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020]H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020c2\u0006\u0010b\u001a\u00020]H\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020c2\u0006\u0010b\u001a\u00020]H\u0002¢\u0006\u0004\bf\u0010eJ\u0015\u0010g\u001a\u00020&*\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bg\u0010hJ\u0013\u0010i\u001a\u00020\"*\u00020]H\u0002¢\u0006\u0004\bi\u0010jJ7\u0010q\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010l\u001a\u00020k2\u0018\u0010p\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0n\u0012\u0004\u0012\u00020\"0m¢\u0006\u0004\bq\u0010rJ\r\u0010s\u001a\u00020\"¢\u0006\u0004\bs\u0010$J\u0017\u0010t\u001a\u0004\u0018\u00010Q2\u0006\u0010G\u001a\u00020-¢\u0006\u0004\bt\u0010SJ\r\u0010v\u001a\u00020u¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0004\bx\u0010IJ\u001f\u0010{\u001a\u00020\"2\u0006\u0010y\u001a\u00020-2\b\b\u0002\u0010z\u001a\u00020&¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020\"¢\u0006\u0004\b}\u0010$J\r\u0010~\u001a\u00020&¢\u0006\u0004\b~\u0010(J\r\u0010\u007f\u001a\u00020\"¢\u0006\u0004\b\u007f\u0010$J\u0017\u0010\u0080\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b\u0080\u0001\u0010IJ+\u0010\u0084\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0083\u0001\u001a\u00020&¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001f\u0010\u0086\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-¢\u0006\u0005\b\u0086\u0001\u0010XJ\u0017\u0010\u0087\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b\u0087\u0001\u0010IJ<\u0010\u008c\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0016\u0010\u0089\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020&\u0018\u00010m2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JD\u0010\u008e\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-2\u0016\u0010\u0089\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020&\u0018\u00010m2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J$\u0010\u0091\u0001\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010-2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010-¢\u0006\u0005\b\u0091\u0001\u0010XJ\u000f\u0010\u0092\u0001\u001a\u00020\"¢\u0006\u0005\b\u0092\u0001\u0010$J\u0017\u0010\u0093\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b\u0093\u0001\u0010IJ\u0017\u0010\u0094\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b\u0094\u0001\u0010IJ\u001f\u0010\u0095\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0006\u0010y\u001a\u00020-¢\u0006\u0005\b\u0095\u0001\u0010XJ\u000f\u0010\u0096\u0001\u001a\u00020\"¢\u0006\u0005\b\u0096\u0001\u0010$J\u000f\u0010\u0097\u0001\u001a\u00020\"¢\u0006\u0005\b\u0097\u0001\u0010$J\u000f\u0010\u0098\u0001\u001a\u00020\"¢\u0006\u0005\b\u0098\u0001\u0010$J\u001a\u0010\u009b\u0001\u001a\u00020\"2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020\"¢\u0006\u0005\b\u009d\u0001\u0010$J\u000f\u0010\u009e\u0001\u001a\u00020\"¢\u0006\u0005\b\u009e\u0001\u0010$J\u000f\u0010\u009f\u0001\u001a\u00020\"¢\u0006\u0005\b\u009f\u0001\u0010$J \u0010¡\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-2\u0007\u0010 \u0001\u001a\u00020&¢\u0006\u0005\b¡\u0001\u0010|J\u0017\u0010¢\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b¢\u0001\u0010IJ\u0017\u0010£\u0001\u001a\u00020\"2\u0006\u0010G\u001a\u00020-¢\u0006\u0005\b£\u0001\u0010IJ\u000f\u0010¤\u0001\u001a\u00020\"¢\u0006\u0005\b¤\u0001\u0010$J#\u0010¥\u0001\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010-2\b\u0010y\u001a\u0004\u0018\u00010-¢\u0006\u0005\b¥\u0001\u0010XJ\u0019\u0010¦\u0001\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010-¢\u0006\u0005\b¦\u0001\u0010IJ\u0019\u0010§\u0001\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010-¢\u0006\u0005\b§\u0001\u0010IJ\u000f\u0010¨\u0001\u001a\u00020\"¢\u0006\u0005\b¨\u0001\u0010$J\u0019\u0010©\u0001\u001a\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010-¢\u0006\u0005\b©\u0001\u0010IJ\u0011\u0010«\u0001\u001a\u00030ª\u0001¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020\"H\u0014¢\u0006\u0005\b\u00ad\u0001\u0010$J\u000f\u0010®\u0001\u001a\u00020\"¢\u0006\u0005\b®\u0001\u0010$J\u000f\u0010¯\u0001\u001a\u00020\"¢\u0006\u0005\b¯\u0001\u0010$R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R*\u0010Ì\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ç\u00010n0Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Ð\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Í\u00010n0Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010É\u0001\u001a\u0006\bÏ\u0001\u0010Ë\u0001R0\u0010Ô\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Q0Ñ\u00010n0Æ\u00018\u0006¢\u0006\u0010\n\u0006\bÒ\u0001\u0010É\u0001\u001a\u0006\bÓ\u0001\u0010Ë\u0001R\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R7\u0010â\u0001\u001a\"\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030Þ\u00010Ý\u0001j\u0010\u0012\u0004\u0012\u00020-\u0012\u0005\u0012\u00030Þ\u0001`ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u0018\u0010æ\u0001\u001a\u00030ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0018\u0010ê\u0001\u001a\u00030ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R-\u0010ï\u0001\u001a\u0004\u0018\u00010]2\t\u0010ë\u0001\u001a\u0004\u0018\u00010]8\u0002@BX\u0082\u000e¢\u0006\u000f\n\u0006\bì\u0001\u0010í\u0001\"\u0005\bî\u0001\u0010jR.\u0010ô\u0001\u001a\u0004\u0018\u00010c2\t\u0010ë\u0001\u001a\u0004\u0018\u00010c8\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R)\u0010ù\u0001\u001a\u0014\u0012\u0004\u0012\u00020Q0õ\u0001j\t\u0012\u0004\u0012\u00020Q`ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001b\u0010ü\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0018\u0010\u0082\u0002\u001a\u00030ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010ÿ\u0001R\u001e\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030Ç\u00010n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R$\u0010\u0087\u0002\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020Q0Ñ\u00010n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0084\u0002R+\u0010\u008a\u0002\u001a\u0016\u0012\u0005\u0012\u00030\u0088\u00020õ\u0001j\n\u0012\u0005\u0012\u00030\u0088\u0002`ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010ø\u0001R\u001c\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002¨\u0006\u0090\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;", "LM5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LF5/f;", "localization", "La1/a;", "settingsManager", "LO0/a;", "privateBrowserManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LC/d;", "extensionsManager", "LK0/a;", "plusManager", "LI0/d;", "outboundProxyManager", "LT0/g;", "protectionManager", "Lm3/e;", "bus", "Lv2/A;", "suggestionProvider", "Lm3/N;", "threading", "Lq4/a;", "fsAdapter", "LJ3/t;", "eventsManager", "LX3/c;", "jsonSerializer", "<init>", "(Landroid/content/Context;LF5/f;La1/a;LO0/a;Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;LI0/d;LT0/g;Lm3/e;Lv2/A;Lm3/N;Lq4/a;LJ3/t;LX3/c;)V", "Le7/E;", "J0", "()V", "W", "", "s0", "()Z", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "G0", "(Le4/b;)V", "", "rule", "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;", "strategy", "C0", "(Ljava/lang/String;Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;)V", "LT0/i;", "stateInfo", "F0", "(LT0/i;)V", "LN0/l;", "E0", "(LN0/l;)V", "S0", "userRule", "normalizationStrategy", "B0", "g0", "T", "Ln0/d;", "protectionFunctionalityState", "LI0/d$b$a;", "paramsFromOutboundProxy", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "f0", "(Ln0/d;LI0/d$b$a;)Lcom/adguard/corelibs/network/OutboundProxyConfig;", "sessionId", "Z0", "(Ljava/lang/String;)V", "sessionIdToBeClosed", "y0", "A0", "v0", "(Ljava/lang/String;)Z", "w0", "u0", "Ls1/d;", "b1", "(Ljava/lang/String;)Ls1/d;", "h0", "c1", "R", "x0", "(Ljava/lang/String;Ljava/lang/String;)V", "clearSensitiveData", "Z", "(Z)V", "W0", "LK2/b;", "d0", "(Ln0/d;)LK2/b;", "m0", "()LK2/b;", "browserProtectionConfiguration", "Lcom/adguard/corelibs/proxy/ProxyFilter;", "l0", "(LK2/b;)Lcom/adguard/corelibs/proxy/ProxyFilter;", "e0", "r0", "(Ln0/d;)Z", "R0", "(LK2/b;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifeCycleOwner", "Lkotlin/Function1;", "LC5/b;", "LK2/h;", "observer", "D0", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function1;)V", "V0", "n0", "", "o0", "()I", "c0", "input", "externalLink", "N0", "(Ljava/lang/String;Z)V", "f1", "Q", "I0", "Y0", "Landroid/webkit/WebView;", "webView", "enabled", "h1", "(Ljava/lang/String;Landroid/webkit/WebView;Z)V", "t0", "X", "Lv2/p;", "browserDialogListener", "Lv2/l;", "fullscreenEventListener", "l1", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V", "U0", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V", "searchQuery", "X0", "T0", "L0", "a1", "Q0", "P0", "U", "V", "", "splashScreenStartTime", "a0", "(J)V", "M0", "Y", "m1", "openedFromExternalLink", "b0", "n1", "o1", "K0", "k1", "d1", "g1", "q0", "S", "Lcom/adguard/android/storage/Theme;", "p0", "()Lcom/adguard/android/storage/Theme;", "onCleared", "H0", "e1", "b", "Landroid/content/Context;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "LO0/a;", "e", "Lcom/adguard/android/management/filtering/a;", "f", "LC/d;", "g", "LK0/a;", "h", "LI0/d;", IntegerTokenConverter.CONVERTER_KEY, "LT0/g;", "j", "Lm3/e;", "k", "Lv2/A;", "l", "Lm3/N;", "Lg5/l;", "Lcom/adguard/android/ui/viewmodel/browser/a;", "m", "Lg5/l;", "i0", "()Lg5/l;", "browserNavigationLiveData", "LK2/a;", "n", "j0", "homeFragmentConfigurationLiveData", "", "o", "k0", "openedTabsLiveData", "Lv2/c;", "p", "Lv2/c;", "browserEngine", "LK2/c;", "q", "LK2/c;", "homeTabAssistant", "Ljava/util/HashMap;", "LK2/g;", "Lkotlin/collections/HashMap;", "r", "Ljava/util/HashMap;", "tabsAssistants", "LU0/a;", "s", "LU0/a;", "filteringConfigurationAssistant", "LU0/b;", "t", "LU0/b;", "outboundProxyConfigProvider", "value", "u", "LK2/b;", "i1", "protectionConfiguration", "v", "Lcom/adguard/corelibs/proxy/ProxyFilter;", "j1", "(Lcom/adguard/corelibs/proxy/ProxyFilter;)V", "proxyFilter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "w", "Ljava/util/ArrayList;", "openedTabs", "x", "Ls1/d;", "selectedTab", "Lm3/L;", "y", "Lm3/L;", "singleThreadForTabs", "z", "singleThread", "A", "LC5/b;", "browserNavigationHolder", "B", "tabsHolder", "Lp3/a;", "C", "subscriptions", "Lm3/H;", "D", "Lm3/H;", "pendingDeleteTaskId", "E", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
@SuppressLint({"StaticFieldLeak"})
public final class BrowserViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: F */
    public static final AsyncLoggerDecorator f24784F = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(BrowserViewModel.class)));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final OptionalHolder<BrowserNavigationStrategy> browserNavigationHolder;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final OptionalHolder<List<Tab>> tabsHolder;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public ScheduledWork pendingDeleteTaskId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SuggestionProvider suggestionProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<BrowserNavigationStrategy>> browserNavigationLiveData;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> homeFragmentConfigurationLiveData;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<List<Tab>>> openedTabsLiveData;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final BrowserEngine browserEngine;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final HomeTabAssistant homeTabAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final HashMap<String, TabAssistant> tabsAssistants;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final FilteringConfigProvider filteringConfigurationAssistant;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final OutboundProxyConfigProvider outboundProxyConfigProvider;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public BrowserProtectionConfiguration protectionConfiguration;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ProxyFilter proxyFilter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final ArrayList<Tab> openedTabs;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Tab selectedTab;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForTabs;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$A */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6650A extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24814e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24815i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6650A(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24814e = str;
            this.f24815i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open tab for session " + this.f24814e + "' received");
            this.f24815i.m23578h0();
            this.f24815i.m23602x0(this.f24814e, null);
            BrowserViewModel.f24784F.debug("Request 'open tab for session " + this.f24814e + "' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$B */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6651B extends Lambda implements InterfaceC10177a<Unit> {
        public C6651B() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open home screen' received");
            BrowserViewModel.this.m23578h0();
            BrowserViewModel.this.m23556W();
            BrowserViewModel.m23530z0(BrowserViewModel.this, null, 1, null);
            BrowserViewModel.f24784F.debug("Request 'open home screen' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$C */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6652C extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24817e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24818i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f24819j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6652C(String str, BrowserViewModel browserViewModel, boolean z9) {
            super(0);
            this.f24817e = str;
            this.f24818i = browserViewModel;
            this.f24819j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open new tab for input " + this.f24817e + "' received");
            this.f24818i.m23578h0();
            this.f24818i.m23556W();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            Tab tab = new Tab(strValueOf, "", null, null, null, false, false, null, null, false);
            this.f24818i.tabsAssistants.put(strValueOf, new TabAssistant(this.f24818i.context, tab, strValueOf, this.f24818i.privateBrowserManager, this.f24818i.browserEngine, this.f24818i.suggestionProvider, this.f24818i.threading));
            this.f24818i.openedTabs.add(tab);
            this.f24818i.selectedTab = tab;
            this.f24818i.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.OpenNewTab(strValueOf, this.f24817e, this.f24819j));
            this.f24818i.m23580i0().postValue(this.f24818i.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Request 'open new tab for input " + this.f24817e + "' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$D */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6653D extends Lambda implements InterfaceC10177a<Unit> {
        public C6653D() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open tabs' received");
            BrowserViewModel.this.m23578h0();
            BrowserViewModel.this.browserNavigationHolder.m1367e(BrowserNavigationStrategy.k.f24918a);
            BrowserViewModel.this.m23580i0().postValue(BrowserViewModel.this.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Request 'open tabs' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$E */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6654E extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24821e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24822i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BrowserViewModel f24823j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6654E(String str, String str2, BrowserViewModel browserViewModel) {
            super(0);
            this.f24821e = str;
            this.f24822i = str2;
            this.f24823j = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open saved session with sessionId " + this.f24821e + " and input " + this.f24822i + " or open existing tab' received");
            this.f24823j.m23578h0();
            this.f24823j.m23556W();
            Tab tab = this.f24823j.selectedTab;
            if (Intrinsics3.m34262b(tab != null ? tab.getSessionId() : null, this.f24821e)) {
                this.f24823j.m23602x0(this.f24821e, null);
                BrowserViewModel.f24784F.debug("Request 'open saved session with sessionId " + this.f24821e + " and input " + this.f24822i + " or open existing tab' processed: already opened tab");
                return;
            }
            Tab tab2 = new Tab(this.f24821e, this.f24822i, null, null, null, false, false, null, null, false);
            this.f24823j.tabsAssistants.put(this.f24821e, new TabAssistant(this.f24823j.context, tab2, this.f24821e, this.f24823j.privateBrowserManager, this.f24823j.browserEngine, this.f24823j.suggestionProvider, this.f24823j.threading));
            this.f24823j.openedTabs.add(tab2);
            this.f24823j.selectedTab = tab2;
            this.f24823j.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.OpenNewTab(this.f24821e, this.f24822i, false, 4, null));
            this.f24823j.m23580i0().postValue(this.f24823j.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Request 'open saved session with sessionId " + this.f24821e + " and input " + this.f24822i + " or open existing tab' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$F */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6655F extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C6655F(Object obj) {
            super(1, obj, AsyncLoggerDecorator.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23604b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AsyncLoggerDecorator) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m23604b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6656G extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserProtectionConfiguration f24825i;

        /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$G$a */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BrowserProtectionConfiguration f24826e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BrowserProtectionConfiguration browserProtectionConfiguration) {
                super(0);
                this.f24826e = browserProtectionConfiguration;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Protection functionality state", String.valueOf(this.f24826e.getProtectionFunctionalityState()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6656G(BrowserProtectionConfiguration browserProtectionConfiguration) {
            super(1);
            this.f24825i = browserProtectionConfiguration;
        }

        /* JADX INFO: renamed from: a */
        public final void m23605a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Browser Protection Configurations");
            tablePrinter.m11784e();
            BrowserViewModel.this.filteringConfigurationAssistant.m11724g(tablePrinter, this.f24825i.getParamsFromFiltering());
            tablePrinter.m11784e();
            BrowserViewModel.this.filteringConfigurationAssistant.m11722e(tablePrinter, this.f24825i.getParamsFromExtensions());
            tablePrinter.m11784e();
            BrowserViewModel.this.outboundProxyConfigProvider.m11730b(tablePrinter, this.f24825i.getParamsFromOutboundProxy());
            tablePrinter.m11784e();
            tablePrinter.m11788i(new a(this.f24825i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m23605a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$H */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6657H extends Lambda implements InterfaceC10177a<Unit> {
        public C6657H() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeTabAssistant homeTabAssistant = BrowserViewModel.this.homeTabAssistant;
            ArrayList arrayList = BrowserViewModel.this.openedTabs;
            int i10 = 0;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if ((!((Tab) it.next()).getPendingDelete()) && (i10 = i10 + 1) < 0) {
                        Collections4.m28633v();
                    }
                }
            }
            homeTabAssistant.m7098v(i10);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$I */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6658I extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24829i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24830j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<PrivateBrowserDialog, Boolean> f24831k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FullscreenEventListener f24832l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6658I(String str, String str2, Function1<? super PrivateBrowserDialog, Boolean> function1, FullscreenEventListener fullscreenEventListener) {
            super(0);
            this.f24829i = str;
            this.f24830j = str2;
            this.f24831k = function1;
            this.f24832l = fullscreenEventListener;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserProtectionConfiguration browserProtectionConfigurationM23588m0 = BrowserViewModel.this.m23588m0();
            ProxyFilter proxyFilterM23586l0 = BrowserViewModel.this.m23586l0(browserProtectionConfigurationM23588m0);
            OutboundProxyConfig outboundProxyConfigM23574f0 = BrowserViewModel.this.m23574f0(browserProtectionConfigurationM23588m0.getProtectionFunctionalityState(), browserProtectionConfigurationM23588m0.getParamsFromOutboundProxy());
            TabAssistant tabAssistant = (TabAssistant) BrowserViewModel.this.tabsAssistants.get(this.f24829i);
            if (tabAssistant != null) {
                ArrayList arrayList = BrowserViewModel.this.openedTabs;
                int i10 = 0;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if ((!((Tab) it.next()).getPendingDelete()) && (i10 = i10 + 1) < 0) {
                            Collections4.m28633v();
                        }
                    }
                }
                tabAssistant.m7139P(proxyFilterM23586l0, outboundProxyConfigM23574f0, i10, this.f24830j, BrowserViewModel.this.m23597s0(), this.f24831k, this.f24832l);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$J */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6659J extends Lambda implements InterfaceC10177a<Unit> {
        public C6659J() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23557W0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$K */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6660K extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24834e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24835i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24836j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6660K(String str, BrowserViewModel browserViewModel, String str2) {
            super(0);
            this.f24834e = str;
            this.f24835i = browserViewModel;
            this.f24836j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f24834e == null) {
                this.f24835i.homeTabAssistant.m7108j(this.f24836j);
                return;
            }
            TabAssistant tabAssistant = (TabAssistant) this.f24835i.tabsAssistants.get(this.f24834e);
            if (tabAssistant != null) {
                tabAssistant.m7108j(this.f24836j);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$L */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6661L extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24838i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6661L(String str) {
            super(0);
            this.f24838i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant tabAssistant = (TabAssistant) BrowserViewModel.this.tabsAssistants.get(this.f24838i);
            if (tabAssistant != null) {
                tabAssistant.m7136M();
                return;
            }
            BrowserViewModel.f24784F.debug("Failed to get tab assistant for session=" + this.f24838i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$M */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6662M extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24839e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24840i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6662M(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24839e = str;
            this.f24840i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'reconfiguration session " + this.f24839e + "' received");
            TabAssistant tabAssistant = (TabAssistant) this.f24840i.tabsAssistants.get(this.f24839e);
            if (tabAssistant != null) {
                tabAssistant.m7135L(this.f24840i.m23597s0());
            }
            BrowserViewModel.f24784F.debug("Request 'reconfiguration session " + this.f24839e + "' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$N */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6663N implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f24841a;

        public C6663N(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f24841a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f24841a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f24841a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$O */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6664O extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$O$a */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ BrowserViewModel f24843e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(BrowserViewModel browserViewModel) {
                super(0);
                this.f24843e = browserViewModel;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f24843e.m23578h0();
            }
        }

        public C6664O() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.singleThreadForTabs.mo34931d(new a(BrowserViewModel.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$P */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6665P extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24844e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24845i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6665P(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24844e = str;
            this.f24845i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = this.f24844e == null ? this.f24845i.homeTabAssistant : (SearchAndSuggestionsAssistant) this.f24845i.tabsAssistants.get(this.f24844e);
            if (searchAndSuggestionsAssistant != null) {
                searchAndSuggestionsAssistant.m7111o();
                return;
            }
            BrowserViewModel.f24784F.warn("Cannot find assistant for session " + this.f24844e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Q */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6666Q extends Lambda implements InterfaceC10177a<Unit> {
        public C6666Q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.privateBrowserManager.mo9096v7(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$R */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6667R extends Lambda implements InterfaceC10177a<Unit> {
        public C6667R() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.privateBrowserManager.mo9084Ia(false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$S */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6668S extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24848e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24849i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6668S(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24848e = str;
            this.f24849i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = this.f24848e == null ? this.f24849i.homeTabAssistant : (SearchAndSuggestionsAssistant) this.f24849i.tabsAssistants.get(this.f24848e);
            if (searchAndSuggestionsAssistant != null) {
                searchAndSuggestionsAssistant.m7112p();
                return;
            }
            BrowserViewModel.f24784F.warn("Cannot find assistant for session " + this.f24848e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$T */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6669T extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24851i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ WebView f24852j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f24853k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6669T(String str, WebView webView, boolean z9) {
            super(0);
            this.f24851i = str;
            this.f24852j = webView;
            this.f24853k = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant tabAssistant = (TabAssistant) BrowserViewModel.this.tabsAssistants.get(this.f24851i);
            if (tabAssistant == null) {
                BrowserViewModel.f24784F.debug("Failed to get tab assistant for session=" + this.f24851i);
                return;
            }
            String strM7138O = tabAssistant.m7138O(this.f24852j, this.f24853k);
            if (strM7138O == null) {
                tabAssistant.m7136M();
                BrowserViewModel.f24784F.debug("Failed to set filtering state enabled to " + this.f24853k + " for sessionId " + this.f24851i);
                return;
            }
            List<String> listMo16515a = BrowserViewModel.this.filteringManager.mo16515a();
            List<String> listMo16525c = BrowserViewModel.this.filteringManager.mo16525c();
            boolean zContains = listMo16515a.contains(strM7138O);
            if (zContains && this.f24853k) {
                BrowserViewModel.this.m23533C0(strM7138O, EnumC6679e.Remove);
                BrowserViewModel.this.filteringManager.mo16537g3(strM7138O);
                BrowserViewModel.f24784F.debug("Enable web filtering, filtering rule " + strM7138O + " should be removed from user rules");
            } else if (zContains && !this.f24853k && listMo16525c.contains(strM7138O)) {
                BrowserViewModel.this.m23533C0(strM7138O, EnumC6679e.Add);
                BrowserViewModel.this.filteringManager.mo16473E1(strM7138O);
                BrowserViewModel.f24784F.debug("Disable web filtering, filtering rule " + strM7138O + " already exists but disabled");
            } else if (zContains || this.f24853k) {
                BrowserViewModel.f24784F.debug("Filtering rule " + strM7138O + " already not exists in all user rules, do nothing");
            } else {
                BrowserViewModel.this.m23533C0(strM7138O, EnumC6679e.Add);
                BrowserViewModel.this.filteringManager.mo16541h0(strM7138O);
                BrowserViewModel.f24784F.debug("Disable web filtering, filtering rule " + strM7138O + " should be added to user rules");
            }
            tabAssistant.m7136M();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$U */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6670U extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24854e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24855i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24856j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6670U(String str, BrowserViewModel browserViewModel, String str2) {
            super(0);
            this.f24854e = str;
            this.f24855i = browserViewModel;
            this.f24856j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SearchAndSuggestionsAssistant searchAndSuggestionsAssistant = this.f24854e == null ? this.f24855i.homeTabAssistant : (SearchAndSuggestionsAssistant) this.f24855i.tabsAssistants.get(this.f24854e);
            if (searchAndSuggestionsAssistant != null) {
                searchAndSuggestionsAssistant.m7113q(this.f24856j);
                return;
            }
            BrowserViewModel.f24784F.warn("Cannot find assistant for session " + this.f24854e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$V */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6671V extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24858i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<PrivateBrowserDialog, Boolean> f24859j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FullscreenEventListener f24860k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6671V(String str, Function1<? super PrivateBrowserDialog, Boolean> function1, FullscreenEventListener fullscreenEventListener) {
            super(0);
            this.f24858i = str;
            this.f24859j = function1;
            this.f24860k = fullscreenEventListener;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.browserEngine.m39169m(this.f24858i, this.f24859j, this.f24860k);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$W */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6672W extends Lambda implements InterfaceC10177a<Unit> {
        public C6672W() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'show clear data dialog' received");
            BrowserViewModel.this.browserNavigationHolder.m1367e(BrowserNavigationStrategy.n.f24921a);
            BrowserViewModel.this.m23580i0().postValue(BrowserViewModel.this.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Request 'show clear data dialog' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$X */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6673X extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24862e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24863i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6673X(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24862e = str;
            this.f24863i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'undo close tab for session " + this.f24862e + "' received");
            Tab tabM23567b1 = this.f24863i.m23567b1(this.f24862e);
            if (tabM23567b1 == null) {
                return;
            }
            this.f24863i.selectedTab = tabM23567b1;
            this.f24863i.browserEngine.m39167k(tabM23567b1.getSessionId());
            this.f24863i.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.RestoreTab(this.f24862e));
            this.f24863i.m23580i0().postValue(this.f24863i.browserNavigationHolder);
            this.f24863i.m23557W0();
            BrowserViewModel.f24784F.debug("Request 'undo close tab for session " + this.f24862e + "' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$Y */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6674Y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24864e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24865i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6674Y(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24864e = str;
            this.f24865i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'undo close tab in list for session " + this.f24864e + "' received");
            if (this.f24865i.m23567b1(this.f24864e) == null) {
                return;
            }
            this.f24865i.m23557W0();
            BrowserViewModel.f24784F.debug("Request 'undo close tab in list for session " + this.f24864e + "' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$a */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6675a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public C6675a(Object obj) {
            super(1, obj, BrowserViewModel.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23606b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BrowserViewModel) this.receiver).m23495G0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m23606b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$b */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6676b extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public C6676b(Object obj) {
            super(1, obj, BrowserViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23607b(PlusStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BrowserViewModel) this.receiver).m23492E0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m23607b(plusStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$c */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6677c extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public C6677c(Object obj) {
            super(1, obj, BrowserViewModel.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23608b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((BrowserViewModel) this.receiver).m23535F0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m23608b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$e;", "", "<init>", "(Ljava/lang/String;I)V", "Add", "Remove", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6679e {
        Add,
        Remove;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6679e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$f */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6680f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24866a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f24867b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f24868c;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.Dark.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.Light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Theme.System.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Theme.SystemDynamic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24866a = iArr;
            int[] iArr2 = new int[StorageKey2.values().length];
            try {
                iArr2[StorageKey2.BackgroundActivityCardShouldBeShown.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[StorageKey2.PrivateBrowserOnboardingShouldBeShown.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[StorageKey2.HiddenHomeCards.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[StorageKey2.ApplicableHomeCardIds.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[StorageKey2.ShownHomeStoryCards.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[StorageKey2.LogLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[StorageKey2.WebmasterId.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[StorageKey2.CouponId.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[StorageKey2.PrivacyPolicy.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[StorageKey2.AutomaticCrashReporting.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[StorageKey2.TechnicalAndInteractionData.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[StorageKey2.OnboardingFirstShown.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[StorageKey2.OnboardingSecondShown.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[StorageKey2.ProtectionHasBeenStartedOnce.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[StorageKey2.UserEmail.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[StorageKey2.AutoStart.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[StorageKey2.LastTimeProtectionEnabled.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[StorageKey2.HighContrastTheme.ordinal()] = 18;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[StorageKey2.Theme.ordinal()] = 19;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[StorageKey2.TVTheme.ordinal()] = 20;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[StorageKey2.AutomationEnabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[StorageKey2.AutomationPinCode.ordinal()] = 22;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[StorageKey2.WatchdogPeriod.ordinal()] = 23;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[StorageKey2.WatchdogEnabled.ordinal()] = 24;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[StorageKey2.PostQuantumCryptographyEnabled.ordinal()] = 25;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[StorageKey2.BatteryStatistics.ordinal()] = 26;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[StorageKey2.PauseProtectionDuration.ordinal()] = 27;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[StorageKey2.EnableSamsungPayDetection.ordinal()] = 28;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[StorageKey2.ShownAppConflictNotifications.ordinal()] = 29;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[StorageKey2.LanguageCode.ordinal()] = 30;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[StorageKey2.WidgetAlpha.ordinal()] = 31;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[StorageKey2.SelectedStatisticsDatePeriod.ordinal()] = 32;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr2[StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen.ordinal()] = 33;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr2[StorageKey2.SelectedStatisticsSortedByForApplications.ordinal()] = 34;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[StorageKey2.SelectedStatisticsSortedByForCompanies.ordinal()] = 35;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen.ordinal()] = 36;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr2[StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen.ordinal()] = 37;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr2[StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen.ordinal()] = 38;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr2[StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen.ordinal()] = 39;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr2[StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen.ordinal()] = 40;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr2[StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen.ordinal()] = 41;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr2[StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen.ordinal()] = 42;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr2[StorageKey2.ForeverDismissedHttpsFilteringCard.ordinal()] = 43;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr2[StorageKey2.IntegrationDialogWasShown.ordinal()] = 44;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr2[StorageKey2.ExitDialogShouldBeShown.ordinal()] = 45;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr2[StorageKey2.PromoNotification.ordinal()] = 46;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr2[StorageKey2.LicenseExpirationNotification.ordinal()] = 47;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr2[StorageKey2.TrialExpirationNotification.ordinal()] = 48;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr2[StorageKey2.CallToBuyLicenseNotification.ordinal()] = 49;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr2[StorageKey2.OutboundProxyAllowToFilterDnsRequests.ordinal()] = 50;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr2[StorageKey2.AutoUpdatePeriod.ordinal()] = 51;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr2[StorageKey2.AutoUpdateEnabled.ordinal()] = 52;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr2[StorageKey2.UpdateNotificationShowsCount.ordinal()] = 53;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr2[StorageKey2.UpdateViaWiFiOnly.ordinal()] = 54;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr2[StorageKey2.UpdateChannel.ordinal()] = 55;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr2[StorageKey2.DeveloperName.ordinal()] = 56;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr2[StorageKey2.FilterRequestsTypes.ordinal()] = 57;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr2[StorageKey2.FilterRequestsOrigins.ordinal()] = 58;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr2[StorageKey2.FilterEventTypes.ordinal()] = 59;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr2[StorageKey2.FilterResourceTypes.ordinal()] = 60;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr2[StorageKey2.FilterApps.ordinal()] = 61;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr2[StorageKey2.FilterCompanies.ordinal()] = 62;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr2[StorageKey2.ShowUniqueUrlsOnly.ordinal()] = 63;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr2[StorageKey2.BrowsingSecurityRecommendedUpdateTime.ordinal()] = 64;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr2[StorageKey2.CRLiteRecommendedUpdateTime.ordinal()] = 65;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr2[StorageKey2.PreferredServersByUser.ordinal()] = 66;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr2[StorageKey2.IntegrationEnabled.ordinal()] = 67;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr2[StorageKey2.RemovedHtmlLogEnabled.ordinal()] = 68;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr2[StorageKey2.ScriptletsDebuggingEnabled.ordinal()] = 69;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr2[StorageKey2.WhatsNewDialogShownLastVersion.ordinal()] = 70;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr2[StorageKey2.EnableUpstreamsValidation.ordinal()] = 71;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr2[StorageKey2.ProcessedFiltersUpdatesProblemsSnacks.ordinal()] = 72;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr2[StorageKey2.ShowDeveloperToolsOnHomeScreen.ordinal()] = 73;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr2[StorageKey2.DisableYoutubePlayer.ordinal()] = 74;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr2[StorageKey2.AnnoyanceFilterIdsWithConsentApproved.ordinal()] = 75;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr2[StorageKey2.SynchronizationLastTime.ordinal()] = 76;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr2[StorageKey2.LocalizationUpdateCounter.ordinal()] = 77;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr2[StorageKey2.DnsLocalizationUpdateCounter.ordinal()] = 78;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr2[StorageKey2.BrowserDefaultDialogWasShown.ordinal()] = 79;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr2[StorageKey2.SearchSuggestionsEnabled.ordinal()] = 80;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr2[StorageKey2.EnabledSearchSuggestionsDialogWasShown.ordinal()] = 81;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr2[StorageKey2.CreateShortcutDialogWasShown.ordinal()] = 82;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr2[StorageKey2.CountOfOpeningPrivateBrowser.ordinal()] = 83;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr2[StorageKey2.CanShowCreateShortcutXiaomiDialog.ordinal()] = 84;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr2[StorageKey2.VpnRevocationRecoveryDelay.ordinal()] = 85;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr2[StorageKey2.VpnRevocationRecoveryRescheduleDelay.ordinal()] = 86;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr2[StorageKey2.FirewallEnabled.ordinal()] = 87;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr2[StorageKey2.FirewallGlobalRuleEnabled.ordinal()] = 88;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr2[StorageKey2.FirewallCustomRulesEnabled.ordinal()] = 89;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr2[StorageKey2.FirewallGlobalRule.ordinal()] = 90;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr2[StorageKey2.FirewallNotificationsEnabled.ordinal()] = 91;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr2[StorageKey2.FirewallCustomRules.ordinal()] = 92;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr2[StorageKey2.FirewallNotificationRules.ordinal()] = 93;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr2[StorageKey2.ReconfigureAutoProxyOnNetworkChange.ordinal()] = 94;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr2[StorageKey2.ShowToastAfterProtectionRestart.ordinal()] = 95;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr2[StorageKey2.ProxyPort.ordinal()] = 96;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr2[StorageKey2.RoutingMode.ordinal()] = 97;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr2[StorageKey2.WritePcap.ordinal()] = 98;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr2[StorageKey2.FilteringPermissionsList.ordinal()] = 99;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr2[StorageKey2.CertKeyPairInPem.ordinal()] = 100;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr2[StorageKey2.SecondaryCertKeyPairInPem.ordinal()] = 101;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr2[StorageKey2.FilterWithEvCertificate.ordinal()] = 102;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr2[StorageKey2.HttpsFilteringMode.ordinal()] = 103;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr2[StorageKey2.HttpsAllowlistEnabled.ordinal()] = 104;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr2[StorageKey2.HttpsBlocklistEnabled.ordinal()] = 105;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr2[StorageKey2.HttpsAllowList.ordinal()] = 106;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr2[StorageKey2.HttpsBlockList.ordinal()] = 107;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr2[StorageKey2.DisabledHttpsBlocklistRules.ordinal()] = 108;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                iArr2[StorageKey2.ExcludedSubdomainsHttpsAllowlistRules.ordinal()] = 109;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                iArr2[StorageKey2.ExcludedSubdomainsHttpsBlocklistRules.ordinal()] = 110;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                iArr2[StorageKey2.DeletedHttpsAllowlistDefaultRules.ordinal()] = 111;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                iArr2[StorageKey2.DisabledHttpsAllowlistDefaultRules.ordinal()] = 112;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                iArr2[StorageKey2.HttpsAllowlistCustomRules.ordinal()] = 113;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                iArr2[StorageKey2.DisabledHttpsAllowlistCustomRules.ordinal()] = 114;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                iArr2[StorageKey2.PortRanges.ordinal()] = 115;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                iArr2[StorageKey2.ExcludedPackagesAndUids.ordinal()] = 116;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                iArr2[StorageKey2.QuicBypassPackages.ordinal()] = 117;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                iArr2[StorageKey2.Mtu.ordinal()] = 118;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                iArr2[StorageKey2.IPv4Address.ordinal()] = 119;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                iArr2[StorageKey2.ExcludedIPv4Routes.ordinal()] = 120;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                iArr2[StorageKey2.IncludeGateway.ordinal()] = 121;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                iArr2[StorageKey2.ForceIPv4DefaultRoute.ordinal()] = 122;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                iArr2[StorageKey2.ForceIPv4ComplexRoute.ordinal()] = 123;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                iArr2[StorageKey2.IPv6Address.ordinal()] = 124;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                iArr2[StorageKey2.IPv6FilteringEnabled.ordinal()] = 125;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                iArr2[StorageKey2.ExcludedIPv6Routes.ordinal()] = 126;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                iArr2[StorageKey2.TcpKeepAliveProbes.ordinal()] = 127;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                iArr2[StorageKey2.TcpKeepAliveIdleTimeSeconds.ordinal()] = 128;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                iArr2[StorageKey2.TcpKeepAliveTimeoutSeconds.ordinal()] = 129;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                iArr2[StorageKey2.DnsEnabled.ordinal()] = 130;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                iArr2[StorageKey2.DnsFilteringEnabled.ordinal()] = 131;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                iArr2[StorageKey2.SelectedDnsServerId.ordinal()] = 132;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                iArr2[StorageKey2.CustomDnsServers.ordinal()] = 133;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                iArr2[StorageKey2.DnsFallbackUpstreamsType.ordinal()] = 134;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                iArr2[StorageKey2.DnsFallbackUpstreams.ordinal()] = 135;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                iArr2[StorageKey2.DnsBootstrapUpstreamsType.ordinal()] = 136;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                iArr2[StorageKey2.DnsBootstrapUpstreams.ordinal()] = 137;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                iArr2[StorageKey2.DnsFallbackDomains.ordinal()] = 138;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                iArr2[StorageKey2.FilterSecureDnsEnabled.ordinal()] = 139;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                iArr2[StorageKey2.FilterSecureDnsType.ordinal()] = 140;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                iArr2[StorageKey2.EnableECH.ordinal()] = 141;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                iArr2[StorageKey2.Http3FilteringEnabled.ordinal()] = 142;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                iArr2[StorageKey2.EnableOSCP.ordinal()] = 143;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                iArr2[StorageKey2.DnsDetectSearchDomains.ordinal()] = 144;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                iArr2[StorageKey2.DnsAdBlockingRulesBlockingType.ordinal()] = 145;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                iArr2[StorageKey2.DnsHostsRulesBlockingType.ordinal()] = 146;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                iArr2[StorageKey2.DnsRequestTimeout.ordinal()] = 147;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                iArr2[StorageKey2.DnsFiltersList.ordinal()] = 148;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                iArr2[StorageKey2.DnsFiltersMeta.ordinal()] = 149;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                iArr2[StorageKey2.DnsUserFilterEnabled.ordinal()] = 150;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                iArr2[StorageKey2.DnsUserRules.ordinal()] = 151;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                iArr2[StorageKey2.DnsBlockedResponseTtlSecs.ordinal()] = 152;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                iArr2[StorageKey2.DnsCustomBlockingIpv4.ordinal()] = 153;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                iArr2[StorageKey2.DnsCustomBlockingIpv6.ordinal()] = 154;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                iArr2[StorageKey2.DnsCacheSize.ordinal()] = 155;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                iArr2[StorageKey2.DnsBlockEch.ordinal()] = 156;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                iArr2[StorageKey2.DnsOutboundProxyAutomaticUpstreams.ordinal()] = 157;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                iArr2[StorageKey2.TryHttp3ForDoH.ordinal()] = 158;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                iArr2[StorageKey2.EnableServfailOnUpstreamsFailure.ordinal()] = 159;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                iArr2[StorageKey2.EnableFallbackForNonFallbackDomains.ordinal()] = 160;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                iArr2[StorageKey2.DisabledDnsUserRules.ordinal()] = 161;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                iArr2[StorageKey2.OutboundProxyPermissionsList.ordinal()] = 162;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                iArr2[StorageKey2.SearchEngine.ordinal()] = 163;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                iArr2[StorageKey2.DisableIntegration.ordinal()] = 164;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                iArr2[StorageKey2.EventsSyntheticId.ordinal()] = 165;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                iArr2[StorageKey2.DeviceFallbackId.ordinal()] = 166;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                iArr2[StorageKey2.FirstOpenTimeInMs.ordinal()] = 167;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                iArr2[StorageKey2.CustomTelemetryUrl.ordinal()] = 168;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                iArr2[StorageKey2.MigrationOutcomeSucceeded.ordinal()] = 169;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                iArr2[StorageKey2.NotificationsDialogShouldBeShown.ordinal()] = 170;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                iArr2[StorageKey2.SimplifiedUiMode.ordinal()] = 171;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                iArr2[StorageKey2.DisableSecurityRelatedFeatures.ordinal()] = 172;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                iArr2[StorageKey2.DisablePauseProtection.ordinal()] = 173;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                iArr2[StorageKey2.UpdateBadgeActive.ordinal()] = 174;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                iArr2[StorageKey2.LanguageAgreedWithSystem.ordinal()] = 175;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                iArr2[StorageKey2.DnsUseSystemDnsResolverForAutomaticDns.ordinal()] = 176;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                iArr2[StorageKey2.LastSeenUpdateVersion.ordinal()] = 177;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                iArr2[StorageKey2.PlusCachedState.ordinal()] = 178;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                iArr2[StorageKey2.FilteringQuality.ordinal()] = 179;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                iArr2[StorageKey2.FiltersList.ordinal()] = 180;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                iArr2[StorageKey2.FiltersMeta.ordinal()] = 181;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                iArr2[StorageKey2.UserFilterEnabled.ordinal()] = 182;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                iArr2[StorageKey2.AllUserFilterRules.ordinal()] = 183;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                iArr2[StorageKey2.DisabledUserFilterRules.ordinal()] = 184;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                iArr2[StorageKey2.AllowListEnabled.ordinal()] = 185;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                iArr2[StorageKey2.AllAllowListRules.ordinal()] = 186;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                iArr2[StorageKey2.DisabledAllowListRules.ordinal()] = 187;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                iArr2[StorageKey2.AdBlockingEnabled.ordinal()] = 188;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                iArr2[StorageKey2.AnnoyancesEnabled.ordinal()] = 189;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                iArr2[StorageKey2.BrowsingSecurityEnabled.ordinal()] = 190;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                iArr2[StorageKey2.LanguageSpecificAdBlockingEnabled.ordinal()] = 191;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                iArr2[StorageKey2.StealthModeEnabled.ordinal()] = 192;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                iArr2[StorageKey2.SelfDestructingFirstPartyCookie.ordinal()] = 193;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                iArr2[StorageKey2.FirstPartyCookieValue.ordinal()] = 194;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                iArr2[StorageKey2.SelfDestructingThirdPartyCookie.ordinal()] = 195;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                iArr2[StorageKey2.ThirdPartyCookieValue.ordinal()] = 196;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                iArr2[StorageKey2.HideUserAgent.ordinal()] = 197;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                iArr2[StorageKey2.CustomUserAgent.ordinal()] = 198;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                iArr2[StorageKey2.HideIpAddress.ordinal()] = 199;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                iArr2[StorageKey2.CustomIpAddress.ordinal()] = 200;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                iArr2[StorageKey2.HideRefererFromThirdParties.ordinal()] = 201;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                iArr2[StorageKey2.CustomReferer.ordinal()] = 202;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                iArr2[StorageKey2.BlockLocation.ordinal()] = 203;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                iArr2[StorageKey2.BlockPushApi.ordinal()] = 204;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                iArr2[StorageKey2.BlockWebRtc.ordinal()] = 205;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                iArr2[StorageKey2.DisableThirdPartyRequestsAuthorization.ordinal()] = 206;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                iArr2[StorageKey2.DisableCacheForThirdPartyRequests.ordinal()] = 207;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                iArr2[StorageKey2.RemoveXClientDataHeader.ordinal()] = 208;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                iArr2[StorageKey2.ProtectFromDpi.ordinal()] = 209;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                iArr2[StorageKey2.ClientHelloSplitFragmentEnabled.ordinal()] = 210;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                iArr2[StorageKey2.ClientHelloSplitFragmentSize.ordinal()] = 211;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                iArr2[StorageKey2.ClientHelloSplitStrategy.ordinal()] = 212;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                iArr2[StorageKey2.HttpSplitFragmentEnabled.ordinal()] = 213;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                iArr2[StorageKey2.HttpSplitFragmentSize.ordinal()] = 214;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                iArr2[StorageKey2.SplitDelayMs.ordinal()] = 215;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                iArr2[StorageKey2.HttpSpaceJuggling.ordinal()] = 216;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                iArr2[StorageKey2.IncreaseFirstPacketSize.ordinal()] = 217;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                iArr2[StorageKey2.SendDoNotTrackSignals.ordinal()] = 218;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                iArr2[StorageKey2.HideSearchQuery.ordinal()] = 219;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                iArr2[StorageKey2.HttpsFilteringEnabled.ordinal()] = 220;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                iArr2[StorageKey2.WriteHAR.ordinal()] = 221;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                iArr2[StorageKey2.OutboundProxyEnabled.ordinal()] = 222;
            } catch (NoSuchFieldError unused226) {
            }
            try {
                iArr2[StorageKey2.Proxies.ordinal()] = 223;
            } catch (NoSuchFieldError unused227) {
            }
            try {
                iArr2[StorageKey2.SelectedProxyId.ordinal()] = 224;
            } catch (NoSuchFieldError unused228) {
            }
            try {
                iArr2[StorageKey2.ExtensionsEnabled.ordinal()] = 225;
            } catch (NoSuchFieldError unused229) {
            }
            try {
                iArr2[StorageKey2.ExtensionInfos.ordinal()] = 226;
            } catch (NoSuchFieldError unused230) {
            }
            f24867b = iArr2;
            int[] iArr3 = new int[EnumC6679e.values().length];
            try {
                iArr3[EnumC6679e.Add.ordinal()] = 1;
            } catch (NoSuchFieldError unused231) {
            }
            try {
                iArr3[EnumC6679e.Remove.ordinal()] = 2;
            } catch (NoSuchFieldError unused232) {
            }
            f24868c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$g */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6681g extends Lambda implements InterfaceC10177a<Boolean> {
        public C6681g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(BrowserViewModel.this.privateBrowserManager.mo9081A2());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$h */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6682h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24870e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24871i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6682h(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24870e = str;
            this.f24871i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Unit unit;
            if (this.f24870e == null) {
                HomeTabAssistant homeTabAssistant = this.f24871i.homeTabAssistant;
                ArrayList arrayList = this.f24871i.openedTabs;
                int i10 = 0;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if ((!((Tab) it.next()).getPendingDelete()) && (i10 = i10 + 1) < 0) {
                            Collections4.m28633v();
                        }
                    }
                }
                homeTabAssistant.m7098v(i10);
                return;
            }
            TabAssistant tabAssistant = (TabAssistant) this.f24871i.tabsAssistants.get(this.f24870e);
            if (tabAssistant != null) {
                tabAssistant.m7127D();
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit == null) {
                BrowserViewModel.f24784F.warn("Cannot find assistant for session " + this.f24870e + " to cancel search for");
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$i */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6683i extends Lambda implements InterfaceC10177a<Unit> {
        public C6683i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23546R();
            BrowserViewModel.this.m23562Z(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$j */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6684j extends Lambda implements InterfaceC10177a<Unit> {
        public C6684j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23556W();
            BrowserViewModel.this.m23531A0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$k */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6685k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24875i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6685k(String str) {
            super(0);
            this.f24875i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.browserEngine.m39158b(this.f24875i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$l */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6686l extends Lambda implements InterfaceC10177a<Unit> {
        public C6686l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23546R();
            BrowserViewModel.this.m23562Z(false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$m */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6687m extends Lambda implements InterfaceC10177a<Unit> {
        public C6687m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.browserNavigationHolder.m1367e(BrowserNavigationStrategy.d.f24908a);
            BrowserViewModel.this.m23580i0().postValue(BrowserViewModel.this.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Published 'close splash screen and open home tab' state'");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$n */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6688n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24878e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f24879i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ BrowserViewModel f24880j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6688n(String str, boolean z9, BrowserViewModel browserViewModel) {
            super(0);
            this.f24878e = str;
            this.f24879i = z9;
            this.f24880j = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'close tab for session " + this.f24878e + "' received");
            if (this.f24879i ? this.f24880j.m23599u0(this.f24878e) : this.f24880j.m23600v0(this.f24878e)) {
                if (this.f24879i) {
                    this.f24880j.m23538J0();
                }
                BrowserViewModel.f24784F.debug("Request 'close tab for session " + this.f24878e + "' processed");
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$o */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6689o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24881e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24882i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6689o(String str, BrowserViewModel browserViewModel) {
            super(0);
            this.f24881e = str;
            this.f24882i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005d  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'close tab for session " + this.f24881e + " and provide opened tabs' received");
            ArrayList<Tab> arrayList = this.f24882i.openedTabs;
            String str = this.f24881e;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                this.f24882i.m23600v0(this.f24881e);
            } else {
                int i10 = 0;
                for (Tab tab : arrayList) {
                    if (!tab.getPendingDelete() && !Intrinsics3.m34262b(tab.getSessionId(), str) && (i10 = i10 + 1) < 0) {
                        Collections4.m28633v();
                    }
                }
                if (i10 == 0) {
                    this.f24882i.m23600v0(this.f24881e);
                } else {
                    this.f24882i.m23601w0(this.f24881e);
                }
            }
            BrowserViewModel.f24784F.debug("Request 'close tab for session " + this.f24881e + " and provide opened tabs' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$p */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6691p extends Lambda implements InterfaceC10177a<Unit> {
        public C6691p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.privateBrowserManager.mo9083H8();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$q */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6692q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24890i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f24891j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6692q(String str, String str2) {
            super(0);
            this.f24890i = str;
            this.f24891j = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TabAssistant tabAssistant = (TabAssistant) BrowserViewModel.this.tabsAssistants.get(this.f24890i);
            if (tabAssistant != null) {
                tabAssistant.m7130G(this.f24891j);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$r */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lp1/d;", Action.KEY_ATTRIBUTE, "", "<anonymous parameter 1>", "", "a", "(Lp1/d;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6693r extends Lambda implements Function2<FilterWithMeta, String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C6693r f24892e = new C6693r();

        public C6693r() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(FilterWithMeta key, String str) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(str, "<anonymous parameter 1>");
            return Boolean.valueOf(key.m37226b() == -1);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$s */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "LK2/g;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6694s extends Lambda implements InterfaceC10177a<OptionalHolder<TabAssistant>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24894i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6694s(String str) {
            super(0);
            this.f24894i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<TabAssistant> invoke() {
            return new OptionalHolder<>(BrowserViewModel.this.tabsAssistants.get(this.f24894i));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$t */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6695t extends Lambda implements InterfaceC10177a<Unit> {
        public C6695t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'remove all sessions and close proxy filter in onCleared' received");
            HashMap map = BrowserViewModel.this.tabsAssistants;
            ArrayList arrayList = new ArrayList(map.size());
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getKey());
            }
            BrowserViewModel browserViewModel = BrowserViewModel.this;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                browserViewModel.m23563Z0((String) it2.next());
            }
            ProxyFilter proxyFilter = BrowserViewModel.this.proxyFilter;
            if (proxyFilter != null) {
                CloseableExtensions.m39813a(proxyFilter);
            }
            BrowserViewModel.f24784F.debug("Request 'remove all sessions and close proxy filter in onCleared' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$u */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6696u extends Lambda implements InterfaceC10177a<Unit> {
        public C6696u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23550T();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$v */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6697v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f24897e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BrowserViewModel f24898i;

        /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$v$a */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f24899a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f24899a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6697v(StateInfo stateInfo, BrowserViewModel browserViewModel) {
            super(0);
            this.f24897e = stateInfo;
            this.f24898i = browserViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i10 = a.f24899a[this.f24897e.getState().ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                this.f24898i.m23550T();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$w */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6698w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageChanged f24901i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6698w(StorageChanged storageChanged) {
            super(0);
            this.f24901i = storageChanged;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23549S0(this.f24901i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$x */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6699x extends Lambda implements InterfaceC10177a<Unit> {
        public C6699x() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open create shortcuts screen' received");
            BrowserViewModel.this.browserNavigationHolder.m1367e(BrowserNavigationStrategy.g.f24911a);
            BrowserViewModel.this.m23580i0().postValue(BrowserViewModel.this.browserNavigationHolder);
            BrowserViewModel.f24784F.debug("Request 'open create shortcuts screen' processed");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$y */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6700y extends Lambda implements InterfaceC10177a<Unit> {
        public C6700y() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.this.m23538J0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$z */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6701z extends Lambda implements InterfaceC10177a<Unit> {
        public C6701z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BrowserViewModel.f24784F.debug("Request 'open current tab or home screen' received");
            BrowserViewModel.this.m23578h0();
            Tab tab = BrowserViewModel.this.selectedTab;
            String sessionId = tab != null ? tab.getSessionId() : null;
            if (sessionId != null) {
                BrowserViewModel.this.m23602x0(sessionId, null);
            } else {
                BrowserViewModel.m23530z0(BrowserViewModel.this, null, 1, null);
            }
            BrowserViewModel.f24784F.debug("Request 'open current tab or home screen' processed");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserViewModel(Context context, Localization localization, SettingsManager settingsManager, PrivateBrowserManager privateBrowserManager, FilteringManager filteringManager, ExtensionsManager extensionsManager, PlusManager plusManager, OutboundProxyManager outboundProxyManager, ProtectionManager protectionManager, Bus bus, SuggestionProvider suggestionProvider, Threading threading, InterfaceC9980a fsAdapter, EventsManager eventsManager, JsonSerializer2 jsonSerializer) {
        super(eventsManager);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(suggestionProvider, "suggestionProvider");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.context = context;
        this.settingsManager = settingsManager;
        this.privateBrowserManager = privateBrowserManager;
        this.filteringManager = filteringManager;
        this.extensionsManager = extensionsManager;
        this.plusManager = plusManager;
        this.outboundProxyManager = outboundProxyManager;
        this.protectionManager = protectionManager;
        this.bus = bus;
        this.suggestionProvider = suggestionProvider;
        this.threading = threading;
        this.browserNavigationLiveData = new RealTimeLiveData<>();
        RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> realTimeLiveData = new RealTimeLiveData<>();
        this.homeFragmentConfigurationLiveData = realTimeLiveData;
        this.openedTabsLiveData = new RealTimeLiveData<>();
        this.browserEngine = new BrowserEngine(privateBrowserManager);
        this.homeTabAssistant = new HomeTabAssistant(context, privateBrowserManager, realTimeLiveData, new OptionalHolder(null, 1, null), suggestionProvider, threading);
        this.tabsAssistants = new HashMap<>();
        this.filteringConfigurationAssistant = new FilteringConfigProvider(localization, fsAdapter);
        this.outboundProxyConfigProvider = new OutboundProxyConfigProvider(jsonSerializer);
        this.openedTabs = new ArrayList<>();
        this.singleThreadForTabs = threading.mo34954b("browser-tabs");
        this.singleThread = threading.mo34954b("browser-view-model");
        this.browserNavigationHolder = new OptionalHolder<>(null, 1, null);
        this.tabsHolder = new OptionalHolder<>(null, 1, null);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new C6675a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(PlusStateChanged.class), false, false, true, new C6676b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new C6677c(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public final void m23492E0(PlusStateChanged event) {
        this.singleThreadForTabs.mo34931d(new C6696u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final void m23495G0(StorageChanged event) {
        this.singleThreadForTabs.mo34931d(new C6698w(event));
    }

    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ void m23504O0(BrowserViewModel browserViewModel, String str, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        browserViewModel.m23542N0(str, z9);
    }

    /* JADX INFO: renamed from: z0 */
    public static /* synthetic */ void m23530z0(BrowserViewModel browserViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        browserViewModel.m23603y0(str);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m23531A0() {
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'navigate to splash screen' received");
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.ClearCookiesAndOpenSplashScreen(System.currentTimeMillis()));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        asyncLoggerDecorator.debug("Request 'navigate to splash screen' processed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B0 */
    public final void m23532B0(String userRule, EnumC6679e normalizationStrategy) {
        List listM28175I0;
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'normalize protection configuration with user rule " + userRule + " for normalizationStrategy " + normalizationStrategy + "' received");
        BrowserProtectionConfiguration browserProtectionConfiguration = this.protectionConfiguration;
        if (browserProtectionConfiguration == null) {
            asyncLoggerDecorator.debug("Cannot normalize user filter due to protection configuration absence");
            return;
        }
        FilteringManager.ParamsForProtection paramsFromFiltering = browserProtectionConfiguration.getParamsFromFiltering();
        Map.Entry entryM39827a = MapExtensions.m39827a(paramsFromFiltering.m16601a(), C6693r.f24892e);
        if (entryM39827a == null) {
            asyncLoggerDecorator.debug("Cannot normalize user filter due to it's absence");
            return;
        }
        List listM9002D0 = Strings2.m9002D0((CharSequence) entryM39827a.getValue(), new String[]{"\n"}, false, 0, 6, null);
        int i10 = C6680f.f24868c[normalizationStrategy.ordinal()];
        if (i10 == 1) {
            listM28175I0 = _Collections.m28175I0(listM9002D0, userRule);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listM28175I0 = _Collections.m28171E0(listM9002D0, userRule);
        }
        String strM28223u0 = _Collections.m28223u0(listM28175I0, "\n", null, null, 0, null, null, 62, null);
        Map mapM28293w = Maps2.m28293w(paramsFromFiltering.m16601a());
        mapM28293w.put(entryM39827a.getKey(), strM28223u0);
        boolean fullFunctionalityAvailable = browserProtectionConfiguration.getFullFunctionalityAvailable();
        FilteringManager.ParamsForProtection paramsForProtection = new FilteringManager.ParamsForProtection(paramsFromFiltering.getFilteringQuality(), paramsFromFiltering.getBrowsingSecurityEnabled(), paramsFromFiltering.getWriteHar(), paramsFromFiltering.getStealthModeParams(), paramsFromFiltering.getRulesSnapshot());
        paramsForProtection.m16607g(mapM28293w);
        Unit unit = Unit.f31232a;
        m23581i1(new BrowserProtectionConfiguration(fullFunctionalityAvailable, paramsForProtection, browserProtectionConfiguration.getParamsFromExtensions(), browserProtectionConfiguration.getParamsFromOutboundProxy(), browserProtectionConfiguration.getProtectionFunctionalityState()));
        asyncLoggerDecorator.debug("Request 'normalize protection configuration with user rule " + userRule + " for normalizationStrategy " + normalizationStrategy + "' processed");
    }

    /* JADX INFO: renamed from: C0 */
    public final void m23533C0(String rule, EnumC6679e strategy) {
        m23532B0(rule, strategy);
        m23576g0();
    }

    /* JADX INFO: renamed from: D0 */
    public final void m23534D0(final String sessionId, final LifecycleOwner lifeCycleOwner, Function1<? super OptionalHolder<TabConfiguration>, Unit> observer) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics3.m34267g(observer, "observer");
        lifeCycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1

            /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.browser.BrowserViewModel$observeTabConfigurationLiveData$1$a */
            /* JADX INFO: compiled from: BrowserViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C6690a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ BrowserViewModel f24886e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f24887i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C6690a(BrowserViewModel browserViewModel, String str) {
                    super(0);
                    this.f24886e = browserViewModel;
                    this.f24887i = str;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f24886e.browserEngine.m39158b(this.f24887i);
                }
            }

            @Override // androidx.p562lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics3.m34267g(owner, "owner");
                lifeCycleOwner.getLifecycle().removeObserver(this);
                this.singleThreadForTabs.mo34931d(new C6690a(this, sessionId));
            }
        });
        TabAssistant tabAssistant = (TabAssistant) ((OptionalHolder) this.singleThreadForTabs.mo34949b(new C6694s(sessionId))).m1363a();
        if (tabAssistant == null) {
            return;
        }
        tabAssistant.m7129F().observe(lifeCycleOwner, new C6663N(observer));
    }

    /* JADX INFO: renamed from: F0 */
    public final void m23535F0(StateInfo stateInfo) {
        this.singleThreadForTabs.mo34931d(new C6697v(stateInfo, this));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m23536H0() {
        this.singleThreadForTabs.mo34931d(new C6699x());
    }

    /* JADX INFO: renamed from: I0 */
    public final void m23537I0() {
        this.singleThreadForTabs.mo34931d(new C6700y());
    }

    /* JADX INFO: renamed from: J0 */
    public final void m23538J0() {
        String sessionId;
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'open previous tab or finish' received");
        m23578h0();
        Tab tab = this.selectedTab;
        if (tab == null || (sessionId = tab.getSessionId()) == null) {
            this.browserNavigationHolder.m1367e(BrowserNavigationStrategy.c.f24907a);
            this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
            asyncLoggerDecorator.debug("Request 'open previous tab or finish' processed: finishing browser");
        } else {
            m23602x0(sessionId, null);
            asyncLoggerDecorator.debug("Request 'open previous tab or finish' processed: opening tab for session " + sessionId);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m23539K0() {
        this.singleThreadForTabs.mo34931d(new C6701z());
    }

    /* JADX INFO: renamed from: L0 */
    public final void m23540L0(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6650A(sessionId, this));
    }

    /* JADX INFO: renamed from: M0 */
    public final void m23541M0() {
        this.singleThreadForTabs.mo34931d(new C6651B());
    }

    /* JADX INFO: renamed from: N0 */
    public final void m23542N0(String input, boolean externalLink) {
        Intrinsics3.m34267g(input, "input");
        this.singleThreadForTabs.mo34931d(new C6652C(input, this, externalLink));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m23543P0() {
        this.singleThreadForTabs.mo34931d(new C6653D());
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m23544Q() {
        return ((Boolean) WorkExecutor2.m34992a(this.singleThread, new C6681g()).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m23545Q0(String sessionId, String input) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(input, "input");
        this.singleThreadForTabs.mo34931d(new C6654E(sessionId, input, this));
    }

    /* JADX INFO: renamed from: R */
    public final void m23546R() {
        ScheduledWork scheduledWork = this.pendingDeleteTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.pendingDeleteTaskId = null;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m23547R0(BrowserProtectionConfiguration browserProtectionConfiguration) {
        TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new C6655F(f24784F), new C6656G(browserProtectionConfiguration));
    }

    /* JADX INFO: renamed from: S */
    public final void m23548S(String sessionId) {
        this.singleThreadForTabs.mo34931d(new C6682h(sessionId, this));
    }

    /* JADX INFO: renamed from: S0 */
    public final void m23549S0(StorageChanged event) {
        StringBuilder sb;
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.info("Event 'storage state changed' received, key: " + event.getStorageKey());
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 == null) {
            asyncLoggerDecorator.warn("Unknown storage key: " + event.getStorageKey());
            return;
        }
        switch (C6680f.f24867b[storageKey2.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
                sb = new StringBuilder();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 68:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case SyslogConstants.LOG_NTP /* 96 */:
            case 97:
            case 98:
            case 99:
            case 100:
            case TypedValues.TYPE_TARGET /* 101 */:
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
            case 110:
            case 111:
            case SyslogConstants.LOG_ALERT /* 112 */:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case SyslogConstants.LOG_CLOCK /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
                sb = new StringBuilder();
                break;
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case SyslogConstants.LOG_LOCAL5 /* 168 */:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case SyslogConstants.LOG_LOCAL6 /* 176 */:
            case 177:
                sb = new StringBuilder();
                break;
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case SyslogConstants.LOG_LOCAL7 /* 184 */:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
                m23550T();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
        sb.append("Do nothing, the '");
        sb.append(storageKey2);
        sb.append("' key doesn't influence the private browser");
        asyncLoggerDecorator.info(sb.toString());
    }

    /* JADX INFO: renamed from: T */
    public final void m23550T() {
        BrowserProtectionConfiguration browserProtectionConfigurationM23570d0 = m23570d0(this.protectionManager.m11329r0());
        if (Intrinsics3.m34262b(browserProtectionConfigurationM23570d0, this.protectionConfiguration)) {
            return;
        }
        m23581i1(browserProtectionConfigurationM23570d0);
        ProxyFilter proxyFilterM23572e0 = m23572e0(browserProtectionConfigurationM23570d0);
        OutboundProxyConfig outboundProxyConfigM23574f0 = m23574f0(browserProtectionConfigurationM23570d0.getProtectionFunctionalityState(), browserProtectionConfigurationM23570d0.getParamsFromOutboundProxy());
        Iterator<Map.Entry<String, TabAssistant>> it = this.tabsAssistants.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m7137N(proxyFilterM23572e0, outboundProxyConfigM23574f0);
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m23551T0() {
        this.singleThreadForTabs.mo34931d(new C6657H());
    }

    /* JADX INFO: renamed from: U */
    public final void m23552U() {
        this.singleThreadForTabs.mo34931d(new C6683i());
    }

    /* JADX INFO: renamed from: U0 */
    public final void m23553U0(String sessionId, String input, Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(input, "input");
        this.singleThreadForTabs.mo34931d(new C6658I(sessionId, input, browserDialogListener, fullscreenEventListener));
    }

    /* JADX INFO: renamed from: V */
    public final void m23554V() {
        this.singleThreadForTabs.mo34931d(new C6684j());
    }

    /* JADX INFO: renamed from: V0 */
    public final void m23555V0() {
        this.singleThreadForTabs.mo34931d(new C6659J());
    }

    /* JADX INFO: renamed from: W */
    public final void m23556W() {
        this.privateBrowserManager.mo9087Z7();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m23557W0() {
        f24784F.debug("Request 'provide opened tabs' received");
        OptionalHolder<List<Tab>> optionalHolder = this.tabsHolder;
        ArrayList<Tab> arrayList = this.openedTabs;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((Tab) obj).getPendingDelete()) {
                arrayList2.add(obj);
            }
        }
        optionalHolder.m1367e(arrayList2);
        this.openedTabsLiveData.postValue(this.tabsHolder);
        f24784F.debug("Request 'provide opened tabs' processed");
    }

    /* JADX INFO: renamed from: X */
    public final void m23558X(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6685k(sessionId));
    }

    /* JADX INFO: renamed from: X0 */
    public final void m23559X0(String sessionId, String searchQuery) {
        this.singleThreadForTabs.mo34931d(new C6660K(sessionId, this, searchQuery));
    }

    /* JADX INFO: renamed from: Y */
    public final void m23560Y() {
        this.singleThreadForTabs.mo34931d(new C6686l());
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m23561Y0(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6661L(sessionId));
    }

    /* JADX INFO: renamed from: Z */
    public final void m23562Z(boolean clearSensitiveData) {
        String str = clearSensitiveData ? "close all tabs, clear sensitive data and open home screen" : "close all tabs and open home screen";
        f24784F.debug("Request '" + str + "' received");
        ArrayList<Tab> arrayList = this.openedTabs;
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Tab) it.next()).getSessionId());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            m23563Z0((String) it2.next());
        }
        if (clearSensitiveData) {
            this.privateBrowserManager.mo9088Z8();
        }
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.CloseAllTabsAndOpenHomeScreen(clearSensitiveData));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        f24784F.debug("Request '" + str + "' processed");
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m23563Z0(String sessionId) {
        Unit unit;
        Object next;
        String sessionId2;
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'remove tab and cancel session' received");
        TabAssistant tabAssistantRemove = this.tabsAssistants.remove(sessionId);
        if (tabAssistantRemove != null) {
            tabAssistantRemove.m7128E();
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            asyncLoggerDecorator.warn("Failed to remove assistant for session " + sessionId);
        }
        Iterator<T> it = this.openedTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((Tab) next).getSessionId(), sessionId));
        Tab tab = (Tab) next;
        if (tab != null) {
            this.openedTabs.remove(tab);
            Tab tab2 = this.selectedTab;
            if (Intrinsics3.m34262b(tab2 != null ? tab2.getSessionId() : null, sessionId)) {
                this.selectedTab = null;
                Tab tab3 = (Tab) _Collections.m28227y0(this.openedTabs);
                this.selectedTab = tab3;
                if (tab3 != null && (sessionId2 = tab3.getSessionId()) != null) {
                    this.browserEngine.m39167k(sessionId2);
                }
            }
        } else {
            f24784F.warn("Failed to remove tab for session " + sessionId);
        }
        f24784F.debug("Request 'remove tab and cancel session' processed");
    }

    /* JADX INFO: renamed from: a0 */
    public final void m23564a0(long splashScreenStartTime) {
        long jCurrentTimeMillis = System.currentTimeMillis() - splashScreenStartTime;
        long jM40820d = _Ranges.m40820d(1750 - jCurrentTimeMillis, 0L);
        f24784F.debug("Closing splash screen: elapsed=" + jCurrentTimeMillis + "ms, remainingDelay=" + jM40820d + "ms");
        this.singleThreadForTabs.mo34930a(jM40820d, new C6687m());
    }

    /* JADX INFO: renamed from: a1 */
    public final void m23565a1(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6662M(sessionId, this));
    }

    /* JADX INFO: renamed from: b0 */
    public final void m23566b0(String sessionId, boolean openedFromExternalLink) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6688n(sessionId, openedFromExternalLink, this));
    }

    /* JADX INFO: renamed from: b1 */
    public final Tab m23567b1(String sessionId) {
        Object next;
        m23546R();
        Iterator<T> it = this.openedTabs.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Tab tab = (Tab) next;
            if (Intrinsics3.m34262b(tab.getSessionId(), sessionId) && tab.getPendingDelete()) {
                break;
            }
        }
        Tab tab2 = (Tab) next;
        if (tab2 != null) {
            tab2.m37887n(false);
            return tab2;
        }
        f24784F.warn("Pending delete tab for session " + sessionId + " not found");
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m23568c0(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6689o(sessionId, this));
    }

    /* JADX INFO: renamed from: c1 */
    public final void m23569c1() {
        m23546R();
        this.pendingDeleteTaskId = this.threading.getBackground().mo34930a(5000L, new C6664O());
    }

    /* JADX INFO: renamed from: d0 */
    public final BrowserProtectionConfiguration m23570d0(ProtectionFunctionalityState protectionFunctionalityState) {
        boolean zM7806a = PlusStateExtensions.m7806a(this.plusManager.mo7015cb());
        return new BrowserProtectionConfiguration(zM7806a, this.filteringManager.mo16517a9(zM7806a), this.extensionsManager.mo1040b(zM7806a), this.outboundProxyManager.mo4574b(m23596r0(protectionFunctionalityState)).getOutboundProxyParams(), protectionFunctionalityState);
    }

    /* JADX INFO: renamed from: d1 */
    public final void m23571d1(String sessionId) {
        this.singleThreadForTabs.mo34931d(new C6665P(sessionId, this));
    }

    /* JADX INFO: renamed from: e0 */
    public final ProxyFilter m23572e0(BrowserProtectionConfiguration browserProtectionConfiguration) {
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'create and set ProxyFilter' received");
        ProxyFilter proxyFilter = new ProxyFilter(this.filteringConfigurationAssistant.m11725h(this.context, browserProtectionConfiguration.getParamsFromFiltering(), browserProtectionConfiguration.getParamsFromExtensions()));
        asyncLoggerDecorator.debug("Request 'create and set ProxyFilter' processed, returning new ProxyFilter " + proxyFilter);
        m23583j1(proxyFilter);
        return proxyFilter;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m23573e1() {
        this.singleThreadForTabs.mo34931d(new C6666Q());
    }

    /* JADX INFO: renamed from: f0 */
    public final OutboundProxyConfig m23574f0(ProtectionFunctionalityState protectionFunctionalityState, OutboundProxyManager.ParamsForProtection.OutboundProxyParams paramsFromOutboundProxy) {
        OutboundProxy selectedOutboundProxy;
        if (protectionFunctionalityState == null || !m23596r0(protectionFunctionalityState)) {
            selectedOutboundProxy = paramsFromOutboundProxy != null ? paramsFromOutboundProxy.getSelectedOutboundProxy() : null;
        } else {
            selectedOutboundProxy = this.outboundProxyConfigProvider.m11731c(protectionFunctionalityState.getProxyPort(), protectionFunctionalityState.getProxyUsername(), protectionFunctionalityState.getProxyPassword());
        }
        if (selectedOutboundProxy != null) {
            return C0810a.m4507a(selectedOutboundProxy);
        }
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    public final void m23575f1() {
        this.singleThreadForTabs.mo34931d(new C6667R());
    }

    /* JADX INFO: renamed from: g0 */
    public final void m23576g0() {
        if (this.filteringManager.mo16530d()) {
            return;
        }
        this.filteringManager.mo16548j2(true);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m23577g1(String sessionId) {
        this.singleThreadForTabs.mo34931d(new C6668S(sessionId, this));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m23578h0() {
        m23546R();
        ArrayList<Tab> arrayList = this.openedTabs;
        ArrayList<Tab> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Tab) obj).getPendingDelete()) {
                arrayList2.add(obj);
            }
        }
        for (Tab tab : arrayList2) {
            f24784F.debug("Finalizing pending delete tab for session " + tab.getSessionId());
            m23563Z0(tab.getSessionId());
            this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.RemoveTab(tab.getSessionId()));
            this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final void m23579h1(String sessionId, WebView webView, boolean enabled) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(webView, "webView");
        this.singleThreadForTabs.mo34931d(new C6669T(sessionId, webView, enabled));
    }

    /* JADX INFO: renamed from: i0 */
    public final RealTimeLiveData<OptionalHolder<BrowserNavigationStrategy>> m23580i0() {
        return this.browserNavigationLiveData;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m23581i1(BrowserProtectionConfiguration browserProtectionConfiguration) {
        this.protectionConfiguration = browserProtectionConfiguration;
        if (browserProtectionConfiguration != null) {
            m23547R0(browserProtectionConfiguration);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final RealTimeLiveData<OptionalHolder<BrowserHomeConfiguration>> m23582j0() {
        return this.homeFragmentConfigurationLiveData;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m23583j1(ProxyFilter proxyFilter) {
        if (Intrinsics3.m34262b(this.proxyFilter, proxyFilter)) {
            return;
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Setting new ProxyFilter: [old=" + this.proxyFilter + ", new=" + proxyFilter + "]");
        ProxyFilter proxyFilter2 = this.proxyFilter;
        if (proxyFilter2 != null) {
            CloseableExtensions.m39813a(proxyFilter2);
        }
        this.proxyFilter = proxyFilter;
        asyncLoggerDecorator.debug("New ProxyFilter has been set");
    }

    /* JADX INFO: renamed from: k0 */
    public final RealTimeLiveData<OptionalHolder<List<Tab>>> m23584k0() {
        return this.openedTabsLiveData;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m23585k1(String sessionId, String input) {
        this.singleThreadForTabs.mo34931d(new C6670U(sessionId, this, input));
    }

    /* JADX INFO: renamed from: l0 */
    public final ProxyFilter m23586l0(BrowserProtectionConfiguration browserProtectionConfiguration) {
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'get or create and set ProxyFilter' received");
        ProxyFilter proxyFilter = this.proxyFilter;
        if (proxyFilter != null) {
            asyncLoggerDecorator.debug("Request 'get or create and set ProxyFilter' processed, returning previously created ProxyFilter " + proxyFilter);
            return proxyFilter;
        }
        ProxyFilter proxyFilterM23572e0 = m23572e0(browserProtectionConfiguration);
        asyncLoggerDecorator.debug("Request 'get or create and set ProxyFilter' processed, returning new ProxyFilter " + proxyFilterM23572e0);
        return proxyFilterM23572e0;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m23587l1(String sessionId, Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6671V(sessionId, browserDialogListener, fullscreenEventListener));
    }

    /* JADX INFO: renamed from: m0 */
    public final BrowserProtectionConfiguration m23588m0() {
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'get or create protection configuration' received");
        BrowserProtectionConfiguration browserProtectionConfiguration = this.protectionConfiguration;
        if (browserProtectionConfiguration != null) {
            asyncLoggerDecorator.debug("Request 'get or create protection configuration' processed, returning previously created protection configuration");
            return browserProtectionConfiguration;
        }
        BrowserProtectionConfiguration browserProtectionConfigurationM23570d0 = m23570d0(this.protectionManager.m11329r0());
        m23581i1(browserProtectionConfigurationM23570d0);
        asyncLoggerDecorator.debug("Request 'get or create protection configuration' processed, returning new protection configuration");
        return browserProtectionConfigurationM23570d0;
    }

    /* JADX INFO: renamed from: m1 */
    public final void m23589m1() {
        this.singleThreadForTabs.mo34931d(new C6672W());
    }

    /* JADX INFO: renamed from: n0 */
    public final Tab m23590n0(String sessionId) {
        Object next;
        Intrinsics3.m34267g(sessionId, "sessionId");
        Iterator<T> it = this.openedTabs.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics3.m34262b(((Tab) next).getSessionId(), sessionId)) {
                return (Tab) next;
            }
        }
        next = null;
        return (Tab) next;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m23591n1(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6673X(sessionId, this));
    }

    /* JADX INFO: renamed from: o0 */
    public final int m23592o0() {
        ArrayList<Tab> arrayList = this.openedTabs;
        int i10 = 0;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                if ((!((Tab) it.next()).getPendingDelete()) && (i10 = i10 + 1) < 0) {
                    Collections4.m28633v();
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m23593o1(String sessionId) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        this.singleThreadForTabs.mo34931d(new C6674Y(sessionId, this));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        m23546R();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        this.singleThreadForTabs.mo34931d(new C6695t());
    }

    /* JADX INFO: renamed from: p0 */
    public final Theme m23594p0() {
        return this.settingsManager.mo14271e();
    }

    /* JADX INFO: renamed from: q0 */
    public final void m23595q0() {
        this.singleThread.mo34931d(new C6691p());
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m23596r0(ProtectionFunctionalityState protectionFunctionalityState) {
        return protectionFunctionalityState != null && protectionFunctionalityState.getIntegrationEnabled() && protectionFunctionalityState.getWorkState() == WorkState.CollectiveWork;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m23597s0() {
        int i10 = C6680f.f24866a[this.settingsManager.mo14271e().ordinal()];
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        if (i10 == 3 || i10 == 4) {
            return ThemeAssistant.f32390a.m29094a();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m23598t0(String sessionId, String input) {
        Intrinsics3.m34267g(sessionId, "sessionId");
        Intrinsics3.m34267g(input, "input");
        this.singleThreadForTabs.mo34931d(new C6692q(sessionId, input));
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m23599u0(String sessionId) {
        Tab tab;
        Object next;
        String sessionId2;
        m23578h0();
        Iterator<T> it = this.openedTabs.iterator();
        do {
            tab = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((Tab) next).getSessionId(), sessionId));
        Tab tab2 = (Tab) next;
        if (tab2 == null) {
            f24784F.warn("Tab for session " + sessionId + " not found");
            return false;
        }
        tab2.m37887n(true);
        Tab tab3 = this.selectedTab;
        if (Intrinsics3.m34262b(tab3 != null ? tab3.getSessionId() : null, sessionId)) {
            ArrayList<Tab> arrayList = this.openedTabs;
            ListIterator<Tab> listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                Tab tabPrevious = listIterator.previous();
                if (!tabPrevious.getPendingDelete()) {
                    tab = tabPrevious;
                    break;
                }
            }
            Tab tab4 = tab;
            this.selectedTab = tab4;
            if (tab4 != null && (sessionId2 = tab4.getSessionId()) != null) {
                this.browserEngine.m39167k(sessionId2);
            }
        }
        m23569c1();
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m23600v0(String sessionId) {
        if (!m23599u0(sessionId)) {
            return false;
        }
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.HideTabAndOpenHomeScreen(sessionId));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        return true;
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m23601w0(String sessionId) {
        if (!m23599u0(sessionId)) {
            return false;
        }
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.MarkTabPendingDeleteAndProvideOpenedTabs(sessionId));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        m23557W0();
        return true;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m23602x0(String sessionId, String sessionIdToBeClosed) {
        Object next;
        f24784F.debug("Request 'navigate to existing tab for session " + sessionId + " and finish tab for session " + sessionIdToBeClosed + "' received");
        Iterator<T> it = this.openedTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((Tab) next).getSessionId(), sessionId));
        Tab tab = (Tab) next;
        if (tab == null) {
            f24784F.debug("Cannot find a tab with id " + sessionId);
            return;
        }
        this.selectedTab = tab;
        this.browserEngine.m39167k(tab.getSessionId());
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.OpenExistingTabAndCloseAnotherTabIfNecessary(sessionId, sessionIdToBeClosed));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        f24784F.debug("Request 'navigate to existing tab for session " + sessionId + " and finish tab for session " + sessionIdToBeClosed + "' processed");
    }

    /* JADX INFO: renamed from: y0 */
    public final void m23603y0(String sessionIdToBeClosed) {
        AsyncLoggerDecorator asyncLoggerDecorator = f24784F;
        asyncLoggerDecorator.debug("Request 'navigate to home screen and finish tab for session " + sessionIdToBeClosed + "' received");
        this.browserNavigationHolder.m1367e(new BrowserNavigationStrategy.OpenHomeScreenAndCloseAnotherTabIfNecessary(sessionIdToBeClosed));
        this.browserNavigationLiveData.postValue(this.browserNavigationHolder);
        asyncLoggerDecorator.debug("Request 'navigate to home screen and finish tab for session " + sessionIdToBeClosed + "' processed");
    }
}
