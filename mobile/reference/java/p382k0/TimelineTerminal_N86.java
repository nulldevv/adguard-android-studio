package p382k0;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.timevariance.timeline_type.N86.DnsFilterJsonDto_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.DnsFilterMetaJsonDto_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.FilterGroup_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.FilterJsonDto_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.FilterMetaJsonDto_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.FilterSecureDnsType_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.FilterTag_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.Filter_N86_4509e61d;
import com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d;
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
import p052F1.C0529d;
import p072H1.AutoUpdatePeriod_N86_4509e61d;
import p072H1.BlockingMode_N86_9e3e0e87;
import p072H1.CachedPaid;
import p072H1.DatePeriod_N86_4509e61d;
import p072H1.DnsBootstrapUpstreamsType_N86_4509e61d;
import p072H1.DnsFallbackUpstreamsType_N86_4509e61d;
import p072H1.DnsFilterMeta_N86_4509e61d;
import p072H1.DnsServer_N86_4509e61d;
import p072H1.EnumC0744y;
import p072H1.FilterMeta_N86_4509e61d;
import p072H1.GlobalFirewallRule_N86_4509e61d;
import p072H1.GroupedStatisticsSortedBy_N86_4509e61d;
import p072H1.HttpsFilteringMode_N86_4509e61d;
import p072H1.LocalizationInfo_N86_4509e61d;
import p072H1.LogLevel_N86_4509e61d;
import p072H1.OutboundProxy_N86_4509e61d;
import p072H1.PersistedFirewallNotificationRule_N86_4509e61d;
import p072H1.PersistentCustomFirewallRuleBundle_N86_4509e61d;
import p072H1.PersistentFilteringPermissionsBundle_N86_4509e61d;
import p072H1.PersistentOutboundProxyPermissionBundle_N86_4509e61d;
import p072H1.PortRange_N86_4509e61d;
import p072H1.RoutingMode_N86_4509e61d;
import p072H1.SearchEngine_N86_7a5b5a0fa7;
import p072H1.UpdateChannel_N86_4509e61d;
import p072H1.UserscriptInfo_N86_4509e61d;
import p072H1.UserscriptJsonDto_N86_4509e61d;
import p072H1.UserscriptMeta_N86_4509e61d;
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
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Maps2;
import p334f7._Collections;
import p397l4.InterfaceC9494c;
import p407m3.Threading;
import p419n4.InterfaceC9676g;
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

/* JADX INFO: renamed from: k0.d, reason: use source file name */
/* JADX INFO: compiled from: TimelineTerminal_N86.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 £\u00012\u00020\u0001:\u0004¤\u0001¥\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u0001072\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010P\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bP\u0010QJ'\u0010R\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bR\u0010QJ'\u0010S\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bS\u0010QJ'\u0010T\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bT\u0010QJ'\u0010U\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bU\u0010QJ'\u0010V\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bV\u0010QJ'\u0010W\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bW\u0010QJ'\u0010X\u001a\u00020O2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bX\u0010YJ'\u0010Z\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bZ\u0010QJ'\u0010[\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\b[\u0010QJ'\u0010\\\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\b\\\u0010QJ/\u0010]\u001a\u00020O2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\b]\u0010^J/\u0010_\u001a\u00020O2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\b_\u0010^J/\u0010`\u001a\u00020O2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\b`\u0010^J'\u0010a\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\ba\u0010QJ-\u0010e\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010d\u001a\b\u0012\u0004\u0012\u00020c0bH\u0002¢\u0006\u0004\be\u0010fJ/\u0010g\u001a\u00020O2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bg\u0010^J'\u0010h\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bh\u0010QJ'\u0010i\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bi\u0010QJ'\u0010j\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bj\u0010QJ'\u0010k\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\u00182\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bk\u0010QJ-\u0010n\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010m\u001a\b\u0012\u0004\u0012\u00020l0bH\u0002¢\u0006\u0004\bn\u0010fJ-\u0010q\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010p\u001a\b\u0012\u0004\u0012\u00020o0bH\u0002¢\u0006\u0004\bq\u0010rJ'\u0010u\u001a\u00020O2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010s\u001a\u00020\u00182\u0006\u0010t\u001a\u00020\u0018H\u0002¢\u0006\u0004\bu\u0010vJ5\u0010{\u001a\u00020O2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010x\u001a\u00020w2\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010O0yH\u0002¢\u0006\u0004\b{\u0010|J&\u0010\u007f\u001a\u00020O*\u00020\u00162\u0006\u0010}\u001a\u00020\u00182\b\u0010~\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J)\u0010\u0082\u0001\u001a\u00020O*\u00020\u00162\u0006\u0010}\u001a\u00020\u00182\t\u0010~\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J)\u0010\u0085\u0001\u001a\u00020O*\u00020\u00162\u0006\u0010}\u001a\u00020\u00182\t\u0010~\u001a\u0005\u0018\u00010\u0084\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J(\u0010\u0087\u0001\u001a\u00020O*\u00020\u00162\u0006\u0010}\u001a\u00020\u00182\b\u0010~\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J0\u0010\u008b\u0001\u001a\u00020O*\u00020\u00162\u0007\u0010\u0089\u0001\u001a\u00020\u00182\u000f\u0010~\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u008a\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J)\u0010\u008e\u0001\u001a\u00020O*\u00020\u00162\u0006\u0010}\u001a\u00020\u00182\t\u0010~\u001a\u0005\u0018\u00010\u008d\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001d\u0010\u0090\u0001\u001a\u00030\u008d\u0001*\b\u0012\u0004\u0012\u00020\u00180bH\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R=\u0010\u009f\u0001\u001a(\u0012#\u0012!\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030\u009b\u00010y0yj\u0003`\u009c\u00010\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R=\u0010¢\u0001\u001a(\u0012#\u0012!\u0012\u0005\u0012\u00030\u0081\u0001\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030\u009b\u00010y0yj\u0003` \u00010\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u009e\u0001¨\u0006¦\u0001"}, m34209d2 = {"Lk0/d;", "Lk0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ll4/c;", "fsAdapter", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V", "Landroid/net/Uri;", "uri", "LL/j;", "c", "(Landroid/net/Uri;)LL/j;", "Ln4/g;", "adapterFactory", "storageFsAdapter", "Lo4/b;", "basePrefsAdapter", "", "json", "Le7/E;", "S", "(Ln4/g;Ll4/c;Lo4/b;Ljava/lang/String;)V", "LN/a;", "manifest", "x0", "(LN/a;Lo4/b;)V", TypedValues.Custom.S_STRING, "LH1/n;", "M", "(Ljava/lang/String;)LH1/n;", "LH1/y;", "Q", "(Ljava/lang/String;)LH1/y;", "LH1/a;", "E", "(Ljava/lang/String;)LH1/a;", "LH1/z;", "R", "(Ljava/lang/String;)LH1/z;", "LH1/l;", "L", "(Ljava/lang/String;)LH1/l;", "LH1/w;", "O", "(Ljava/lang/String;)LH1/w;", "LH1/e;", "I", "(Ljava/lang/String;)LH1/e;", "LH1/b;", "F", "(Ljava/lang/String;)LH1/b;", "LH1/c;", "G", "(Ljava/lang/String;)LH1/c;", "LH1/d;", "H", "(Ljava/lang/String;)LH1/d;", "Lcom/adguard/android/timevariance/timeline_type/N86/NetworkTypeForUI_N86_4509e61d;", "N", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/NetworkTypeForUI_N86_4509e61d;", "LH1/k;", "K", "(Ljava/lang/String;)LH1/k;", "Lcom/adguard/android/timevariance/timeline_type/N86/FilterSecureDnsType_N86_4509e61d;", "J", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterSecureDnsType_N86_4509e61d;", "LH1/x;", "P", "(Ljava/lang/String;)LH1/x;", Action.NAME_ATTRIBUTE, "Lc4/a;", "view", "", "r0", "(Lo4/b;Ljava/lang/String;Lc4/a;)Z", "j0", "T", "V", "e0", "f0", "h0", "k0", "(Ln4/g;Ljava/lang/String;Lc4/a;)Z", "m0", "p0", "q0", "v0", "(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z", "a0", "b0", "c0", "", "LH1/B;", "userscriptsJsonDto", "w0", "(Ll4/c;Lo4/b;Ljava/util/List;)V", "X", "u0", "y0", "o0", "Z", "Lcom/adguard/android/timevariance/timeline_type/N86/c;", "filterJsonDto", "d0", "Lcom/adguard/android/timevariance/timeline_type/N86/a;", "dnsFiltersJsonDto", "W", "(Lo4/b;Ll4/c;Ljava/util/List;)V", "relativePathInZip", "pathToWrite", "Y", "(Ll4/c;Ljava/lang/String;Ljava/lang/String;)Z", "Lk0/d$b;", "strategy", "", "map", "n0", "(Lo4/b;Lk0/d$b;Ljava/util/Map;)Z", Action.KEY_ATTRIBUTE, "value", "U", "(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z", "", "g0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z", "", "l0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z", "s0", "(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z", "prefName", "", "t0", "(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z", "LX3/b;", "i0", "(Lo4/b;Ljava/lang/String;LX3/b;)Z", "z0", "(Ljava/util/List;)LX3/b;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "j", "Ll4/c;", "k", "LX3/c;", "l", "Lm3/N;", "LX3/a;", "LH1/m;", "Lcom/adguard/android/management/impex/terminal/FiltersI18Dto_4509e61d;", "m", "LX3/a;", "filtersI18DtoAdapter", "Lcom/adguard/android/management/impex/terminal/FiltersTagI18Dto_4509e61d;", "n", "filtersTagI18DtoAdapter", "o", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimelineTerminal_N86 extends TimelineZipTerminal {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f36235p = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelineTerminal_N86.class));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo_N86_4509e61d>>> filtersI18DtoAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo_N86_4509e61d>>> filtersTagI18DtoAdapter;

    /* JADX INFO: renamed from: k0.d$A */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final A f36242e = new A();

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

    /* JADX INFO: renamed from: k0.d$B */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final B f36243e = new B();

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

    /* JADX INFO: renamed from: k0.d$C */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C f36244e = new C();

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

    /* JADX INFO: renamed from: k0.d$D */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final D f36245e = new D();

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

    /* JADX INFO: renamed from: k0.d$E */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final E f36246e = new E();

        public E() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$F */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX3/b;", "it", "", "a", "(LX3/b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements Function1<JsonSerializable2, String> {
        public F() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 it) {
            Intrinsics3.m34267g(it, "it");
            return TimelineTerminal_N86.this.jsonSerializer.mo13518c(it);
        }
    }

    /* JADX INFO: renamed from: k0.d$G */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/p;", "a", "(Lc4/a;)LH1/p;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements Function1<DeserializedJsonView, OutboundProxy_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final G f36248e = new G();

        public G() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OutboundProxy_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (OutboundProxy_N86_4509e61d) arrayView.mo13977o(OutboundProxy_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$H */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/t;", "a", "(Lc4/a;)LH1/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<DeserializedJsonView, PersistentOutboundProxyPermissionBundle_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final H f36249e = new H();

        public H() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentOutboundProxyPermissionBundle_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentOutboundProxyPermissionBundle_N86_4509e61d) arrayView.mo13977o(PersistentOutboundProxyPermissionBundle_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$I */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LH1/s;", "", "it", "Le7/E;", "a", "(LH1/s;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements Function2<PersistentFilteringPermissionsBundle_N86_4509e61d, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11900b f36250e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(InterfaceC11900b interfaceC11900b) {
            super(2);
            this.f36250e = interfaceC11900b;
        }

        /* JADX INFO: renamed from: a */
        public final void m33436a(PersistentFilteringPermissionsBundle_N86_4509e61d persistentFilteringPermissionsBundle_N86_4509e61d, Boolean bool) {
            Intrinsics3.m34267g(persistentFilteringPermissionsBundle_N86_4509e61d, "$this$null");
            InterfaceC11900b interfaceC11900b = this.f36250e;
            if (Intrinsics3.m34262b(interfaceC11900b, InterfaceC11900b.a.f36256a)) {
                persistentFilteringPermissionsBundle_N86_4509e61d.m4250d(bool);
            } else if (Intrinsics3.m34262b(interfaceC11900b, InterfaceC11900b.C11600b.f36257a)) {
                persistentFilteringPermissionsBundle_N86_4509e61d.m4251e(bool);
            } else if (Intrinsics3.m34262b(interfaceC11900b, InterfaceC11900b.c.f36258a)) {
                persistentFilteringPermissionsBundle_N86_4509e61d.m4252f(bool);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle_N86_4509e61d persistentFilteringPermissionsBundle_N86_4509e61d, Boolean bool) {
            m33436a(persistentFilteringPermissionsBundle_N86_4509e61d, bool);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.d$J */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LH1/s;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements Function1<String, List<? extends PersistentFilteringPermissionsBundle_N86_4509e61d>> {
        public J() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentFilteringPermissionsBundle_N86_4509e61d> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) TimelineTerminal_N86.this.jsonSerializer.mo13517b(it, new ListDeserializer(new PersistentFilteringPermissionsBundle_N86_4509e61d(null, null, null, null, 15, null)));
        }
    }

    /* JADX INFO: renamed from: k0.d$K */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/v;", "a", "(Lc4/a;)LH1/v;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements Function1<DeserializedJsonView, PortRange_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final K f36252e = new K();

        public K() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PortRange_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PortRange_N86_4509e61d) arrayView.mo13977o(PortRange_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$L */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final L f36253e = new L();

        public L() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$M */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LH1/B;", "a", "(Lc4/a;)LH1/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class M extends Lambda implements Function1<DeserializedJsonView, UserscriptJsonDto_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final M f36254e = new M();

        public M() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserscriptJsonDto_N86_4509e61d invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (UserscriptJsonDto_N86_4509e61d) it.mo13977o(UserscriptJsonDto_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$N */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"k0/d$N", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class N implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f36255e;

        public N(List<String> list) {
            this.f36255e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Iterator<T> it = this.f36255e.iterator();
            while (it.hasNext()) {
                view.mo13999g((String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: k0.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lk0/d$b;", "", "a", "b", "c", "Lk0/d$b$a;", "Lk0/d$b$b;", "Lk0/d$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC11900b {

        /* JADX INFO: renamed from: k0.d$b$a */
        /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/d$b$a;", "Lk0/d$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC11900b {

            /* JADX INFO: renamed from: a */
            public static final a f36256a = new a();
        }

        /* JADX INFO: renamed from: k0.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/d$b$b;", "Lk0/d$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11600b implements InterfaceC11900b {

            /* JADX INFO: renamed from: a */
            public static final C11600b f36257a = new C11600b();
        }

        /* JADX INFO: renamed from: k0.d$b$c */
        /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/d$b$c;", "Lk0/d$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements InterfaceC11900b {

            /* JADX INFO: renamed from: a */
            public static final c f36258a = new c();
        }
    }

    /* JADX INFO: renamed from: k0.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LH1/m;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11901c extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo_N86_4509e61d>>> {

        /* JADX INFO: renamed from: e */
        public static final C11901c f36259e = new C11901c();

        /* JADX INFO: renamed from: k0.d$c$a */
        /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LH1/m;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo_N86_4509e61d>> {

            /* JADX INFO: renamed from: e */
            public static final a f36260e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo_N86_4509e61d> invoke() {
                return LocalizationInfo_N86_4509e61d.INSTANCE;
            }
        }

        public C11901c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo_N86_4509e61d>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36260e);
        }
    }

    /* JADX INFO: renamed from: k0.d$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LH1/m;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11902d extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo_N86_4509e61d>>> {

        /* JADX INFO: renamed from: e */
        public static final C11902d f36261e = new C11902d();

        /* JADX INFO: renamed from: k0.d$d$a */
        /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LH1/m;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo_N86_4509e61d>> {

            /* JADX INFO: renamed from: e */
            public static final a f36262e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo_N86_4509e61d> invoke() {
                return LocalizationInfo_N86_4509e61d.INSTANCE;
            }
        }

        public C11902d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo_N86_4509e61d>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36262e);
        }
    }

    /* JADX INFO: renamed from: k0.d$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "Le7/E;", "a", "(Lc4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11903e extends Lambda implements Function1<DeserializedJsonView, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesAdapter f36264i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC9676g f36265j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC9494c f36266k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11903e(PreferencesAdapter preferencesAdapter, InterfaceC9676g interfaceC9676g, InterfaceC9494c interfaceC9494c) {
            super(1);
            this.f36264i = preferencesAdapter;
            this.f36265j = interfaceC9676g;
            this.f36266k = interfaceC9494c;
        }

        /* JADX INFO: renamed from: a */
        public final void m33445a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null) {
                return;
            }
            for (String str : listMo13971i) {
                if (!TimelineTerminal_N86.this.m33392r0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33380j0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33365T(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33367V(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33375e0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33376f0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33378h0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33425k0(this.f36265j, str, view) && !TimelineTerminal_N86.this.m33384m0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33388p0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33390q0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33400v0(this.f36266k, this.f36264i, str, view) && !TimelineTerminal_N86.this.m33371a0(this.f36266k, this.f36264i, str, view) && !TimelineTerminal_N86.this.m33368X(this.f36266k, this.f36264i, str, view) && !TimelineTerminal_N86.this.m33398u0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33406y0(this.f36264i, str, view) && !TimelineTerminal_N86.this.m33370Z(this.f36264i, str, view)) {
                    TimelineTerminal_N86.this.m33427o0(this.f36264i, str, view);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
            m33445a(deserializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.d$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11904f extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11904f f36267e = new C11904f();

        public C11904f() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11905g extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11905g f36268e = new C11905g();

        public C11905g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11906h extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11906h f36269e = new C11906h();

        public C11906h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11907i extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11907i f36270e = new C11907i();

        public C11907i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11908j extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11908j f36271e = new C11908j();

        public C11908j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11909k extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11909k f36272e = new C11909k();

        public C11909k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N86/a;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11910l extends Lambda implements Function1<DeserializedJsonView, DnsFilterJsonDto_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final C11910l f36273e = new C11910l();

        public C11910l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsFilterJsonDto_N86_4509e61d invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (DnsFilterJsonDto_N86_4509e61d) it.mo13977o(DnsFilterJsonDto_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11911m extends Lambda implements Function1<DeserializedJsonView, Integer> {

        /* JADX INFO: renamed from: e */
        public static final C11911m f36274e = new C11911m();

        public C11911m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            DnsServer_N86_4509e61d dnsServer_N86_4509e61d = (DnsServer_N86_4509e61d) it.mo13979q("value", DnsServer_N86_4509e61d.INSTANCE);
            if (dnsServer_N86_4509e61d != null) {
                return Integer.valueOf(dnsServer_N86_4509e61d.getId());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: k0.d$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/h;", "a", "(Lc4/a;)LH1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11912n extends Lambda implements Function1<DeserializedJsonView, DnsServer_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final C11912n f36275e = new C11912n();

        public C11912n() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsServer_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (DnsServer_N86_4509e61d) arrayView.mo13977o(DnsServer_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$o */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final o f36276e = new o();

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

    /* JADX INFO: renamed from: k0.d$p */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "nestedView", "Le7/E;", "a", "(Lc4/a;)Le7/E;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<DeserializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f36277e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Map<String, Boolean> map) {
            super(1);
            this.f36277e = map;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(DeserializedJsonView nestedView) {
            Intrinsics3.m34267g(nestedView, "nestedView");
            List<String> listMo13971i = nestedView.mo13971i();
            if (listMo13971i == null) {
                return null;
            }
            Map<String, Boolean> map = this.f36277e;
            for (String str : listMo13971i) {
                map.put(str, nestedView.mo13969g(str));
            }
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.d$q */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N86/c;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final q f36278e = new q();

        public q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N86_4509e61d invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N86_4509e61d) it.mo13977o(FilterJsonDto_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$r */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "Lcom/adguard/android/timevariance/timeline_type/N86/c;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N86/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final r f36279e = new r();

        public r() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N86_4509e61d invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N86_4509e61d) it.mo13977o(FilterJsonDto_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$s */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final s f36280e = new s();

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

    /* JADX INFO: renamed from: k0.d$t */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final t f36281e = new t();

        public t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.d$u */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/r;", "a", "(Lc4/a;)LH1/r;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<DeserializedJsonView, PersistentCustomFirewallRuleBundle_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final u f36282e = new u();

        public u() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentCustomFirewallRuleBundle_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentCustomFirewallRuleBundle_N86_4509e61d) arrayView.mo13977o(PersistentCustomFirewallRuleBundle_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$v */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LH1/q;", "a", "(Lc4/a;)LH1/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<DeserializedJsonView, PersistedFirewallNotificationRule_N86_4509e61d> {

        /* JADX INFO: renamed from: e */
        public static final v f36283e = new v();

        public v() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistedFirewallNotificationRule_N86_4509e61d invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistedFirewallNotificationRule_N86_4509e61d) arrayView.mo13977o(PersistedFirewallNotificationRule_N86_4509e61d.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.d$w */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final w f36284e = new w();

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

    /* JADX INFO: renamed from: k0.d$x */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final x f36285e = new x();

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

    /* JADX INFO: renamed from: k0.d$y */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final y f36286e = new y();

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

    /* JADX INFO: renamed from: k0.d$z */
    /* JADX INFO: compiled from: TimelineTerminal_N86.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final z f36287e = new z();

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
    public TimelineTerminal_N86(Context context, InterfaceC9494c fsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        super(86, new C0529d(), zipperFactory.mo37738a(fsAdapter));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.fsAdapter = fsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.filtersI18DtoAdapter = new ObjectValueMapDeserializers(C11901c.f36259e);
        this.filtersTagI18DtoAdapter = new ObjectValueMapDeserializers(C11902d.f36261e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final boolean m33365T(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "AutomationEnabled")) {
            return m33366U(basePrefsAdapter, "automation_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "AutomationPinCode")) {
            return m33394s0(basePrefsAdapter, "automation_pin_code", view.mo13978p(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    private final boolean m33366U(PreferencesAdapter preferencesAdapter, String str, Boolean bool) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9391m(storageKeyImpl, bool);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final boolean m33367V(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listM28211i0;
        if (!Intrinsics3.m34262b(name, "ShownNotificationUniqueIds")) {
            return false;
        }
        List listMo13975m = view.mo13975m(name, C11904f.f36267e);
        return m33396t0(basePrefsAdapter, "shown_app_conflict_notifications", (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) ? null : _Collections.m28202d1(listM28211i0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: X */
    public final boolean m33368X(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        List<String> listM28624m;
        List listM28211i0;
        List<String> listM28624m2;
        List listM28211i1;
        Map map;
        List<String> listM28624m3;
        List listM28211i2;
        List listMo13975m;
        List listM28211i3;
        List<String> listM28624m4;
        List listM28211i4;
        List<String> listM28624m5;
        List listM28211i5;
        List<String> listM28624m6;
        List listM28211i6;
        List listMo13975m2;
        List listM28211i7;
        List<DnsFilterJsonDto_N86_4509e61d> listM28194Z0;
        switch (name.hashCode()) {
            case -1950346284:
                if (!name.equals("FilterSecureDnsType")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                FilterSecureDnsType_N86_4509e61d filterSecureDnsType_N86_4509e61dM33414J = m33414J(strMo13978p);
                numValueOf = filterSecureDnsType_N86_4509e61dM33414J != null ? Integer.valueOf(filterSecureDnsType_N86_4509e61dM33414J.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("filter_secure_dns_type");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -1696832019:
                if (!name.equals("DnsBootstrapUpstreamsType")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                DnsBootstrapUpstreamsType_N86_4509e61d dnsBootstrapUpstreamsType_N86_4509e61dM33412H = m33412H(strMo13978p2);
                numValueOf = dnsBootstrapUpstreamsType_N86_4509e61dM33412H != null ? Integer.valueOf(dnsBootstrapUpstreamsType_N86_4509e61dM33412H.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl2 = new StorageKeyImpl("dns_bootstrap_upstreams_type");
                basePrefsAdapter.mo9398t(storageKeyImpl2, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl2);
            case -1411029174:
                if (!name.equals("BootstrapUpstreams")) {
                    return false;
                }
                List listMo13975m3 = view.mo13975m(name, C11906h.f36269e);
                if (listMo13975m3 == null || (listM28211i0 = _Collections.m28211i0(listMo13975m3)) == null || (listM28624m = _Collections.m28194Z0(listM28211i0)) == null) {
                    listM28624m = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "dns_bootstrap_upstreams", m33408z0(listM28624m));
            case -1204975513:
                if (name.equals("FilterSecureDnsEnabled")) {
                    return m33366U(basePrefsAdapter, "filter_secure_dns_enabled", view.mo13969g(name));
                }
                return false;
            case -1135967391:
                if (name.equals("BlockedResponseTtlSecs")) {
                    return m33382l0(basePrefsAdapter, "dns_blocked_response_ttl_secs", view.mo13963a(name));
                }
                return false;
            case -1102267548:
                if (name.equals("DetectSearchDomains")) {
                    return m33366U(basePrefsAdapter, "dns_detect_search_domains", view.mo13969g(name));
                }
                return false;
            case -966908437:
                if (name.equals("CustomBlockingIpv4")) {
                    return m33394s0(basePrefsAdapter, "dns_custom_blocking_ipv4", view.mo13978p(name));
                }
                return false;
            case -966908435:
                if (name.equals("CustomBlockingIpv6")) {
                    return m33394s0(basePrefsAdapter, "dns_custom_blocking_ipv6", view.mo13978p(name));
                }
                return false;
            case -900058323:
                if (!name.equals("OutboundProxyDnsUpstreams")) {
                    return false;
                }
                List listMo13975m4 = view.mo13975m(name, o.f36276e);
                if (listMo13975m4 == null || (listM28211i1 = _Collections.m28211i0(listMo13975m4)) == null || (listM28624m2 = _Collections.m28194Z0(listM28211i1)) == null) {
                    listM28624m2 = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "dns_outbound_proxy_upstreams", m33408z0(listM28624m2));
            case -697922671:
                if (name.equals("PreferredServersByUser") && (map = (Map) view.mo13979q(name, PrimitiveValueMapDeserializer.INSTANCE.m15537c())) != null) {
                    return m33379i0(basePrefsAdapter, "preferred_servers_by_user", new PrimitiveValueMapSerializer(map));
                }
                return false;
            case -578398954:
                if (!name.equals("FallbackUpstreams")) {
                    return false;
                }
                List listMo13975m5 = view.mo13975m(name, C11905g.f36268e);
                if (listMo13975m5 == null || (listM28211i2 = _Collections.m28211i0(listMo13975m5)) == null || (listM28624m3 = _Collections.m28194Z0(listM28211i2)) == null) {
                    listM28624m3 = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "dns_fallback_upstreams", m33408z0(listM28624m3));
            case -569887324:
                if (!name.equals("HostsRulesBlockingMode")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                BlockingMode_N86_9e3e0e87 blockingMode_N86_9e3e0e87M33410F = m33410F(strMo13978p3);
                numValueOf = blockingMode_N86_9e3e0e87M33410F != null ? Integer.valueOf(blockingMode_N86_9e3e0e87M33410F.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("dns_hosts_rules_blocking_type");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case -494443329:
                if (!name.equals("CustomServers") || (listMo13975m = view.mo13975m(name, C11912n.f36275e)) == null || (listM28211i3 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "dns_custom_servers", new ListSerializer(listM28211i3));
            case -399191859:
                if (name.equals("DnsTryHttp3ForDoH")) {
                    return m33366U(basePrefsAdapter, "try_http_3_for_doh", view.mo13969g(name));
                }
                return false;
            case -79086618:
                if (name.equals("DnsBlockEch")) {
                    return m33366U(basePrefsAdapter, "dns_block_ech", view.mo13969g(name));
                }
                return false;
            case 122916850:
                if (name.equals("RequestTimeout")) {
                    return m33382l0(basePrefsAdapter, "dns_request_timeout", view.mo13963a(name));
                }
                return false;
            case 204817305:
                if (name.equals("SelectedServerId")) {
                    return m33377g0(basePrefsAdapter, "selected_dns_server_id", view.mo13964b(name));
                }
                return false;
            case 417669018:
                if (name.equals("DnsCacheSize")) {
                    return m33382l0(basePrefsAdapter, "dns_cache_size", view.mo13963a(name));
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
                BlockingMode_N86_9e3e0e87 blockingMode_N86_9e3e0e87M33410F2 = m33410F(strMo13978p4);
                numValueOf = blockingMode_N86_9e3e0e87M33410F2 != null ? Integer.valueOf(blockingMode_N86_9e3e0e87M33410F2.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("dns_ad_blocking_rules_blocking_type");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case 541220049:
                if (name.equals("DnsEnableServfailOnUpstreamsFailure")) {
                    return m33366U(basePrefsAdapter, "enable_servfail_on_upstreams_failure", view.mo13969g(name));
                }
                return false;
            case 653609677:
                if (!name.equals("FallbackDomains")) {
                    return false;
                }
                List listMo13975m6 = view.mo13975m(name, C11907i.f36270e);
                if (listMo13975m6 == null || (listM28211i4 = _Collections.m28211i0(listMo13975m6)) == null || (listM28624m4 = _Collections.m28194Z0(listM28211i4)) == null) {
                    listM28624m4 = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "dns_fallback_domains", m33408z0(listM28624m4));
            case 680382554:
                if (name.equals("DnsUserFiltersEnabled")) {
                    return m33366U(basePrefsAdapter, "dns_user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 844904926:
                if (name.equals("SelectedServer")) {
                    return m33377g0(basePrefsAdapter, "selected_dns_server_id", (Integer) view.mo13973k(name, C11911m.f36274e));
                }
                return false;
            case 1045458521:
                if (name.equals("DnsIgnoreUnavailableProxy")) {
                    return m33366U(basePrefsAdapter, "dns_ignore_unavailable_outbound_proxy", view.mo13969g(name));
                }
                return false;
            case 1197948320:
                if (name.equals("DnsFilteringEnabled")) {
                    return m33366U(basePrefsAdapter, "dns_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case 1405309627:
                if (name.equals("DnsEnableFallbackForNonFallbackDomains")) {
                    return m33366U(basePrefsAdapter, "enable_fallback_for_non_fallback_domains", view.mo13969g(name));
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
                DnsFallbackUpstreamsType_N86_4509e61d dnsFallbackUpstreamsType_N86_4509e61dM33413I = m33413I(strMo13978p5);
                numValueOf = dnsFallbackUpstreamsType_N86_4509e61dM33413I != null ? Integer.valueOf(dnsFallbackUpstreamsType_N86_4509e61dM33413I.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl5 = new StorageKeyImpl("dns_fallback_upstreams_type");
                basePrefsAdapter.mo9398t(storageKeyImpl5, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl5);
            case 1531300551:
                if (!name.equals("DnsDisabledUserRules")) {
                    return false;
                }
                List listMo13975m7 = view.mo13975m(name, C11909k.f36272e);
                if (listMo13975m7 == null || (listM28211i5 = _Collections.m28211i0(listMo13975m7)) == null || (listM28624m5 = _Collections.m28194Z0(listM28211i5)) == null) {
                    listM28624m5 = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "disabled_dns_user_rules", m33408z0(listM28624m5));
            case 1811678380:
                if (name.equals("DnsModuleEnabled")) {
                    return m33366U(basePrefsAdapter, "dns_enabled", view.mo13969g(name));
                }
                return false;
            case 1861950196:
                if (!name.equals("DnsAllUserRules")) {
                    return false;
                }
                List listMo13975m8 = view.mo13975m(name, C11908j.f36271e);
                if (listMo13975m8 == null || (listM28211i6 = _Collections.m28211i0(listMo13975m8)) == null || (listM28624m6 = _Collections.m28194Z0(listM28211i6)) == null) {
                    listM28624m6 = Collections4.m28624m();
                }
                return m33379i0(basePrefsAdapter, "dns_user_rules", m33408z0(listM28624m6));
            case 1935286962:
                if (!name.equals("DnsFilters") || (listMo13975m2 = view.mo13975m(name, C11910l.f36273e)) == null || (listM28211i7 = _Collections.m28211i0(listMo13975m2)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i7)) == null) {
                    return false;
                }
                m33424W(basePrefsAdapter, storageFsAdapter, listM28194Z0);
                return true;
            case 2135564549:
                if (name.equals("DnsEnableUpstreamsValidation")) {
                    return m33366U(basePrefsAdapter, "enable_upstreams_validation", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: Y */
    private final boolean m33369Y(InterfaceC9494c storageFsAdapter, String relativePathInZip, String pathToWrite) {
        String strM33709k = m33709k(relativePathInZip);
        if (strM33709k != null) {
            return m33259d(pathToWrite, strM33709k, storageFsAdapter);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final boolean m33370Z(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (((Unit) view.mo13973k(name, new p(linkedHashMap))) == null) {
            return false;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1348367499) {
            if (name.equals("TrafficFilteringPermissionsList")) {
                return m33426n0(basePrefsAdapter, InterfaceC11900b.c.f36258a, linkedHashMap);
            }
            return false;
        }
        if (iHashCode == 459374691) {
            if (name.equals("HttpsFilteringPermissionsList")) {
                return m33426n0(basePrefsAdapter, InterfaceC11900b.C11600b.f36257a, linkedHashMap);
            }
            return false;
        }
        if (iHashCode == 1370105482 && name.equals("AdBlockingPermissionsList")) {
            return m33426n0(basePrefsAdapter, InterfaceC11900b.a.f36256a, linkedHashMap);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final boolean m33371a0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        boolean zM33372b0 = m33372b0(storageFsAdapter, basePrefsAdapter, name, view);
        return !zM33372b0 ? m33373c0(basePrefsAdapter, name, view) : zM33372b0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b0 */
    private final boolean m33372b0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        List<FilterJsonDto_N86_4509e61d> listM28194Z0;
        List listMo13975m2;
        List listM28211i1;
        List<FilterJsonDto_N86_4509e61d> listM28194Z1;
        switch (name.hashCode()) {
            case -1663608157:
                if (name.equals("SelfDestructingThirdPartyCookie")) {
                    return m33366U(basePrefsAdapter, "self_destructing_third_party_cookie", view.mo13969g(name));
                }
                return false;
            case -1612867189:
                if (name.equals("HideIpAddress")) {
                    return m33366U(basePrefsAdapter, "hide_ip_address", view.mo13969g(name));
                }
                return false;
            case -1393523620:
                if (name.equals("CustomReferer")) {
                    return m33394s0(basePrefsAdapter, "custom_referer", view.mo13978p(name));
                }
                return false;
            case -1379045936:
                if (!name.equals("AnnoyancesAndSocialFilters")) {
                    return false;
                }
                if (basePrefsAdapter.mo9392n(new StorageKeyImpl("filters_list"), null) != null && basePrefsAdapter.mo9392n(new StorageKeyImpl("filters_list_meta"), null) != null) {
                    view = null;
                }
                if (view == null || (listMo13975m = view.mo13975m(name, r.f36279e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i0)) == null) {
                    return false;
                }
                m33374d0(storageFsAdapter, basePrefsAdapter, listM28194Z0);
                return true;
            case -1265279657:
                if (name.equals("FirstPartyCookieValue")) {
                    return m33377g0(basePrefsAdapter, "first_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case -1043668225:
                if (name.equals("LanguageSpecificAdBlockingEnabled")) {
                    return m33366U(basePrefsAdapter, "language_specific_ad_blocking", view.mo13969g(name));
                }
                return false;
            case -882182084:
                if (name.equals("CustomIpAddress")) {
                    return m33394s0(basePrefsAdapter, "custom_ip_address", view.mo13978p(name));
                }
                return false;
            case -81652294:
                if (name.equals("SelfDestructingFirstPartyCookie")) {
                    return m33366U(basePrefsAdapter, "self_destructing_first_party_cookie", view.mo13969g(name));
                }
                return false;
            case 480831379:
                if (name.equals("AnnoyancesBlockingEnabled")) {
                    return m33366U(basePrefsAdapter, "annoyances_enabled", view.mo13969g(name));
                }
                return false;
            case 810105819:
                if (!name.equals("Filters") || (listMo13975m2 = view.mo13975m(name, q.f36278e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28194Z1 = _Collections.m28194Z0(listM28211i1)) == null) {
                    return false;
                }
                m33374d0(storageFsAdapter, basePrefsAdapter, listM28194Z1);
                return true;
            case 839785282:
                if (name.equals("BlockLocation")) {
                    return m33366U(basePrefsAdapter, "block_location", view.mo13969g(name));
                }
                return false;
            case 1359497912:
                if (name.equals("HideUserAgent")) {
                    return m33366U(basePrefsAdapter, "hide_user_agent", view.mo13969g(name));
                }
                return false;
            case 1656767113:
                if (name.equals("AdBlockingEnabled")) {
                    return m33366U(basePrefsAdapter, "ad_blocking_enabled", view.mo13969g(name));
                }
                return false;
            case 1679868922:
                if (name.equals("BrowsingSecurityEnabled")) {
                    return m33366U(basePrefsAdapter, "browsing_security_enabled", view.mo13969g(name));
                }
                return false;
            case 1854662715:
                if (name.equals("StealthModeEnabled")) {
                    return m33366U(basePrefsAdapter, "stealth_mode_enabled", view.mo13969g(name));
                }
                return false;
            case 1882309362:
                if (name.equals("HideRefererFromThirdParties")) {
                    return m33366U(basePrefsAdapter, "hide_referer_from_third_parties", view.mo13969g(name));
                }
                return false;
            case 1931723278:
                if (name.equals("ThirdPartyCookieValue")) {
                    return m33377g0(basePrefsAdapter, "third_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case 2090183017:
                if (name.equals("CustomUserAgent")) {
                    return m33394s0(basePrefsAdapter, "custom_user_agent", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c0 */
    private final boolean m33373c0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List<String> listM28624m;
        List listM28211i0;
        List<String> listM28624m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1935559206:
                if (name.equals("AllowListEnabled")) {
                    return m33366U(basePrefsAdapter, "allow_list_enabled", view.mo13969g(name));
                }
                return false;
            case -1781848486:
                if (name.equals("WriteHar")) {
                    return m33366U(basePrefsAdapter, "write_har", view.mo13969g(name));
                }
                return false;
            case -1642086086:
                if (name.equals("BlockWebRtc")) {
                    return m33366U(basePrefsAdapter, "block_web_rtc", view.mo13969g(name));
                }
                return false;
            case -1567362140:
                if (name.equals("ProtectFromDpi")) {
                    return m33366U(basePrefsAdapter, "protect_from_dpi", view.mo13969g(name));
                }
                return false;
            case -1545023773:
                if (name.equals("HttpSplitFragmentSize")) {
                    return m33377g0(basePrefsAdapter, "http_split_fragment_size", view.mo13964b(name));
                }
                return false;
            case -1375750985:
                if (name.equals("IncreaseFirstPacketSize")) {
                    return m33366U(basePrefsAdapter, "increase_first_packet_size", view.mo13969g(name));
                }
                return false;
            case -1008458900:
                if (name.equals("DisabledAllowListRules")) {
                    return m33394s0(basePrefsAdapter, "disabled_allow_list_rules", view.mo13978p(name));
                }
                return false;
            case -931911010:
                if (name.equals("ClientHelloSplitFragmentEnabled")) {
                    return m33366U(basePrefsAdapter, "client_hello_split_fragment_enabled", view.mo13969g(name));
                }
                return false;
            case -808246413:
                if (name.equals("BlockPushApi")) {
                    return m33366U(basePrefsAdapter, "block_push_api", view.mo13969g(name));
                }
                return false;
            case -602295978:
                if (name.equals("RemoveXClientDataHeader")) {
                    return m33366U(basePrefsAdapter, "remove_x_client_data_header", view.mo13969g(name));
                }
                return false;
            case -455568495:
                if (name.equals("UserFiltersEnabled")) {
                    return m33366U(basePrefsAdapter, "user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 265752977:
                if (name.equals("AllAllowListRules")) {
                    return m33394s0(basePrefsAdapter, "all_allow_list_rules", view.mo13978p(name));
                }
                return false;
            case 613826002:
                if (name.equals("DisableCacheForThirdPartyRequests")) {
                    return m33366U(basePrefsAdapter, "disable_cache_for_third_party_requests", view.mo13969g(name));
                }
                return false;
            case 663372976:
                if (name.equals("DisabledUserRules")) {
                    List listMo13975m = view.mo13975m(name, t.f36281e);
                    if (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28624m = _Collections.m28194Z0(listM28211i0)) == null) {
                        listM28624m = Collections4.m28624m();
                    }
                    return m33379i0(basePrefsAdapter, "disabled_user_filter_rules", m33408z0(listM28624m));
                }
                return false;
            case 1151390368:
                if (name.equals("SendDoNotTrackSignals")) {
                    return m33366U(basePrefsAdapter, "send_do_not_track_signals", view.mo13969g(name));
                }
                return false;
            case 1398631983:
                if (name.equals("SplitDelayMs")) {
                    return m33377g0(basePrefsAdapter, "split_delay_ms", view.mo13964b(name));
                }
                return false;
            case 1535316654:
                if (name.equals("DisableThirdPartyRequestsAuthorization")) {
                    return m33366U(basePrefsAdapter, "disable_third_party_requests_authorization", view.mo13969g(name));
                }
                return false;
            case 1586123627:
                if (name.equals("AllUserRules")) {
                    List listMo13975m2 = view.mo13975m(name, s.f36280e);
                    if (listMo13975m2 == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28624m2 = _Collections.m28194Z0(listM28211i1)) == null) {
                        listM28624m2 = Collections4.m28624m();
                    }
                    return m33379i0(basePrefsAdapter, "all_user_filter_rules", m33408z0(listM28624m2));
                }
                return false;
            case 1618153790:
                if (name.equals("HideSearchQuery")) {
                    return m33366U(basePrefsAdapter, "hide_search_query", view.mo13969g(name));
                }
                return false;
            case 1820748095:
                if (name.equals("HttpSpaceJuggling")) {
                    return m33366U(basePrefsAdapter, "http_space_juggling", view.mo13969g(name));
                }
                return false;
            case 1941215519:
                if (name.equals("HttpSplitFragmentEnabled")) {
                    return m33366U(basePrefsAdapter, "http_split_fragment_enabled", view.mo13969g(name));
                }
                return false;
            case 2099496388:
                if (name.equals("ClientHelloSplitFragmentSize")) {
                    return m33377g0(basePrefsAdapter, "client_hello_split_fragment_size", view.mo13964b(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX INFO: renamed from: d0 */
    private final void m33374d0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<FilterJsonDto_N86_4509e61d> filterJsonDto) {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = filterJsonDto.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FilterJsonDto_N86_4509e61d filterJsonDto_N86_4509e61d = (FilterJsonDto_N86_4509e61d) it2.next();
            FilterMetaJsonDto_N86_4509e61d meta = filterJsonDto_N86_4509e61d.getMeta();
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
                        FilterGroup_N86_4509e61d group = meta.getGroup();
                        if (group == null) {
                            it = it2;
                        } else {
                            String subscriptionUrl = meta.getSubscriptionUrl();
                            String homepage = meta.getHomepage();
                            List<FilterTag_N86_4509e61d> listM17165j = meta.m17165j();
                            Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                            Boolean enabled = meta.getEnabled();
                            if (enabled != null) {
                                it = it2;
                                Boolean trusted = meta.getTrusted();
                                if (trusted != null) {
                                    arrayList.add(new Filter_N86_4509e61d(iIntValue, displayOrder, name, description, version, group, subscriptionUrl, homepage, listM17165j, lastTimeDownloaded));
                                    arrayList2.add(new FilterMeta_N86_4509e61d(num, enabled, trusted));
                                    String relativePathToFilteringRules = filterJsonDto_N86_4509e61d.getRelativePathToFilteringRules();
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
            m33369Y(storageFsAdapter, (String) entry.getValue(), "/files/filters/filter_" + iIntValue2 + ".txt");
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33379i0(basePrefsAdapter, "filters_list", list != null ? new ListSerializer(list) : null);
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33379i0(basePrefsAdapter, "filters_list_meta", list2 != null ? new ListSerializer(list2) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e0 */
    public final boolean m33375e0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        GlobalFirewallRule_N86_4509e61d globalFirewallRule_N86_4509e61d;
        List listMo13975m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1632715263:
                if (name.equals("FirewallEnabled")) {
                    return m33366U(basePrefsAdapter, "firewall_enabled", view.mo13969g(name));
                }
                return false;
            case -533922183:
                if (name.equals("FirewallNotificationsEnabled")) {
                    return m33366U(basePrefsAdapter, "firewall_notifications_enabled", view.mo13969g(name));
                }
                return false;
            case -140632378:
                if (!name.equals("FirewallCustomRules") || (listMo13975m = view.mo13975m(name, u.f36282e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "firewall_custom_rules", new ListSerializer(listM28211i0));
            case 1721879490:
                if (name.equals("FirewallGlobalRuleEnabled")) {
                    return m33366U(basePrefsAdapter, "firewall_global_rule_enabled", view.mo13969g(name));
                }
                return false;
            case 1826773631:
                if (name.equals("FirewallGlobalRule") && (globalFirewallRule_N86_4509e61d = (GlobalFirewallRule_N86_4509e61d) view.mo13979q(name, GlobalFirewallRule_N86_4509e61d.INSTANCE)) != null) {
                    return m33379i0(basePrefsAdapter, "firewall_global_rule", globalFirewallRule_N86_4509e61d);
                }
                return false;
            case 1845294900:
                if (name.equals("FirewallCustomRuleEnabled")) {
                    return m33366U(basePrefsAdapter, "firewall_custom_rules_enabled", view.mo13969g(name));
                }
                return false;
            case 2078698892:
                if (!name.equals("FirewallNotificationRules") || (listMo13975m2 = view.mo13975m(name, v.f36283e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "firewall_notification_rules", new ListSerializer(listM28211i1));
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f0 */
    public final boolean m33376f0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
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
                HttpsFilteringMode_N86_4509e61d httpsFilteringMode_N86_4509e61dM33416L = m33416L(strMo13978p);
                Integer numValueOf = httpsFilteringMode_N86_4509e61dM33416L != null ? Integer.valueOf(httpsFilteringMode_N86_4509e61dM33416L.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("https_filtering_mode");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -2065320196:
                if (!name.equals("HttpsAllowList") || (listMo13975m = view.mo13975m(name, B.f36243e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "https_allow_list", m33408z0(listM28211i0));
            case -1891643749:
                if (!name.equals("DisabledHttpsBlocklistRules") || (listMo13975m2 = view.mo13975m(name, y.f36286e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "disabled_https_block_list_rules", m33408z0(listM28211i1));
            case -1840795798:
                if (name.equals("RedirectDnsOverHttps")) {
                    return m33366U(basePrefsAdapter, "redirect_dns_over_https", view.mo13969g(name));
                }
                return false;
            case -1620724894:
                if (!name.equals("ExcludedSubdomainsHttpsAllowlistRules") || (listMo13975m3 = view.mo13975m(name, z.f36287e)) == null || (listM28211i2 = _Collections.m28211i0(listMo13975m3)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "excluded_subdomains_https_allow_list_rules", m33408z0(listM28211i2));
            case -1564895680:
                if (!name.equals("HttpsBlockList") || (listMo13975m4 = view.mo13975m(name, C.f36244e)) == null || (listM28211i3 = _Collections.m28211i0(listMo13975m4)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "https_block_list", m33408z0(listM28211i3));
            case -1437312914:
                if (!name.equals("DisabledHttpsAllowlistCustomRules") || (listMo13975m5 = view.mo13975m(name, x.f36285e)) == null || (listM28211i4 = _Collections.m28211i0(listMo13975m5)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "disabled_https_allow_list_custom_rules", m33408z0(listM28211i4));
            case -1235221214:
                if (name.equals("Http3FilteringEnabled")) {
                    return m33366U(basePrefsAdapter, "http_3_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -1232157973:
                if (!name.equals("DeletedHttpsAllowlistDefaultRules") || (listMo13975m6 = view.mo13975m(name, D.f36245e)) == null || (listM28211i5 = _Collections.m28211i0(listMo13975m6)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "deleted_https_allow_list_default_rules", m33408z0(listM28211i5));
            case -770747638:
                if (name.equals("OcspCheckEnabled")) {
                    return m33366U(basePrefsAdapter, "enable_ocsp", view.mo13969g(name));
                }
                return false;
            case -522746526:
                if (name.equals("HttpsFilteringEnabled")) {
                    return m33366U(basePrefsAdapter, "https_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -57110646:
                if (!name.equals("HttpsAllowlistCustomRules") || (listMo13975m7 = view.mo13975m(name, w.f36284e)) == null || (listM28211i6 = _Collections.m28211i0(listMo13975m7)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "https_allow_list_custom_rules", m33408z0(listM28211i6));
            case 307888925:
                if (name.equals("HttpsFilterWithEvCertificate")) {
                    return m33366U(basePrefsAdapter, "filter_with_ev_certificate", view.mo13969g(name));
                }
                return false;
            case 328948993:
                if (name.equals("HttpsBlocklistEnabled")) {
                    return m33366U(basePrefsAdapter, "https_block_list_enabled", view.mo13969g(name));
                }
                return false;
            case 707706526:
                if (!name.equals("ExcludedSubdomainsHttpsBlocklistRules") || (listMo13975m8 = view.mo13975m(name, A.f36242e)) == null || (listM28211i7 = _Collections.m28211i0(listMo13975m8)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "excluded_subdomains_https_block_list_rules", m33408z0(listM28211i7));
            case 1372288743:
                if (name.equals("EnableEch")) {
                    return m33366U(basePrefsAdapter, "enable_ech", view.mo13969g(name));
                }
                return false;
            case 1665844174:
                if (!name.equals("DisabledHttpsAllowlistDefaultRules") || (listMo13975m9 = view.mo13975m(name, E.f36246e)) == null || (listM28211i8 = _Collections.m28211i0(listMo13975m9)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "disabled_https_allow_list_default_rules", m33408z0(listM28211i8));
            case 2052184229:
                if (name.equals("HttpsAllowListEnabled")) {
                    return m33366U(basePrefsAdapter, "https_allow_list_enabled", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: g0 */
    private final boolean m33377g0(PreferencesAdapter preferencesAdapter, String str, Integer num) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9398t(storageKeyImpl, num);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final boolean m33378h0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "IntegrationEnabled")) {
            return m33366U(basePrefsAdapter, "integration_enabled", view.mo13969g(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: i0 */
    private final boolean m33379i0(PreferencesAdapter preferencesAdapter, String str, JsonSerializable2 jsonSerializable2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9387i(storageKeyImpl, jsonSerializable2, new F());
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final boolean m33380j0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (!Intrinsics3.m34262b(name, "LicenseKey")) {
            return false;
        }
        String strMo13978p = view.mo13978p(name);
        if (strMo13978p != null) {
            m33379i0(basePrefsAdapter, "plus_cached_state", new CachedPaid(strMo13978p));
        }
        return true;
    }

    /* JADX INFO: renamed from: l0 */
    private final boolean m33382l0(PreferencesAdapter preferencesAdapter, String str, Long l10) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9380b(storageKeyImpl, l10);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m0 */
    public final boolean m33384m0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        List listMo13975m2;
        List listM28211i1;
        switch (name.hashCode()) {
            case -1870776082:
                if (name.equals("SelectedProxyId")) {
                    return m33377g0(basePrefsAdapter, "selected_proxy_id", view.mo13964b(name));
                }
                return false;
            case -1813543654:
                if (!name.equals("OutboundProxiesList") || (listMo13975m = view.mo13975m(name, G.f36248e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "proxies", new ListSerializer(listM28211i0));
            case -1024398301:
                if (name.equals("OutboundProxyEnabled")) {
                    return m33366U(basePrefsAdapter, "outbound_proxy_enabled", view.mo13969g(name));
                }
                return false;
            case -531851740:
                if (!name.equals("OutboundProxyPermissionsList") || (listMo13975m2 = view.mo13975m(name, H.f36249e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "outbound_proxy_permissions_list", new ListSerializer(listM28211i1));
            case -485306993:
                if (name.equals("OutboundProxyAllowToFilterDnsRequests")) {
                    return m33366U(basePrefsAdapter, "outbound_proxy_allow_to_filter_dns_requests", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: p0 */
    public final boolean m33388p0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        switch (name.hashCode()) {
            case -2012585053:
                if (name.equals("ExcludedPackagesAndUids")) {
                    return m33394s0(basePrefsAdapter, "excluded_packages_and_uids", view.mo13978p(name));
                }
                return false;
            case -1909420932:
                if (name.equals("VpnRevocationRecoveryDelay")) {
                    return m33382l0(basePrefsAdapter, "vpn_revocation_recovery_delay", view.mo13963a(name));
                }
                return false;
            case -1672698893:
                if (name.equals("QuicBypassPackages")) {
                    return m33394s0(basePrefsAdapter, "quic_bypass_packages", view.mo13978p(name));
                }
                return false;
            case -1655354125:
                if (name.equals("ReconfigureAutoProxyOnNetworkChange")) {
                    return m33366U(basePrefsAdapter, "reconfigure_auto_proxy", view.mo13969g(name));
                }
                return false;
            case -1478161482:
                if (name.equals("ScriptletsDebuggingEnabled")) {
                    return m33366U(basePrefsAdapter, "scriptlets_debugging_enabled", view.mo13969g(name));
                }
                return false;
            case -1207528711:
                if (name.equals("ExcludedIPv4Routes")) {
                    return m33394s0(basePrefsAdapter, "excluded_ipv4_routes", view.mo13978p(name));
                }
                return false;
            case -831741496:
                if (name.equals("RemovedHtmlLogEnabled")) {
                    return m33366U(basePrefsAdapter, "removed_html_log_enabled", view.mo13969g(name));
                }
                return false;
            case -459334018:
                if (name.equals("IPv6FilteringEnabled")) {
                    return m33366U(basePrefsAdapter, "ipv6_filtering_enabled", view.mo13969g(name));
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
                RoutingMode_N86_4509e61d routingMode_N86_4509e61dM33419O = m33419O(strMo13978p);
                Integer numValueOf = routingMode_N86_4509e61dM33419O != null ? Integer.valueOf(routingMode_N86_4509e61dM33419O.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("routing_mode");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -260249097:
                if (name.equals("TcpKeepAliveIdleTimeSeconds")) {
                    return m33377g0(basePrefsAdapter, "tcp_keep_alive_idle_time_seconds", view.mo13964b(name));
                }
                return false;
            case 567478651:
                if (name.equals("ExcludedIPv6Routes")) {
                    return m33394s0(basePrefsAdapter, "excluded_ipv6_routes", view.mo13978p(name));
                }
                return false;
            case 629623186:
                if (name.equals("VpnRevocationRecoveryRescheduleDelay")) {
                    return m33382l0(basePrefsAdapter, "vpn_revocation_recovery_reschedule_delay", view.mo13963a(name));
                }
                return false;
            case 1162838826:
                if (name.equals("TcpKeepAliveProbes")) {
                    return m33366U(basePrefsAdapter, "tcp_keep_alive_probes", view.mo13969g(name));
                }
                return false;
            case 1351807813:
                if (name.equals("TcpKeepAliveTimeoutSeconds")) {
                    return m33377g0(basePrefsAdapter, "tcp_keep_alive_timeout_seconds", view.mo13964b(name));
                }
                return false;
            case 1527844847:
                if (name.equals("ProxyPort")) {
                    return m33377g0(basePrefsAdapter, "proxy_port", view.mo13964b(name));
                }
                return false;
            case 1823484631:
                if (!name.equals("PortRanges") || (listMo13975m = view.mo13975m(name, K.f36252e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33379i0(basePrefsAdapter, "port_ranges", new ListSerializer(listM28211i0));
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final boolean m33390q0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "DetectSamsungPayEnabled")) {
            return m33366U(basePrefsAdapter, "enable_samsung_pay_detection", view.mo13969g(name));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: r0 */
    public final boolean m33392r0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        switch (name.hashCode()) {
            case -1975699855:
                if (name.equals("UserEmail")) {
                    return m33394s0(basePrefsAdapter, "user_email", view.mo13978p(name));
                }
                return false;
            case -1956897094:
                if (name.equals("PrivacyPolicy")) {
                    return m33366U(basePrefsAdapter, "privacy_policy", view.mo13969g(name));
                }
                return false;
            case -1928028795:
                if (name.equals("LanguageCode")) {
                    return m33394s0(basePrefsAdapter, "language_code", view.mo13978p(name));
                }
                return false;
            case -1343837015:
                if (name.equals("AutoUpdateEnabled")) {
                    return m33366U(basePrefsAdapter, "auto_update_enabled", view.mo13969g(name));
                }
                return false;
            case -1296960478:
                if (name.equals("TechnicalAndInteractionData")) {
                    return m33366U(basePrefsAdapter, "technical_and_interaction_data", view.mo13969g(name));
                }
                return false;
            case -640791597:
                if (name.equals("AutoStart")) {
                    return m33366U(basePrefsAdapter, "auto_start", view.mo13969g(name));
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
                AutoUpdatePeriod_N86_4509e61d autoUpdatePeriod_N86_4509e61dM33409E = m33409E(strMo13978p);
                numValueOf = autoUpdatePeriod_N86_4509e61dM33409E != null ? Integer.valueOf(autoUpdatePeriod_N86_4509e61dM33409E.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("auto_update_period");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case 41961434:
                if (!name.equals("UpdateChannel")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                UpdateChannel_N86_4509e61d updateChannel_N86_4509e61dM33422R = m33422R(strMo13978p2);
                numValueOf = updateChannel_N86_4509e61dM33422R != null ? Integer.valueOf(updateChannel_N86_4509e61dM33422R.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl2 = new StorageKeyImpl("update_channel");
                basePrefsAdapter.mo9398t(storageKeyImpl2, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl2);
            case 80774569:
                if (!name.equals("Theme")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                EnumC0744y enumC0744yM33421Q = m33421Q(strMo13978p3);
                numValueOf = enumC0744yM33421Q != null ? Integer.valueOf(enumC0744yM33421Q.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("theme");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case 357817650:
                if (name.equals("AutomaticCrashReporting")) {
                    return m33366U(basePrefsAdapter, "automatic_crash_reporting", view.mo13969g(name));
                }
                return false;
            case 384196909:
                if (name.equals("UpdateNotificationShowsCount")) {
                    return m33377g0(basePrefsAdapter, "update_notification_shows_count", view.mo13964b(name));
                }
                return false;
            case 697002946:
                if (name.equals("OnboardingSecondShown")) {
                    return m33366U(basePrefsAdapter, "onboarding_second_shown", view.mo13969g(name));
                }
                return false;
            case 768772180:
                if (name.equals("WatchdogEnabled")) {
                    return m33366U(basePrefsAdapter, "watchdog_enabled", view.mo13969g(name));
                }
                return false;
            case 1024657998:
                if (name.equals("WatchdogPeriod")) {
                    return m33377g0(basePrefsAdapter, "watchdog_period", view.mo13964b(name));
                }
                return false;
            case 1088983260:
                if (name.equals("OnboardingFirstShown")) {
                    return m33366U(basePrefsAdapter, "onboarding_first_shown", view.mo13969g(name));
                }
                return false;
            case 1373599342:
                if (name.equals("UpdateOnlyViaWiFi")) {
                    return m33366U(basePrefsAdapter, "update_via_wi_fi", view.mo13969g(name));
                }
                return false;
            case 1963249589:
                if (name.equals("ProtectionHasBeenStartedOnce")) {
                    return m33366U(basePrefsAdapter, "protection_has_been_started_once", view.mo13969g(name));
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
                LogLevel_N86_4509e61d logLevel_N86_4509e61dM33417M = m33417M(strMo13978p4);
                numValueOf = logLevel_N86_4509e61dM33417M != null ? Integer.valueOf(logLevel_N86_4509e61dM33417M.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("log_level");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case 2094288197:
                if (name.equals("HighContrastTheme")) {
                    return m33366U(basePrefsAdapter, "high_contrast_theme", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: s0 */
    private final boolean m33394s0(PreferencesAdapter preferencesAdapter, String str, String str2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9388j(storageKeyImpl, str2);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: t0 */
    private final boolean m33396t0(PreferencesAdapter preferencesAdapter, String str, Set<String> set) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9393o(storageKeyImpl, set);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u0 */
    public final boolean m33398u0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        List<String> listM28624m;
        switch (name.hashCode()) {
            case -2010731887:
                if (!name.equals("SelectedSortedByOnAllSubdomainsStatisticsScreen")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N86_4509e61d groupedStatisticsSortedBy_N86_4509e61dM33415K = m33415K(strMo13978p);
                numValueOf = groupedStatisticsSortedBy_N86_4509e61dM33415K != null ? Integer.valueOf(groupedStatisticsSortedBy_N86_4509e61dM33415K.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("selected_sorted_by_on_all_subdomains_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -1907252965:
                if (!name.equals("SelectedNetworkTypeForDnsOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                if (!(strMo13978p2 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N86_4509e61d networkTypeForUI_N86_4509e61dM33418N = m33418N(strMo13978p2);
                numValueOf = networkTypeForUI_N86_4509e61dM33418N != null ? Integer.valueOf(networkTypeForUI_N86_4509e61dM33418N.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl2 = new StorageKeyImpl("selected_network_type_for_dns_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl2, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl2);
            case -1514427420:
                if (name.equals("IntegrationDialogWasShown")) {
                    return m33366U(basePrefsAdapter, "integration_dialog_was_shown", view.mo13969g(name));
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
                NetworkTypeForUI_N86_4509e61d networkTypeForUI_N86_4509e61dM33418N2 = m33418N(strMo13978p3);
                numValueOf = networkTypeForUI_N86_4509e61dM33418N2 != null ? Integer.valueOf(networkTypeForUI_N86_4509e61dM33418N2.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("selected_network_type_for_data_usage_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case -1070977254:
                if (!name.equals("HiddenHomeCards")) {
                    return false;
                }
                List listMo13975m = view.mo13975m(name, L.f36253e);
                if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                    listM28624m = Collections4.m28624m();
                }
                if (!listM28624m.isEmpty()) {
                    return m33379i0(basePrefsAdapter, "hidden_home_cards", m33408z0(listM28624m));
                }
                basePrefsAdapter.mo9388j(new StorageKeyImpl("hidden_home_cards"), "[]");
                return true;
            case -876440325:
                if (name.equals("PrivateBrowserOnboardingShouldBeShown")) {
                    return m33366U(basePrefsAdapter, "private_browser_onboarding_should_be_shown", view.mo13969g(name));
                }
                return false;
            case -405346138:
                if (name.equals("ForeverDismissedHttpsFilteringSnackbar")) {
                    return m33366U(basePrefsAdapter, "forever_dismissed_https_filtering_snackbar", view.mo13969g(name));
                }
                return false;
            case 226787640:
                if (name.equals("ShowDeveloperToolsOnHomeScreen")) {
                    return m33366U(basePrefsAdapter, "show_developer_tools_on_home_screen", view.mo13969g(name));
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
                GroupedStatisticsSortedBy_N86_4509e61d groupedStatisticsSortedBy_N86_4509e61dM33415K2 = m33415K(strMo13978p4);
                numValueOf = groupedStatisticsSortedBy_N86_4509e61dM33415K2 != null ? Integer.valueOf(groupedStatisticsSortedBy_N86_4509e61dM33415K2.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("selected_statistics_sorted_by_for_applications");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case 384945284:
                if (!name.equals("SelectedStatisticsSortedByForCompanies")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                if (!(strMo13978p5 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N86_4509e61d groupedStatisticsSortedBy_N86_4509e61dM33415K3 = m33415K(strMo13978p5);
                numValueOf = groupedStatisticsSortedBy_N86_4509e61dM33415K3 != null ? Integer.valueOf(groupedStatisticsSortedBy_N86_4509e61dM33415K3.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl5 = new StorageKeyImpl("selected_statistics_sorted_by_for_companies");
                basePrefsAdapter.mo9398t(storageKeyImpl5, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl5);
            case 506030805:
                if (name.equals("ExitDialogShouldBeShown")) {
                    return m33366U(basePrefsAdapter, "exit_dialog_should_be_shown", view.mo13969g(name));
                }
                return false;
            case 1530175078:
                if (name.equals("PrivateBrowserCardShouldBeShown")) {
                    return m33366U(basePrefsAdapter, "private_browser_card_should_be_shown", view.mo13969g(name));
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
                NetworkTypeForUI_N86_4509e61d networkTypeForUI_N86_4509e61dM33418N3 = m33418N(strMo13978p6);
                numValueOf = networkTypeForUI_N86_4509e61dM33418N3 != null ? Integer.valueOf(networkTypeForUI_N86_4509e61dM33418N3.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl6 = new StorageKeyImpl("selected_network_type_for_requests_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl6, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl6);
            case 2131370891:
                if (!name.equals("SelectedSortedByOnAllDomainsStatisticsScreen")) {
                    return false;
                }
                String strMo13978p7 = view.mo13978p(name);
                if (!(strMo13978p7 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N86_4509e61d groupedStatisticsSortedBy_N86_4509e61dM33415K4 = m33415K(strMo13978p7);
                numValueOf = groupedStatisticsSortedBy_N86_4509e61dM33415K4 != null ? Integer.valueOf(groupedStatisticsSortedBy_N86_4509e61dM33415K4.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl7 = new StorageKeyImpl("selected_sorted_by_on_all_domains_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl7, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl7);
            case 2141713389:
                if (!name.equals("SelectedStatisticsDatePeriod")) {
                    return false;
                }
                String strMo13978p8 = view.mo13978p(name);
                if (!(strMo13978p8 instanceof String)) {
                    return false;
                }
                DatePeriod_N86_4509e61d datePeriod_N86_4509e61dM33411G = m33411G(strMo13978p8);
                numValueOf = datePeriod_N86_4509e61dM33411G != null ? Integer.valueOf(datePeriod_N86_4509e61dM33411G.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl8 = new StorageKeyImpl("selected_statistics_date_period");
                basePrefsAdapter.mo9398t(storageKeyImpl8, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl8);
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final boolean m33400v0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "UserscriptsEnabled")) {
            return m33366U(basePrefsAdapter, "userscripts_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "Userscripts")) {
            List listMo13975m = view.mo13975m(name, M.f36254e);
            List<UserscriptJsonDto_N86_4509e61d> listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            m33402w0(storageFsAdapter, basePrefsAdapter, listM28211i0 == null ? Collections4.m28624m() : listM28211i0);
            if (listM28211i0 != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    private final void m33402w0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<UserscriptJsonDto_N86_4509e61d> userscriptsJsonDto) {
        String name;
        String pathToSource;
        String pathToJsonMeta;
        Boolean enabled;
        ArrayList arrayList = new ArrayList();
        for (UserscriptJsonDto_N86_4509e61d userscriptJsonDto_N86_4509e61d : userscriptsJsonDto) {
            UserscriptMeta_N86_4509e61d meta = userscriptJsonDto_N86_4509e61d.getMeta();
            if (meta != null && (name = meta.getName()) != null && (pathToSource = userscriptJsonDto_N86_4509e61d.getPathToSource()) != null && (pathToJsonMeta = userscriptJsonDto_N86_4509e61d.getPathToJsonMeta()) != null && (enabled = meta.getEnabled()) != null) {
                String url = meta.getUrl();
                Long lastTimeDownloaded = meta.getLastTimeDownloaded();
                long jLongValue = lastTimeDownloaded != null ? lastTimeDownloaded.longValue() : 0L;
                String str = name + ".source";
                String str2 = name + ".meta";
                if (m33369Y(storageFsAdapter, pathToJsonMeta, "/files/userscripts/" + str2)) {
                    if (m33369Y(storageFsAdapter, pathToSource, "/files/userscripts/" + str)) {
                        arrayList.add(new UserscriptInfo_N86_4509e61d(name, url, enabled, str, str2, Long.valueOf(jLongValue)));
                    }
                }
            }
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33379i0(basePrefsAdapter, "userscript_infos", list != null ? new ListSerializer(list) : null);
    }

    /* JADX INFO: renamed from: x0 */
    private final void m33404x0(Manifest_V2 manifest, PreferencesAdapter basePrefsAdapter) {
        if (manifest == null) {
            f36235p.warn("Manifest has not been parsed but should be");
        } else if (manifest.getId() == null) {
            f36235p.warn("Manifest doesn't contain ID but should");
        } else {
            basePrefsAdapter.mo9398t(new StorageKeyImpl("point_id"), manifest.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: y0 */
    public final boolean m33406y0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -1726071238:
                if (name.equals("VpnMtu")) {
                    return m33377g0(basePrefsAdapter, "mtu", view.mo13964b(name));
                }
                return false;
            case -932968223:
                if (name.equals("VpnAutoPauseVpn")) {
                    return m33366U(basePrefsAdapter, "vpn_auto_pause", view.mo13969g(name));
                }
                return false;
            case -723014803:
                if (name.equals("VpnWritePcap")) {
                    return m33366U(basePrefsAdapter, "write_pcap", view.mo13969g(name));
                }
                return false;
            case -134703504:
                if (name.equals("VpnIncludeGateway")) {
                    return m33366U(basePrefsAdapter, "include_gateway", view.mo13969g(name));
                }
                return false;
            case 307141508:
                if (name.equals("VpnForceIPv4DefaultRoute")) {
                    return m33366U(basePrefsAdapter, "force_ipv4_default_route", view.mo13969g(name));
                }
                return false;
            case 657308277:
                if (name.equals("VpnForceIPv4ComplexRoute")) {
                    return m33366U(basePrefsAdapter, "force_ipv4_complex_route", view.mo13969g(name));
                }
                return false;
            case 1029500569:
                if (name.equals("VpnIpv6Address")) {
                    return m33394s0(basePrefsAdapter, "ipv6_address", view.mo13978p(name));
                }
                return false;
            case 1838847195:
                if (name.equals("VpnIpv4Address")) {
                    return m33394s0(basePrefsAdapter, "ipv4_address", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private final JsonSerializable2 m33408z0(List<String> list) {
        return new N(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: E */
    public final AutoUpdatePeriod_N86_4509e61d m33409E(String string) {
        switch (string.hashCode()) {
            case -841968682:
                if (string.equals("TwelveHours")) {
                    return AutoUpdatePeriod_N86_4509e61d.TwelveHours;
                }
                return null;
            case 68476:
                if (string.equals("Day")) {
                    return AutoUpdatePeriod_N86_4509e61d.Day;
                }
                return null;
            case 2255364:
                if (string.equals("Hour")) {
                    return AutoUpdatePeriod_N86_4509e61d.Hour;
                }
                return null;
            case 752400547:
                if (string.equals("TwoDays")) {
                    return AutoUpdatePeriod_N86_4509e61d.TwoDays;
                }
                return null;
            case 828390253:
                if (string.equals("SixHours")) {
                    return AutoUpdatePeriod_N86_4509e61d.SixHours;
                }
                return null;
            case 897966129:
                if (string.equals("ThreeHours")) {
                    return AutoUpdatePeriod_N86_4509e61d.ThreeHours;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: F */
    public final BlockingMode_N86_9e3e0e87 m33410F(String string) {
        switch (string.hashCode()) {
            case -429709356:
                if (string.equals("ADDRESS")) {
                    return BlockingMode_N86_9e3e0e87.ADDRESS;
                }
                return null;
            case 1313264398:
                if (string.equals("NXDOMAIN")) {
                    return BlockingMode_N86_9e3e0e87.NXDOMAIN;
                }
                return null;
            case 1743775404:
                if (string.equals("UNSPECIFIED_ADDRESS")) {
                    return BlockingMode_N86_9e3e0e87.UNSPECIFIED_ADDRESS;
                }
                return null;
            case 1803529904:
                if (string.equals("REFUSED")) {
                    return BlockingMode_N86_9e3e0e87.REFUSED;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: G */
    public final DatePeriod_N86_4509e61d m33411G(String string) {
        switch (string.hashCode()) {
            case -1394683958:
                if (string.equals("LastWeek")) {
                    return DatePeriod_N86_4509e61d.LastWeek;
                }
                return null;
            case -294458006:
                if (string.equals("LastMonth")) {
                    return DatePeriod_N86_4509e61d.LastMonth;
                }
                return null;
            case 80981793:
                if (string.equals("Today")) {
                    return DatePeriod_N86_4509e61d.Today;
                }
                return null;
            case 752492526:
                if (string.equals("AllTime")) {
                    return DatePeriod_N86_4509e61d.AllTime;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: H */
    public final DnsBootstrapUpstreamsType_N86_4509e61d m33412H(String string) {
        if (Intrinsics3.m34262b(string, "Automatic")) {
            return DnsBootstrapUpstreamsType_N86_4509e61d.Automatic;
        }
        if (Intrinsics3.m34262b(string, "CustomDns")) {
            return DnsBootstrapUpstreamsType_N86_4509e61d.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public final DnsFallbackUpstreamsType_N86_4509e61d m33413I(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -679469096) {
            if (iHashCode != -617328117) {
                if (iHashCode == 2433880 && string.equals("None")) {
                    return DnsFallbackUpstreamsType_N86_4509e61d.None;
                }
            } else if (string.equals("Automatic")) {
                return DnsFallbackUpstreamsType_N86_4509e61d.Automatic;
            }
        } else if (string.equals("CustomDns")) {
            return DnsFallbackUpstreamsType_N86_4509e61d.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public final FilterSecureDnsType_N86_4509e61d m33414J(String string) {
        if (Intrinsics3.m34262b(string, "FilterOnTheFly")) {
            return FilterSecureDnsType_N86_4509e61d.FilterOnTheFly;
        }
        if (Intrinsics3.m34262b(string, "RedirectToDnsProxy")) {
            return FilterSecureDnsType_N86_4509e61d.RedirectToDnsProxy;
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public final GroupedStatisticsSortedBy_N86_4509e61d m33415K(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -2063502841) {
            if (iHashCode != -1017545527) {
                if (iHashCode == 1212280587 && string.equals("MostRequested")) {
                    return GroupedStatisticsSortedBy_N86_4509e61d.MostRequested;
                }
            } else if (string.equals("MostBlocked")) {
                return GroupedStatisticsSortedBy_N86_4509e61d.MostBlocked;
            }
        } else if (string.equals("MostTracked")) {
            return GroupedStatisticsSortedBy_N86_4509e61d.MostTracked;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public final HttpsFilteringMode_N86_4509e61d m33416L(String string) {
        if (Intrinsics3.m34262b(string, "AllExceptDomainsFromList")) {
            return HttpsFilteringMode_N86_4509e61d.AllExceptDomainsFromList;
        }
        if (Intrinsics3.m34262b(string, "OnlyDomainsFromList")) {
            return HttpsFilteringMode_N86_4509e61d.OnlyDomainsFromList;
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final LogLevel_N86_4509e61d m33417M(String string) {
        if (Intrinsics3.m34262b(string, "Default")) {
            return LogLevel_N86_4509e61d.Default;
        }
        if (Intrinsics3.m34262b(string, "Debug")) {
            return LogLevel_N86_4509e61d.Debug;
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public final NetworkTypeForUI_N86_4509e61d m33418N(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -851952246) {
            if (iHashCode != 65996) {
                if (iHashCode == 2694997 && string.equals("WiFi")) {
                    return NetworkTypeForUI_N86_4509e61d.WiFi;
                }
            } else if (string.equals("Any")) {
                return NetworkTypeForUI_N86_4509e61d.Any;
            }
        } else if (string.equals("Cellular")) {
            return NetworkTypeForUI_N86_4509e61d.Cellular;
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public final RoutingMode_N86_4509e61d m33419O(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -643608097) {
            if (iHashCode != 1343456808) {
                if (iHashCode == 1965431209 && string.equals("LocalVpn")) {
                    return RoutingMode_N86_4509e61d.LocalVpn;
                }
            } else if (string.equals("ManualProxy")) {
                return RoutingMode_N86_4509e61d.ManualProxy;
            }
        } else if (string.equals("AutoProxy")) {
            return RoutingMode_N86_4509e61d.AutoProxy;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: P */
    public final SearchEngine_N86_7a5b5a0fa7 m33420P(String string) {
        switch (string.hashCode()) {
            case -1654014959:
                if (string.equals("Yandex")) {
                    return SearchEngine_N86_7a5b5a0fa7.Yandex;
                }
                return null;
            case 2070624:
                if (string.equals("Bing")) {
                    return SearchEngine_N86_7a5b5a0fa7.Bing;
                }
                return null;
            case 63946235:
                if (string.equals("Baidu")) {
                    return SearchEngine_N86_7a5b5a0fa7.Baidu;
                }
                return null;
            case 85186592:
                if (string.equals("Yahoo")) {
                    return SearchEngine_N86_7a5b5a0fa7.Yahoo;
                }
                return null;
            case 1774242234:
                if (string.equals("DuckDuckGo")) {
                    return SearchEngine_N86_7a5b5a0fa7.DuckDuckGo;
                }
                return null;
            case 2138589785:
                if (string.equals("Google")) {
                    return SearchEngine_N86_7a5b5a0fa7.Google;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Q */
    public final EnumC0744y m33421Q(String string) {
        switch (string.hashCode()) {
            case -1803461041:
                if (string.equals("System")) {
                    return EnumC0744y.System;
                }
                return null;
            case 2122646:
                if (string.equals("Dark")) {
                    return EnumC0744y.Dark;
                }
                return null;
            case 73417974:
                if (string.equals("Light")) {
                    return EnumC0744y.Light;
                }
                return null;
            case 657699568:
                if (string.equals("SystemDynamic")) {
                    return EnumC0744y.SystemDynamic;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: R */
    public final UpdateChannel_N86_4509e61d m33422R(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -1539719193) {
            if (iHashCode != -684760187) {
                if (iHashCode == 2066960 && string.equals("Beta")) {
                    return UpdateChannel_N86_4509e61d.Beta;
                }
            } else if (string.equals("Nightly")) {
                return UpdateChannel_N86_4509e61d.Nightly;
            }
        } else if (string.equals("Release")) {
            return UpdateChannel_N86_4509e61d.Release;
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final void m33423S(InterfaceC9676g adapterFactory, InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String json) {
        this.jsonSerializer.mo13516a(json, new C11903e(basePrefsAdapter, adapterFactory, storageFsAdapter));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX INFO: renamed from: W */
    public final void m33424W(PreferencesAdapter basePrefsAdapter, InterfaceC9494c storageFsAdapter, List<DnsFilterJsonDto_N86_4509e61d> dnsFiltersJsonDto) {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = dnsFiltersJsonDto.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DnsFilterJsonDto_N86_4509e61d dnsFilterJsonDto_N86_4509e61d = (DnsFilterJsonDto_N86_4509e61d) it2.next();
            DnsFilterMetaJsonDto_N86_4509e61d meta = dnsFilterJsonDto_N86_4509e61d.getMeta();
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
                        FilterGroup_N86_4509e61d group = meta.getGroup();
                        if (group == null) {
                            group = FilterGroup_N86_4509e61d.Custom;
                        }
                        FilterGroup_N86_4509e61d filterGroup_N86_4509e61d = group;
                        String subscriptionUrl = meta.getSubscriptionUrl();
                        String homepage = meta.getHomepage();
                        List<FilterTag_N86_4509e61d> listM17149k = meta.m17149k();
                        Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                        Boolean enabled = meta.getEnabled();
                        if (enabled != null) {
                            Integer rulesCount = meta.getRulesCount();
                            int iIntValue2 = rulesCount != null ? rulesCount.intValue() : 0;
                            it = it2;
                            arrayList.add(new Filter_N86_4509e61d(iIntValue, displayOrder, name, description, version, filterGroup_N86_4509e61d, subscriptionUrl, homepage, listM17149k, lastTimeDownloaded));
                            arrayList2.add(new DnsFilterMeta_N86_4509e61d(num, enabled, Integer.valueOf(iIntValue2)));
                            String relativePathToFilteringRules = dnsFilterJsonDto_N86_4509e61d.getRelativePathToFilteringRules();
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
            m33369Y(storageFsAdapter, (String) entry.getValue(), "/files/dns_filters/filter_" + iIntValue3 + ".txt");
        }
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33379i0(basePrefsAdapter, "dns_filters_list", list != null ? new ListSerializer(list) : null);
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33379i0(basePrefsAdapter, "dns_filters_meta", list2 != null ? new ListSerializer(list2) : null);
    }

    @Override // p382k0.BaseTimelineTerminal
    /* JADX INFO: renamed from: c */
    public ImpExMigrationStorage mo33258c(Uri uri) {
        String strM33709k;
        Intrinsics3.m34267g(uri, "uri");
        ImpExMigrationStorageImpl impExMigrationStorageImpl = new ImpExMigrationStorageImpl(this.fsAdapter, this.threading);
        try {
            AppMigrationAdapterFactory appMigrationAdapterFactoryMo7323b = impExMigrationStorageImpl.mo7323b();
            InterfaceC9494c fsAdapter = appMigrationAdapterFactoryMo7323b.getFsAdapter();
            PreferencesAdapter preferencesAdapterMo9080e = appMigrationAdapterFactoryMo7323b.mo9080e(new AbstractC9808c.a("base", this.context));
            if (!m33707i(uri)) {
                f36235p.error("Failed to load ZIP structure from URI: " + uri);
                m33703e();
                return impExMigrationStorageImpl;
            }
            for (ZipEntryInfo zipEntryInfo : m33706h()) {
                String strM37617m = Utils4.m37617m(new File(zipEntryInfo.getPath()));
                if (Intrinsics3.m34262b(strM37617m, FileType.Json.getExtension())) {
                    String strM33709k2 = m33709k(zipEntryInfo.getPath());
                    if (strM33709k2 != null) {
                        m33423S(appMigrationAdapterFactoryMo7323b, fsAdapter, preferencesAdapterMo9080e, strM33709k2);
                    }
                } else if (Intrinsics3.m34262b(strM37617m, FileType.Manifest.getExtension()) && (strM33709k = m33709k(zipEntryInfo.getPath())) != null) {
                    m33404x0((Manifest_V2) this.jsonSerializer.mo13517b(strM33709k, new Manifest_V2()), preferencesAdapterMo9080e);
                }
            }
            m33703e();
            return impExMigrationStorageImpl;
        } catch (Throwable th) {
            m33703e();
            throw th;
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m33425k0(InterfaceC9676g adapterFactory, String name, DeserializedJsonView view) {
        Map map;
        Map map2;
        PreferencesAdapter preferencesAdapterMo9080e = adapterFactory.mo9080e(new AbstractC9808c.a("localizations", this.context));
        if (Intrinsics3.m34262b(name, "FiltersLocalizations")) {
            if (view == null || (map2 = (Map) view.mo13979q(name, this.filtersI18DtoAdapter)) == null) {
                return true;
            }
            for (Map.Entry entry : map2.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                String str = "filter_" + iIntValue;
                Map mapM39828b = MapExtensions.m39828b((Map) entry.getValue());
                m33379i0(preferencesAdapterMo9080e, str, mapM39828b != null ? new ObjectValueMapSerializer(mapM39828b) : null);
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
                LocalizationInfo_N86_4509e61d localizationInfo_N86_4509e61d = (LocalizationInfo_N86_4509e61d) entry3.getValue();
                if (localizationInfo_N86_4509e61d.getName().length() > 0 || localizationInfo_N86_4509e61d.getDescription().length() > 0) {
                    linkedHashMap.put(entry3.getKey(), entry3.getValue());
                }
            }
            m33379i0(preferencesAdapterMo9080e, "tag_" + iIntValue2, MapExtensions.m39828b(linkedHashMap) != null ? new ObjectValueMapSerializer(linkedHashMap) : null);
        }
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m33426n0(PreferencesAdapter basePrefsAdapter, InterfaceC11900b strategy, Map<String, Boolean> map) {
        List<PersistentFilteringPermissionsBundle_N86_4509e61d> arrayList;
        Object obj;
        Map mapM28293w = Maps2.m28293w(map);
        List list = (List) basePrefsAdapter.mo9381c(new StorageKeyImpl("filtering_permissions_list"), null, new J());
        if (list == null || (arrayList = _Collections.m28198b1(list)) == null) {
            arrayList = new ArrayList();
        }
        I i10 = new I(strategy);
        for (PersistentFilteringPermissionsBundle_N86_4509e61d persistentFilteringPermissionsBundle_N86_4509e61d : arrayList) {
            Iterator<T> it = persistentFilteringPermissionsBundle_N86_4509e61d.m4249c().iterator();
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
            i10.mo40893invoke(persistentFilteringPermissionsBundle_N86_4509e61d, obj);
            Iterator<T> it2 = persistentFilteringPermissionsBundle_N86_4509e61d.m4249c().iterator();
            while (it2.hasNext()) {
                mapM28293w.remove((String) it2.next());
            }
        }
        ArrayList arrayList2 = new ArrayList(mapM28293w.size());
        for (Iterator it3 = mapM28293w.entrySet().iterator(); it3.hasNext(); it3 = it3) {
            Map.Entry entry = (Map.Entry) it3.next();
            String str = (String) entry.getKey();
            Boolean bool = (Boolean) entry.getValue();
            PersistentFilteringPermissionsBundle_N86_4509e61d persistentFilteringPermissionsBundle_N86_4509e61d2 = new PersistentFilteringPermissionsBundle_N86_4509e61d(CollectionsJVM.m28616e(str), null, null, null, 14, null);
            i10.mo40893invoke(persistentFilteringPermissionsBundle_N86_4509e61d2, bool);
            arrayList2.add(persistentFilteringPermissionsBundle_N86_4509e61d2);
        }
        arrayList.addAll(arrayList2);
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl("filtering_permissions_list");
        m33379i0(basePrefsAdapter, storageKeyImpl.getValue(), new ListSerializer(arrayList));
        return basePrefsAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: o0 */
    public final boolean m33427o0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -366887118:
                if (name.equals("CreateShortcutDialogWasShown")) {
                    return m33366U(basePrefsAdapter, "create_shortcut_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case -275196905:
                if (name.equals("CountOfOpeningPrivateBrowser")) {
                    return m33377g0(basePrefsAdapter, "count_of_opening_private_browser", view.mo13964b(name));
                }
                return false;
            case -185230922:
                if (name.equals("EnabledSearchSuggestionsDialogWasShown")) {
                    return m33366U(basePrefsAdapter, "enable_search_suggestion_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case -122043862:
                if (!name.equals("SearchEngine")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                SearchEngine_N86_7a5b5a0fa7 searchEngine_N86_7a5b5a0fa7M33420P = m33420P(strMo13978p);
                Integer numValueOf = searchEngine_N86_7a5b5a0fa7M33420P != null ? Integer.valueOf(searchEngine_N86_7a5b5a0fa7M33420P.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("search_engine");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case 1340603706:
                if (name.equals("SearchSuggestionsEnabled")) {
                    return m33366U(basePrefsAdapter, "search_suggestions_enabled", view.mo13969g(name));
                }
                return false;
            case 1733307273:
                if (name.equals("BrowserDefaultDialogWasShown")) {
                    return m33366U(basePrefsAdapter, "browser_default_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case 1848844562:
                if (name.equals("CanShowCreateShortcutXiaomiDialog")) {
                    return m33366U(basePrefsAdapter, "can_show_create_shortcut_xiaomi_dialog", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }
}
