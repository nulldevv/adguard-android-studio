package p534y;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.corelibs.network.CoreNetworkUtils;
import com.adguard.dnslibs.proxy.DnsProxy;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import com.adguard.dnslibs.proxy.UpstreamSettings;
import com.adguard.flm.protobuf.FilterListMetadata;
import com.adguard.flm.protobuf.FilterListMetadataWithBody;
import com.adguard.flm.protobuf.FilterListRulesRaw;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.RulesCountByFilter;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import com.adguard.flm.protobuf.UpdateResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p030D.FilterRemovalResult;
import p030D.FilteringDefaults;
import p040E.FlmFilterCrudDelegate;
import p040E.FlmModelMapper;
import p040E.FlmUpdateDelegate;
import p042E1.DnsFiltersStorage;
import p042E1.DnsSettingsStorage;
import p056F5.Localization;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p074H3.DnsServersManager;
import p074H3.DnsServersStorage;
import p074H3.DnsValidator;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p084I3.Feature2;
import p084I3.FeaturedDnsServer;
import p129M8.Sequence2;
import p129M8._Sequences;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p190T.DnsSettingsImpExData;
import p315e.C7996l;
import p320e4.StorageChanged;
import p323e7.Lazy5;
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
import p337g.DnsUpstreamExtensions;
import p385k3.AndroidVersion;
import p403m.AutomatableModule;
import p403m.AutomationManager;
import p407m3.Bus;
import p407m3.Threading;
import p427o1.DnsFilterWithMeta;
import p438p1.Filter2;
import p488t7.InterfaceC10177a;
import p517w3.LocalVpnRoutingProvider;
import p528x3.BooleanExtensions;
import p528x3.CharSequenceExtensions3;
import p528x3.CollectionExtensions;
import p528x3.StringExtensions3;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y.d, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ß\u00022\u00020\u0001:\u0006à\u0002Ñ\u0001Ó\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010(\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0#H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020+2\u0006\u00103\u001a\u00020+H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u000206H\u0002¢\u0006\u0004\b9\u00108J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020:0#H\u0002¢\u0006\u0004\b;\u00100J\u001f\u0010?\u001a\u00020+2\u0006\u0010<\u001a\u00020$2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J/\u0010D\u001a\u00020+2\b\u0010A\u001a\u0004\u0018\u00010&2\u0014\u0010C\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u0002060BH\u0002¢\u0006\u0004\bD\u0010EJK\u0010G\u001a\u00020+2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0B2\u0018\u0010C\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u0002060BH\u0002¢\u0006\u0004\bG\u0010HJ?\u0010I\u001a\u00020+2\u0006\u0010A\u001a\u00020$2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0B2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002060BH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016¢\u0006\u0004\bN\u0010MJ\u0017\u0010O\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016¢\u0006\u0004\bO\u0010MJ\u0017\u0010P\u001a\u0002062\u0006\u0010K\u001a\u00020$H\u0016¢\u0006\u0004\bP\u0010MJ\u000f\u0010Q\u001a\u00020+H\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020+H\u0016¢\u0006\u0004\bS\u0010RJ\u000f\u0010T\u001a\u00020+H\u0016¢\u0006\u0004\bT\u0010RJ+\u0010W\u001a\u0002062\f\u0010U\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u0002062\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u0002062\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b[\u0010ZJ\u0019\u0010\\\u001a\u0002062\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b\\\u0010ZJ\u0019\u0010]\u001a\u00020+2\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010_\u001a\u00020+2\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b_\u0010^J\u0019\u0010`\u001a\u00020+2\b\u0010A\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b`\u0010^J\u001d\u0010a\u001a\u00020+2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020+2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016¢\u0006\u0004\bc\u0010bJ\u0017\u0010d\u001a\u00020+2\u0006\u0010A\u001a\u00020$H\u0016¢\u0006\u0004\bd\u0010eJ\u0017\u0010f\u001a\u00020+2\u0006\u0010A\u001a\u00020$H\u0016¢\u0006\u0004\bf\u0010eJ\u001f\u0010k\u001a\u0002062\u0006\u0010h\u001a\u00020g2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010o\u001a\u0002062\u0006\u0010m\u001a\u00020:2\u0006\u0010n\u001a\u00020+H\u0016¢\u0006\u0004\bo\u0010pJ\u0019\u0010q\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u0002062\u0006\u0010s\u001a\u00020gH\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010w\u001a\u0002062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020gH\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020y2\u0006\u0010m\u001a\u00020:H\u0016¢\u0006\u0004\bz\u0010{J\u0019\u0010~\u001a\u0004\u0018\u00010:2\u0006\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b~\u0010\u007fJ-\u0010\u0081\u0001\u001a\u0004\u0018\u00010:2\u0006\u0010m\u001a\u00020:2\u0006\u0010v\u001a\u00020g2\u0007\u0010\u0080\u0001\u001a\u00020$H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0011\u0010\u0083\u0001\u001a\u000206H\u0016¢\u0006\u0005\b\u0083\u0001\u00108J\u0011\u0010\u0084\u0001\u001a\u000206H\u0016¢\u0006\u0005\b\u0084\u0001\u00108J\u0011\u0010\u0085\u0001\u001a\u000206H\u0016¢\u0006\u0005\b\u0085\u0001\u00108J\u0011\u0010\u0086\u0001\u001a\u000206H\u0016¢\u0006\u0005\b\u0086\u0001\u00108J\u001c\u0010\u0089\u0001\u001a\u00020+2\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008b\u0001\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008e\u0001\u001a\u0002062\u0007\u0010\u008d\u0001\u001a\u00020$H\u0016¢\u0006\u0005\b\u008e\u0001\u0010MJ\u001d\u0010\u008f\u0001\u001a\u0004\u0018\u00010|2\u0007\u0010\u008d\u0001\u001a\u00020$H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u0091\u0001\u001a\u0004\u0018\u00010g2\u0006\u0010s\u001a\u00020gH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\u0007\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0094\u0001\u001a\u00020+H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J0\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00012\u0007\u0010\u0097\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020+2\u0007\u0010\u0099\u0001\u001a\u00020+H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001c\u0010\u009d\u0001\u001a\u0004\u0018\u00010:2\u0006\u0010s\u001a\u00020gH\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001d\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0006\u0010s\u001a\u00020gH\u0016¢\u0006\u0006\b \u0001\u0010¡\u0001J\u001d\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00012\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001c\u0010¤\u0001\u001a\u0004\u0018\u00010\u001e2\u0006\u0010s\u001a\u00020gH\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\"\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030§\u00010#2\u0007\u0010¦\u0001\u001a\u00020gH\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u000206H\u0016¢\u0006\u0005\bª\u0001\u00108J\u0011\u0010«\u0001\u001a\u000206H\u0016¢\u0006\u0005\b«\u0001\u00108J\u0011\u0010¬\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¬\u0001\u00108J\u0011\u0010\u00ad\u0001\u001a\u000206H\u0016¢\u0006\u0005\b\u00ad\u0001\u00108J\u0011\u0010®\u0001\u001a\u000206H\u0016¢\u0006\u0005\b®\u0001\u00108J\u0011\u0010¯\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¯\u0001\u00108J\u0011\u0010°\u0001\u001a\u000206H\u0016¢\u0006\u0005\b°\u0001\u00108J\u0011\u0010±\u0001\u001a\u000206H\u0016¢\u0006\u0005\b±\u0001\u00108J\u0011\u0010²\u0001\u001a\u000206H\u0016¢\u0006\u0005\b²\u0001\u00108J\u0011\u0010³\u0001\u001a\u000206H\u0016¢\u0006\u0005\b³\u0001\u00108J\u0011\u0010´\u0001\u001a\u000206H\u0016¢\u0006\u0005\b´\u0001\u00108J\u0011\u0010µ\u0001\u001a\u000206H\u0016¢\u0006\u0005\bµ\u0001\u00108J\u0011\u0010¶\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¶\u0001\u00108J\u0011\u0010·\u0001\u001a\u000206H\u0016¢\u0006\u0005\b·\u0001\u00108J\u0011\u0010¸\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¸\u0001\u00108J\u0011\u0010¹\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¹\u0001\u00108J\u0011\u0010º\u0001\u001a\u000206H\u0016¢\u0006\u0005\bº\u0001\u00108J\u0011\u0010»\u0001\u001a\u000206H\u0016¢\u0006\u0005\b»\u0001\u00108J\u0011\u0010¼\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¼\u0001\u00108J\u0011\u0010½\u0001\u001a\u000206H\u0016¢\u0006\u0005\b½\u0001\u00108J\u0011\u0010¾\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¾\u0001\u00108J\u0011\u0010¿\u0001\u001a\u000206H\u0016¢\u0006\u0005\b¿\u0001\u00108J\u0011\u0010À\u0001\u001a\u000206H\u0016¢\u0006\u0005\bÀ\u0001\u00108J\u0013\u0010Â\u0001\u001a\u00030Á\u0001H\u0016¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u001c\u0010Å\u0001\u001a\u0002062\b\u0010Ä\u0001\u001a\u00030Á\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u001c\u0010É\u0001\u001a\u0002062\b\u0010È\u0001\u001a\u00030Ç\u0001H\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001c\u0010Ì\u0001\u001a\u0002062\b\u0010È\u0001\u001a\u00030Ë\u0001H\u0016¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0013\u0010Ï\u0001\u001a\u00030Î\u0001H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010å\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001c\u0010í\u0001\u001a\u00070ê\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R4\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bî\u0001\u00100\"\u0006\bï\u0001\u0010ð\u0001R4\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÑ\u0001\u00100\"\u0006\bò\u0001\u0010ð\u0001R\u001a\u0010ö\u0001\u001a\u0005\u0018\u00010\u009f\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010õ\u0001R(\u0010ú\u0001\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b÷\u0001\u0010R\"\u0006\bø\u0001\u0010ù\u0001R(\u0010ý\u0001\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bû\u0001\u0010R\"\u0006\bü\u0001\u0010ù\u0001R-\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u001e2\b\u0010A\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bþ\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R4\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\u001e0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001e0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0083\u0002\u00100\"\u0006\b\u0084\u0002\u0010ð\u0001R+\u0010\u008b\u0002\u001a\u00030\u0086\u00022\u0007\u0010A\u001a\u00030\u0086\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002\"\u0006\b\u0089\u0002\u0010\u008a\u0002R4\u0010\u008e\u0002\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008c\u0002\u00100\"\u0006\b\u008d\u0002\u0010ð\u0001R+\u0010\u0094\u0002\u001a\u00030\u008f\u00022\u0007\u0010A\u001a\u00030\u008f\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R4\u0010\u0097\u0002\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0095\u0002\u00100\"\u0006\b\u0096\u0002\u0010ð\u0001R4\u0010\u009a\u0002\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0098\u0002\u00100\"\u0006\b\u0099\u0002\u0010ð\u0001R(\u0010\u009d\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009b\u0002\u0010R\"\u0006\b\u009c\u0002\u0010ù\u0001R(\u0010 \u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009e\u0002\u0010R\"\u0006\b\u009f\u0002\u0010ù\u0001R\u0016\u0010¢\u0002\u001a\u00020+8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0002\u0010RR+\u0010¨\u0002\u001a\u00030£\u00022\u0007\u0010A\u001a\u00030£\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R+\u0010«\u0002\u001a\u00030£\u00022\u0007\u0010A\u001a\u00030£\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b©\u0002\u0010¥\u0002\"\u0006\bª\u0002\u0010§\u0002R\u0017\u0010®\u0002\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R\u001c\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020:0#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0002\u00100R(\u0010²\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÓ\u0001\u0010R\"\u0006\b±\u0002\u0010ù\u0001R\u001d\u0010´\u0002\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0002\u00100R\u0017\u0010¶\u0002\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bµ\u0002\u0010\u00ad\u0002R'\u0010¹\u0002\u001a\u00020$2\u0006\u0010A\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b·\u0002\u00102\"\u0005\b¸\u0002\u0010MR'\u0010¼\u0002\u001a\u00020$2\u0006\u0010A\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bº\u0002\u00102\"\u0005\b»\u0002\u0010MR(\u0010¿\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b½\u0002\u0010R\"\u0006\b¾\u0002\u0010ù\u0001R(\u0010Â\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÀ\u0002\u0010R\"\u0006\bÁ\u0002\u0010ù\u0001R(\u0010Å\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÃ\u0002\u0010R\"\u0006\bÄ\u0002\u0010ù\u0001R(\u0010È\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÆ\u0002\u0010R\"\u0006\bÇ\u0002\u0010ù\u0001R(\u0010Ë\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÉ\u0002\u0010R\"\u0006\bÊ\u0002\u0010ù\u0001R\u0017\u0010Í\u0002\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÌ\u0002\u0010\u00ad\u0002R4\u0010Ð\u0002\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0002\u00100\"\u0006\bÏ\u0002\u0010ð\u0001R\u001c\u0010Ò\u0002\u001a\b\u0012\u0004\u0012\u00020$0#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0002\u00100R(\u0010Õ\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÓ\u0002\u0010R\"\u0006\bÔ\u0002\u0010ù\u0001R+\u0010Û\u0002\u001a\u00030Ö\u00022\u0007\u0010A\u001a\u00030Ö\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0006\bÙ\u0002\u0010Ú\u0002R(\u0010Þ\u0002\u001a\u00020+2\u0006\u0010A\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÜ\u0002\u0010R\"\u0006\bÝ\u0002\u0010ù\u0001¨\u0006á\u0002"}, m34209d2 = {"Ly/d;", "Ly/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/l;", "dnsSettingsStorage", "LE1/i;", "dnsFiltersStorage", "LH3/f;", "dnsServersStorage", "Lm/b;", "automationManager", "LF5/f;", "localization", "Lm3/e;", "bus", "LH3/d;", "dnsServersManager", "LE/d;", "flmCrud", "LE/f;", "flmUpdate", "Lw3/b;", "routingProvider", "LH3/g;", "dnsValidator", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LE1/l;LE1/i;LH3/f;Lm/b;LF5/f;Lm3/e;LH3/d;LE/d;LE/f;Lw3/b;LH3/g;Lm3/N;)V", "LI3/b;", "server", "Ly/h;", "Pb", "(LI3/b;)Ly/h;", "", "", "upstreams", "", "timeout", "Qb", "(Ljava/util/List;J)Ly/h;", "upstream", "", "wb", "(Ljava/lang/String;J)Z", "Lcom/adguard/dnslibs/proxy/FilterParams;", "yb", "()Ljava/util/List;", "Ab", "()Ljava/lang/String;", "enable", "fa", "(Z)Z", "Le7/E;", "Db", "()V", "Bb", "Lo1/b;", "T9", "dnsServer", "Ly/c$c;", "strategy", "xb", "(Ljava/lang/String;Ly/c$c;)Z", "value", "Lkotlin/Function1;", "write", "Cb", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z", "isValid", "Ob", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "o7", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "rule", "h0", "(Ljava/lang/String;)V", "g3", "j1", "E1", "D0", "()Z", "m", "C0", "rules", "disabledRules", "b1", "(Ljava/util/List;Ljava/util/List;)V", "Nb", "(Ljava/lang/Long;)V", "Lb", "Fb", "H9", "(Ljava/lang/Long;)Z", "za", "R4", "r9", "(Ljava/util/List;)Z", "D4", "K7", "(Ljava/lang/String;)Z", "ia", "", "providerId", "LI3/c;", "serverType", "T8", "(ILI3/c;)V", "filterWithMeta", "enabled", "Q7", "(Lo1/b;Z)V", "r8", "(LI3/b;)LI3/b;", "id", "n8", "(I)V", "position", "J6", "(LI3/b;I)V", "LD/c;", "w5", "(Lo1/b;)LD/c;", "Ly/b;", "filterInfo", "o9", "(Ly/b;)Lo1/b;", "filterBody", "r6", "(Lo1/b;ILjava/lang/String;)Lo1/b;", "f7", "M3", "g5", "wa", "Lp1/a;", "filter", "S7", "(Lp1/a;)Z", "ob", "(LI3/b;)Z", "url", "o3", "ib", "(Ljava/lang/String;)Ly/b;", "t0", "(I)Ljava/lang/Integer;", "skipVpnInterfaces", "useFallbackDns", "ca", "(ZZ)Ljava/util/List;", "ipv6FilteringEnabled", "httpsFilteringEnabled", "http3FilteringEnabled", "Ly/c$e;", "mb", "(ZZZ)Ly/c$e;", "L3", "(I)Lo1/b;", "LI3/a;", "q4", "(I)LI3/a;", "P9", "(LI3/b;)LI3/a;", "R3", "(I)LI3/b;", "serverId", "LI3/d;", "P5", "(I)Ljava/util/List;", "s4", "o6", "L4", "o4", "C6", "a6", "Ca", "ka", "h8", "X3", "E5", "A7", "j4", "S3", "Q8", "C8", "ab", "n4", "d6", "g8", "I5", "K8", "z9", "LT/c;", "zb", "()LT/c;", "params", "C7", "(LT/c;)V", "Ly/f;", "dnsSettings", "J9", "(Ly/f;)V", "Ly/g;", "oa", "(Ly/g;)V", "Ly/c$d;", "G1", "()Ly/c$d;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LE1/l;", "e", "LE1/i;", "f", "LH3/f;", "g", "Lm/b;", "h", "LF5/f;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/e;", "j", "LH3/d;", "k", "LE/d;", "l", "LE/f;", "Lw3/b;", "n", "LH3/g;", "o", "Lm3/N;", "Ly/d$d;", "p", "Ly/d$d;", "dnsFilteringAutomatableModuleAssistant", "a", "Eb", "(Ljava/util/List;)V", "allUserRules", "Kb", "disabledUserRules", "e4", "()LI3/a;", "systemProvider", "d2", "L6", "(Z)V", "dnsModuleEnabled", "i3", "m5", "dnsFilteringEnabled", "D7", "()LI3/b;", "Z9", "(LI3/b;)V", "selectedServer", "N1", "Jb", "customServers", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "X1", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "F3", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "J0", "Mb", "fallbackUpstreams", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "A0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "i1", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "L", "Gb", "bootstrapUpstreams", "P", "W0", "fallbackDomains", "x2", "b5", "detectSearchDomains", "R", "N3", "useSystemDnsResolverForAutomaticDns", "C5", "systemResolverUsedForAutomaticDns", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "J1", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "e1", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "m3", "n0", "hostsRulesBlockingMode", "t", "()J", "requestTimeout", "V5", "filtersWithMeta", "j2", "userFiltersEnabled", "u3", "providers", "f1", "blockedResponseTtlSecs", "W", "Hb", "customBlockingIpv4", "B", "Ib", "customBlockingIpv6", "r0", "O9", "blockEch", "U", "Oa", "tryHttp3ForDoH", "r1", "g6", "enableServfailOnUpstreamsFailure", "G", "v5", "enableFallbackForNonFallbackDomains", "M2", "n5", "enableUpstreamsValidation", "W1", "dnsCacheSize", "i2", "U2", "outboundProxyUpstreams", "l4", "defaultOutboundProxyUpstreams", "L2", "tb", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "B1", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "v", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "E3", "X7", "postQuantumCryptographyEnabled", "q", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFilteringManagerImpl implements DnsFilteringManager {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final Logger2 f41888r = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsFilteringManagerImpl.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DnsSettingsStorage dnsSettingsStorage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFiltersStorage dnsFiltersStorage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final DnsServersStorage dnsServersStorage;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final DnsServersManager dnsServersManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final FlmFilterCrudDelegate flmCrud;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final FlmUpdateDelegate flmUpdate;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final LocalVpnRoutingProvider routingProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final DnsValidator dnsValidator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final d dnsFilteringAutomatableModuleAssistant;

    /* JADX INFO: renamed from: y.d$a */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilteringManagerImpl.INSTANCE.m40216a().debug("DNS filtering manager is initializing");
            DnsFilteringManagerImpl.this.dnsFilteringAutomatableModuleAssistant.m40243c();
            DnsFilteringManagerImpl.INSTANCE.m40216a().debug("DNS filtering manager is initialized");
        }
    }

    /* JADX INFO: renamed from: y.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m34209d2 = {"Ly/d$b;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "", "FIRST_CUSTOM_DNS_FILTER_ID", "I", "FLM_USER_RULES_FILTER_ID", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m40216a() {
            return DnsFilteringManagerImpl.f41888r;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: y.d$c */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0017\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b5\u0010(R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010(R5\u0010:\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$ \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$\u0018\u00010#088F¢\u0006\u0006\u001a\u0004\b9\u0010(R\u0011\u0010;\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0019\u0010?\u001a\n \u0005*\u0004\u0018\u00010<0<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010B\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\b\f\u0010AR\u0019\u0010D\u001a\n \u0005*\u0004\u0018\u00010$0$8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010CR\u0019\u0010E\u001a\n \u0005*\u0004\u0018\u00010$0$8F¢\u0006\u0006\u001a\u0004\b \u0010CR\u0011\u0010F\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\b1\u0010AR\u0011\u0010G\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010(R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b+\u0010(R\u001d\u0010O\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0J8F¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, m34209d2 = {"Ly/d$c;", "", "<init>", "()V", "Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "kotlin.jvm.PlatformType", "b", "Le7/g;", "l", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "DNS_LIBS", "", "c", "Z", "w", "()Z", "TRY_HTTP3_FOR_DOH", DateTokenConverter.CONVERTER_KEY, "o", "ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE", "e", "m", "ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS", "f", "n", "ENABLE_PARALLEL_UPSTREAM_QUERIES", "Lcom/adguard/android/storage/FilterSecureDnsType;", "g", "Lcom/adguard/android/storage/FilterSecureDnsType;", "s", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "FILTER_SECURE_DNS_TYPE", "h", "u", "POST_QUANTUM_CRYPTOGRAPHY_ENABLED", "", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "t", "()Ljava/util/List;", "OUTBOUND_PROXY_UPSTREAMS", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "j", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "r", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "FALLBACK_UPSTREAMS_TYPE", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "k", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "BOOTSTRAP_UPSTREAMS_TYPE", "q", "FALLBACK_UPSTREAMS", "BOOTSTRAP_UPSTREAMS", "", "p", "FALLBACK_DOMAINS", "DETECT_SEARCH_DOMAINS", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "a", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "AD_BLOCK_RULES_BLOCKING_MODE", "", "()J", "BLOCKED_RESPONSE_TTL_SECS", "()Ljava/lang/String;", "CUSTOM_BLOCKING_IPV4", "CUSTOM_BLOCKING_IPV6", "DNS_CACHE_SIZE", "BLOCK_ECH", "ALL_USER_RULES", "DISABLED_USER_RULES", "", "", "LI3/c;", "v", "()Ljava/util/Map;", "PREFERRED_SERVERS_BY_USER", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f41904a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Lazy5 DNS_LIBS;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final boolean TRY_HTTP3_FOR_DOH;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final boolean ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final boolean ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final boolean ENABLE_PARALLEL_UPSTREAM_QUERIES;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final FilterSecureDnsType FILTER_SECURE_DNS_TYPE;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public static final boolean POST_QUANTUM_CRYPTOGRAPHY_ENABLED;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final List<String> OUTBOUND_PROXY_UPSTREAMS;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public static final DnsFallbackUpstreamsType FALLBACK_UPSTREAMS_TYPE;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public static final DnsBootstrapUpstreamsType BOOTSTRAP_UPSTREAMS_TYPE;

        /* JADX INFO: renamed from: y.d$c$a */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "kotlin.jvm.PlatformType", "a", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<DnsProxySettings> {

            /* JADX INFO: renamed from: e */
            public static final a f41915e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsProxySettings invoke() {
                return DnsProxySettings.getDefault();
            }
        }

        static {
            c cVar = new c();
            f41904a = cVar;
            DNS_LIBS = LazyJVM.m27662b(a.f41915e);
            TRY_HTTP3_FOR_DOH = cVar.m40228l().isEnableHttp3();
            ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE = cVar.m40228l().isEnableServfailOnUpstreamsFailure();
            ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS = cVar.m40228l().isEnableFallbackOnUpstreamsFailure();
            ENABLE_PARALLEL_UPSTREAM_QUERIES = cVar.m40228l().isEnableParallelUpstreamQueries();
            FILTER_SECURE_DNS_TYPE = FilterSecureDnsType.FilterOnTheFly;
            POST_QUANTUM_CRYPTOGRAPHY_ENABLED = cVar.m40228l().isEnablePostQuantumCryptography();
            OUTBOUND_PROXY_UPSTREAMS = Collections4.m28627p("94.140.14.140", "94.140.14.141", "[2a10:50c0::1:ff]", "[2a10:50c0::2:ff]");
            FALLBACK_UPSTREAMS_TYPE = DnsFallbackUpstreamsType.Automatic;
            BOOTSTRAP_UPSTREAMS_TYPE = DnsBootstrapUpstreamsType.Automatic;
        }

        /* JADX INFO: renamed from: a */
        public final DnsProxySettings.BlockingMode m40217a() {
            return m40228l().getAdblockRulesBlockingMode();
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m40218b() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: c */
        public final long m40219c() {
            return m40228l().getBlockedResponseTtlSecs();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m40220d() {
            return m40228l().isBlockEch();
        }

        /* JADX INFO: renamed from: e */
        public final List<String> m40221e() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: f */
        public final DnsBootstrapUpstreamsType m40222f() {
            return BOOTSTRAP_UPSTREAMS_TYPE;
        }

        /* JADX INFO: renamed from: g */
        public final String m40223g() {
            return m40228l().getCustomBlockingIpv4();
        }

        /* JADX INFO: renamed from: h */
        public final String m40224h() {
            return m40228l().getCustomBlockingIpv6();
        }

        /* JADX INFO: renamed from: i */
        public final boolean m40225i() {
            return m40228l().isDetectSearchDomains();
        }

        /* JADX INFO: renamed from: j */
        public final List<String> m40226j() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: k */
        public final long m40227k() {
            return m40228l().getDnsCacheSize();
        }

        /* JADX INFO: renamed from: l */
        public final DnsProxySettings m40228l() {
            return (DnsProxySettings) DNS_LIBS.getValue();
        }

        /* JADX INFO: renamed from: m */
        public final boolean m40229m() {
            return ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m40230n() {
            return ENABLE_PARALLEL_UPSTREAM_QUERIES;
        }

        /* JADX INFO: renamed from: o */
        public final boolean m40231o() {
            return ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE;
        }

        /* JADX INFO: renamed from: p */
        public final List<String> m40232p() {
            return m40228l().getFallbackDomains();
        }

        /* JADX INFO: renamed from: q */
        public final List<String> m40233q() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: r */
        public final DnsFallbackUpstreamsType m40234r() {
            return FALLBACK_UPSTREAMS_TYPE;
        }

        /* JADX INFO: renamed from: s */
        public final FilterSecureDnsType m40235s() {
            return FILTER_SECURE_DNS_TYPE;
        }

        /* JADX INFO: renamed from: t */
        public final List<String> m40236t() {
            return OUTBOUND_PROXY_UPSTREAMS;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m40237u() {
            return POST_QUANTUM_CRYPTOGRAPHY_ENABLED;
        }

        /* JADX INFO: renamed from: v */
        public final Map<Integer, DnsServerType> m40238v() {
            return Maps2.m28278h();
        }

        /* JADX INFO: renamed from: w */
        public final boolean m40239w() {
            return TRY_HTTP3_FOR_DOH;
        }
    }

    /* JADX INFO: renamed from: y.d$d */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m34209d2 = {"Ly/d$d;", "", "<init>", "(Ly/d;)V", "Le7/E;", "c", "()V", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class d {

        /* JADX INFO: renamed from: y.d$d$a */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"y/d$d$a", "Lm/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "enable";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DnsFilteringManagerImpl f41918b;

            public a(DnsFilteringManagerImpl dnsFilteringManagerImpl) {
                this.f41918b = dnsFilteringManagerImpl;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo4633a(String extra) {
                int i10;
                Intrinsics3.m34267g(extra, "extra");
                Boolean boolM9043b1 = Strings2.m9043b1(extra);
                if (boolM9043b1 == null) {
                    String string = this.f41918b.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                boolean zBooleanValue = boolM9043b1.booleanValue();
                if (this.f41918b.m40210fa(zBooleanValue)) {
                    i10 = zBooleanValue ? C7996l.f28882I3 : C7996l.f28840H3;
                } else {
                    i10 = C7996l.f28797G3;
                }
                String string2 = this.f41918b.context.getString(i10);
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: y.d$d$b */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"y/d$d$b", "Lm/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "server";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DnsFilteringManagerImpl f41920b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f41921c;

            public b(DnsFilteringManagerImpl dnsFilteringManagerImpl, String str) {
                this.f41920b = dnsFilteringManagerImpl;
                this.f41921c = str;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo4633a(String extra) {
                Intrinsics3.m34267g(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f41920b.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                    return string;
                }
                String string2 = this.f41920b.context.getString(this.f41920b.m40213xb(extra, new DnsFilteringManager.c.FromResource(this.f41921c)) ? C7996l.f28924J3 : C7996l.f28966K3);
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            }

            @Override // p403m.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m40241a() {
            DnsFilteringManagerImpl.this.automationManager.mo34837K9("dns_filtering", new a(DnsFilteringManagerImpl.this));
        }

        /* JADX INFO: renamed from: b */
        public final void m40242b() {
            String string = DnsFilteringManagerImpl.this.context.getString(C7996l.f30584w5);
            Intrinsics3.m34266f(string, "getString(...)");
            DnsFilteringManagerImpl.this.automationManager.mo34837K9("dns_server", new b(DnsFilteringManagerImpl.this, string));
        }

        /* JADX INFO: renamed from: c */
        public final void m40243c() {
            m40241a();
            m40242b();
        }
    }

    /* JADX INFO: renamed from: y.d$e */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f41922e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilteringManagerImpl f41923i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Integer> list, DnsFilteringManagerImpl dnsFilteringManagerImpl) {
            super(0);
            this.f41922e = list;
            this.f41923i = dnsFilteringManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2M40216a = DnsFilteringManagerImpl.INSTANCE.m40216a();
            List<Integer> list = this.f41922e;
            DnsFilteringManagerImpl dnsFilteringManagerImpl = this.f41923i;
            try {
                DnsFilteringManagerImpl.INSTANCE.m40216a().debug("Updating missing DNS filters with ids " + list);
                UpdateResult updateResultM2179f = FlmUpdateDelegate.m2179f(dnsFilteringManagerImpl.flmUpdate, list, true, 0, false, 12, null);
                if (updateResultM2179f == null || !(!updateResultM2179f.getUpdated_list().isEmpty())) {
                    DnsFilteringManagerImpl.INSTANCE.m40216a().warn("Failed to update DNS filters with ids " + list);
                    return;
                }
                Logger2 logger2M40216a2 = DnsFilteringManagerImpl.INSTANCE.m40216a();
                List<FullFilterList> updated_list = updateResultM2179f.getUpdated_list();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(updated_list, 10));
                Iterator<T> it = updated_list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FullFilterList) it.next()).getId()));
                }
                logger2M40216a2.debug("The following DNS filters were updated: " + arrayList);
                dnsFilteringManagerImpl.m40195Bb();
            } catch (Throwable th) {
                logger2M40216a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: y.d$f */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f41925i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f41925i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilteringManagerImpl.INSTANCE.m40216a().info("Request 'provide DNS filter info' received");
            DnsFilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(DnsFilteringManager.b.class), new DnsFilteringManager.b(DnsFilteringManagerImpl.this.mo40105ib(this.f41925i)));
        }
    }

    /* JADX INFO: renamed from: y.d$g */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LI3/a;", "it", "LM8/h;", "LI3/e;", "a", "(LI3/a;)LM8/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<DnsProvider, Sequence2<? extends FeaturedDnsServer>> {

        /* JADX INFO: renamed from: e */
        public static final g f41926e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<FeaturedDnsServer> invoke(DnsProvider it) {
            Intrinsics3.m34267g(it, "it");
            return _Collections.m28193Z(it.m6259g());
        }
    }

    /* JADX INFO: renamed from: y.d$h */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Long;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<Long, Unit> {
        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m40245a(Long l10) {
            DnsFilteringManagerImpl.this.m40199Fb(l10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            m40245a(l10);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: y.d$i */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final i f41928e = new i();

        public i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(NetworkerCommonPart.m3784d(C0661e.f2609n, it, false, 2, null));
        }
    }

    /* JADX INFO: renamed from: y.d$j */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<List<? extends String>, Unit> {
        public j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
            invoke2((List<String>) list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            DnsFilteringManagerImpl.this.m40200Gb(it);
        }
    }

    /* JADX INFO: renamed from: y.d$k */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final k f41930e = new k();

        public k() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(NetworkerCommonPart.m3785f(C0661e.f2609n, it, false, 2, null));
        }
    }

    /* JADX INFO: renamed from: y.d$l */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<String, Unit> {
        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m40246a(String it) {
            Intrinsics3.m34267g(it, "it");
            DnsFilteringManagerImpl.this.m40201Hb(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m40246a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: y.d$m */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final m f41932e = new m();

        public m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(NetworkerCommonPart.m3787l(C0661e.f2609n, it, false, 2, null));
        }
    }

    /* JADX INFO: renamed from: y.d$n */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<String, Unit> {
        public n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m40247a(String it) {
            Intrinsics3.m34267g(it, "it");
            DnsFilteringManagerImpl.this.m40202Ib(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m40247a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: y.d$o */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Long;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<Long, Unit> {
        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m40248a(Long l10) {
            DnsFilteringManagerImpl.this.m40204Lb(l10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            m40248a(l10);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: y.d$p */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class p extends Lambda implements Function1<String, Boolean> {
        public p() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(DnsFilteringManagerImpl.this.dnsValidator.mo4404a(it));
        }
    }

    /* JADX INFO: renamed from: y.d$q */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<List<? extends String>, Unit> {
        public q() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
            invoke2((List<String>) list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            DnsFilteringManagerImpl.this.m40205Mb(it);
        }
    }

    /* JADX INFO: renamed from: y.d$r */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f41938i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(DnsFilterWithMeta dnsFilterWithMeta) {
            super(0);
            this.f41938i = dnsFilterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2M40216a = DnsFilteringManagerImpl.INSTANCE.m40216a();
            DnsFilteringManagerImpl dnsFilteringManagerImpl = DnsFilteringManagerImpl.this;
            try {
                FlmUpdateDelegate.m2179f(dnsFilteringManagerImpl.flmUpdate, CollectionsJVM.m28616e(Integer.valueOf(this.f41938i.m35470b())), true, 0, false, 12, null);
                dnsFilteringManagerImpl.m40195Bb();
            } catch (Throwable th) {
                logger2M40216a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: y.d$s */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Long;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<Long, Unit> {
        public s() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m40249a(Long l10) {
            DnsFilteringManagerImpl.this.m40206Nb(l10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            m40249a(l10);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: y.d$t */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManagerImpl2 f41940e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilteringManagerImpl f41941i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f41942j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f41943k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(DnsFilteringManagerImpl2 dnsFilteringManagerImpl2, DnsFilteringManagerImpl dnsFilteringManagerImpl, String str, long j10) {
            super(0);
            this.f41940e = dnsFilteringManagerImpl2;
            this.f41941i = dnsFilteringManagerImpl;
            this.f41942j = str;
            this.f41943k = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f41940e.m40274b(this.f41941i.m40212wb(this.f41942j, this.f41943k));
        }
    }

    public DnsFilteringManagerImpl(Context context, DnsSettingsStorage dnsSettingsStorage, DnsFiltersStorage dnsFiltersStorage, DnsServersStorage dnsServersStorage, AutomationManager automationManager, Localization localization, Bus bus, DnsServersManager dnsServersManager, FlmFilterCrudDelegate flmCrud, FlmUpdateDelegate flmUpdate, LocalVpnRoutingProvider routingProvider, DnsValidator dnsValidator, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(dnsSettingsStorage, "dnsSettingsStorage");
        Intrinsics3.m34267g(dnsFiltersStorage, "dnsFiltersStorage");
        Intrinsics3.m34267g(dnsServersStorage, "dnsServersStorage");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(dnsServersManager, "dnsServersManager");
        Intrinsics3.m34267g(flmCrud, "flmCrud");
        Intrinsics3.m34267g(flmUpdate, "flmUpdate");
        Intrinsics3.m34267g(routingProvider, "routingProvider");
        Intrinsics3.m34267g(dnsValidator, "dnsValidator");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.dnsSettingsStorage = dnsSettingsStorage;
        this.dnsFiltersStorage = dnsFiltersStorage;
        this.dnsServersStorage = dnsServersStorage;
        this.automationManager = automationManager;
        this.localization = localization;
        this.bus = bus;
        this.dnsServersManager = dnsServersManager;
        this.flmCrud = flmCrud;
        this.flmUpdate = flmUpdate;
        this.routingProvider = routingProvider;
        this.dnsValidator = dnsValidator;
        this.threading = threading;
        this.dnsFilteringAutomatableModuleAssistant = new d();
        threading.getBackground().mo34931d(new a());
    }

    /* JADX INFO: renamed from: Ab */
    private final String m40180Ab() {
        return _Collections.m28223u0(_Collections.m28170D0(mo40081a(), _Collections.m28202d1(mo40086c())), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: Eb */
    private void m40182Eb(List<String> list) {
        this.dnsFiltersStorage.mo2554f(list);
    }

    /* JADX INFO: renamed from: Kb */
    private void m40184Kb(List<String> list) {
        this.dnsFiltersStorage.mo2555g(list);
    }

    /* JADX INFO: renamed from: T9 */
    private final List<DnsFilterWithMeta> m40189T9() {
        List<StoredFilterMetadata> listM2151j = this.flmCrud.m2151j();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM2151j) {
            if (((StoredFilterMetadata) obj).getId() != Integer.MIN_VALUE) {
                arrayList.add(obj);
            }
        }
        return FlmModelMapper.m2169f(arrayList);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: A0 */
    public DnsBootstrapUpstreamsType mo40023A0() {
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsTypeMo2584A0 = this.dnsSettingsStorage.mo2584A0();
        return dnsBootstrapUpstreamsTypeMo2584A0 == null ? c.f41904a.m40222f() : dnsBootstrapUpstreamsTypeMo2584A0;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: A7 */
    public void mo40024A7() {
        this.dnsSettingsStorage.mo2591H3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: B */
    public String mo40025B() {
        String strMo2585B = this.dnsSettingsStorage.mo2585B();
        if (strMo2585B != null) {
            return strMo2585B;
        }
        String strM40224h = c.f41904a.m40224h();
        Intrinsics3.m34266f(strM40224h, "<get-CUSTOM_BLOCKING_IPV6>(...)");
        return strM40224h;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: B1 */
    public FilterSecureDnsType mo40026B1() {
        FilterSecureDnsType filterSecureDnsTypeMo2586B1 = this.dnsSettingsStorage.mo2586B1();
        return filterSecureDnsTypeMo2586B1 == null ? c.f41904a.m40235s() : filterSecureDnsTypeMo2586B1;
    }

    /* JADX INFO: renamed from: Bb */
    public final void m40195Bb() {
        this.bus.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(StorageKey2.DnsFiltersMeta));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: C0 */
    public synchronized boolean mo40027C0() {
        if (mo40086c().size() == mo40081a().size()) {
            return false;
        }
        m40184Kb(mo40081a());
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: C5 */
    public boolean mo40028C5() {
        return mo40065R() && AndroidVersion.f36465a.m33748e() && this.routingProvider.mo13720s0();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: C6 */
    public void mo40029C6() {
        this.dnsSettingsStorage.mo2616W0(null);
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: C7, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(DnsSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        boolean zBooleanValue7;
        boolean zBooleanValue8;
        boolean zBooleanValue9;
        boolean zBooleanValue10;
        OptionalHolder<DnsServer> optionalHolderM11134E;
        boolean zBooleanValue11;
        boolean zBooleanValue12;
        Intrinsics3.m34267g(params, "params");
        Boolean dnsModuleEnabled = params.getDnsModuleEnabled();
        if (dnsModuleEnabled != null && mo40089d2() != (zBooleanValue12 = dnsModuleEnabled.booleanValue())) {
            mo40053L6(zBooleanValue12);
        }
        Boolean dnsFilteringEnabled = params.getDnsFilteringEnabled();
        if (dnsFilteringEnabled != null && mo40103i3() != (zBooleanValue11 = dnsFilteringEnabled.booleanValue())) {
            mo40113m5(zBooleanValue11);
        }
        Integer selectedServerId = params.getSelectedServerId();
        if (selectedServerId != null) {
            this.dnsServersStorage.mo2575v3(Integer.valueOf(selectedServerId.intValue()));
        }
        if (params.getSelectedServerId() == null && (optionalHolderM11134E = params.m11134E()) != null && !Intrinsics3.m34262b(mo40034D7(), optionalHolderM11134E.m1363a())) {
            mo40080Z9(optionalHolderM11134E.m1363a());
        }
        List<DnsServer> listM11147j = params.m11147j();
        if (listM11147j != null && !Intrinsics3.m34262b(mo40056N1(), listM11147j)) {
            m40203Jb(listM11147j);
        }
        DnsFallbackUpstreamsType fallbackUpstreamsType = params.getFallbackUpstreamsType();
        if (fallbackUpstreamsType != null && mo40077X1() != fallbackUpstreamsType) {
            mo40038F3(fallbackUpstreamsType);
        }
        List<String> listM11158u = params.m11158u();
        if (listM11158u != null && !Intrinsics3.m34262b(mo40043J0(), listM11158u)) {
            m40205Mb(listM11158u);
        }
        List<String> listM11144g = params.m11144g();
        if (listM11144g != null && !Intrinsics3.m34262b(mo40049L(), listM11144g)) {
            m40200Gb(listM11144g);
        }
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = params.getDnsBootstrapUpstreamsType();
        if (dnsBootstrapUpstreamsType != null && mo40023A0() != dnsBootstrapUpstreamsType) {
            mo40101i1(dnsBootstrapUpstreamsType);
        }
        List<String> listM11157t = params.m11157t();
        if (listM11157t != null && !Intrinsics3.m34262b(mo40060P(), listM11157t)) {
            mo40075W0(listM11157t);
        }
        Boolean detectSearchDomains = params.getDetectSearchDomains();
        if (detectSearchDomains != null && mo40140x2() != (zBooleanValue10 = detectSearchDomains.booleanValue())) {
            mo40085b5(zBooleanValue10);
        }
        DnsProxySettings.BlockingMode adBlockRulesBlockingMode = params.getAdBlockRulesBlockingMode();
        if (adBlockRulesBlockingMode != null && mo40044J1() != adBlockRulesBlockingMode) {
            mo40091e1(adBlockRulesBlockingMode);
        }
        DnsProxySettings.BlockingMode hostsRulesBlockingMode = params.getHostsRulesBlockingMode();
        if (hostsRulesBlockingMode != null && mo40112m3() != hostsRulesBlockingMode) {
            mo40115n0(hostsRulesBlockingMode);
        }
        Long requestTimeout = params.getRequestTimeout();
        if (requestTimeout != null) {
            long jLongValue = requestTimeout.longValue();
            if (mo40132t() != jLongValue) {
                m40206Nb(Long.valueOf(jLongValue));
            }
        }
        Long blockedResponseTtlSecs = params.getBlockedResponseTtlSecs();
        if (blockedResponseTtlSecs != null) {
            long jLongValue2 = blockedResponseTtlSecs.longValue();
            if (mo40093f1() != jLongValue2) {
                m40199Fb(Long.valueOf(jLongValue2));
            }
        }
        String customBlockingIpv4 = params.getCustomBlockingIpv4();
        if (customBlockingIpv4 != null && !Intrinsics3.m34262b(mo40074W(), customBlockingIpv4)) {
            m40201Hb(customBlockingIpv4);
        }
        String customBlockingIpv6 = params.getCustomBlockingIpv6();
        if (customBlockingIpv6 != null && !Intrinsics3.m34262b(mo40025B(), customBlockingIpv6)) {
            m40202Ib(customBlockingIpv6);
        }
        Long dnsCacheSize = params.getDnsCacheSize();
        if (dnsCacheSize != null) {
            long jLongValue3 = dnsCacheSize.longValue();
            if (mo40076W1() != jLongValue3) {
                m40204Lb(Long.valueOf(jLongValue3));
            }
        }
        Boolean userFiltersEnabled = params.getUserFiltersEnabled();
        if (userFiltersEnabled != null && mo40088d() != (zBooleanValue9 = userFiltersEnabled.booleanValue())) {
            mo40107j2(zBooleanValue9);
        }
        List<String> listM11141d = params.m11141d();
        if (listM11141d != null && !Intrinsics3.m34262b(mo40081a(), listM11141d)) {
            m40182Eb(listM11141d);
        }
        List<String> listM11149l = params.m11149l();
        if (listM11149l != null && !Intrinsics3.m34262b(mo40086c(), listM11149l)) {
            m40184Kb(listM11149l);
        }
        Boolean blockEch = params.getBlockEch();
        if (blockEch != null && mo40126r0() != (zBooleanValue8 = blockEch.booleanValue())) {
            mo40058O9(zBooleanValue8);
        }
        Boolean tryHttp3ForDoH = params.getTryHttp3ForDoH();
        if (tryHttp3ForDoH != null && mo40071U() != (zBooleanValue7 = tryHttp3ForDoH.booleanValue())) {
            mo40059Oa(zBooleanValue7);
        }
        Boolean enableServfailOnUpstreamsFailure = params.getEnableServfailOnUpstreamsFailure();
        if (enableServfailOnUpstreamsFailure != null && mo40127r1() != (zBooleanValue6 = enableServfailOnUpstreamsFailure.booleanValue())) {
            mo40097g6(zBooleanValue6);
        }
        Boolean enableFallbackForNonFallbackDomains = params.getEnableFallbackForNonFallbackDomains();
        if (enableFallbackForNonFallbackDomains != null && mo40039G() != (zBooleanValue5 = enableFallbackForNonFallbackDomains.booleanValue())) {
            mo40137v5(zBooleanValue5);
        }
        Boolean enableUpstreamsValidation = params.getEnableUpstreamsValidation();
        if (enableUpstreamsValidation != null && mo40054M2() != (zBooleanValue4 = enableUpstreamsValidation.booleanValue())) {
            mo40117n5(zBooleanValue4);
        }
        List<String> listM11130A = params.m11130A();
        if (listM11130A != null && !Intrinsics3.m34262b(mo40102i2(), listM11130A)) {
            mo40072U2(listM11130A);
        }
        FilterSecureDnsType filterSecureDnsType = params.getFilterSecureDnsType();
        if (filterSecureDnsType != null && mo40026B1() != filterSecureDnsType) {
            mo40136v(filterSecureDnsType);
        }
        Boolean filterSecureDnsEnabled = params.getFilterSecureDnsEnabled();
        if (filterSecureDnsEnabled != null && mo40050L2() != (zBooleanValue3 = filterSecureDnsEnabled.booleanValue())) {
            mo40134tb(zBooleanValue3);
        }
        Boolean postQuantumCryptographyEnabled = params.getPostQuantumCryptographyEnabled();
        if (postQuantumCryptographyEnabled != null && mo40036E3() != (zBooleanValue2 = postQuantumCryptographyEnabled.booleanValue())) {
            mo40079X7(zBooleanValue2);
        }
        Boolean useSystemDnsResolverForAutomaticDns = params.getUseSystemDnsResolverForAutomaticDns();
        if (useSystemDnsResolverForAutomaticDns != null && mo40065R() != (zBooleanValue = useSystemDnsResolverForAutomaticDns.booleanValue())) {
            mo40057N3(zBooleanValue);
        }
        Map<Integer, DnsServerType> mapM11132C = params.m11132C();
        if (mapM11132C != null && !Intrinsics3.m34262b(this.dnsServersStorage.mo2576w3(), mapM11132C)) {
            this.dnsServersStorage.mo2572A3(mapM11132C);
        }
        List<Tuples<DnsFilterWithMeta, String>> listM11162y = params.m11162y();
        if (listM11162y != null) {
            List<DnsFilterWithMeta> listMo40073V5 = mo40073V5();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo40073V5) {
                if (mo40069S7(((DnsFilterWithMeta) obj).getFilter())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((DnsFilterWithMeta) it.next()).m35470b()));
            }
            if (!arrayList2.isEmpty()) {
                this.flmCrud.m2143b(arrayList2);
            }
            Iterator<T> it2 = listM11162y.iterator();
            while (it2.hasNext()) {
                Tuples tuples = (Tuples) it2.next();
                DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) tuples.m27664a();
                String str = (String) tuples.m27665b();
                if (mo40069S7(dnsFilterWithMeta.getFilter())) {
                    FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
                    String subscriptionUrl = dnsFilterWithMeta.getFilter().getSubscriptionUrl();
                    if (subscriptionUrl == null) {
                        subscriptionUrl = "";
                    }
                    String str2 = subscriptionUrl;
                    File file = str != null ? new File(str) : null;
                    Date lastTimeDownloaded = dnsFilterWithMeta.getFilter().getLastTimeDownloaded();
                    long time = lastTimeDownloaded != null ? lastTimeDownloaded.getTime() / ((long) 1000) : 0L;
                    boolean enabled = dnsFilterWithMeta.getMeta().getEnabled();
                    String str3 = dnsFilterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
                    String str4 = str3.length() > 0 ? str3 : null;
                    String description = dnsFilterWithMeta.getFilter().getDescription();
                    flmFilterCrudDelegate.m2159r(str2, file, time, enabled, false, str4, (description == null || description.length() <= 0) ? null : description);
                } else {
                    this.flmCrud.m2144c(CollectionsJVM.m28616e(Integer.valueOf(dnsFilterWithMeta.m35470b())), dnsFilterWithMeta.getMeta().getEnabled());
                }
            }
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: C8 */
    public void mo40030C8() {
        this.dnsSettingsStorage.mo2608R3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: Ca */
    public void mo40031Ca() {
        this.dnsSettingsStorage.mo2622e1(null);
    }

    /* JADX INFO: renamed from: Cb */
    public final boolean m40197Cb(Long value, Function1<? super Long, Unit> write) {
        if (value != null && value.longValue() <= 0) {
            return false;
        }
        write.invoke(value);
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: D0 */
    public synchronized boolean mo40032D0() {
        if (mo40081a().isEmpty()) {
            return false;
        }
        m40182Eb(Collections4.m28624m());
        m40184Kb(Collections4.m28624m());
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: D4 */
    public boolean mo40033D4(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        return m40207Ob(value, new p(), new q());
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: D7 */
    public DnsServer mo40034D7() {
        Object next;
        Integer numMo2578y3 = this.dnsServersStorage.mo2578y3();
        Object obj = null;
        if (numMo2578y3 == null) {
            return null;
        }
        int iIntValue = numMo2578y3.intValue();
        DnsServersManager.DnsData dnsDataM4373k = this.dnsServersManager.m4373k();
        Iterator<T> it = dnsDataM4373k.m4386b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DnsServer) next).getId() != iIntValue);
        DnsServer dnsServer = (DnsServer) next;
        if (dnsServer != null) {
            return dnsServer;
        }
        for (Object obj2 : _Sequences.m8233s(_Collections.m28193Z(dnsDataM4373k.m4388d()), g.f41926e)) {
            if (((FeaturedDnsServer) obj2).getId() == iIntValue) {
                obj = obj2;
                break;
            }
        }
        return (DnsServer) obj;
    }

    /* JADX INFO: renamed from: Db */
    public final void m40198Db() {
        List<StoredFilterMetadata> listM2151j = this.flmCrud.m2151j();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM2151j, 10));
        Iterator<T> it = listM2151j.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((StoredFilterMetadata) it.next()).getId()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() != Integer.MIN_VALUE) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            this.flmCrud.m2144c(arrayList2, false);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (FilteringDefaults.f913a.m1504b().contains(Integer.valueOf(((Number) obj2).intValue()))) {
                arrayList3.add(obj2);
            }
        }
        if (!arrayList3.isEmpty()) {
            this.flmCrud.m2144c(arrayList3, true);
        }
        m40195Bb();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: E1 */
    public synchronized void mo40035E1(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        if (mo40086c().contains(rule)) {
            m40184Kb(_Collections.m28171E0(mo40086c(), rule));
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: E3 */
    public boolean mo40036E3() {
        Boolean boolMo2587E3 = this.dnsSettingsStorage.mo2587E3();
        return boolMo2587E3 != null ? boolMo2587E3.booleanValue() : c.f41904a.m40237u();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: E5 */
    public void mo40037E5() {
        this.dnsSettingsStorage.mo2609S3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: F3 */
    public void mo40038F3(DnsFallbackUpstreamsType value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2588F3(value);
    }

    /* JADX INFO: renamed from: Fb */
    public void m40199Fb(Long value) {
        DnsSettingsStorage dnsSettingsStorage = this.dnsSettingsStorage;
        if (value == null) {
            value = Long.valueOf(c.f41904a.m40219c());
        }
        dnsSettingsStorage.mo2609S3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: G */
    public boolean mo40039G() {
        Boolean boolMo2589G = this.dnsSettingsStorage.mo2589G();
        return boolMo2589G != null ? boolMo2589G.booleanValue() : c.f41904a.m40229m();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: G1 */
    public DnsFilteringManager.ParamsForNetworkEnvironment mo40040G1() {
        return new DnsFilteringManager.ParamsForNetworkEnvironment(DnsFilteringManager.a.m40143a(this, false, false, 2, null));
    }

    /* JADX INFO: renamed from: Gb */
    public void m40200Gb(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2602N3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: H9 */
    public boolean mo40041H9(Long value) {
        return m40197Cb(value, new s());
    }

    /* JADX INFO: renamed from: Hb */
    public void m40201Hb(String value) {
        Intrinsics3.m34267g(value, "value");
        DnsSettingsStorage dnsSettingsStorage = this.dnsSettingsStorage;
        if (value.length() == 0) {
            value = c.f41904a.m40223g();
        }
        dnsSettingsStorage.mo2591H3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: I5 */
    public void mo40042I5() {
        this.dnsSettingsStorage.mo2603O3(null);
    }

    /* JADX INFO: renamed from: Ib */
    public void m40202Ib(String value) {
        Intrinsics3.m34267g(value, "value");
        DnsSettingsStorage dnsSettingsStorage = this.dnsSettingsStorage;
        if (value.length() == 0) {
            value = c.f41904a.m40224h();
        }
        dnsSettingsStorage.mo2620X3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: J0 */
    public List<String> mo40043J0() {
        List<String> listMo2593J0 = this.dnsSettingsStorage.mo2593J0();
        return listMo2593J0 == null ? c.f41904a.m40233q() : listMo2593J0;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: J1 */
    public DnsProxySettings.BlockingMode mo40044J1() {
        DnsProxySettings.BlockingMode blockingModeMo2594J1 = this.dnsSettingsStorage.mo2594J1();
        if (blockingModeMo2594J1 != null) {
            return blockingModeMo2594J1;
        }
        DnsProxySettings.BlockingMode blockingModeM40217a = c.f41904a.m40217a();
        Intrinsics3.m34266f(blockingModeM40217a, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)");
        return blockingModeM40217a;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: J6 */
    public void mo40045J6(DnsServer server, int position) {
        Intrinsics3.m34267g(server, "server");
        this.dnsServersManager.m4369g(server, position, false);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: J9 */
    public void mo40046J9(DnsSettings dnsSettings) {
        Object next;
        Intrinsics3.m34267g(dnsSettings, "dnsSettings");
        OptionalHolder<DnsServer> optionalHolderM40252b = dnsSettings.m40252b();
        if (optionalHolderM40252b != null) {
            DnsServer dnsServerM1363a = optionalHolderM40252b.m1363a();
            if (dnsServerM1363a != null) {
                DnsServer dnsServerMo40034D7 = mo40034D7();
                if (dnsServerMo40034D7 == null || dnsServerMo40034D7.getId() != dnsServerM1363a.getId()) {
                    mo40080Z9(dnsServerM1363a);
                }
            } else {
                mo40080Z9(null);
            }
        }
        List<DnsFilterInfo> listM40251a = dnsSettings.m40251a();
        if (listM40251a != null) {
            if (Intrinsics3.m34262b(dnsSettings.getOverrideDnsFilters(), Boolean.TRUE)) {
                List<DnsFilterWithMeta> listMo40073V5 = mo40073V5();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo40073V5) {
                    if (mo40069S7(((DnsFilterWithMeta) obj).getFilter())) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((DnsFilterWithMeta) it.next()).m35470b()));
                }
                if (!arrayList2.isEmpty()) {
                    this.flmCrud.m2143b(arrayList2);
                }
            }
            for (DnsFilterInfo dnsFilterInfo : listM40251a) {
                Iterator<T> it2 = mo40073V5().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics3.m34262b(((DnsFilterWithMeta) next).getFilter().getSubscriptionUrl(), dnsFilterInfo.getUrl()));
                DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) next;
                if (dnsFilterWithMeta != null) {
                    mo40063Q7(dnsFilterWithMeta, true);
                } else {
                    mo40122o9(dnsFilterInfo);
                }
            }
        }
        List<String> listM40255e = dnsSettings.m40255e();
        if (listM40255e != null) {
            ArrayList arrayList3 = new ArrayList();
            List<String> listM28198b1 = _Collections.m28198b1(mo40086c());
            for (String str : _Collections.m28202d1(listM40255e)) {
                if (!mo40081a().contains(str) || Intrinsics3.m34262b(dnsSettings.getOverrideUserRules(), Boolean.TRUE)) {
                    arrayList3.add(str);
                } else if (Intrinsics3.m34262b(dnsSettings.getOverrideUserRules(), Boolean.FALSE) || dnsSettings.getOverrideUserRules() == null) {
                    if (!mo40086c().isEmpty()) {
                        listM28198b1.remove(str);
                    }
                }
            }
            if (Intrinsics3.m34262b(dnsSettings.getOverrideUserRules(), Boolean.TRUE)) {
                mo40084b1(arrayList3, Collections4.m28624m());
            } else {
                mo40084b1(_Collections.m28174H0(mo40081a(), arrayList3), listM28198b1);
            }
        }
    }

    /* JADX INFO: renamed from: Jb */
    public void m40203Jb(List<? extends DnsServer> value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsServersManager.m4379q(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: K7 */
    public boolean mo40047K7(String value) {
        Intrinsics3.m34267g(value, "value");
        return m40211o7(value, k.f41930e, new l());
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: K8 */
    public void mo40048K8() {
        this.dnsSettingsStorage.mo2632v(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: L */
    public List<String> mo40049L() {
        List<String> listMo2597L = this.dnsSettingsStorage.mo2597L();
        return listMo2597L == null ? c.f41904a.m40221e() : listMo2597L;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: L2 */
    public boolean mo40050L2() {
        Boolean boolMo2598L2 = this.dnsSettingsStorage.mo2598L2();
        if (boolMo2598L2 != null) {
            return boolMo2598L2.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: L3 */
    public DnsFilterWithMeta mo40051L3(int id) {
        Object next;
        Iterator<T> it = mo40073V5().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DnsFilterWithMeta) next).m35470b() == id) {
                return (DnsFilterWithMeta) next;
            }
        }
        next = null;
        return (DnsFilterWithMeta) next;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: L4 */
    public void mo40052L4() {
        this.dnsSettingsStorage.mo2602N3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: L6 */
    public void mo40053L6(boolean z9) {
        this.dnsSettingsStorage.mo2610T3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Lb */
    public void m40204Lb(Long value) {
        DnsSettingsStorage dnsSettingsStorage = this.dnsSettingsStorage;
        if (value == null) {
            value = Long.valueOf(c.f41904a.m40227k());
        }
        dnsSettingsStorage.mo2592I3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: M2 */
    public boolean mo40054M2() {
        Boolean boolMo2600M2 = this.dnsSettingsStorage.mo2600M2();
        if (boolMo2600M2 != null) {
            return boolMo2600M2.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: M3 */
    public void mo40055M3() {
        this.dnsServersStorage.mo2572A3(c.f41904a.m40238v());
        m40203Jb(Collections4.m28624m());
        mo40080Z9(null);
    }

    /* JADX INFO: renamed from: Mb */
    public void m40205Mb(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2618W3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: N1 */
    public List<DnsServer> mo40056N1() {
        return this.dnsServersManager.m4373k().m4386b();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: N3 */
    public void mo40057N3(boolean z9) {
        this.dnsSettingsStorage.mo2599L3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Nb */
    public void m40206Nb(Long value) {
        DnsSettingsStorage dnsSettingsStorage = this.dnsSettingsStorage;
        if (value == null) {
            value = 5000L;
        }
        dnsSettingsStorage.mo2606Q3(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: O9 */
    public void mo40058O9(boolean z9) {
        this.dnsSettingsStorage.mo2614V3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: Oa */
    public void mo40059Oa(boolean z9) {
        this.dnsSettingsStorage.mo2608R3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Ob */
    public final boolean m40207Ob(List<String> value, Function1<? super String, Boolean> isValid, Function1<? super List<String>, Unit> write) {
        if (value.isEmpty()) {
            return false;
        }
        if (!value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (!isValid.invoke((String) it.next()).booleanValue()) {
                    return false;
                }
            }
        }
        write.invoke(value);
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: P */
    public List<String> mo40060P() {
        List<String> listMo2604P = this.dnsSettingsStorage.mo2604P();
        if (listMo2604P != null) {
            return listMo2604P;
        }
        List<String> listM40232p = c.f41904a.m40232p();
        Intrinsics3.m34266f(listM40232p, "<get-FALLBACK_DOMAINS>(...)");
        return listM40232p;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: P5 */
    public List<Feature2> mo40061P5(int serverId) {
        Object next;
        List<Feature2> listM6273g;
        List<DnsProvider> listM4388d = this.dnsServersManager.m4373k().m4388d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM4388d.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, ((DnsProvider) it.next()).m6259g());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof FeaturedDnsServer) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((FeaturedDnsServer) next).getId() != serverId);
        FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next;
        return (featuredDnsServer == null || (listM6273g = featuredDnsServer.m6273g()) == null) ? Collections4.m28624m() : listM6273g;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: P9 */
    public DnsProvider mo40062P9(DnsServer server) {
        Object next;
        Intrinsics3.m34267g(server, "server");
        Iterator<T> it = mo40135u3().iterator();
        while (it.hasNext()) {
            next = it.next();
            List<FeaturedDnsServer> listM6259g = ((DnsProvider) next).m6259g();
            if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
                Iterator<T> it2 = listM6259g.iterator();
                while (it2.hasNext()) {
                    if (((FeaturedDnsServer) it2.next()).getId() == server.getId()) {
                        return (DnsProvider) next;
                    }
                }
            }
        }
        next = null;
        return (DnsProvider) next;
    }

    /* JADX INFO: renamed from: Pb */
    public final DnsUpstreamsValidationResult m40208Pb(DnsServer server) {
        DnsUpstreamsValidationResult.b bVar;
        if (BooleanExtensions.m39793a(mo40054M2()) != null && (bVar = DnsUpstreamsValidationResult.b.f41956a) != null) {
            return bVar;
        }
        List<String> list = (List) CollectionExtensions.m39815b(server.m6263d());
        return list != null ? m40209Qb(list, mo40132t()) : DnsUpstreamsValidationResult.a.f41955a;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: Q7 */
    public void mo40063Q7(DnsFilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        this.flmCrud.m2144c(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m35470b())), enabled);
        m40195Bb();
        if (enabled) {
            this.threading.getBackground().mo34931d(new r(filterWithMeta));
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: Q8 */
    public void mo40064Q8() {
        this.dnsSettingsStorage.mo2614V3(null);
    }

    /* JADX INFO: renamed from: Qb */
    public final DnsUpstreamsValidationResult m40209Qb(List<String> upstreams, long timeout) {
        DnsUpstreamsValidationResult.a aVar = DnsUpstreamsValidationResult.a.f41955a;
        Logger2 logger2 = f41888r;
        try {
            Tuples<DnsFilteringManagerImpl2, Holder<Boolean>> tuplesM40275a = DnsFilteringManagerImpl2.INSTANCE.m40275a(upstreams.size());
            DnsFilteringManagerImpl2 dnsFilteringManagerImpl2M27664a = tuplesM40275a.m27664a();
            Holder<Boolean> holderM27665b = tuplesM40275a.m27665b();
            Iterator<T> it = upstreams.iterator();
            while (it.hasNext()) {
                try {
                    this.threading.getBackground().mo34931d(new t(dnsFilteringManagerImpl2M27664a, this, (String) it.next(), timeout));
                } catch (Throwable th) {
                    th = th;
                    logger2.error("Upstreams " + upstreams + " validation failed", th);
                    return aVar;
                }
            }
            dnsFilteringManagerImpl2M27664a.m40273a();
            return holderM27665b.m1361a().booleanValue() ? DnsUpstreamsValidationResult.b.f41956a : DnsUpstreamsValidationResult.a.f41955a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: R */
    public boolean mo40065R() {
        Boolean boolMo2607R = this.dnsSettingsStorage.mo2607R();
        if (boolMo2607R != null) {
            return boolMo2607R.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: R3 */
    public DnsServer mo40066R3(int id) {
        Object next;
        Iterator<T> it = mo40056N1().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DnsServer) next).getId() == id) {
                return (DnsServer) next;
            }
        }
        next = null;
        return (DnsServer) next;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: R4 */
    public boolean mo40067R4(Long value) {
        return m40197Cb(value, new h());
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: S3 */
    public void mo40068S3() {
        this.dnsSettingsStorage.mo2592I3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: S7 */
    public boolean mo40069S7(Filter2 filter) {
        Intrinsics3.m34267g(filter, "filter");
        return filter.getGroup() == FilterGroup.Custom;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: T8 */
    public synchronized void mo40070T8(int providerId, DnsServerType serverType) {
        try {
            Intrinsics3.m34267g(serverType, "serverType");
            Map<Integer, DnsServerType> mapMo2576w3 = this.dnsServersStorage.mo2576w3();
            if (mapMo2576w3 == null) {
                mapMo2576w3 = c.f41904a.m40238v();
            }
            DnsServersStorage dnsServersStorage = this.dnsServersStorage;
            Map<Integer, ? extends DnsServerType> mapM28293w = Maps2.m28293w(mapMo2576w3);
            mapM28293w.put(Integer.valueOf(providerId), serverType);
            dnsServersStorage.mo2572A3(mapM28293w);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: U */
    public boolean mo40071U() {
        Boolean boolMo2611U = this.dnsSettingsStorage.mo2611U();
        return boolMo2611U != null ? boolMo2611U.booleanValue() : c.f41904a.m40239w();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: U2 */
    public void mo40072U2(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2612U2((List) CollectionExtensions.m39815b(value));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: V5 */
    public List<DnsFilterWithMeta> mo40073V5() {
        return m40189T9();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: W */
    public String mo40074W() {
        String strMo2615W = this.dnsSettingsStorage.mo2615W();
        if (strMo2615W != null) {
            return strMo2615W;
        }
        String strM40223g = c.f41904a.m40223g();
        Intrinsics3.m34266f(strM40223g, "<get-CUSTOM_BLOCKING_IPV4>(...)");
        return strM40223g;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: W0 */
    public void mo40075W0(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2616W0(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: W1 */
    public long mo40076W1() {
        Long lMo2617W1 = this.dnsSettingsStorage.mo2617W1();
        return lMo2617W1 != null ? lMo2617W1.longValue() : c.f41904a.m40227k();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: X1 */
    public DnsFallbackUpstreamsType mo40077X1() {
        DnsFallbackUpstreamsType dnsFallbackUpstreamsTypeMo2619X1 = this.dnsSettingsStorage.mo2619X1();
        return dnsFallbackUpstreamsTypeMo2619X1 == null ? c.f41904a.m40234r() : dnsFallbackUpstreamsTypeMo2619X1;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: X3 */
    public void mo40078X3() {
        this.dnsSettingsStorage.mo2606Q3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: X7 */
    public void mo40079X7(boolean z9) {
        this.dnsSettingsStorage.mo2605P3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: Z9 */
    public void mo40080Z9(DnsServer dnsServer) {
        this.dnsServersManager.m4380r(dnsServer);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: a */
    public List<String> mo40081a() {
        List<String> listMo2549a = this.dnsFiltersStorage.mo2549a();
        return listMo2549a == null ? c.f41904a.m40218b() : listMo2549a;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: a6 */
    public void mo40082a6() {
        this.dnsSettingsStorage.mo2601M3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ab */
    public void mo40083ab() {
        this.dnsSettingsStorage.mo2613U3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: b1 */
    public synchronized void mo40084b1(List<String> rules, List<String> disabledRules) {
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(disabledRules, "disabledRules");
        m40182Eb(rules);
        m40184Kb(disabledRules);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: b5 */
    public void mo40085b5(boolean z9) {
        this.dnsSettingsStorage.mo2601M3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: c */
    public List<String> mo40086c() {
        List<String> listMo2551c = this.dnsFiltersStorage.mo2551c();
        return listMo2551c == null ? c.f41904a.m40226j() : listMo2551c;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ca */
    public List<String> mo40087ca(boolean skipVpnInterfaces, boolean useFallbackDns) {
        if (mo40028C5()) {
            return CollectionsJVM.m28616e("system://");
        }
        List<String> systemDnsServers = CoreNetworkUtils.getSystemDnsServers(this.context, skipVpnInterfaces, useFallbackDns);
        return systemDnsServers == null ? Collections4.m28624m() : systemDnsServers;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: d */
    public boolean mo40088d() {
        Boolean boolMo2552d = this.dnsFiltersStorage.mo2552d();
        if (boolMo2552d != null) {
            return boolMo2552d.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: d2 */
    public boolean mo40089d2() {
        Boolean boolMo2621d2 = this.dnsSettingsStorage.mo2621d2();
        if (boolMo2621d2 != null) {
            return boolMo2621d2.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: d6 */
    public void mo40090d6() {
        this.dnsSettingsStorage.mo2590G3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: e1 */
    public void mo40091e1(DnsProxySettings.BlockingMode value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2622e1(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: e4 */
    public DnsProvider mo40092e4() {
        return this.dnsServersManager.m4373k().getSystemProvider();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: f1 */
    public long mo40093f1() {
        Long lMo2623f1 = this.dnsSettingsStorage.mo2623f1();
        return lMo2623f1 != null ? lMo2623f1.longValue() : c.f41904a.m40219c();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: f7 */
    public void mo40094f7() {
        List<DnsFilterWithMeta> listMo40073V5 = mo40073V5();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo40073V5) {
            if (mo40069S7(((DnsFilterWithMeta) obj).getFilter())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((DnsFilterWithMeta) it.next()).m35470b()));
        }
        if (!arrayList2.isEmpty()) {
            this.flmCrud.m2143b(arrayList2);
        }
        m40198Db();
        mo40032D0();
        mo40107j2(true);
    }

    /* JADX INFO: renamed from: fa */
    public final boolean m40210fa(boolean enable) {
        if (enable == mo40089d2()) {
            f41888r.debug("DNS module already enabled, skip changing enabled state");
            return false;
        }
        mo40053L6(enable);
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: g3 */
    public synchronized void mo40095g3(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        m40184Kb(_Collections.m28171E0(mo40086c(), rule));
        m40182Eb(_Collections.m28171E0(mo40081a(), rule));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: g5 */
    public void mo40096g5() {
        this.dnsSettingsStorage.mo2610T3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: g6 */
    public void mo40097g6(boolean z9) {
        this.dnsSettingsStorage.mo2613U3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: g8 */
    public void mo40098g8() {
        this.dnsSettingsStorage.mo2588F3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: h0 */
    public synchronized void mo40099h0(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        m40182Eb(_Collections.m28175I0(mo40081a(), rule));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: h8 */
    public void mo40100h8() {
        this.dnsSettingsStorage.mo2628n0(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: i1 */
    public void mo40101i1(DnsBootstrapUpstreamsType value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2624i1(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: i2 */
    public List<String> mo40102i2() {
        List<String> listMo2625i2 = this.dnsSettingsStorage.mo2625i2();
        return listMo2625i2 == null ? Collections4.m28624m() : listMo2625i2;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: i3 */
    public boolean mo40103i3() {
        Boolean boolMo2626i3 = this.dnsSettingsStorage.mo2626i3();
        if (boolMo2626i3 != null) {
            return boolMo2626i3.booleanValue();
        }
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ia */
    public boolean mo40104ia(String value) {
        Intrinsics3.m34267g(value, "value");
        return m40211o7(value, m.f41932e, new n());
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ib */
    public DnsFilterInfo mo40105ib(String url) {
        Intrinsics3.m34267g(url, "url");
        FilterListMetadataWithBody filterListMetadataWithBodyM2146e = this.flmCrud.m2146e(url);
        if (filterListMetadataWithBodyM2146e == null) {
            return null;
        }
        String filter_body = filterListMetadataWithBodyM2146e.getFilter_body();
        FilterListMetadata metadata = filterListMetadataWithBodyM2146e.getMetadata();
        String title = metadata != null ? metadata.getTitle() : null;
        FilterListMetadata metadata2 = filterListMetadataWithBodyM2146e.getMetadata();
        String description = metadata2 != null ? metadata2.getDescription() : null;
        FilterListMetadata metadata3 = filterListMetadataWithBodyM2146e.getMetadata();
        String version = metadata3 != null ? metadata3.getVersion() : null;
        FilterListMetadata metadata4 = filterListMetadataWithBodyM2146e.getMetadata();
        return new DnsFilterInfo(filter_body, url, title, description, version, metadata4 != null ? metadata4.getHomepage() : null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: j1 */
    public synchronized void mo40106j1(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        if (mo40081a().contains(rule)) {
            if (mo40086c().contains(rule)) {
                return;
            }
            m40184Kb(_Collections.m28175I0(mo40086c(), rule));
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: j2 */
    public void mo40107j2(boolean z9) {
        this.dnsFiltersStorage.mo2556h(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: j4 */
    public void mo40108j4() {
        this.dnsSettingsStorage.mo2620X3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ka */
    public void mo40109ka() {
        this.dnsSettingsStorage.mo2599L3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: l4 */
    public List<String> mo40110l4() {
        return c.f41904a.m40236t();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: m */
    public synchronized boolean mo40111m() {
        if (mo40086c().isEmpty()) {
            return false;
        }
        m40184Kb(Collections4.m28624m());
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: m3 */
    public DnsProxySettings.BlockingMode mo40112m3() {
        DnsProxySettings.BlockingMode blockingModeMo2627m3 = this.dnsSettingsStorage.mo2627m3();
        if (blockingModeMo2627m3 != null) {
            return blockingModeMo2627m3;
        }
        DnsProxySettings.BlockingMode blockingModeM40217a = c.f41904a.m40217a();
        Intrinsics3.m34266f(blockingModeM40217a, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)");
        return blockingModeM40217a;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: m5 */
    public void mo40113m5(boolean z9) {
        this.dnsSettingsStorage.mo2595J3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: mb */
    public DnsFilteringManager.ParamsForProtection mo40114mb(boolean ipv6FilteringEnabled, boolean httpsFilteringEnabled, boolean http3FilteringEnabled) {
        List<String> listM6263d;
        boolean z9 = httpsFilteringEnabled && !http3FilteringEnabled;
        DnsServer dnsServerMo40034D7 = mo40034D7();
        List listM40143a = DnsFilteringManager.a.m40143a(this, true, false, 2, null);
        List listM40143a2 = DnsFilteringManager.a.m40143a(this, false, false, 2, null);
        boolean z10 = mo40077X1() == DnsFallbackUpstreamsType.None;
        boolean zMo40140x2 = z10 ? false : mo40140x2();
        boolean z11 = dnsServerMo40034D7 == null;
        long jMo40132t = mo40132t();
        List list = (dnsServerMo40034D7 == null || (listM6263d = dnsServerMo40034D7.m6263d()) == null) ? null : (List) CollectionExtensions.m39815b(listM6263d);
        Collection collectionM39815b = CollectionExtensions.m39815b(mo40049L());
        if (mo40023A0() != DnsBootstrapUpstreamsType.CustomDns) {
            collectionM39815b = null;
        }
        List list2 = (List) collectionM39815b;
        Collection collectionM39815b2 = CollectionExtensions.m39815b(mo40043J0());
        if (mo40077X1() != DnsFallbackUpstreamsType.CustomDns) {
            collectionM39815b2 = null;
        }
        List list3 = (List) collectionM39815b2;
        List<String> listMo40060P = mo40060P();
        List<FilterParams> listM40214yb = m40214yb();
        DnsProxySettings.BlockingMode blockingModeMo40044J1 = mo40044J1();
        DnsProxySettings.BlockingMode blockingModeMo40112m3 = mo40112m3();
        boolean z12 = !ipv6FilteringEnabled;
        long jMo40093f1 = mo40093f1();
        String strMo40074W = mo40074W();
        String strMo40025B = mo40025B();
        long jMo40076W1 = mo40076W1();
        boolean zMo40126r0 = mo40126r0();
        boolean zMo40071U = mo40071U();
        boolean zMo40127r1 = mo40127r1();
        boolean zMo40039G = mo40039G();
        boolean zM40230n = c.f41904a.m40230n();
        List<String> listMo40110l4 = (List) CollectionExtensions.m39815b(mo40102i2());
        if (listMo40110l4 == null) {
            listMo40110l4 = mo40110l4();
        }
        DnsFilteringManager.ParamsForProtection paramsForProtection = new DnsFilteringManager.ParamsForProtection(z11, jMo40132t, list, list2, z10, list3, listMo40060P, 2000L, 5L, listM40214yb, blockingModeMo40044J1, blockingModeMo40112m3, zMo40140x2, z12, ipv6FilteringEnabled, jMo40093f1, strMo40074W, strMo40025B, jMo40076W1, zMo40126r0, zMo40071U, zMo40127r1, zMo40039G, zM40230n, listMo40110l4, mo40110l4(), listM40143a, listM40143a2, mo40050L2(), mo40026B1(), mo40036E3(), z9);
        if (mo40089d2()) {
            return paramsForProtection;
        }
        return null;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: n0 */
    public void mo40115n0(DnsProxySettings.BlockingMode value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2628n0(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: n4 */
    public void mo40116n4() {
        this.dnsSettingsStorage.mo2596K3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: n5 */
    public void mo40117n5(boolean z9) {
        this.dnsSettingsStorage.mo2590G3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: n8 */
    public void mo40118n8(int id) {
        this.dnsServersManager.m4378p(id);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: o3 */
    public void mo40119o3(String url) {
        Intrinsics3.m34267g(url, "url");
        this.threading.getBackground().mo34931d(new f(url));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: o4 */
    public void mo40120o4() {
        this.dnsSettingsStorage.mo2624i1(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: o6 */
    public void mo40121o6() {
        this.dnsSettingsStorage.mo2612U2(null);
    }

    /* JADX INFO: renamed from: o7 */
    public final boolean m40211o7(String value, Function1<? super String, Boolean> isValid, Function1<? super String, Unit> write) {
        if (value.length() > 0 && !isValid.invoke(value).booleanValue()) {
            return false;
        }
        write.invoke(value);
        return true;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: o9 */
    public DnsFilterWithMeta mo40122o9(DnsFilterInfo filterInfo) {
        FullFilterList fullFilterListM2158q;
        Intrinsics3.m34267g(filterInfo, "filterInfo");
        String strM40021e = filterInfo.m40021e();
        if (filterInfo.getContent().length() > 0) {
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            if (strM40021e == null) {
                strM40021e = "";
            }
            String str = strM40021e;
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            String content = filterInfo.getContent();
            String title = filterInfo.getTitle();
            String str2 = title.length() > 0 ? title : null;
            String description = filterInfo.getDescription();
            fullFilterListM2158q = flmFilterCrudDelegate.m2160s(str, jCurrentTimeMillis, true, false, content, str2, description.length() > 0 ? description : null);
        } else if (strM40021e != null) {
            FlmFilterCrudDelegate flmFilterCrudDelegate2 = this.flmCrud;
            String title2 = filterInfo.getTitle();
            if (title2.length() <= 0) {
                title2 = null;
            }
            String description2 = filterInfo.getDescription();
            if (description2.length() <= 0) {
                description2 = null;
            }
            fullFilterListM2158q = flmFilterCrudDelegate2.m2158q(strM40021e, false, title2, description2);
        } else {
            f41888r.error("DNS filter has no content and no URL");
            fullFilterListM2158q = null;
        }
        if (fullFilterListM2158q != null) {
            m40195Bb();
        } else {
            fullFilterListM2158q = null;
        }
        if (fullFilterListM2158q != null) {
            return FlmModelMapper.m2167d(fullFilterListM2158q);
        }
        return null;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: oa */
    public void mo40123oa(DnsSettingsFromLink dnsSettings) {
        Object next;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Intrinsics3.m34267g(dnsSettings, "dnsSettings");
        Boolean dnsModuleEnabled = dnsSettings.getDnsModuleEnabled();
        if (dnsModuleEnabled != null && mo40089d2() != (zBooleanValue2 = dnsModuleEnabled.booleanValue())) {
            mo40053L6(zBooleanValue2);
        }
        Boolean dnsFilteringEnabled = dnsSettings.getDnsFilteringEnabled();
        if (dnsFilteringEnabled != null && mo40103i3() != (zBooleanValue = dnsFilteringEnabled.booleanValue())) {
            mo40113m5(zBooleanValue);
        }
        DnsFallbackUpstreamsType fallbackUpstreamsType = dnsSettings.getFallbackUpstreamsType();
        if (fallbackUpstreamsType != null && mo40077X1() != fallbackUpstreamsType) {
            mo40038F3(fallbackUpstreamsType);
        }
        Long dnsTimeout = dnsSettings.getDnsTimeout();
        if (dnsTimeout != null) {
            long jLongValue = dnsTimeout.longValue();
            if (mo40132t() != jLongValue) {
                m40206Nb(Long.valueOf(jLongValue));
            }
        }
        String dnsServer = dnsSettings.getDnsServer();
        if (dnsServer != null) {
            m40213xb(dnsServer, DnsFilteringManager.c.a.f41852a);
        }
        List<DnsFilterInfo> listM40262b = dnsSettings.m40262b();
        if (listM40262b != null) {
            for (DnsFilterInfo dnsFilterInfo : listM40262b) {
                Iterator<T> it = mo40073V5().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics3.m34262b(((DnsFilterWithMeta) next).getFilter().getSubscriptionUrl(), dnsFilterInfo.getUrl()));
                DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) next;
                if (dnsFilterWithMeta != null) {
                    mo40063Q7(dnsFilterWithMeta, true);
                } else {
                    mo40122o9(dnsFilterInfo);
                }
            }
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: ob */
    public boolean mo40124ob(DnsServer server) {
        Intrinsics3.m34267g(server, "server");
        List<DnsServer> listM4386b = this.dnsServersManager.m4373k().m4386b();
        if ((listM4386b instanceof Collection) && listM4386b.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM4386b.iterator();
        while (it.hasNext()) {
            if (((DnsServer) it.next()).getId() == server.getId()) {
                return true;
            }
        }
        return false;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: q4 */
    public DnsProvider mo40125q4(int id) {
        Object next;
        Iterator<T> it = mo40135u3().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DnsProvider) next).getId() == id) {
                return (DnsProvider) next;
            }
        }
        next = null;
        return (DnsProvider) next;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: r0 */
    public boolean mo40126r0() {
        Boolean boolMo2629r0 = this.dnsSettingsStorage.mo2629r0();
        return boolMo2629r0 != null ? boolMo2629r0.booleanValue() : c.f41904a.m40220d();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: r1 */
    public boolean mo40127r1() {
        Boolean boolMo2630r1 = this.dnsSettingsStorage.mo2630r1();
        return boolMo2630r1 != null ? boolMo2630r1.booleanValue() : c.f41904a.m40231o();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: r6 */
    public DnsFilterWithMeta mo40128r6(DnsFilterWithMeta filterWithMeta, int position, String filterBody) {
        String str;
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        Intrinsics3.m34267g(filterBody, "filterBody");
        FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
        String subscriptionUrl = filterWithMeta.getFilter().getSubscriptionUrl();
        if (subscriptionUrl == null) {
            subscriptionUrl = "";
        }
        String str2 = subscriptionUrl;
        Date lastTimeDownloaded = filterWithMeta.getFilter().getLastTimeDownloaded();
        long time = lastTimeDownloaded != null ? lastTimeDownloaded.getTime() / ((long) 1000) : 0L;
        boolean enabled = filterWithMeta.getMeta().getEnabled();
        String str3 = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        String str4 = str3.length() > 0 ? str3 : null;
        String description = filterWithMeta.getFilter().getDescription();
        if (description != null) {
            if (description.length() <= 0) {
                description = null;
            }
            str = description;
        } else {
            str = null;
        }
        FullFilterList fullFilterListM2160s = flmFilterCrudDelegate.m2160s(str2, time, enabled, false, filterBody, str4, str);
        if (fullFilterListM2160s == null) {
            return null;
        }
        m40195Bb();
        return FlmModelMapper.m2167d(fullFilterListM2160s);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: r8 */
    public DnsServer mo40129r8(DnsServer server) {
        Object next;
        Object next2;
        Intrinsics3.m34267g(server, "server");
        if (!Intrinsics3.m34262b(m40208Pb(server), DnsUpstreamsValidationResult.b.f41956a)) {
            f41888r.debug("Failed to validate server " + server.getId());
            return null;
        }
        Iterator<T> it = this.dnsServersManager.m4373k().m4386b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((DnsServer) next).getId() != server.getId());
        if (((DnsServer) next) == null) {
            DnsServersManager dnsServersManager = this.dnsServersManager;
            String name = server.getName();
            List<String> listM6263d = server.m6263d();
            if (listM6263d == null) {
                listM6263d = Collections4.m28624m();
            }
            return dnsServersManager.m4367e(name, listM6263d, server.getType());
        }
        this.dnsServersManager.m4381s(server.getId(), server.getName(), server.m6263d());
        Iterator<T> it2 = this.dnsServersManager.m4373k().m4386b().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((DnsServer) next2).getId() != server.getId());
        DnsServer dnsServer = (DnsServer) next2;
        if (dnsServer == null) {
            return null;
        }
        this.dnsServersManager.m4380r(dnsServer);
        return dnsServer;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: r9 */
    public boolean mo40130r9(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        return m40207Ob(value, i.f41928e, new j());
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: s4 */
    public void mo40131s4() {
        this.dnsSettingsStorage.mo2618W3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: t */
    public long mo40132t() {
        Long lMo2631t = this.dnsSettingsStorage.mo2631t();
        if (lMo2631t != null) {
            return lMo2631t.longValue();
        }
        return 5000L;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: t0 */
    public Integer mo40133t0(int id) {
        RulesCountByFilter rulesCountByFilter = (RulesCountByFilter) _Collections.m28216n0(this.flmCrud.m2150i(CollectionsJVM.m28616e(Integer.valueOf(id))));
        if (rulesCountByFilter != null) {
            return Integer.valueOf(rulesCountByFilter.getRules_count());
        }
        return null;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: tb */
    public void mo40134tb(boolean z9) {
        this.dnsSettingsStorage.mo2603O3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: u3 */
    public List<DnsProvider> mo40135u3() {
        return this.dnsServersManager.m4373k().m4388d();
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: v */
    public void mo40136v(FilterSecureDnsType value) {
        Intrinsics3.m34267g(value, "value");
        this.dnsSettingsStorage.mo2632v(value);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: v5 */
    public void mo40137v5(boolean z9) {
        this.dnsSettingsStorage.mo2596K3(Boolean.valueOf(z9));
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: w5 */
    public FilterRemovalResult mo40138w5(DnsFilterWithMeta filterWithMeta) {
        String rules;
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        Iterator<DnsFilterWithMeta> it = mo40073V5().iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (it.next().m35470b() == filterWithMeta.m35470b()) {
                break;
            }
            i10++;
        }
        FilterListRulesRaw filterListRulesRaw = (FilterListRulesRaw) _Collections.m28216n0(this.flmCrud.m2149h(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m35470b()))));
        if (filterListRulesRaw == null || (rules = filterListRulesRaw.getRules()) == null) {
            rules = "";
        }
        this.flmCrud.m2143b(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m35470b())));
        m40195Bb();
        return new FilterRemovalResult(i10, rules);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: wa */
    public void mo40139wa() {
        this.dnsSettingsStorage.mo2595J3(null);
    }

    /* JADX INFO: renamed from: wb */
    public final boolean m40212wb(String upstream, long timeout) {
        try {
            UpstreamSettings upstreamSettings = new UpstreamSettings();
            upstreamSettings.setAddress(upstream);
            upstreamSettings.setBootstrap(DnsFilteringManager.a.m40143a(this, false, false, 2, null));
            DnsProxy.testUpstream(upstreamSettings, timeout, true, false);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: x2 */
    public boolean mo40140x2() {
        Boolean boolMo2633x2 = this.dnsSettingsStorage.mo2633x2();
        return boolMo2633x2 != null ? boolMo2633x2.booleanValue() : c.f41904a.m40225i();
    }

    /* JADX INFO: renamed from: xb */
    public final boolean m40213xb(String dnsServer, DnsFilteringManager.c strategy) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String lowerCase;
        String lowerCase2;
        if (dnsServer.length() == 0) {
            f41888r.debug("Passed DNS server is empty");
            return false;
        }
        Logger2 logger2 = f41888r;
        logger2.debug("Try to choose DNS server with name/upstreams " + dnsServer);
        if (Intrinsics3.m34262b(dnsServer, "system")) {
            mo40080Z9(null);
            logger2.debug("Selected System DNS server");
            return true;
        }
        Iterator<T> it = mo40135u3().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsJVM.m8996x(((DnsProvider) next).m6258f(this.localization), dnsServer, true));
        DnsProvider dnsProvider = (DnsProvider) next;
        if (dnsProvider != null) {
            DnsServersManager dnsServersManager = this.dnsServersManager;
            FeaturedDnsServer featuredDnsServerM4374l = dnsServersManager.m4374l(dnsProvider, dnsServersManager.m4373k());
            if (featuredDnsServerM4374l != null) {
                mo40080Z9(featuredDnsServerM4374l);
                f41888r.debug("Selected DNS provider " + dnsServer);
                return true;
            }
            f41888r.debug("No DNS server associated with " + dnsServer + " name");
            return false;
        }
        Iterator<T> it2 = mo40056N1().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String name = ((DnsServer) next2).getName();
            Locale locale = Locale.ROOT;
            lowerCase = name.toLowerCase(locale);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            lowerCase2 = dnsServer.toLowerCase(locale);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
        } while (!Intrinsics3.m34262b(lowerCase, lowerCase2));
        DnsServer dnsServer2 = (DnsServer) next2;
        if (dnsServer2 != null) {
            mo40080Z9(dnsServer2);
            f41888r.debug("Selected DNS server: " + dnsServer2.getName());
            return true;
        }
        List listM39811e = CharSequenceExtensions3.m39811e(dnsServer, ",", false, 2, null);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM39811e, 10));
        Iterator it3 = listM39811e.iterator();
        while (it3.hasNext()) {
            arrayList.add(StringExtensions3.m39839c((String) it3.next(), "://"));
        }
        Iterator<T> it4 = mo40056N1().iterator();
        loop3: while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            List<String> listM6263d = ((DnsServer) next3).m6263d();
            if (listM6263d != null && listM6263d.size() == arrayList.size()) {
                List listM28198b1 = _Collections.m28198b1(listM6263d);
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break loop3;
                    }
                    Object next5 = it5.next();
                    if (!listM28198b1.contains(next5)) {
                        break;
                    }
                    listM28198b1.remove(next5);
                }
            }
        }
        DnsServer dnsServer3 = (DnsServer) next3;
        if (dnsServer3 != null) {
            mo40080Z9(dnsServer3);
            f41888r.debug("Selected DNS server: " + dnsServer3.getName());
            return true;
        }
        for (DnsProvider dnsProvider2 : mo40135u3()) {
            Iterator<T> it6 = dnsProvider2.m6259g().iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it6.next();
                List<String> listM6263d2 = ((FeaturedDnsServer) next4).m6263d();
                if (listM6263d2 != null && listM6263d2.size() == arrayList.size()) {
                    List listM28198b2 = _Collections.m28198b1(listM6263d2);
                    Iterator it7 = arrayList.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            break;
                        }
                        Object next6 = it7.next();
                        if (!listM28198b2.contains(next6)) {
                            break;
                        }
                        listM28198b2.remove(next6);
                    }
                }
            }
            FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next4;
            if (featuredDnsServer != null) {
                mo40080Z9(featuredDnsServer);
                f41888r.debug("Selected DNS provider: " + dnsProvider2.m6258f(this.localization));
                return true;
            }
        }
        DnsServerType dnsServerTypeM28736a = DnsUpstreamExtensions.m28736a(arrayList);
        if (dnsServerTypeM28736a == null) {
            f41888r.debug("Received incorrect DNS server name or DNS server type");
            return false;
        }
        if (strategy instanceof DnsFilteringManager.c.FromResource) {
            dnsServer = ((DnsFilteringManager.c.FromResource) strategy).getName();
        } else if (!(strategy instanceof DnsFilteringManager.c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        this.dnsServersManager.m4367e(dnsServer, arrayList, dnsServerTypeM28736a);
        f41888r.debug("DNS server " + dnsServer + " selected");
        return true;
    }

    /* JADX INFO: renamed from: yb */
    public final List<FilterParams> m40214yb() {
        if (!mo40103i3()) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        File file = new File(this.context.getFilesDir(), "dns_filters");
        file.mkdirs();
        List<DnsFilterWithMeta> listMo40073V5 = mo40073V5();
        ArrayList<DnsFilterWithMeta> arrayList3 = new ArrayList();
        for (Object obj : listMo40073V5) {
            if (((DnsFilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList3.add(obj);
            }
        }
        for (DnsFilterWithMeta dnsFilterWithMeta : arrayList3) {
            File file2 = new File(file, "filter_" + dnsFilterWithMeta.m35470b() + ".txt");
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM35470b = dnsFilterWithMeta.m35470b();
            String absolutePath = file2.getAbsolutePath();
            Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
            if (flmFilterCrudDelegate.m2161t(iM35470b, absolutePath) && file2.exists()) {
                arrayList.add(new FilterParams(dnsFilterWithMeta.m35470b(), file2.getAbsolutePath(), false));
            } else if (!file2.exists() || file2.length() <= 0) {
                f41888r.warn("Skipping DNS filter " + dnsFilterWithMeta.m35470b() + ": rules not available on disk");
                arrayList2.add(Integer.valueOf(dnsFilterWithMeta.m35470b()));
            } else {
                f41888r.warn("Reusing existing DNS filter " + dnsFilterWithMeta.m35470b() + ": rules not available in FLM DB");
                arrayList.add(new FilterParams(dnsFilterWithMeta.m35470b(), file2.getAbsolutePath(), false));
            }
        }
        if (!arrayList2.isEmpty()) {
            this.threading.getBackground().mo34931d(new e(arrayList2, this));
        }
        if (mo40088d()) {
            arrayList.add(new FilterParams(-1, m40180Ab(), true));
        }
        return arrayList;
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: z9 */
    public void mo40141z9() {
        this.dnsSettingsStorage.mo2605P3(null);
    }

    @Override // p534y.DnsFilteringManager
    /* JADX INFO: renamed from: za */
    public boolean mo40142za(Long value) {
        return m40197Cb(value, new o());
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public DnsSettingsImpExData mo1066sb() {
        File file = new File(this.context.getFilesDir(), "dns_filters");
        file.mkdirs();
        Boolean boolValueOf = Boolean.valueOf(mo40089d2());
        Boolean boolValueOf2 = Boolean.valueOf(mo40103i3());
        Integer numMo2578y3 = this.dnsServersStorage.mo2578y3();
        List<DnsServer> listMo40056N1 = mo40056N1();
        Map<Integer, DnsServerType> mapMo2576w3 = this.dnsServersStorage.mo2576w3();
        DnsFallbackUpstreamsType dnsFallbackUpstreamsTypeMo40077X1 = mo40077X1();
        List<String> listMo40043J0 = mo40043J0();
        List<String> listMo40049L = mo40049L();
        List<String> listMo40060P = mo40060P();
        Boolean boolValueOf3 = Boolean.valueOf(mo40140x2());
        DnsProxySettings.BlockingMode blockingModeMo40044J1 = mo40044J1();
        DnsProxySettings.BlockingMode blockingModeMo40112m3 = mo40112m3();
        Long lValueOf = Long.valueOf(mo40132t());
        Long lValueOf2 = Long.valueOf(mo40093f1());
        String strMo40074W = mo40074W();
        String strMo40025B = mo40025B();
        Long lValueOf3 = Long.valueOf(mo40076W1());
        Boolean boolValueOf4 = Boolean.valueOf(mo40088d());
        List<String> listMo40081a = mo40081a();
        List<String> listMo40086c = mo40086c();
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsTypeMo40023A0 = mo40023A0();
        List<DnsFilterWithMeta> listM40189T9 = m40189T9();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM40189T9, 10));
        Iterator it = listM40189T9.iterator();
        while (it.hasNext()) {
            DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) it.next();
            Iterator it2 = it;
            DnsProxySettings.BlockingMode blockingMode = blockingModeMo40044J1;
            int iM35470b = dnsFilterWithMeta.m35470b();
            Boolean bool = boolValueOf3;
            StringBuilder sb = new StringBuilder();
            List<String> list = listMo40060P;
            sb.append("filter_");
            sb.append(iM35470b);
            sb.append(".txt");
            String absolutePath = new File(file, sb.toString()).getAbsolutePath();
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM35470b2 = dnsFilterWithMeta.m35470b();
            Intrinsics3.m34264d(absolutePath);
            flmFilterCrudDelegate.m2161t(iM35470b2, absolutePath);
            arrayList.add(Tuples3.m27680a(dnsFilterWithMeta, absolutePath));
            it = it2;
            blockingModeMo40044J1 = blockingMode;
            boolValueOf3 = bool;
            listMo40060P = list;
        }
        return new DnsSettingsImpExData(boolValueOf, boolValueOf2, numMo2578y3, null, listMo40056N1, mapMo2576w3, dnsFallbackUpstreamsTypeMo40077X1, listMo40043J0, listMo40049L, listMo40060P, boolValueOf3, blockingModeMo40044J1, blockingModeMo40112m3, lValueOf, lValueOf2, strMo40074W, strMo40025B, lValueOf3, boolValueOf4, listMo40081a, listMo40086c, dnsBootstrapUpstreamsTypeMo40023A0, arrayList, Boolean.valueOf(mo40126r0()), Boolean.valueOf(mo40071U()), Boolean.valueOf(mo40127r1()), Boolean.valueOf(mo40039G()), Boolean.valueOf(mo40054M2()), mo40102i2(), Boolean.valueOf(mo40050L2()), mo40026B1(), Boolean.valueOf(mo40036E3()), Boolean.valueOf(mo40065R()));
    }
}
