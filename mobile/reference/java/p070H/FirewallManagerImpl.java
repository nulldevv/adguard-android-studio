package p070H;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p042E1.FirewallSettingsStorage;
import p046E5.Icon;
import p054F3.ConnectivityState3;
import p054F3.ConnectivityStateProvider;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p064G3.DeviceScreenStateAssistant;
import p095J4.NotificationBuilderPackager;
import p105K4.ActionButtonPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p161Q0.ProcessManager;
import p191T0.StateInfo;
import p230X.FirewallSettingsImpExData;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p348h.AppsProvider;
import p365i5.ColorHolder;
import p365i5.TextHolder;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p528x3.EnumExtensions;
import p528x3.MapExtensions;
import p530x5.MemCache;
import p537y2.NotificationIntentFactory;
import p537y2.NotificationRoute;
import p538y3.ColorExtensions;
import p546z1.PersistedFirewallNotificationRule;
import p546z1.PersistentCustomFirewallRuleBundle;
import p558S4.NotificationId;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: H.y, reason: use source file name */
/* JADX INFO: compiled from: FirewallManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 â\u00012\u00020\u0001:\u0006}\u007f\u0081\u0001\u0083\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020-\u0018\u00010+2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J/\u00106\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0006\u0012\u0004\u0018\u00010\u001c04H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u001eH\u0002¢\u0006\u0004\b8\u0010\"J\u001b\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020:09H\u0002¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020009H\u0002¢\u0006\u0004\b=\u0010<J\u001f\u0010?\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020-H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ#\u0010I\u001a\u00020\u000f*\u00020B2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020\u000fH\u0002¢\u0006\u0004\bI\u0010JJ\u0013\u0010K\u001a\u00020\u001c*\u00020BH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u001eH\u0016¢\u0006\u0004\bM\u0010\"J\u001b\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020009H\u0016¢\u0006\u0004\bN\u0010<J\u001b\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020:09H\u0016¢\u0006\u0004\bO\u0010<J%\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bS\u0010 J\u0017\u0010U\u001a\u00020\u001e2\u0006\u0010T\u001a\u00020\u001aH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\\\u0010[J\u001b\u0010_\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^09H\u0016¢\u0006\u0004\b_\u0010<J\u000f\u0010`\u001a\u00020\u001eH\u0016¢\u0006\u0004\b`\u0010\"J\u0019\u0010a\u001a\u0004\u0018\u00010,2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\ba\u0010bJ\u001f\u0010c\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bc\u00103J\u0019\u0010d\u001a\u0004\u0018\u0001002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bf\u0010\"J'\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010g\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bh\u0010iJ'\u0010j\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010g\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bj\u0010iJ'\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010g\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bk\u0010iJ'\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010g\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bl\u0010iJ'\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001e0P2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010m\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bn\u0010iJ\u0017\u0010o\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bo\u0010[J\u0017\u0010p\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bp\u0010[J\u0017\u0010q\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bq\u0010[J\u0017\u0010r\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\br\u0010[J\u0017\u0010s\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bs\u0010[J\u000f\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bu\u0010vJ\u0017\u0010x\u001a\u00020\u001e2\u0006\u0010w\u001a\u00020tH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\bz\u0010VR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R9\u0010\u009f\u0001\u001a$\u0012\u0005\u0012\u00030\u009a\u0001\u0012\u0005\u0012\u00030\u009b\u00010\u0099\u0001j\u0011\u0012\u0005\u0012\u00030\u009a\u0001\u0012\u0005\u0012\u00030\u009b\u0001`\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010¡\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010\u0095\u0001R\u001c\u0010¥\u0001\u001a\u00070¢\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R*\u0010©\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000200090¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R*\u0010«\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020:090¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R$\u0010¯\u0001\u001a\u000f\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001e\u0010±\u0001\u001a\t\u0012\u0004\u0012\u00020\u001c0¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010¨\u0001R,\u0010¸\u0001\u001a\u00030²\u00012\b\u0010³\u0001\u001a\u00030²\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010º\u0001\u001a\u00030²\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010µ\u0001R:\u0010Á\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R:\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030Â\u00010»\u00012\u000f\u0010³\u0001\u001a\n\u0012\u0005\u0012\u00030Â\u00010»\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\bÃ\u0001\u0010¾\u0001\"\u0006\bÄ\u0001\u0010À\u0001R)\u0010\u001d\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ì\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010Ç\u0001\"\u0006\bË\u0001\u0010É\u0001R*\u0010Ï\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÍ\u0001\u0010Ç\u0001\"\u0006\bÎ\u0001\u0010É\u0001R*\u0010Ò\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÐ\u0001\u0010Ç\u0001\"\u0006\bÑ\u0001\u0010É\u0001R*\u0010Õ\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÓ\u0001\u0010Ç\u0001\"\u0006\bÔ\u0001\u0010É\u0001R*\u0010Ø\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÖ\u0001\u0010Ç\u0001\"\u0006\b×\u0001\u0010É\u0001R*\u0010Û\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÙ\u0001\u0010Ç\u0001\"\u0006\bÚ\u0001\u0010É\u0001R*\u0010Þ\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÜ\u0001\u0010Ç\u0001\"\u0006\bÝ\u0001\u0010É\u0001R*\u0010á\u0001\u001a\u00020\u001c2\u0007\u0010³\u0001\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bß\u0001\u0010Ç\u0001\"\u0006\bà\u0001\u0010É\u0001¨\u0006ã\u0001"}, m34209d2 = {"LH/y;", "LH/x;", "LE1/v;", "storage", "LF3/h;", "connectivityStateProvider", "LG3/a;", "deviceScreenManager", "LG0/c;", "notificationManager", "Lh/d;", "appsProvider", "LQ0/a;", "processManager", "Lx5/n;", "", "LE5/b;", "iconCache", "Lm3/e;", "bus", "Ly2/j;", "notificationIntentFactory", "Lm3/N;", "threading", "<init>", "(LE1/v;LF3/h;LG3/a;LG0/c;Lh/d;LQ0/a;Lx5/n;Lm3/e;Ly2/j;Lm3/N;)V", "", "uid", "", "enabled", "Le7/E;", "Kb", "(IZ)V", "ac", "()V", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "Wb", "(Lh/d$e;)V", "LT0/i;", "stateInfo", "Xb", "(LT0/i;)V", "Le7/n;", "LH/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Nb", "(I)Le7/n;", "LH/u;", "firewallRule", "Hb", "(ILH/u;)V", "Lkotlin/Function1;", "getter", "Pb", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "Vb", "", "LH/z;", "Mb", "()Ljava/util/Map;", "Lb", "currentNetworkType", "Yb", "(ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V", "applicationUid", "LH/w;", "strategy", "ec", "(ILH/w;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "appName", "fc", "(LH/w;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Ub", "(LH/w;)Z", "a5", "z8", "H6", "Lm3/s;", "M6", "(IZ)Lm3/s;", "n7", "notificationId", "Ta", "(I)V", "packageName", "D5", "(Ljava/lang/String;I)V", "m7", "(I)Z", "y8", "LH/C;", "", "F8", "L5", "Z6", "(I)LH/A;", "Ib", "l5", "(I)LH/u;", "Zb", "allowed", "U6", "(ILjava/lang/Boolean;)Lm3/s;", "e5", "T7", "k7", "state", "Z5", "J8", "N4", "gb", "R6", "Z4", "LX/a;", "Ob", "()LX/a;", "params", "Jb", "(LX/a;)V", "P7", "c", "LE1/v;", DateTokenConverter.CONVERTER_KEY, "LF3/h;", "e", "LG3/a;", "f", "LG0/c;", "g", "Lh/d;", "h", "LQ0/a;", IntegerTokenConverter.CONVERTER_KEY, "Lx5/n;", "j", "Lm3/e;", "k", "Ly2/j;", "l", "Lm3/N;", "", "m", "Ljava/lang/Object;", "globalRuleSync", "Lm3/L;", "n", "Lm3/L;", "singleThreadForAppRules", "o", "singleThreadForNotificationRules", "Ljava/util/HashMap;", "LH/y$e;", "LS4/e;", "Lkotlin/collections/HashMap;", "p", "Ljava/util/HashMap;", "notificationParamsWithIds", "q", "notificationsExecutor", "LH/y$g;", "r", "LH/y$g;", "temporaryAllowedApps", "Lj3/a;", "s", "Lj3/a;", "appRules", "t", "notificationRules", "Ljava/util/concurrent/ConcurrentHashMap;", "u", "Ljava/util/concurrent/ConcurrentHashMap;", "networkActivityEvents", "v", "usagePermissionCacheBox", "LH/B;", "value", "Tb", "()LH/B;", "dc", "(LH/B;)V", "globalRule", "Rb", "defaultGlobalRule", "", "Lz1/l;", "Qb", "()Ljava/util/List;", "bc", "(Ljava/util/List;)V", "customFirewallRules", "Lz1/k;", "Sb", "cc", "firewallNotificationRules", "G2", "()Z", "setEnabled", "(Z)V", "O1", "e8", "globalRuleEnabled", "Y2", "ua", "customRulesEnabled", "D2", "pa", "notificationsEnabled", "R5", "W8", "wifiInternetAccessAllowed", "lb", "da", "cellularInternetAccessAllowed", "z4", "U3", "wifiInternetAccessAllowedWhenDeviceScreenTurnedOff", "D9", "U5", "cellularInternetAccessAllowedWhenDeviceScreenTurnedOff", "u5", "N5", "roamingInternetState", "w", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallManagerImpl implements FirewallManager {

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x */
    public static final Logger2 f2885x = LoggerFactory.f756a.m1215b(Reflection.m34216b(FirewallManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FirewallSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConnectivityStateProvider connectivityStateProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DeviceScreenStateAssistant deviceScreenManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MemCache<String, Icon> iconCache;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final NotificationIntentFactory notificationIntentFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Object globalRuleSync;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForAppRules;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForNotificationRules;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final HashMap<NotificationParameters, NotificationId> notificationParamsWithIds;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SerialWorkExecutor notificationsExecutor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final C11773g temporaryAllowedApps;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, CustomFirewallRuleBundle>> appRules;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final CacheBox<Map<Integer, FirewallNotificationRule>> notificationRules;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final ConcurrentHashMap<NetworkActivityEvent, Long> networkActivityEvents;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final CacheBox<Boolean> usagePermissionCacheBox;

    /* JADX INFO: renamed from: H.y$A */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LH/u;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Map<Integer, ? extends CustomFirewallRuleBundle>> {
        public A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends CustomFirewallRuleBundle> invoke() {
            Map<Integer, ? extends CustomFirewallRuleBundle> map = (Map) FirewallManagerImpl.this.appRules.m33053b();
            return map == null ? Maps2.m28278h() : map;
        }
    }

    /* JADX INFO: renamed from: H.y$B */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LH/z;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements InterfaceC10177a<Map<Integer, ? extends FirewallNotificationRule>> {
        public B() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends FirewallNotificationRule> invoke() {
            Map<Integer, ? extends FirewallNotificationRule> map = (Map) FirewallManagerImpl.this.notificationRules.m33053b();
            return map == null ? Maps2.m28278h() : map;
        }
    }

    /* JADX INFO: renamed from: H.y$C */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "LH/u;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements InterfaceC10177a<OptionalHolder<CustomFirewallRuleBundle>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2909i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(int i10) {
            super(0);
            this.f2909i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<CustomFirewallRuleBundle> invoke() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            Object next;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2909i;
            List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                FirewallManagerImpl.INSTANCE.m4190a().debug("Failed to find custom firewall rule bundle for uid " + i10);
                return new OptionalHolder<>(null);
            }
            List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
            if (list == null) {
                FirewallManagerImpl.INSTANCE.m4190a().debug("No package names associated with uid " + i10);
                return new OptionalHolder<>(null);
            }
            Iterator it = listM28198b1.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) next).m40661h());
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (setM28202d1.contains(it2.next())) {
                        break loop0;
                    }
                }
            }
            PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) next;
            if (persistentCustomFirewallRuleBundle == null) {
                FirewallManagerImpl.INSTANCE.m4190a().debug("No rules found to be removed for packageNames " + list);
                return new OptionalHolder<>(null);
            }
            List<String> listM40661h = persistentCustomFirewallRuleBundle.m40661h();
            if (listM40661h == null || listM40661h.size() != list.size()) {
                FirewallManagerImpl.INSTANCE.m4190a().debug("App group for uid " + i10 + " has been changed. Old group: " + persistentCustomFirewallRuleBundle.m40661h() + ", new group: " + list);
                break;
            }
            List listM28198b2 = _Collections.m28198b1(listM40661h);
            for (String str : list) {
                if (!listM28198b2.contains(str)) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("App group for uid " + i10 + " has been changed. Old group: " + persistentCustomFirewallRuleBundle.m40661h() + ", new group: " + list);
                    break;
                }
                listM28198b2.remove(str);
            }
            listM28198b1.remove(persistentCustomFirewallRuleBundle);
            firewallManagerImpl.m4177bc(listM28198b1);
            FirewallManagerImpl.this.appRules.m33058g();
            return new OptionalHolder<>(customFirewallRuleBundle);
        }
    }

    /* JADX INFO: renamed from: H.y$D */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements InterfaceC10177a<Unit> {
        public D() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.storage.mo2789c3(null);
            FirewallManagerImpl.this.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$E */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements InterfaceC10177a<Unit> {
        public E() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.storage.mo2788b3(null);
            FirewallManagerImpl.this.notificationRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$F */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2913i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f2914j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(int i10, Boolean bool) {
            super(0);
            this.f2913i = i10;
            this.f2914j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2913i;
            Boolean bool = this.f2914j;
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                customFirewallRuleBundle = null;
            } else {
                customFirewallRuleBundle.m40662i(bool);
            }
            if (customFirewallRuleBundle != null) {
                List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
                List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
                if (list == null) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("No group associated with UID " + i10 + ", cannot assemble custom firewall rule bundle");
                    return;
                }
                loop0: for (Object obj2 : listM28198b1) {
                    Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) obj2).m40661h());
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (setM28202d1.contains(it.next())) {
                            obj = obj2;
                            break loop0;
                        }
                    }
                }
                PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) obj;
                if (persistentCustomFirewallRuleBundle == null) {
                    PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = new PersistentCustomFirewallRuleBundle(list, null, null, null, null, null, 62, null);
                    persistentCustomFirewallRuleBundle2.m40662i(bool);
                    listM28198b1.add(persistentCustomFirewallRuleBundle2);
                } else {
                    customFirewallRuleBundle.m40662i(bool);
                    persistentCustomFirewallRuleBundle.m40662i(customFirewallRuleBundle.getInternetOnCellularIsAllowed());
                    persistentCustomFirewallRuleBundle.m40663j(customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40664k(customFirewallRuleBundle.getInternetOnWiFiIsAllowed());
                    persistentCustomFirewallRuleBundle.m40665l(customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40666m(customFirewallRuleBundle.getInternetRoamingState());
                }
                firewallManagerImpl.m4177bc(listM28198b1);
            } else {
                CustomFirewallRuleBundle customFirewallRuleBundle2 = new CustomFirewallRuleBundle(i10);
                customFirewallRuleBundle2.m40662i(bool);
                Unit unit = Unit.f31232a;
                firewallManagerImpl.m4159Hb(i10, customFirewallRuleBundle2);
            }
            firewallManagerImpl.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$G */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2916i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f2917j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(int i10, Boolean bool) {
            super(0);
            this.f2916i = i10;
            this.f2917j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2916i;
            Boolean bool = this.f2917j;
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                customFirewallRuleBundle = null;
            } else {
                customFirewallRuleBundle.m40663j(bool);
            }
            if (customFirewallRuleBundle != null) {
                List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
                List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
                if (list == null) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("No group associated with UID " + i10 + ", cannot assemble custom firewall rule bundle");
                    return;
                }
                loop0: for (Object obj2 : listM28198b1) {
                    Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) obj2).m40661h());
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (setM28202d1.contains(it.next())) {
                            obj = obj2;
                            break loop0;
                        }
                    }
                }
                PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) obj;
                if (persistentCustomFirewallRuleBundle == null) {
                    PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = new PersistentCustomFirewallRuleBundle(list, null, null, null, null, null, 62, null);
                    persistentCustomFirewallRuleBundle2.m40663j(bool);
                    listM28198b1.add(persistentCustomFirewallRuleBundle2);
                } else {
                    customFirewallRuleBundle.m40663j(bool);
                    persistentCustomFirewallRuleBundle.m40662i(customFirewallRuleBundle.getInternetOnCellularIsAllowed());
                    persistentCustomFirewallRuleBundle.m40663j(customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40664k(customFirewallRuleBundle.getInternetOnWiFiIsAllowed());
                    persistentCustomFirewallRuleBundle.m40665l(customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40666m(customFirewallRuleBundle.getInternetRoamingState());
                }
                firewallManagerImpl.m4177bc(listM28198b1);
            } else {
                CustomFirewallRuleBundle customFirewallRuleBundle2 = new CustomFirewallRuleBundle(i10);
                customFirewallRuleBundle2.m40663j(bool);
                Unit unit = Unit.f31232a;
                firewallManagerImpl.m4159Hb(i10, customFirewallRuleBundle2);
            }
            firewallManagerImpl.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$H */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2919i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f2920j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(int i10, boolean z9) {
            super(0);
            this.f2919i = i10;
            this.f2920j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m4162Kb(this.f2919i, this.f2920j);
        }
    }

    /* JADX INFO: renamed from: H.y$I */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2922i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f2923j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(int i10, boolean z9) {
            super(0);
            this.f2922i = i10;
            this.f2923j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m4162Kb(this.f2922i, this.f2923j);
        }
    }

    /* JADX INFO: renamed from: H.y$J */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2925i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f2926j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(int i10, Boolean bool) {
            super(0);
            this.f2925i = i10;
            this.f2926j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2925i;
            Boolean bool = this.f2926j;
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                customFirewallRuleBundle = null;
            } else {
                customFirewallRuleBundle.m40666m(bool);
            }
            if (customFirewallRuleBundle != null) {
                List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
                List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
                if (list == null) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("No group associated with UID " + i10 + ", cannot assemble custom firewall rule bundle");
                    return;
                }
                loop0: for (Object obj2 : listM28198b1) {
                    Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) obj2).m40661h());
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (setM28202d1.contains(it.next())) {
                            obj = obj2;
                            break loop0;
                        }
                    }
                }
                PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) obj;
                if (persistentCustomFirewallRuleBundle == null) {
                    PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = new PersistentCustomFirewallRuleBundle(list, null, null, null, null, null, 62, null);
                    persistentCustomFirewallRuleBundle2.m40666m(bool);
                    listM28198b1.add(persistentCustomFirewallRuleBundle2);
                } else {
                    customFirewallRuleBundle.m40666m(bool);
                    persistentCustomFirewallRuleBundle.m40662i(customFirewallRuleBundle.getInternetOnCellularIsAllowed());
                    persistentCustomFirewallRuleBundle.m40663j(customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40664k(customFirewallRuleBundle.getInternetOnWiFiIsAllowed());
                    persistentCustomFirewallRuleBundle.m40665l(customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40666m(customFirewallRuleBundle.getInternetRoamingState());
                }
                firewallManagerImpl.m4177bc(listM28198b1);
            } else {
                CustomFirewallRuleBundle customFirewallRuleBundle2 = new CustomFirewallRuleBundle(i10);
                customFirewallRuleBundle2.m40666m(bool);
                Unit unit = Unit.f31232a;
                firewallManagerImpl.m4159Hb(i10, customFirewallRuleBundle2);
            }
            firewallManagerImpl.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$K */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2928i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f2929j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(int i10, Boolean bool) {
            super(0);
            this.f2928i = i10;
            this.f2929j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2928i;
            Boolean bool = this.f2929j;
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                customFirewallRuleBundle = null;
            } else {
                customFirewallRuleBundle.m40664k(bool);
            }
            if (customFirewallRuleBundle != null) {
                List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
                List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
                if (list == null) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("No group associated with UID " + i10 + ", cannot assemble custom firewall rule bundle");
                    return;
                }
                loop0: for (Object obj2 : listM28198b1) {
                    Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) obj2).m40661h());
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (setM28202d1.contains(it.next())) {
                            obj = obj2;
                            break loop0;
                        }
                    }
                }
                PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) obj;
                if (persistentCustomFirewallRuleBundle == null) {
                    PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = new PersistentCustomFirewallRuleBundle(list, null, null, null, null, null, 62, null);
                    persistentCustomFirewallRuleBundle2.m40664k(bool);
                    listM28198b1.add(persistentCustomFirewallRuleBundle2);
                } else {
                    customFirewallRuleBundle.m40664k(bool);
                    persistentCustomFirewallRuleBundle.m40662i(customFirewallRuleBundle.getInternetOnCellularIsAllowed());
                    persistentCustomFirewallRuleBundle.m40663j(customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40664k(customFirewallRuleBundle.getInternetOnWiFiIsAllowed());
                    persistentCustomFirewallRuleBundle.m40665l(customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40666m(customFirewallRuleBundle.getInternetRoamingState());
                }
                firewallManagerImpl.m4177bc(listM28198b1);
            } else {
                CustomFirewallRuleBundle customFirewallRuleBundle2 = new CustomFirewallRuleBundle(i10);
                customFirewallRuleBundle2.m40664k(bool);
                Unit unit = Unit.f31232a;
                firewallManagerImpl.m4159Hb(i10, customFirewallRuleBundle2);
            }
            firewallManagerImpl.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$L */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2931i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Boolean f2932j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(int i10, Boolean bool) {
            super(0);
            this.f2931i = i10;
            this.f2932j = bool;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2931i;
            Boolean bool = this.f2932j;
            Map map = (Map) firewallManagerImpl.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(i10))) == null) {
                customFirewallRuleBundle = null;
            } else {
                customFirewallRuleBundle.m40665l(bool);
            }
            if (customFirewallRuleBundle != null) {
                List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
                List<String> list = firewallManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(i10));
                if (list == null) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("No group associated with UID " + i10 + ", cannot assemble custom firewall rule bundle");
                    return;
                }
                loop0: for (Object obj2 : listM28198b1) {
                    Set setM28202d1 = _Collections.m28202d1(((PersistentCustomFirewallRuleBundle) obj2).m40661h());
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (setM28202d1.contains(it.next())) {
                            obj = obj2;
                            break loop0;
                        }
                    }
                }
                PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle = (PersistentCustomFirewallRuleBundle) obj;
                if (persistentCustomFirewallRuleBundle == null) {
                    PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = new PersistentCustomFirewallRuleBundle(list, null, null, null, null, null, 62, null);
                    persistentCustomFirewallRuleBundle2.m40665l(bool);
                    listM28198b1.add(persistentCustomFirewallRuleBundle2);
                } else {
                    customFirewallRuleBundle.m40665l(bool);
                    persistentCustomFirewallRuleBundle.m40662i(customFirewallRuleBundle.getInternetOnCellularIsAllowed());
                    persistentCustomFirewallRuleBundle.m40663j(customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40664k(customFirewallRuleBundle.getInternetOnWiFiIsAllowed());
                    persistentCustomFirewallRuleBundle.m40665l(customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                    persistentCustomFirewallRuleBundle.m40666m(customFirewallRuleBundle.getInternetRoamingState());
                }
                firewallManagerImpl.m4177bc(listM28198b1);
            } else {
                CustomFirewallRuleBundle customFirewallRuleBundle2 = new CustomFirewallRuleBundle(i10);
                customFirewallRuleBundle2.m40665l(bool);
                Unit unit = Unit.f31232a;
                firewallManagerImpl.m4159Hb(i10, customFirewallRuleBundle2);
            }
            firewallManagerImpl.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$M */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class M extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2934i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC0712w f2935j;

        /* JADX INFO: renamed from: H.y$M$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallManagerImpl f2936e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f2937i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC0712w f2938j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f2939k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f2940l;

            /* JADX INFO: renamed from: H.y$M$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10893a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Intent f2941e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10893a(Intent intent) {
                    super(2);
                    this.f2941e = intent;
                }

                /* JADX INFO: renamed from: a */
                public final void m4184a(PendingIntentPackager onClick, Context it) {
                    Intrinsics3.m34267g(onClick, "$this$onClick");
                    Intrinsics3.m34267g(it, "it");
                    onClick.m7191h(this.f2941e);
                    onClick.m7190g(268435456);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                    m4184a(pendingIntentPackager, context);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: H.y$M$a$b */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f2942e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f2943i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Context f2944j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i10, String str, Context context) {
                    super(2);
                    this.f2942e = i10;
                    this.f2943i = str;
                    this.f2944j = context;
                }

                /* JADX INFO: renamed from: a */
                public final void m4185a(ActionButtonPackager button, Context it) {
                    Intrinsics3.m34267g(button, "$this$button");
                    Intrinsics3.m34267g(it, "it");
                    button.getText().m29801g(C7996l.f30079ka);
                    button.m7191h(new Intent("Allow app temporary").putExtra("uid", this.f2942e).putExtra("package name", this.f2943i).setPackage(this.f2944j.getPackageName()));
                    button.m7190g(BasicMeasure.EXACTLY);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
                    m4185a(actionButtonPackager, context);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: H.y$M$a$c */
            /* JADX INFO: compiled from: FirewallManagerImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/a;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function2<ActionButtonPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f2945e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f2946i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Context f2947j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(int i10, String str, Context context) {
                    super(2);
                    this.f2945e = i10;
                    this.f2946i = str;
                    this.f2947j = context;
                }

                /* JADX INFO: renamed from: a */
                public final void m4186a(ActionButtonPackager button, Context it) {
                    Intrinsics3.m34267g(button, "$this$button");
                    Intrinsics3.m34267g(it, "it");
                    button.getText().m29801g(C7996l.f30122la);
                    button.m7191h(new Intent("Mute app").putExtra("uid", this.f2945e).putExtra("package name", this.f2946i).setPackage(this.f2947j.getPackageName()));
                    button.m7190g(BasicMeasure.EXACTLY);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ActionButtonPackager actionButtonPackager, Context context) {
                    m4186a(actionButtonPackager, context);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallManagerImpl firewallManagerImpl, String str, AbstractC0712w abstractC0712w, String str2, int i10) {
                super(2);
                this.f2936e = firewallManagerImpl;
                this.f2937i = str;
                this.f2938j = abstractC0712w;
                this.f2939k = str2;
                this.f2940l = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m4183a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                Drawable drawable;
                Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
                Intrinsics3.m34267g(context, "context");
                HashMap map = this.f2936e.notificationParamsWithIds;
                String str = this.f2937i;
                FirewallManagerImpl firewallManagerImpl = this.f2936e;
                AbstractC0712w abstractC0712w = this.f2938j;
                String str2 = this.f2939k;
                int i10 = this.f2940l;
                synchronized (map) {
                    try {
                        TextHolder title = notificationBuilderPackager.getTitle();
                        String string = context.getString(C7996l.f29602Z9, str);
                        Intrinsics3.m34266f(string, "getString(...)");
                        title.m29802h(string);
                        notificationBuilderPackager.m6851x(new NotificationCompat.BigTextStyle().bigText(firewallManagerImpl.m4181fc(abstractC0712w, context, str)));
                        if (firewallManagerImpl.notificationParamsWithIds.size() <= 1 || !AndroidVersion.f36465a.m33751h()) {
                            notificationBuilderPackager.m6850w(C7989e.f27317B);
                        } else {
                            Icon icon = (Icon) firewallManagerImpl.iconCache.m39907i(str2);
                            notificationBuilderPackager.m6848u((icon == null || (drawable = icon.getDrawable()) == null) ? null : androidx.core.graphics.drawable.Drawable.toBitmap$default(drawable, 0, 0, null, 7, null));
                        }
                        if (AndroidVersion.f36465a.m33751h()) {
                            notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String().m1366d();
                        } else {
                            ColorHolder colorHolder = notificationBuilderPackager.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String();
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
                            colorHolder.m1367e(Integer.valueOf(ColorExtensions.m40365a(applicationContext, C7986b.f27267A)));
                        }
                        notificationBuilderPackager.m6847t(true);
                        Intent intentMo40361b = firewallManagerImpl.notificationIntentFactory.mo40361b(context, NotificationRoute.FirewallQuickActions);
                        if (intentMo40361b != null) {
                            intentMo40361b.setAction("Manage firewall settings").putExtra("global rule", firewallManagerImpl.m4172Ub(abstractC0712w)).putExtra("package name", str2).putExtra("firewall quick actions search query", str);
                            notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new C10893a(intentMo40361b));
                        }
                        PendingIntentReceiver pendingIntentReceiver = PendingIntentReceiver.BroadcastReceiver;
                        notificationBuilderPackager.m6832e(pendingIntentReceiver, new b(i10, str2, context));
                        notificationBuilderPackager.m6832e(pendingIntentReceiver, new c(i10, str2, context));
                        Unit unit = Unit.f31232a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m4183a(notificationBuilderPackager, context);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: H.y$M$b */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LH/y$e;", "<anonymous parameter 0>", "LS4/e;", "id", "", "a", "(LH/y$e;LS4/e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationParameters, NotificationId, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ NotificationId f2948e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(NotificationId notificationId) {
                super(2);
                this.f2948e = notificationId;
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean mo40893invoke(NotificationParameters notificationParameters, NotificationId id) {
                Intrinsics3.m34267g(notificationParameters, "<anonymous parameter 0>");
                Intrinsics3.m34267g(id, "id");
                return Boolean.valueOf(id.getValue() != this.f2948e.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(int i10, AbstractC0712w abstractC0712w) {
            super(0);
            this.f2934i = i10;
            this.f2935j = abstractC0712w;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            Tuples tuplesM27680a;
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2934i;
            AbstractC0712w abstractC0712w = this.f2935j;
            synchronized (map) {
                if (!firewallManagerImpl.mo4084D2()) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("Don't show the notification since 'firewall' notifications are disabled");
                    return;
                }
                Map<Integer, FirewallNotificationRule> mapMo4089H6 = firewallManagerImpl.mo4089H6();
                FirewallNotificationRule firewallNotificationRule = mapMo4089H6.get(Integer.valueOf(i10));
                if (firewallNotificationRule != null && !firewallNotificationRule.getNotificationEnabled()) {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("Don't show the notification since 'firewall' notifications for " + mapMo4089H6.get(Integer.valueOf(i10)) + " are disabled");
                    return;
                }
                NotificationParameters notificationParameters = new NotificationParameters(i10, abstractC0712w.getCode());
                if (firewallManagerImpl.notificationParamsWithIds.containsKey(notificationParameters)) {
                    return;
                }
                Iterator<T> it = firewallManagerImpl.appsProvider.mo29372a(false).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((AppsProvider.d) next).getUid() != i10);
                AppsProvider.d dVar = (AppsProvider.d) next;
                if (dVar == null || (tuplesM27680a = Tuples3.m27680a(dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName())) == null) {
                    return;
                }
                String str = (String) tuplesM27680a.m27664a();
                String str2 = (String) tuplesM27680a.m27665b();
                firewallManagerImpl.notificationParamsWithIds.put(notificationParameters, C11772f.f2953b);
                NotificationId notificationIdM10818b = NotificationManager2.a.m10818b(firewallManagerImpl.notificationManager, ChannelInfo.Firewall, new a(firewallManagerImpl, str, abstractC0712w, str2, i10), null, 4, null);
                firewallManagerImpl.notificationParamsWithIds.put(notificationParameters, notificationIdM10818b);
                if (firewallManagerImpl.notificationParamsWithIds.size() == 2) {
                    Map.Entry entryM39827a = MapExtensions.m39827a(firewallManagerImpl.notificationParamsWithIds, new b(notificationIdM10818b));
                    if (entryM39827a == null) {
                        return;
                    } else {
                        firewallManagerImpl.notificationManager.m10786A((NotificationId) entryM39827a.getValue());
                    }
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: H.y$N */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class N extends Lambda implements InterfaceC10177a<Boolean> {
        public N() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(FirewallManagerImpl.this.processManager.mo10118b());
        }
    }

    /* JADX INFO: renamed from: H.y$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11767a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public C11767a(Object obj) {
            super(1, obj, FirewallManagerImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4188b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FirewallManagerImpl) this.receiver).m4148Xb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m4188b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: H.y$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11768b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public C11768b(Object obj) {
            super(1, obj, FirewallManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4189b(AppsProvider.e p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FirewallManagerImpl) this.receiver).m4147Wb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m4189b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: H.y$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11769c extends Lambda implements InterfaceC10177a<Unit> {
        public C11769c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m4173Vb();
        }
    }

    /* JADX INFO: renamed from: H.y$d, reason: case insensitive filesystem and from kotlin metadata */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m34209d2 = {"LH/y$d;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "", "ALLOWED_APP_FOREGROUND_CHECK_DELAY", "J", "ALLOWED_APP_TTL", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m4190a() {
            return FirewallManagerImpl.f2885x;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H.y$e, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m34209d2 = {"LH/y$e;", "", "", "uid", "strategyType", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "getStrategyType", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class NotificationParameters {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int strategyType;

        public NotificationParameters(int i10, int i11) {
            this.uid = i10;
            this.strategyType = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationParameters)) {
                return false;
            }
            NotificationParameters notificationParameters = (NotificationParameters) other;
            return this.uid == notificationParameters.uid && this.strategyType == notificationParameters.strategyType;
        }

        public int hashCode() {
            return (Integer.hashCode(this.uid) * 31) + Integer.hashCode(this.strategyType);
        }

        public String toString() {
            return "NotificationParameters(uid=" + this.uid + ", strategyType=" + this.strategyType + ")";
        }
    }

    /* JADX INFO: renamed from: H.y$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LH/y$f;", "LS4/e;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11772f extends NotificationId {

        /* JADX INFO: renamed from: b */
        public static final C11772f f2953b = new C11772f();

        public C11772f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: H.y$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\rJ+\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R?\u0010\u001b\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f0\u0015j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f`\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"LH/y$g;", "", "<init>", "(LH/y;)V", "", "packageName", "", "uid", "Le7/E;", "b", "(Ljava/lang/String;I)V", "", DateTokenConverter.CONVERTER_KEY, "(I)Z", "e", "Le7/n;", "app", "", "delay", "f", "(Le7/n;J)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "a", "Ljava/util/HashSet;", "c", "()Ljava/util/HashSet;", "apps", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C11773g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HashSet<Tuples<String, Integer>> apps = new HashSet<>();

        /* JADX INFO: renamed from: H.y$g$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Tuples<String, Integer> f2957i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FirewallManagerImpl f2958j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Tuples<String, Integer> tuples, FirewallManagerImpl firewallManagerImpl) {
                super(0);
                this.f2957i = tuples;
                this.f2958j = firewallManagerImpl;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                HashSet<Tuples<String, Integer>> hashSetM4194c = C11773g.this.m4194c();
                C11773g c11773g = C11773g.this;
                Tuples<String, Integer> tuples = this.f2957i;
                FirewallManagerImpl firewallManagerImpl = this.f2958j;
                synchronized (hashSetM4194c) {
                    try {
                        if (c11773g.m4194c().contains(tuples)) {
                            if (firewallManagerImpl.processManager.mo10117a(tuples.m27666c())) {
                                Logger2 logger2M4190a = FirewallManagerImpl.INSTANCE.m4190a();
                                String strM27666c = tuples.m27666c();
                                logger2M4190a.debug("Application " + ((Object) strM27666c) + " with uid " + tuples.m27667d() + " is still foreground, reschedule 'foreground state' check");
                                c11773g.m4197f(tuples, 10000L);
                            } else {
                                Logger2 logger2M4190a2 = FirewallManagerImpl.INSTANCE.m4190a();
                                String strM27666c2 = tuples.m27666c();
                                logger2M4190a2.debug("Application " + ((Object) strM27666c2) + " with uid " + tuples.m27667d() + " is not foreground anymore");
                                c11773g.m4194c().remove(tuples);
                            }
                        }
                        Unit unit = Unit.f31232a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public C11773g() {
        }

        /* JADX INFO: renamed from: b */
        public final void m4193b(String packageName, int uid) {
            Object next;
            Intrinsics3.m34267g(packageName, "packageName");
            synchronized (this.apps) {
                try {
                    Iterator<T> it = this.apps.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics3.m34262b(((Tuples) next).m27666c(), packageName));
                    if (next == null) {
                        FirewallManagerImpl.INSTANCE.m4190a().debug("Adding app " + packageName + " with uid " + uid + " to the temporary allowed apps");
                        this.apps.add(Tuples3.m27680a(packageName, Integer.valueOf(uid)));
                        m4197f(Tuples3.m27680a(packageName, Integer.valueOf(uid)), 60000L);
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final HashSet<Tuples<String, Integer>> m4194c() {
            return this.apps;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m4195d(int uid) {
            Object next;
            boolean z9;
            synchronized (this.apps) {
                Iterator<T> it = this.apps.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Number) ((Tuples) next).m27667d()).intValue() != uid);
                z9 = next != null;
            }
            return z9;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m4196e(int uid) {
            Object next;
            boolean zRemove;
            synchronized (this.apps) {
                try {
                    HashSet<Tuples<String, Integer>> hashSet = this.apps;
                    Iterator<T> it = hashSet.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((Number) ((Tuples) next).m27667d()).intValue() != uid);
                    zRemove = TypeIntrinsics.m34229a(hashSet).remove(next);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zRemove;
        }

        /* JADX INFO: renamed from: f */
        public final void m4197f(Tuples<String, Integer> app, long delay) {
            FirewallManagerImpl.this.threading.getBackground().mo34930a(delay, new a(app, FirewallManagerImpl.this));
        }
    }

    /* JADX INFO: renamed from: H.y$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11774h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2959a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.Cellular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.WiFi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.Any.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2959a = iArr;
        }
    }

    /* JADX INFO: renamed from: H.y$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11775i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2961i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CustomFirewallRuleBundle f2962j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11775i(int i10, CustomFirewallRuleBundle customFirewallRuleBundle) {
            super(0);
            this.f2961i = i10;
            this.f2962j = customFirewallRuleBundle;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m4159Hb(this.f2961i, this.f2962j);
            FirewallManagerImpl.this.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11776j extends FunctionReferenceImpl implements InterfaceC10177a<Map<Integer, ? extends CustomFirewallRuleBundle>> {
        public C11776j(Object obj) {
            super(0, obj, FirewallManagerImpl.class, "assembleAppRules", "assembleAppRules()Ljava/util/Map;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, CustomFirewallRuleBundle> invoke() {
            return ((FirewallManagerImpl) this.receiver).m4163Lb();
        }
    }

    /* JADX INFO: renamed from: H.y$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11777k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<PersistentCustomFirewallRuleBundle> f2964i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C11777k(List<? extends PersistentCustomFirewallRuleBundle> list) {
            super(0);
            this.f2964i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            List<PersistentCustomFirewallRuleBundle> list = this.f2964i;
            List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4168Qb());
            listM28198b1.clear();
            listM28198b1.addAll(list);
            firewallManagerImpl.m4177bc(listM28198b1);
            FirewallManagerImpl.this.appRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11778l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<PersistedFirewallNotificationRule> f2966i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C11778l(List<? extends PersistedFirewallNotificationRule> list) {
            super(0);
            this.f2966i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            List<PersistedFirewallNotificationRule> list = this.f2966i;
            List listM28198b1 = _Collections.m28198b1(firewallManagerImpl.m4170Sb());
            listM28198b1.clear();
            listM28198b1.addAll(list);
            firewallManagerImpl.m4178cc(listM28198b1);
            FirewallManagerImpl.this.notificationRules.m33058g();
        }
    }

    /* JADX INFO: renamed from: H.y$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LH/A;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11779m extends Lambda implements InterfaceC10177a<Tuples<? extends AbstractC0687A, ? extends NetworkType>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2968i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ NetworkType f2969j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f2970k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f2971l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11779m(int i10, NetworkType networkType, boolean z9, boolean z10) {
            super(0);
            this.f2968i = i10;
            this.f2969j = networkType;
            this.f2970k = z9;
            this.f2971l = z10;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x005f  */
        /* JADX WARN: Code duplicated, block: B:19:0x006d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:24:0x0088  */
        /* JADX WARN: Code duplicated, block: B:25:0x008f  */
        /* JADX WARN: Code duplicated, block: B:27:0x0099 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009b  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:33:0x00af  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x00db  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:50:0x00fc A[PHI: r0
  0x00fc: PHI (r0v32 java.lang.Object) = 
  (r0v14 java.lang.Object)
  (r0v15 java.lang.Object)
  (r0v16 java.lang.Object)
  (r0v17 java.lang.Object)
  (r0v20 java.lang.Object)
  (r0v21 java.lang.Object)
  (r0v22 java.lang.Object)
  (r0v23 java.lang.Object)
  (r0v26 java.lang.Object)
  (r0v27 java.lang.Object)
  (r0v49 java.lang.Object)
 binds: [B:85:0x01a4, B:84:0x019d, B:82:0x0194, B:78:0x0185, B:73:0x016d, B:72:0x0167, B:70:0x015f, B:66:0x0151, B:59:0x0131, B:57:0x0129, B:49:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:51:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:53:0x0111  */
        /* JADX WARN: Code duplicated, block: B:54:0x0120 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:55:0x0122  */
        /* JADX WARN: Code duplicated, block: B:57:0x0129  */
        /* JADX WARN: Code duplicated, block: B:58:0x012f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:59:0x0131  */
        /* JADX WARN: Code duplicated, block: B:60:0x0137  */
        /* JADX WARN: Code duplicated, block: B:62:0x013d  */
        /* JADX WARN: Code duplicated, block: B:64:0x014b  */
        /* JADX WARN: Code duplicated, block: B:66:0x0151  */
        /* JADX WARN: Code duplicated, block: B:67:0x0157  */
        /* JADX WARN: Code duplicated, block: B:69:0x015d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:71:0x0165 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:72:0x0167  */
        /* JADX WARN: Code duplicated, block: B:73:0x016d  */
        /* JADX WARN: Code duplicated, block: B:74:0x0173  */
        /* JADX WARN: Code duplicated, block: B:76:0x017f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0185  */
        /* JADX WARN: Code duplicated, block: B:79:0x018c  */
        /* JADX WARN: Code duplicated, block: B:81:0x0192 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:83:0x019b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:84:0x019d  */
        /* JADX WARN: Code duplicated, block: B:85:0x01a4  */
        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends AbstractC0687A, ? extends NetworkType> invoke() {
            FirewallManagerImpl firewallManagerImpl;
            NetworkType networkType;
            boolean z9;
            boolean z10;
            GlobalFirewallRule globalFirewallRuleM4171Tb;
            NetworkType networkType2;
            NetworkType networkType3;
            Object c0698i;
            boolean internetRoamingState;
            CustomFirewallRuleBundle customFirewallRuleBundle;
            NetworkType networkType4;
            NetworkType networkType5;
            Boolean internetOnWiFiIsAllowed;
            Boolean bool;
            Boolean bool2;
            Boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;
            Boolean internetOnCellularIsAllowed;
            Boolean bool3;
            Boolean bool4;
            Boolean internetOnCellularIsAllowedWhenScreenTurnedOff;
            Map map = (Map) FirewallManagerImpl.this.appRules.m33053b();
            Object obj = null;
            if (map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(this.f2968i))) == null) {
                firewallManagerImpl = FirewallManagerImpl.this;
                networkType = this.f2969j;
                z9 = this.f2970k;
                z10 = this.f2971l;
                globalFirewallRuleM4171Tb = firewallManagerImpl.m4171Tb();
                if (firewallManagerImpl.mo4095O1()) {
                    if (z9) {
                        internetRoamingState = globalFirewallRuleM4171Tb.getInternetRoamingState();
                        if (internetRoamingState) {
                            c0698i = new C0697h(networkType);
                        } else {
                            if (internetRoamingState) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c0698i = new C0707r(networkType);
                        }
                    } else {
                        networkType2 = NetworkType.Cellular;
                        networkType3 = NetworkType.Any;
                        if (EnumExtensions.m39821a(networkType, networkType2, networkType3)) {
                            if (!globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowed()) {
                                c0698i = new C0705p(networkType);
                            } else if (globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowedWhenScreenTurnedOff() && z10) {
                                c0698i = new C0706q(networkType);
                            } else if (z10) {
                                c0698i = new C0696g(networkType);
                            } else {
                                c0698i = new C0695f(networkType);
                            }
                        } else if (EnumExtensions.m39821a(networkType, NetworkType.WiFi, networkType3)) {
                            if (!globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowed()) {
                                c0698i = new C0708s(networkType);
                            } else if (globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() && z10) {
                                c0698i = new C0709t(networkType);
                            } else if (z10) {
                                c0698i = new C0699j(networkType);
                            } else {
                                c0698i = new C0698i(networkType);
                            }
                        }
                    }
                    obj = c0698i;
                } else {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                }
            } else {
                FirewallManagerImpl firewallManagerImpl2 = FirewallManagerImpl.this;
                NetworkType networkType6 = this.f2969j;
                boolean z11 = this.f2970k;
                boolean z12 = this.f2971l;
                if (firewallManagerImpl2.mo4106Y2()) {
                    if (z11) {
                        Boolean internetRoamingState2 = customFirewallRuleBundle.getInternetRoamingState();
                        if (Intrinsics3.m34262b(internetRoamingState2, Boolean.TRUE)) {
                            c0698i = new C0692c(networkType6);
                        } else if (Intrinsics3.m34262b(internetRoamingState2, Boolean.FALSE)) {
                            c0698i = new C0702m(networkType6);
                        } else {
                            networkType4 = NetworkType.Cellular;
                            networkType5 = NetworkType.Any;
                            if (EnumExtensions.m39821a(networkType6, networkType4, networkType5)) {
                                internetOnCellularIsAllowed = customFirewallRuleBundle.getInternetOnCellularIsAllowed();
                                bool3 = Boolean.TRUE;
                                if (Intrinsics3.m34262b(internetOnCellularIsAllowed, bool3)) {
                                    c0698i = new C0690a(networkType6);
                                } else {
                                    bool4 = Boolean.FALSE;
                                    if (Intrinsics3.m34262b(internetOnCellularIsAllowed, bool4)) {
                                        c0698i = new C0700k(networkType6);
                                    } else {
                                        internetOnCellularIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                                        if (Intrinsics3.m34262b(internetOnCellularIsAllowedWhenScreenTurnedOff, bool3)) {
                                            if (z12) {
                                                c0698i = new C0691b(networkType6);
                                            }
                                        } else if (!Intrinsics3.m34262b(internetOnCellularIsAllowedWhenScreenTurnedOff, bool4) && z12) {
                                            c0698i = new C0701l(networkType6);
                                        }
                                    }
                                }
                            } else if (EnumExtensions.m39821a(networkType6, NetworkType.WiFi, networkType5)) {
                                internetOnWiFiIsAllowed = customFirewallRuleBundle.getInternetOnWiFiIsAllowed();
                                bool = Boolean.TRUE;
                                if (Intrinsics3.m34262b(internetOnWiFiIsAllowed, bool)) {
                                    c0698i = new C0693d(networkType6);
                                } else {
                                    bool2 = Boolean.FALSE;
                                    if (Intrinsics3.m34262b(internetOnWiFiIsAllowed, bool2)) {
                                        c0698i = new C0703n(networkType6);
                                    } else {
                                        internetOnWiFiIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                                        if (Intrinsics3.m34262b(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool)) {
                                            if (z12) {
                                                c0698i = new C0694e(networkType6);
                                            }
                                        } else if (!Intrinsics3.m34262b(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool2) && z12) {
                                            c0698i = new C0704o(networkType6);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        networkType4 = NetworkType.Cellular;
                        networkType5 = NetworkType.Any;
                        if (EnumExtensions.m39821a(networkType6, networkType4, networkType5)) {
                            internetOnCellularIsAllowed = customFirewallRuleBundle.getInternetOnCellularIsAllowed();
                            bool3 = Boolean.TRUE;
                            if (Intrinsics3.m34262b(internetOnCellularIsAllowed, bool3)) {
                                c0698i = new C0690a(networkType6);
                            } else {
                                bool4 = Boolean.FALSE;
                                if (Intrinsics3.m34262b(internetOnCellularIsAllowed, bool4)) {
                                    c0698i = new C0700k(networkType6);
                                } else {
                                    internetOnCellularIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                                    if (Intrinsics3.m34262b(internetOnCellularIsAllowedWhenScreenTurnedOff, bool3)) {
                                        if (z12) {
                                            c0698i = new C0691b(networkType6);
                                        }
                                    } else if (!Intrinsics3.m34262b(internetOnCellularIsAllowedWhenScreenTurnedOff, bool4)) {
                                    }
                                }
                            }
                        } else if (EnumExtensions.m39821a(networkType6, NetworkType.WiFi, networkType5)) {
                            internetOnWiFiIsAllowed = customFirewallRuleBundle.getInternetOnWiFiIsAllowed();
                            bool = Boolean.TRUE;
                            if (Intrinsics3.m34262b(internetOnWiFiIsAllowed, bool)) {
                                c0698i = new C0693d(networkType6);
                            } else {
                                bool2 = Boolean.FALSE;
                                if (Intrinsics3.m34262b(internetOnWiFiIsAllowed, bool2)) {
                                    c0698i = new C0703n(networkType6);
                                } else {
                                    internetOnWiFiIsAllowedWhenScreenTurnedOff = customFirewallRuleBundle.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                                    if (Intrinsics3.m34262b(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool)) {
                                        if (z12) {
                                            c0698i = new C0694e(networkType6);
                                        }
                                    } else if (!Intrinsics3.m34262b(internetOnWiFiIsAllowedWhenScreenTurnedOff, bool2)) {
                                    }
                                }
                            }
                        }
                    }
                    if (c0698i != null) {
                        obj = c0698i;
                    } else {
                        firewallManagerImpl = FirewallManagerImpl.this;
                        networkType = this.f2969j;
                        z9 = this.f2970k;
                        z10 = this.f2971l;
                        globalFirewallRuleM4171Tb = firewallManagerImpl.m4171Tb();
                        if (firewallManagerImpl.mo4095O1()) {
                            FirewallManagerImpl.INSTANCE.m4190a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                        } else {
                            if (z9) {
                                internetRoamingState = globalFirewallRuleM4171Tb.getInternetRoamingState();
                                if (internetRoamingState) {
                                    c0698i = new C0697h(networkType);
                                } else {
                                    if (internetRoamingState) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    c0698i = new C0707r(networkType);
                                }
                            } else {
                                networkType2 = NetworkType.Cellular;
                                networkType3 = NetworkType.Any;
                                if (EnumExtensions.m39821a(networkType, networkType2, networkType3)) {
                                    if (!globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowed()) {
                                        c0698i = new C0705p(networkType);
                                    } else if (globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowedWhenScreenTurnedOff()) {
                                        if (z10) {
                                            c0698i = new C0696g(networkType);
                                        } else {
                                            c0698i = new C0695f(networkType);
                                        }
                                    } else if (z10) {
                                        c0698i = new C0696g(networkType);
                                    } else {
                                        c0698i = new C0695f(networkType);
                                    }
                                } else if (EnumExtensions.m39821a(networkType, NetworkType.WiFi, networkType3)) {
                                    if (!globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowed()) {
                                        c0698i = new C0708s(networkType);
                                    } else if (globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowedWhenScreenTurnedOff()) {
                                        if (z10) {
                                            c0698i = new C0699j(networkType);
                                        } else {
                                            c0698i = new C0698i(networkType);
                                        }
                                    } else if (z10) {
                                        c0698i = new C0699j(networkType);
                                    } else {
                                        c0698i = new C0698i(networkType);
                                    }
                                }
                            }
                            obj = c0698i;
                        }
                    }
                } else {
                    FirewallManagerImpl.INSTANCE.m4190a().debug("Cannot choose 'custom app rule firewall strategy' since custom rules are disabled");
                }
                c0698i = null;
                if (c0698i != null) {
                    obj = c0698i;
                } else {
                    firewallManagerImpl = FirewallManagerImpl.this;
                    networkType = this.f2969j;
                    z9 = this.f2970k;
                    z10 = this.f2971l;
                    globalFirewallRuleM4171Tb = firewallManagerImpl.m4171Tb();
                    if (firewallManagerImpl.mo4095O1()) {
                        FirewallManagerImpl.INSTANCE.m4190a().debug("Cannot choose 'global firewall strategy' since global rule is disabled");
                    } else {
                        if (z9) {
                            internetRoamingState = globalFirewallRuleM4171Tb.getInternetRoamingState();
                            if (internetRoamingState) {
                                c0698i = new C0697h(networkType);
                            } else {
                                if (internetRoamingState) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                c0698i = new C0707r(networkType);
                            }
                        } else {
                            networkType2 = NetworkType.Cellular;
                            networkType3 = NetworkType.Any;
                            if (EnumExtensions.m39821a(networkType, networkType2, networkType3)) {
                                if (!globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowed()) {
                                    c0698i = new C0705p(networkType);
                                } else if (globalFirewallRuleM4171Tb.getInternetOnCellularIsAllowedWhenScreenTurnedOff()) {
                                    if (z10) {
                                        c0698i = new C0696g(networkType);
                                    } else {
                                        c0698i = new C0695f(networkType);
                                    }
                                } else if (z10) {
                                    c0698i = new C0696g(networkType);
                                } else {
                                    c0698i = new C0695f(networkType);
                                }
                            } else if (EnumExtensions.m39821a(networkType, NetworkType.WiFi, networkType3)) {
                                if (!globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowed()) {
                                    c0698i = new C0708s(networkType);
                                } else if (globalFirewallRuleM4171Tb.getInternetOnWiFiIsAllowedWhenScreenTurnedOff()) {
                                    if (z10) {
                                        c0698i = new C0699j(networkType);
                                    } else {
                                        c0698i = new C0698i(networkType);
                                    }
                                } else if (z10) {
                                    c0698i = new C0699j(networkType);
                                } else {
                                    c0698i = new C0698i(networkType);
                                }
                            }
                        }
                        obj = c0698i;
                    }
                }
            }
            return Tuples3.m27680a(obj, this.f2969j);
        }
    }

    /* JADX INFO: renamed from: H.y$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11780n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2973i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11780n(int i10) {
            super(0);
            this.f2973i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2973i;
            synchronized (map) {
                try {
                    HashMap map2 = firewallManagerImpl.notificationParamsWithIds;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (((NotificationParameters) entry.getKey()).getUid() == i10) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        NotificationId notificationId = (NotificationId) ((Map.Entry) it.next()).getValue();
                        firewallManagerImpl.mo4100Ta(notificationId.getValue());
                        firewallManagerImpl.notificationManager.m10791k(notificationId);
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H.y$o */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH/u;", "", "a", "(LH/u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<CustomFirewallRuleBundle, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final o f2974e = new o();

        public o() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CustomFirewallRuleBundle getCustomFirewallRuleProperty) {
            Intrinsics3.m34267g(getCustomFirewallRuleProperty, "$this$getCustomFirewallRuleProperty");
            return getCustomFirewallRuleProperty.getInternetOnCellularIsAllowed();
        }
    }

    /* JADX INFO: renamed from: H.y$p */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH/u;", "", "a", "(LH/u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<CustomFirewallRuleBundle, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final p f2975e = new p();

        public p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CustomFirewallRuleBundle getCustomFirewallRuleProperty) {
            Intrinsics3.m34267g(getCustomFirewallRuleProperty, "$this$getCustomFirewallRuleProperty");
            return getCustomFirewallRuleProperty.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
        }
    }

    /* JADX INFO: renamed from: H.y$q */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<OptionalHolder<Boolean>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2977i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<CustomFirewallRuleBundle, Boolean> f2978j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(int i10, Function1<? super CustomFirewallRuleBundle, Boolean> function1) {
            super(0);
            this.f2977i = i10;
            this.f2978j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<Boolean> invoke() {
            CustomFirewallRuleBundle customFirewallRuleBundle;
            Map map = (Map) FirewallManagerImpl.this.appRules.m33053b();
            return new OptionalHolder<>((map == null || (customFirewallRuleBundle = (CustomFirewallRuleBundle) map.get(Integer.valueOf(this.f2977i))) == null) ? null : this.f2978j.invoke(customFirewallRuleBundle));
        }
    }

    /* JADX INFO: renamed from: H.y$r */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH/u;", "", "a", "(LH/u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<CustomFirewallRuleBundle, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final r f2979e = new r();

        public r() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CustomFirewallRuleBundle getCustomFirewallRuleProperty) {
            Intrinsics3.m34267g(getCustomFirewallRuleProperty, "$this$getCustomFirewallRuleProperty");
            return getCustomFirewallRuleProperty.getInternetRoamingState();
        }
    }

    /* JADX INFO: renamed from: H.y$s */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH/u;", "", "a", "(LH/u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<CustomFirewallRuleBundle, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final s f2980e = new s();

        public s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CustomFirewallRuleBundle getCustomFirewallRuleProperty) {
            Intrinsics3.m34267g(getCustomFirewallRuleProperty, "$this$getCustomFirewallRuleProperty");
            return getCustomFirewallRuleProperty.getInternetOnWiFiIsAllowed();
        }
    }

    /* JADX INFO: renamed from: H.y$t */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LH/u;", "", "a", "(LH/u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<CustomFirewallRuleBundle, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final t f2981e = new t();

        public t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(CustomFirewallRuleBundle getCustomFirewallRuleProperty) {
            Intrinsics3.m34267g(getCustomFirewallRuleProperty, "$this$getCustomFirewallRuleProperty");
            return getCustomFirewallRuleProperty.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
        }
    }

    /* JADX INFO: renamed from: H.y$u */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "<anonymous parameter 0>", "", "", "packageNames", "", "a", "(ILjava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function2<Integer, List<? extends String>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PersistentCustomFirewallRuleBundle f2982e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle) {
            super(2);
            this.f2982e = persistentCustomFirewallRuleBundle;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m4205a(int i10, List<String> packageNames) {
            boolean z9;
            Intrinsics3.m34267g(packageNames, "packageNames");
            Set setM28202d1 = _Collections.m28202d1(this.f2982e.m40661h());
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                if (setM28202d1.contains(it.next())) {
                    z9 = true;
                    return Boolean.valueOf(z9);
                }
            }
            z9 = false;
            return Boolean.valueOf(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, List<? extends String> list) {
            return m4205a(num.intValue(), list);
        }
    }

    /* JADX INFO: renamed from: H.y$v */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "<anonymous parameter 0>", "", "", "packageNames", "", "a", "(ILjava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function2<Integer, List<? extends String>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PersistedFirewallNotificationRule f2983e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(PersistedFirewallNotificationRule persistedFirewallNotificationRule) {
            super(2);
            this.f2983e = persistedFirewallNotificationRule;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m4206a(int i10, List<String> packageNames) {
            boolean z9;
            Intrinsics3.m34267g(packageNames, "packageNames");
            Set setM28202d1 = _Collections.m28202d1(this.f2983e.m40650d());
            Iterator<T> it = packageNames.iterator();
            while (it.hasNext()) {
                if (setM28202d1.contains(it.next())) {
                    z9 = true;
                    return Boolean.valueOf(z9);
                }
            }
            z9 = false;
            return Boolean.valueOf(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo40893invoke(Integer num, List<? extends String> list) {
            return m4206a(num.intValue(), list);
        }
    }

    /* JADX INFO: renamed from: H.y$w */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class w extends FunctionReferenceImpl implements InterfaceC10177a<Map<Integer, ? extends FirewallNotificationRule>> {
        public w(Object obj) {
            super(0, obj, FirewallManagerImpl.class, "assembleNotificationRules", "assembleNotificationRules()Ljava/util/Map;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, FirewallNotificationRule> invoke() {
            return ((FirewallManagerImpl) this.receiver).m4164Mb();
        }
    }

    /* JADX INFO: renamed from: H.y$x */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {
        public x() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallManagerImpl.this.m4173Vb();
            FirewallManagerImpl.this.appRules.m33058g();
            FirewallManagerImpl.this.bus.mo35001a(Reflection.m34216b(FirewallManager.a.class), FirewallManager.a.f2879a);
        }
    }

    /* JADX INFO: renamed from: H.y$y */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo f2986i;

        /* JADX INFO: renamed from: H.y$y$a */
        /* JADX INFO: compiled from: FirewallManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2987a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f2987a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(StateInfo stateInfo) {
            super(0);
            this.f2986i = stateInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            StateInfo stateInfo = this.f2986i;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            synchronized (map) {
                try {
                    int i10 = a.f2987a[stateInfo.getState().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        Iterator it = firewallManagerImpl.notificationParamsWithIds.entrySet().iterator();
                        while (it.hasNext()) {
                            firewallManagerImpl.notificationManager.m10791k((NotificationId) ((Map.Entry) it.next()).getValue());
                        }
                        firewallManagerImpl.notificationParamsWithIds.clear();
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H.y$z */
    /* JADX INFO: compiled from: FirewallManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f2989i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i10) {
            super(0);
            this.f2989i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HashMap map = FirewallManagerImpl.this.notificationParamsWithIds;
            FirewallManagerImpl firewallManagerImpl = FirewallManagerImpl.this;
            int i10 = this.f2989i;
            synchronized (map) {
                try {
                    HashMap map2 = firewallManagerImpl.notificationParamsWithIds;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map2.entrySet()) {
                        if (((NotificationId) entry.getValue()).getValue() == i10) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        firewallManagerImpl.notificationParamsWithIds.remove((NotificationParameters) ((Map.Entry) it.next()).getKey());
                        if (firewallManagerImpl.notificationParamsWithIds.size() == 1) {
                            Collection collectionValues = firewallManagerImpl.notificationParamsWithIds.values();
                            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
                            NotificationId notificationId = (NotificationId) _Collections.m28215m0(collectionValues);
                            if (notificationId == null) {
                                return;
                            }
                            Intrinsics3.m34264d(notificationId);
                            firewallManagerImpl.notificationManager.m10786A(notificationId);
                        }
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public FirewallManagerImpl(FirewallSettingsStorage storage, ConnectivityStateProvider connectivityStateProvider, DeviceScreenStateAssistant deviceScreenManager, NotificationManager notificationManager, AppsProvider appsProvider, ProcessManager processManager, MemCache<String, Icon> iconCache, Bus bus, NotificationIntentFactory notificationIntentFactory, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(connectivityStateProvider, "connectivityStateProvider");
        Intrinsics3.m34267g(deviceScreenManager, "deviceScreenManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(iconCache, "iconCache");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(notificationIntentFactory, "notificationIntentFactory");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.connectivityStateProvider = connectivityStateProvider;
        this.deviceScreenManager = deviceScreenManager;
        this.notificationManager = notificationManager;
        this.appsProvider = appsProvider;
        this.processManager = processManager;
        this.iconCache = iconCache;
        this.bus = bus;
        this.notificationIntentFactory = notificationIntentFactory;
        this.threading = threading;
        this.globalRuleSync = new Object();
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("firewall-manager-app-rules");
        this.singleThreadForAppRules = serialWorkExecutorMo34954b;
        this.singleThreadForNotificationRules = threading.mo34954b("firewall-manager-notification-rules");
        this.notificationParamsWithIds = new HashMap<>();
        this.notificationsExecutor = threading.mo34954b("firewall-notifications");
        this.temporaryAllowedApps = new C11773g();
        CacheExpire.b bVar = CacheExpire.b.f36033b;
        this.appRules = new CacheBox<>(bVar, false, false, new C11776j(this), 6, null);
        this.notificationRules = new CacheBox<>(bVar, false, false, new w(this), 6, null);
        this.networkActivityEvents = new ConcurrentHashMap<>();
        this.usagePermissionCacheBox = new CacheBox<>(new CacheExpire.a(5000L), false, false, new N(), 4, null);
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new C11767a(this));
        bus.mo35002b(Reflection.m34216b(AppsProvider.e.class), false, false, true, new C11768b(this));
        serialWorkExecutorMo34954b.mo34931d(new C11769c());
        f2885x.info("Firewall manager is initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Wb */
    public final void m4147Wb(AppsProvider.e event) {
        f2885x.debug("'Apps list changed' event received");
        this.singleThreadForAppRules.mo34931d(new x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Xb */
    public final void m4148Xb(StateInfo stateInfo) {
        this.notificationsExecutor.mo34931d(new y(stateInfo));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: D2 */
    public boolean mo4084D2() {
        Boolean boolMo2782D2 = this.storage.mo2782D2();
        if (boolMo2782D2 != null) {
            return boolMo2782D2.booleanValue();
        }
        return true;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: D5 */
    public void mo4085D5(String packageName, int uid) {
        Intrinsics3.m34267g(packageName, "packageName");
        this.temporaryAllowedApps.m4193b(packageName, uid);
        mo4096P7(uid);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: D9 */
    public boolean mo4086D9() {
        boolean internetOnCellularIsAllowedWhenScreenTurnedOff;
        synchronized (this.globalRuleSync) {
            try {
                GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
                if (globalFirewallRuleMo2793g3 == null) {
                    globalFirewallRuleMo2793g3 = m4169Rb();
                }
                internetOnCellularIsAllowedWhenScreenTurnedOff = globalFirewallRuleMo2793g3.getInternetOnCellularIsAllowedWhenScreenTurnedOff();
            } catch (Throwable th) {
                throw th;
            }
        }
        return internetOnCellularIsAllowedWhenScreenTurnedOff;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: F8 */
    public Map<NetworkActivityEvent, Long> mo4087F8() {
        return Maps2.m28291u(this.networkActivityEvents);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: G2 */
    public boolean mo4088G2() {
        Boolean boolMo2783G2 = this.storage.mo2783G2();
        if (boolMo2783G2 != null) {
            return boolMo2783G2.booleanValue();
        }
        return false;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: H6 */
    public Map<Integer, FirewallNotificationRule> mo4089H6() {
        return (Map) WorkExecutor2.m34992a(this.singleThreadForNotificationRules, new B()).m35048c();
    }

    /* JADX INFO: renamed from: Hb */
    public final void m4159Hb(int uid, CustomFirewallRuleBundle firewallRule) {
        List listM28198b1 = _Collections.m28198b1(m4168Qb());
        List<String> list = this.appsProvider.m29385w(false).get(Integer.valueOf(uid));
        if (list != null) {
            listM28198b1.add(new PersistentCustomFirewallRuleBundle(list, firewallRule.getInternetOnCellularIsAllowed(), firewallRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff(), firewallRule.getInternetOnWiFiIsAllowed(), firewallRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), firewallRule.getInternetRoamingState()));
            m4177bc(listM28198b1);
            return;
        }
        f2885x.debug("No group associated with uid " + uid + ", cannot update custom firewall rules list");
    }

    /* JADX INFO: renamed from: Ib */
    public void m4160Ib(int uid, CustomFirewallRuleBundle firewallRule) {
        Intrinsics3.m34267g(firewallRule, "firewallRule");
        WorkExecutor2.m34992a(this.singleThreadForAppRules, new C11775i(uid, firewallRule)).m35048c();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: J8 */
    public boolean mo4090J8(int uid) {
        Boolean boolM4167Pb = m4167Pb(uid, s.f2980e);
        return boolM4167Pb != null ? boolM4167Pb.booleanValue() : m4171Tb().getInternetOnWiFiIsAllowed();
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: Jb, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(FirewallSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        Intrinsics3.m34267g(params, "params");
        Boolean enabled = params.getEnabled();
        if (enabled != null && mo4088G2() != (zBooleanValue4 = enabled.booleanValue())) {
            setEnabled(zBooleanValue4);
        }
        Boolean globalRuleEnabled = params.getGlobalRuleEnabled();
        if (globalRuleEnabled != null && mo4095O1() != (zBooleanValue3 = globalRuleEnabled.booleanValue())) {
            mo4113e8(zBooleanValue3);
        }
        Boolean customRulesEnabled = params.getCustomRulesEnabled();
        if (customRulesEnabled != null && mo4106Y2() != (zBooleanValue2 = customRulesEnabled.booleanValue())) {
            mo4122ua(zBooleanValue2);
        }
        Boolean notificationsEnabled = params.getNotificationsEnabled();
        if (notificationsEnabled != null && mo4084D2() != (zBooleanValue = notificationsEnabled.booleanValue())) {
            mo4120pa(zBooleanValue);
        }
        GlobalFirewallRule globalRule = params.getGlobalRule();
        if (globalRule != null) {
            synchronized (this.globalRuleSync) {
                GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
                globalFirewallRuleM4171Tb.m4058f(globalRule.getInternetOnCellularIsAllowed());
                globalFirewallRuleM4171Tb.m4059g(globalRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff());
                globalFirewallRuleM4171Tb.m4060h(globalRule.getInternetOnWiFiIsAllowed());
                globalFirewallRuleM4171Tb.m4061i(globalRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff());
                globalFirewallRuleM4171Tb.m4062j(globalRule.getInternetRoamingState());
                m4179dc(globalFirewallRuleM4171Tb);
                Unit unit = Unit.f31232a;
            }
        }
        List<PersistentCustomFirewallRuleBundle> listM13384b = params.m13384b();
        if (listM13384b != null) {
            WorkExecutor2.m34992a(this.singleThreadForAppRules, new C11777k(listM13384b)).m35048c();
        }
        List<PersistedFirewallNotificationRule> listM13387e = params.m13387e();
        if (listM13387e != null) {
            WorkExecutor2.m34992a(this.singleThreadForNotificationRules, new C11778l(listM13387e)).m35048c();
        }
    }

    /* JADX INFO: renamed from: Kb */
    public final void m4162Kb(int uid, boolean enabled) {
        Object next;
        List<String> list = this.appsProvider.m29385w(false).get(Integer.valueOf(uid));
        if (list == null) {
            f2885x.debug("Failed to find installed app for uid " + uid);
            return;
        }
        List listM28198b1 = _Collections.m28198b1(m4170Sb());
        Iterator it = listM28198b1.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Set setM28202d1 = _Collections.m28202d1(((PersistedFirewallNotificationRule) next).m40650d());
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (setM28202d1.contains(it2.next())) {
                    break loop0;
                }
            }
        }
        PersistedFirewallNotificationRule persistedFirewallNotificationRule = (PersistedFirewallNotificationRule) next;
        if (persistedFirewallNotificationRule != null) {
            persistedFirewallNotificationRule.m40651e(enabled);
        } else {
            listM28198b1.add(new PersistedFirewallNotificationRule(list, enabled));
        }
        m4178cc(listM28198b1);
        this.notificationRules.m33058g();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: L5 */
    public void mo4091L5() {
        this.networkActivityEvents.clear();
    }

    /* JADX INFO: renamed from: Lb */
    public final Map<Integer, CustomFirewallRuleBundle> m4163Lb() {
        List<PersistentCustomFirewallRuleBundle> listM4168Qb = m4168Qb();
        Map<Integer, List<String>> mapM29385w = this.appsProvider.m29385w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m28640C(arrayList, arrayList2);
        }
        Map mapM28289s = Maps2.m28289s(arrayList);
        HashMap map = new HashMap();
        ArrayList<Tuples> arrayList3 = new ArrayList();
        for (PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle : listM4168Qb) {
            List<String> listM40661h = persistentCustomFirewallRuleBundle.m40661h();
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM40661h, 10));
            Iterator<T> it2 = listM40661h.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Tuples3.m27680a((String) it2.next(), persistentCustomFirewallRuleBundle));
            }
            MutableCollections.m28640C(arrayList3, arrayList4);
        }
        for (Tuples tuples : arrayList3) {
            String str = (String) tuples.m27664a();
            PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle2 = (PersistentCustomFirewallRuleBundle) tuples.m27665b();
            Integer num = (Integer) mapM28289s.get(str);
            if (num != null) {
                int iIntValue2 = num.intValue();
                if (map.get(num) == null) {
                    List<String> list = mapM29385w.get(num);
                    if (list == null) {
                        f2885x.debug("No group associated with UID " + iIntValue2 + ", cannot assemble custom firewall rule bundle");
                    } else {
                        map.put(num, new CustomFirewallRuleBundle(iIntValue2, list, persistentCustomFirewallRuleBundle2.getInternetOnCellularIsAllowed(), persistentCustomFirewallRuleBundle2.getInternetOnCellularIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundle2.getInternetOnWiFiIsAllowed(), persistentCustomFirewallRuleBundle2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), persistentCustomFirewallRuleBundle2.getInternetRoamingState()));
                    }
                }
            } else {
                f2885x.debug("No UID associated with packageName " + str + ", cannot assemble custom firewall rule bundle");
            }
        }
        return map;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: M6 */
    public Future<Unit> mo4092M6(int uid, boolean enabled) {
        return WorkExecutor2.m34992a(this.singleThreadForNotificationRules, new H(uid, enabled));
    }

    /* JADX INFO: renamed from: Mb */
    public final Map<Integer, FirewallNotificationRule> m4164Mb() {
        List<PersistedFirewallNotificationRule> listM4170Sb = m4170Sb();
        Map<Integer, List<String>> mapM29385w = this.appsProvider.m29385w(false);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            List<String> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
            }
            MutableCollections.m28640C(arrayList, arrayList2);
        }
        Map mapM28289s = Maps2.m28289s(arrayList);
        HashMap map = new HashMap();
        ArrayList<Tuples> arrayList3 = new ArrayList();
        for (PersistedFirewallNotificationRule persistedFirewallNotificationRule : listM4170Sb) {
            List<String> listM40650d = persistedFirewallNotificationRule.m40650d();
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM40650d, 10));
            Iterator<T> it2 = listM40650d.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Tuples3.m27680a((String) it2.next(), persistedFirewallNotificationRule));
            }
            MutableCollections.m28640C(arrayList3, arrayList4);
        }
        for (Tuples tuples : arrayList3) {
            String str = (String) tuples.m27664a();
            PersistedFirewallNotificationRule persistedFirewallNotificationRule2 = (PersistedFirewallNotificationRule) tuples.m27665b();
            Integer num = (Integer) mapM28289s.get(str);
            if (num != null) {
                int iIntValue2 = num.intValue();
                if (map.get(num) == null) {
                    List<String> list = mapM29385w.get(num);
                    if (list == null) {
                        f2885x.debug("No group associated with UID " + iIntValue2 + ", cannot assemble firewall notification rules");
                    } else {
                        map.put(num, new FirewallNotificationRule(iIntValue2, list, persistedFirewallNotificationRule2.getNotificationEnabled()));
                    }
                }
            } else {
                f2885x.debug("No UID associated with packageName " + str + ", cannot assemble firewall notification rules");
            }
        }
        return map;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: N4 */
    public boolean mo4093N4(int uid) {
        Boolean boolM4167Pb = m4167Pb(uid, o.f2974e);
        return boolM4167Pb != null ? boolM4167Pb.booleanValue() : m4171Tb().getInternetOnCellularIsAllowed();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: N5 */
    public void mo4094N5(boolean z9) {
        synchronized (this.globalRuleSync) {
            GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
            globalFirewallRuleM4171Tb.m4062j(z9);
            m4179dc(globalFirewallRuleM4171Tb);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Nb */
    public final Tuples<AbstractC0687A, NetworkType> m4165Nb(int uid) {
        if (!mo4088G2() || !Intrinsics3.m34262b(this.usagePermissionCacheBox.m33053b(), Boolean.TRUE)) {
            return null;
        }
        if (!this.temporaryAllowedApps.m4195d(uid)) {
            ConnectivityState3 connectivityState = this.connectivityStateProvider.getConnectivityState();
            return (Tuples) WorkExecutor2.m34992a(this.singleThreadForAppRules, new C11779m(uid, connectivityState.getNetworkType(), connectivityState.getRoaming(), !this.deviceScreenManager.getScreenTurnedOn())).m35048c();
        }
        f2885x.info("App with uid " + uid + " is temporary allowed");
        return null;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: O1 */
    public boolean mo4095O1() {
        Boolean boolMo2784O1 = this.storage.mo2784O1();
        if (boolMo2784O1 != null) {
            return boolMo2784O1.booleanValue();
        }
        return true;
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: Ob, reason: merged with bridge method [inline-methods] */
    public FirewallSettingsImpExData mo1066sb() {
        return new FirewallSettingsImpExData(Boolean.valueOf(mo4088G2()), Boolean.valueOf(mo4095O1()), Boolean.valueOf(mo4106Y2()), this.storage.mo2793g3(), this.storage.mo2790d3(), Boolean.valueOf(mo4084D2()), this.storage.mo2787a3());
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: P7 */
    public void mo4096P7(int uid) {
        this.notificationsExecutor.mo34931d(new C11780n(uid));
    }

    /* JADX INFO: renamed from: Pb */
    public final Boolean m4167Pb(int uid, Function1<? super CustomFirewallRuleBundle, Boolean> getter) {
        return (Boolean) ((OptionalHolder) this.singleThreadForAppRules.mo34949b(new q(uid, getter))).m1363a();
    }

    /* JADX INFO: renamed from: Qb */
    public final List<PersistentCustomFirewallRuleBundle> m4168Qb() {
        List<PersistentCustomFirewallRuleBundle> listMo2790d3 = this.storage.mo2790d3();
        return listMo2790d3 == null ? FirewallManager.b.f2880a.m4127a() : listMo2790d3;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: R5 */
    public boolean mo4097R5() {
        boolean internetOnWiFiIsAllowed;
        synchronized (this.globalRuleSync) {
            try {
                GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
                if (globalFirewallRuleMo2793g3 == null) {
                    globalFirewallRuleMo2793g3 = m4169Rb();
                }
                internetOnWiFiIsAllowed = globalFirewallRuleMo2793g3.getInternetOnWiFiIsAllowed();
            } catch (Throwable th) {
                throw th;
            }
        }
        return internetOnWiFiIsAllowed;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: R6 */
    public boolean mo4098R6(int uid) {
        Boolean boolM4167Pb = m4167Pb(uid, p.f2975e);
        return boolM4167Pb != null ? boolM4167Pb.booleanValue() : m4171Tb().getInternetOnCellularIsAllowedWhenScreenTurnedOff();
    }

    /* JADX INFO: renamed from: Rb */
    public final GlobalFirewallRule m4169Rb() {
        return FirewallManager.b.f2880a.m4129c();
    }

    /* JADX INFO: renamed from: Sb */
    public final List<PersistedFirewallNotificationRule> m4170Sb() {
        List<PersistedFirewallNotificationRule> listMo2787a3 = this.storage.mo2787a3();
        return listMo2787a3 == null ? FirewallManager.b.f2880a.m4128b() : listMo2787a3;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: T7 */
    public Future<Unit> mo4099T7(int uid, Boolean allowed) {
        return WorkExecutor2.m34992a(this.singleThreadForAppRules, new L(uid, allowed));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: Ta */
    public void mo4100Ta(int notificationId) {
        this.notificationsExecutor.mo34931d(new z(notificationId));
    }

    /* JADX INFO: renamed from: Tb */
    public final GlobalFirewallRule m4171Tb() {
        GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
        return globalFirewallRuleMo2793g3 == null ? m4169Rb() : globalFirewallRuleMo2793g3;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: U3 */
    public void mo4101U3(boolean z9) {
        synchronized (this.globalRuleSync) {
            GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
            globalFirewallRuleM4171Tb.m4061i(z9);
            m4179dc(globalFirewallRuleM4171Tb);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: U5 */
    public void mo4102U5(boolean z9) {
        synchronized (this.globalRuleSync) {
            GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
            globalFirewallRuleM4171Tb.m4059g(z9);
            m4179dc(globalFirewallRuleM4171Tb);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: U6 */
    public Future<Unit> mo4103U6(int uid, Boolean allowed) {
        return WorkExecutor2.m34992a(this.singleThreadForAppRules, new K(uid, allowed));
    }

    /* JADX INFO: renamed from: Ub */
    public final boolean m4172Ub(AbstractC0712w abstractC0712w) {
        if ((abstractC0712w instanceof C0702m) || (abstractC0712w instanceof C0703n) || (abstractC0712w instanceof C0700k) || (abstractC0712w instanceof C0704o) || (abstractC0712w instanceof C0701l)) {
            return false;
        }
        if ((abstractC0712w instanceof C0707r) || (abstractC0712w instanceof C0708s) || (abstractC0712w instanceof C0705p) || (abstractC0712w instanceof C0709t) || (abstractC0712w instanceof C0706q)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: V9 */
    public /* bridge */ /* synthetic */ Object mo4104V9() {
        m4175Zb();
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: Vb */
    public final void m4173Vb() {
        boolean z9 = false;
        Map<Integer, List<String>> mapM29385w = this.appsProvider.m29385w(false);
        List<PersistentCustomFirewallRuleBundle> listM4168Qb = m4168Qb();
        boolean z10 = false;
        for (PersistentCustomFirewallRuleBundle persistentCustomFirewallRuleBundle : listM4168Qb) {
            Map.Entry entryM39827a = MapExtensions.m39827a(mapM29385w, new u(persistentCustomFirewallRuleBundle));
            if (entryM39827a != null) {
                List<String> listM28199c0 = _Collections.m28199c0(_Collections.m28174H0(persistentCustomFirewallRuleBundle.m40661h(), (Iterable) entryM39827a.getValue()));
                List<String> listM40661h = persistentCustomFirewallRuleBundle.m40661h();
                if (listM40661h != null || listM28199c0 != null) {
                    if (listM40661h != null && listM28199c0 != null && listM40661h.size() == listM28199c0.size()) {
                        List listM28198b1 = _Collections.m28198b1(listM40661h);
                        for (String str : listM28199c0) {
                            if (listM28198b1.contains(str)) {
                                listM28198b1.remove(str);
                            }
                        }
                    }
                    persistentCustomFirewallRuleBundle.m40667n(listM28199c0);
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            m4177bc(listM4168Qb);
        }
        List<PersistedFirewallNotificationRule> listM4170Sb = m4170Sb();
        for (PersistedFirewallNotificationRule persistedFirewallNotificationRule : listM4170Sb) {
            Map.Entry entryM39827a2 = MapExtensions.m39827a(mapM29385w, new v(persistedFirewallNotificationRule));
            if (entryM39827a2 != null) {
                List<String> listM28199c1 = _Collections.m28199c0(_Collections.m28174H0(persistedFirewallNotificationRule.m40650d(), (Iterable) entryM39827a2.getValue()));
                List<String> listM40650d = persistedFirewallNotificationRule.m40650d();
                if (listM40650d != null || listM28199c1 != null) {
                    if (listM40650d != null && listM28199c1 != null && listM40650d.size() == listM28199c1.size()) {
                        List listM28198b2 = _Collections.m28198b1(listM40650d);
                        for (String str2 : listM28199c1) {
                            if (listM28198b2.contains(str2)) {
                                listM28198b2.remove(str2);
                            }
                        }
                    }
                    persistedFirewallNotificationRule.m40652f(listM28199c1);
                    z9 = true;
                    break;
                }
            }
        }
        if (z9) {
            m4178cc(listM4170Sb);
        }
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: W8 */
    public void mo4105W8(boolean z9) {
        synchronized (this.globalRuleSync) {
            GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
            globalFirewallRuleM4171Tb.m4060h(z9);
            m4179dc(globalFirewallRuleM4171Tb);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: Y2 */
    public boolean mo4106Y2() {
        Boolean boolMo2785Y2 = this.storage.mo2785Y2();
        if (boolMo2785Y2 != null) {
            return boolMo2785Y2.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: Yb */
    public final void m4174Yb(int uid, NetworkType currentNetworkType) {
        int i10 = C11774h.f2959a[currentNetworkType.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            currentNetworkType = NetworkType.Cellular;
        }
        this.networkActivityEvents.put(new NetworkActivityEvent(uid, currentNetworkType), Long.valueOf(System.currentTimeMillis()));
        this.bus.mo35001a(Reflection.m34216b(FirewallManager.c.class), FirewallManager.c.f2883a);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: Z4 */
    public boolean mo4107Z4(int uid) {
        Boolean boolM4167Pb = m4167Pb(uid, r.f2979e);
        return boolM4167Pb != null ? boolM4167Pb.booleanValue() : m4171Tb().getInternetRoamingState();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: Z5 */
    public Future<Unit> mo4108Z5(int uid, Boolean state) {
        return WorkExecutor2.m34992a(this.singleThreadForAppRules, new J(uid, state));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: Z6 */
    public AbstractC0687A mo4109Z6(int uid) {
        Tuples<AbstractC0687A, NetworkType> tuplesM4165Nb = m4165Nb(uid);
        if (tuplesM4165Nb != null) {
            m4174Yb(uid, tuplesM4165Nb.m27667d());
            AbstractC0687A abstractC0687AM27666c = tuplesM4165Nb.m27666c();
            if (abstractC0687AM27666c != null) {
                f2885x.debug("Chosen firewall strategy for uid " + uid + ": '" + abstractC0687AM27666c.getReason() + "'");
                if (!(abstractC0687AM27666c instanceof AbstractC0712w)) {
                    return abstractC0687AM27666c;
                }
                m4180ec(uid, (AbstractC0712w) abstractC0687AM27666c);
                return abstractC0687AM27666c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Zb */
    public void m4175Zb() {
        WorkExecutor2.m34992a(this.singleThreadForAppRules, new D()).m35048c();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: a5 */
    public void mo4110a5() {
        this.storage.mo2795i3(null);
        this.storage.mo2794h3(null);
        this.storage.mo2792f3(null);
        this.storage.mo2791e3(null);
        m4175Zb();
        synchronized (this.globalRuleSync) {
            this.storage.mo2786Z2(null);
            Unit unit = Unit.f31232a;
        }
        m4176ac();
    }

    /* JADX INFO: renamed from: ac */
    public final void m4176ac() {
        WorkExecutor2.m34992a(this.singleThreadForNotificationRules, new E()).m35048c();
    }

    /* JADX INFO: renamed from: bc */
    public final void m4177bc(List<? extends PersistentCustomFirewallRuleBundle> list) {
        this.storage.mo2789c3(list);
    }

    /* JADX INFO: renamed from: cc */
    public final void m4178cc(List<? extends PersistedFirewallNotificationRule> list) {
        this.storage.mo2788b3(list);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: da */
    public void mo4111da(boolean z9) {
        synchronized (this.globalRuleSync) {
            GlobalFirewallRule globalFirewallRuleM4171Tb = m4171Tb();
            globalFirewallRuleM4171Tb.m4058f(z9);
            m4179dc(globalFirewallRuleM4171Tb);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: dc */
    public final void m4179dc(GlobalFirewallRule globalFirewallRule) {
        this.storage.mo2786Z2(globalFirewallRule);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: e5 */
    public Future<Unit> mo4112e5(int uid, Boolean allowed) {
        return WorkExecutor2.m34992a(this.singleThreadForAppRules, new F(uid, allowed));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: e8 */
    public void mo4113e8(boolean z9) {
        this.storage.mo2794h3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: ec */
    public final void m4180ec(int applicationUid, AbstractC0712w strategy) {
        this.notificationsExecutor.mo34931d(new M(applicationUid, strategy));
    }

    /* JADX INFO: renamed from: fc */
    public final String m4181fc(AbstractC0712w abstractC0712w, Context context, String str) {
        int i10;
        if (abstractC0712w instanceof C0700k) {
            i10 = C7996l.f29651aa;
        } else if (abstractC0712w instanceof C0701l) {
            i10 = C7996l.f29694ba;
        } else if (abstractC0712w instanceof C0703n) {
            i10 = C7996l.f29779da;
        } else if (abstractC0712w instanceof C0704o) {
            i10 = C7996l.f29822ea;
        } else if (abstractC0712w instanceof C0705p) {
            i10 = C7996l.f29865fa;
        } else if (abstractC0712w instanceof C0706q) {
            i10 = C7996l.f29908ga;
        } else if (abstractC0712w instanceof C0708s) {
            i10 = C7996l.f29994ia;
        } else if (abstractC0712w instanceof C0709t) {
            i10 = C7996l.f30036ja;
        } else if (abstractC0712w instanceof C0702m) {
            i10 = C7996l.f29736ca;
        } else {
            if (!(abstractC0712w instanceof C0707r)) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f29951ha;
        }
        String string = context.getString(i10, str);
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: gb */
    public boolean mo4114gb(int uid) {
        Boolean boolM4167Pb = m4167Pb(uid, t.f2981e);
        return boolM4167Pb != null ? boolM4167Pb.booleanValue() : m4171Tb().getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: k7 */
    public Future<Unit> mo4115k7(int uid, Boolean allowed) {
        return WorkExecutor2.m34992a(this.singleThreadForAppRules, new G(uid, allowed));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: l5 */
    public CustomFirewallRuleBundle mo4116l5(int uid) {
        return (CustomFirewallRuleBundle) ((OptionalHolder) this.singleThreadForAppRules.mo34949b(new C(uid))).m1363a();
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: lb */
    public boolean mo4117lb() {
        boolean internetOnCellularIsAllowed;
        synchronized (this.globalRuleSync) {
            try {
                GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
                if (globalFirewallRuleMo2793g3 == null) {
                    globalFirewallRuleMo2793g3 = m4169Rb();
                }
                internetOnCellularIsAllowed = globalFirewallRuleMo2793g3.getInternetOnCellularIsAllowed();
            } catch (Throwable th) {
                throw th;
            }
        }
        return internetOnCellularIsAllowed;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: m7 */
    public boolean mo4118m7(int uid) {
        return this.temporaryAllowedApps.m4195d(uid);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: n7 */
    public void mo4119n7(int uid, boolean enabled) {
        this.singleThreadForNotificationRules.mo34931d(new I(uid, enabled));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: pa */
    public void mo4120pa(boolean z9) {
        this.storage.mo2791e3(Boolean.valueOf(z9));
    }

    @Override // p070H.FirewallManager
    public void setEnabled(boolean z9) {
        this.storage.mo2795i3(Boolean.valueOf(z9));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: u5 */
    public boolean mo4121u5() {
        boolean internetRoamingState;
        synchronized (this.globalRuleSync) {
            try {
                GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
                if (globalFirewallRuleMo2793g3 == null) {
                    globalFirewallRuleMo2793g3 = m4169Rb();
                }
                internetRoamingState = globalFirewallRuleMo2793g3.getInternetRoamingState();
            } catch (Throwable th) {
                throw th;
            }
        }
        return internetRoamingState;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: ua */
    public void mo4122ua(boolean z9) {
        this.storage.mo2792f3(Boolean.valueOf(z9));
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: y6 */
    public /* bridge */ /* synthetic */ Object mo4123y6(int i10, CustomFirewallRuleBundle customFirewallRuleBundle) {
        m4160Ib(i10, customFirewallRuleBundle);
        return Unit.f31232a;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: y8 */
    public boolean mo4124y8(int uid) {
        return this.temporaryAllowedApps.m4196e(uid);
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: z4 */
    public boolean mo4125z4() {
        boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;
        synchronized (this.globalRuleSync) {
            try {
                GlobalFirewallRule globalFirewallRuleMo2793g3 = this.storage.mo2793g3();
                if (globalFirewallRuleMo2793g3 == null) {
                    globalFirewallRuleMo2793g3 = m4169Rb();
                }
                internetOnWiFiIsAllowedWhenScreenTurnedOff = globalFirewallRuleMo2793g3.getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
            } catch (Throwable th) {
                throw th;
            }
        }
        return internetOnWiFiIsAllowedWhenScreenTurnedOff;
    }

    @Override // p070H.FirewallManager
    /* JADX INFO: renamed from: z8 */
    public Map<Integer, CustomFirewallRuleBundle> mo4126z8() {
        return (Map) WorkExecutor2.m34992a(this.singleThreadForAppRules, new A()).m35048c();
    }
}
