package p469w;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.corelibs.network.CoreNetworkUtils;
import com.adguard.dnslibs.proxy.DnsProxy;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import com.adguard.dnslibs.proxy.UpstreamSettings;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import com.adguard.flm.protobuf.UpdateResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p003A2.BooleanExtensions;
import p003A2.CharSequenceExtensions;
import p003A2.CollectionExtensions;
import p003A2.StringExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p018C.FlmFilterCrudDelegate;
import p018C.FlmModelMapper;
import p018C.FlmUpdateDelegate;
import p093K2.DnsServersManager;
import p093K2.DnsServersStorage;
import p093K2.DnsValidator;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p102L2.FeaturedDnsServer;
import p135P.DnsSettingsImpExData;
import p188U7.Sequence2;
import p188U7._Sequences;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p289e.C5315j;
import p309g.DnsUpstreamExtensions;
import p311g1.DnsFilterWithMeta;
import p323h3.StorageChanged;
import p349k.AutomatableModule;
import p349k.AutomationManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6._Collections;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Threading;
import p441t1.DnsFiltersStorage;
import p441t1.DnsSettingsStorage;
import p494y4.Holder;
import p502z2.LocalVpnRoutingProvider;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w.c, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ø\u00012\u00020\u0001:\u0004ù\u0001jlBo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J%\u0010(\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0#H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020$H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020+2\u0006\u00103\u001a\u00020+H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u0002090#H\u0002¢\u0006\u0004\b:\u00100J\u001f\u0010>\u001a\u00020+2\u0006\u0010;\u001a\u00020$2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\bC\u0010BJ\u0017\u0010D\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\bD\u0010BJ\u0017\u0010E\u001a\u0002062\u0006\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\bE\u0010BJ\u001f\u0010H\u001a\u0002062\u0006\u0010F\u001a\u0002092\u0006\u0010G\u001a\u00020+H\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u0002062\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\bP\u0010QJ%\u0010T\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020+H\u0016¢\u0006\u0004\bT\u0010UJ)\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010V\u001a\u00020+2\u0006\u0010W\u001a\u00020+2\u0006\u0010X\u001a\u00020+H\u0016¢\u0006\u0004\bZ\u0010[J\u0019\u0010\\\u001a\u0004\u0018\u0001092\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\b\\\u0010]J\u0019\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u0004\u0018\u00010\u001e2\u0006\u0010a\u001a\u00020$H\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0087\u0001\u001a\u00070\u0084\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R5\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0089\u0001\u00100\"\u0006\b\u008a\u0001\u0010\u008b\u0001R4\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0004\bj\u00100\"\u0006\b\u008d\u0001\u0010\u008b\u0001R*\u0010\u0093\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0096\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0006\b\u0095\u0001\u0010\u0092\u0001R.\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001e2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001e8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R5\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009c\u0001\u00100\"\u0006\b\u009d\u0001\u0010\u008b\u0001R,\u0010¤\u0001\u001a\u00030\u009f\u00012\b\u0010\u0088\u0001\u001a\u00030\u009f\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R5\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¥\u0001\u00100\"\u0006\b¦\u0001\u0010\u008b\u0001R,\u0010\u00ad\u0001\u001a\u00030¨\u00012\b\u0010\u0088\u0001\u001a\u00030¨\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R5\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b®\u0001\u00100\"\u0006\b¯\u0001\u0010\u008b\u0001R5\u0010³\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b±\u0001\u00100\"\u0006\b²\u0001\u0010\u008b\u0001R*\u0010¶\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b´\u0001\u0010\u0090\u0001\"\u0006\bµ\u0001\u0010\u0092\u0001R*\u0010¹\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b·\u0001\u0010\u0090\u0001\"\u0006\b¸\u0001\u0010\u0092\u0001R\u0017\u0010»\u0001\u001a\u00020+8VX\u0096\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010\u0090\u0001R,\u0010Á\u0001\u001a\u00030¼\u00012\b\u0010\u0088\u0001\u001a\u00030¼\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R,\u0010Ä\u0001\u001a\u00030¼\u00012\b\u0010\u0088\u0001\u001a\u00030¼\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÂ\u0001\u0010¾\u0001\"\u0006\bÃ\u0001\u0010À\u0001R\u0017\u0010Ç\u0001\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010É\u0001\u001a\b\u0012\u0004\u0012\u0002090#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u00100R)\u0010Ë\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bl\u0010\u0090\u0001\"\u0006\bÊ\u0001\u0010\u0092\u0001R\u001c\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020^0#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÌ\u0001\u00100R\u0017\u0010Ï\u0001\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÎ\u0001\u0010Æ\u0001R(\u0010Ò\u0001\u001a\u00020$2\u0007\u0010\u0088\u0001\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÐ\u0001\u00102\"\u0005\bÑ\u0001\u0010BR(\u0010Õ\u0001\u001a\u00020$2\u0007\u0010\u0088\u0001\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÓ\u0001\u00102\"\u0005\bÔ\u0001\u0010BR*\u0010Ø\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÖ\u0001\u0010\u0090\u0001\"\u0006\b×\u0001\u0010\u0092\u0001R*\u0010Û\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÙ\u0001\u0010\u0090\u0001\"\u0006\bÚ\u0001\u0010\u0092\u0001R*\u0010Þ\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÜ\u0001\u0010\u0090\u0001\"\u0006\bÝ\u0001\u0010\u0092\u0001R*\u0010á\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bß\u0001\u0010\u0090\u0001\"\u0006\bà\u0001\u0010\u0092\u0001R*\u0010ä\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bâ\u0001\u0010\u0090\u0001\"\u0006\bã\u0001\u0010\u0092\u0001R\u0017\u0010æ\u0001\u001a\u00020&8VX\u0096\u0004¢\u0006\b\u001a\u0006\bå\u0001\u0010Æ\u0001R5\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020$0#2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bç\u0001\u00100\"\u0006\bè\u0001\u0010\u008b\u0001R\u001c\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020$0#8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0001\u00100R*\u0010î\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bì\u0001\u0010\u0090\u0001\"\u0006\bí\u0001\u0010\u0092\u0001R,\u0010ô\u0001\u001a\u00030ï\u00012\b\u0010\u0088\u0001\u001a\u00030ï\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010÷\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bõ\u0001\u0010\u0090\u0001\"\u0006\bö\u0001\u0010\u0092\u0001¨\u0006ú\u0001"}, m19802d2 = {"Lw/c;", "Lw/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/l;", "dnsSettingsStorage", "Lt1/i;", "dnsFiltersStorage", "LK2/f;", "dnsServersStorage", "Lk/b;", "automationManager", "LB4/f;", "localization", "Lp2/e;", "bus", "LK2/d;", "dnsServersManager", "LC/d;", "flmCrud", "LC/f;", "flmUpdate", "Lz2/b;", "routingProvider", "LK2/g;", "dnsValidator", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt1/l;Lt1/i;LK2/f;Lk/b;LB4/f;Lp2/e;LK2/d;LC/d;LC/f;Lz2/b;LK2/g;Lp2/M;)V", "LL2/b;", "server", "Lw/d;", "I2", "(LL2/b;)Lw/d;", "", "", "upstreams", "", "timeout", "J2", "(Ljava/util/List;J)Lw/d;", "upstream", "", "b2", "(Ljava/lang/String;J)Z", "Lcom/adguard/dnslibs/proxy/FilterParams;", "d2", "()Ljava/util/List;", "s2", "()Ljava/lang/String;", "enable", "a2", "(Z)Z", "Lm6/E;", "F2", "()V", "Lg1/b;", "Z1", "dnsServer", "Lw/b$b;", "strategy", "c2", "(Ljava/lang/String;Lw/b$b;)Z", "rule", "t", "(Ljava/lang/String;)V", "j0", "D", "H", "filterWithMeta", "enabled", "F1", "(Lg1/b;Z)V", "k1", "(LL2/b;)LL2/b;", "", "id", "r1", "(I)V", "R0", "(LL2/b;)Z", "skipVpnInterfaces", "useFallbackDns", "E1", "(ZZ)Ljava/util/List;", "ipv6FilteringEnabled", "httpsFilteringEnabled", "http3FilteringEnabled", "Lw/b$d;", "O1", "(ZZZ)Lw/b$d;", "u0", "(I)Lg1/b;", "LL2/a;", "i1", "(LL2/b;)LL2/a;", Action.NAME_ATTRIBUTE, "H0", "(Ljava/lang/String;)LL2/b;", "LP/c;", "e2", "()LP/c;", "Lw/b$c;", "I", "()Lw/b$c;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "Lt1/l;", "e", "Lt1/i;", "f", "LK2/f;", "g", "Lk/b;", "h", "LB4/f;", IntegerTokenConverter.CONVERTER_KEY, "Lp2/e;", "j", "LK2/d;", "k", "LC/d;", "l", "LC/f;", "m", "Lz2/b;", "n", "LK2/g;", "o", "Lp2/M;", "Lw/c$d;", "p", "Lw/c$d;", "dnsFilteringAutomatableModuleAssistant", "value", "a", "G2", "(Ljava/util/List;)V", "allUserRules", "H2", "disabledUserRules", "R", "()Z", "W0", "(Z)V", "dnsModuleEnabled", "l0", "setDnsFilteringEnabled", "dnsFilteringEnabled", "g1", "()LL2/b;", "G0", "(LL2/b;)V", "selectedServer", "L", "setCustomServers", "customServers", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "v2", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "setFallbackUpstreamsType", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "u2", "setFallbackUpstreams", "fallbackUpstreams", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "j2", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "setBootstrapUpstreamsType", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "i2", "setBootstrapUpstreams", "bootstrapUpstreams", "t2", "setFallbackDomains", "fallbackDomains", "n2", "setDetectSearchDomains", "detectSearchDomains", "E2", "setUseSystemDnsResolverForAutomaticDns", "useSystemDnsResolverForAutomaticDns", "C2", "systemResolverUsedForAutomaticDns", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "f2", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "setAdBlockRulesBlockingMode", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "y2", "setHostsRulesBlockingMode", "hostsRulesBlockingMode", "B2", "()J", "requestTimeout", "M0", "filtersWithMeta", "U", "userFiltersEnabled", "p0", "providers", "h2", "blockedResponseTtlSecs", "k2", "setCustomBlockingIpv4", "customBlockingIpv4", "l2", "setCustomBlockingIpv6", "customBlockingIpv6", "g2", "setBlockEch", "blockEch", "D2", "setTryHttp3ForDoH", "tryHttp3ForDoH", "q2", "setEnableServfailOnUpstreamsFailure", "enableServfailOnUpstreamsFailure", "p2", "setEnableFallbackForNonFallbackDomains", "enableFallbackForNonFallbackDomains", "r2", "setEnableUpstreamsValidation", "enableUpstreamsValidation", "o2", "dnsCacheSize", "z2", "setOutboundProxyUpstreams", "outboundProxyUpstreams", "m2", "defaultOutboundProxyUpstreams", "w2", "setFilterSecureDnsEnabled", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "x2", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "setFilterSecureDnsType", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "A2", "setPostQuantumCryptographyEnabled", "postQuantumCryptographyEnabled", "q", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsFilteringManagerImpl implements DnsFilteringManager {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    public static final Logger2 f21203r = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DnsFilteringManagerImpl.class));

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

    /* JADX INFO: renamed from: w.c$a */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilteringManagerImpl.INSTANCE.m25590a().debug("DNS filtering manager is initializing");
            DnsFilteringManagerImpl.this.dnsFilteringAutomatableModuleAssistant.m25616c();
            DnsFilteringManagerImpl.INSTANCE.m25590a().debug("DNS filtering manager is initialized");
        }
    }

    /* JADX INFO: renamed from: w.c$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, m19802d2 = {"Lw/c$b;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "", "FIRST_CUSTOM_DNS_FILTER_ID", "I", "FLM_USER_RULES_FILTER_ID", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m25590a() {
            return DnsFilteringManagerImpl.f21203r;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: w.c$c */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0019\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0017\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b5\u0010(R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010(R5\u0010:\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$ \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010$0$\u0018\u00010#088F¢\u0006\u0006\u001a\u0004\b9\u0010(R\u0011\u0010;\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0019\u0010?\u001a\n \u0005*\u0004\u0018\u00010<0<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010B\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\b\f\u0010AR\u0019\u0010D\u001a\n \u0005*\u0004\u0018\u00010$0$8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010CR\u0019\u0010E\u001a\n \u0005*\u0004\u0018\u00010$0$8F¢\u0006\u0006\u001a\u0004\b \u0010CR\u0011\u0010F\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\b1\u0010AR\u0011\u0010G\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010(R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020$0#8F¢\u0006\u0006\u001a\u0004\b+\u0010(¨\u0006J"}, m19802d2 = {"Lw/c$c;", "", "<init>", "()V", "Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "kotlin.jvm.PlatformType", "b", "Lm6/g;", "l", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "DNS_LIBS", "", "c", "Z", "v", "()Z", "TRY_HTTP3_FOR_DOH", DateTokenConverter.CONVERTER_KEY, "o", "ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE", "e", "m", "ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS", "f", "n", "ENABLE_PARALLEL_UPSTREAM_QUERIES", "Lcom/adguard/android/storage/FilterSecureDnsType;", "g", "Lcom/adguard/android/storage/FilterSecureDnsType;", "s", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "FILTER_SECURE_DNS_TYPE", "h", "u", "POST_QUANTUM_CRYPTOGRAPHY_ENABLED", "", "", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "t", "()Ljava/util/List;", "OUTBOUND_PROXY_UPSTREAMS", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "j", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "r", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "FALLBACK_UPSTREAMS_TYPE", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "k", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "BOOTSTRAP_UPSTREAMS_TYPE", "q", "FALLBACK_UPSTREAMS", "BOOTSTRAP_UPSTREAMS", "", "p", "FALLBACK_DOMAINS", "DETECT_SEARCH_DOMAINS", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "a", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "AD_BLOCK_RULES_BLOCKING_MODE", "", "()J", "BLOCKED_RESPONSE_TTL_SECS", "()Ljava/lang/String;", "CUSTOM_BLOCKING_IPV4", "CUSTOM_BLOCKING_IPV6", "DNS_CACHE_SIZE", "BLOCK_ECH", "ALL_USER_RULES", "DISABLED_USER_RULES", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f21219a;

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

        /* JADX INFO: renamed from: w.c$c$a */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lcom/adguard/dnslibs/proxy/DnsProxySettings;", "kotlin.jvm.PlatformType", "a", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<DnsProxySettings> {

            /* JADX INFO: renamed from: e */
            public static final a f21230e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DnsProxySettings invoke() {
                return DnsProxySettings.getDefault();
            }
        }

        static {
            c cVar = new c();
            f21219a = cVar;
            DNS_LIBS = LazyJVM.m21605a(a.f21230e);
            TRY_HTTP3_FOR_DOH = cVar.m25602l().isEnableHttp3();
            ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE = cVar.m25602l().isEnableServfailOnUpstreamsFailure();
            ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS = cVar.m25602l().isEnableFallbackOnUpstreamsFailure();
            ENABLE_PARALLEL_UPSTREAM_QUERIES = cVar.m25602l().isEnableParallelUpstreamQueries();
            FILTER_SECURE_DNS_TYPE = FilterSecureDnsType.FilterOnTheFly;
            POST_QUANTUM_CRYPTOGRAPHY_ENABLED = cVar.m25602l().isEnablePostQuantumCryptography();
            OUTBOUND_PROXY_UPSTREAMS = Collections5.m22328p("94.140.14.140", "94.140.14.141", "[2a10:50c0::1:ff]", "[2a10:50c0::2:ff]");
            FALLBACK_UPSTREAMS_TYPE = DnsFallbackUpstreamsType.Automatic;
            BOOTSTRAP_UPSTREAMS_TYPE = DnsBootstrapUpstreamsType.Automatic;
        }

        /* JADX INFO: renamed from: a */
        public final DnsProxySettings.BlockingMode m25591a() {
            return m25602l().getAdblockRulesBlockingMode();
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m25592b() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: c */
        public final long m25593c() {
            return m25602l().getBlockedResponseTtlSecs();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m25594d() {
            return m25602l().isBlockEch();
        }

        /* JADX INFO: renamed from: e */
        public final List<String> m25595e() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: f */
        public final DnsBootstrapUpstreamsType m25596f() {
            return BOOTSTRAP_UPSTREAMS_TYPE;
        }

        /* JADX INFO: renamed from: g */
        public final String m25597g() {
            return m25602l().getCustomBlockingIpv4();
        }

        /* JADX INFO: renamed from: h */
        public final String m25598h() {
            return m25602l().getCustomBlockingIpv6();
        }

        /* JADX INFO: renamed from: i */
        public final boolean m25599i() {
            return m25602l().isDetectSearchDomains();
        }

        /* JADX INFO: renamed from: j */
        public final List<String> m25600j() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: k */
        public final long m25601k() {
            return m25602l().getDnsCacheSize();
        }

        /* JADX INFO: renamed from: l */
        public final DnsProxySettings m25602l() {
            return (DnsProxySettings) DNS_LIBS.getValue();
        }

        /* JADX INFO: renamed from: m */
        public final boolean m25603m() {
            return ENABLE_FALLBACK_FOR_NON_FALLBACK_DOMAINS;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m25604n() {
            return ENABLE_PARALLEL_UPSTREAM_QUERIES;
        }

        /* JADX INFO: renamed from: o */
        public final boolean m25605o() {
            return ENABLE_SERVFAIL_ON_UPSTREAMS_FAILURE;
        }

        /* JADX INFO: renamed from: p */
        public final List<String> m25606p() {
            return m25602l().getFallbackDomains();
        }

        /* JADX INFO: renamed from: q */
        public final List<String> m25607q() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: r */
        public final DnsFallbackUpstreamsType m25608r() {
            return FALLBACK_UPSTREAMS_TYPE;
        }

        /* JADX INFO: renamed from: s */
        public final FilterSecureDnsType m25609s() {
            return FILTER_SECURE_DNS_TYPE;
        }

        /* JADX INFO: renamed from: t */
        public final List<String> m25610t() {
            return OUTBOUND_PROXY_UPSTREAMS;
        }

        /* JADX INFO: renamed from: u */
        public final boolean m25611u() {
            return POST_QUANTUM_CRYPTOGRAPHY_ENABLED;
        }

        /* JADX INFO: renamed from: v */
        public final boolean m25612v() {
            return TRY_HTTP3_FOR_DOH;
        }
    }

    /* JADX INFO: renamed from: w.c$d */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, m19802d2 = {"Lw/c$d;", "", "<init>", "(Lw/c;)V", "Lm6/E;", "c", "()V", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class d {

        /* JADX INFO: renamed from: w.c$d$a */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"w/c$d$a", "Lk/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "enable";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DnsFilteringManagerImpl f21233b;

            public a(DnsFilteringManagerImpl dnsFilteringManagerImpl) {
                this.f21233b = dnsFilteringManagerImpl;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo572a(String extra) {
                int i9;
                Intrinsics.m19859f(extra, "extra");
                Boolean boolM7189b1 = Strings2.m7189b1(extra);
                if (boolM7189b1 == null) {
                    String string = this.f21233b.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                boolean zBooleanValue = boolM7189b1.booleanValue();
                if (this.f21233b.m25565a2(zBooleanValue)) {
                    i9 = zBooleanValue ? C5315j.f12715j : C5315j.f12709i;
                } else {
                    i9 = C5315j.f12703h;
                }
                String string2 = this.f21233b.context.getString(i9);
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        /* JADX INFO: renamed from: w.c$d$b */
        /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0004\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"w/c$d$b", "Lk/a$a;", "", "extra", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "extraKey", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements AutomatableModule.a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String extraKey = "server";

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ DnsFilteringManagerImpl f21235b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f21236c;

            public b(DnsFilteringManagerImpl dnsFilteringManagerImpl, String str) {
                this.f21235b = dnsFilteringManagerImpl;
                this.f21236c = str;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: a */
            public String mo572a(String extra) {
                Intrinsics.m19859f(extra, "extra");
                if (extra.length() == 0) {
                    String string = this.f21235b.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                    return string;
                }
                String string2 = this.f21235b.context.getString(this.f21235b.m25567c2(extra, new DnsFilteringManager.b.FromResource(this.f21236c)) ? C5315j.f12721k : C5315j.f12727l);
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            }

            @Override // p349k.AutomatableModule.a
            /* JADX INFO: renamed from: b, reason: from getter */
            public String getExtraKey() {
                return this.extraKey;
            }
        }

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m25614a() {
            DnsFilteringManagerImpl.this.automationManager.mo19170T0("dns_filtering", new a(DnsFilteringManagerImpl.this));
        }

        /* JADX INFO: renamed from: b */
        public final void m25615b() {
            String string = DnsFilteringManagerImpl.this.context.getString(C5315j.f12592N);
            Intrinsics.m19858e(string, "getString(...)");
            DnsFilteringManagerImpl.this.automationManager.mo19170T0("dns_server", new b(DnsFilteringManagerImpl.this, string));
        }

        /* JADX INFO: renamed from: c */
        public final void m25616c() {
            m25614a();
            m25615b();
        }
    }

    /* JADX INFO: renamed from: w.c$e */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f21237e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilteringManagerImpl f21238i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<Integer> list, DnsFilteringManagerImpl dnsFilteringManagerImpl) {
            super(0);
            this.f21237e = list;
            this.f21238i = dnsFilteringManagerImpl;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2M25590a = DnsFilteringManagerImpl.INSTANCE.m25590a();
            List<Integer> list = this.f21237e;
            DnsFilteringManagerImpl dnsFilteringManagerImpl = this.f21238i;
            try {
                DnsFilteringManagerImpl.INSTANCE.m25590a().debug("Updating missing DNS filters with ids " + list);
                UpdateResult updateResultM474f = FlmUpdateDelegate.m474f(dnsFilteringManagerImpl.flmUpdate, list, true, 0, false, 12, null);
                if (updateResultM474f == null || !(!updateResultM474f.getUpdated_list().isEmpty())) {
                    DnsFilteringManagerImpl.INSTANCE.m25590a().warn("Failed to update DNS filters with ids " + list);
                    return;
                }
                Logger2 logger2M25590a2 = DnsFilteringManagerImpl.INSTANCE.m25590a();
                List<FullFilterList> updated_list = updateResultM474f.getUpdated_list();
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(updated_list, 10));
                Iterator<T> it = updated_list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FullFilterList) it.next()).getId()));
                }
                logger2M25590a2.debug("The following DNS filters were updated: " + arrayList);
                dnsFilteringManagerImpl.m25562F2();
            } catch (Throwable th) {
                logger2M25590a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: w.c$f */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL2/a;", "it", "LU7/h;", "LL2/e;", "a", "(LL2/a;)LU7/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<DnsProvider, Sequence2<? extends FeaturedDnsServer>> {

        /* JADX INFO: renamed from: e */
        public static final f f21239e = new f();

        public f() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<FeaturedDnsServer> invoke(DnsProvider it) {
            Intrinsics.m19859f(it, "it");
            return _Collections.m21901Z(it.m3488f());
        }
    }

    /* JADX INFO: renamed from: w.c$g */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterWithMeta f21241i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(DnsFilterWithMeta dnsFilterWithMeta) {
            super(0);
            this.f21241i = dnsFilterWithMeta;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Logger2 logger2M25590a = DnsFilteringManagerImpl.INSTANCE.m25590a();
            DnsFilteringManagerImpl dnsFilteringManagerImpl = DnsFilteringManagerImpl.this;
            try {
                FlmUpdateDelegate.m474f(dnsFilteringManagerImpl.flmUpdate, CollectionsJVM.m22317e(Integer.valueOf(this.f21241i.m15034b())), true, 0, false, 12, null);
                dnsFilteringManagerImpl.m25562F2();
            } catch (Throwable th) {
                logger2M25590a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: w.c$h */
    /* JADX INFO: compiled from: DnsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManagerImpl2 f21242e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilteringManagerImpl f21243i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f21244j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f21245k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(DnsFilteringManagerImpl2 dnsFilteringManagerImpl2, DnsFilteringManagerImpl dnsFilteringManagerImpl, String str, long j9) {
            super(0);
            this.f21242e = dnsFilteringManagerImpl2;
            this.f21243i = dnsFilteringManagerImpl;
            this.f21244j = str;
            this.f21245k = j9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f21242e.m25619b(this.f21243i.m25566b2(this.f21244j, this.f21245k));
        }
    }

    public DnsFilteringManagerImpl(Context context, DnsSettingsStorage dnsSettingsStorage, DnsFiltersStorage dnsFiltersStorage, DnsServersStorage dnsServersStorage, AutomationManager automationManager, Localization localization, Bus bus, DnsServersManager dnsServersManager, FlmFilterCrudDelegate flmCrud, FlmUpdateDelegate flmUpdate, LocalVpnRoutingProvider routingProvider, DnsValidator dnsValidator, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(dnsSettingsStorage, "dnsSettingsStorage");
        Intrinsics.m19859f(dnsFiltersStorage, "dnsFiltersStorage");
        Intrinsics.m19859f(dnsServersStorage, "dnsServersStorage");
        Intrinsics.m19859f(automationManager, "automationManager");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(dnsServersManager, "dnsServersManager");
        Intrinsics.m19859f(flmCrud, "flmCrud");
        Intrinsics.m19859f(flmUpdate, "flmUpdate");
        Intrinsics.m19859f(routingProvider, "routingProvider");
        Intrinsics.m19859f(dnsValidator, "dnsValidator");
        Intrinsics.m19859f(threading, "threading");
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
        threading.getBackground().mo22949a(new a());
    }

    /* JADX INFO: renamed from: G2 */
    private void m25543G2(List<String> list) {
        this.dnsFiltersStorage.mo24482f(list);
    }

    /* JADX INFO: renamed from: H2 */
    private void m25544H2(List<String> list) {
        this.dnsFiltersStorage.mo24483h(list);
    }

    /* JADX INFO: renamed from: Z1 */
    private final List<DnsFilterWithMeta> m25554Z1() {
        List<StoredFilterMetadata> listM460d = this.flmCrud.m460d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM460d) {
            if (((StoredFilterMetadata) obj).getId() != Integer.MIN_VALUE) {
                arrayList.add(obj);
            }
        }
        return FlmModelMapper.m467d(arrayList);
    }

    /* JADX INFO: renamed from: s2 */
    private final String m25555s2() {
        return _Collections.m21932v0(_Collections.m21878D0(mo25496a(), _Collections.m21910d1(mo25497c())), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: A2 */
    public boolean m25557A2() {
        Boolean boolMo24512J0 = this.dnsSettingsStorage.mo24512J0();
        return boolMo24512J0 != null ? boolMo24512J0.booleanValue() : c.f21219a.m25611u();
    }

    /* JADX INFO: renamed from: B2 */
    public long m25558B2() {
        Long lMo24515m0 = this.dnsSettingsStorage.mo24515m0();
        if (lMo24515m0 != null) {
            return lMo24515m0.longValue();
        }
        return 5000L;
    }

    /* JADX INFO: renamed from: C2 */
    public boolean m25559C2() {
        return m25561E2() && AndroidVersion.f18740a.m21832e() && this.routingProvider.mo5961z0();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: D */
    public synchronized void mo25482D(String rule) {
        Intrinsics.m19859f(rule, "rule");
        if (mo25496a().contains(rule)) {
            if (mo25497c().contains(rule)) {
                return;
            }
            m25544H2(_Collections.m21883I0(mo25497c(), rule));
        }
    }

    /* JADX INFO: renamed from: D2 */
    public boolean m25560D2() {
        Boolean boolMo24521s0 = this.dnsSettingsStorage.mo24521s0();
        return boolMo24521s0 != null ? boolMo24521s0.booleanValue() : c.f21219a.m25612v();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: E1 */
    public List<String> mo25483E1(boolean skipVpnInterfaces, boolean useFallbackDns) {
        if (m25559C2()) {
            return CollectionsJVM.m22317e("system://");
        }
        List<String> systemDnsServers = CoreNetworkUtils.getSystemDnsServers(this.context, skipVpnInterfaces, useFallbackDns);
        return systemDnsServers == null ? Collections5.m22325m() : systemDnsServers;
    }

    /* JADX INFO: renamed from: E2 */
    public boolean m25561E2() {
        Boolean boolMo24520r0 = this.dnsSettingsStorage.mo24520r0();
        if (boolMo24520r0 != null) {
            return boolMo24520r0.booleanValue();
        }
        return true;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: F1 */
    public void mo25484F1(DnsFilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics.m19859f(filterWithMeta, "filterWithMeta");
        this.flmCrud.m457a(CollectionsJVM.m22317e(Integer.valueOf(filterWithMeta.m15034b())), enabled);
        m25562F2();
        if (enabled) {
            this.threading.getBackground().mo22949a(new g(filterWithMeta));
        }
    }

    /* JADX INFO: renamed from: F2 */
    public final void m25562F2() {
        this.bus.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(StorageKey2.DnsFiltersMeta));
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: G0 */
    public void mo25485G0(DnsServer dnsServer) {
        this.dnsServersManager.m3282o(dnsServer);
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: H */
    public synchronized void mo25486H(String rule) {
        Intrinsics.m19859f(rule, "rule");
        if (mo25497c().contains(rule)) {
            m25544H2(_Collections.m21879E0(mo25497c(), rule));
        }
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: H0 */
    public DnsServer mo25487H0(String name) {
        Object next;
        Intrinsics.m19859f(name, "name");
        Iterator<T> it = mo25489L().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m19854a(((DnsServer) next).getName(), name)) {
                return (DnsServer) next;
            }
        }
        next = null;
        return (DnsServer) next;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: I */
    public DnsFilteringManager.ParamsForNetworkEnvironment mo25488I() {
        return new DnsFilteringManager.ParamsForNetworkEnvironment(DnsFilteringManager.a.m25508a(this, false, false, 2, null));
    }

    /* JADX INFO: renamed from: I2 */
    public final DnsUpstreamsValidationResult m25563I2(DnsServer server) {
        DnsUpstreamsValidationResult.b bVar;
        if (BooleanExtensions.m67a(m25582r2()) != null && (bVar = DnsUpstreamsValidationResult.b.f21247a) != null) {
            return bVar;
        }
        List<String> list = (List) CollectionExtensions.m86b(server.m3492d());
        return list != null ? m25564J2(list, m25558B2()) : DnsUpstreamsValidationResult.a.f21246a;
    }

    /* JADX INFO: renamed from: J2 */
    public final DnsUpstreamsValidationResult m25564J2(List<String> upstreams, long timeout) {
        DnsUpstreamsValidationResult.a aVar = DnsUpstreamsValidationResult.a.f21246a;
        Logger2 logger2 = f21203r;
        try {
            Tuples<DnsFilteringManagerImpl2, Holder<Boolean>> tuplesM25620a = DnsFilteringManagerImpl2.INSTANCE.m25620a(upstreams.size());
            DnsFilteringManagerImpl2 dnsFilteringManagerImpl2M21608a = tuplesM25620a.m21608a();
            Holder<Boolean> holderM21609b = tuplesM25620a.m21609b();
            Iterator<T> it = upstreams.iterator();
            while (it.hasNext()) {
                try {
                    this.threading.getBackground().mo22949a(new h(dnsFilteringManagerImpl2M21608a, this, (String) it.next(), timeout));
                } catch (Throwable th) {
                    th = th;
                    logger2.error("Upstreams " + upstreams + " validation failed", th);
                    return aVar;
                }
            }
            dnsFilteringManagerImpl2M21608a.m25618a();
            return holderM21609b.m26194a().booleanValue() ? DnsUpstreamsValidationResult.b.f21247a : DnsUpstreamsValidationResult.a.f21246a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: L */
    public List<DnsServer> mo25489L() {
        return this.dnsServersManager.m3276i().m3288b();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: M0 */
    public List<DnsFilterWithMeta> mo25490M0() {
        return m25554Z1();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: O1 */
    public DnsFilteringManager.ParamsForProtection mo25491O1(boolean ipv6FilteringEnabled, boolean httpsFilteringEnabled, boolean http3FilteringEnabled) {
        List<String> listM3492d;
        boolean z9 = httpsFilteringEnabled && !http3FilteringEnabled;
        DnsServer dnsServerMo25499g1 = mo25499g1();
        List listM25508a = DnsFilteringManager.a.m25508a(this, true, false, 2, null);
        List listM25508a2 = DnsFilteringManager.a.m25508a(this, false, false, 2, null);
        boolean z10 = m25585v2() == DnsFallbackUpstreamsType.None;
        boolean zM25578n2 = z10 ? false : m25578n2();
        boolean z11 = dnsServerMo25499g1 == null;
        long jM25558B2 = m25558B2();
        List list = (dnsServerMo25499g1 == null || (listM3492d = dnsServerMo25499g1.m3492d()) == null) ? null : (List) CollectionExtensions.m86b(listM3492d);
        Collection collectionM86b = CollectionExtensions.m86b(m25573i2());
        if (m25574j2() != DnsBootstrapUpstreamsType.CustomDns) {
            collectionM86b = null;
        }
        List list2 = (List) collectionM86b;
        Collection collectionM86b2 = CollectionExtensions.m86b(m25584u2());
        if (m25585v2() != DnsFallbackUpstreamsType.CustomDns) {
            collectionM86b2 = null;
        }
        List list3 = (List) collectionM86b2;
        List<String> listM25583t2 = m25583t2();
        List<FilterParams> listM25568d2 = m25568d2();
        DnsProxySettings.BlockingMode blockingModeM25570f2 = m25570f2();
        DnsProxySettings.BlockingMode blockingModeM25588y2 = m25588y2();
        boolean z12 = !ipv6FilteringEnabled;
        long jM25572h2 = m25572h2();
        String strM25575k2 = m25575k2();
        String strM25576l2 = m25576l2();
        long jM25579o2 = m25579o2();
        boolean zM25571g2 = m25571g2();
        boolean zM25560D2 = m25560D2();
        boolean zM25581q2 = m25581q2();
        boolean zM25580p2 = m25580p2();
        boolean zM25604n = c.f21219a.m25604n();
        List<String> listM25577m2 = (List) CollectionExtensions.m86b(m25589z2());
        if (listM25577m2 == null) {
            listM25577m2 = m25577m2();
        }
        DnsFilteringManager.ParamsForProtection paramsForProtection = new DnsFilteringManager.ParamsForProtection(z11, jM25558B2, list, list2, z10, list3, listM25583t2, 2000L, 5L, listM25568d2, blockingModeM25570f2, blockingModeM25588y2, zM25578n2, z12, ipv6FilteringEnabled, jM25572h2, strM25575k2, strM25576l2, jM25579o2, zM25571g2, zM25560D2, zM25581q2, zM25580p2, zM25604n, listM25577m2, m25577m2(), listM25508a, listM25508a2, m25586w2(), m25587x2(), m25557A2(), z9);
        if (mo25492R()) {
            return paramsForProtection;
        }
        return null;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: R */
    public boolean mo25492R() {
        Boolean boolMo24513R = this.dnsSettingsStorage.mo24513R();
        if (boolMo24513R != null) {
            return boolMo24513R.booleanValue();
        }
        return true;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: R0 */
    public boolean mo25493R0(DnsServer server) {
        Intrinsics.m19859f(server, "server");
        List<DnsServer> listM3288b = this.dnsServersManager.m3276i().m3288b();
        if ((listM3288b instanceof Collection) && listM3288b.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM3288b.iterator();
        while (it.hasNext()) {
            if (((DnsServer) it.next()).getId() == server.getId()) {
                return true;
            }
        }
        return false;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: U */
    public void mo25494U(boolean z9) {
        this.dnsFiltersStorage.mo24484i(Boolean.valueOf(z9));
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: W0 */
    public void mo25495W0(boolean z9) {
        this.dnsSettingsStorage.mo24504B0(Boolean.valueOf(z9));
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: a */
    public List<String> mo25496a() {
        List<String> listMo24477a = this.dnsFiltersStorage.mo24477a();
        return listMo24477a == null ? c.f21219a.m25592b() : listMo24477a;
    }

    /* JADX INFO: renamed from: a2 */
    public final boolean m25565a2(boolean enable) {
        if (enable == mo25492R()) {
            f21203r.debug("DNS module already enabled, skip changing enabled state");
            return false;
        }
        mo25495W0(enable);
        return true;
    }

    /* JADX INFO: renamed from: b2 */
    public final boolean m25566b2(String upstream, long timeout) {
        try {
            UpstreamSettings upstreamSettings = new UpstreamSettings();
            upstreamSettings.setAddress(upstream);
            upstreamSettings.setBootstrap(DnsFilteringManager.a.m25508a(this, false, false, 2, null));
            DnsProxy.testUpstream(upstreamSettings, timeout, true, false);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: c */
    public List<String> mo25497c() {
        List<String> listMo24479c = this.dnsFiltersStorage.mo24479c();
        return listMo24479c == null ? c.f21219a.m25600j() : listMo24479c;
    }

    /* JADX INFO: renamed from: c2 */
    public final boolean m25567c2(String dnsServer, DnsFilteringManager.b strategy) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String lowerCase;
        String lowerCase2;
        if (dnsServer.length() == 0) {
            f21203r.debug("Passed DNS server is empty");
            return false;
        }
        Logger2 logger2 = f21203r;
        logger2.debug("Try to choose DNS server with name/upstreams " + dnsServer);
        if (Intrinsics.m19854a(dnsServer, "system")) {
            mo25485G0(null);
            logger2.debug("Selected System DNS server");
            return true;
        }
        Iterator<T> it = mo25504p0().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsJVM.m7142x(((DnsProvider) next).m3487e(this.localization), dnsServer, true));
        DnsProvider dnsProvider = (DnsProvider) next;
        if (dnsProvider != null) {
            DnsServersManager dnsServersManager = this.dnsServersManager;
            FeaturedDnsServer featuredDnsServerM3277j = dnsServersManager.m3277j(dnsProvider, dnsServersManager.m3276i());
            if (featuredDnsServerM3277j != null) {
                mo25485G0(featuredDnsServerM3277j);
                f21203r.debug("Selected DNS provider " + dnsServer);
                return true;
            }
            f21203r.debug("No DNS server associated with " + dnsServer + " name");
            return false;
        }
        Iterator<T> it2 = mo25489L().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String name = ((DnsServer) next2).getName();
            Locale locale = Locale.ROOT;
            lowerCase = name.toLowerCase(locale);
            Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
            lowerCase2 = dnsServer.toLowerCase(locale);
            Intrinsics.m19858e(lowerCase2, "toLowerCase(...)");
        } while (!Intrinsics.m19854a(lowerCase, lowerCase2));
        DnsServer dnsServer2 = (DnsServer) next2;
        if (dnsServer2 != null) {
            mo25485G0(dnsServer2);
            f21203r.debug("Selected DNS server: " + dnsServer2.getName());
            return true;
        }
        List listM82e = CharSequenceExtensions.m82e(dnsServer, ",", false, 2, null);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM82e, 10));
        Iterator it3 = listM82e.iterator();
        while (it3.hasNext()) {
            arrayList.add(StringExtensions.m108c((String) it3.next(), "://"));
        }
        Iterator<T> it4 = mo25489L().iterator();
        loop3: while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            List<String> listM3492d = ((DnsServer) next3).m3492d();
            if (listM3492d != null && listM3492d.size() == arrayList.size()) {
                List listM21906b1 = _Collections.m21906b1(listM3492d);
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break loop3;
                    }
                    Object next5 = it5.next();
                    if (!listM21906b1.contains(next5)) {
                        break;
                    }
                    listM21906b1.remove(next5);
                }
            }
        }
        DnsServer dnsServer3 = (DnsServer) next3;
        if (dnsServer3 != null) {
            mo25485G0(dnsServer3);
            f21203r.debug("Selected DNS server: " + dnsServer3.getName());
            return true;
        }
        for (DnsProvider dnsProvider2 : mo25504p0()) {
            Iterator<T> it6 = dnsProvider2.m3488f().iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it6.next();
                List<String> listM3492d2 = ((FeaturedDnsServer) next4).m3492d();
                if (listM3492d2 != null && listM3492d2.size() == arrayList.size()) {
                    List listM21906b2 = _Collections.m21906b1(listM3492d2);
                    Iterator it7 = arrayList.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            break;
                        }
                        Object next6 = it7.next();
                        if (!listM21906b2.contains(next6)) {
                            break;
                        }
                        listM21906b2.remove(next6);
                    }
                }
            }
            FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next4;
            if (featuredDnsServer != null) {
                mo25485G0(featuredDnsServer);
                f21203r.debug("Selected DNS provider: " + dnsProvider2.m3487e(this.localization));
                return true;
            }
        }
        DnsServerType dnsServerTypeM14997a = DnsUpstreamExtensions.m14997a(arrayList);
        if (dnsServerTypeM14997a == null) {
            f21203r.debug("Received incorrect DNS server name or DNS server type");
            return false;
        }
        if (!(strategy instanceof DnsFilteringManager.b.FromResource)) {
            throw new NoWhenBranchMatchedException();
        }
        String name2 = ((DnsFilteringManager.b.FromResource) strategy).getName();
        this.dnsServersManager.m3272e(name2, arrayList, dnsServerTypeM14997a);
        f21203r.debug("DNS server " + name2 + " selected");
        return true;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: d */
    public boolean mo25498d() {
        Boolean boolMo24480d = this.dnsFiltersStorage.mo24480d();
        if (boolMo24480d != null) {
            return boolMo24480d.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: d2 */
    public final List<FilterParams> m25568d2() {
        if (!mo25503l0()) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        File file = new File(this.context.getFilesDir(), "dns_filters");
        file.mkdirs();
        List<DnsFilterWithMeta> listMo25490M0 = mo25490M0();
        ArrayList<DnsFilterWithMeta> arrayList3 = new ArrayList();
        for (Object obj : listMo25490M0) {
            if (((DnsFilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList3.add(obj);
            }
        }
        for (DnsFilterWithMeta dnsFilterWithMeta : arrayList3) {
            File file2 = new File(file, "filter_" + dnsFilterWithMeta.m15034b() + ".txt");
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM15034b = dnsFilterWithMeta.m15034b();
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
            if (flmFilterCrudDelegate.m462f(iM15034b, absolutePath) && file2.exists()) {
                arrayList.add(new FilterParams(dnsFilterWithMeta.m15034b(), file2.getAbsolutePath(), false));
            } else if (!file2.exists() || file2.length() <= 0) {
                f21203r.warn("Skipping DNS filter " + dnsFilterWithMeta.m15034b() + ": rules not available on disk");
                arrayList2.add(Integer.valueOf(dnsFilterWithMeta.m15034b()));
            } else {
                f21203r.warn("Reusing existing DNS filter " + dnsFilterWithMeta.m15034b() + ": rules not available in FLM DB");
                arrayList.add(new FilterParams(dnsFilterWithMeta.m15034b(), file2.getAbsolutePath(), false));
            }
        }
        if (!arrayList2.isEmpty()) {
            this.threading.getBackground().mo22949a(new e(arrayList2, this));
        }
        if (mo25498d()) {
            arrayList.add(new FilterParams(-1, m25555s2(), true));
        }
        return arrayList;
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: e2, reason: merged with bridge method [inline-methods] */
    public DnsSettingsImpExData mo44P1() {
        File file = new File(this.context.getFilesDir(), "dns_filters");
        file.mkdirs();
        Boolean boolValueOf = Boolean.valueOf(mo25492R());
        Boolean boolValueOf2 = Boolean.valueOf(mo25503l0());
        Integer numMo3308t0 = this.dnsServersStorage.mo3308t0();
        List<DnsServer> listMo25489L = mo25489L();
        Map<Integer, DnsServerType> mapMo3306r0 = this.dnsServersStorage.mo3306r0();
        DnsFallbackUpstreamsType dnsFallbackUpstreamsTypeM25585v2 = m25585v2();
        List<String> listM25584u2 = m25584u2();
        List<String> listM25573i2 = m25573i2();
        List<String> listM25583t2 = m25583t2();
        Boolean boolValueOf3 = Boolean.valueOf(m25578n2());
        DnsProxySettings.BlockingMode blockingModeM25570f2 = m25570f2();
        DnsProxySettings.BlockingMode blockingModeM25588y2 = m25588y2();
        Long lValueOf = Long.valueOf(m25558B2());
        Long lValueOf2 = Long.valueOf(m25572h2());
        String strM25575k2 = m25575k2();
        String strM25576l2 = m25576l2();
        Long lValueOf3 = Long.valueOf(m25579o2());
        Boolean boolValueOf4 = Boolean.valueOf(mo25498d());
        List<String> listMo25496a = mo25496a();
        List<String> listMo25497c = mo25497c();
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsTypeM25574j2 = m25574j2();
        List<DnsFilterWithMeta> listM25554Z1 = m25554Z1();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM25554Z1, 10));
        Iterator it = listM25554Z1.iterator();
        while (it.hasNext()) {
            DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) it.next();
            Iterator it2 = it;
            DnsProxySettings.BlockingMode blockingMode = blockingModeM25570f2;
            int iM15034b = dnsFilterWithMeta.m15034b();
            Boolean bool = boolValueOf3;
            StringBuilder sb = new StringBuilder();
            List<String> list = listM25583t2;
            sb.append("filter_");
            sb.append(iM15034b);
            sb.append(".txt");
            String absolutePath = new File(file, sb.toString()).getAbsolutePath();
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM15034b2 = dnsFilterWithMeta.m15034b();
            Intrinsics.m19856c(absolutePath);
            flmFilterCrudDelegate.m462f(iM15034b2, absolutePath);
            arrayList.add(Tuples3.m21624a(dnsFilterWithMeta, absolutePath));
            it = it2;
            blockingModeM25570f2 = blockingMode;
            boolValueOf3 = bool;
            listM25583t2 = list;
        }
        return new DnsSettingsImpExData(boolValueOf, boolValueOf2, numMo3308t0, null, listMo25489L, mapMo3306r0, dnsFallbackUpstreamsTypeM25585v2, listM25584u2, listM25573i2, listM25583t2, boolValueOf3, blockingModeM25570f2, blockingModeM25588y2, lValueOf, lValueOf2, strM25575k2, strM25576l2, lValueOf3, boolValueOf4, listMo25496a, listMo25497c, dnsBootstrapUpstreamsTypeM25574j2, arrayList, Boolean.valueOf(m25571g2()), Boolean.valueOf(m25560D2()), Boolean.valueOf(m25581q2()), Boolean.valueOf(m25580p2()), Boolean.valueOf(m25582r2()), m25589z2(), Boolean.valueOf(m25586w2()), m25587x2(), Boolean.valueOf(m25557A2()), Boolean.valueOf(m25561E2()));
    }

    /* JADX INFO: renamed from: f2 */
    public DnsProxySettings.BlockingMode m25570f2() {
        DnsProxySettings.BlockingMode blockingModeMo24503A0 = this.dnsSettingsStorage.mo24503A0();
        if (blockingModeMo24503A0 != null) {
            return blockingModeMo24503A0;
        }
        DnsProxySettings.BlockingMode blockingModeM25591a = c.f21219a.m25591a();
        Intrinsics.m19858e(blockingModeM25591a, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)");
        return blockingModeM25591a;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: g1 */
    public DnsServer mo25499g1() {
        Object next;
        Integer numMo3308t0 = this.dnsServersStorage.mo3308t0();
        Object obj = null;
        if (numMo3308t0 == null) {
            return null;
        }
        int iIntValue = numMo3308t0.intValue();
        DnsServersManager.DnsData dnsDataM3276i = this.dnsServersManager.m3276i();
        Iterator<T> it = dnsDataM3276i.m3288b().iterator();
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
        for (Object obj2 : _Sequences.m6921s(_Collections.m21901Z(dnsDataM3276i.m3290d()), f.f21239e)) {
            if (((FeaturedDnsServer) obj2).getId() == iIntValue) {
                obj = obj2;
                break;
            }
        }
        return (DnsServer) obj;
    }

    /* JADX INFO: renamed from: g2 */
    public boolean m25571g2() {
        Boolean boolMo24523u0 = this.dnsSettingsStorage.mo24523u0();
        return boolMo24523u0 != null ? boolMo24523u0.booleanValue() : c.f21219a.m25594d();
    }

    /* JADX INFO: renamed from: h2 */
    public long m25572h2() {
        Long lMo24526x0 = this.dnsSettingsStorage.mo24526x0();
        return lMo24526x0 != null ? lMo24526x0.longValue() : c.f21219a.m25593c();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: i1 */
    public DnsProvider mo25500i1(DnsServer server) {
        Object next;
        Intrinsics.m19859f(server, "server");
        Iterator<T> it = mo25504p0().iterator();
        while (it.hasNext()) {
            next = it.next();
            List<FeaturedDnsServer> listM3488f = ((DnsProvider) next).m3488f();
            if (!(listM3488f instanceof Collection) || !listM3488f.isEmpty()) {
                Iterator<T> it2 = listM3488f.iterator();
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

    /* JADX INFO: renamed from: i2 */
    public List<String> m25573i2() {
        List<String> listMo24518p0 = this.dnsSettingsStorage.mo24518p0();
        return listMo24518p0 == null ? c.f21219a.m25595e() : listMo24518p0;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: j0 */
    public synchronized void mo25501j0(String rule) {
        Intrinsics.m19859f(rule, "rule");
        m25544H2(_Collections.m21879E0(mo25497c(), rule));
        m25543G2(_Collections.m21879E0(mo25496a(), rule));
    }

    /* JADX INFO: renamed from: j2 */
    public DnsBootstrapUpstreamsType m25574j2() {
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsTypeMo24524v0 = this.dnsSettingsStorage.mo24524v0();
        return dnsBootstrapUpstreamsTypeMo24524v0 == null ? c.f21219a.m25596f() : dnsBootstrapUpstreamsTypeMo24524v0;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: k1 */
    public DnsServer mo25502k1(DnsServer server) {
        Object next;
        Object next2;
        Intrinsics.m19859f(server, "server");
        if (!Intrinsics.m19854a(m25563I2(server), DnsUpstreamsValidationResult.b.f21247a)) {
            f21203r.debug("Failed to validate server " + server.getId());
            return null;
        }
        Iterator<T> it = this.dnsServersManager.m3276i().m3288b().iterator();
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
            List<String> listM3492d = server.m3492d();
            if (listM3492d == null) {
                listM3492d = Collections5.m22325m();
            }
            return dnsServersManager.m3272e(name, listM3492d, server.getType());
        }
        this.dnsServersManager.m3283p(server.getId(), server.getName(), server.m3492d());
        Iterator<T> it2 = this.dnsServersManager.m3276i().m3288b().iterator();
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
        this.dnsServersManager.m3282o(dnsServer);
        return dnsServer;
    }

    /* JADX INFO: renamed from: k2 */
    public String m25575k2() {
        String strMo24522t0 = this.dnsSettingsStorage.mo24522t0();
        if (strMo24522t0 != null) {
            return strMo24522t0;
        }
        String strM25597g = c.f21219a.m25597g();
        Intrinsics.m19858e(strM25597g, "<get-CUSTOM_BLOCKING_IPV4>(...)");
        return strM25597g;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: l0 */
    public boolean mo25503l0() {
        Boolean boolMo24514l0 = this.dnsSettingsStorage.mo24514l0();
        if (boolMo24514l0 != null) {
            return boolMo24514l0.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: l2 */
    public String m25576l2() {
        String strMo24516n0 = this.dnsSettingsStorage.mo24516n0();
        if (strMo24516n0 != null) {
            return strMo24516n0;
        }
        String strM25598h = c.f21219a.m25598h();
        Intrinsics.m19858e(strM25598h, "<get-CUSTOM_BLOCKING_IPV6>(...)");
        return strM25598h;
    }

    /* JADX INFO: renamed from: m2 */
    public List<String> m25577m2() {
        return c.f21219a.m25610t();
    }

    /* JADX INFO: renamed from: n2 */
    public boolean m25578n2() {
        Boolean boolMo24508F0 = this.dnsSettingsStorage.mo24508F0();
        return boolMo24508F0 != null ? boolMo24508F0.booleanValue() : c.f21219a.m25599i();
    }

    /* JADX INFO: renamed from: o2 */
    public long m25579o2() {
        Long lMo24505C0 = this.dnsSettingsStorage.mo24505C0();
        return lMo24505C0 != null ? lMo24505C0.longValue() : c.f21219a.m25601k();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: p0 */
    public List<DnsProvider> mo25504p0() {
        return this.dnsServersManager.m3276i().m3290d();
    }

    /* JADX INFO: renamed from: p2 */
    public boolean m25580p2() {
        Boolean boolMo24517o0 = this.dnsSettingsStorage.mo24517o0();
        return boolMo24517o0 != null ? boolMo24517o0.booleanValue() : c.f21219a.m25603m();
    }

    /* JADX INFO: renamed from: q2 */
    public boolean m25581q2() {
        Boolean boolMo24527y0 = this.dnsSettingsStorage.mo24527y0();
        return boolMo24527y0 != null ? boolMo24527y0.booleanValue() : c.f21219a.m25605o();
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: r1 */
    public void mo25505r1(int id) {
        this.dnsServersManager.m3281n(id);
    }

    /* JADX INFO: renamed from: r2 */
    public boolean m25582r2() {
        Boolean boolMo24510H0 = this.dnsSettingsStorage.mo24510H0();
        if (boolMo24510H0 != null) {
            return boolMo24510H0.booleanValue();
        }
        return true;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: t */
    public synchronized void mo25506t(String rule) {
        Intrinsics.m19859f(rule, "rule");
        m25543G2(_Collections.m21883I0(mo25496a(), rule));
    }

    /* JADX INFO: renamed from: t2 */
    public List<String> m25583t2() {
        List<String> listMo24519q0 = this.dnsSettingsStorage.mo24519q0();
        if (listMo24519q0 != null) {
            return listMo24519q0;
        }
        List<String> listM25606p = c.f21219a.m25606p();
        Intrinsics.m19858e(listM25606p, "<get-FALLBACK_DOMAINS>(...)");
        return listM25606p;
    }

    @Override // p469w.DnsFilteringManager
    /* JADX INFO: renamed from: u0 */
    public DnsFilterWithMeta mo25507u0(int id) {
        Object next;
        Iterator<T> it = mo25490M0().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((DnsFilterWithMeta) next).m15034b() == id) {
                return (DnsFilterWithMeta) next;
            }
        }
        next = null;
        return (DnsFilterWithMeta) next;
    }

    /* JADX INFO: renamed from: u2 */
    public List<String> m25584u2() {
        List<String> listMo24525w0 = this.dnsSettingsStorage.mo24525w0();
        return listMo24525w0 == null ? c.f21219a.m25607q() : listMo24525w0;
    }

    /* JADX INFO: renamed from: v2 */
    public DnsFallbackUpstreamsType m25585v2() {
        DnsFallbackUpstreamsType dnsFallbackUpstreamsTypeMo24506D0 = this.dnsSettingsStorage.mo24506D0();
        return dnsFallbackUpstreamsTypeMo24506D0 == null ? c.f21219a.m25608r() : dnsFallbackUpstreamsTypeMo24506D0;
    }

    /* JADX INFO: renamed from: w2 */
    public boolean m25586w2() {
        Boolean boolMo24509G0 = this.dnsSettingsStorage.mo24509G0();
        if (boolMo24509G0 != null) {
            return boolMo24509G0.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: x2 */
    public FilterSecureDnsType m25587x2() {
        FilterSecureDnsType filterSecureDnsTypeMo24528z0 = this.dnsSettingsStorage.mo24528z0();
        return filterSecureDnsTypeMo24528z0 == null ? c.f21219a.m25609s() : filterSecureDnsTypeMo24528z0;
    }

    /* JADX INFO: renamed from: y2 */
    public DnsProxySettings.BlockingMode m25588y2() {
        DnsProxySettings.BlockingMode blockingModeMo24511I0 = this.dnsSettingsStorage.mo24511I0();
        if (blockingModeMo24511I0 != null) {
            return blockingModeMo24511I0;
        }
        DnsProxySettings.BlockingMode blockingModeM25591a = c.f21219a.m25591a();
        Intrinsics.m19858e(blockingModeM25591a, "<get-AD_BLOCK_RULES_BLOCKING_MODE>(...)");
        return blockingModeM25591a;
    }

    /* JADX INFO: renamed from: z2 */
    public List<String> m25589z2() {
        List<String> listMo24507E0 = this.dnsSettingsStorage.mo24507E0();
        return listMo24507E0 == null ? Collections5.m22325m() : listMo24507E0;
    }
}
