package p382k0;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.timevariance.timeline_type.N85.DnsFilterJsonDto_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.DnsFilterMetaJsonDto_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.FilterGroup_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.FilterJsonDto_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.FilterMetaJsonDto_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.FilterSecureDnsType_N85_d339bbaf8;
import com.adguard.android.timevariance.timeline_type.N85.FilterTag_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.Filter_N85_7efee084;
import com.adguard.android.timevariance.timeline_type.N85.NetworkTypeForUI_N85_7efee084;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p016B5.FileType;
import p052F1.C0528c;
import p062G1.AutoUpdatePeriod_N85_7efee084;
import p062G1.BlockingMode_N85_7efee084;
import p062G1.CachedPaid;
import p062G1.DatePeriod_N85_7efee084;
import p062G1.DnsBootstrapUpstreamsType_N85_7efee084;
import p062G1.DnsFallbackUpstreamsType_N85_7efee084;
import p062G1.DnsFilterMeta_N85_7efee084;
import p062G1.DnsServer_N85_7efee084;
import p062G1.FilterMeta_N85_7efee084;
import p062G1.GlobalFirewallRule_N85_7efee084;
import p062G1.GroupedStatisticsSortedBy_N85_7efee084;
import p062G1.HttpsFilteringMode_N85_7efee084;
import p062G1.LogLevel_N85_7efee084;
import p062G1.NameDesc_N85_7efee084;
import p062G1.OptionalHolder_N85_7efee084;
import p062G1.OutboundProxy_N85_7efee084;
import p062G1.PersistedFirewallNotificationRule_N85_50308a8e;
import p062G1.PersistentCustomFirewallRuleBundle_N85_7efee084;
import p062G1.PersistentFilteringPermissionsBundle_N85_7efee084;
import p062G1.PersistentOutboundProxyPermissionBundle_N85_7efee084;
import p062G1.PortRange_N85_7efee084;
import p062G1.RoutingMode_N85_7efee084;
import p062G1.Theme_N85_7efee084;
import p062G1.UpdateChannel_N85_7efee084;
import p062G1.UserscriptInfo_N85_7efee084;
import p062G1.UserscriptJsonDto_N85_7efee084;
import p062G1.UserscriptMeta_N85_7efee084;
import p110L.ImpExMigrationStorage;
import p110L.ImpExMigrationStorageImpl;
import p130N.Manifest_V2;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p265a4.ListDeserializer;
import p265a4.ListSerializer;
import p280b4.ObjectValueMapDeserializers;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.ObjectValueMapSerializer;
import p280b4.PrimitiveValueMapDeserializer;
import p280b4.PrimitiveValueMapSerializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p320e4.StorageKeyImpl;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p397l4.InterfaceC9494c;
import p407m3.Threading;
import p430o4.AbstractC9808c;
import p430o4.PreferencesAdapter;
import p455q7.Utils4;
import p459r0.AppMigrationAdapterFactory;
import p463r4.AndroidZipperFactory;
import p463r4.ZipEntryInfo;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p528x3.MapExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k0.c, reason: use source file name */
/* JADX INFO: compiled from: TimelineTerminal_N85.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u009f\u00012\u00020\u0001:\u0004 \u0001¡\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u0001072\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\bG\u0010HJ'\u0010M\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bM\u0010NJ'\u0010O\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bO\u0010NJ'\u0010P\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bP\u0010NJ'\u0010Q\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bQ\u0010NJ'\u0010R\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bR\u0010NJ'\u0010S\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bS\u0010NJ'\u0010T\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bT\u0010NJ'\u0010U\u001a\u00020L2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bU\u0010NJ'\u0010V\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bV\u0010NJ'\u0010W\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bW\u0010NJ'\u0010X\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bX\u0010NJ/\u0010Y\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bY\u0010ZJ/\u0010[\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\b[\u0010ZJ/\u0010\\\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\b\\\u0010ZJ'\u0010]\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\b]\u0010NJ-\u0010a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0^H\u0002¢\u0006\u0004\ba\u0010bJ/\u0010c\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bc\u0010ZJ'\u0010d\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bd\u0010NJ'\u0010e\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\be\u0010NJ'\u0010f\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00172\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bf\u0010NJ-\u0010i\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010h\u001a\b\u0012\u0004\u0012\u00020g0^H\u0002¢\u0006\u0004\bi\u0010bJ-\u0010l\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j0^H\u0002¢\u0006\u0004\bl\u0010bJ'\u0010o\u001a\u00020L2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010m\u001a\u00020\u00172\u0006\u0010n\u001a\u00020\u0017H\u0002¢\u0006\u0004\bo\u0010pJ5\u0010u\u001a\u00020L2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010r\u001a\u00020q2\u0014\u0010t\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010L0sH\u0002¢\u0006\u0004\bu\u0010vJ%\u0010y\u001a\u00020L*\u00020\u00142\u0006\u0010w\u001a\u00020\u00172\b\u0010x\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\by\u0010zJ%\u0010{\u001a\u00020L*\u00020\u00142\u0006\u0010w\u001a\u00020\u00172\b\u0010x\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b{\u0010|J%\u0010~\u001a\u00020L*\u00020\u00142\u0006\u0010w\u001a\u00020\u00172\b\u0010x\u001a\u0004\u0018\u00010}H\u0002¢\u0006\u0004\b~\u0010\u007fJ)\u0010\u0081\u0001\u001a\u00020L*\u00020\u00142\u0006\u0010w\u001a\u00020\u00172\t\u0010x\u001a\u0005\u0018\u00010\u0080\u0001H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J0\u0010\u0085\u0001\u001a\u00020L*\u00020\u00142\u0007\u0010\u0083\u0001\u001a\u00020\u00172\u000f\u0010x\u001a\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0084\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J)\u0010\u0088\u0001\u001a\u00020L*\u00020\u00142\u0006\u0010w\u001a\u00020\u00172\t\u0010x\u001a\u0005\u0018\u00010\u0087\u0001H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001d\u0010\u008a\u0001\u001a\u00030\u0087\u0001*\b\u0012\u0004\u0012\u00020\u00170^H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R<\u0010\u009b\u0001\u001a'\u0012\"\u0012 \u0012\u0004\u0012\u00020}\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u0097\u00010s0sj\u0003`\u0098\u00010\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R<\u0010\u009e\u0001\u001a'\u0012\"\u0012 \u0012\u0004\u0012\u00020}\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030\u0097\u00010s0sj\u0003`\u009c\u00010\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009a\u0001¨\u0006¢\u0001"}, m34209d2 = {"Lk0/c;", "Lk0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ll4/c;", "fsAdapter", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V", "Landroid/net/Uri;", "uri", "LL/j;", "c", "(Landroid/net/Uri;)LL/j;", "storageFsAdapter", "Lo4/b;", "basePrefsAdapter", "localizationPrefsAdapter", "", "json", "Le7/E;", "Q", "(Ll4/c;Lo4/b;Lo4/b;Landroid/net/Uri;Ljava/lang/String;)V", "LN/a;", "manifest", "prefsAdapter", "u0", "(LN/a;Lo4/b;)V", TypedValues.Custom.S_STRING, "LG1/m;", "L", "(Ljava/lang/String;)LG1/m;", "LG1/y;", "O", "(Ljava/lang/String;)LG1/y;", "LG1/a;", "D", "(Ljava/lang/String;)LG1/a;", "LG1/z;", "P", "(Ljava/lang/String;)LG1/z;", "LG1/l;", "K", "(Ljava/lang/String;)LG1/l;", "LG1/x;", "N", "(Ljava/lang/String;)LG1/x;", "LG1/e;", "H", "(Ljava/lang/String;)LG1/e;", "LG1/b;", "E", "(Ljava/lang/String;)LG1/b;", "LG1/c;", "F", "(Ljava/lang/String;)LG1/c;", "LG1/d;", "G", "(Ljava/lang/String;)LG1/d;", "Lcom/adguard/android/timevariance/timeline_type/N85/NetworkTypeForUI_N85_7efee084;", "M", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N85/NetworkTypeForUI_N85_7efee084;", "LG1/k;", "J", "(Ljava/lang/String;)LG1/k;", "Lcom/adguard/android/timevariance/timeline_type/N85/FilterSecureDnsType_N85_d339bbaf8;", "I", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N85/FilterSecureDnsType_N85_d339bbaf8;", Action.NAME_ATTRIBUTE, "Lc4/a;", "view", "", "o0", "(Lo4/b;Ljava/lang/String;Lc4/a;)Z", "h0", "R", "T", "c0", "d0", "f0", "i0", "k0", "m0", "n0", "s0", "(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z", "Y", "Z", "a0", "", "LG1/B;", "userscriptsJsonDto", "t0", "(Ll4/c;Lo4/b;Ljava/util/List;)V", "V", "r0", "v0", "X", "Lcom/adguard/android/timevariance/timeline_type/N85/c;", "filterJsonDto", "b0", "Lcom/adguard/android/timevariance/timeline_type/N85/a;", "dnsFiltersJsonDto", "U", "relativePathInZip", "pathToWrite", "W", "(Ll4/c;Ljava/lang/String;Ljava/lang/String;)Z", "Lk0/c$b;", "strategy", "", "map", "l0", "(Lo4/b;Lk0/c$b;Ljava/util/Map;)Z", Action.KEY_ATTRIBUTE, "value", "S", "(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z", "p0", "(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z", "", "e0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z", "", "j0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z", "prefName", "", "q0", "(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z", "LX3/b;", "g0", "(Lo4/b;Ljava/lang/String;LX3/b;)Z", "w0", "(Ljava/util/List;)LX3/b;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "j", "Ll4/c;", "k", "Lr4/b;", "l", "LX3/c;", "m", "Lm3/N;", "LX3/a;", "LG1/n;", "Lcom/adguard/android/management/impex/terminal/FiltersI18Dto_7efee084;", "n", "LX3/a;", "filtersI18DtoAdapter", "Lcom/adguard/android/management/impex/terminal/FiltersTagI18Dto_7efee084;", "o", "filtersTagI18DtoAdapter", "p", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimelineTerminal_N85 extends TimelineZipTerminal {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f36182q = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelineTerminal_N85.class));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, NameDesc_N85_7efee084>>> filtersI18DtoAdapter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, NameDesc_N85_7efee084>>> filtersTagI18DtoAdapter;

    /* JADX INFO: renamed from: k0.c$A */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final A f36190e = new A();

        public A() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$B */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final B f36191e = new B();

        public B() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$C */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C f36192e = new C();

        public C() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$D */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final D f36193e = new D();

        public D() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$E */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX3/b;", "it", "", "a", "(LX3/b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<JsonSerializable2, String> {
        public E() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 it) {
            Intrinsics3.m34267g(it, "it");
            return TimelineTerminal_N85.this.jsonSerializer.mo13518c(it);
        }
    }

    /* JADX INFO: renamed from: k0.c$F */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/q;", "a", "(Lc4/a;)LG1/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements Function1<DeserializedJsonView, OutboundProxy_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final F f36195e = new F();

        public F() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OutboundProxy_N85_7efee084 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (OutboundProxy_N85_7efee084) arrayView.mo13977o(OutboundProxy_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$G */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/u;", "a", "(Lc4/a;)LG1/u;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements Function1<DeserializedJsonView, PersistentOutboundProxyPermissionBundle_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final G f36196e = new G();

        public G() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentOutboundProxyPermissionBundle_N85_7efee084 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentOutboundProxyPermissionBundle_N85_7efee084) arrayView.mo13977o(PersistentOutboundProxyPermissionBundle_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$H */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "json", "", "LG1/t;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<String, List<? extends PersistentFilteringPermissionsBundle_N85_7efee084>> {
        public H() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentFilteringPermissionsBundle_N85_7efee084> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (List) TimelineTerminal_N85.this.jsonSerializer.mo13517b(json, new ListDeserializer(PersistentFilteringPermissionsBundle_N85_7efee084.INSTANCE));
        }
    }

    /* JADX INFO: renamed from: k0.c$I */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LG1/t;", "", "it", "Le7/E;", "a", "(LG1/t;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements Function2<PersistentFilteringPermissionsBundle_N85_7efee084, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11888b f36198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(InterfaceC11888b interfaceC11888b) {
            super(2);
            this.f36198e = interfaceC11888b;
        }

        /* JADX INFO: renamed from: a */
        public final void m33332a(PersistentFilteringPermissionsBundle_N85_7efee084 persistentFilteringPermissionsBundle_N85_7efee084, Boolean bool) {
            Intrinsics3.m34267g(persistentFilteringPermissionsBundle_N85_7efee084, "$this$null");
            InterfaceC11888b interfaceC11888b = this.f36198e;
            if (Intrinsics3.m34262b(interfaceC11888b, InterfaceC11888b.a.f36202a)) {
                persistentFilteringPermissionsBundle_N85_7efee084.m3733b(bool);
            } else if (Intrinsics3.m34262b(interfaceC11888b, InterfaceC11888b.C11599b.f36203a)) {
                persistentFilteringPermissionsBundle_N85_7efee084.m3734c(bool);
            } else if (Intrinsics3.m34262b(interfaceC11888b, InterfaceC11888b.c.f36204a)) {
                persistentFilteringPermissionsBundle_N85_7efee084.m3735d(bool);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle_N85_7efee084 persistentFilteringPermissionsBundle_N85_7efee084, Boolean bool) {
            m33332a(persistentFilteringPermissionsBundle_N85_7efee084, bool);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.c$J */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/w;", "a", "(Lc4/a;)LG1/w;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements Function1<DeserializedJsonView, PortRange_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final J f36199e = new J();

        public J() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PortRange_N85_7efee084 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PortRange_N85_7efee084) arrayView.mo13977o(PortRange_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$K */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LG1/B;", "a", "(Lc4/a;)LG1/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements Function1<DeserializedJsonView, UserscriptJsonDto_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final K f36200e = new K();

        public K() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserscriptJsonDto_N85_7efee084 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (UserscriptJsonDto_N85_7efee084) it.mo13977o(UserscriptJsonDto_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$L */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"k0/c$L", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class L implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f36201e;

        public L(List<String> list) {
            this.f36201e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Iterator<T> it = this.f36201e.iterator();
            while (it.hasNext()) {
                view.mo13999g((String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: k0.c$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lk0/c$b;", "", "a", "b", "c", "Lk0/c$b$a;", "Lk0/c$b$b;", "Lk0/c$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC11888b {

        /* JADX INFO: renamed from: k0.c$b$a */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/c$b$a;", "Lk0/c$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC11888b {

            /* JADX INFO: renamed from: a */
            public static final a f36202a = new a();
        }

        /* JADX INFO: renamed from: k0.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/c$b$b;", "Lk0/c$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11599b implements InterfaceC11888b {

            /* JADX INFO: renamed from: a */
            public static final C11599b f36203a = new C11599b();
        }

        /* JADX INFO: renamed from: k0.c$b$c */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/c$b$c;", "Lk0/c$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements InterfaceC11888b {

            /* JADX INFO: renamed from: a */
            public static final c f36204a = new c();
        }
    }

    /* JADX INFO: renamed from: k0.c$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LG1/n;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11889c extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends NameDesc_N85_7efee084>>> {

        /* JADX INFO: renamed from: e */
        public static final C11889c f36205e = new C11889c();

        /* JADX INFO: renamed from: k0.c$c$a */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LG1/n;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<NameDesc_N85_7efee084>> {

            /* JADX INFO: renamed from: e */
            public static final a f36206e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<NameDesc_N85_7efee084> invoke() {
                return NameDesc_N85_7efee084.INSTANCE;
            }
        }

        public C11889c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, NameDesc_N85_7efee084>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36206e);
        }
    }

    /* JADX INFO: renamed from: k0.c$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LG1/n;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11890d extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends NameDesc_N85_7efee084>>> {

        /* JADX INFO: renamed from: e */
        public static final C11890d f36207e = new C11890d();

        /* JADX INFO: renamed from: k0.c$d$a */
        /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LG1/n;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<NameDesc_N85_7efee084>> {

            /* JADX INFO: renamed from: e */
            public static final a f36208e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<NameDesc_N85_7efee084> invoke() {
                return NameDesc_N85_7efee084.INSTANCE;
            }
        }

        public C11890d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, NameDesc_N85_7efee084>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36208e);
        }
    }

    /* JADX INFO: renamed from: k0.c$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "Le7/E;", "a", "(Lc4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11891e extends Lambda implements Function1<DeserializedJsonView, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesAdapter f36210i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ PreferencesAdapter f36211j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC9494c f36212k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11891e(PreferencesAdapter preferencesAdapter, PreferencesAdapter preferencesAdapter2, InterfaceC9494c interfaceC9494c) {
            super(1);
            this.f36210i = preferencesAdapter;
            this.f36211j = preferencesAdapter2;
            this.f36212k = interfaceC9494c;
        }

        /* JADX INFO: renamed from: a */
        public final void m33339a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null) {
                return;
            }
            for (String str : listMo13971i) {
                if (!TimelineTerminal_N85.this.m33315o0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33308h0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33292R(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33294T(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33303c0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33304d0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33306f0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33309i0(this.f36211j, str, view) && !TimelineTerminal_N85.this.m33311k0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33313m0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33314n0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33319s0(this.f36212k, this.f36210i, str, view) && !TimelineTerminal_N85.this.m33299Y(this.f36212k, this.f36210i, str, view) && !TimelineTerminal_N85.this.m33296V(this.f36212k, this.f36210i, str, view) && !TimelineTerminal_N85.this.m33318r0(this.f36210i, str, view) && !TimelineTerminal_N85.this.m33322v0(this.f36210i, str, view)) {
                    TimelineTerminal_N85.this.m33298X(this.f36210i, str, view);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
            m33339a(deserializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.c$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11892f extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11892f f36213e = new C11892f();

        public C11892f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11893g extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11893g f36214e = new C11893g();

        public C11893g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11894h extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11894h f36215e = new C11894h();

        public C11894h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11895i extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11895i f36216e = new C11895i();

        public C11895i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11896j extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11896j f36217e = new C11896j();

        public C11896j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11897k extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11897k f36218e = new C11897k();

        public C11897k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N85/a;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11898l extends Lambda implements Function1<DeserializedJsonView, DnsFilterJsonDto_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final C11898l f36219e = new C11898l();

        public C11898l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsFilterJsonDto_N85_7efee084 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (DnsFilterJsonDto_N85_7efee084) it.mo13977o(DnsFilterJsonDto_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$m */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "it", "LG1/o;", "LG1/h;", "a", "(Lc4/a;)LG1/o;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<DeserializedJsonView, OptionalHolder_N85_7efee084<DnsServer_N85_7efee084>> {

        /* JADX INFO: renamed from: e */
        public static final m f36220e = new m();

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder_N85_7efee084<DnsServer_N85_7efee084> invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return OptionalHolder_N85_7efee084.INSTANCE.m3724a(it, DnsServer_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$n */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/h;", "a", "(Lc4/a;)LG1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<DeserializedJsonView, DnsServer_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final n f36221e = new n();

        public n() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsServer_N85_7efee084 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (DnsServer_N85_7efee084) arrayView.mo13977o(DnsServer_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$o */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final o f36222e = new o();

        public o() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$p */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N85/c;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final p f36223e = new p();

        public p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N85_7efee084 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N85_7efee084) it.mo13977o(FilterJsonDto_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$q */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N85/c;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final q f36224e = new q();

        public q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N85_7efee084 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N85_7efee084) it.mo13977o(FilterJsonDto_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$r */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final r f36225e = new r();

        public r() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$s */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final s f36226e = new s();

        public s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$t */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/s;", "a", "(Lc4/a;)LG1/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<DeserializedJsonView, PersistentCustomFirewallRuleBundle_N85_7efee084> {

        /* JADX INFO: renamed from: e */
        public static final t f36227e = new t();

        public t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentCustomFirewallRuleBundle_N85_7efee084 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentCustomFirewallRuleBundle_N85_7efee084) arrayView.mo13977o(PersistentCustomFirewallRuleBundle_N85_7efee084.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$u */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LG1/r;", "a", "(Lc4/a;)LG1/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<DeserializedJsonView, PersistedFirewallNotificationRule_N85_50308a8e> {

        /* JADX INFO: renamed from: e */
        public static final u f36228e = new u();

        public u() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistedFirewallNotificationRule_N85_50308a8e invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistedFirewallNotificationRule_N85_50308a8e) arrayView.mo13977o(PersistedFirewallNotificationRule_N85_50308a8e.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.c$v */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final v f36229e = new v();

        public v() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$w */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final w f36230e = new w();

        public w() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$x */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final x f36231e = new x();

        public x() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$y */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final y f36232e = new y();

        public y() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.c$z */
    /* JADX INFO: compiled from: TimelineTerminal_N85.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final z f36233e = new z();

        public z() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineTerminal_N85(Context context, InterfaceC9494c fsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        super(85, new C0528c(), zipperFactory.mo37738a(fsAdapter));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.fsAdapter = fsAdapter;
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.filtersI18DtoAdapter = new ObjectValueMapDeserializers(C11889c.f36205e);
        this.filtersTagI18DtoAdapter = new ObjectValueMapDeserializers(C11890d.f36207e);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: D */
    public final AutoUpdatePeriod_N85_7efee084 m33278D(String string) {
        switch (string.hashCode()) {
            case -841968682:
                if (string.equals("TwelveHours")) {
                    return AutoUpdatePeriod_N85_7efee084.TwelveHours;
                }
                return null;
            case 68476:
                if (string.equals("Day")) {
                    return AutoUpdatePeriod_N85_7efee084.Day;
                }
                return null;
            case 2255364:
                if (string.equals("Hour")) {
                    return AutoUpdatePeriod_N85_7efee084.Hour;
                }
                return null;
            case 752400547:
                if (string.equals("TwoDays")) {
                    return AutoUpdatePeriod_N85_7efee084.TwoDays;
                }
                return null;
            case 828390253:
                if (string.equals("SixHours")) {
                    return AutoUpdatePeriod_N85_7efee084.SixHours;
                }
                return null;
            case 897966129:
                if (string.equals("ThreeHours")) {
                    return AutoUpdatePeriod_N85_7efee084.ThreeHours;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final BlockingMode_N85_7efee084 m33279E(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -429709356) {
            if (iHashCode != 1313264398) {
                if (iHashCode == 1803529904 && string.equals("REFUSED")) {
                    return BlockingMode_N85_7efee084.REFUSED;
                }
            } else if (string.equals("NXDOMAIN")) {
                return BlockingMode_N85_7efee084.NXDOMAIN;
            }
        } else if (string.equals("ADDRESS")) {
            return BlockingMode_N85_7efee084.ADDRESS;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: F */
    public final DatePeriod_N85_7efee084 m33280F(String string) {
        switch (string.hashCode()) {
            case -1394683958:
                if (string.equals("LastWeek")) {
                    return DatePeriod_N85_7efee084.LastWeek;
                }
                return null;
            case -294458006:
                if (string.equals("LastMonth")) {
                    return DatePeriod_N85_7efee084.LastMonth;
                }
                return null;
            case 80981793:
                if (string.equals("Today")) {
                    return DatePeriod_N85_7efee084.Today;
                }
                return null;
            case 752492526:
                if (string.equals("AllTime")) {
                    return DatePeriod_N85_7efee084.AllTime;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: G */
    public final DnsBootstrapUpstreamsType_N85_7efee084 m33281G(String string) {
        if (Intrinsics3.m34262b(string, "Automatic")) {
            return DnsBootstrapUpstreamsType_N85_7efee084.Automatic;
        }
        if (Intrinsics3.m34262b(string, "CustomDns")) {
            return DnsBootstrapUpstreamsType_N85_7efee084.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final DnsFallbackUpstreamsType_N85_7efee084 m33282H(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -679469096) {
            if (iHashCode != -617328117) {
                if (iHashCode == 2433880 && string.equals("None")) {
                    return DnsFallbackUpstreamsType_N85_7efee084.None;
                }
            } else if (string.equals("Automatic")) {
                return DnsFallbackUpstreamsType_N85_7efee084.Automatic;
            }
        } else if (string.equals("CustomDns")) {
            return DnsFallbackUpstreamsType_N85_7efee084.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public final FilterSecureDnsType_N85_d339bbaf8 m33283I(String string) {
        if (Intrinsics3.m34262b(string, "FilterOnTheFly")) {
            return FilterSecureDnsType_N85_d339bbaf8.FilterOnTheFly;
        }
        if (Intrinsics3.m34262b(string, "RedirectToDnsProxy")) {
            return FilterSecureDnsType_N85_d339bbaf8.RedirectToDnsProxy;
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final GroupedStatisticsSortedBy_N85_7efee084 m33284J(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -2063502841) {
            if (iHashCode != -1017545527) {
                if (iHashCode == 1212280587 && string.equals("MostRequested")) {
                    return GroupedStatisticsSortedBy_N85_7efee084.MostRequested;
                }
            } else if (string.equals("MostBlocked")) {
                return GroupedStatisticsSortedBy_N85_7efee084.MostBlocked;
            }
        } else if (string.equals("MostTracked")) {
            return GroupedStatisticsSortedBy_N85_7efee084.MostTracked;
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final HttpsFilteringMode_N85_7efee084 m33285K(String string) {
        if (Intrinsics3.m34262b(string, "AllExceptDomainsFromList")) {
            return HttpsFilteringMode_N85_7efee084.AllExceptDomainsFromList;
        }
        if (Intrinsics3.m34262b(string, "OnlyDomainsFromList")) {
            return HttpsFilteringMode_N85_7efee084.OnlyDomainsFromList;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final LogLevel_N85_7efee084 m33286L(String string) {
        if (Intrinsics3.m34262b(string, "Default")) {
            return LogLevel_N85_7efee084.Default;
        }
        if (Intrinsics3.m34262b(string, "Debug")) {
            return LogLevel_N85_7efee084.Debug;
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final NetworkTypeForUI_N85_7efee084 m33287M(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -851952246) {
            if (iHashCode != 65996) {
                if (iHashCode == 2694997 && string.equals("WiFi")) {
                    return NetworkTypeForUI_N85_7efee084.WiFi;
                }
            } else if (string.equals("Any")) {
                return NetworkTypeForUI_N85_7efee084.Any;
            }
        } else if (string.equals("Cellular")) {
            return NetworkTypeForUI_N85_7efee084.Cellular;
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final RoutingMode_N85_7efee084 m33288N(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -643608097) {
            if (iHashCode != 1343456808) {
                if (iHashCode == 1965431209 && string.equals("LocalVpn")) {
                    return RoutingMode_N85_7efee084.LocalVpn;
                }
            } else if (string.equals("ManualProxy")) {
                return RoutingMode_N85_7efee084.ManualProxy;
            }
        } else if (string.equals("AutoProxy")) {
            return RoutingMode_N85_7efee084.AutoProxy;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: O */
    public final Theme_N85_7efee084 m33289O(String string) {
        switch (string.hashCode()) {
            case -1803461041:
                if (string.equals("System")) {
                    return Theme_N85_7efee084.System;
                }
                return null;
            case 2122646:
                if (string.equals("Dark")) {
                    return Theme_N85_7efee084.Dark;
                }
                return null;
            case 73417974:
                if (string.equals("Light")) {
                    return Theme_N85_7efee084.Light;
                }
                return null;
            case 657699568:
                if (string.equals("SystemDynamic")) {
                    return Theme_N85_7efee084.SystemDynamic;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final UpdateChannel_N85_7efee084 m33290P(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -1539719193) {
            if (iHashCode != -684760187) {
                if (iHashCode == 2066960 && string.equals("Beta")) {
                    return UpdateChannel_N85_7efee084.Beta;
                }
            } else if (string.equals("Nightly")) {
                return UpdateChannel_N85_7efee084.Nightly;
            }
        } else if (string.equals("Release")) {
            return UpdateChannel_N85_7efee084.Release;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public final void m33291Q(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, PreferencesAdapter localizationPrefsAdapter, Uri uri, String json) {
        this.jsonSerializer.mo13516a(json, new C11891e(basePrefsAdapter, localizationPrefsAdapter, storageFsAdapter));
    }

    /* JADX INFO: renamed from: R */
    public final boolean m33292R(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "AutomationEnabled")) {
            return m33293S(basePrefsAdapter, "automation_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "AutomationPinCode")) {
            return m33316p0(basePrefsAdapter, "automation_pin_code", view.mo13978p(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m33293S(PreferencesAdapter preferencesAdapter, String str, Boolean bool) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9391m(storageKeyImpl, bool);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m33294T(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listM28211i0;
        if (!Intrinsics3.m34262b(name, "ShownNotificationUniqueIds")) {
            return false;
        }
        List listMo13975m = view.mo13975m(name, C11892f.f36213e);
        return m33317q0(basePrefsAdapter, "shown_app_conflict_notifications", (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) ? null : _Collections.m28202d1(listM28211i0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX INFO: renamed from: U */
    public final void m33295U(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<DnsFilterJsonDto_N85_7efee084> dnsFiltersJsonDto) {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = dnsFiltersJsonDto.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DnsFilterJsonDto_N85_7efee084 dnsFilterJsonDto_N85_7efee084 = (DnsFilterJsonDto_N85_7efee084) it2.next();
            DnsFilterMetaJsonDto_N85_7efee084 meta = dnsFilterJsonDto_N85_7efee084.getMeta();
            if (meta == null) {
                it = it2;
            } else {
                Integer numValueOf = Integer.valueOf(meta.getId());
                Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    int displayOrder = meta.getDisplayOrder();
                    String name = meta.getName();
                    if (name == null) {
                        it = it2;
                    } else {
                        String description = meta.getDescription();
                        String version = meta.getVersion();
                        FilterGroup_N85_7efee084 group = meta.getGroup();
                        if (group == null) {
                            group = FilterGroup_N85_7efee084.Custom;
                        }
                        FilterGroup_N85_7efee084 filterGroup_N85_7efee084 = group;
                        String subscriptionUrl = meta.getSubscriptionUrl();
                        String homepage = meta.getHomepage();
                        List<FilterTag_N85_7efee084> listM17111k = meta.m17111k();
                        Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                        Boolean enabled = meta.getEnabled();
                        if (enabled != null) {
                            Integer rulesCount = meta.getRulesCount();
                            int iIntValue2 = rulesCount != null ? rulesCount.intValue() : 0;
                            it = it2;
                            arrayList.add(new Filter_N85_7efee084(iIntValue, displayOrder, name, description, version, filterGroup_N85_7efee084, subscriptionUrl, homepage, listM17111k, lastTimeDownloaded));
                            arrayList2.add(new DnsFilterMeta_N85_7efee084(num, enabled, Integer.valueOf(iIntValue2)));
                            String relativePathToFilteringRules = dnsFilterJsonDto_N85_7efee084.getRelativePathToFilteringRules();
                            if (relativePathToFilteringRules != null) {
                                map.put(num, relativePathToFilteringRules);
                            }
                        } else {
                            it = it2;
                        }
                    }
                } else {
                    it = it2;
                }
            }
            it2 = it;
        }
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue3 = ((Number) entry.getKey()).intValue();
            m33297W(storageFsAdapter, (String) entry.getValue(), "/files/dns_filters/filter_" + iIntValue3 + ".txt");
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33307g0(basePrefsAdapter, "dns_filters_list", list != null ? new ListSerializer(list) : null);
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33307g0(basePrefsAdapter, "dns_filters_meta", list2 != null ? new ListSerializer(list2) : null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: V */
    public final boolean m33296V(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List<String> listM28624m;
        List<String> listM28624m2;
        List<String> listM28624m3;
        List listMo13975m;
        List listM28211i0;
        List<String> listM28624m4;
        OptionalHolder_N85_7efee084 optionalHolder_N85_7efee084;
        List<String> listM28624m5;
        List<String> listM28624m6;
        List listMo13975m2;
        List listM28211i1;
        List<DnsFilterJsonDto_N85_7efee084> listM28194Z0;
        switch (name.hashCode()) {
            case -1950346284:
                if (!name.equals("FilterSecureDnsType")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                FilterSecureDnsType_N85_d339bbaf8 filterSecureDnsType_N85_d339bbaf8M33283I = m33283I(strMo13978p);
                Integer numValueOf = filterSecureDnsType_N85_d339bbaf8M33283I != null ? Integer.valueOf(filterSecureDnsType_N85_d339bbaf8M33283I.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "filter_secure_dns_type", numValueOf);
                }
                return false;
            case -1696832019:
                if (!name.equals("DnsBootstrapUpstreamsType")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                DnsBootstrapUpstreamsType_N85_7efee084 dnsBootstrapUpstreamsType_N85_7efee084M33281G = m33281G(strMo13978p2);
                Integer numValueOf2 = dnsBootstrapUpstreamsType_N85_7efee084M33281G != null ? Integer.valueOf(dnsBootstrapUpstreamsType_N85_7efee084M33281G.getCode()) : null;
                if (numValueOf2 != null) {
                    return m33305e0(basePrefsAdapter, "dns_bootstrap_upstreams_type", numValueOf2);
                }
                return false;
            case -1411029174:
                if (!name.equals("BootstrapUpstreams")) {
                    return false;
                }
                List listMo13975m3 = view.mo13975m(name, C11894h.f36215e);
                if (listMo13975m3 == null || (listM28624m = _Collections.m28211i0(listMo13975m3)) == null) {
                    listM28624m = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "dns_bootstrap_upstreams", m33323w0(listM28624m));
            case -1204975513:
                if (name.equals("FilterSecureDnsEnabled")) {
                    return m33293S(basePrefsAdapter, "filter_secure_dns_enabled", view.mo13969g(name));
                }
                return false;
            case -1135967391:
                if (name.equals("BlockedResponseTtlSecs")) {
                    return m33310j0(basePrefsAdapter, "dns_blocked_response_ttl_secs", view.mo13963a(name));
                }
                return false;
            case -1102267548:
                if (name.equals("DetectSearchDomains")) {
                    return m33293S(basePrefsAdapter, "dns_detect_search_domains", view.mo13969g(name));
                }
                return false;
            case -966908437:
                if (name.equals("CustomBlockingIpv4")) {
                    return m33316p0(basePrefsAdapter, "dns_custom_blocking_ipv4", view.mo13978p(name));
                }
                return false;
            case -966908435:
                if (name.equals("CustomBlockingIpv6")) {
                    return m33316p0(basePrefsAdapter, "dns_custom_blocking_ipv6", view.mo13978p(name));
                }
                return false;
            case -900058323:
                if (!name.equals("OutboundProxyDnsUpstreams")) {
                    return false;
                }
                List listMo13975m4 = view.mo13975m(name, o.f36222e);
                if (listMo13975m4 == null || (listM28624m2 = _Collections.m28211i0(listMo13975m4)) == null) {
                    listM28624m2 = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "dns_outbound_proxy_upstreams", m33323w0(listM28624m2));
            case -578398954:
                if (!name.equals("FallbackUpstreams")) {
                    return false;
                }
                List listMo13975m5 = view.mo13975m(name, C11893g.f36214e);
                if (listMo13975m5 == null || (listM28624m3 = _Collections.m28211i0(listMo13975m5)) == null) {
                    listM28624m3 = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "dns_fallback_upstreams", m33323w0(listM28624m3));
            case -569887324:
                if (!name.equals("HostsRulesBlockingMode")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                BlockingMode_N85_7efee084 blockingMode_N85_7efee084M33279E = m33279E(strMo13978p3);
                Integer numValueOf3 = blockingMode_N85_7efee084M33279E != null ? Integer.valueOf(blockingMode_N85_7efee084M33279E.getCode()) : null;
                if (numValueOf3 != null) {
                    return m33305e0(basePrefsAdapter, "dns_hosts_rules_blocking_type", numValueOf3);
                }
                return false;
            case -494443329:
                if (!name.equals("CustomServers") || (listMo13975m = view.mo13975m(name, n.f36221e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "dns_custom_servers", new ListSerializer(listM28211i0));
            case -399191859:
                if (name.equals("DnsTryHttp3ForDoH")) {
                    return m33293S(basePrefsAdapter, "try_http_3_for_doh", view.mo13969g(name));
                }
                return false;
            case -79086618:
                if (name.equals("DnsBlockEch")) {
                    return m33293S(basePrefsAdapter, "dns_block_ech", view.mo13969g(name));
                }
                return false;
            case 122916850:
                if (name.equals("RequestTimeout")) {
                    return m33310j0(basePrefsAdapter, "dns_request_timeout", view.mo13963a(name));
                }
                return false;
            case 204817305:
                if (name.equals("SelectedServerId")) {
                    return m33305e0(basePrefsAdapter, "selected_dns_server_id", view.mo13964b(name));
                }
                return false;
            case 417669018:
                if (name.equals("DnsCacheSize")) {
                    return m33310j0(basePrefsAdapter, "dns_cache_size", view.mo13963a(name));
                }
                return false;
            case 494481701:
                if (!name.equals("AdBlockRulesBlockingMode")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                BlockingMode_N85_7efee084 blockingMode_N85_7efee084M33279E2 = m33279E(strMo13978p4);
                Integer numValueOf4 = blockingMode_N85_7efee084M33279E2 != null ? Integer.valueOf(blockingMode_N85_7efee084M33279E2.getCode()) : null;
                if (numValueOf4 != null) {
                    return m33305e0(basePrefsAdapter, "dns_ad_blocking_rules_blocking_type", numValueOf4);
                }
                return false;
            case 541220049:
                if (name.equals("DnsEnableServfailOnUpstreamsFailure")) {
                    return m33293S(basePrefsAdapter, "enable_servfail_on_upstreams_failure", view.mo13969g(name));
                }
                return false;
            case 653609677:
                if (!name.equals("FallbackDomains")) {
                    return false;
                }
                List listMo13975m6 = view.mo13975m(name, C11895i.f36216e);
                if (listMo13975m6 == null || (listM28624m4 = _Collections.m28211i0(listMo13975m6)) == null) {
                    listM28624m4 = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "dns_fallback_domains", m33323w0(listM28624m4));
            case 680382554:
                if (name.equals("DnsUserFiltersEnabled")) {
                    return m33293S(basePrefsAdapter, "dns_user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 844904926:
                if (!name.equals("SelectedServer") || (optionalHolder_N85_7efee084 = (OptionalHolder_N85_7efee084) view.mo13973k(name, m.f36220e)) == null) {
                    return false;
                }
                DnsServer_N85_7efee084 dnsServer_N85_7efee084 = (DnsServer_N85_7efee084) optionalHolder_N85_7efee084.m3723a();
                m33305e0(basePrefsAdapter, "selected_dns_server_id", dnsServer_N85_7efee084 != null ? Integer.valueOf(dnsServer_N85_7efee084.getId()) : null);
                DnsServer_N85_7efee084 dnsServer_N85_7efee085 = (DnsServer_N85_7efee084) optionalHolder_N85_7efee084.m3723a();
                Integer numValueOf5 = dnsServer_N85_7efee085 != null ? Integer.valueOf(dnsServer_N85_7efee085.getProviderId()) : null;
                DnsServer_N85_7efee084 dnsServer_N85_7efee086 = (DnsServer_N85_7efee084) optionalHolder_N85_7efee084.m3723a();
                return m33307g0(basePrefsAdapter, "preferred_servers_by_user", new PrimitiveValueMapSerializer(MapsJVM.m28275e(Tuples3.m27680a(numValueOf5, dnsServer_N85_7efee086 != null ? dnsServer_N85_7efee086.getType() : null))));
            case 1045458521:
                if (name.equals("DnsIgnoreUnavailableProxy")) {
                    return m33293S(basePrefsAdapter, "dns_ignore_unavailable_outbound_proxy", view.mo13969g(name));
                }
                return false;
            case 1197948320:
                if (name.equals("DnsFilteringEnabled")) {
                    return m33293S(basePrefsAdapter, "dns_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case 1405309627:
                if (name.equals("DnsEnableFallbackForNonFallbackDomains")) {
                    return m33293S(basePrefsAdapter, "enable_fallback_for_non_fallback_domains", view.mo13969g(name));
                }
                return false;
            case 1504828784:
                if (!name.equals("FallbackUpstreamsType")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                if (!(strMo13978p5 instanceof String)) {
                    return false;
                }
                DnsFallbackUpstreamsType_N85_7efee084 dnsFallbackUpstreamsType_N85_7efee084M33282H = m33282H(strMo13978p5);
                Integer numValueOf6 = dnsFallbackUpstreamsType_N85_7efee084M33282H != null ? Integer.valueOf(dnsFallbackUpstreamsType_N85_7efee084M33282H.getCode()) : null;
                if (numValueOf6 != null) {
                    return m33305e0(basePrefsAdapter, "dns_fallback_upstreams_type", numValueOf6);
                }
                return false;
            case 1531300551:
                if (!name.equals("DnsDisabledUserRules")) {
                    return false;
                }
                List listMo13975m7 = view.mo13975m(name, C11897k.f36218e);
                if (listMo13975m7 == null || (listM28624m5 = _Collections.m28211i0(listMo13975m7)) == null) {
                    listM28624m5 = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "disabled_dns_user_rules", m33323w0(listM28624m5));
            case 1811678380:
                if (name.equals("DnsModuleEnabled")) {
                    return m33293S(basePrefsAdapter, "dns_enabled", view.mo13969g(name));
                }
                return false;
            case 1861950196:
                if (!name.equals("DnsAllUserRules")) {
                    return false;
                }
                List listMo13975m8 = view.mo13975m(name, C11896j.f36217e);
                if (listMo13975m8 == null || (listM28624m6 = _Collections.m28211i0(listMo13975m8)) == null) {
                    listM28624m6 = Collections4.m28624m();
                }
                return m33307g0(basePrefsAdapter, "dns_user_rules", m33323w0(listM28624m6));
            case 1935286962:
                if (!name.equals("DnsFilters") || (listMo13975m2 = view.mo13975m(name, C11898l.f36219e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i1)) == null) {
                    return false;
                }
                m33295U(storageFsAdapter, basePrefsAdapter, listM28194Z0);
                return true;
            case 2135564549:
                if (name.equals("DnsEnableUpstreamsValidation")) {
                    return m33293S(basePrefsAdapter, "enable_upstreams_validation", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m33297W(InterfaceC9494c storageFsAdapter, String relativePathInZip, String pathToWrite) {
        String strM33709k = m33709k(relativePathInZip);
        if (strM33709k == null) {
            return false;
        }
        m33259d(pathToWrite, strM33709k, storageFsAdapter);
        return true;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m33298X(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Map<String, Boolean> map = (Map) view.mo13979q(name, PrimitiveValueMapDeserializer.INSTANCE.m15535a());
        if (map == null) {
            return false;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1348367499) {
            if (name.equals("TrafficFilteringPermissionsList")) {
                return m33312l0(basePrefsAdapter, InterfaceC11888b.c.f36204a, map);
            }
            return false;
        }
        if (iHashCode == 459374691) {
            if (name.equals("HttpsFilteringPermissionsList")) {
                return m33312l0(basePrefsAdapter, InterfaceC11888b.C11599b.f36203a, map);
            }
            return false;
        }
        if (iHashCode == 1370105482 && name.equals("AdBlockingPermissionsList")) {
            return m33312l0(basePrefsAdapter, InterfaceC11888b.a.f36202a, map);
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m33299Y(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        boolean zM33300Z = m33300Z(storageFsAdapter, basePrefsAdapter, name, view);
        return !zM33300Z ? m33301a0(basePrefsAdapter, name, view) : zM33300Z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Z */
    public final boolean m33300Z(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        List<FilterJsonDto_N85_7efee084> listM28194Z0;
        List listMo13975m2;
        List listM28211i1;
        List<FilterJsonDto_N85_7efee084> listM28194Z1;
        switch (name.hashCode()) {
            case -1663608157:
                if (name.equals("SelfDestructingThirdPartyCookie")) {
                    return m33293S(basePrefsAdapter, "self_destructing_third_party_cookie", view.mo13969g(name));
                }
                return false;
            case -1612867189:
                if (name.equals("HideIpAddress")) {
                    return m33293S(basePrefsAdapter, "hide_ip_address", view.mo13969g(name));
                }
                return false;
            case -1393523620:
                if (name.equals("CustomReferer")) {
                    return m33316p0(basePrefsAdapter, "custom_referer", view.mo13978p(name));
                }
                return false;
            case -1379045936:
                if (!name.equals("AnnoyancesAndSocialFilters")) {
                    return false;
                }
                if (basePrefsAdapter.mo9390l(new StorageKeyImpl("filters_list")) && basePrefsAdapter.mo9390l(new StorageKeyImpl("filters_list_meta"))) {
                    view = null;
                }
                if (view == null || (listMo13975m = view.mo13975m(name, q.f36224e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i0)) == null) {
                    return false;
                }
                m33302b0(storageFsAdapter, basePrefsAdapter, listM28194Z0);
                return true;
            case -1265279657:
                if (name.equals("FirstPartyCookieValue")) {
                    return m33305e0(basePrefsAdapter, "first_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case -1043668225:
                if (name.equals("LanguageSpecificAdBlockingEnabled")) {
                    return m33293S(basePrefsAdapter, "language_specific_ad_blocking", view.mo13969g(name));
                }
                return false;
            case -882182084:
                if (name.equals("CustomIpAddress")) {
                    return m33316p0(basePrefsAdapter, "custom_ip_address", view.mo13978p(name));
                }
                return false;
            case -81652294:
                if (name.equals("SelfDestructingFirstPartyCookie")) {
                    return m33293S(basePrefsAdapter, "self_destructing_first_party_cookie", view.mo13969g(name));
                }
                return false;
            case 480831379:
                if (name.equals("AnnoyancesBlockingEnabled")) {
                    return m33293S(basePrefsAdapter, "annoyances_enabled", view.mo13969g(name));
                }
                return false;
            case 810105819:
                if (!name.equals("Filters") || (listMo13975m2 = view.mo13975m(name, p.f36223e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28194Z1 = _Collections.m28194Z0(listM28211i1)) == null) {
                    return false;
                }
                m33302b0(storageFsAdapter, basePrefsAdapter, listM28194Z1);
                return true;
            case 839785282:
                if (name.equals("BlockLocation")) {
                    return m33293S(basePrefsAdapter, "block_location", view.mo13969g(name));
                }
                return false;
            case 1359497912:
                if (name.equals("HideUserAgent")) {
                    return m33293S(basePrefsAdapter, "hide_user_agent", view.mo13969g(name));
                }
                return false;
            case 1656767113:
                if (name.equals("AdBlockingEnabled")) {
                    return m33293S(basePrefsAdapter, "ad_blocking_enabled", view.mo13969g(name));
                }
                return false;
            case 1679868922:
                if (name.equals("BrowsingSecurityEnabled")) {
                    return m33293S(basePrefsAdapter, "browsing_security_enabled", view.mo13969g(name));
                }
                return false;
            case 1854662715:
                if (name.equals("StealthModeEnabled")) {
                    return m33293S(basePrefsAdapter, "stealth_mode_enabled", view.mo13969g(name));
                }
                return false;
            case 1882309362:
                if (name.equals("HideRefererFromThirdParties")) {
                    return m33293S(basePrefsAdapter, "hide_referer_from_third_parties", view.mo13969g(name));
                }
                return false;
            case 1931723278:
                if (name.equals("ThirdPartyCookieValue")) {
                    return m33305e0(basePrefsAdapter, "third_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case 2090183017:
                if (name.equals("CustomUserAgent")) {
                    return m33316p0(basePrefsAdapter, "custom_user_agent", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a0 */
    public final boolean m33301a0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List<String> listM28624m;
        List listM28211i0;
        List<String> listM28624m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1935559206:
                if (name.equals("AllowListEnabled")) {
                    return m33293S(basePrefsAdapter, "allow_list_enabled", view.mo13969g(name));
                }
                return false;
            case -1781848486:
                if (name.equals("WriteHar")) {
                    return m33293S(basePrefsAdapter, "write_har", view.mo13969g(name));
                }
                return false;
            case -1642086086:
                if (name.equals("BlockWebRtc")) {
                    return m33293S(basePrefsAdapter, "block_web_rtc", view.mo13969g(name));
                }
                return false;
            case -1567362140:
                if (name.equals("ProtectFromDpi")) {
                    return m33293S(basePrefsAdapter, "protect_from_dpi", view.mo13969g(name));
                }
                return false;
            case -1545023773:
                if (name.equals("HttpSplitFragmentSize")) {
                    return m33305e0(basePrefsAdapter, "http_split_fragment_size", view.mo13964b(name));
                }
                return false;
            case -1375750985:
                if (name.equals("IncreaseFirstPacketSize")) {
                    return m33293S(basePrefsAdapter, "increase_first_packet_size", view.mo13969g(name));
                }
                return false;
            case -1008458900:
                if (name.equals("DisabledAllowListRules")) {
                    return m33316p0(basePrefsAdapter, "disabled_allow_list_rules", view.mo13978p(name));
                }
                return false;
            case -808246413:
                if (name.equals("BlockPushApi")) {
                    return m33293S(basePrefsAdapter, "block_push_api", view.mo13969g(name));
                }
                return false;
            case -602295978:
                if (name.equals("RemoveXClientDataHeader")) {
                    return m33293S(basePrefsAdapter, "remove_x_client_data_header", view.mo13969g(name));
                }
                return false;
            case -455568495:
                if (name.equals("UserFiltersEnabled")) {
                    return m33293S(basePrefsAdapter, "user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 265752977:
                if (name.equals("AllAllowListRules")) {
                    return m33316p0(basePrefsAdapter, "all_allow_list_rules", view.mo13978p(name));
                }
                return false;
            case 613826002:
                if (name.equals("DisableCacheForThirdPartyRequests")) {
                    return m33293S(basePrefsAdapter, "disable_cache_for_third_party_requests", view.mo13969g(name));
                }
                return false;
            case 663372976:
                if (name.equals("DisabledUserRules")) {
                    List listMo13975m = view.mo13975m(name, s.f36226e);
                    if (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28624m = _Collections.m28194Z0(listM28211i0)) == null) {
                        listM28624m = Collections4.m28624m();
                    }
                    return m33307g0(basePrefsAdapter, "disabled_user_filter_rules", m33323w0(listM28624m));
                }
                return false;
            case 1151390368:
                if (name.equals("SendDoNotTrackSignals")) {
                    return m33293S(basePrefsAdapter, "send_do_not_track_signals", view.mo13969g(name));
                }
                return false;
            case 1398631983:
                if (name.equals("SplitDelayMs")) {
                    return m33305e0(basePrefsAdapter, "split_delay_ms", view.mo13964b(name));
                }
                return false;
            case 1535316654:
                if (name.equals("DisableThirdPartyRequestsAuthorization")) {
                    return m33293S(basePrefsAdapter, "disable_third_party_requests_authorization", view.mo13969g(name));
                }
                return false;
            case 1586123627:
                if (name.equals("AllUserRules")) {
                    List listMo13975m2 = view.mo13975m(name, r.f36225e);
                    if (listMo13975m2 == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28624m2 = _Collections.m28194Z0(listM28211i1)) == null) {
                        listM28624m2 = Collections4.m28624m();
                    }
                    return m33307g0(basePrefsAdapter, "all_user_filter_rules", m33323w0(listM28624m2));
                }
                return false;
            case 1618153790:
                if (name.equals("HideSearchQuery")) {
                    return m33293S(basePrefsAdapter, "hide_search_query", view.mo13969g(name));
                }
                return false;
            case 1820748095:
                if (name.equals("HttpSpaceJuggling")) {
                    return m33293S(basePrefsAdapter, "http_space_juggling", view.mo13969g(name));
                }
                return false;
            case 2099496388:
                if (name.equals("ClientHelloSplitFragmentSize")) {
                    return m33305e0(basePrefsAdapter, "client_hello_split_fragment_size", view.mo13964b(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX INFO: renamed from: b0 */
    public final void m33302b0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<FilterJsonDto_N85_7efee084> filterJsonDto) {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = filterJsonDto.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FilterJsonDto_N85_7efee084 filterJsonDto_N85_7efee084 = (FilterJsonDto_N85_7efee084) it2.next();
            FilterMetaJsonDto_N85_7efee084 meta = filterJsonDto_N85_7efee084.getMeta();
            if (meta == null) {
                it = it2;
            } else {
                Integer numValueOf = Integer.valueOf(meta.getId());
                Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    int displayOrder = meta.getDisplayOrder();
                    String name = meta.getName();
                    if (name == null) {
                        it = it2;
                    } else {
                        String description = meta.getDescription();
                        String version = meta.getVersion();
                        FilterGroup_N85_7efee084 group = meta.getGroup();
                        if (group == null) {
                            it = it2;
                        } else {
                            String subscriptionUrl = meta.getSubscriptionUrl();
                            String homepage = meta.getHomepage();
                            List<FilterTag_N85_7efee084> listM17127j = meta.m17127j();
                            Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                            Boolean enabled = meta.getEnabled();
                            if (enabled != null) {
                                it = it2;
                                Boolean trusted = meta.getTrusted();
                                if (trusted != null) {
                                    arrayList.add(new Filter_N85_7efee084(iIntValue, displayOrder, name, description, version, group, subscriptionUrl, homepage, listM17127j, lastTimeDownloaded));
                                    arrayList2.add(new FilterMeta_N85_7efee084(num, enabled, trusted));
                                    String relativePathToFilteringRules = filterJsonDto_N85_7efee084.getRelativePathToFilteringRules();
                                    if (relativePathToFilteringRules != null) {
                                        map.put(Integer.valueOf(meta.getId()), relativePathToFilteringRules);
                                    }
                                }
                            } else {
                                it = it2;
                            }
                        }
                    }
                } else {
                    it = it2;
                }
            }
            it2 = it;
        }
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            m33297W(storageFsAdapter, (String) entry.getValue(), "/files/filters/filter_" + iIntValue2 + ".txt");
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33307g0(basePrefsAdapter, "filters_list", list != null ? new ListSerializer(list) : null);
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33307g0(basePrefsAdapter, "filters_list_meta", list2 != null ? new ListSerializer(list2) : null);
    }

    @Override // p382k0.BaseTimelineTerminal
    /* JADX INFO: renamed from: c */
    public ImpExMigrationStorage mo33258c(Uri uri) {
        String strM33709k;
        Intrinsics3.m34267g(uri, "uri");
        ImpExMigrationStorageImpl impExMigrationStorageImpl = new ImpExMigrationStorageImpl(this.fsAdapter, this.threading);
        AppMigrationAdapterFactory appMigrationAdapterFactoryMo7323b = impExMigrationStorageImpl.mo7323b();
        InterfaceC9494c fsAdapter = appMigrationAdapterFactoryMo7323b.getFsAdapter();
        PreferencesAdapter preferencesAdapterMo9080e = appMigrationAdapterFactoryMo7323b.mo9080e(new AbstractC9808c.a("base", this.context));
        PreferencesAdapter preferencesAdapterMo9080e2 = appMigrationAdapterFactoryMo7323b.mo9080e(new AbstractC9808c.a("localizations", this.context));
        if (!m33707i(uri)) {
            f36182q.error("Failed to load ZIP structure from URI: " + uri);
            return impExMigrationStorageImpl;
        }
        try {
            for (ZipEntryInfo zipEntryInfo : m33706h()) {
                String strM37617m = Utils4.m37617m(new File(zipEntryInfo.getPath()));
                if (Intrinsics3.m34262b(strM37617m, FileType.Json.getExtension())) {
                    String strM33709k2 = m33709k(zipEntryInfo.getPath());
                    if (strM33709k2 != null) {
                        m33291Q(fsAdapter, preferencesAdapterMo9080e, preferencesAdapterMo9080e2, uri, strM33709k2);
                    }
                } else if (Intrinsics3.m34262b(strM37617m, FileType.Manifest.getExtension()) && (strM33709k = m33709k(zipEntryInfo.getPath())) != null) {
                    m33321u0((Manifest_V2) this.jsonSerializer.mo13517b(strM33709k, new Manifest_V2()), preferencesAdapterMo9080e);
                }
            }
            return impExMigrationStorageImpl;
        } finally {
            m33703e();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c0 */
    public final boolean m33303c0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        GlobalFirewallRule_N85_7efee084 globalFirewallRule_N85_7efee084;
        List listMo13975m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1632715263:
                if (name.equals("FirewallEnabled")) {
                    return m33293S(basePrefsAdapter, "firewall_enabled", view.mo13969g(name));
                }
                return false;
            case -533922183:
                if (name.equals("FirewallNotificationsEnabled")) {
                    return m33293S(basePrefsAdapter, "firewall_notifications_enabled", view.mo13969g(name));
                }
                return false;
            case -140632378:
                if (!name.equals("FirewallCustomRules") || (listMo13975m = view.mo13975m(name, t.f36227e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "firewall_custom_rules", new ListSerializer(listM28211i0));
            case 1721879490:
                if (name.equals("FirewallGlobalRuleEnabled")) {
                    return m33293S(basePrefsAdapter, "firewall_global_rule_enabled", view.mo13969g(name));
                }
                return false;
            case 1826773631:
                if (name.equals("FirewallGlobalRule") && (globalFirewallRule_N85_7efee084 = (GlobalFirewallRule_N85_7efee084) view.mo13979q(name, GlobalFirewallRule_N85_7efee084.INSTANCE)) != null) {
                    return m33307g0(basePrefsAdapter, "firewall_global_rule", globalFirewallRule_N85_7efee084);
                }
                return false;
            case 1845294900:
                if (name.equals("FirewallCustomRuleEnabled")) {
                    return m33293S(basePrefsAdapter, "firewall_custom_rules_enabled", view.mo13969g(name));
                }
                return false;
            case 2078698892:
                if (!name.equals("FirewallNotificationRules") || (listMo13975m2 = view.mo13975m(name, u.f36228e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "firewall_notification_rules", new ListSerializer(listM28211i1));
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d0 */
    public final boolean m33304d0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List<String> listM28211i0;
        List listMo13975m2;
        List<String> listM28211i1;
        List listMo13975m3;
        List<String> listM28211i2;
        List listMo13975m4;
        List<String> listM28211i3;
        List listMo13975m5;
        List<String> listM28211i4;
        List listMo13975m6;
        List<String> listM28211i5;
        List listMo13975m7;
        List<String> listM28211i6;
        List listMo13975m8;
        List<String> listM28211i7;
        List listMo13975m9;
        List<String> listM28211i8;
        switch (name.hashCode()) {
            case -2093848306:
                if (!name.equals("HttpsMode")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                HttpsFilteringMode_N85_7efee084 httpsFilteringMode_N85_7efee084M33285K = m33285K(strMo13978p);
                Integer numValueOf = httpsFilteringMode_N85_7efee084M33285K != null ? Integer.valueOf(httpsFilteringMode_N85_7efee084M33285K.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "https_filtering_mode", numValueOf);
                }
                return false;
            case -2065320196:
                if (!name.equals("HttpsAllowList") || (listMo13975m = view.mo13975m(name, A.f36190e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "https_allow_list", m33323w0(listM28211i0));
            case -1891643749:
                if (!name.equals("DisabledHttpsBlocklistRules") || (listMo13975m2 = view.mo13975m(name, x.f36231e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "disabled_https_block_list_rules", m33323w0(listM28211i1));
            case -1840795798:
                if (name.equals("RedirectDnsOverHttps")) {
                    return m33293S(basePrefsAdapter, "redirect_dns_over_https", view.mo13969g(name));
                }
                return false;
            case -1620724894:
                if (!name.equals("ExcludedSubdomainsHttpsAllowlistRules") || (listMo13975m3 = view.mo13975m(name, y.f36232e)) == null || (listM28211i2 = _Collections.m28211i0(listMo13975m3)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "excluded_subdomains_https_allow_list_rules", m33323w0(listM28211i2));
            case -1564895680:
                if (!name.equals("HttpsBlockList") || (listMo13975m4 = view.mo13975m(name, B.f36191e)) == null || (listM28211i3 = _Collections.m28211i0(listMo13975m4)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "https_block_list", m33323w0(listM28211i3));
            case -1437312914:
                if (!name.equals("DisabledHttpsAllowlistCustomRules") || (listMo13975m5 = view.mo13975m(name, w.f36230e)) == null || (listM28211i4 = _Collections.m28211i0(listMo13975m5)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "disabled_https_allow_list_custom_rules", m33323w0(listM28211i4));
            case -1235221214:
                if (name.equals("Http3FilteringEnabled")) {
                    return m33293S(basePrefsAdapter, "http_3_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -1232157973:
                if (!name.equals("DeletedHttpsAllowlistDefaultRules") || (listMo13975m6 = view.mo13975m(name, C.f36192e)) == null || (listM28211i5 = _Collections.m28211i0(listMo13975m6)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "deleted_https_allow_list_default_rules", m33323w0(listM28211i5));
            case -770747638:
                if (name.equals("OcspCheckEnabled")) {
                    return m33293S(basePrefsAdapter, "enable_ocsp", view.mo13969g(name));
                }
                return false;
            case -522746526:
                if (name.equals("HttpsFilteringEnabled")) {
                    return m33293S(basePrefsAdapter, "https_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -57110646:
                if (!name.equals("HttpsAllowlistCustomRules") || (listMo13975m7 = view.mo13975m(name, v.f36229e)) == null || (listM28211i6 = _Collections.m28211i0(listMo13975m7)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "https_allow_list_custom_rules", m33323w0(listM28211i6));
            case 307888925:
                if (name.equals("HttpsFilterWithEvCertificate")) {
                    return m33293S(basePrefsAdapter, "filter_with_ev_certificate", view.mo13969g(name));
                }
                return false;
            case 328948993:
                if (name.equals("HttpsBlocklistEnabled")) {
                    return m33293S(basePrefsAdapter, "https_block_list_enabled", view.mo13969g(name));
                }
                return false;
            case 707706526:
                if (!name.equals("ExcludedSubdomainsHttpsBlocklistRules") || (listMo13975m8 = view.mo13975m(name, z.f36233e)) == null || (listM28211i7 = _Collections.m28211i0(listMo13975m8)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "excluded_subdomains_https_block_list_rules", m33323w0(listM28211i7));
            case 1372288743:
                if (name.equals("EnableEch")) {
                    return m33293S(basePrefsAdapter, "enable_ech", view.mo13969g(name));
                }
                return false;
            case 1665844174:
                if (!name.equals("DisabledHttpsAllowlistDefaultRules") || (listMo13975m9 = view.mo13975m(name, D.f36193e)) == null || (listM28211i8 = _Collections.m28211i0(listMo13975m9)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "disabled_https_allow_list_default_rules", m33323w0(listM28211i8));
            case 2052184229:
                if (name.equals("HttpsAllowListEnabled")) {
                    return m33293S(basePrefsAdapter, "https_allow_list_enabled", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m33305e0(PreferencesAdapter preferencesAdapter, String str, Integer num) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9398t(storageKeyImpl, num);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m33306f0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "IntegrationEnabled")) {
            return m33293S(basePrefsAdapter, "integration_enabled", view.mo13969g(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m33307g0(PreferencesAdapter preferencesAdapter, String str, JsonSerializable2 jsonSerializable2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9387i(storageKeyImpl, jsonSerializable2, new E());
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m33308h0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (!Intrinsics3.m34262b(name, "LicenseKey")) {
            return false;
        }
        String strMo13978p = view.mo13978p(name);
        if (strMo13978p != null) {
            m33307g0(basePrefsAdapter, "plus_cached_state", new CachedPaid(strMo13978p));
        }
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m33309i0(PreferencesAdapter localizationPrefsAdapter, String name, DeserializedJsonView view) {
        Map map;
        Map map2;
        if (Intrinsics3.m34262b(name, "FiltersLocalizations")) {
            if (view == null || (map2 = (Map) view.mo13979q(name, this.filtersI18DtoAdapter)) == null) {
                return true;
            }
            for (Map.Entry entry : map2.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                String str = "filter_" + iIntValue;
                Map mapM39828b = MapExtensions.m39828b((Map) entry.getValue());
                m33307g0(localizationPrefsAdapter, str, mapM39828b != null ? new ObjectValueMapSerializer(mapM39828b) : null);
            }
            return true;
        }
        if (!Intrinsics3.m34262b(name, "TagsLocalizations")) {
            return false;
        }
        if (view == null || (map = (Map) view.mo13979q(name, this.filtersTagI18DtoAdapter)) == null) {
            return true;
        }
        for (Map.Entry entry2 : map.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            Map map3 = (Map) entry2.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry3 : map3.entrySet()) {
                NameDesc_N85_7efee084 nameDesc_N85_7efee084 = (NameDesc_N85_7efee084) entry3.getValue();
                if (nameDesc_N85_7efee084.getName().length() > 0 || nameDesc_N85_7efee084.getDescription().length() > 0) {
                    linkedHashMap.put(entry3.getKey(), entry3.getValue());
                }
            }
            String str2 = "tag_" + iIntValue2;
            Map mapM39828b2 = MapExtensions.m39828b(linkedHashMap);
            m33307g0(localizationPrefsAdapter, str2, mapM39828b2 != null ? new ObjectValueMapSerializer(mapM39828b2) : null);
        }
        return true;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m33310j0(PreferencesAdapter preferencesAdapter, String str, Long l10) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9380b(storageKeyImpl, l10);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k0 */
    public final boolean m33311k0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        List listMo13975m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1870776082:
                if (name.equals("SelectedProxyId")) {
                    return m33305e0(basePrefsAdapter, "selected_proxy_id", view.mo13964b(name));
                }
                return false;
            case -1813543654:
                if (!name.equals("OutboundProxiesList") || (listMo13975m = view.mo13975m(name, F.f36195e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "proxies", new ListSerializer(listM28211i0));
            case -1024398301:
                if (name.equals("OutboundProxyEnabled")) {
                    return m33293S(basePrefsAdapter, "outbound_proxy_enabled", view.mo13969g(name));
                }
                return false;
            case -531851740:
                if (!name.equals("OutboundProxyPermissionsList") || (listMo13975m2 = view.mo13975m(name, G.f36196e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "outbound_proxy_permissions_list", new ListSerializer(listM28211i1));
            case -485306993:
                if (name.equals("OutboundProxyAllowToFilterDnsRequests")) {
                    return m33293S(basePrefsAdapter, "outbound_proxy_allow_to_filter_dns_requests", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m33312l0(PreferencesAdapter basePrefsAdapter, InterfaceC11888b strategy, Map<String, Boolean> map) {
        List<PersistentFilteringPermissionsBundle_N85_7efee084> arrayList;
        Object obj;
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("filtering_permissions_list");
        Map mapM28293w = Maps2.m28293w(map);
        List list = (List) basePrefsAdapter.mo9381c(storageKeyImpl, null, new H());
        if (list == null || (arrayList = _Collections.m28198b1(list)) == null) {
            arrayList = new ArrayList();
        }
        I i10 = new I(strategy);
        for (PersistentFilteringPermissionsBundle_N85_7efee084 persistentFilteringPermissionsBundle_N85_7efee084 : arrayList) {
            Iterator<T> it = persistentFilteringPermissionsBundle_N85_7efee084.m3732a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                if (mapM28293w.containsKey(next)) {
                    obj = mapM28293w.get(next);
                    break;
                }
            }
            i10.mo40893invoke(persistentFilteringPermissionsBundle_N85_7efee084, obj);
            Iterator<T> it2 = persistentFilteringPermissionsBundle_N85_7efee084.m3732a().iterator();
            while (it2.hasNext()) {
                mapM28293w.remove((String) it2.next());
            }
        }
        ArrayList arrayList2 = new ArrayList(mapM28293w.size());
        for (Iterator it3 = mapM28293w.entrySet().iterator(); it3.hasNext(); it3 = it3) {
            Map.Entry entry = (Map.Entry) it3.next();
            String str = (String) entry.getKey();
            Boolean bool = (Boolean) entry.getValue();
            PersistentFilteringPermissionsBundle_N85_7efee084 persistentFilteringPermissionsBundle_N85_7efee085 = new PersistentFilteringPermissionsBundle_N85_7efee084(CollectionsJVM.m28616e(str), null, null, null, 14, null);
            i10.mo40893invoke(persistentFilteringPermissionsBundle_N85_7efee085, bool);
            arrayList2.add(persistentFilteringPermissionsBundle_N85_7efee085);
        }
        arrayList.addAll(arrayList2);
        m33307g0(basePrefsAdapter, storageKeyImpl.getValue(), new ListSerializer(arrayList));
        return basePrefsAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m0 */
    public final boolean m33313m0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        switch (name.hashCode()) {
            case -2012585053:
                if (name.equals("ExcludedPackagesAndUids")) {
                    return m33316p0(basePrefsAdapter, "excluded_packages_and_uids", view.mo13978p(name));
                }
                return false;
            case -1909420932:
                if (name.equals("VpnRevocationRecoveryDelay")) {
                    return m33310j0(basePrefsAdapter, "vpn_revocation_recovery_delay", view.mo13963a(name));
                }
                return false;
            case -1672698893:
                if (name.equals("QuicBypassPackages")) {
                    return m33316p0(basePrefsAdapter, "quic_bypass_packages", view.mo13978p(name));
                }
                return false;
            case -1655354125:
                if (name.equals("ReconfigureAutoProxyOnNetworkChange")) {
                    return m33293S(basePrefsAdapter, "reconfigure_auto_proxy", view.mo13969g(name));
                }
                return false;
            case -1478161482:
                if (name.equals("ScriptletsDebuggingEnabled")) {
                    return m33293S(basePrefsAdapter, "scriptlets_debugging_enabled", view.mo13969g(name));
                }
                return false;
            case -1207528711:
                if (name.equals("ExcludedIPv4Routes")) {
                    return m33316p0(basePrefsAdapter, "excluded_ipv4_routes", view.mo13978p(name));
                }
                return false;
            case -831741496:
                if (name.equals("RemovedHtmlLogEnabled")) {
                    return m33293S(basePrefsAdapter, "removed_html_log_enabled", view.mo13969g(name));
                }
                return false;
            case -459334018:
                if (name.equals("IPv6FilteringEnabled")) {
                    return m33293S(basePrefsAdapter, "ipv6_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -430185623:
                if (!name.equals("RoutingMode")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                RoutingMode_N85_7efee084 routingMode_N85_7efee084M33288N = m33288N(strMo13978p);
                Integer numValueOf = routingMode_N85_7efee084M33288N != null ? Integer.valueOf(routingMode_N85_7efee084M33288N.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "routing_mode", numValueOf);
                }
                return false;
            case -260249097:
                if (name.equals("TcpKeepAliveIdleTimeSeconds")) {
                    return m33305e0(basePrefsAdapter, "tcp_keep_alive_idle_time_seconds", view.mo13964b(name));
                }
                return false;
            case 567478651:
                if (name.equals("ExcludedIPv6Routes")) {
                    return m33316p0(basePrefsAdapter, "excluded_ipv6_routes", view.mo13978p(name));
                }
                return false;
            case 629623186:
                if (name.equals("VpnRevocationRecoveryRescheduleDelay")) {
                    return m33310j0(basePrefsAdapter, "vpn_revocation_recovery_reschedule_delay", view.mo13963a(name));
                }
                return false;
            case 1162838826:
                if (name.equals("TcpKeepAliveProbes")) {
                    return m33293S(basePrefsAdapter, "tcp_keep_alive_probes", view.mo13969g(name));
                }
                return false;
            case 1351807813:
                if (name.equals("TcpKeepAliveTimeoutSeconds")) {
                    return m33305e0(basePrefsAdapter, "tcp_keep_alive_timeout_seconds", view.mo13964b(name));
                }
                return false;
            case 1527844847:
                if (name.equals("ProxyPort")) {
                    return m33305e0(basePrefsAdapter, "proxy_port", view.mo13964b(name));
                }
                return false;
            case 1823484631:
                if (!name.equals("PortRanges") || (listMo13975m = view.mo13975m(name, J.f36199e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33307g0(basePrefsAdapter, "port_ranges", new ListSerializer(listM28211i0));
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m33314n0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "DetectSamsungPayEnabled")) {
            return m33293S(basePrefsAdapter, "enable_samsung_pay_detection", view.mo13969g(name));
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: o0 */
    public final boolean m33315o0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        switch (name.hashCode()) {
            case -1975699855:
                if (name.equals("UserEmail")) {
                    return m33316p0(basePrefsAdapter, "user_email", view.mo13978p(name));
                }
                return false;
            case -1956897094:
                if (name.equals("PrivacyPolicy")) {
                    return m33293S(basePrefsAdapter, "privacy_policy", view.mo13969g(name));
                }
                return false;
            case -1928028795:
                if (name.equals("LanguageCode")) {
                    return m33316p0(basePrefsAdapter, "language_code", view.mo13978p(name));
                }
                return false;
            case -1343837015:
                if (name.equals("AutoUpdateEnabled")) {
                    return m33293S(basePrefsAdapter, "auto_update_enabled", view.mo13969g(name));
                }
                return false;
            case -1296960478:
                if (name.equals("TechnicalAndInteractionData")) {
                    return m33293S(basePrefsAdapter, "technical_and_interaction_data", view.mo13969g(name));
                }
                return false;
            case -640791597:
                if (name.equals("AutoStart")) {
                    return m33293S(basePrefsAdapter, "auto_start", view.mo13969g(name));
                }
                return false;
            case -428964007:
                if (!name.equals("AutoUpdatePeriod")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                AutoUpdatePeriod_N85_7efee084 autoUpdatePeriod_N85_7efee084M33278D = m33278D(strMo13978p);
                numValueOf = autoUpdatePeriod_N85_7efee084M33278D != null ? Integer.valueOf(autoUpdatePeriod_N85_7efee084M33278D.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "auto_update_period", numValueOf);
                }
                return false;
            case 41961434:
                if (!name.equals("UpdateChannel")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                UpdateChannel_N85_7efee084 updateChannel_N85_7efee084M33290P = m33290P(strMo13978p2);
                numValueOf = updateChannel_N85_7efee084M33290P != null ? Integer.valueOf(updateChannel_N85_7efee084M33290P.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "update_channel", numValueOf);
                }
                return false;
            case 80774569:
                if (!name.equals("Theme")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                Theme_N85_7efee084 theme_N85_7efee084M33289O = m33289O(strMo13978p3);
                numValueOf = theme_N85_7efee084M33289O != null ? Integer.valueOf(theme_N85_7efee084M33289O.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "theme", numValueOf);
                }
                return false;
            case 357817650:
                if (name.equals("AutomaticCrashReporting")) {
                    return m33293S(basePrefsAdapter, "automatic_crash_reporting", view.mo13969g(name));
                }
                return false;
            case 384196909:
                if (name.equals("UpdateNotificationShowsCount")) {
                    return m33305e0(basePrefsAdapter, "update_notification_shows_count", view.mo13964b(name));
                }
                return false;
            case 697002946:
                if (name.equals("OnboardingSecondShown")) {
                    return m33293S(basePrefsAdapter, "onboarding_second_shown", view.mo13969g(name));
                }
                return false;
            case 768772180:
                if (name.equals("WatchdogEnabled")) {
                    return m33293S(basePrefsAdapter, "watchdog_enabled", view.mo13969g(name));
                }
                return false;
            case 1024657998:
                if (name.equals("WatchdogPeriod")) {
                    return m33305e0(basePrefsAdapter, "watchdog_period", view.mo13964b(name));
                }
                return false;
            case 1088983260:
                if (name.equals("OnboardingFirstShown")) {
                    return m33293S(basePrefsAdapter, "onboarding_first_shown", view.mo13969g(name));
                }
                return false;
            case 1373599342:
                if (name.equals("UpdateOnlyViaWiFi")) {
                    return m33293S(basePrefsAdapter, "update_via_wi_fi", view.mo13969g(name));
                }
                return false;
            case 1963249589:
                if (name.equals("ProtectionHasBeenStartedOnce")) {
                    return m33293S(basePrefsAdapter, "protection_has_been_started_once", view.mo13969g(name));
                }
                return false;
            case 2060375744:
                if (!name.equals("LogLevel")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                LogLevel_N85_7efee084 logLevel_N85_7efee084M33286L = m33286L(strMo13978p4);
                numValueOf = logLevel_N85_7efee084M33286L != null ? Integer.valueOf(logLevel_N85_7efee084M33286L.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "log_level", numValueOf);
                }
                return false;
            case 2094288197:
                if (name.equals("HighContrastTheme")) {
                    return m33293S(basePrefsAdapter, "high_contrast_theme", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m33316p0(PreferencesAdapter preferencesAdapter, String str, String str2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9388j(storageKeyImpl, str2);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m33317q0(PreferencesAdapter preferencesAdapter, String str, Set<String> set) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9393o(storageKeyImpl, set);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: r0 */
    public final boolean m33318r0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        switch (name.hashCode()) {
            case -2010731887:
                if (!name.equals("SelectedSortedByOnAllSubdomainsStatisticsScreen")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N85_7efee084 groupedStatisticsSortedBy_N85_7efee084M33284J = m33284J(strMo13978p);
                numValueOf = groupedStatisticsSortedBy_N85_7efee084M33284J != null ? Integer.valueOf(groupedStatisticsSortedBy_N85_7efee084M33284J.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_sorted_by_on_all_subdomains_statistics_screen", numValueOf);
                }
                return false;
            case -1907252965:
                if (!name.equals("SelectedNetworkTypeForDnsOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N85_7efee084 networkTypeForUI_N85_7efee084M33287M = m33287M(strMo13978p2);
                numValueOf = networkTypeForUI_N85_7efee084M33287M != null ? Integer.valueOf(networkTypeForUI_N85_7efee084M33287M.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_network_type_for_dns_on_statistics_screen", numValueOf);
                }
                return false;
            case -1514427420:
                if (name.equals("IntegrationDialogWasShown")) {
                    return m33293S(basePrefsAdapter, "integration_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case -1154135671:
                if (!name.equals("SelectedNetworkTypeForDataUsageOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N85_7efee084 networkTypeForUI_N85_7efee084M33287M2 = m33287M(strMo13978p3);
                numValueOf = networkTypeForUI_N85_7efee084M33287M2 != null ? Integer.valueOf(networkTypeForUI_N85_7efee084M33287M2.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_network_type_for_data_usage_on_statistics_screen", numValueOf);
                }
                return false;
            case -405346138:
                if (name.equals("ForeverDismissedHttpsFilteringSnackbar")) {
                    return m33293S(basePrefsAdapter, "forever_dismissed_https_filtering_snackbar", view.mo13969g(name));
                }
                return false;
            case 302075354:
                if (!name.equals("SelectedStatisticsSortedByForApplications")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N85_7efee084 groupedStatisticsSortedBy_N85_7efee084M33284J2 = m33284J(strMo13978p4);
                numValueOf = groupedStatisticsSortedBy_N85_7efee084M33284J2 != null ? Integer.valueOf(groupedStatisticsSortedBy_N85_7efee084M33284J2.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_statistics_sorted_by_for_applications", numValueOf);
                }
                return false;
            case 384945284:
                if (!name.equals("SelectedStatisticsSortedByForCompanies")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                if (!(strMo13978p5 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N85_7efee084 groupedStatisticsSortedBy_N85_7efee084M33284J3 = m33284J(strMo13978p5);
                numValueOf = groupedStatisticsSortedBy_N85_7efee084M33284J3 != null ? Integer.valueOf(groupedStatisticsSortedBy_N85_7efee084M33284J3.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_statistics_sorted_by_for_companies", numValueOf);
                }
                return false;
            case 506030805:
                if (name.equals("ExitDialogShouldBeShown")) {
                    return m33293S(basePrefsAdapter, "exit_dialog_should_be_shown", view.mo13969g(name));
                }
                return false;
            case 1926977582:
                if (!name.equals("SelectedNetworkTypeForRequestsOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p6 = view.mo13978p(name);
                if (!(strMo13978p6 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N85_7efee084 networkTypeForUI_N85_7efee084M33287M3 = m33287M(strMo13978p6);
                numValueOf = networkTypeForUI_N85_7efee084M33287M3 != null ? Integer.valueOf(networkTypeForUI_N85_7efee084M33287M3.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_network_type_for_requests_on_statistics_screen", numValueOf);
                }
                return false;
            case 2131370891:
                if (!name.equals("SelectedSortedByOnAllDomainsStatisticsScreen")) {
                    return false;
                }
                String strMo13978p7 = view.mo13978p(name);
                if (!(strMo13978p7 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N85_7efee084 groupedStatisticsSortedBy_N85_7efee084M33284J4 = m33284J(strMo13978p7);
                numValueOf = groupedStatisticsSortedBy_N85_7efee084M33284J4 != null ? Integer.valueOf(groupedStatisticsSortedBy_N85_7efee084M33284J4.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_sorted_by_on_all_domains_statistics_screen", numValueOf);
                }
                return false;
            case 2141713389:
                if (!name.equals("SelectedStatisticsDatePeriod")) {
                    return false;
                }
                String strMo13978p8 = view.mo13978p(name);
                if (!(strMo13978p8 instanceof String)) {
                    return false;
                }
                DatePeriod_N85_7efee084 datePeriod_N85_7efee084M33280F = m33280F(strMo13978p8);
                numValueOf = datePeriod_N85_7efee084M33280F != null ? Integer.valueOf(datePeriod_N85_7efee084M33280F.getCode()) : null;
                if (numValueOf != null) {
                    return m33305e0(basePrefsAdapter, "selected_statistics_date_period", numValueOf);
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m33319s0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "UserscriptsEnabled")) {
            return m33293S(basePrefsAdapter, "userscripts_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "Userscripts")) {
            List listMo13975m = view.mo13975m(name, K.f36200e);
            List<UserscriptJsonDto_N85_7efee084> listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            m33320t0(storageFsAdapter, basePrefsAdapter, listM28211i0 == null ? Collections4.m28624m() : listM28211i0);
            if (listM28211i0 != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m33320t0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<UserscriptJsonDto_N85_7efee084> userscriptsJsonDto) {
        String name;
        String pathToSource;
        String pathToJsonMeta;
        Boolean enabled;
        ArrayList arrayList = new ArrayList();
        for (UserscriptJsonDto_N85_7efee084 userscriptJsonDto_N85_7efee084 : userscriptsJsonDto) {
            UserscriptMeta_N85_7efee084 meta = userscriptJsonDto_N85_7efee084.getMeta();
            if (meta != null && (name = meta.getName()) != null && (pathToSource = userscriptJsonDto_N85_7efee084.getPathToSource()) != null && (pathToJsonMeta = userscriptJsonDto_N85_7efee084.getPathToJsonMeta()) != null && (enabled = meta.getEnabled()) != null) {
                String url = meta.getUrl();
                Long lastTimeDownloaded = meta.getLastTimeDownloaded();
                long jLongValue = lastTimeDownloaded != null ? lastTimeDownloaded.longValue() : 0L;
                String str = "/" + name + ".source";
                String str2 = "/" + name + ".meta";
                if (m33297W(storageFsAdapter, pathToJsonMeta, "/files/userscripts/" + str2)) {
                    if (m33297W(storageFsAdapter, pathToSource, "/files/userscripts/" + str)) {
                        arrayList.add(new UserscriptInfo_N85_7efee084(name, url, enabled, str, str2, Long.valueOf(jLongValue)));
                    }
                }
            }
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33307g0(basePrefsAdapter, "userscript_infos", list != null ? new ListSerializer(list) : null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m33321u0(Manifest_V2 manifest, PreferencesAdapter prefsAdapter) {
        if (manifest == null) {
            f36182q.warn("Manifest has not been parsed but should be");
        } else if (manifest.getId() == null) {
            f36182q.warn("Manifest doesn't contain ID but should");
        } else {
            prefsAdapter.mo9398t(new StorageKeyImpl("point_id"), Integer.valueOf(getPoint().getId()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: v0 */
    public final boolean m33322v0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -1726071238:
                if (name.equals("VpnMtu")) {
                    return m33305e0(basePrefsAdapter, "mtu", view.mo13964b(name));
                }
                return false;
            case -932968223:
                if (name.equals("VpnAutoPauseVpn")) {
                    return m33293S(basePrefsAdapter, "vpn_auto_pause", view.mo13969g(name));
                }
                return false;
            case -723014803:
                if (name.equals("VpnWritePcap")) {
                    return m33293S(basePrefsAdapter, "write_pcap", view.mo13969g(name));
                }
                return false;
            case -134703504:
                if (name.equals("VpnIncludeGateway")) {
                    return m33293S(basePrefsAdapter, "include_gateway", view.mo13969g(name));
                }
                return false;
            case 307141508:
                if (name.equals("VpnForceIPv4DefaultRoute")) {
                    return m33293S(basePrefsAdapter, "force_ipv4_default_route", view.mo13969g(name));
                }
                return false;
            case 657308277:
                if (name.equals("VpnForceIPv4ComplexRoute")) {
                    return m33293S(basePrefsAdapter, "force_ipv4_complex_route", view.mo13969g(name));
                }
                return false;
            case 1029500569:
                if (name.equals("VpnIpv6Address")) {
                    return m33316p0(basePrefsAdapter, "ipv6_address", view.mo13978p(name));
                }
                return false;
            case 1838847195:
                if (name.equals("VpnIpv4Address")) {
                    return m33316p0(basePrefsAdapter, "ipv4_address", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final JsonSerializable2 m33323w0(List<String> list) {
        return new L(list);
    }
}
