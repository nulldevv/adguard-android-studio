package p382k0;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.timevariance.timeline_type.N93.ClientHelloSplitStrategy_N93_9cf44d868c;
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
import p052F1.C0536k;
import p110L.ImpExMigrationStorage;
import p110L.ImpExMigrationStorageImpl;
import p112L1.AutoUpdatePeriod_N93_3707ec4543;
import p112L1.BlockingMode_N93_3707ec4543;
import p112L1.CachedPaid;
import p112L1.DatePeriod_N93_3707ec4543;
import p112L1.DnsBootstrapUpstreamsType_N93_3707ec4543;
import p112L1.DnsFallbackUpstreamsType_N93_3707ec4543;
import p112L1.DnsFilterJsonDto_N93_3707ec4543;
import p112L1.DnsFilterMetaJsonDto_N93_3707ec4543;
import p112L1.DnsFilterMeta_N93_3707ec4543;
import p112L1.DnsServer_N93_3707ec4543;
import p112L1.EnumC1136K;
import p112L1.EnumC1162v;
import p112L1.FilterGroup_N93_3707ec4543;
import p112L1.FilterJsonDto_N93_3707ec4543;
import p112L1.FilterMetaJsonDto_N93_3707ec4543;
import p112L1.FilterMeta_N93_3707ec4543;
import p112L1.FilterSecureDnsType_N93_3707ec4543;
import p112L1.FilterTag_N93_3707ec4543;
import p112L1.Filter_N93_3707ec4543;
import p112L1.GlobalFirewallRule_N93_3707ec4543;
import p112L1.GroupedStatisticsSortedBy_N93_3707ec4543;
import p112L1.HttpsFilteringMode_N93_3707ec4543;
import p112L1.LocalizationInfo_N93_3707ec4543;
import p112L1.NetworkTypeForUI_N93_3707ec4543;
import p112L1.OutboundProxy_N93_3707ec4543;
import p112L1.PauseDuration_N93_1cce3733dc;
import p112L1.PersistedFirewallNotificationRule_N93_3707ec4543;
import p112L1.PersistentCustomFirewallRuleBundle_N93_3707ec4543;
import p112L1.PersistentFilteringPermissionsBundle_N93_3707ec4543;
import p112L1.PersistentOutboundProxyPermissionBundle_N93_3707ec4543;
import p112L1.PortRange_N93_3707ec4543;
import p112L1.RoutingMode_N93_3707ec4543;
import p112L1.SearchEngine_N93_3707ec4543;
import p112L1.StorageFileLayout_N93_3707ec4543;
import p112L1.StorageKey_N93_3707ec4543;
import p112L1.UpdateChannel_N93_3707ec4543;
import p112L1.UserscriptInfo_N93_3707ec4543;
import p112L1.UserscriptJsonDto_N93_3707ec4543;
import p112L1.UserscriptMeta_N93_3707ec4543;
import p130N.Manifest_V2;
import p139N8.StringsJVM;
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

/* JADX INFO: renamed from: k0.f, reason: use source file name */
/* JADX INFO: compiled from: TimelineTerminal_N88.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ³\u00012\u00020\u0001:\u0004´\u0001µ\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u0001072\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010!\u001a\u00020\u0018H\u0002¢\u0006\u0004\bP\u0010QJ'\u0010V\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bV\u0010WJ'\u0010X\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bX\u0010WJ'\u0010Y\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bY\u0010WJ'\u0010Z\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bZ\u0010WJ'\u0010[\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b[\u0010WJ'\u0010\\\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b\\\u0010WJ'\u0010]\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b]\u0010WJ'\u0010^\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b^\u0010WJ'\u0010_\u001a\u00020U2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\b_\u0010`J'\u0010a\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\ba\u0010WJ'\u0010b\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bb\u0010WJ'\u0010c\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bc\u0010WJ/\u0010d\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bd\u0010eJ/\u0010f\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bf\u0010eJ/\u0010g\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bg\u0010eJ'\u0010h\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bh\u0010WJ-\u0010l\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010k\u001a\b\u0012\u0004\u0012\u00020j0iH\u0002¢\u0006\u0004\bl\u0010mJ/\u0010n\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bn\u0010eJ'\u0010o\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bo\u0010WJ'\u0010p\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bp\u0010WJ'\u0010q\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bq\u0010WJ'\u0010r\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010R\u001a\u00020\u00182\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\br\u0010WJ-\u0010u\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010t\u001a\b\u0012\u0004\u0012\u00020s0iH\u0002¢\u0006\u0004\bu\u0010mJ-\u0010x\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010w\u001a\b\u0012\u0004\u0012\u00020v0iH\u0002¢\u0006\u0004\bx\u0010yJ'\u0010|\u001a\u00020U2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010z\u001a\u00020\u00182\u0006\u0010{\u001a\u00020\u0018H\u0002¢\u0006\u0004\b|\u0010}J:\u0010\u0082\u0001\u001a\u00020U2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u007f\u001a\u00020~2\u0016\u0010\u0081\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010U0\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J*\u0010\u0086\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010UH\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J+\u0010\u0089\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J+\u0010\u008c\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J1\u0010\u0090\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\u0010\u0010\u008f\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008e\u0001\u0018\u00010iH\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J0\u0010\u0093\u0001\u001a\u00020U*\u00020\u00162\b\u0010\u0084\u0001\u001a\u00030\u0092\u00012\u000e\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010iH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J0\u0010\u0095\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\u000f\u0010\u008f\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010iH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J*\u0010\u0096\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J1\u0010\u009a\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0098\u0001\u001a\u00020\u00182\u0010\u0010\u0085\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0099\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J+\u0010\u009c\u0001\u001a\u00020U*\u00020\u00162\u0007\u0010\u0084\u0001\u001a\u00020\u00182\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J,\u0010\u009e\u0001\u001a\u00020U*\u00020\u00162\b\u0010\u0084\u0001\u001a\u00030\u0092\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001d\u0010 \u0001\u001a\u00030\u008e\u0001*\b\u0012\u0004\u0012\u00020\u00180iH\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R?\u0010¯\u0001\u001a*\u0012%\u0012#\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030«\u00010\u0080\u00010\u0080\u0001j\u0003`¬\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R?\u0010²\u0001\u001a*\u0012%\u0012#\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030«\u00010\u0080\u00010\u0080\u0001j\u0003`°\u00010ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010®\u0001¨\u0006¶\u0001"}, m34209d2 = {"Lk0/f;", "Lk0/g;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ll4/c;", "fsAdapter", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V", "Landroid/net/Uri;", "uri", "LL/j;", "c", "(Landroid/net/Uri;)LL/j;", "Ln4/g;", "adapterFactory", "storageFsAdapter", "Lo4/b;", "basePrefsAdapter", "", "json", "Le7/E;", "U", "(Ln4/g;Ll4/c;Lo4/b;Ljava/lang/String;)V", "LN/a;", "manifest", "E0", "(LN/a;Lo4/b;)V", TypedValues.Custom.S_STRING, "LL1/v;", "N", "(Ljava/lang/String;)LL1/v;", "LL1/z;", "P", "(Ljava/lang/String;)LL1/z;", "LL1/K;", "S", "(Ljava/lang/String;)LL1/K;", "LL1/a;", "E", "(Ljava/lang/String;)LL1/a;", "LL1/L;", "T", "(Ljava/lang/String;)LL1/L;", "LL1/t;", "M", "(Ljava/lang/String;)LL1/t;", "LL1/G;", "Q", "(Ljava/lang/String;)LL1/G;", "LL1/e;", "J", "(Ljava/lang/String;)LL1/e;", "Lcom/adguard/android/timevariance/timeline_type/N93/ClientHelloSplitStrategy_N93_9cf44d868c;", "G", "(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N93/ClientHelloSplitStrategy_N93_9cf44d868c;", "LL1/b;", "F", "(Ljava/lang/String;)LL1/b;", "LL1/c;", "H", "(Ljava/lang/String;)LL1/c;", "LL1/d;", "I", "(Ljava/lang/String;)LL1/d;", "LL1/w;", "O", "(Ljava/lang/String;)LL1/w;", "LL1/s;", "L", "(Ljava/lang/String;)LL1/s;", "LL1/o;", "K", "(Ljava/lang/String;)LL1/o;", "LL1/H;", "R", "(Ljava/lang/String;)LL1/H;", Action.NAME_ATTRIBUTE, "Lc4/a;", "view", "", "j0", "(Lo4/b;Ljava/lang/String;Lc4/a;)Z", "x0", "p0", "X", "Z", "i0", "k0", "m0", "q0", "(Ln4/g;Ljava/lang/String;Lc4/a;)Z", "s0", "v0", "w0", "C0", "(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z", "e0", "f0", "g0", "", "LL1/N;", "userscriptsJsonDto", "D0", "(Ll4/c;Lo4/b;Ljava/util/List;)V", "b0", "B0", "F0", "u0", "d0", "LL1/l;", "filterJsonDto", "h0", "LL1/f;", "dnsFiltersJsonDto", "a0", "(Lo4/b;Ll4/c;Ljava/util/List;)V", "zipPath", "storagePath", "c0", "(Ll4/c;Ljava/lang/String;Ljava/lang/String;)Z", "Lk0/f$b;", "strategy", "", "map", "t0", "(Lo4/b;Lk0/f$b;Ljava/util/Map;)Z", Action.KEY_ATTRIBUTE, "value", "Y", "(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z", "", "l0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z", "", "r0", "(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z", "LX3/b;", "items", "W", "(Lo4/b;Ljava/lang/String;Ljava/util/List;)Z", "LL1/J;", "V", "(Lo4/b;LL1/J;Ljava/util/List;)Z", "A0", "y0", "(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z", "prefName", "", "z0", "(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z", "o0", "(Lo4/b;Ljava/lang/String;LX3/b;)Z", "n0", "(Lo4/b;LL1/J;LX3/b;)Z", "G0", "(Ljava/util/List;)LX3/b;", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "j", "Ll4/c;", "k", "LX3/c;", "l", "Lm3/N;", "LX3/a;", "LL1/u;", "Lcom/adguard/android/management/impex/terminal/FiltersI18Dto_N88;", "m", "LX3/a;", "filtersI18DtoAdapter", "Lcom/adguard/android/management/impex/terminal/FiltersTagI18Dto_N88;", "n", "filtersTagI18DtoAdapter", "o", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimelineTerminal_N88 extends TimelineZipTerminal {

    /* JADX INFO: renamed from: p */
    public static final Logger2 f36350p = LoggerFactory.f756a.m1215b(Reflection.m34216b(TimelineTerminal_N88.class));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo_N93_3707ec4543>>> filtersI18DtoAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final JsonDeserializable<Map<Integer, Map<String, LocalizationInfo_N93_3707ec4543>>> filtersTagI18DtoAdapter;

    /* JADX INFO: renamed from: k0.f$A */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final A f36357e = new A();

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

    /* JADX INFO: renamed from: k0.f$B */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final B f36358e = new B();

        public B() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$C */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C f36359e = new C();

        public C() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$D */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final D f36360e = new D();

        public D() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$E */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final E f36361e = new E();

        public E() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$F */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final F f36362e = new F();

        public F() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$G */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final G f36363e = new G();

        public G() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$H */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final H f36364e = new H();

        public H() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$I */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final I f36365e = new I();

        public I() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$J */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final J f36366e = new J();

        public J() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$K */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final K f36367e = new K();

        public K() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$L */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final L f36368e = new L();

        public L() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$M */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class M extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final M f36369e = new M();

        public M() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$N */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class N extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final N f36370e = new N();

        public N() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return arrayView.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$O */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX3/b;", "it", "", "a", "(LX3/b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class O extends Lambda implements Function1<JsonSerializable2, String> {
        public O() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 it) {
            Intrinsics3.m34267g(it, "it");
            return TimelineTerminal_N88.this.jsonSerializer.mo13518c(it);
        }
    }

    /* JADX INFO: renamed from: k0.f$P */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX3/b;", "it", "", "a", "(LX3/b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class P extends Lambda implements Function1<JsonSerializable2, String> {
        public P() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(JsonSerializable2 it) {
            Intrinsics3.m34267g(it, "it");
            return TimelineTerminal_N88.this.jsonSerializer.mo13518c(it);
        }
    }

    /* JADX INFO: renamed from: k0.f$Q */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/y;", "a", "(Lc4/a;)LL1/y;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Q extends Lambda implements Function1<DeserializedJsonView, OutboundProxy_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final Q f36373e = new Q();

        public Q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OutboundProxy_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (OutboundProxy_N93_3707ec4543) arrayView.mo13977o(OutboundProxy_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$R */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/D;", "a", "(Lc4/a;)LL1/D;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class R extends Lambda implements Function1<DeserializedJsonView, PersistentOutboundProxyPermissionBundle_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final R f36374e = new R();

        public R() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentOutboundProxyPermissionBundle_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentOutboundProxyPermissionBundle_N93_3707ec4543) arrayView.mo13977o(PersistentOutboundProxyPermissionBundle_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$S */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LL1/C;", "", "it", "Le7/E;", "a", "(LL1/C;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class S extends Lambda implements Function2<PersistentFilteringPermissionsBundle_N93_3707ec4543, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC11935b f36375e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S(InterfaceC11935b interfaceC11935b) {
            super(2);
            this.f36375e = interfaceC11935b;
        }

        /* JADX INFO: renamed from: a */
        public final void m33673a(PersistentFilteringPermissionsBundle_N93_3707ec4543 persistentFilteringPermissionsBundle_N93_3707ec4543, Boolean bool) {
            Intrinsics3.m34267g(persistentFilteringPermissionsBundle_N93_3707ec4543, "$this$null");
            InterfaceC11935b interfaceC11935b = this.f36375e;
            if (Intrinsics3.m34262b(interfaceC11935b, InterfaceC11935b.a.f36380a)) {
                persistentFilteringPermissionsBundle_N93_3707ec4543.m7405d(bool);
            } else if (Intrinsics3.m34262b(interfaceC11935b, InterfaceC11935b.C11602b.f36381a)) {
                persistentFilteringPermissionsBundle_N93_3707ec4543.m7406e(bool);
            } else if (Intrinsics3.m34262b(interfaceC11935b, InterfaceC11935b.c.f36382a)) {
                persistentFilteringPermissionsBundle_N93_3707ec4543.m7407f(bool);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle_N93_3707ec4543 persistentFilteringPermissionsBundle_N93_3707ec4543, Boolean bool) {
            m33673a(persistentFilteringPermissionsBundle_N93_3707ec4543, bool);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.f$T */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "it", "", "LL1/C;", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class T extends Lambda implements Function1<String, List<? extends PersistentFilteringPermissionsBundle_N93_3707ec4543>> {
        public T() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PersistentFilteringPermissionsBundle_N93_3707ec4543> invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return (List) TimelineTerminal_N88.this.jsonSerializer.mo13517b(it, new ListDeserializer(new PersistentFilteringPermissionsBundle_N93_3707ec4543(null, null, null, null, 15, null)));
        }
    }

    /* JADX INFO: renamed from: k0.f$U */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/F;", "a", "(Lc4/a;)LL1/F;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class U extends Lambda implements Function1<DeserializedJsonView, PortRange_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final U f36377e = new U();

        public U() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PortRange_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PortRange_N93_3707ec4543) arrayView.mo13977o(PortRange_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$V */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LL1/N;", "a", "(Lc4/a;)LL1/N;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class V extends Lambda implements Function1<DeserializedJsonView, UserscriptJsonDto_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final V f36378e = new V();

        public V() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserscriptJsonDto_N93_3707ec4543 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (UserscriptJsonDto_N93_3707ec4543) it.mo13977o(UserscriptJsonDto_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$W */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"k0/f$W", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class W implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f36379e;

        public W(List<String> list) {
            this.f36379e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Iterator<T> it = this.f36379e.iterator();
            while (it.hasNext()) {
                view.mo13999g((String) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: k0.f$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lk0/f$b;", "", "a", "b", "c", "Lk0/f$b$a;", "Lk0/f$b$b;", "Lk0/f$b$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC11935b {

        /* JADX INFO: renamed from: k0.f$b$a */
        /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/f$b$a;", "Lk0/f$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC11935b {

            /* JADX INFO: renamed from: a */
            public static final a f36380a = new a();
        }

        /* JADX INFO: renamed from: k0.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/f$b$b;", "Lk0/f$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11602b implements InterfaceC11935b {

            /* JADX INFO: renamed from: a */
            public static final C11602b f36381a = new C11602b();
        }

        /* JADX INFO: renamed from: k0.f$b$c */
        /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lk0/f$b$c;", "Lk0/f$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements InterfaceC11935b {

            /* JADX INFO: renamed from: a */
            public static final c f36382a = new c();
        }
    }

    /* JADX INFO: renamed from: k0.f$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LL1/u;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11936c extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo_N93_3707ec4543>>> {

        /* JADX INFO: renamed from: e */
        public static final C11936c f36383e = new C11936c();

        /* JADX INFO: renamed from: k0.f$c$a */
        /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LL1/u;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo_N93_3707ec4543>> {

            /* JADX INFO: renamed from: e */
            public static final a f36384e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo_N93_3707ec4543> invoke() {
                return LocalizationInfo_N93_3707ec4543.INSTANCE;
            }
        }

        public C11936c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo_N93_3707ec4543>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36384e);
        }
    }

    /* JADX INFO: renamed from: k0.f$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "LL1/u;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11937d extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo_N93_3707ec4543>>> {

        /* JADX INFO: renamed from: e */
        public static final C11937d f36385e = new C11937d();

        /* JADX INFO: renamed from: k0.f$d$a */
        /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "LL1/u;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo_N93_3707ec4543>> {

            /* JADX INFO: renamed from: e */
            public static final a f36386e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo_N93_3707ec4543> invoke() {
                return LocalizationInfo_N93_3707ec4543.INSTANCE;
            }
        }

        public C11937d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JsonDeserializable<Map<String, LocalizationInfo_N93_3707ec4543>> invoke() {
            return new ObjectValueMapDeserializers2(a.f36386e);
        }
    }

    /* JADX INFO: renamed from: k0.f$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lr4/i;", "it", "", "a", "(Lr4/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11938e extends Lambda implements Function1<ZipEntryInfo, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C11938e f36387e = new C11938e();

        public C11938e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(ZipEntryInfo it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(StringsJVM.m8995w(it.getPath(), FileType.Manifest.getExtensionWithDot(), false, 2, null));
        }
    }

    /* JADX INFO: renamed from: k0.f$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "view", "Le7/E;", "a", "(Lc4/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11939f extends Lambda implements Function1<DeserializedJsonView, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesAdapter f36389i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC9676g f36390j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC9494c f36391k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11939f(PreferencesAdapter preferencesAdapter, InterfaceC9676g interfaceC9676g, InterfaceC9494c interfaceC9494c) {
            super(1);
            this.f36389i = preferencesAdapter;
            this.f36390j = interfaceC9676g;
            this.f36391k = interfaceC9494c;
        }

        /* JADX INFO: renamed from: a */
        public final void m33682a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<String> listMo13971i = view.mo13971i();
            if (listMo13971i == null) {
                return;
            }
            for (String str : listMo13971i) {
                if (!TimelineTerminal_N88.this.m33642x0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33627p0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33606X(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33608Z(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33617i0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33618k0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33622m0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33629q0(this.f36390j, str, view) && !TimelineTerminal_N88.this.m33633s0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33638v0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33640w0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33585C0(this.f36391k, this.f36389i, str, view) && !TimelineTerminal_N88.this.m33613e0(this.f36391k, this.f36389i, str, view) && !TimelineTerminal_N88.this.m33610b0(this.f36391k, this.f36389i, str, view) && !TimelineTerminal_N88.this.m33583B0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33591F0(this.f36389i, str, view) && !TimelineTerminal_N88.this.m33612d0(this.f36389i, str, view)) {
                    TimelineTerminal_N88.this.m33636u0(this.f36389i, str, view);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DeserializedJsonView deserializedJsonView) {
            m33682a(deserializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.f$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"La4/b;", "LX3/b;", "it", "", "a", "(La4/b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11940g extends Lambda implements Function1<ListSerializer<JsonSerializable2>, String> {
        public C11940g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ListSerializer<JsonSerializable2> it) {
            Intrinsics3.m34267g(it, "it");
            return TimelineTerminal_N88.this.jsonSerializer.mo13518c(it);
        }
    }

    /* JADX INFO: renamed from: k0.f$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11941h extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11941h f36393e = new C11941h();

        public C11941h() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11942i extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11942i f36394e = new C11942i();

        public C11942i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11943j extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11943j f36395e = new C11943j();

        public C11943j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11944k extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11944k f36396e = new C11944k();

        public C11944k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11945l extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11945l f36397e = new C11945l();

        public C11945l() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LL1/f;", "a", "(Lc4/a;)LL1/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11946m extends Lambda implements Function1<DeserializedJsonView, DnsFilterJsonDto_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final C11946m f36398e = new C11946m();

        public C11946m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsFilterJsonDto_N93_3707ec4543 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (DnsFilterJsonDto_N93_3707ec4543) it.mo13977o(DnsFilterJsonDto_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11947n extends Lambda implements Function1<DeserializedJsonView, Integer> {

        /* JADX INFO: renamed from: e */
        public static final C11947n f36399e = new C11947n();

        public C11947n() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            DnsServer_N93_3707ec4543 dnsServer_N93_3707ec4543 = (DnsServer_N93_3707ec4543) it.mo13979q("value", DnsServer_N93_3707ec4543.INSTANCE);
            return Integer.valueOf(dnsServer_N93_3707ec4543 != null ? dnsServer_N93_3707ec4543.getId() : 0);
        }
    }

    /* JADX INFO: renamed from: k0.f$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/j;", "a", "(Lc4/a;)LL1/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11948o extends Lambda implements Function1<DeserializedJsonView, DnsServer_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final C11948o f36400e = new C11948o();

        public C11948o() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DnsServer_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (DnsServer_N93_3707ec4543) arrayView.mo13977o(DnsServer_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11949p extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11949p f36401e = new C11949p();

        public C11949p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11950q extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11950q f36402e = new C11950q();

        public C11950q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "nestedView", "Le7/E;", "a", "(Lc4/a;)Le7/E;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11951r extends Lambda implements Function1<DeserializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f36403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11951r(Map<String, Boolean> map) {
            super(1);
            this.f36403e = map;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(DeserializedJsonView nestedView) {
            Intrinsics3.m34267g(nestedView, "nestedView");
            List<String> listMo13971i = nestedView.mo13971i();
            if (listMo13971i == null) {
                return null;
            }
            Map<String, Boolean> map = this.f36403e;
            for (String str : listMo13971i) {
                map.put(str, nestedView.mo13969g(str));
            }
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k0.f$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LL1/l;", "a", "(Lc4/a;)LL1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11952s extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final C11952s f36404e = new C11952s();

        public C11952s() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N93_3707ec4543 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N93_3707ec4543) it.mo13977o(FilterJsonDto_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "LL1/l;", "a", "(Lc4/a;)LL1/l;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11953t extends Lambda implements Function1<DeserializedJsonView, FilterJsonDto_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final C11953t f36405e = new C11953t();

        public C11953t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterJsonDto_N93_3707ec4543 invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (FilterJsonDto_N93_3707ec4543) it.mo13977o(FilterJsonDto_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11954u extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11954u f36406e = new C11954u();

        public C11954u() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11955v extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final C11955v f36407e = new C11955v();

        public C11955v() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/B;", "a", "(Lc4/a;)LL1/B;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11956w extends Lambda implements Function1<DeserializedJsonView, PersistentCustomFirewallRuleBundle_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final C11956w f36408e = new C11956w();

        public C11956w() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistentCustomFirewallRuleBundle_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistentCustomFirewallRuleBundle_N93_3707ec4543) arrayView.mo13977o(PersistentCustomFirewallRuleBundle_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$x */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "LL1/A;", "a", "(Lc4/a;)LL1/A;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements Function1<DeserializedJsonView, PersistedFirewallNotificationRule_N93_3707ec4543> {

        /* JADX INFO: renamed from: e */
        public static final x f36409e = new x();

        public x() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PersistedFirewallNotificationRule_N93_3707ec4543 invoke(DeserializedJsonView arrayView) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            return (PersistedFirewallNotificationRule_N93_3707ec4543) arrayView.mo13977o(PersistedFirewallNotificationRule_N93_3707ec4543.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: k0.f$y */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final y f36410e = new y();

        public y() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return it.mo13967e();
        }
    }

    /* JADX INFO: renamed from: k0.f$z */
    /* JADX INFO: compiled from: TimelineTerminal_N88.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements Function1<DeserializedJsonView, String> {

        /* JADX INFO: renamed from: e */
        public static final z f36411e = new z();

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
    public TimelineTerminal_N88(Context context, InterfaceC9494c fsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        super(88, new C0536k(), zipperFactory.mo37738a(fsAdapter));
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.fsAdapter = fsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.filtersI18DtoAdapter = new ObjectValueMapDeserializers(C11936c.f36383e);
        this.filtersTagI18DtoAdapter = new ObjectValueMapDeserializers(C11937d.f36385e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: B0 */
    public final boolean m33583B0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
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
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L = m33598L(strMo13978p);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L.getCode()) : null;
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
                NetworkTypeForUI_N93_3707ec4543 networkTypeForUI_N93_3707ec4543M33600O = m33600O(strMo13978p2);
                numValueOf = networkTypeForUI_N93_3707ec4543M33600O != null ? Integer.valueOf(networkTypeForUI_N93_3707ec4543M33600O.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl2 = new StorageKeyImpl("selected_network_type_for_dns_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl2, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl2);
            case -1514427420:
                if (name.equals("IntegrationDialogWasShown")) {
                    return m33607Y(basePrefsAdapter, "integration_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case -1219011918:
                if (!name.equals("SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N93_3707ec4543 networkTypeForUI_N93_3707ec4543M33600O2 = m33600O(strMo13978p3);
                numValueOf = networkTypeForUI_N93_3707ec4543M33600O2 != null ? Integer.valueOf(networkTypeForUI_N93_3707ec4543M33600O2.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("selected_network_type_for_data_usage_on_company_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case -1154135671:
                if (!name.equals("SelectedNetworkTypeForDataUsageOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N93_3707ec4543 networkTypeForUI_N93_3707ec4543M33600O3 = m33600O(strMo13978p4);
                numValueOf = networkTypeForUI_N93_3707ec4543M33600O3 != null ? Integer.valueOf(networkTypeForUI_N93_3707ec4543M33600O3.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("selected_network_type_for_data_usage_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case -1070977254:
                if (name.equals("HiddenHomeCards")) {
                    return m33652j0(basePrefsAdapter, name, view);
                }
                return false;
            case -876440325:
                if (name.equals("PrivateBrowserOnboardingShouldBeShown")) {
                    return m33607Y(basePrefsAdapter, "private_browser_onboarding_should_be_shown", view.mo13969g(name));
                }
                return false;
            case -405346138:
                if (name.equals("ForeverDismissedHttpsFilteringSnackbar")) {
                    return m33607Y(basePrefsAdapter, "forever_dismissed_https_filtering_snackbar", view.mo13969g(name));
                }
                return false;
            case -105624848:
                if (!name.equals("SelectedSortedByForApplicationsOnCompanyStatisticsScreen")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                if (!(strMo13978p5 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L2 = m33598L(strMo13978p5);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L2 != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L2.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl5 = new StorageKeyImpl("selected_sorted_by_for_applications_on_company_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl5, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl5);
            case 111639402:
                if (name.equals("WhatsNewDialogShownLastVersion")) {
                    return m33644y0(basePrefsAdapter, "whats_new_dialog_shown_last_version", view.mo13978p(name));
                }
                return false;
            case 226787640:
                if (name.equals("ShowDeveloperToolsOnHomeScreen")) {
                    return m33607Y(basePrefsAdapter, "show_developer_tools_on_home_screen", view.mo13969g(name));
                }
                return false;
            case 302075354:
                if (!name.equals("SelectedStatisticsSortedByForApplications")) {
                    return false;
                }
                String strMo13978p6 = view.mo13978p(name);
                if (!(strMo13978p6 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L3 = m33598L(strMo13978p6);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L3 != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L3.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl6 = new StorageKeyImpl("selected_statistics_sorted_by_for_applications");
                basePrefsAdapter.mo9398t(storageKeyImpl6, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl6);
            case 384945284:
                if (!name.equals("SelectedStatisticsSortedByForCompanies")) {
                    return false;
                }
                String strMo13978p7 = view.mo13978p(name);
                if (!(strMo13978p7 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L4 = m33598L(strMo13978p7);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L4 != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L4.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl7 = new StorageKeyImpl("selected_statistics_sorted_by_for_companies");
                basePrefsAdapter.mo9398t(storageKeyImpl7, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl7);
            case 498521688:
                if (!name.equals("SelectedSortedByForDomainsOnCompanyStatisticsScreen")) {
                    return false;
                }
                String strMo13978p8 = view.mo13978p(name);
                if (!(strMo13978p8 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L5 = m33598L(strMo13978p8);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L5 != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L5.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl8 = new StorageKeyImpl("selected_sorted_by_for_domains_on_company_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl8, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl8);
            case 506030805:
                if (name.equals("ExitDialogShouldBeShown")) {
                    return m33607Y(basePrefsAdapter, "exit_dialog_should_be_shown", view.mo13969g(name));
                }
                return false;
            case 1530175078:
                if (name.equals("PrivateBrowserCardShouldBeShown")) {
                    return m33607Y(basePrefsAdapter, "private_browser_card_should_be_shown", view.mo13969g(name));
                }
                return false;
            case 1926977582:
                if (!name.equals("SelectedNetworkTypeForRequestsOnStatisticsScreen")) {
                    return false;
                }
                String strMo13978p9 = view.mo13978p(name);
                if (!(strMo13978p9 instanceof String)) {
                    return false;
                }
                NetworkTypeForUI_N93_3707ec4543 networkTypeForUI_N93_3707ec4543M33600O4 = m33600O(strMo13978p9);
                numValueOf = networkTypeForUI_N93_3707ec4543M33600O4 != null ? Integer.valueOf(networkTypeForUI_N93_3707ec4543M33600O4.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl9 = new StorageKeyImpl("selected_network_type_for_requests_on_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl9, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl9);
            case 2131370891:
                if (!name.equals("SelectedSortedByOnAllDomainsStatisticsScreen")) {
                    return false;
                }
                String strMo13978p10 = view.mo13978p(name);
                if (!(strMo13978p10 instanceof String)) {
                    return false;
                }
                GroupedStatisticsSortedBy_N93_3707ec4543 groupedStatisticsSortedBy_N93_3707ec4543M33598L6 = m33598L(strMo13978p10);
                numValueOf = groupedStatisticsSortedBy_N93_3707ec4543M33598L6 != null ? Integer.valueOf(groupedStatisticsSortedBy_N93_3707ec4543M33598L6.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl10 = new StorageKeyImpl("selected_sorted_by_on_all_domains_statistics_screen");
                basePrefsAdapter.mo9398t(storageKeyImpl10, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl10);
            case 2141713389:
                if (!name.equals("SelectedStatisticsDatePeriod")) {
                    return false;
                }
                String strMo13978p11 = view.mo13978p(name);
                if (!(strMo13978p11 instanceof String)) {
                    return false;
                }
                DatePeriod_N93_3707ec4543 datePeriod_N93_3707ec4543M33594H = m33594H(strMo13978p11);
                numValueOf = datePeriod_N93_3707ec4543M33594H != null ? Integer.valueOf(datePeriod_N93_3707ec4543M33594H.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl11 = new StorageKeyImpl("selected_statistics_date_period");
                basePrefsAdapter.mo9398t(storageKeyImpl11, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl11);
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public final boolean m33585C0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "UserscriptsEnabled")) {
            return m33607Y(basePrefsAdapter, "userscripts_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "Userscripts")) {
            List listMo13975m = view.mo13975m(name, V.f36378e);
            List<UserscriptJsonDto_N93_3707ec4543> list = null;
            List<UserscriptJsonDto_N93_3707ec4543> listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            if (listM28211i0 != null) {
                m33587D0(storageFsAdapter, basePrefsAdapter, listM28211i0);
                list = listM28211i0;
            }
            if (list != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    private final void m33587D0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<UserscriptJsonDto_N93_3707ec4543> userscriptsJsonDto) {
        String name;
        String pathToSource;
        String pathToJsonMeta;
        Boolean enabled;
        ArrayList arrayList = new ArrayList();
        for (UserscriptJsonDto_N93_3707ec4543 userscriptJsonDto_N93_3707ec4543 : userscriptsJsonDto) {
            UserscriptMeta_N93_3707ec4543 meta = userscriptJsonDto_N93_3707ec4543.getMeta();
            if (meta != null && (name = meta.getName()) != null && (pathToSource = userscriptJsonDto_N93_3707ec4543.getPathToSource()) != null && (pathToJsonMeta = userscriptJsonDto_N93_3707ec4543.getPathToJsonMeta()) != null && (enabled = meta.getEnabled()) != null) {
                String url = meta.getUrl();
                Long lastTimeDownloaded = meta.getLastTimeDownloaded();
                long jLongValue = lastTimeDownloaded != null ? lastTimeDownloaded.longValue() : 0L;
                StorageFileLayout_N93_3707ec4543 storageFileLayout_N93_3707ec4543 = StorageFileLayout_N93_3707ec4543.f6317a;
                String strM7418c = storageFileLayout_N93_3707ec4543.m7418c(pathToJsonMeta);
                String strM7418c2 = storageFileLayout_N93_3707ec4543.m7418c(pathToSource);
                String strM7419d = storageFileLayout_N93_3707ec4543.m7419d(strM7418c);
                String strM7420e = storageFileLayout_N93_3707ec4543.m7420e(strM7418c2);
                if (m33611c0(storageFsAdapter, pathToJsonMeta, strM7419d) && m33611c0(storageFsAdapter, pathToSource, strM7420e)) {
                    arrayList.add(new UserscriptInfo_N93_3707ec4543(name, url, enabled, strM7418c2, strM7418c, Long.valueOf(jLongValue)));
                }
            }
        }
        if (userscriptsJsonDto.isEmpty()) {
            m33644y0(basePrefsAdapter, "userscript_infos", "[]");
        } else {
            List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
            m33625o0(basePrefsAdapter, "userscript_infos", list != null ? new ListSerializer(list) : null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: E */
    private final AutoUpdatePeriod_N93_3707ec4543 m33588E(String string) {
        switch (string.hashCode()) {
            case -841968682:
                if (string.equals("TwelveHours")) {
                    return AutoUpdatePeriod_N93_3707ec4543.TwelveHours;
                }
                return null;
            case 68476:
                if (string.equals("Day")) {
                    return AutoUpdatePeriod_N93_3707ec4543.Day;
                }
                return null;
            case 2255364:
                if (string.equals("Hour")) {
                    return AutoUpdatePeriod_N93_3707ec4543.Hour;
                }
                return null;
            case 752400547:
                if (string.equals("TwoDays")) {
                    return AutoUpdatePeriod_N93_3707ec4543.TwoDays;
                }
                return null;
            case 828390253:
                if (string.equals("SixHours")) {
                    return AutoUpdatePeriod_N93_3707ec4543.SixHours;
                }
                return null;
            case 897966129:
                if (string.equals("ThreeHours")) {
                    return AutoUpdatePeriod_N93_3707ec4543.ThreeHours;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    private final void m33589E0(Manifest_V2 manifest, PreferencesAdapter basePrefsAdapter) {
        if (manifest == null) {
            f36350p.warn("Manifest has not been parsed but should be");
        } else if (manifest.getId() == null) {
            f36350p.warn("Manifest doesn't contain ID but should");
        } else {
            basePrefsAdapter.mo9398t(new StorageKeyImpl("point_id"), Integer.valueOf(getPoint().getId()));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: F */
    private final BlockingMode_N93_3707ec4543 m33590F(String string) {
        switch (string.hashCode()) {
            case -429709356:
                if (string.equals("ADDRESS")) {
                    return BlockingMode_N93_3707ec4543.ADDRESS;
                }
                return null;
            case 1313264398:
                if (string.equals("NXDOMAIN")) {
                    return BlockingMode_N93_3707ec4543.NXDOMAIN;
                }
                return null;
            case 1743775404:
                if (string.equals("UNSPECIFIED_ADDRESS")) {
                    return BlockingMode_N93_3707ec4543.UNSPECIFIED_ADDRESS;
                }
                return null;
            case 1803529904:
                if (string.equals("REFUSED")) {
                    return BlockingMode_N93_3707ec4543.REFUSED;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: F0 */
    public final boolean m33591F0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -1726071238:
                if (name.equals("VpnMtu")) {
                    return m33620l0(basePrefsAdapter, "mtu", view.mo13964b(name));
                }
                return false;
            case -932968223:
                if (name.equals("VpnAutoPauseVpn")) {
                    return m33607Y(basePrefsAdapter, "vpn_auto_pause", view.mo13969g(name));
                }
                return false;
            case -723014803:
                if (name.equals("VpnWritePcap")) {
                    return m33607Y(basePrefsAdapter, "write_pcap", view.mo13969g(name));
                }
                return false;
            case -134703504:
                if (name.equals("VpnIncludeGateway")) {
                    return m33607Y(basePrefsAdapter, "include_gateway", view.mo13969g(name));
                }
                return false;
            case 307141508:
                if (name.equals("VpnForceIPv4DefaultRoute")) {
                    return m33607Y(basePrefsAdapter, "force_ipv4_default_route", view.mo13969g(name));
                }
                return false;
            case 657308277:
                if (name.equals("VpnForceIPv4ComplexRoute")) {
                    return m33607Y(basePrefsAdapter, "force_ipv4_complex_route", view.mo13969g(name));
                }
                return false;
            case 1029500569:
                if (name.equals("VpnIpv6Address")) {
                    return m33644y0(basePrefsAdapter, "ipv6_address", view.mo13978p(name));
                }
                return false;
            case 1838847195:
                if (name.equals("VpnIpv4Address")) {
                    return m33644y0(basePrefsAdapter, "ipv4_address", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: G */
    private final ClientHelloSplitStrategy_N93_9cf44d868c m33592G(String string) {
        switch (string.hashCode()) {
            case -1813962579:
                if (string.equals("SniEnd")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.SniEnd;
                }
                return null;
            case -256157565:
                if (string.equals("SniMiddle")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.SniMiddle;
                }
                return null;
            case -120101967:
                if (string.equals("SniRandom")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.SniRandom;
                }
                return null;
            case 67893076:
                if (string.equals("Fixed")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.Fixed;
                }
                return null;
            case 551792564:
                if (string.equals("SniStart")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.SniStart;
                }
                return null;
            case 1310089267:
                if (string.equals("TcpFixed")) {
                    return ClientHelloSplitStrategy_N93_9cf44d868c.TcpFixed;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: G0 */
    private final JsonSerializable2 m33593G0(List<String> list) {
        return new W(list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: H */
    private final DatePeriod_N93_3707ec4543 m33594H(String string) {
        switch (string.hashCode()) {
            case -1394683958:
                if (string.equals("LastWeek")) {
                    return DatePeriod_N93_3707ec4543.LastWeek;
                }
                return null;
            case -294458006:
                if (string.equals("LastMonth")) {
                    return DatePeriod_N93_3707ec4543.LastMonth;
                }
                return null;
            case 80981793:
                if (string.equals("Today")) {
                    return DatePeriod_N93_3707ec4543.Today;
                }
                return null;
            case 752492526:
                if (string.equals("AllTime")) {
                    return DatePeriod_N93_3707ec4543.AllTime;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: I */
    private final DnsBootstrapUpstreamsType_N93_3707ec4543 m33595I(String string) {
        if (Intrinsics3.m34262b(string, "Automatic")) {
            return DnsBootstrapUpstreamsType_N93_3707ec4543.Automatic;
        }
        if (Intrinsics3.m34262b(string, "CustomDns")) {
            return DnsBootstrapUpstreamsType_N93_3707ec4543.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    private final DnsFallbackUpstreamsType_N93_3707ec4543 m33596J(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -679469096) {
            if (iHashCode != -617328117) {
                if (iHashCode == 2433880 && string.equals("None")) {
                    return DnsFallbackUpstreamsType_N93_3707ec4543.None;
                }
            } else if (string.equals("Automatic")) {
                return DnsFallbackUpstreamsType_N93_3707ec4543.Automatic;
            }
        } else if (string.equals("CustomDns")) {
            return DnsFallbackUpstreamsType_N93_3707ec4543.CustomDns;
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    private final FilterSecureDnsType_N93_3707ec4543 m33597K(String string) {
        if (Intrinsics3.m34262b(string, "FilterOnTheFly")) {
            return FilterSecureDnsType_N93_3707ec4543.FilterOnTheFly;
        }
        if (Intrinsics3.m34262b(string, "RedirectToDnsProxy")) {
            return FilterSecureDnsType_N93_3707ec4543.RedirectToDnsProxy;
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    private final GroupedStatisticsSortedBy_N93_3707ec4543 m33598L(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -2063502841) {
            if (iHashCode != -1017545527) {
                if (iHashCode == 1212280587 && string.equals("MostRequested")) {
                    return GroupedStatisticsSortedBy_N93_3707ec4543.MostRequested;
                }
            } else if (string.equals("MostBlocked")) {
                return GroupedStatisticsSortedBy_N93_3707ec4543.MostBlocked;
            }
        } else if (string.equals("MostTracked")) {
            return GroupedStatisticsSortedBy_N93_3707ec4543.MostTracked;
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    private final HttpsFilteringMode_N93_3707ec4543 m33599M(String string) {
        if (Intrinsics3.m34262b(string, "AllExceptDomainsFromList")) {
            return HttpsFilteringMode_N93_3707ec4543.AllExceptDomainsFromList;
        }
        if (Intrinsics3.m34262b(string, "OnlyDomainsFromList")) {
            return HttpsFilteringMode_N93_3707ec4543.OnlyDomainsFromList;
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    private final NetworkTypeForUI_N93_3707ec4543 m33600O(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -851952246) {
            if (iHashCode != 65996) {
                if (iHashCode == 2694997 && string.equals("WiFi")) {
                    return NetworkTypeForUI_N93_3707ec4543.WiFi;
                }
            } else if (string.equals("Any")) {
                return NetworkTypeForUI_N93_3707ec4543.Any;
            }
        } else if (string.equals("Cellular")) {
            return NetworkTypeForUI_N93_3707ec4543.Cellular;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    private final RoutingMode_N93_3707ec4543 m33601Q(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -643608097) {
            if (iHashCode != 1343456808) {
                if (iHashCode == 1965431209 && string.equals("LocalVpn")) {
                    return RoutingMode_N93_3707ec4543.LocalVpn;
                }
            } else if (string.equals("ManualProxy")) {
                return RoutingMode_N93_3707ec4543.ManualProxy;
            }
        } else if (string.equals("AutoProxy")) {
            return RoutingMode_N93_3707ec4543.AutoProxy;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: R */
    private final SearchEngine_N93_3707ec4543 m33602R(String string) {
        switch (string.hashCode()) {
            case -1654014959:
                if (string.equals("Yandex")) {
                    return SearchEngine_N93_3707ec4543.Yandex;
                }
                return null;
            case 2070624:
                if (string.equals("Bing")) {
                    return SearchEngine_N93_3707ec4543.Bing;
                }
                return null;
            case 63946235:
                if (string.equals("Baidu")) {
                    return SearchEngine_N93_3707ec4543.Baidu;
                }
                return null;
            case 85186592:
                if (string.equals("Yahoo")) {
                    return SearchEngine_N93_3707ec4543.Yahoo;
                }
                return null;
            case 1774242234:
                if (string.equals("DuckDuckGo")) {
                    return SearchEngine_N93_3707ec4543.DuckDuckGo;
                }
                return null;
            case 2138589785:
                if (string.equals("Google")) {
                    return SearchEngine_N93_3707ec4543.Google;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: S */
    private final EnumC1136K m33603S(String string) {
        switch (string.hashCode()) {
            case -1803461041:
                if (string.equals("System")) {
                    return EnumC1136K.System;
                }
                return null;
            case 2122646:
                if (string.equals("Dark")) {
                    return EnumC1136K.Dark;
                }
                return null;
            case 73417974:
                if (string.equals("Light")) {
                    return EnumC1136K.Light;
                }
                return null;
            case 657699568:
                if (string.equals("SystemDynamic")) {
                    return EnumC1136K.SystemDynamic;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: T */
    private final UpdateChannel_N93_3707ec4543 m33604T(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -1539719193) {
            if (iHashCode != -684760187) {
                if (iHashCode == 2066960 && string.equals("Beta")) {
                    return UpdateChannel_N93_3707ec4543.Beta;
                }
            } else if (string.equals("Nightly")) {
                return UpdateChannel_N93_3707ec4543.Nightly;
            }
        } else if (string.equals("Release")) {
            return UpdateChannel_N93_3707ec4543.Release;
        }
        return null;
    }

    /* JADX INFO: renamed from: U */
    private final void m33605U(InterfaceC9676g adapterFactory, InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String json) {
        this.jsonSerializer.mo13516a(json, new C11939f(basePrefsAdapter, adapterFactory, storageFsAdapter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final boolean m33606X(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "AutomationEnabled")) {
            return m33607Y(basePrefsAdapter, "automation_enabled", view.mo13969g(name));
        }
        if (Intrinsics3.m34262b(name, "AutomationPinCode")) {
            return m33644y0(basePrefsAdapter, "automation_pin_code", view.mo13978p(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    private final boolean m33607Y(PreferencesAdapter preferencesAdapter, String str, Boolean bool) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9391m(storageKeyImpl, bool);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final boolean m33608Z(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listM28211i0;
        if (!Intrinsics3.m34262b(name, "ShownNotificationUniqueIds")) {
            return false;
        }
        List listMo13975m = view.mo13975m(name, C11941h.f36393e);
        return m33646z0(basePrefsAdapter, "shown_app_conflict_notifications", (listMo13975m == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) ? null : _Collections.m28202d1(listM28211i0));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX INFO: renamed from: a0 */
    private final void m33609a0(PreferencesAdapter basePrefsAdapter, InterfaceC9494c storageFsAdapter, List<DnsFilterJsonDto_N93_3707ec4543> dnsFiltersJsonDto) {
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = dnsFiltersJsonDto.iterator();
        while (it2.hasNext()) {
            DnsFilterJsonDto_N93_3707ec4543 dnsFilterJsonDto_N93_3707ec4543 = (DnsFilterJsonDto_N93_3707ec4543) it2.next();
            DnsFilterMetaJsonDto_N93_3707ec4543 meta = dnsFilterJsonDto_N93_3707ec4543.getMeta();
            if (meta == null) {
                it = it2;
            } else {
                int id = meta.getId();
                int displayOrder = meta.getDisplayOrder();
                String name = meta.getName();
                if (name == null) {
                    it = it2;
                } else {
                    String description = meta.getDescription();
                    String version = meta.getVersion();
                    FilterGroup_N93_3707ec4543 group = meta.getGroup();
                    if (group == null) {
                        group = FilterGroup_N93_3707ec4543.Custom;
                    }
                    FilterGroup_N93_3707ec4543 filterGroup_N93_3707ec4543 = group;
                    String subscriptionUrl = meta.getSubscriptionUrl();
                    String homepage = meta.getHomepage();
                    List<FilterTag_N93_3707ec4543> listM7444k = meta.m7444k();
                    Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                    Boolean enabled = meta.getEnabled();
                    if (enabled != null) {
                        Integer rulesCount = meta.getRulesCount();
                        int iIntValue = rulesCount != null ? rulesCount.intValue() : 0;
                        it = it2;
                        arrayList.add(new Filter_N93_3707ec4543(id, displayOrder, name, description, version, filterGroup_N93_3707ec4543, subscriptionUrl, homepage, listM7444k, lastTimeDownloaded));
                        arrayList2.add(new DnsFilterMeta_N93_3707ec4543(Integer.valueOf(id), enabled, Integer.valueOf(iIntValue)));
                        String relativePathToFilteringRules = dnsFilterJsonDto_N93_3707ec4543.getRelativePathToFilteringRules();
                        if (relativePathToFilteringRules != null) {
                            map.put(Integer.valueOf(id), relativePathToFilteringRules);
                        }
                    } else {
                        it = it2;
                    }
                }
            }
            it2 = it;
        }
        for (Map.Entry entry : map.entrySet()) {
            m33611c0(storageFsAdapter, (String) entry.getValue(), StorageFileLayout_N93_3707ec4543.f6317a.m7416a(((Number) entry.getKey()).intValue()));
        }
        if (arrayList.isEmpty()) {
            m33650V(basePrefsAdapter, StorageKey_N93_3707ec4543.DnsFiltersList, Collections4.m28624m());
            m33650V(basePrefsAdapter, StorageKey_N93_3707ec4543.DnsFiltersMeta, Collections4.m28624m());
            return;
        }
        StorageKey_N93_3707ec4543 storageKey_N93_3707ec4543 = StorageKey_N93_3707ec4543.DnsFiltersList;
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33653n0(basePrefsAdapter, storageKey_N93_3707ec4543, list != null ? new ListSerializer(list) : null);
        StorageKey_N93_3707ec4543 storageKey_N93_3707ec4544 = StorageKey_N93_3707ec4543.DnsFiltersMeta;
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33653n0(basePrefsAdapter, storageKey_N93_3707ec4544, list2 != null ? new ListSerializer(list2) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b0 */
    public final boolean m33610b0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Map map;
        List listMo13975m;
        List listM28211i0;
        List<DnsFilterJsonDto_N93_3707ec4543> listM28194Z0;
        switch (name.hashCode()) {
            case -1950346284:
                if (!name.equals("FilterSecureDnsType")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                FilterSecureDnsType_N93_3707ec4543 filterSecureDnsType_N93_3707ec4543M33597K = m33597K(strMo13978p);
                Integer numValueOf = filterSecureDnsType_N93_3707ec4543M33597K != null ? Integer.valueOf(filterSecureDnsType_N93_3707ec4543M33597K.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("filter_secure_dns_type");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -1833960146:
                if (name.equals("UseSystemDnsResolverForAutomaticDns")) {
                    return m33607Y(basePrefsAdapter, "dns_use_system_dns_resolver_for_automatic_dns", view.mo13969g(name));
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
                DnsBootstrapUpstreamsType_N93_3707ec4543 dnsBootstrapUpstreamsType_N93_3707ec4543M33595I = m33595I(strMo13978p2);
                Integer numValueOf2 = dnsBootstrapUpstreamsType_N93_3707ec4543M33595I != null ? Integer.valueOf(dnsBootstrapUpstreamsType_N93_3707ec4543M33595I.getCode()) : null;
                if (numValueOf2 == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl2 = new StorageKeyImpl("dns_bootstrap_upstreams_type");
                basePrefsAdapter.mo9398t(storageKeyImpl2, numValueOf2);
                return basePrefsAdapter.mo9390l(storageKeyImpl2);
            case -1411029174:
                if (!name.equals("BootstrapUpstreams")) {
                    return false;
                }
                List listMo13975m2 = view.mo13975m(name, C11942i.f36394e);
                return m33647A0(basePrefsAdapter, "dns_bootstrap_upstreams", listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
            case -1204975513:
                if (name.equals("FilterSecureDnsEnabled")) {
                    return m33607Y(basePrefsAdapter, "filter_secure_dns_enabled", view.mo13969g(name));
                }
                return false;
            case -1135967391:
                if (name.equals("BlockedResponseTtlSecs")) {
                    return m33631r0(basePrefsAdapter, "dns_blocked_response_ttl_secs", view.mo13963a(name));
                }
                return false;
            case -1102267548:
                if (name.equals("DetectSearchDomains")) {
                    return m33607Y(basePrefsAdapter, "dns_detect_search_domains", view.mo13969g(name));
                }
                return false;
            case -966908437:
                if (name.equals("CustomBlockingIpv4")) {
                    return m33644y0(basePrefsAdapter, "dns_custom_blocking_ipv4", view.mo13978p(name));
                }
                return false;
            case -966908435:
                if (name.equals("CustomBlockingIpv6")) {
                    return m33644y0(basePrefsAdapter, "dns_custom_blocking_ipv6", view.mo13978p(name));
                }
                return false;
            case -900058323:
                if (!name.equals("OutboundProxyDnsUpstreams")) {
                    return false;
                }
                List listMo13975m3 = view.mo13975m(name, C11949p.f36401e);
                return m33647A0(basePrefsAdapter, "dns_outbound_proxy_upstreams", listMo13975m3 != null ? _Collections.m28211i0(listMo13975m3) : null);
            case -725490054:
                if (name.equals("PostQuantumCryptographyEnabled")) {
                    return m33607Y(basePrefsAdapter, "post_quantum_cryptography_enabled", view.mo13969g(name));
                }
                return false;
            case -697922671:
                if (name.equals("PreferredServersByUser") && (map = (Map) view.mo13979q(name, PrimitiveValueMapDeserializer.INSTANCE.m15537c())) != null) {
                    return m33625o0(basePrefsAdapter, "preferred_servers_by_user", new PrimitiveValueMapSerializer(map));
                }
                return false;
            case -578398954:
                if (!name.equals("FallbackUpstreams")) {
                    return false;
                }
                List listMo13975m4 = view.mo13975m(name, C11950q.f36402e);
                return m33647A0(basePrefsAdapter, "dns_fallback_upstreams", listMo13975m4 != null ? _Collections.m28211i0(listMo13975m4) : null);
            case -569887324:
                if (!name.equals("HostsRulesBlockingMode")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                if (!(strMo13978p3 instanceof String)) {
                    return false;
                }
                BlockingMode_N93_3707ec4543 blockingMode_N93_3707ec4543M33590F = m33590F(strMo13978p3);
                Integer numValueOf3 = blockingMode_N93_3707ec4543M33590F != null ? Integer.valueOf(blockingMode_N93_3707ec4543M33590F.getCode()) : null;
                if (numValueOf3 == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("dns_hosts_rules_blocking_type");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf3);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case -494443329:
                if (!name.equals("CustomServers")) {
                    return false;
                }
                List listMo13975m5 = view.mo13975m(name, C11948o.f36400e);
                return m33651W(basePrefsAdapter, "dns_custom_servers", listMo13975m5 != null ? _Collections.m28211i0(listMo13975m5) : null);
            case -399191859:
                if (name.equals("DnsTryHttp3ForDoH")) {
                    return m33607Y(basePrefsAdapter, "try_http_3_for_doh", view.mo13969g(name));
                }
                return false;
            case -79086618:
                if (name.equals("DnsBlockEch")) {
                    return m33607Y(basePrefsAdapter, "dns_block_ech", view.mo13969g(name));
                }
                return false;
            case 122916850:
                if (name.equals("RequestTimeout")) {
                    return m33631r0(basePrefsAdapter, "dns_request_timeout", view.mo13963a(name));
                }
                return false;
            case 204817305:
                if (name.equals("SelectedServerId")) {
                    return m33620l0(basePrefsAdapter, "selected_dns_server_id", view.mo13964b(name));
                }
                return false;
            case 417669018:
                if (name.equals("DnsCacheSize")) {
                    return m33631r0(basePrefsAdapter, "dns_cache_size", view.mo13963a(name));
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
                BlockingMode_N93_3707ec4543 blockingMode_N93_3707ec4543M33590F2 = m33590F(strMo13978p4);
                Integer numValueOf4 = blockingMode_N93_3707ec4543M33590F2 != null ? Integer.valueOf(blockingMode_N93_3707ec4543M33590F2.getCode()) : null;
                if (numValueOf4 == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("dns_ad_blocking_rules_blocking_type");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf4);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case 541220049:
                if (name.equals("DnsEnableServfailOnUpstreamsFailure")) {
                    return m33607Y(basePrefsAdapter, "enable_servfail_on_upstreams_failure", view.mo13969g(name));
                }
                return false;
            case 653609677:
                if (!name.equals("FallbackDomains")) {
                    return false;
                }
                List listMo13975m6 = view.mo13975m(name, C11943j.f36395e);
                return m33647A0(basePrefsAdapter, "dns_fallback_domains", listMo13975m6 != null ? _Collections.m28211i0(listMo13975m6) : null);
            case 680382554:
                if (name.equals("DnsUserFiltersEnabled")) {
                    return m33607Y(basePrefsAdapter, "dns_user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 844904926:
                if (name.equals("SelectedServer")) {
                    return m33620l0(basePrefsAdapter, "selected_dns_server_id", (Integer) view.mo13973k(name, C11947n.f36399e));
                }
                return false;
            case 1045458521:
                if (name.equals("DnsIgnoreUnavailableProxy")) {
                    return m33607Y(basePrefsAdapter, "dns_ignore_unavailable_outbound_proxy", view.mo13969g(name));
                }
                return false;
            case 1197948320:
                if (name.equals("DnsFilteringEnabled")) {
                    return m33607Y(basePrefsAdapter, "dns_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case 1405309627:
                if (name.equals("DnsEnableFallbackForNonFallbackDomains")) {
                    return m33607Y(basePrefsAdapter, "enable_fallback_for_non_fallback_domains", view.mo13969g(name));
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
                DnsFallbackUpstreamsType_N93_3707ec4543 dnsFallbackUpstreamsType_N93_3707ec4543M33596J = m33596J(strMo13978p5);
                Integer numValueOf5 = dnsFallbackUpstreamsType_N93_3707ec4543M33596J != null ? Integer.valueOf(dnsFallbackUpstreamsType_N93_3707ec4543M33596J.getCode()) : null;
                if (numValueOf5 == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl5 = new StorageKeyImpl("dns_fallback_upstreams_type");
                basePrefsAdapter.mo9398t(storageKeyImpl5, numValueOf5);
                return basePrefsAdapter.mo9390l(storageKeyImpl5);
            case 1531300551:
                if (!name.equals("DnsDisabledUserRules")) {
                    return false;
                }
                List listMo13975m7 = view.mo13975m(name, C11945l.f36397e);
                return m33647A0(basePrefsAdapter, "disabled_dns_user_rules", listMo13975m7 != null ? _Collections.m28211i0(listMo13975m7) : null);
            case 1811678380:
                if (name.equals("DnsModuleEnabled")) {
                    return m33607Y(basePrefsAdapter, "dns_enabled", view.mo13969g(name));
                }
                return false;
            case 1861950196:
                if (!name.equals("DnsAllUserRules")) {
                    return false;
                }
                List listMo13975m8 = view.mo13975m(name, C11944k.f36396e);
                return m33647A0(basePrefsAdapter, "dns_user_rules", listMo13975m8 != null ? _Collections.m28211i0(listMo13975m8) : null);
            case 1935286962:
                if (!name.equals("DnsFilters") || (listMo13975m = view.mo13975m(name, C11946m.f36398e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i0)) == null) {
                    return false;
                }
                m33609a0(basePrefsAdapter, storageFsAdapter, listM28194Z0);
                return true;
            case 2135564549:
                if (name.equals("DnsEnableUpstreamsValidation")) {
                    return m33607Y(basePrefsAdapter, "enable_upstreams_validation", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: c0 */
    private final boolean m33611c0(InterfaceC9494c storageFsAdapter, String zipPath, String storagePath) {
        String strM33709k = m33709k(zipPath);
        if (strM33709k == null) {
            return false;
        }
        m33259d(storagePath, strM33709k, storageFsAdapter);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final boolean m33612d0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (((Unit) view.mo13973k(name, new C11951r(linkedHashMap))) == null) {
            return false;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1348367499) {
            if (name.equals("TrafficFilteringPermissionsList")) {
                return m33654t0(basePrefsAdapter, InterfaceC11935b.c.f36382a, linkedHashMap);
            }
            return false;
        }
        if (iHashCode == 459374691) {
            if (name.equals("HttpsFilteringPermissionsList")) {
                return m33654t0(basePrefsAdapter, InterfaceC11935b.C11602b.f36381a, linkedHashMap);
            }
            return false;
        }
        if (iHashCode == 1370105482 && name.equals("AdBlockingPermissionsList")) {
            return m33654t0(basePrefsAdapter, InterfaceC11935b.a.f36380a, linkedHashMap);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final boolean m33613e0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        boolean zM33614f0 = m33614f0(storageFsAdapter, basePrefsAdapter, name, view);
        return !zM33614f0 ? m33615g0(basePrefsAdapter, name, view) : zM33614f0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f0 */
    private final boolean m33614f0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m;
        List listM28211i0;
        List<FilterJsonDto_N93_3707ec4543> listM28194Z0;
        List listMo13975m2;
        List listM28211i1;
        List<FilterJsonDto_N93_3707ec4543> listM28194Z1;
        switch (name.hashCode()) {
            case -1663608157:
                if (name.equals("SelfDestructingThirdPartyCookie")) {
                    return m33607Y(basePrefsAdapter, "self_destructing_third_party_cookie", view.mo13969g(name));
                }
                return false;
            case -1612867189:
                if (name.equals("HideIpAddress")) {
                    return m33607Y(basePrefsAdapter, "hide_ip_address", view.mo13969g(name));
                }
                return false;
            case -1393523620:
                if (name.equals("CustomReferer")) {
                    return m33644y0(basePrefsAdapter, "custom_referer", view.mo13978p(name));
                }
                return false;
            case -1379045936:
                if (!name.equals("AnnoyancesAndSocialFilters")) {
                    return false;
                }
                if (basePrefsAdapter.mo9392n(StorageKey_N93_3707ec4543.FiltersList, null) != null && basePrefsAdapter.mo9392n(StorageKey_N93_3707ec4543.FiltersMeta, null) != null) {
                    view = null;
                }
                if (view == null || (listMo13975m = view.mo13975m(name, C11953t.f36405e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null || (listM28194Z0 = _Collections.m28194Z0(listM28211i0)) == null) {
                    return false;
                }
                m33616h0(storageFsAdapter, basePrefsAdapter, listM28194Z0);
                return true;
            case -1265279657:
                if (name.equals("FirstPartyCookieValue")) {
                    return m33620l0(basePrefsAdapter, "first_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case -1043668225:
                if (name.equals("LanguageSpecificAdBlockingEnabled")) {
                    return m33607Y(basePrefsAdapter, "language_specific_ad_blocking", view.mo13969g(name));
                }
                return false;
            case -882182084:
                if (name.equals("CustomIpAddress")) {
                    return m33644y0(basePrefsAdapter, "custom_ip_address", view.mo13978p(name));
                }
                return false;
            case -81652294:
                if (name.equals("SelfDestructingFirstPartyCookie")) {
                    return m33607Y(basePrefsAdapter, "self_destructing_first_party_cookie", view.mo13969g(name));
                }
                return false;
            case 480831379:
                if (name.equals("AnnoyancesBlockingEnabled")) {
                    return m33607Y(basePrefsAdapter, "annoyances_enabled", view.mo13969g(name));
                }
                return false;
            case 810105819:
                if (!name.equals("Filters") || (listMo13975m2 = view.mo13975m(name, C11952s.f36404e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null || (listM28194Z1 = _Collections.m28194Z0(listM28211i1)) == null) {
                    return false;
                }
                m33616h0(storageFsAdapter, basePrefsAdapter, listM28194Z1);
                return true;
            case 839785282:
                if (name.equals("BlockLocation")) {
                    return m33607Y(basePrefsAdapter, "block_location", view.mo13969g(name));
                }
                return false;
            case 1359497912:
                if (name.equals("HideUserAgent")) {
                    return m33607Y(basePrefsAdapter, "hide_user_agent", view.mo13969g(name));
                }
                return false;
            case 1656767113:
                if (name.equals("AdBlockingEnabled")) {
                    return m33607Y(basePrefsAdapter, "ad_blocking_enabled", view.mo13969g(name));
                }
                return false;
            case 1679868922:
                if (name.equals("BrowsingSecurityEnabled")) {
                    return m33607Y(basePrefsAdapter, "browsing_security_enabled", view.mo13969g(name));
                }
                return false;
            case 1854662715:
                if (name.equals("StealthModeEnabled")) {
                    return m33607Y(basePrefsAdapter, "stealth_mode_enabled", view.mo13969g(name));
                }
                return false;
            case 1882309362:
                if (name.equals("HideRefererFromThirdParties")) {
                    return m33607Y(basePrefsAdapter, "hide_referer_from_third_parties", view.mo13969g(name));
                }
                return false;
            case 1931723278:
                if (name.equals("ThirdPartyCookieValue")) {
                    return m33620l0(basePrefsAdapter, "third_party_cookie_value", view.mo13964b(name));
                }
                return false;
            case 2090183017:
                if (name.equals("CustomUserAgent")) {
                    return m33644y0(basePrefsAdapter, "custom_user_agent", view.mo13978p(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g0 */
    private final boolean m33615g0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -1935559206:
                if (name.equals("AllowListEnabled")) {
                    return m33607Y(basePrefsAdapter, "allow_list_enabled", view.mo13969g(name));
                }
                return false;
            case -1898873786:
                if (!name.equals("ClientHelloSplitStrategy")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                ClientHelloSplitStrategy_N93_9cf44d868c clientHelloSplitStrategy_N93_9cf44d868cM33592G = m33592G(strMo13978p);
                Integer numValueOf = clientHelloSplitStrategy_N93_9cf44d868cM33592G != null ? Integer.valueOf(clientHelloSplitStrategy_N93_9cf44d868cM33592G.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("client_hello_split_strategy");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -1781848486:
                if (name.equals("WriteHar")) {
                    return m33607Y(basePrefsAdapter, "write_har", view.mo13969g(name));
                }
                return false;
            case -1642086086:
                if (name.equals("BlockWebRtc")) {
                    return m33607Y(basePrefsAdapter, "block_web_rtc", view.mo13969g(name));
                }
                return false;
            case -1567362140:
                if (name.equals("ProtectFromDpi")) {
                    return m33607Y(basePrefsAdapter, "protect_from_dpi", view.mo13969g(name));
                }
                return false;
            case -1545023773:
                if (name.equals("HttpSplitFragmentSize")) {
                    return m33620l0(basePrefsAdapter, "http_split_fragment_size", view.mo13964b(name));
                }
                return false;
            case -1375750985:
                if (name.equals("IncreaseFirstPacketSize")) {
                    return m33607Y(basePrefsAdapter, "increase_first_packet_size", view.mo13969g(name));
                }
                return false;
            case -1008458900:
                if (!name.equals("DisabledAllowListRules")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "disabled_allow_list_rules", strMo13978p2 != null ? StringsJVM.m8982E(strMo13978p2, "\\n", "\n", false, 4, null) : null);
            case -931911010:
                if (name.equals("ClientHelloSplitFragmentEnabled")) {
                    return m33607Y(basePrefsAdapter, "client_hello_split_fragment_enabled", view.mo13969g(name));
                }
                return false;
            case -808246413:
                if (name.equals("BlockPushApi")) {
                    return m33607Y(basePrefsAdapter, "block_push_api", view.mo13969g(name));
                }
                return false;
            case -602295978:
                if (name.equals("RemoveXClientDataHeader")) {
                    return m33607Y(basePrefsAdapter, "remove_x_client_data_header", view.mo13969g(name));
                }
                return false;
            case -455568495:
                if (name.equals("UserFiltersEnabled")) {
                    return m33607Y(basePrefsAdapter, "user_filter_enabled", view.mo13969g(name));
                }
                return false;
            case 265752977:
                if (!name.equals("AllAllowListRules")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "all_allow_list_rules", strMo13978p3 != null ? StringsJVM.m8982E(strMo13978p3, "\\n", "\n", false, 4, null) : null);
            case 613826002:
                if (name.equals("DisableCacheForThirdPartyRequests")) {
                    return m33607Y(basePrefsAdapter, "disable_cache_for_third_party_requests", view.mo13969g(name));
                }
                return false;
            case 663372976:
                if (!name.equals("DisabledUserRules")) {
                    return false;
                }
                List listMo13975m = view.mo13975m(name, C11955v.f36407e);
                return m33647A0(basePrefsAdapter, "disabled_user_filter_rules", listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
            case 1151390368:
                if (name.equals("SendDoNotTrackSignals")) {
                    return m33607Y(basePrefsAdapter, "send_do_not_track_signals", view.mo13969g(name));
                }
                return false;
            case 1398631983:
                if (name.equals("SplitDelayMs")) {
                    return m33620l0(basePrefsAdapter, "split_delay_ms", view.mo13964b(name));
                }
                return false;
            case 1535316654:
                if (name.equals("DisableThirdPartyRequestsAuthorization")) {
                    return m33607Y(basePrefsAdapter, "disable_third_party_requests_authorization", view.mo13969g(name));
                }
                return false;
            case 1586123627:
                if (!name.equals("AllUserRules")) {
                    return false;
                }
                List listMo13975m2 = view.mo13975m(name, C11954u.f36406e);
                return m33647A0(basePrefsAdapter, "all_user_filter_rules", listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
            case 1618153790:
                if (name.equals("HideSearchQuery")) {
                    return m33607Y(basePrefsAdapter, "hide_search_query", view.mo13969g(name));
                }
                return false;
            case 1820748095:
                if (name.equals("HttpSpaceJuggling")) {
                    return m33607Y(basePrefsAdapter, "http_space_juggling", view.mo13969g(name));
                }
                return false;
            case 1941215519:
                if (name.equals("HttpSplitFragmentEnabled")) {
                    return m33607Y(basePrefsAdapter, "http_split_fragment_enabled", view.mo13969g(name));
                }
                return false;
            case 2099496388:
                if (name.equals("ClientHelloSplitFragmentSize")) {
                    return m33620l0(basePrefsAdapter, "client_hello_split_fragment_size", view.mo13964b(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0029  */
    /* JADX INFO: renamed from: h0 */
    private final void m33616h0(InterfaceC9494c storageFsAdapter, PreferencesAdapter basePrefsAdapter, List<FilterJsonDto_N93_3707ec4543> filterJsonDto) {
        Boolean trusted;
        Iterator it;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        Iterator it2 = filterJsonDto.iterator();
        while (it2.hasNext()) {
            FilterJsonDto_N93_3707ec4543 filterJsonDto_N93_3707ec4543 = (FilterJsonDto_N93_3707ec4543) it2.next();
            FilterMetaJsonDto_N93_3707ec4543 meta = filterJsonDto_N93_3707ec4543.getMeta();
            if (meta == null) {
                it = it2;
            } else {
                int id = meta.getId();
                int displayOrder = meta.getDisplayOrder();
                String name = meta.getName();
                if (name == null) {
                    it = it2;
                } else {
                    String description = meta.getDescription();
                    String version = meta.getVersion();
                    FilterGroup_N93_3707ec4543 group = meta.getGroup();
                    if (group == null) {
                        it = it2;
                    } else {
                        String subscriptionUrl = meta.getSubscriptionUrl();
                        String homepage = meta.getHomepage();
                        List<FilterTag_N93_3707ec4543> listM7467j = meta.m7467j();
                        Date lastTimeDownloaded = meta.getLastTimeDownloaded();
                        Boolean enabled = meta.getEnabled();
                        if (enabled == null || (trusted = meta.getTrusted()) == null) {
                            it = it2;
                        } else {
                            it = it2;
                            arrayList.add(new Filter_N93_3707ec4543(id, displayOrder, name, description, version, group, subscriptionUrl, homepage, listM7467j, lastTimeDownloaded));
                            arrayList2.add(new FilterMeta_N93_3707ec4543(Integer.valueOf(id), enabled, trusted));
                            String relativePathToFilteringRules = filterJsonDto_N93_3707ec4543.getRelativePathToFilteringRules();
                            if (relativePathToFilteringRules != null) {
                                map.put(Integer.valueOf(meta.getId()), relativePathToFilteringRules);
                            }
                        }
                    }
                }
            }
            it2 = it;
        }
        for (Map.Entry entry : map.entrySet()) {
            m33611c0(storageFsAdapter, (String) entry.getValue(), StorageFileLayout_N93_3707ec4543.f6317a.m7417b(((Number) entry.getKey()).intValue()));
        }
        if (arrayList.isEmpty()) {
            m33650V(basePrefsAdapter, StorageKey_N93_3707ec4543.FiltersList, Collections4.m28624m());
            m33650V(basePrefsAdapter, StorageKey_N93_3707ec4543.FiltersMeta, Collections4.m28624m());
            return;
        }
        StorageKey_N93_3707ec4543 storageKey_N93_3707ec4543 = StorageKey_N93_3707ec4543.FiltersList;
        List list = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList));
        m33653n0(basePrefsAdapter, storageKey_N93_3707ec4543, list != null ? new ListSerializer(list) : null);
        StorageKey_N93_3707ec4543 storageKey_N93_3707ec4544 = StorageKey_N93_3707ec4543.FiltersMeta;
        List list2 = (List) CollectionExtensions.m39815b(_Collections.m28194Z0(arrayList2));
        m33653n0(basePrefsAdapter, storageKey_N93_3707ec4544, list2 != null ? new ListSerializer(list2) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: i0 */
    public final boolean m33617i0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        GlobalFirewallRule_N93_3707ec4543 globalFirewallRule_N93_3707ec4543;
        switch (name.hashCode()) {
            case -1632715263:
                if (name.equals("FirewallEnabled")) {
                    return m33607Y(basePrefsAdapter, "firewall_enabled", view.mo13969g(name));
                }
                return false;
            case -533922183:
                if (name.equals("FirewallNotificationsEnabled")) {
                    return m33607Y(basePrefsAdapter, "firewall_notifications_enabled", view.mo13969g(name));
                }
                return false;
            case -140632378:
                if (!name.equals("FirewallCustomRules")) {
                    return false;
                }
                List listMo13975m = view.mo13975m(name, C11956w.f36408e);
                return m33651W(basePrefsAdapter, "firewall_custom_rules", listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
            case 1721879490:
                if (name.equals("FirewallGlobalRuleEnabled")) {
                    return m33607Y(basePrefsAdapter, "firewall_global_rule_enabled", view.mo13969g(name));
                }
                return false;
            case 1826773631:
                if (name.equals("FirewallGlobalRule") && (globalFirewallRule_N93_3707ec4543 = (GlobalFirewallRule_N93_3707ec4543) view.mo13979q(name, GlobalFirewallRule_N93_3707ec4543.INSTANCE)) != null) {
                    return m33625o0(basePrefsAdapter, "firewall_global_rule", globalFirewallRule_N93_3707ec4543);
                }
                return false;
            case 1845294900:
                if (name.equals("FirewallCustomRuleEnabled")) {
                    return m33607Y(basePrefsAdapter, "firewall_custom_rules_enabled", view.mo13969g(name));
                }
                return false;
            case 2078698892:
                if (!name.equals("FirewallNotificationRules")) {
                    return false;
                }
                List listMo13975m2 = view.mo13975m(name, x.f36409e);
                return m33651W(basePrefsAdapter, "firewall_notification_rules", listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k0 */
    public final boolean m33618k0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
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
        switch (name.hashCode()) {
            case -2093848306:
                if (!name.equals("HttpsMode")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                if (!(strMo13978p instanceof String)) {
                    return false;
                }
                HttpsFilteringMode_N93_3707ec4543 httpsFilteringMode_N93_3707ec4543M33599M = m33599M(strMo13978p);
                Integer numValueOf = httpsFilteringMode_N93_3707ec4543M33599M != null ? Integer.valueOf(httpsFilteringMode_N93_3707ec4543M33599M.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("https_filtering_mode");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -2065320196:
                if (!name.equals("HttpsAllowList")) {
                    return false;
                }
                List listMo13975m7 = view.mo13975m(name, B.f36358e);
                return m33647A0(basePrefsAdapter, "https_allow_list", listMo13975m7 != null ? _Collections.m28211i0(listMo13975m7) : null);
            case -1947366317:
                if (!name.equals("FilterResourceTypes") || (listMo13975m = view.mo13975m(name, N.f36370e)) == null || (listM28211i0 = _Collections.m28211i0(listMo13975m)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_resource_types", m33593G0(listM28211i0));
            case -1891643749:
                if (!name.equals("DisabledHttpsBlocklistRules")) {
                    return false;
                }
                List listMo13975m8 = view.mo13975m(name, H.f36364e);
                return m33647A0(basePrefsAdapter, "disabled_https_block_list_rules", listMo13975m8 != null ? _Collections.m28211i0(listMo13975m8) : null);
            case -1840795798:
                if (name.equals("RedirectDnsOverHttps")) {
                    return m33607Y(basePrefsAdapter, "redirect_dns_over_https", view.mo13969g(name));
                }
                return false;
            case -1620724894:
                if (!name.equals("ExcludedSubdomainsHttpsAllowlistRules")) {
                    return false;
                }
                List listMo13975m9 = view.mo13975m(name, I.f36365e);
                return m33647A0(basePrefsAdapter, "excluded_subdomains_https_allow_list_rules", listMo13975m9 != null ? _Collections.m28211i0(listMo13975m9) : null);
            case -1564895680:
                if (!name.equals("HttpsBlockList")) {
                    return false;
                }
                List listMo13975m10 = view.mo13975m(name, C.f36359e);
                return m33647A0(basePrefsAdapter, "https_block_list", listMo13975m10 != null ? _Collections.m28211i0(listMo13975m10) : null);
            case -1437312914:
                if (!name.equals("DisabledHttpsAllowlistCustomRules")) {
                    return false;
                }
                List listMo13975m11 = view.mo13975m(name, G.f36363e);
                return m33647A0(basePrefsAdapter, "disabled_https_allow_list_custom_rules", listMo13975m11 != null ? _Collections.m28211i0(listMo13975m11) : null);
            case -1343830287:
                if (!name.equals("FilterRequestsOrigins") || (listMo13975m2 = view.mo13975m(name, L.f36368e)) == null || (listM28211i1 = _Collections.m28211i0(listMo13975m2)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_requests_origins", m33593G0(listM28211i1));
            case -1235221214:
                if (name.equals("Http3FilteringEnabled")) {
                    return m33607Y(basePrefsAdapter, "http_3_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -1232157973:
                if (!name.equals("DeletedHttpsAllowlistDefaultRules")) {
                    return false;
                }
                List listMo13975m12 = view.mo13975m(name, D.f36360e);
                return m33647A0(basePrefsAdapter, "deleted_https_allow_list_default_rules", listMo13975m12 != null ? _Collections.m28211i0(listMo13975m12) : null);
            case -770747638:
                if (name.equals("OcspCheckEnabled")) {
                    return m33607Y(basePrefsAdapter, "enable_ocsp", view.mo13969g(name));
                }
                return false;
            case -626732451:
                if (!name.equals("FilterRequestsTypes") || (listMo13975m3 = view.mo13975m(name, K.f36367e)) == null || (listM28211i2 = _Collections.m28211i0(listMo13975m3)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_requests_types", m33593G0(listM28211i2));
            case -522746526:
                if (name.equals("HttpsFilteringEnabled")) {
                    return m33607Y(basePrefsAdapter, "https_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -307987529:
                if (!name.equals("FilterEventTypes") || (listMo13975m4 = view.mo13975m(name, M.f36369e)) == null || (listM28211i3 = _Collections.m28211i0(listMo13975m4)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_event_types", m33593G0(listM28211i3));
            case -68725469:
                if (!name.equals("FilterCompanies") || (listMo13975m5 = view.mo13975m(name, A.f36357e)) == null || (listM28211i4 = _Collections.m28211i0(listMo13975m5)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_companies", m33593G0(listM28211i4));
            case -57110646:
                if (!name.equals("HttpsAllowlistCustomRules")) {
                    return false;
                }
                List listMo13975m13 = view.mo13975m(name, F.f36362e);
                return m33647A0(basePrefsAdapter, "https_allow_list_custom_rules", listMo13975m13 != null ? _Collections.m28211i0(listMo13975m13) : null);
            case 307888925:
                if (name.equals("HttpsFilterWithEvCertificate")) {
                    return m33607Y(basePrefsAdapter, "filter_with_ev_certificate", view.mo13969g(name));
                }
                return false;
            case 328948993:
                if (name.equals("HttpsBlocklistEnabled")) {
                    return m33607Y(basePrefsAdapter, "https_block_list_enabled", view.mo13969g(name));
                }
                return false;
            case 439839274:
                if (!name.equals("FilterApps") || (listMo13975m6 = view.mo13975m(name, z.f36411e)) == null || (listM28211i5 = _Collections.m28211i0(listMo13975m6)) == null) {
                    return false;
                }
                return m33625o0(basePrefsAdapter, "filter_apps", m33593G0(listM28211i5));
            case 707706526:
                if (!name.equals("ExcludedSubdomainsHttpsBlocklistRules")) {
                    return false;
                }
                List listMo13975m14 = view.mo13975m(name, J.f36366e);
                return m33647A0(basePrefsAdapter, "excluded_subdomains_https_block_list_rules", listMo13975m14 != null ? _Collections.m28211i0(listMo13975m14) : null);
            case 1372288743:
                if (name.equals("EnableEch")) {
                    return m33607Y(basePrefsAdapter, "enable_ech", view.mo13969g(name));
                }
                return false;
            case 1592581662:
                if (name.equals("ShowUniqueUrlsOnly")) {
                    return m33607Y(basePrefsAdapter, "show_unique_urls_only", view.mo13969g(name));
                }
                return false;
            case 1665844174:
                if (!name.equals("DisabledHttpsAllowlistDefaultRules")) {
                    return false;
                }
                List listMo13975m15 = view.mo13975m(name, E.f36361e);
                return m33647A0(basePrefsAdapter, "disabled_https_allow_list_default_rules", listMo13975m15 != null ? _Collections.m28211i0(listMo13975m15) : null);
            case 2052184229:
                if (name.equals("HttpsAllowListEnabled")) {
                    return m33607Y(basePrefsAdapter, "https_allow_list_enabled", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: l0 */
    private final boolean m33620l0(PreferencesAdapter preferencesAdapter, String str, Integer num) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9398t(storageKeyImpl, num);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final boolean m33622m0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "IntegrationEnabled")) {
            return m33607Y(basePrefsAdapter, "integration_enabled", view.mo13969g(name));
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    private final boolean m33625o0(PreferencesAdapter preferencesAdapter, String str, JsonSerializable2 jsonSerializable2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9387i(storageKeyImpl, jsonSerializable2, new O());
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public final boolean m33627p0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (!Intrinsics3.m34262b(name, "LicenseKey")) {
            return false;
        }
        String strMo13978p = view.mo13978p(name);
        if (strMo13978p != null) {
            m33625o0(basePrefsAdapter, "plus_cached_state", new CachedPaid(strMo13978p));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final boolean m33629q0(InterfaceC9676g adapterFactory, String name, DeserializedJsonView view) {
        PreferencesAdapter preferencesAdapterMo9080e = adapterFactory.mo9080e(new AbstractC9808c.a("localizations", this.context));
        if (Intrinsics3.m34262b(name, "FiltersLocalizations")) {
            Map map = (Map) view.mo13979q(name, this.filtersI18DtoAdapter);
            if (map == null) {
                return true;
            }
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Map map2 = (Map) entry.getValue();
                String str = "filter_" + iIntValue;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (!StringsJVM.m8997y((String) entry2.getKey())) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Map mapM39828b = MapExtensions.m39828b(linkedHashMap);
                m33625o0(preferencesAdapterMo9080e, str, mapM39828b != null ? new ObjectValueMapSerializer(mapM39828b) : null);
            }
            return true;
        }
        if (!Intrinsics3.m34262b(name, "TagsLocalizations")) {
            return false;
        }
        Map map3 = (Map) view.mo13979q(name, this.filtersTagI18DtoAdapter);
        if (map3 == null) {
            return true;
        }
        for (Map.Entry entry3 : map3.entrySet()) {
            int iIntValue2 = ((Number) entry3.getKey()).intValue();
            Map map4 = (Map) entry3.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry4 : map4.entrySet()) {
                if (!StringsJVM.m8997y((String) entry4.getKey())) {
                    linkedHashMap2.put(entry4.getKey(), entry4.getValue());
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
                LocalizationInfo_N93_3707ec4543 localizationInfo_N93_3707ec4543 = (LocalizationInfo_N93_3707ec4543) entry5.getValue();
                if (localizationInfo_N93_3707ec4543.getName().length() > 0 || localizationInfo_N93_3707ec4543.getDescription().length() > 0) {
                    linkedHashMap3.put(entry5.getKey(), entry5.getValue());
                }
            }
            m33625o0(preferencesAdapterMo9080e, "tag_" + iIntValue2, MapExtensions.m39828b(linkedHashMap3) != null ? new ObjectValueMapSerializer(linkedHashMap3) : null);
        }
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    private final boolean m33631r0(PreferencesAdapter preferencesAdapter, String str, Long l10) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9380b(storageKeyImpl, l10);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: s0 */
    public final boolean m33633s0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -1870776082:
                if (name.equals("SelectedProxyId")) {
                    return m33620l0(basePrefsAdapter, "selected_proxy_id", view.mo13964b(name));
                }
                return false;
            case -1813543654:
                if (name.equals("OutboundProxiesList")) {
                    List listMo13975m = view.mo13975m(name, Q.f36373e);
                    return m33651W(basePrefsAdapter, "proxies", listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
                }
                return false;
            case -1024398301:
                if (name.equals("OutboundProxyEnabled")) {
                    return m33607Y(basePrefsAdapter, "outbound_proxy_enabled", view.mo13969g(name));
                }
                return false;
            case -531851740:
                if (name.equals("OutboundProxyPermissionsList")) {
                    List listMo13975m2 = view.mo13975m(name, R.f36374e);
                    return m33651W(basePrefsAdapter, "outbound_proxy_permissions_list", listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null);
                }
                return false;
            case -485306993:
                if (name.equals("OutboundProxyAllowToFilterDnsRequests")) {
                    return m33607Y(basePrefsAdapter, "outbound_proxy_allow_to_filter_dns_requests", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: u0 */
    public final boolean m33636u0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -366887118:
                if (name.equals("CreateShortcutDialogWasShown")) {
                    return m33607Y(basePrefsAdapter, "create_shortcut_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case -275196905:
                if (name.equals("CountOfOpeningPrivateBrowser")) {
                    return m33620l0(basePrefsAdapter, "count_of_opening_private_browser", view.mo13964b(name));
                }
                return false;
            case -185230922:
                if (name.equals("EnabledSearchSuggestionsDialogWasShown")) {
                    return m33607Y(basePrefsAdapter, "enable_search_suggestion_dialog_was_shown", view.mo13969g(name));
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
                SearchEngine_N93_3707ec4543 searchEngine_N93_3707ec4543M33602R = m33602R(strMo13978p);
                Integer numValueOf = searchEngine_N93_3707ec4543M33602R != null ? Integer.valueOf(searchEngine_N93_3707ec4543M33602R.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("search_engine");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case 1340603706:
                if (name.equals("SearchSuggestionsEnabled")) {
                    return m33607Y(basePrefsAdapter, "search_suggestions_enabled", view.mo13969g(name));
                }
                return false;
            case 1733307273:
                if (name.equals("BrowserDefaultDialogWasShown")) {
                    return m33607Y(basePrefsAdapter, "browser_default_dialog_was_shown", view.mo13969g(name));
                }
                return false;
            case 1848844562:
                if (name.equals("CanShowCreateShortcutXiaomiDialog")) {
                    return m33607Y(basePrefsAdapter, "can_show_create_shortcut_xiaomi_dialog", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: v0 */
    public final boolean m33638v0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        switch (name.hashCode()) {
            case -2012585053:
                if (!name.equals("ExcludedPackagesAndUids")) {
                    return false;
                }
                String strMo13978p = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "excluded_packages_and_uids", strMo13978p != null ? StringsJVM.m8982E(strMo13978p, "\\n", "\n", false, 4, null) : null);
            case -1909420932:
                if (name.equals("VpnRevocationRecoveryDelay")) {
                    return m33631r0(basePrefsAdapter, "vpn_revocation_recovery_delay", view.mo13963a(name));
                }
                return false;
            case -1672698893:
                if (!name.equals("QuicBypassPackages")) {
                    return false;
                }
                String strMo13978p2 = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "quic_bypass_packages", strMo13978p2 != null ? StringsJVM.m8982E(strMo13978p2, "\\n", "\n", false, 4, null) : null);
            case -1655354125:
                if (name.equals("ReconfigureAutoProxyOnNetworkChange")) {
                    return m33607Y(basePrefsAdapter, "reconfigure_auto_proxy", view.mo13969g(name));
                }
                return false;
            case -1478161482:
                if (name.equals("ScriptletsDebuggingEnabled")) {
                    return m33607Y(basePrefsAdapter, "scriptlets_debugging_enabled", view.mo13969g(name));
                }
                return false;
            case -1207528711:
                if (!name.equals("ExcludedIPv4Routes")) {
                    return false;
                }
                String strMo13978p3 = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "excluded_ipv4_routes", strMo13978p3 != null ? StringsJVM.m8982E(strMo13978p3, "\\n", "\n", false, 4, null) : null);
            case -831741496:
                if (name.equals("RemovedHtmlLogEnabled")) {
                    return m33607Y(basePrefsAdapter, "removed_html_log_enabled", view.mo13969g(name));
                }
                return false;
            case -459334018:
                if (name.equals("IPv6FilteringEnabled")) {
                    return m33607Y(basePrefsAdapter, "ipv6_filtering_enabled", view.mo13969g(name));
                }
                return false;
            case -430185623:
                if (!name.equals("RoutingMode")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                RoutingMode_N93_3707ec4543 routingMode_N93_3707ec4543M33601Q = m33601Q(strMo13978p4);
                Integer numValueOf = routingMode_N93_3707ec4543M33601Q != null ? Integer.valueOf(routingMode_N93_3707ec4543M33601Q.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl = new StorageKeyImpl("routing_mode");
                basePrefsAdapter.mo9398t(storageKeyImpl, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl);
            case -260249097:
                if (name.equals("TcpKeepAliveIdleTimeSeconds")) {
                    return m33620l0(basePrefsAdapter, "tcp_keep_alive_idle_time_seconds", view.mo13964b(name));
                }
                return false;
            case 567478651:
                if (!name.equals("ExcludedIPv6Routes")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                return m33644y0(basePrefsAdapter, "excluded_ipv6_routes", strMo13978p5 != null ? StringsJVM.m8982E(strMo13978p5, "\\n", "\n", false, 4, null) : null);
            case 629623186:
                if (name.equals("VpnRevocationRecoveryRescheduleDelay")) {
                    return m33631r0(basePrefsAdapter, "vpn_revocation_recovery_reschedule_delay", view.mo13963a(name));
                }
                return false;
            case 1162838826:
                if (name.equals("TcpKeepAliveProbes")) {
                    return m33607Y(basePrefsAdapter, "tcp_keep_alive_probes", view.mo13969g(name));
                }
                return false;
            case 1351807813:
                if (name.equals("TcpKeepAliveTimeoutSeconds")) {
                    return m33620l0(basePrefsAdapter, "tcp_keep_alive_timeout_seconds", view.mo13964b(name));
                }
                return false;
            case 1527844847:
                if (name.equals("ProxyPort")) {
                    return m33620l0(basePrefsAdapter, "proxy_port", view.mo13964b(name));
                }
                return false;
            case 1823484631:
                if (!name.equals("PortRanges")) {
                    return false;
                }
                List listMo13975m = view.mo13975m(name, U.f36377e);
                return m33651W(basePrefsAdapter, "port_ranges", listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public final boolean m33640w0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        if (Intrinsics3.m34262b(name, "DetectSamsungPayEnabled")) {
            return m33607Y(basePrefsAdapter, "enable_samsung_pay_detection", view.mo13969g(name));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: x0 */
    public final boolean m33642x0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        Integer numValueOf;
        switch (name.hashCode()) {
            case -1975699855:
                if (name.equals("UserEmail")) {
                    return m33644y0(basePrefsAdapter, "user_email", view.mo13978p(name));
                }
                return false;
            case -1956897094:
                if (name.equals("PrivacyPolicy")) {
                    return m33607Y(basePrefsAdapter, "privacy_policy", view.mo13969g(name));
                }
                return false;
            case -1928028795:
                if (name.equals("LanguageCode")) {
                    return m33644y0(basePrefsAdapter, "language_code", view.mo13978p(name));
                }
                return false;
            case -1627612330:
                if (name.equals("UseSimplifiedUiMode")) {
                    return m33607Y(basePrefsAdapter, "simplified_ui_mode", view.mo13969g(name));
                }
                return false;
            case -1343837015:
                if (name.equals("AutoUpdateEnabled")) {
                    return m33607Y(basePrefsAdapter, "auto_update_enabled", view.mo13969g(name));
                }
                return false;
            case -1296960478:
                if (name.equals("TechnicalAndInteractionData")) {
                    return m33607Y(basePrefsAdapter, "technical_and_interaction_data", view.mo13969g(name));
                }
                return false;
            case -640791597:
                if (name.equals("AutoStart")) {
                    return m33607Y(basePrefsAdapter, "auto_start", view.mo13969g(name));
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
                AutoUpdatePeriod_N93_3707ec4543 autoUpdatePeriod_N93_3707ec4543M33588E = m33588E(strMo13978p);
                numValueOf = autoUpdatePeriod_N93_3707ec4543M33588E != null ? Integer.valueOf(autoUpdatePeriod_N93_3707ec4543M33588E.getCode()) : null;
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
                UpdateChannel_N93_3707ec4543 updateChannel_N93_3707ec4543M33604T = m33604T(strMo13978p2);
                numValueOf = updateChannel_N93_3707ec4543M33604T != null ? Integer.valueOf(updateChannel_N93_3707ec4543M33604T.getCode()) : null;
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
                EnumC1136K enumC1136KM33603S = m33603S(strMo13978p3);
                numValueOf = enumC1136KM33603S != null ? Integer.valueOf(enumC1136KM33603S.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl3 = new StorageKeyImpl("theme");
                basePrefsAdapter.mo9398t(storageKeyImpl3, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl3);
            case 280841219:
                if (!name.equals("PauseProtectionDuration")) {
                    return false;
                }
                String strMo13978p4 = view.mo13978p(name);
                if (!(strMo13978p4 instanceof String)) {
                    return false;
                }
                PauseDuration_N93_1cce3733dc pauseDuration_N93_1cce3733dcM33649P = m33649P(strMo13978p4);
                numValueOf = pauseDuration_N93_1cce3733dcM33649P != null ? Integer.valueOf(pauseDuration_N93_1cce3733dcM33649P.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl4 = new StorageKeyImpl("pause_protection_duration");
                basePrefsAdapter.mo9398t(storageKeyImpl4, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl4);
            case 357817650:
                if (name.equals("AutomaticCrashReporting")) {
                    return m33607Y(basePrefsAdapter, "automatic_crash_reporting", view.mo13969g(name));
                }
                return false;
            case 384196909:
                if (name.equals("UpdateNotificationShowsCount")) {
                    return m33620l0(basePrefsAdapter, "update_notification_shows_count", view.mo13964b(name));
                }
                return false;
            case 697002946:
                if (name.equals("OnboardingSecondShown")) {
                    return m33607Y(basePrefsAdapter, "onboarding_second_shown", view.mo13969g(name));
                }
                return false;
            case 768772180:
                if (name.equals("WatchdogEnabled")) {
                    return m33607Y(basePrefsAdapter, "watchdog_enabled", view.mo13969g(name));
                }
                return false;
            case 1024657998:
                if (name.equals("WatchdogPeriod")) {
                    return m33620l0(basePrefsAdapter, "watchdog_period", view.mo13964b(name));
                }
                return false;
            case 1088983260:
                if (name.equals("OnboardingFirstShown")) {
                    return m33607Y(basePrefsAdapter, "onboarding_first_shown", view.mo13969g(name));
                }
                return false;
            case 1373599342:
                if (name.equals("UpdateOnlyViaWiFi")) {
                    return m33607Y(basePrefsAdapter, "update_via_wi_fi", view.mo13969g(name));
                }
                return false;
            case 1963249589:
                if (name.equals("ProtectionHasBeenStartedOnce")) {
                    return m33607Y(basePrefsAdapter, "protection_has_been_started_once", view.mo13969g(name));
                }
                return false;
            case 2060375744:
                if (!name.equals("LogLevel")) {
                    return false;
                }
                String strMo13978p5 = view.mo13978p(name);
                if (!(strMo13978p5 instanceof String)) {
                    return false;
                }
                EnumC1162v enumC1162vM33648N = m33648N(strMo13978p5);
                numValueOf = enumC1162vM33648N != null ? Integer.valueOf(enumC1162vM33648N.getCode()) : null;
                if (numValueOf == null) {
                    return false;
                }
                StorageKeyImpl storageKeyImpl5 = new StorageKeyImpl("log_level");
                basePrefsAdapter.mo9398t(storageKeyImpl5, numValueOf);
                return basePrefsAdapter.mo9390l(storageKeyImpl5);
            case 2094288197:
                if (name.equals("HighContrastTheme")) {
                    return m33607Y(basePrefsAdapter, "high_contrast_theme", view.mo13969g(name));
                }
                return false;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: y0 */
    private final boolean m33644y0(PreferencesAdapter preferencesAdapter, String str, String str2) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9388j(storageKeyImpl, str2);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: z0 */
    private final boolean m33646z0(PreferencesAdapter preferencesAdapter, String str, Set<String> set) {
        StorageKeyImpl storageKeyImpl = new StorageKeyImpl(str);
        preferencesAdapter.mo9393o(storageKeyImpl, set);
        return preferencesAdapter.mo9390l(storageKeyImpl);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m33647A0(PreferencesAdapter preferencesAdapter, String str, List<String> list) {
        if (list == null) {
            return false;
        }
        return list.isEmpty() ? m33644y0(preferencesAdapter, str, "[]") : m33625o0(preferencesAdapter, str, m33593G0(list));
    }

    /* JADX INFO: renamed from: N */
    public final EnumC1162v m33648N(String string) {
        if (Intrinsics3.m34262b(string, "Default")) {
            return EnumC1162v.Default;
        }
        if (Intrinsics3.m34262b(string, "Debug")) {
            return EnumC1162v.Debug;
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public final PauseDuration_N93_1cce3733dc m33649P(String string) {
        int iHashCode = string.hashCode();
        if (iHashCode != -1876723651) {
            if (iHashCode != -1122530126) {
                if (iHashCode == -1122530123 && string.equals("Minutes_5")) {
                    return PauseDuration_N93_1cce3733dc.Minutes_5;
                }
            } else if (string.equals("Minutes_2")) {
                return PauseDuration_N93_1cce3733dc.Minutes_2;
            }
        } else if (string.equals("Seconds_30")) {
            return PauseDuration_N93_1cce3733dc.Seconds_30;
        }
        return null;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m33650V(PreferencesAdapter preferencesAdapter, StorageKey_N93_3707ec4543 storageKey_N93_3707ec4543, List<? extends JsonSerializable2> list) {
        if (list.isEmpty()) {
            preferencesAdapter.mo9388j(storageKey_N93_3707ec4543, "[]");
        } else {
            preferencesAdapter.mo9387i(storageKey_N93_3707ec4543, new ListSerializer(list), new C11940g());
        }
        return preferencesAdapter.mo9390l(storageKey_N93_3707ec4543);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m33651W(PreferencesAdapter preferencesAdapter, String str, List<? extends JsonSerializable2> list) {
        if (list == null) {
            return false;
        }
        return list.isEmpty() ? m33644y0(preferencesAdapter, str, "[]") : m33625o0(preferencesAdapter, str, new ListSerializer(list));
    }

    @Override // p382k0.BaseTimelineTerminal
    /* JADX INFO: renamed from: c */
    public ImpExMigrationStorage mo33258c(Uri uri) {
        String strM33709k;
        String strM33709k2;
        Intrinsics3.m34267g(uri, "uri");
        ImpExMigrationStorageImpl impExMigrationStorageImpl = new ImpExMigrationStorageImpl(this.fsAdapter, this.threading);
        try {
            AppMigrationAdapterFactory appMigrationAdapterFactoryMo7323b = impExMigrationStorageImpl.mo7323b();
            InterfaceC9494c fsAdapter = appMigrationAdapterFactoryMo7323b.getFsAdapter();
            PreferencesAdapter preferencesAdapterMo9080e = appMigrationAdapterFactoryMo7323b.mo9080e(new AbstractC9808c.a("base", this.context));
            if (!m33707i(uri)) {
                f36350p.error("Failed to load ZIP structure from URI: " + uri);
                m33703e();
                return impExMigrationStorageImpl;
            }
            ZipEntryInfo zipEntryInfo = (ZipEntryInfo) _Collections.m28216n0(m33704f(C11938e.f36387e));
            if (zipEntryInfo != null && (strM33709k2 = m33709k(zipEntryInfo.getPath())) != null) {
                m33589E0((Manifest_V2) this.jsonSerializer.mo13517b(strM33709k2, new Manifest_V2()), preferencesAdapterMo9080e);
            }
            for (ZipEntryInfo zipEntryInfo2 : m33705g("json")) {
                if (Intrinsics3.m34262b(Utils4.m37617m(new File(zipEntryInfo2.getPath())), FileType.Json.getExtension()) && (strM33709k = m33709k(zipEntryInfo2.getPath())) != null) {
                    m33605U(appMigrationAdapterFactoryMo7323b, fsAdapter, preferencesAdapterMo9080e, strM33709k);
                }
            }
            m33703e();
            return impExMigrationStorageImpl;
        } catch (Throwable th) {
            m33703e();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m33652j0(PreferencesAdapter basePrefsAdapter, String name, DeserializedJsonView view) {
        List listMo13975m = view.mo13975m(name, y.f36410e);
        return m33647A0(basePrefsAdapter, "hidden_home_cards", listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null);
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m33653n0(PreferencesAdapter preferencesAdapter, StorageKey_N93_3707ec4543 storageKey_N93_3707ec4543, JsonSerializable2 jsonSerializable2) {
        preferencesAdapter.mo9387i(storageKey_N93_3707ec4543, jsonSerializable2, new P());
        return preferencesAdapter.mo9390l(storageKey_N93_3707ec4543);
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m33654t0(PreferencesAdapter basePrefsAdapter, InterfaceC11935b strategy, Map<String, Boolean> map) {
        List<? extends JsonSerializable2> arrayList;
        Object obj;
        Map mapM28293w = Maps2.m28293w(map);
        List list = (List) basePrefsAdapter.mo9381c(StorageKey_N93_3707ec4543.FilteringPermissionsList, null, new T());
        if (list == null || (arrayList = _Collections.m28198b1(list)) == null) {
            arrayList = new ArrayList<>();
        }
        S s10 = new S(strategy);
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            PersistentFilteringPermissionsBundle_N93_3707ec4543 persistentFilteringPermissionsBundle_N93_3707ec4543 = (PersistentFilteringPermissionsBundle_N93_3707ec4543) it.next();
            Iterator<T> it2 = persistentFilteringPermissionsBundle_N93_3707ec4543.m7404c().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it2.next();
                if (mapM28293w.containsKey(next)) {
                    obj = mapM28293w.get(next);
                    break;
                }
            }
            s10.mo40893invoke(persistentFilteringPermissionsBundle_N93_3707ec4543, obj);
            Iterator<T> it3 = persistentFilteringPermissionsBundle_N93_3707ec4543.m7404c().iterator();
            while (it3.hasNext()) {
                mapM28293w.remove((String) it3.next());
            }
        }
        ArrayList arrayList2 = new ArrayList(mapM28293w.size());
        for (Map.Entry entry : mapM28293w.entrySet()) {
            String str = (String) entry.getKey();
            Boolean bool = (Boolean) entry.getValue();
            PersistentFilteringPermissionsBundle_N93_3707ec4543 persistentFilteringPermissionsBundle_N93_3707ec4544 = new PersistentFilteringPermissionsBundle_N93_3707ec4543(CollectionsJVM.m28616e(str), null, null, null, 14, null);
            s10.mo40893invoke(persistentFilteringPermissionsBundle_N93_3707ec4544, bool);
            arrayList2.add(persistentFilteringPermissionsBundle_N93_3707ec4544);
        }
        arrayList.addAll(arrayList2);
        StorageKey_N93_3707ec4543 storageKey_N93_3707ec4543 = StorageKey_N93_3707ec4543.FilteringPermissionsList;
        m33650V(basePrefsAdapter, storageKey_N93_3707ec4543, arrayList);
        return basePrefsAdapter.mo9390l(storageKey_N93_3707ec4543);
    }
}
