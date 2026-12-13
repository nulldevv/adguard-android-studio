package com.adguard.android.management.filtering;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.FilteringQuality;
import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.corelibs.proxy.SplitStrategy;
import com.adguard.flm.protobuf.ActiveRulesInfoRaw;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p030D.FilterInfoEvent;
import p030D.FilterRemovalResult;
import p030D.FilteringDefaults;
import p030D.FilteringSettings;
import p030D.FilteringSettingsFromLink;
import p032D1.FilteringExclusion;
import p040E.FlmFilterCrudDelegate;
import p040E.FlmModelMapper;
import p040E.FlmUpdateDelegate;
import p042E1.FilteringSettingsStorage;
import p042E1.FiltersStorage;
import p050F.FilteringPermissionsBundle;
import p050F.PermissionsProvider;
import p056F5.Localization;
import p124M3.BaseUpdatableModule;
import p124M3.UpdateState;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p164Q3.HttpClient;
import p210V.FilteringSettingsImpExData;
import p243Y2.CoreLibsHttpRequestHelper;
import p320e4.DecodedValue;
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
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Collections;
import p348h.AppsProvider;
import p367i7.Comparisons;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p546z1.PersistentFilteringPermissionsBundle;
import p546z1.StorageKey2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.b, reason: use source file name */
/* JADX INFO: compiled from: FilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\bv\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ¹\u00032\u00020\u00012\u00020\u0002:\få\u0001©\u0002\u009b\u0003º\u0003»\u0003\u0087\u0002B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020?H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020I2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bL\u0010HJ\u0017\u0010M\u001a\u00020I2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bM\u0010KJ\u0017\u0010N\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bN\u0010HJ\u0017\u0010O\u001a\u00020 2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bQ\u0010HJ\u0017\u0010R\u001a\u00020 2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bR\u0010PJ\u0017\u0010S\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bS\u0010HJ\u0017\u0010T\u001a\u00020 2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bT\u0010PJ\u0017\u0010U\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bU\u0010HJ\u0017\u0010V\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bV\u0010HJ\u0017\u0010W\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bW\u0010HJ\u0017\u0010X\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bX\u0010HJ\u0017\u0010Y\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bY\u0010HJ\u0017\u0010Z\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bZ\u0010HJ\u0017\u0010[\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\b[\u0010HJ\u0017\u0010\\\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\b\\\u0010HJ\u0017\u0010]\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\b]\u0010HJ\u0017\u0010^\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\b^\u0010HJ\u0017\u0010_\u001a\u00020I2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\b_\u0010KJ\u0017\u0010a\u001a\u00020`2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bc\u0010HJ\u0017\u0010d\u001a\u00020I2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bd\u0010KJ\u0017\u0010e\u001a\u00020I2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\be\u0010KJ\u0017\u0010f\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bf\u0010HJ\u0017\u0010g\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bg\u0010HJ\u0017\u0010h\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bh\u0010HJ\u0017\u0010i\u001a\u00020F2\u0006\u0010E\u001a\u00020?H\u0002¢\u0006\u0004\bi\u0010HJ\u000f\u0010j\u001a\u00020\u001dH\u0002¢\u0006\u0004\bj\u0010kJ\u0015\u0010l\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020 H\u0002¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020 H\u0002¢\u0006\u0004\bp\u0010oJ\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010q\u001a\u00020FH\u0002¢\u0006\u0004\br\u0010sJ)\u0010v\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020 0u2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010z\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b|\u0010{J\u0017\u0010}\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b}\u0010{J\u0017\u0010~\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0004\b~\u0010{JQ\u0010\u0085\u0001\u001a\u00020\u001d2\u0014\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010F0u2\b\u0010\u0081\u0001\u001a\u00030\u0080\u00012\u001d\u0010\u0084\u0001\u001a\u0018\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0006\u0012\u0004\u0018\u00010F\u0012\u0004\u0012\u00020\u001d0\u0082\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0019\u0010\u0087\u0001\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0005\b\u0087\u0001\u0010{J\u0019\u0010\u0088\u0001\u001a\u00020\u001d2\u0006\u0010y\u001a\u00020xH\u0002¢\u0006\u0005\b\u0088\u0001\u0010{J-\u0010\u008e\u0001\u001a\u00030\u008d\u0001*\u0005\u0018\u00010\u0089\u00012\u0011\u0010\u008c\u0001\u001a\f\u0018\u00010\u008a\u0001j\u0005\u0018\u0001`\u008b\u0001H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001c\u0010\u0092\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0091\u0001J\u001b\u0010\u0093\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0005\b\u0093\u0001\u0010#J\u001b\u0010\u0094\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0005\b\u0094\u0001\u0010#J\u001c\u0010\u0095\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J\u001c\u0010\u0096\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0091\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0091\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J$\u0010\u009c\u0001\u001a\u00020\u001d2\u0007\u0010\u009a\u0001\u001a\u00020%2\u0007\u0010\u009b\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J$\u0010\u009f\u0001\u001a\u00020\u001d2\u0007\u0010\u009a\u0001\u001a\u00020%2\u0007\u0010\u009e\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b\u009f\u0001\u0010\u009d\u0001J\u001c\u0010¢\u0001\u001a\u00020\u001d2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001c\u0010¤\u0001\u001a\u00020\u001d2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¤\u0001\u0010£\u0001J!\u0010¦\u0001\u001a\u00020\u001d2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020I0$H\u0016¢\u0006\u0006\b¦\u0001\u0010§\u0001J*\u0010¨\u0001\u001a\u00020\u001d2\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020%0$2\u0007\u0010\u009b\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001a\u0010«\u0001\u001a\u00020\u001d2\u0007\u0010ª\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b«\u0001\u0010#J\u001e\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\u0007\u0010ª\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001f\u0010°\u0001\u001a\u000f\u0012\u0004\u0012\u00020I\u0012\u0005\u0012\u00030¯\u00010uH\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J'\u0010³\u0001\u001a\u0004\u0018\u00010%2\b\u0010²\u0001\u001a\u00030¬\u00012\u0007\u0010\u009e\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J/\u0010·\u0001\u001a\u0004\u0018\u00010%2\u0007\u0010\u009a\u0001\u001a\u00020%2\u0007\u0010µ\u0001\u001a\u00020I2\u0007\u0010¶\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001c\u0010º\u0001\u001a\u00030¹\u00012\u0007\u0010\u009a\u0001\u001a\u00020%H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0011\u0010¼\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b¼\u0001\u0010kJ+\u0010À\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\u0007\u0010½\u0001\u001a\u00020I2\u0007\u0010¾\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J1\u0010Ã\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\r\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u00020I0$2\u0007\u0010¾\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0019\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u0001H\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\"\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\u0007\u0010½\u0001\u001a\u00020IH\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J+\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\u0007\u0010½\u0001\u001a\u00020I2\u0007\u0010É\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bÊ\u0001\u0010Á\u0001J1\u0010Ë\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\r\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u00020I0$2\u0007\u0010É\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bË\u0001\u0010Ä\u0001J\"\u0010Ì\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u00012\u0007\u0010½\u0001\u001a\u00020IH\u0016¢\u0006\u0006\bÌ\u0001\u0010È\u0001J\u0019\u0010Í\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0¿\u0001H\u0016¢\u0006\u0006\bÍ\u0001\u0010Æ\u0001J\u0011\u0010Î\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bÎ\u0001\u0010kJ\u0011\u0010Ï\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bÏ\u0001\u0010kJ\u0011\u0010Ð\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bÐ\u0001\u0010kJ\u0011\u0010Ñ\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bÑ\u0001\u0010kJ\u0011\u0010Ò\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bÒ\u0001\u0010kJ\u001e\u0010Õ\u0001\u001a\u0005\u0018\u00010Ô\u00012\u0007\u0010Ó\u0001\u001a\u00020 H\u0016¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J\u001e\u0010×\u0001\u001a\u0005\u0018\u00010Ô\u00012\u0007\u0010Ó\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b×\u0001\u0010Ö\u0001J\u001d\u0010Ù\u0001\u001a\u0004\u0018\u00010%2\u0007\u0010Ø\u0001\u001a\u00020IH\u0016¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001d\u0010Û\u0001\u001a\u0004\u0018\u00010I2\u0007\u0010Ø\u0001\u001a\u00020IH\u0016¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\"\u0010Ý\u0001\u001a\b\u0012\u0004\u0012\u00020%0$2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J)\u0010à\u0001\u001a\u000f\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0ß\u00012\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\bà\u0001\u0010á\u0001J\u0017\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020I0$H\u0016¢\u0006\u0005\bâ\u0001\u0010mJ\u0012\u0010ã\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001a\u0010å\u0001\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020FH\u0016¢\u0006\u0006\bå\u0001\u0010æ\u0001J\u001a\u0010ç\u0001\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020FH\u0016¢\u0006\u0006\bç\u0001\u0010æ\u0001J!\u0010é\u0001\u001a\t\u0012\u0004\u0012\u00020%0è\u00012\u0006\u0010q\u001a\u00020FH\u0016¢\u0006\u0006\bé\u0001\u0010ê\u0001J\u0011\u0010ë\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bë\u0001\u0010kJ\u0012\u0010ì\u0001\u001a\u00020xH\u0016¢\u0006\u0006\bì\u0001\u0010í\u0001J\u0019\u0010î\u0001\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020xH\u0016¢\u0006\u0005\bî\u0001\u0010{J\u001c\u0010ñ\u0001\u001a\u00020\u001d2\b\u0010ð\u0001\u001a\u00030ï\u0001H\u0016¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u001c\u0010ô\u0001\u001a\u00020\u001d2\b\u0010ð\u0001\u001a\u00030ó\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001a\u0010÷\u0001\u001a\u00020\u001d2\u0007\u0010ö\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b÷\u0001\u0010#J\u001a\u0010ø\u0001\u001a\u00020\u001d2\u0007\u0010ö\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bø\u0001\u0010#J\u001a\u0010ù\u0001\u001a\u00020\u001d2\u0007\u0010ö\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bù\u0001\u0010#J\u001a\u0010ú\u0001\u001a\u00020\u001d2\u0007\u0010ö\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bú\u0001\u0010#J\u0012\u0010û\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bû\u0001\u0010ä\u0001J\u0011\u0010ü\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bü\u0001\u0010kJ\u0011\u0010ý\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\bý\u0001\u0010kJ\u0012\u0010þ\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bþ\u0001\u0010ä\u0001J\u0012\u0010ÿ\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bÿ\u0001\u0010ä\u0001J0\u0010\u0082\u0002\u001a\u00020\u001d2\r\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020 0$2\r\u0010\u0081\u0002\u001a\b\u0012\u0004\u0012\u00020 0$H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J,\u0010\u0086\u0002\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0012\u0012\u0010\u0012\u0005\u0012\u00030\u0085\u0002\u0012\u0004\u0012\u00020F0ß\u00010\u0084\u00020$H\u0016¢\u0006\u0005\b\u0086\u0002\u0010mR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010\u0093\u0002R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R!\u0010¡\u0002\u001a\u00030\u009c\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u0018\u0010¥\u0002\u001a\u00030¢\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R4\u0010¨\u0002\u001a\b\u0012\u0004\u0012\u00020 0$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0$8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¦\u0002\u0010m\"\u0006\b§\u0002\u0010§\u0001R4\u0010«\u0002\u001a\b\u0012\u0004\u0012\u00020 0$2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0$8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b©\u0002\u0010m\"\u0006\bª\u0002\u0010§\u0001R+\u0010°\u0002\u001a\u0016\u0012\u0005\u0012\u00030 \u00010¬\u0002j\n\u0012\u0005\u0012\u00030 \u0001`\u00ad\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002R\u001c\u0010³\u0002\u001a\u00020 *\u00030\u008d\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b±\u0002\u0010²\u0002R)\u0010·\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b´\u0002\u0010ä\u0001\"\u0006\bµ\u0002\u0010¶\u0002R)\u0010º\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¸\u0002\u0010ä\u0001\"\u0006\b¹\u0002\u0010¶\u0002R)\u0010½\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b»\u0002\u0010ä\u0001\"\u0006\b¼\u0002\u0010¶\u0002R+\u0010Ã\u0002\u001a\u00030¾\u00022\u0007\u0010!\u001a\u00030¾\u00028V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¿\u0002\u0010À\u0002\"\u0006\bÁ\u0002\u0010Â\u0002R)\u0010Æ\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÄ\u0002\u0010ä\u0001\"\u0006\bÅ\u0002\u0010¶\u0002R)\u0010É\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÇ\u0002\u0010ä\u0001\"\u0006\bÈ\u0002\u0010¶\u0002R&\u0010E\u001a\u00020?2\u0006\u0010!\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÊ\u0002\u0010A\"\u0005\bË\u0002\u0010DR)\u0010Î\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÌ\u0002\u0010ä\u0001\"\u0006\bÍ\u0002\u0010¶\u0002R\u0017\u0010Ñ\u0002\u001a\u00020I8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÏ\u0002\u0010Ð\u0002R)\u0010Ô\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÒ\u0002\u0010ä\u0001\"\u0006\bÓ\u0002\u0010¶\u0002R\u0017\u0010Ö\u0002\u001a\u00020I8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÕ\u0002\u0010Ð\u0002R)\u0010Ù\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b×\u0002\u0010ä\u0001\"\u0006\bØ\u0002\u0010¶\u0002R\u0016\u0010Û\u0002\u001a\u00020 8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0002\u0010oR)\u0010Ý\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0002\u0010ä\u0001\"\u0006\bÜ\u0002\u0010¶\u0002R'\u0010à\u0002\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÞ\u0002\u0010o\"\u0005\bß\u0002\u0010#R)\u0010ã\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bá\u0002\u0010ä\u0001\"\u0006\bâ\u0002\u0010¶\u0002R'\u0010æ\u0002\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bä\u0002\u0010o\"\u0005\bå\u0002\u0010#R)\u0010é\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bç\u0002\u0010ä\u0001\"\u0006\bè\u0002\u0010¶\u0002R)\u0010ì\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bê\u0002\u0010ä\u0001\"\u0006\bë\u0002\u0010¶\u0002R)\u0010ï\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bí\u0002\u0010ä\u0001\"\u0006\bî\u0002\u0010¶\u0002R)\u0010ò\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bð\u0002\u0010ä\u0001\"\u0006\bñ\u0002\u0010¶\u0002R)\u0010õ\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bó\u0002\u0010ä\u0001\"\u0006\bô\u0002\u0010¶\u0002R)\u0010ø\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bö\u0002\u0010ä\u0001\"\u0006\b÷\u0002\u0010¶\u0002R)\u0010û\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bù\u0002\u0010ä\u0001\"\u0006\bú\u0002\u0010¶\u0002R)\u0010þ\u0002\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bü\u0002\u0010ä\u0001\"\u0006\bý\u0002\u0010¶\u0002R)\u0010\u0082\u0003\u001a\u00020I2\u0006\u0010!\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÿ\u0002\u0010Ð\u0002\"\u0006\b\u0080\u0003\u0010\u0081\u0003R)\u0010\u0086\u0003\u001a\u00020`2\u0006\u0010!\u001a\u00020`8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0003\u0010\u0084\u0003\"\u0006\b\u0085\u0003\u0010\u0099\u0001R)\u0010\u0089\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0003\u0010ä\u0001\"\u0006\b\u0088\u0003\u0010¶\u0002R)\u0010\u008c\u0003\u001a\u00020I2\u0006\u0010!\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0003\u0010Ð\u0002\"\u0006\b\u008b\u0003\u0010\u0081\u0003R)\u0010\u008f\u0003\u001a\u00020I2\u0006\u0010!\u001a\u00020I8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0003\u0010Ð\u0002\"\u0006\b\u008e\u0003\u0010\u0081\u0003R)\u0010\u0092\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0003\u0010ä\u0001\"\u0006\b\u0091\u0003\u0010¶\u0002R)\u0010\u0095\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0003\u0010ä\u0001\"\u0006\b\u0094\u0003\u0010¶\u0002R)\u0010\u0098\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0003\u0010ä\u0001\"\u0006\b\u0097\u0003\u0010¶\u0002R)\u0010\u009a\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0002\u0010ä\u0001\"\u0006\b\u0099\u0003\u0010¶\u0002R)\u0010\u009d\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u009b\u0003\u0010ä\u0001\"\u0006\b\u009c\u0003\u0010¶\u0002R)\u0010\u009f\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0002\u0010ä\u0001\"\u0006\b\u009e\u0003\u0010¶\u0002R'\u0010¢\u0003\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b \u0003\u0010o\"\u0005\b¡\u0003\u0010#R'\u0010¥\u0003\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b£\u0003\u0010o\"\u0005\b¤\u0003\u0010#R7\u0010ª\u0003\u001a\t\u0012\u0004\u0012\u00020I0è\u00012\r\u0010!\u001a\t\u0012\u0004\u0012\u00020I0è\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¦\u0003\u0010§\u0003\"\u0006\b¨\u0003\u0010©\u0003R)\u0010\u00ad\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b«\u0003\u0010ä\u0001\"\u0006\b¬\u0003\u0010¶\u0002R\u001c\u0010¯\u0003\u001a\b\u0012\u0004\u0012\u00020 0$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0003\u0010mR\u001c\u0010±\u0003\u001a\b\u0012\u0004\u0012\u00020 0$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b°\u0003\u0010mR)\u0010´\u0003\u001a\u00020F2\u0006\u0010!\u001a\u00020F8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b²\u0003\u0010ä\u0001\"\u0006\b³\u0003\u0010¶\u0002R\u0018\u0010¸\u0003\u001a\u00030µ\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¶\u0003\u0010·\u0003¨\u0006¼\u0003"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b;", "LM3/a;", "Lcom/adguard/android/management/filtering/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE1/r;", "filteringSettingsStorage", "LE1/t;", "filtersStorage", "LF/b;", "permissionsProvider", "Lh/d;", "appsProvider", "LF5/f;", "localization", "Lm3/e;", "bus", "LE/d;", "flmCrud", "LE/f;", "flmUpdate", "LQ3/a;", "httpClient", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LE1/r;LE1/t;LF/b;Lh/d;LF5/f;Lm3/e;LE/d;LE/f;LQ3/a;Lm3/N;)V", "Lcom/adguard/android/management/filtering/a$c;", "params", "Le7/E;", "Ec", "(Lcom/adguard/android/management/filtering/a$c;)V", "", "value", "Ic", "(Ljava/lang/String;)V", "", "Lp1/d;", "filtersWithMeta", "Kc", "(Ljava/util/List;)Ljava/util/List;", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "Dc", "(Lh/d$e;)V", "Lcom/adguard/android/management/filtering/a$c$e;", "Qb", "()Lcom/adguard/android/management/filtering/a$c$e;", "Lcom/adguard/android/management/filtering/a$c$a;", "Lb", "()Lcom/adguard/android/management/filtering/a$c$a;", "Lcom/adguard/android/management/filtering/a$c$c;", "Nb", "()Lcom/adguard/android/management/filtering/a$c$c;", "Lcom/adguard/android/management/filtering/a$c$b;", "Mb", "()Lcom/adguard/android/management/filtering/a$c$b;", "Lcom/adguard/android/management/filtering/a$c$d;", "Ob", "()Lcom/adguard/android/management/filtering/a$c$d;", "Lcom/adguard/android/management/filtering/a$c$g;", "Rb", "()Lcom/adguard/android/management/filtering/a$c$g;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "Kb", "()Lcom/adguard/android/management/filtering/StealthModeLevel;", "level", "Gb", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)V", "stealthModeLevel", "", "vc", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)Z", "", "jc", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)I", "wc", "zc", "nc", "cc", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)Ljava/lang/String;", "kc", "ac", "lc", "bc", "Ub", "Vb", "Wb", "ec", "dc", "uc", "tc", "xc", "mc", "Xb", "Yb", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "Zb", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "pc", "qc", "yc", "oc", "rc", "Bc", "Ac", "Cc", "()V", "Jb", "()Ljava/util/List;", "ic", "()Ljava/lang/String;", "hc", "fullFunctionalityAvailable", "gc", "(Z)Ljava/util/List;", "eligibleFilters", "", "Tb", "(Ljava/util/List;)Ljava/util/Map;", "LV/c;", "filteringSettingsImpExData", "Bb", "(LV/c;)V", "Hb", "Ib", "Ab", "trafficFilteringPermissions", "Lcom/adguard/android/management/filtering/b$e;", "applyStrategy", "Lkotlin/Function2;", "Lz1/m;", "permissionSetter", "Cb", "(Ljava/util/Map;Lcom/adguard/android/management/filtering/b$e;Lkotlin/jvm/functions/Function2;)V", "Db", "Eb", "Lcom/adguard/corelibs/CoreLibs$UpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lcom/adguard/android/management/filtering/a$e;", "Lc", "(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e;", "b7", "(Ljava/lang/Integer;)V", "c5", "x5", "b4", "Qa", "qa", "i8", "Da", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "filterWithMeta", "enabled", "Y9", "(Lp1/d;Z)V", "trusted", "A6", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "Q4", "(Lcom/adguard/android/model/filter/FilterGroup;)V", "ja", "filterIds", "L9", "(Ljava/util/List;)V", "k4", "(Ljava/util/List;Z)V", "url", "o3", "LD/a;", "g7", "(Ljava/lang/String;)LD/a;", "LF/a;", "C1", "()Ljava/util/Map;", "filterInfo", "r5", "(LD/a;Z)Lp1/d;", "position", "filterBody", "c4", "(Lp1/d;ILjava/lang/String;)Lp1/d;", "LD/c;", "qb", "(Lp1/d;)LD/c;", "V3", "uid", "blockAds", "Lm3/s;", "t6", "(IZ)Lm3/s;", "uids", "p5", "(Ljava/util/List;Z)Lm3/s;", "s9", "()Lm3/s;", "Q6", "(I)Lm3/s;", "filterTraffic", "O5", "w7", "d7", "X4", "rb", "u9", "pb", "R9", "f5", "packageName", "LD1/g;", "Sa", "(Ljava/lang/String;)LD1/g;", "L8", "id", "L3", "(I)Lp1/d;", "t0", "(I)Ljava/lang/Integer;", "X5", "(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;", "Le7/n;", "I8", "(Lcom/adguard/android/model/filter/FilterGroup;)Le7/n;", "G6", "f8", "()Z", "b", "(Z)Lcom/adguard/android/management/filtering/a$c;", "a9", "", "va", "(Z)Ljava/util/Set;", "B5", "Pb", "()LV/c;", "Fb", "LD/g;", "filteringSettings", "j6", "(LD/g;)V", "LD/h;", "Fa", "(LD/h;)V", "rule", "h0", "g3", "j1", "E1", "D0", "q5", "O8", "m", "C0", "rules", "disabledRules", "b1", "(Ljava/util/List;Ljava/util/List;)V", "Lkotlin/Function0;", "LM3/d;", "z", "g", "Landroid/content/Context;", "h", "LE1/r;", IntegerTokenConverter.CONVERTER_KEY, "LE1/t;", "j", "LF/b;", "k", "Lh/d;", "l", "LF5/f;", "Lm3/e;", "n", "LE/d;", "o", "LE/f;", "p", "LQ3/a;", "q", "Lm3/N;", "Lcom/adguard/android/management/filtering/b$c;", "r", "Le7/g;", "Sb", "()Lcom/adguard/android/management/filtering/b$c;", "assistant", "Lm3/L;", "s", "Lm3/L;", "singleThreadForPermissions", "a", "Fc", "allUserRules", "c", "Jc", "disabledUserRules", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "fc", "()Ljava/util/HashSet;", "disabledFilterGroups", "sc", "(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String;", "logMessage", "p0", "c6", "(Z)V", "adBlockingEnabled", "u", "H7", "annoyancesBlockingEnabled", "j3", "i5", "browsingSecurityEnabled", "", "Z2", "()J", "Hc", "(J)V", "browsingSecurityRecommendedUpdateTime", "T0", "e9", "languageSpecificAdBlockingEnabled", "I2", "ub", "stealthModeEnabled", "J5", "m6", "O0", "E6", "selfDestructingFirstPartyCookie", "X0", "()I", "firstPartyCookieValue", "C", "A4", "selfDestructingThirdPartyCookie", "H", "thirdPartyCookieValue", "V2", "ba", "hideUserAgent", "t3", "customUserAgent", "w9", "hideIpAddress", "t2", "setCustomIpAddress", "customIpAddress", "A3", "j7", "hideRefererFromThirdParties", "k0", "a3", "customReferer", "y1", "B7", "blockLocation", "m2", "W5", "blockPushApi", "A", "Q3", "blockWebRtc", "i0", "s5", "disableThirdPartyRequestsAuthorization", "G3", "l6", "disableCacheForThirdPartyRequests", "B2", "N8", "removeXClientDataHeader", "g1", "c9", "protectFromDpi", "b0", "sa", "clientHelloSplitFragmentEnabled", "p1", "setClientHelloSplitFragmentSize", "(I)V", "clientHelloSplitFragmentSize", "m1", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "setClientHelloSplitStrategy", "clientHelloSplitStrategy", "S0", "Q5", "httpSplitFragmentEnabled", "Q0", "setHttpSplitFragmentSize", "httpSplitFragmentSize", "n1", "setSplitDelayMs", "splitDelayMs", "x0", "h6", "httpSpaceJuggling", "H2", "f9", "increaseFirstPacketSize", "H1", "l9", "sendDoNotTrackSignals", "r4", "hideSearchQuery", DateTokenConverter.CONVERTER_KEY, "j2", "userFiltersEnabled", "G5", "allowListEnabled", "D8", "v9", "allowListRules", "x3", "R1", "disabledAllowListRules", "p7", "()Ljava/util/Set;", "Gc", "(Ljava/util/Set;)V", "annoyanceFilterIdsWithConsentReceived", "getUsefulAdsEnabled", "F5", "usefulAdsEnabled", "bb", "filterTrafficDefaultExclusions", "g9", "blockAdsDefaultExclusions", "k1", "P8", "writeHar", "Lcom/adguard/android/storage/FilteringQuality;", "G0", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "t", "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringManagerImpl extends BaseUpdatableModule implements FilteringManager {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u */
    public static final Logger2 f15598u = LoggerFactory.f756a.m1215b(Reflection.m34216b(FilteringManager.class));

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final FilteringSettingsStorage filteringSettingsStorage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FiltersStorage filtersStorage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PermissionsProvider permissionsProvider;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final FlmFilterCrudDelegate flmCrud;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final FlmUpdateDelegate flmUpdate;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForPermissions;

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$A */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15613i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f15614j;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$A$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15615e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f15616i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f15617j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, int i10, boolean z9) {
                super(1);
                this.f15615e = filteringManagerImpl;
                this.f15616i = i10;
                this.f15617j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                List<String> list2 = this.f15615e.appsProvider.m29385w(false).get(Integer.valueOf(this.f15616i));
                if (list2 == null) {
                    FilteringManagerImpl.INSTANCE.m16796a().debug("No package names associated with uid " + this.f15616i);
                    return;
                }
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    list.add(new PersistentFilteringPermissionsBundle(list2, Boolean.valueOf(this.f15617j), null, null, 12, null));
                    return;
                }
                persistentFilteringPermissionsBundle.m40676g(Boolean.valueOf(this.f15617j));
                int i10 = this.f15616i;
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                if (listM40673d != null && listM40673d.size() == list2.size()) {
                    List listM28198b1 = _Collections.m28198b1(listM40673d);
                    for (String str : list2) {
                        if (listM28198b1.contains(str)) {
                            listM28198b1.remove(str);
                        }
                    }
                    return;
                }
                FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + i10 + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group: " + list2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(int i10, boolean z9) {
            super(0);
            this.f15613i = i10;
            this.f15614j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15613i, this.f15614j));
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$B */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f15619i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f15620j;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$B$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15621e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<Integer> f15622i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f15623j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, List<Integer> list, boolean z9) {
                super(1);
                this.f15621e = filteringManagerImpl;
                this.f15622i = list;
                this.f15623j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                Map<Integer, List<String>> mapM29385w = this.f15621e.appsProvider.m29385w(false);
                List<Integer> list2 = this.f15622i;
                boolean z9 = this.f15623j;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    List<String> list3 = mapM29385w.get(Integer.valueOf(iIntValue));
                    if (list3 == null) {
                        FilteringManagerImpl.INSTANCE.m16796a().debug("No package associated with uid " + iIntValue);
                    } else {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                            Iterator<T> it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (setM28202d1.contains(it3.next())) {
                                    break;
                                }
                            }
                        }
                        PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                        if (persistentFilteringPermissionsBundle != null) {
                            persistentFilteringPermissionsBundle.m40676g(Boolean.valueOf(z9));
                            List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                            if (listM40673d != null && listM40673d.size() == list3.size()) {
                                List listM28198b1 = _Collections.m28198b1(listM40673d);
                                for (String str : list3) {
                                    if (listM28198b1.contains(str)) {
                                        listM28198b1.remove(str);
                                    }
                                }
                            }
                            FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + iIntValue + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group " + list3);
                            break;
                        }
                        list.add(new PersistentFilteringPermissionsBundle(list3, Boolean.valueOf(z9), null, null, 12, null));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(List<Integer> list, boolean z9) {
            super(0);
            this.f15619i = list;
            this.f15620j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15619i, this.f15620j));
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$C */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lp1/d;", "it", "", "a", "(Lp1/d;)Ljava/lang/Comparable;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final C f15624e = new C();

        public C() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.getFilter().m37206j());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$D */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lp1/d;", "it", "", "a", "(Lp1/d;)Ljava/lang/Comparable;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final D f15625e = new D();

        public D() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it.getFilter().m37205i());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$E */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lp1/d;", "it", "", "a", "(Lp1/d;)Ljava/lang/Comparable;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final E f15626e = new E();

        public E() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(it.getFilter().getDisplayOrder());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11881a extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public C11881a(Object obj) {
            super(1, obj, FilteringManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16725b(AppsProvider.e p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FilteringManagerImpl) this.receiver).m16665Dc(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m16725b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$b;", "Lcom/adguard/android/management/filtering/b$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11882b extends f {

        /* JADX INFO: renamed from: c */
        public static final C11882b f15627c = new C11882b();

        public C11882b() {
            super(-2);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\bC\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000fJ\u001d\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u000fJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000fJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000fJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b \u0010\u000fJ\u001d\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000fJ\u001d\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000fJ\u001d\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000fJ\u001d\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000fJ\u001d\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000fJ\u001d\u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0012J\u001d\u0010)\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u001d\u0010+\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000fJ\u001d\u0010,\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u0012J\u001d\u0010-\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b-\u0010\u0012J\u001d\u0010.\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b.\u0010\u000fJ\u001d\u0010/\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b/\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00102R\u001c\u00106\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00105R\u0014\u00108\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00107R\u0017\u0010<\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b:\u0010;R\u0011\u0010?\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010A\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b@\u0010>R\u0011\u0010C\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bB\u0010>R\u0011\u0010G\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0011\u0010I\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bH\u0010>R\u0011\u0010K\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bJ\u0010>R\u0011\u0010M\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bL\u0010>R\u0011\u0010P\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0011\u0010R\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bQ\u0010>R\u0011\u0010T\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bS\u0010OR\u0011\u0010V\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bU\u0010>R\u0011\u0010Y\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0011\u0010[\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bZ\u0010>R\u0011\u0010]\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\\\u0010XR\u0011\u0010_\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b^\u0010>R\u0011\u0010a\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b`\u0010XR\u0011\u0010c\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bb\u0010>R\u0011\u0010e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bd\u0010>R\u0011\u0010g\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bf\u0010>R\u0011\u0010i\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bh\u0010>R\u0011\u0010k\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bj\u0010>R\u0011\u0010m\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bl\u0010>R\u0011\u0010o\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bn\u0010>R\u0011\u0010q\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bp\u0010>R\u0011\u0010s\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\br\u0010OR\u0011\u0010u\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bt\u0010;R\u0011\u0010w\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bv\u0010;R\u0011\u0010y\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bx\u0010>R\u0011\u0010{\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bz\u0010OR\u0011\u0010}\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b|\u0010OR\u0011\u0010\u007f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b~\u0010>R\u0013\u0010\u0081\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010>R\u0013\u0010\u0083\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010>R\u0013\u0010\u0085\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010>R\u0013\u0010\u0087\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010>R\u001b\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0088\u00018F¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0088\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008a\u0001R\u0013\u0010\u008f\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010>R\u0013\u0010\u0091\u0001\u001a\u00020\u00168F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010XR\u0013\u0010\u0093\u0001\u001a\u00020\u00168F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010XR\u001b\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u0094\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0013\u0010\u0099\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010>¨\u0006\u009a\u0001"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LF5/f;", "localization", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;LF5/f;Lm3/e;)V", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "stealthModeLevel", "", "customValue", "n0", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z", "", "l", "(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I", "r0", "o0", "g0", "", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;", "d0", "g", "e0", "h", "a", "b", "c", "k", "j", "m0", "l0", "p0", "f0", DateTokenConverter.CONVERTER_KEY, "e", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "f", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "i0", "j0", "q0", "h0", "k0", "Landroid/content/Context;", "LF5/f;", "Lm3/e;", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultSettings", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "defaultStealthModeLevel", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "c0", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "undecodableClientHelloSplitStrategy", "m", "()Z", "defaultAdBlockingEnabled", "r", "defaultAnnoyancesBlockingEnabled", "v", "defaultBrowsingSecurityEnabled", "", "w", "()J", "defaultBrowsingSecurityRecommendedUpdateTime", "Q", "defaultLanguageSpecificAdBlockingEnabled", "X", "defaultStealthModeEnabled", "T", "defaultSelfDestructingFirstPartyCookie", "G", "()I", "defaultFirstPartyCookiesTtlMin", "U", "defaultSelfDestructingThirdPartyCookie", "Y", "defaultThirdPartyCookiesTtlMin", "L", "defaultHideUserAgent", "B", "()Ljava/lang/String;", "defaultCustomUserAgent", "I", "defaultHideIpAddress", "H", "defaultHiddenIp", "J", "defaultHideRefererFromThirdParties", "A", "defaultCustomReferer", "s", "defaultBlockLocation", "t", "defaultBlockPushApi", "u", "defaultBlockWebRtc", "D", "defaultDisableThirdPartyRequestsAuthorization", "C", "defaultDisableCacheForThirdPartyRequests", "S", "defaultRemoveXClientDataHeader", "R", "defaultProtectFromDpi", "x", "defaultClientHelloSplitFragmentEnabled", "y", "defaultClientHelloSplitFragmentSize", "z", "defaultClientHelloSplitStrategy", "b0", "disabledClientHelloSplitStrategy", "N", "defaultHttpSplitFragmentEnabled", "O", "defaultHttpSplitFragmentSize", "W", "defaultSplitDelayMs", "M", "defaultHttpSpaceJuggling", "P", "defaultIncreaseFirstPacketSize", "V", "defaultSendDoNotTrackSignals", "K", "defaultHideSearchQuery", "Z", "defaultUserFiltersEnabled", "", "n", "()Ljava/util/List;", "defaultAllUserRules", "F", "defaultDisabledUserRules", "o", "defaultAllowListEnabled", "p", "defaultAllowListRules", "E", "defaultDisabledAllowListRules", "", "q", "()Ljava/util/Set;", "defaultAnnoyanceFilterIdsWithConsentReceived", "a0", "defaultWriteHar", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11883c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Localization localization;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Bus bus;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final DefaultFilteringSettings defaultSettings;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final StealthModeLevel defaultStealthModeLevel;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ClientHelloSplitStrategy undecodableClientHelloSplitStrategy;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$c$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15634a;

            static {
                int[] iArr = new int[StealthModeLevel.values().length];
                try {
                    iArr[StealthModeLevel.Standard.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StealthModeLevel.High.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StealthModeLevel.Ultimate.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StealthModeLevel.Custom.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f15634a = iArr;
            }
        }

        public C11883c(Context context, Localization localization, Bus bus) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(localization, "localization");
            Intrinsics3.m34267g(bus, "bus");
            this.context = context;
            this.localization = localization;
            this.bus = bus;
            this.defaultSettings = ProxyUtils.getDefaultFilteringSettings();
            this.defaultStealthModeLevel = StealthModeLevel.Standard;
            this.undecodableClientHelloSplitStrategy = ClientHelloSplitStrategy.TcpFixed;
        }

        /* JADX INFO: renamed from: A */
        public final String m16726A() {
            return m16766h(this.defaultStealthModeLevel, "");
        }

        /* JADX INFO: renamed from: B */
        public final String m16727B() {
            return m16768i(this.defaultStealthModeLevel, "");
        }

        /* JADX INFO: renamed from: C */
        public final boolean m16728C() {
            return m16770j(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: D */
        public final boolean m16729D() {
            return m16772k(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: E */
        public final String m16730E() {
            return "";
        }

        /* JADX INFO: renamed from: F */
        public final List<String> m16731F() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: G */
        public final int m16732G() {
            return m16774l(this.defaultStealthModeLevel, this.defaultSettings.getFirstPartyCookiesTtlMin());
        }

        /* JADX INFO: renamed from: H */
        public final String m16733H() {
            StealthModeLevel stealthModeLevel = this.defaultStealthModeLevel;
            String hiddenIp = this.defaultSettings.getHiddenIp();
            Intrinsics3.m34266f(hiddenIp, "getHiddenIp(...)");
            return m16764g(stealthModeLevel, hiddenIp);
        }

        /* JADX INFO: renamed from: I */
        public final boolean m16734I() {
            return m16759d0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: J */
        public final boolean m16735J() {
            return m16761e0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: K */
        public final boolean m16736K() {
            return m16763f0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: L */
        public final boolean m16737L() {
            return m16765g0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: M */
        public final boolean m16738M() {
            return m16767h0(this.defaultStealthModeLevel, this.defaultSettings.isHttpSpaceJugglingEnabled());
        }

        /* JADX INFO: renamed from: N */
        public final boolean m16739N() {
            return m16769i0(this.defaultStealthModeLevel, true);
        }

        /* JADX INFO: renamed from: O */
        public final int m16740O() {
            return m16771j0(this.defaultStealthModeLevel, this.defaultSettings.getDefaultHttpSplitFragmentSize());
        }

        /* JADX INFO: renamed from: P */
        public final boolean m16741P() {
            return m16773k0(this.defaultStealthModeLevel, this.defaultSettings.isIncreaseFirstPacketSizeEnabled());
        }

        /* JADX INFO: renamed from: Q */
        public final boolean m16742Q() {
            return true;
        }

        /* JADX INFO: renamed from: R */
        public final boolean m16743R() {
            return m16775l0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: S */
        public final boolean m16744S() {
            return m16777m0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: T */
        public final boolean m16745T() {
            return m16779n0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: U */
        public final boolean m16746U() {
            return m16781o0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: V */
        public final boolean m16747V() {
            return m16783p0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: W */
        public final int m16748W() {
            return m16785q0(this.defaultStealthModeLevel, this.defaultSettings.getDefaultSplitDelayMs());
        }

        /* JADX INFO: renamed from: X */
        public final boolean m16749X() {
            return false;
        }

        /* JADX INFO: renamed from: Y */
        public final int m16750Y() {
            return m16787r0(this.defaultStealthModeLevel, this.defaultSettings.getThirdPartyCookiesTtlMin());
        }

        /* JADX INFO: renamed from: Z */
        public final boolean m16751Z() {
            return true;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m16752a(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return false;
            }
            if (i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: a0 */
        public final boolean m16753a0() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m16754b(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return false;
            }
            if (i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: b0 */
        public final ClientHelloSplitStrategy m16755b0() {
            return ClientHelloSplitStrategy.TcpFixed;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m16756c(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return false;
            }
            if (i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c0, reason: from getter */
        public final ClientHelloSplitStrategy getUndecodableClientHelloSplitStrategy() {
            return this.undecodableClientHelloSplitStrategy;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m16758d(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: d0 */
        public final boolean m16759d0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: e */
        public final int m16760e(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return 1;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: e0 */
        public final boolean m16761e0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return false;
            }
            if (i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: f */
        public final ClientHelloSplitStrategy m16762f(StealthModeLevel stealthModeLevel, ClientHelloSplitStrategy customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            Intrinsics3.m34267g(customValue, "customValue");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                if (i10 == 4) {
                    return customValue;
                }
                throw new NoWhenBranchMatchedException();
            }
            ClientHelloSplitStrategy.Companion companion = ClientHelloSplitStrategy.INSTANCE;
            SplitStrategy defaultChSplitStrategy = this.defaultSettings.getDefaultChSplitStrategy();
            Intrinsics3.m34266f(defaultChSplitStrategy, "getDefaultChSplitStrategy(...)");
            return companion.toClientHelloSplitStrategy(defaultChSplitStrategy);
        }

        /* JADX INFO: renamed from: f0 */
        public final boolean m16763f0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: g */
        public final String m16764g(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            Intrinsics3.m34267g(customValue, "customValue");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                String hiddenIp = this.defaultSettings.getHiddenIp();
                Intrinsics3.m34266f(hiddenIp, "getHiddenIp(...)");
                return hiddenIp;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: g0 */
        public final boolean m16765g0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return false;
            }
            if (i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: h */
        public final String m16766h(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            Intrinsics3.m34267g(customValue, "customValue");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return "";
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: h0 */
        public final boolean m16767h0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: i */
        public final String m16768i(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            Intrinsics3.m34267g(customValue, "customValue");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return "";
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: i0 */
        public final boolean m16769i0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: j */
        public final boolean m16770j(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: j0 */
        public final int m16771j0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return 1;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: k */
        public final boolean m16772k(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: k0 */
        public final boolean m16773k0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: l */
        public final int m16774l(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return this.defaultSettings.getFirstPartyCookiesTtlMin();
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: l0 */
        public final boolean m16775l0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: m */
        public final boolean m16776m() {
            return true;
        }

        /* JADX INFO: renamed from: m0 */
        public final boolean m16777m0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: n */
        public final List<String> m16778n() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: n0 */
        public final boolean m16779n0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return false;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: o */
        public final boolean m16780o() {
            return true;
        }

        /* JADX INFO: renamed from: o0 */
        public final boolean m16781o0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: p */
        public final String m16782p() {
            return "";
        }

        /* JADX INFO: renamed from: p0 */
        public final boolean m16783p0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: q */
        public final Set<Integer> m16784q() {
            return Sets2.m28321d();
        }

        /* JADX INFO: renamed from: q0 */
        public final int m16785q0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return this.defaultSettings.getDefaultSplitDelayMs();
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: r */
        public final boolean m16786r() {
            return false;
        }

        /* JADX INFO: renamed from: r0 */
        public final int m16787r0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
            int i10 = a.f15634a[stealthModeLevel.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                return this.defaultSettings.getThirdPartyCookiesTtlMin();
            }
            if (i10 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: s */
        public final boolean m16788s() {
            return m16752a(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: t */
        public final boolean m16789t() {
            return m16754b(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: u */
        public final boolean m16790u() {
            return m16756c(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: v */
        public final boolean m16791v() {
            return true;
        }

        /* JADX INFO: renamed from: w */
        public final long m16792w() {
            return 0L;
        }

        /* JADX INFO: renamed from: x */
        public final boolean m16793x() {
            return m16758d(this.defaultStealthModeLevel, true);
        }

        /* JADX INFO: renamed from: y */
        public final int m16794y() {
            return m16760e(this.defaultStealthModeLevel, this.defaultSettings.getDefaultChSplitFragmentSize());
        }

        /* JADX INFO: renamed from: z */
        public final ClientHelloSplitStrategy m16795z() {
            ClientHelloSplitStrategy.Companion companion = ClientHelloSplitStrategy.INSTANCE;
            SplitStrategy defaultChSplitStrategy = this.defaultSettings.getDefaultChSplitStrategy();
            Intrinsics3.m34266f(defaultChSplitStrategy, "getDefaultChSplitStrategy(...)");
            return companion.toClientHelloSplitStrategy(defaultChSplitStrategy);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$d, reason: case insensitive filesystem and from kotlin metadata */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$d;", "", "<init>", "()V", "LC3/n;", "LOG", "LC3/n;", "a", "()LC3/n;", "", "DEFAULT_SAFEBROWSING_UPDATE_INTERVAL_MS", "J", "", "FLM_USER_RULES_FILTER_ID", "I", "SHOW_USEFUL_ADS_FILTER_ID", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m16796a() {
            return FilteringManagerImpl.f15598u;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$e;", "", "<init>", "(Ljava/lang/String;I)V", "Keep", "Overwrite", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC11885e {
        Keep,
        Overwrite;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC11885e> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$f */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$f;", "Lp1/d;", "", "id", "<init>", "(I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static class f extends FilterWithMeta {
        public f(int i10) {
            super(new Filter2(i10, 0, "", null, "", null, null, "", Collections4.m28624m(), null), new FilterMeta(i10, true, true));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$g */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$g;", "Lcom/adguard/android/management/filtering/b$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends f {

        /* JADX INFO: renamed from: c */
        public static final g f15635c = new g();

        public g() {
            super(-1);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$h */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15636a;

        static {
            int[] iArr = new int[StealthModeLevel.values().length];
            try {
                iArr[StealthModeLevel.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StealthModeLevel.High.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StealthModeLevel.Ultimate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StealthModeLevel.Custom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15636a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$i */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "oldPermissions", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Map<String, Boolean> f15638i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EnumC11885e f15639j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<PersistentFilteringPermissionsBundle, Boolean, Unit> f15640k;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$i$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15641a;

            static {
                int[] iArr = new int[EnumC11885e.values().length];
                try {
                    iArr[EnumC11885e.Keep.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC11885e.Overwrite.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15641a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(Map<String, Boolean> map, EnumC11885e enumC11885e, Function2<? super PersistentFilteringPermissionsBundle, ? super Boolean, Unit> function2) {
            super(1);
            this.f15638i = map;
            this.f15639j = enumC11885e;
            this.f15640k = function2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<PersistentFilteringPermissionsBundle> oldPermissions) {
            List<String> listM28616e;
            Boolean bool;
            Intrinsics3.m34267g(oldPermissions, "oldPermissions");
            Map<String, Boolean> map = this.f15638i;
            EnumC11885e enumC11885e = this.f15639j;
            Function2<PersistentFilteringPermissionsBundle, Boolean, Unit> function2 = this.f15640k;
            for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle : oldPermissions) {
                Iterator<T> it = persistentFilteringPermissionsBundle.m40673d().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bool = null;
                        break;
                    }
                    Object next = it.next();
                    if (map.containsKey(next)) {
                        bool = map.get(next);
                        break;
                    }
                }
                Boolean bool2 = bool;
                int i10 = a.f15641a[enumC11885e.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2) {
                        function2.mo40893invoke(persistentFilteringPermissionsBundle, bool2);
                    }
                } else if (bool2 != null) {
                    function2.mo40893invoke(persistentFilteringPermissionsBundle, bool2);
                }
                Iterator<T> it2 = persistentFilteringPermissionsBundle.m40673d().iterator();
                while (it2.hasNext()) {
                    map.remove((String) it2.next());
                }
            }
            Map<Integer, List<String>> mapM29385w = FilteringManagerImpl.this.appsProvider.m29385w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it3 = value.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(Tuples3.m27680a((String) it3.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
            }
            Map mapM28289s = Maps2.m28289s(arrayList);
            HashSet hashSet = new HashSet();
            for (Map.Entry<String, Boolean> entry2 : this.f15638i.entrySet()) {
                String key = entry2.getKey();
                Boolean value2 = entry2.getValue();
                if (!hashSet.contains(key)) {
                    Integer num = (Integer) mapM28289s.get(key);
                    if (num == null || (listM28616e = mapM29385w.get(Integer.valueOf(num.intValue()))) == null) {
                        listM28616e = CollectionsJVM.m28616e(key);
                        FilteringManagerImpl.INSTANCE.m16796a().debug("No group associated with packageName " + key);
                    } else {
                        hashSet.addAll(listM28616e);
                    }
                    oldPermissions.add(new PersistentFilteringPermissionsBundle(listM28616e, value2, null, null, 12, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$j */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringSettingsImpExData f15642e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringManagerImpl f15643i;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$j$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lz1/m;", "", "value", "Le7/E;", "a", "(Lz1/m;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<PersistentFilteringPermissionsBundle, Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15644e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m16797a(PersistentFilteringPermissionsBundle applyFilteringPermissions, Boolean bool) {
                Intrinsics3.m34267g(applyFilteringPermissions, "$this$applyFilteringPermissions");
                applyFilteringPermissions.m40676g(bool);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle, Boolean bool) {
                m16797a(persistentFilteringPermissionsBundle, bool);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$j$b */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lz1/m;", "", "value", "Le7/E;", "a", "(Lz1/m;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<PersistentFilteringPermissionsBundle, Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f15645e = new b();

            public b() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m16798a(PersistentFilteringPermissionsBundle applyFilteringPermissions, Boolean bool) {
                Intrinsics3.m34267g(applyFilteringPermissions, "$this$applyFilteringPermissions");
                applyFilteringPermissions.m40674e(bool);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle, Boolean bool) {
                m16798a(persistentFilteringPermissionsBundle, bool);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FilteringSettingsImpExData filteringSettingsImpExData, FilteringManagerImpl filteringManagerImpl) {
            super(0);
            this.f15642e = filteringSettingsImpExData;
            this.f15643i = filteringManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<String, Boolean> mapM12047Q = this.f15642e.m12047Q();
            FilteringManagerImpl filteringManagerImpl = this.f15643i;
            if (mapM12047Q != null) {
                filteringManagerImpl.m16662Cb(mapM12047Q, EnumC11885e.Overwrite, a.f15644e);
            }
            Map<String, Boolean> mapM12057i = this.f15642e.m12057i();
            FilteringManagerImpl filteringManagerImpl2 = this.f15643i;
            if (mapM12057i != null) {
                filteringManagerImpl2.m16662Cb(mapM12057i, EnumC11885e.Overwrite, b.f15645e);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$k */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lz1/m;", "", "value", "Le7/E;", "a", "(Lz1/m;Ljava/lang/Boolean;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<PersistentFilteringPermissionsBundle, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f15646e = new k();

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m16799a(PersistentFilteringPermissionsBundle applyFilteringPermissions, Boolean bool) {
            Intrinsics3.m34267g(applyFilteringPermissions, "$this$applyFilteringPermissions");
            applyFilteringPermissions.m40676g(bool);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle, Boolean bool) {
            m16799a(persistentFilteringPermissionsBundle, bool);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$l */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/management/filtering/b$c;", "a", "()Lcom/adguard/android/management/filtering/b$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<C11883c> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C11883c invoke() {
            return new C11883c(FilteringManagerImpl.this.context, FilteringManagerImpl.this.localization, FilteringManagerImpl.this.bus);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$m */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f15648e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringManagerImpl f15649i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f15650j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List<Integer> list, FilteringManagerImpl filteringManagerImpl, boolean z9) {
            super(0);
            this.f15648e = list;
            this.f15649i = filteringManagerImpl;
            this.f15650j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<ActiveRulesInfoRaw> listM2148g;
            Logger2 logger2M16796a = FilteringManagerImpl.INSTANCE.m16796a();
            List<Integer> list = this.f15648e;
            FilteringManagerImpl filteringManagerImpl = this.f15649i;
            boolean z9 = this.f15650j;
            try {
                FilteringManagerImpl.INSTANCE.m16796a().debug("Updating missing filters with ids " + list);
                UpdateResult updateResultM2180h = FlmUpdateDelegate.m2180h(filteringManagerImpl.flmUpdate, list, true, 0, false, 12, null);
                if (updateResultM2180h != null) {
                    boolean z10 = true;
                    if (!updateResultM2180h.getUpdated_list().isEmpty()) {
                        List<FullFilterList> updated_list = updateResultM2180h.getUpdated_list();
                        ArrayList arrayList = new ArrayList(Iterables2.m28635x(updated_list, 10));
                        Iterator<T> it = updated_list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((FullFilterList) it.next()).getId()));
                        }
                        FilteringManagerImpl.INSTANCE.m16796a().debug("The following filters were updated: " + arrayList);
                        if (z9 && (listM2148g = filteringManagerImpl.flmCrud.m2148g(arrayList)) != null) {
                            if (!listM2148g.isEmpty()) {
                                Iterator<T> it2 = listM2148g.iterator();
                                do {
                                    if (it2.hasNext()) {
                                    }
                                } while (((ActiveRulesInfoRaw) it2.next()).getRules().length() <= 0);
                            }
                            z10 = false;
                            break;
                        }
                        FilteringManagerImpl.INSTANCE.m16796a().debug("Notify about the updated filters " + arrayList + ": " + z10 + ", initial read succeeded: " + z9);
                        if (z10) {
                            filteringManagerImpl.m16663Cc();
                            return;
                        }
                        return;
                    }
                }
                FilteringManagerImpl.INSTANCE.m16796a().warn("Failed to update filters with ids " + list);
            } catch (Throwable th) {
                logger2M16796a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$n */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilterWithMeta f15651e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(FilterWithMeta filterWithMeta) {
            super(0);
            this.f15651e = filterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Can't get available rules (because they don't exist) for the filter with meta " + this.f15651e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$o */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final o f15652e = new o();

        public o() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return "@@||" + it + "^$document";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$p */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public static final p f15653e = new p();

        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            return Tuples3.m27680a(FilteringManager.f.b.f15596a, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$q */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Tuples<? extends Object, ? extends Boolean>> {
        public q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            CoreLibsHttpRequestHelper coreLibsHttpRequestHelper = new CoreLibsHttpRequestHelper(FilteringManagerImpl.this.httpClient);
            FilteringManager.e eVarM16681Lc = FilteringManagerImpl.this.m16681Lc(CoreLibs.performSafeBrowsingUpdate(coreLibsHttpRequestHelper), coreLibsHttpRequestHelper.getException());
            FilteringManagerImpl filteringManagerImpl = FilteringManagerImpl.this;
            FilteringManagerImpl.INSTANCE.m16796a().debug(filteringManagerImpl.m16714sc(eVarM16681Lc));
            if (eVarM16681Lc instanceof FilteringManager.e.Success) {
                filteringManagerImpl.m16673Hc(((FilteringManager.e.Success) eVarM16681Lc).getMillis() + System.currentTimeMillis());
            } else if (eVarM16681Lc instanceof FilteringManager.e.UpToDate) {
                filteringManagerImpl.m16673Hc(((FilteringManager.e.UpToDate) eVarM16681Lc).getMillis() + System.currentTimeMillis());
            } else if (eVarM16681Lc instanceof FilteringManager.e.a) {
                filteringManagerImpl.m16673Hc(System.currentTimeMillis() + CoreConstants.MILLIS_IN_ONE_HOUR);
            }
            return Tuples3.m27680a(new FilteringManager.f.Finished(eVarM16681Lc), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$r */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f15656i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(AppsProvider.e eVar) {
            super(0);
            this.f15656i = eVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, FilteringPermissionsBundle> mapM3085v = FilteringManagerImpl.this.permissionsProvider.m3085v();
            Collection<FilteringPermissionsBundle> collectionValues = mapM3085v.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(arrayList, ((FilteringPermissionsBundle) it.next()).m40673d());
            }
            boolean zContains = _Collections.m28190X0(arrayList).contains(this.f15656i.getPackageName());
            if (!mapM3085v.containsKey(Integer.valueOf(this.f15656i.getUid())) && !zContains) {
                FilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(FilteringManager.a.class), FilteringManager.a.f15541a);
            } else {
                FilteringManagerImpl.this.permissionsProvider.m3086w();
                FilteringManagerImpl.this.permissionsProvider.m3085v();
                FilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(FilteringManager.a.class), FilteringManager.a.f15541a);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$s */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f15658i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(0);
            this.f15658i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.INSTANCE.m16796a().info("Request 'provide filter info' received");
            FilterInfo filterInfoMo16538g7 = FilteringManagerImpl.this.mo16538g7(this.f15658i);
            FilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(FilterInfoEvent.class), new FilterInfoEvent(filterInfoMo16538g7));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$t */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LF/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            return FilteringManagerImpl.this.permissionsProvider.m3085v();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$u */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$u$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15661e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Intrinsics3.m34267g(list, "list");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((PersistentFilteringPermissionsBundle) it.next()).m40674e(null);
                }
            }
        }

        public u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m3088y(a.f15661e);
            FilteringManagerImpl.this.permissionsProvider.m3071h(PermissionsProvider.e.AdBlocking).m35048c();
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$v */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15663i;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$v$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15664e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f15665i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<List<String>> f15666j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, int i10, Ref4<List<String>> ref4) {
                super(1);
                this.f15664e = filteringManagerImpl;
                this.f15665i = i10;
                this.f15666j = ref4;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                ?? r10 = (List) this.f15664e.appsProvider.m29385w(false).get(Integer.valueOf(this.f15665i));
                if (r10 == 0) {
                    FilteringManagerImpl.INSTANCE.m16796a().debug("No package names associated with uid " + this.f15665i);
                    return;
                }
                this.f15666j.f36707e = r10;
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator it2 = r10.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    list.add(new PersistentFilteringPermissionsBundle(r10, null, null, null, 10, null));
                    return;
                }
                persistentFilteringPermissionsBundle.m40674e(null);
                int i10 = this.f15665i;
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                if (listM40673d != null && listM40673d.size() == r10.size()) {
                    List listM28198b1 = _Collections.m28198b1(listM40673d);
                    for (Object obj : r10) {
                        if (listM28198b1.contains(obj)) {
                            listM28198b1.remove(obj);
                        }
                    }
                    return;
                }
                FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + i10 + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group: " + ((Object) r10));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(int i10) {
            super(0);
            this.f15663i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Ref4 ref4 = new Ref4();
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15663i, ref4));
            List<String> list = (List) ref4.f36707e;
            if (list != null) {
                FilteringManagerImpl.this.permissionsProvider.m3072i(list, PermissionsProvider.e.AdBlocking);
            }
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$w */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15668i;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$w$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15669e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f15670i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<List<String>> f15671j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, int i10, Ref4<List<String>> ref4) {
                super(1);
                this.f15669e = filteringManagerImpl;
                this.f15670i = i10;
                this.f15671j = ref4;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                ?? r10 = (List) this.f15669e.appsProvider.m29385w(false).get(Integer.valueOf(this.f15670i));
                if (r10 == 0) {
                    FilteringManagerImpl.INSTANCE.m16796a().debug("No package names associated with uid " + this.f15670i);
                    return;
                }
                this.f15671j.f36707e = r10;
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator it2 = r10.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    list.add(new PersistentFilteringPermissionsBundle(r10, null, null, null, 12, null));
                    return;
                }
                persistentFilteringPermissionsBundle.m40676g(null);
                int i10 = this.f15670i;
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                if (listM40673d != null && listM40673d.size() == r10.size()) {
                    List listM28198b1 = _Collections.m28198b1(listM40673d);
                    for (Object obj : r10) {
                        if (listM28198b1.contains(obj)) {
                            listM28198b1.remove(obj);
                        }
                    }
                    return;
                }
                FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + i10 + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group: " + ((Object) r10));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(int i10) {
            super(0);
            this.f15668i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Ref4 ref4 = new Ref4();
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15668i, ref4));
            List<String> list = (List) ref4.f36707e;
            if (list != null) {
                FilteringManagerImpl.this.permissionsProvider.m3072i(list, PermissionsProvider.e.TrafficFiltering);
            }
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$x */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$x$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15673e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Intrinsics3.m34267g(list, "list");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((PersistentFilteringPermissionsBundle) it.next()).m40676g(null);
                }
            }
        }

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
            FilteringManagerImpl.this.permissionsProvider.m3088y(a.f15673e);
            FilteringManagerImpl.this.permissionsProvider.m3071h(PermissionsProvider.e.TrafficFiltering).m35048c();
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$y */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f15675i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f15676j;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$y$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15677e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f15678i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f15679j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, int i10, boolean z9) {
                super(1);
                this.f15677e = filteringManagerImpl;
                this.f15678i = i10;
                this.f15679j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                List<String> list2 = this.f15677e.appsProvider.m29385w(false).get(Integer.valueOf(this.f15678i));
                if (list2 == null) {
                    FilteringManagerImpl.INSTANCE.m16796a().debug("No package names associated with uid " + this.f15678i);
                    return;
                }
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (setM28202d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    list.add(new PersistentFilteringPermissionsBundle(list2, null, Boolean.valueOf(this.f15679j), null, 10, null));
                    return;
                }
                persistentFilteringPermissionsBundle.m40674e(Boolean.valueOf(this.f15679j));
                int i10 = this.f15678i;
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                if (listM40673d != null && listM40673d.size() == list2.size()) {
                    List listM28198b1 = _Collections.m28198b1(listM40673d);
                    for (String str : list2) {
                        if (listM28198b1.contains(str)) {
                            listM28198b1.remove(str);
                        }
                    }
                    return;
                }
                FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + i10 + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group: " + list2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(int i10, boolean z9) {
            super(0);
            this.f15675i = i10;
            this.f15676j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15675i, this.f15676j));
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$z */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f15681i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f15682j;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$z$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f15683e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<Integer> f15684i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f15685j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, List<Integer> list, boolean z9) {
                super(1);
                this.f15683e = filteringManagerImpl;
                this.f15684i = list;
                this.f15685j = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics3.m34267g(list, "list");
                Map<Integer, List<String>> mapM29385w = this.f15683e.appsProvider.m29385w(false);
                List<Integer> list2 = this.f15684i;
                boolean z9 = this.f15685j;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    List<String> list3 = mapM29385w.get(Integer.valueOf(iIntValue));
                    if (list3 == null) {
                        FilteringManagerImpl.INSTANCE.m16796a().debug("No package names associated with uid " + iIntValue);
                    } else {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                            Iterator<T> it3 = list3.iterator();
                            while (it3.hasNext()) {
                                if (setM28202d1.contains(it3.next())) {
                                    break;
                                }
                            }
                        }
                        PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                        if (persistentFilteringPermissionsBundle != null) {
                            persistentFilteringPermissionsBundle.m40674e(Boolean.valueOf(z9));
                            List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                            if (listM40673d != null && listM40673d.size() == list3.size()) {
                                List listM28198b1 = _Collections.m28198b1(listM40673d);
                                for (String str : list3) {
                                    if (listM28198b1.contains(str)) {
                                        listM28198b1.remove(str);
                                    }
                                }
                            }
                            FilteringManagerImpl.INSTANCE.m16796a().debug("Group for uid " + iIntValue + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m40673d() + ", new group: " + list3);
                            break;
                        }
                        list.add(new PersistentFilteringPermissionsBundle(list3, null, Boolean.valueOf(z9), null, 10, null));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(List<Integer> list, boolean z9) {
            super(0);
            this.f15681i = list;
            this.f15682j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m3088y(new a(FilteringManagerImpl.this, this.f15681i, this.f15682j));
            FilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilteringManagerImpl(Context context, FilteringSettingsStorage filteringSettingsStorage, FiltersStorage filtersStorage, PermissionsProvider permissionsProvider, AppsProvider appsProvider, Localization localization, Bus bus, FlmFilterCrudDelegate flmCrud, FlmUpdateDelegate flmUpdate, HttpClient httpClient, Threading threading) {
        super("safebrowsing", threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(filteringSettingsStorage, "filteringSettingsStorage");
        Intrinsics3.m34267g(filtersStorage, "filtersStorage");
        Intrinsics3.m34267g(permissionsProvider, "permissionsProvider");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(flmCrud, "flmCrud");
        Intrinsics3.m34267g(flmUpdate, "flmUpdate");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.filteringSettingsStorage = filteringSettingsStorage;
        this.filtersStorage = filtersStorage;
        this.permissionsProvider = permissionsProvider;
        this.appsProvider = appsProvider;
        this.localization = localization;
        this.bus = bus;
        this.flmCrud = flmCrud;
        this.flmUpdate = flmUpdate;
        this.httpClient = httpClient;
        this.threading = threading;
        this.assistant = LazyJVM.m27662b(new l());
        this.singleThreadForPermissions = threading.mo34954b("filtering-manager-permissions");
        bus.mo35002b(Reflection.m34216b(AppsProvider.e.class), false, false, true, new C11881a(this));
        f15598u.info("Filtering manager is initialized");
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: A */
    public boolean mo16460A() {
        Boolean boolMo2678A = this.filteringSettingsStorage.mo2678A();
        return boolMo2678A != null ? boolMo2678A.booleanValue() : m16688Sb().m16790u();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: A3 */
    public boolean mo16461A3() {
        Boolean boolMo2679A3 = this.filteringSettingsStorage.mo2679A3();
        return boolMo2679A3 != null ? boolMo2679A3.booleanValue() : m16688Sb().m16735J();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: A4 */
    public void mo16462A4(boolean z9) {
        this.filteringSettingsStorage.mo2697P3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: A6 */
    public void mo16463A6(FilterWithMeta filterWithMeta, boolean trusted) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        if (filterWithMeta.getMeta().getTrusted() == trusted) {
            return;
        }
        this.flmCrud.m2163v(filterWithMeta.m37226b(), filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), trusted);
        m16663Cc();
    }

    /* JADX INFO: renamed from: Ab */
    public final void m16658Ab(FilteringSettingsImpExData filteringSettingsImpExData) {
        boolean zBooleanValue;
        String allAllowListRules = filteringSettingsImpExData.getAllAllowListRules();
        if (allAllowListRules != null && !Intrinsics3.m34262b(mo16471D8(), allAllowListRules)) {
            mo16586v9(allAllowListRules);
        }
        Boolean allowListEnabled = filteringSettingsImpExData.getAllowListEnabled();
        if (allowListEnabled != null && mo16546j() != (zBooleanValue = allowListEnabled.booleanValue())) {
            mo16479G5(zBooleanValue);
        }
        String disabledAllowListRules = filteringSettingsImpExData.getDisabledAllowListRules();
        if (disabledAllowListRules == null || Intrinsics3.m34262b(mo16591x3(), disabledAllowListRules)) {
            return;
        }
        mo16502R1(disabledAllowListRules);
    }

    /* JADX INFO: renamed from: Ac */
    public final boolean m16659Ac(StealthModeLevel stealthModeLevel) {
        FilterMeta meta;
        int i10 = h.f15636a[stealthModeLevel.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        FilterWithMeta filterWithMetaMo16488L3 = mo16488L3(3);
        if (filterWithMetaMo16488L3 == null || (meta = filterWithMetaMo16488L3.getMeta()) == null) {
            return false;
        }
        return meta.getEnabled();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: B2 */
    public boolean mo16464B2() {
        Boolean boolMo2680B2 = this.filteringSettingsStorage.mo2680B2();
        return boolMo2680B2 != null ? boolMo2680B2.booleanValue() : m16688Sb().m16744S();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: B5 */
    public void mo16465B5() {
        mo16495P8(m16688Sb().m16753a0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: B7 */
    public void mo16466B7(boolean z9) {
        this.filteringSettingsStorage.mo2738n4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Bb */
    public final void m16660Bb(FilteringSettingsImpExData filteringSettingsImpExData) {
        boolean zBooleanValue;
        Boolean browsingSecurityEnabled = filteringSettingsImpExData.getBrowsingSecurityEnabled();
        if (browsingSecurityEnabled == null || mo16549j3() == (zBooleanValue = browsingSecurityEnabled.booleanValue())) {
            return;
        }
        mo16544i5(zBooleanValue);
    }

    /* JADX INFO: renamed from: Bc */
    public final boolean m16661Bc(StealthModeLevel stealthModeLevel) {
        FilterMeta meta;
        int i10 = h.f15636a[stealthModeLevel.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2 || i10 == 3) {
            return true;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        FilterWithMeta filterWithMetaMo16488L3 = mo16488L3(17);
        if (filterWithMetaMo16488L3 == null || (meta = filterWithMetaMo16488L3.getMeta()) == null) {
            return false;
        }
        return meta.getEnabled();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: C */
    public boolean mo16467C() {
        Boolean boolMo2681C = this.filteringSettingsStorage.mo2681C();
        return boolMo2681C != null ? boolMo2681C.booleanValue() : m16688Sb().m16746U();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: C0 */
    public synchronized boolean mo16468C0() {
        if (mo16525c().size() == mo16515a().size()) {
            return false;
        }
        m16677Jc(mo16515a());
        return true;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: C1 */
    public Map<Integer, FilteringPermissionsBundle> mo16469C1() {
        return (Map) WorkExecutor2.m34992a(this.singleThreadForPermissions, new t()).m35048c();
    }

    /* JADX INFO: renamed from: Cb */
    public final void m16662Cb(Map<String, Boolean> trafficFilteringPermissions, EnumC11885e applyStrategy, Function2<? super PersistentFilteringPermissionsBundle, ? super Boolean, Unit> permissionSetter) {
        this.permissionsProvider.m3088y(new i(Maps2.m28293w(trafficFilteringPermissions), applyStrategy, permissionSetter));
        this.permissionsProvider.m3086w();
    }

    /* JADX INFO: renamed from: Cc */
    public final void m16663Cc() {
        this.bus.mo35001a(Reflection.m34216b(StorageChanged.class), new StorageChanged(StorageKey2.FiltersMeta));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: D0 */
    public synchronized boolean mo16470D0() {
        if (mo16515a().isEmpty()) {
            return false;
        }
        m16669Fc(Collections4.m28624m());
        m16677Jc(Collections4.m28624m());
        return true;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: D8 */
    public String mo16471D8() {
        String strMo2750C3 = this.filtersStorage.mo2750C3();
        return strMo2750C3 == null ? m16688Sb().m16782p() : strMo2750C3;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Da */
    public void mo16472Da(ClientHelloSplitStrategy value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = m16688Sb().m16795z();
        }
        filteringSettingsStorage.mo2717b4(value);
    }

    /* JADX INFO: renamed from: Db */
    public final void m16664Db(FilteringSettingsImpExData filteringSettingsImpExData) {
        WorkExecutor2.m34992a(this.singleThreadForPermissions, new j(filteringSettingsImpExData, this)).m35048c();
    }

    /* JADX INFO: renamed from: Dc */
    public final void m16665Dc(AppsProvider.e event) {
        this.singleThreadForPermissions.mo34931d(new r(event));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: E1 */
    public synchronized void mo16473E1(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        if (mo16525c().contains(rule)) {
            m16677Jc(_Collections.m28171E0(mo16525c(), rule));
        }
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: E6 */
    public void mo16474E6(boolean z9) {
        this.filteringSettingsStorage.mo2740o4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Eb */
    public final void m16666Eb(FilteringSettingsImpExData filteringSettingsImpExData) {
        List<FilterWithMeta> listM12055g;
        List<Tuples<FilterWithMeta, String>> listM12072x = filteringSettingsImpExData.m12072x();
        if (listM12072x != null) {
            List<FilterWithMeta> listM16676Jb = m16676Jb();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM16676Jb) {
                if (((FilterWithMeta) obj).getFilter().getGroup() == FilterGroup.Custom) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
            }
            List<Integer> list = (List) CollectionExtensions.m39815b(arrayList2);
            if (list != null) {
                this.flmCrud.m2142a(list);
            }
            ArrayList<Tuples> arrayList3 = new ArrayList();
            for (Object obj2 : listM12072x) {
                if (((FilterWithMeta) ((Tuples) obj2).m27666c()).getFilter().getGroup() == FilterGroup.Custom) {
                    arrayList3.add(obj2);
                }
            }
            for (Tuples tuples : arrayList3) {
                FilterWithMeta filterWithMeta = (FilterWithMeta) tuples.m27664a();
                String str = (String) tuples.m27665b();
                FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
                String subscriptionUrl = filterWithMeta.getFilter().getSubscriptionUrl();
                if (subscriptionUrl == null) {
                    subscriptionUrl = "";
                }
                File file = str != null ? new File(str) : null;
                Date lastTimeDownloaded = filterWithMeta.getFilter().getLastTimeDownloaded();
                long time = lastTimeDownloaded != null ? lastTimeDownloaded.getTime() / ((long) 1000) : 0L;
                boolean enabled = filterWithMeta.getMeta().getEnabled();
                boolean trusted = filterWithMeta.getMeta().getTrusted();
                String str2 = filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
                if (str2.length() <= 0) {
                    str2 = null;
                }
                String description = filterWithMeta.getFilter().getDescription();
                flmFilterCrudDelegate.m2156o(subscriptionUrl, file, time, enabled, trusted, str2, (description == null || description.length() <= 0) ? null : description);
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listM12072x) {
                if (((FilterWithMeta) ((Tuples) obj3).m27666c()).getFilter().getGroup() != FilterGroup.Custom) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayList4) {
                if (((FilterWithMeta) ((Tuples) obj4).m27666c()).getMeta().getEnabled()) {
                    arrayList5.add(obj4);
                }
            }
            ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList6.add(Integer.valueOf(((FilterWithMeta) ((Tuples) it2.next()).m27666c()).m37226b()));
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj5 : arrayList4) {
                if (!((FilterWithMeta) ((Tuples) obj5).m27666c()).getMeta().getEnabled()) {
                    arrayList7.add(obj5);
                }
            }
            ArrayList arrayList8 = new ArrayList(Iterables2.m28635x(arrayList7, 10));
            Iterator it3 = arrayList7.iterator();
            while (it3.hasNext()) {
                arrayList8.add(Integer.valueOf(((FilterWithMeta) ((Tuples) it3.next()).m27666c()).m37226b()));
            }
            if (!arrayList6.isEmpty()) {
                this.flmCrud.m2145d(arrayList6, true);
            }
            if (!arrayList8.isEmpty()) {
                this.flmCrud.m2145d(arrayList8, false);
            }
        }
        if (filteringSettingsImpExData.m12072x() == null && (listM12055g = filteringSettingsImpExData.m12055g()) != null) {
            ArrayList arrayList9 = new ArrayList();
            for (Object obj6 : listM12055g) {
                if (((FilterWithMeta) obj6).getMeta().getEnabled()) {
                    arrayList9.add(obj6);
                }
            }
            ArrayList arrayList10 = new ArrayList(Iterables2.m28635x(arrayList9, 10));
            Iterator it4 = arrayList9.iterator();
            while (it4.hasNext()) {
                arrayList10.add(Integer.valueOf(((FilterWithMeta) it4.next()).m37226b()));
            }
            ArrayList arrayList11 = new ArrayList();
            for (Object obj7 : listM12055g) {
                if (!((FilterWithMeta) obj7).getMeta().getEnabled()) {
                    arrayList11.add(obj7);
                }
            }
            ArrayList arrayList12 = new ArrayList(Iterables2.m28635x(arrayList11, 10));
            Iterator it5 = arrayList11.iterator();
            while (it5.hasNext()) {
                arrayList12.add(Integer.valueOf(((FilterWithMeta) it5.next()).m37226b()));
            }
            if (!arrayList10.isEmpty()) {
                this.flmCrud.m2145d(arrayList10, true);
            }
            if (!arrayList12.isEmpty()) {
                this.flmCrud.m2145d(arrayList12, false);
            }
        }
    }

    /* JADX INFO: renamed from: Ec */
    public final void m16667Ec(FilteringManager.ParamsForProtection params) {
        params.m16607g(m16689Tb(_Collections.m28194Z0(params.getRulesSnapshot().m16639a())));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: F5 */
    public void mo16475F5(boolean z9) {
        this.flmCrud.m2145d(CollectionsJVM.m28616e(10), z9);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Fa */
    public void mo16476Fa(FilteringSettingsFromLink filteringSettings) {
        Object next;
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
        boolean zBooleanValue11;
        boolean zBooleanValue12;
        boolean zBooleanValue13;
        int iIntValue;
        boolean zBooleanValue14;
        int iIntValue2;
        boolean zBooleanValue15;
        boolean zBooleanValue16;
        Intrinsics3.m34267g(filteringSettings, "filteringSettings");
        Boolean stealthModeEnabled = filteringSettings.getStealthModeEnabled();
        if (stealthModeEnabled != null && mo16485I2() != (zBooleanValue16 = stealthModeEnabled.booleanValue())) {
            mo16585ub(zBooleanValue16);
        }
        Boolean selfDestructingFirstPartyCookie = filteringSettings.getSelfDestructingFirstPartyCookie();
        if (selfDestructingFirstPartyCookie != null && mo16492O0() != (zBooleanValue15 = selfDestructingFirstPartyCookie.booleanValue())) {
            mo16474E6(zBooleanValue15);
        }
        Integer firstPartyCookieValue = filteringSettings.getFirstPartyCookieValue();
        if (firstPartyCookieValue != null && mo16510X0() != (iIntValue2 = firstPartyCookieValue.intValue())) {
            mo16522b7(Integer.valueOf(iIntValue2));
        }
        Boolean selfDestructingThirdPartyCookie = filteringSettings.getSelfDestructingThirdPartyCookie();
        if (selfDestructingThirdPartyCookie != null && mo16467C() != (zBooleanValue14 = selfDestructingThirdPartyCookie.booleanValue())) {
            mo16462A4(zBooleanValue14);
        }
        Integer thirdPartyCookieValue = filteringSettings.getThirdPartyCookieValue();
        if (thirdPartyCookieValue != null && mo16481H() != (iIntValue = thirdPartyCookieValue.intValue())) {
            mo16527c5(Integer.valueOf(iIntValue));
        }
        Boolean hideUserAgent = filteringSettings.getHideUserAgent();
        if (hideUserAgent != null && mo16507V2() != (zBooleanValue13 = hideUserAgent.booleanValue())) {
            mo16523ba(zBooleanValue13);
        }
        String customUserAgent = filteringSettings.getCustomUserAgent();
        if (customUserAgent != null && !Intrinsics3.m34262b(mo16581t3(), customUserAgent)) {
            mo16521b4(customUserAgent);
        }
        Boolean hideIpAddress = filteringSettings.getHideIpAddress();
        if (hideIpAddress != null && mo16540h() != (zBooleanValue12 = hideIpAddress.booleanValue())) {
            mo16589w9(zBooleanValue12);
        }
        String customIpAddress = filteringSettings.getCustomIpAddress();
        if (customIpAddress != null && !Intrinsics3.m34262b(mo16580t2(), customIpAddress)) {
            mo16592x5(customIpAddress);
        }
        Boolean hideRefererFromThirdParties = filteringSettings.getHideRefererFromThirdParties();
        if (hideRefererFromThirdParties != null && mo16461A3() != (zBooleanValue11 = hideRefererFromThirdParties.booleanValue())) {
            mo16551j7(zBooleanValue11);
        }
        String customReferer = filteringSettings.getCustomReferer();
        if (customReferer != null && !Intrinsics3.m34262b(mo16553k0(), customReferer)) {
            m16675Ic(customReferer);
        }
        Boolean blockLocation = filteringSettings.getBlockLocation();
        if (blockLocation != null && mo16593y1() != (zBooleanValue10 = blockLocation.booleanValue())) {
            mo16466B7(zBooleanValue10);
        }
        Boolean blockPushApi = filteringSettings.getBlockPushApi();
        if (blockPushApi != null && mo16560m2() != (zBooleanValue9 = blockPushApi.booleanValue())) {
            mo16509W5(zBooleanValue9);
        }
        Boolean blockWebRtc = filteringSettings.getBlockWebRtc();
        if (blockWebRtc != null && mo16460A() != (zBooleanValue8 = blockWebRtc.booleanValue())) {
            mo16497Q3(zBooleanValue8);
        }
        Boolean disableThirdPartyRequestsAuthorization = filteringSettings.getDisableThirdPartyRequestsAuthorization();
        if (disableThirdPartyRequestsAuthorization != null && mo16543i0() != (zBooleanValue7 = disableThirdPartyRequestsAuthorization.booleanValue())) {
            mo16576s5(zBooleanValue7);
        }
        Boolean disableCacheForThirdPartyRequests = filteringSettings.getDisableCacheForThirdPartyRequests();
        if (disableCacheForThirdPartyRequests != null && mo16478G3() != (zBooleanValue6 = disableCacheForThirdPartyRequests.booleanValue())) {
            mo16556l6(zBooleanValue6);
        }
        Boolean removeXClientDataHeader = filteringSettings.getRemoveXClientDataHeader();
        if (removeXClientDataHeader != null && mo16464B2() != (zBooleanValue5 = removeXClientDataHeader.booleanValue())) {
            mo16491N8(zBooleanValue5);
        }
        Boolean protectFromDpi = filteringSettings.getProtectFromDpi();
        if (protectFromDpi != null && mo16536g1() != (zBooleanValue4 = protectFromDpi.booleanValue())) {
            mo16529c9(zBooleanValue4);
        }
        Boolean sendDoNotTrackSignals = filteringSettings.getSendDoNotTrackSignals();
        if (sendDoNotTrackSignals != null && mo16482H1() != (zBooleanValue3 = sendDoNotTrackSignals.booleanValue())) {
            mo16557l9(zBooleanValue3);
        }
        Boolean hideSearchQuery = filteringSettings.getHideSearchQuery();
        if (hideSearchQuery != null && mo16563o() != (zBooleanValue2 = hideSearchQuery.booleanValue())) {
            mo16573r4(zBooleanValue2);
        }
        Boolean browsingSecurityEnabled = filteringSettings.getBrowsingSecurityEnabled();
        if (browsingSecurityEnabled != null && mo16549j3() != (zBooleanValue = browsingSecurityEnabled.booleanValue())) {
            mo16544i5(zBooleanValue);
        }
        Boolean blockTrackers = filteringSettings.getBlockTrackers();
        if (blockTrackers != null) {
            boolean zBooleanValue17 = blockTrackers.booleanValue();
            FilterWithMeta filterWithMetaMo16488L3 = mo16488L3(3);
            if (filterWithMetaMo16488L3 != null) {
                mo16513Y9(filterWithMetaMo16488L3, zBooleanValue17);
            }
        }
        Boolean stripUrl = filteringSettings.getStripUrl();
        if (stripUrl != null) {
            boolean zBooleanValue18 = stripUrl.booleanValue();
            FilterWithMeta filterWithMetaMo16488L4 = mo16488L3(17);
            if (filterWithMetaMo16488L4 != null) {
                mo16513Y9(filterWithMetaMo16488L4, zBooleanValue18);
            }
        }
        List<FilterWithMeta> listM1563l = filteringSettings.m1563l();
        if (listM1563l != null) {
            Iterator<T> it = listM1563l.iterator();
            while (it.hasNext()) {
                mo16513Y9((FilterWithMeta) it.next(), true);
            }
        }
        List<FilterInfo> listM1557f = filteringSettings.m1557f();
        if (listM1557f != null) {
            List<FilterWithMeta> listMo16512X5 = mo16512X5(FilterGroup.Custom);
            for (FilterInfo filterInfo : listM1557f) {
                Iterator<T> it2 = listMo16512X5.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics3.m34262b(((FilterWithMeta) next).getFilter().getSubscriptionUrl(), filterInfo.getUrl()));
                FilterWithMeta filterWithMeta = (FilterWithMeta) next;
                if (filterWithMeta != null) {
                    mo16513Y9(filterWithMeta, true);
                } else {
                    mo16574r5(filterInfo, false);
                }
            }
        }
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: Fb, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(FilteringSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        Intrinsics3.m34267g(params, "params");
        Boolean adBlockingEnabled = params.getAdBlockingEnabled();
        if (adBlockingEnabled != null && mo16565p0() != (zBooleanValue4 = adBlockingEnabled.booleanValue())) {
            mo16528c6(zBooleanValue4);
        }
        Boolean languageSpecificAdBlockingEnabled = params.getLanguageSpecificAdBlockingEnabled();
        if (languageSpecificAdBlockingEnabled != null && mo16506T0() != (zBooleanValue3 = languageSpecificAdBlockingEnabled.booleanValue())) {
            mo16532e9(zBooleanValue3);
        }
        Boolean annoyancesBlockingEnabled = params.getAnnoyancesBlockingEnabled();
        if (annoyancesBlockingEnabled != null && mo16583u() != (zBooleanValue2 = annoyancesBlockingEnabled.booleanValue())) {
            mo16484H7(zBooleanValue2);
        }
        Boolean writeHar = params.getWriteHar();
        if (writeHar != null && mo16554k1() != (zBooleanValue = writeHar.booleanValue())) {
            mo16495P8(zBooleanValue);
        }
        m16660Bb(params);
        m16672Hb(params);
        m16674Ib(params);
        m16658Ab(params);
        m16664Db(params);
        m16666Eb(params);
    }

    /* JADX INFO: renamed from: Fc */
    public final void m16669Fc(List<String> list) {
        this.filtersStorage.mo2757f(list);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: G0 */
    public FilteringQuality mo16477G0() {
        FilteringQuality filteringQuality = this.filteringSettingsStorage.getFilteringQuality();
        return filteringQuality == null ? FilteringQuality.Full : filteringQuality;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: G3 */
    public boolean mo16478G3() {
        Boolean boolMo2683G3 = this.filteringSettingsStorage.mo2683G3();
        return boolMo2683G3 != null ? boolMo2683G3.booleanValue() : m16688Sb().m16728C();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: G5 */
    public void mo16479G5(boolean z9) {
        this.filtersStorage.mo2762y3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: G6 */
    public List<Integer> mo16480G6() {
        HashSet<FilterGroup> hashSetM16701fc = m16701fc();
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
            if (filterWithMeta.getMeta().getEnabled() && filterWithMeta.getFilter().getGroup() != null && !_Collections.m28197b0(hashSetM16701fc, filterWithMeta.getFilter().getGroup())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: Gb */
    public final void m16670Gb(StealthModeLevel level) {
        mo16474E6(m16717vc(level));
        mo16522b7(Integer.valueOf(m16705jc(level)));
        mo16462A4(m16718wc(level));
        mo16527c5(Integer.valueOf(m16721zc(level)));
        mo16523ba(m16709nc(level));
        mo16521b4(m16698cc(level));
        mo16589w9(m16706kc(level));
        mo16592x5(m16696ac(level));
        mo16551j7(m16707lc(level));
        m16675Ic(m16697bc(level));
        mo16466B7(m16690Ub(level));
        mo16509W5(m16691Vb(level));
        mo16497Q3(m16692Wb(level));
        mo16576s5(m16700ec(level));
        mo16556l6(m16699dc(level));
        mo16491N8(m16716uc(level));
        mo16529c9(m16715tc(level));
        mo16578sa(m16693Xb(level));
        mo16545i8(Integer.valueOf(m16694Yb(level)));
        mo16472Da(m16695Zb(level));
        mo16501Qa(Integer.valueOf(m16720yc(level)));
        mo16499Q5(m16711pc(level));
        mo16571qa(Integer.valueOf(m16712qc(level)));
        mo16542h6(m16710oc(level));
        mo16535f9(m16713rc(level));
        mo16557l9(m16719xc(level));
        mo16573r4(m16708mc(level));
        FilterWithMeta filterWithMetaMo16488L3 = mo16488L3(17);
        if (filterWithMetaMo16488L3 != null) {
            mo16513Y9(filterWithMetaMo16488L3, m16661Bc(level));
        }
        FilterWithMeta filterWithMetaMo16488L4 = mo16488L3(3);
        if (filterWithMetaMo16488L4 != null) {
            mo16513Y9(filterWithMetaMo16488L4, m16659Ac(level));
        }
    }

    /* JADX INFO: renamed from: Gc */
    public void m16671Gc(Set<Integer> value) {
        Intrinsics3.m34267g(value, "value");
        this.filtersStorage.mo2749B3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: H */
    public int mo16481H() {
        Integer numMo2684H = this.filteringSettingsStorage.mo2684H();
        return numMo2684H != null ? numMo2684H.intValue() : m16688Sb().m16750Y();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: H1 */
    public boolean mo16482H1() {
        Boolean boolMo2685H1 = this.filteringSettingsStorage.mo2685H1();
        return boolMo2685H1 != null ? boolMo2685H1.booleanValue() : m16688Sb().m16747V();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: H2 */
    public boolean mo16483H2() {
        Boolean boolMo2686H2 = this.filteringSettingsStorage.mo2686H2();
        return boolMo2686H2 != null ? boolMo2686H2.booleanValue() : m16688Sb().m16741P();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: H7 */
    public void mo16484H7(boolean z9) {
        this.filteringSettingsStorage.mo2718c4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Hb */
    public final void m16672Hb(FilteringSettingsImpExData filteringSettingsImpExData) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue;
        boolean zBooleanValue3;
        int iIntValue2;
        int iIntValue3;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        boolean zBooleanValue7;
        boolean zBooleanValue8;
        boolean zBooleanValue9;
        boolean zBooleanValue10;
        boolean zBooleanValue11;
        boolean zBooleanValue12;
        boolean zBooleanValue13;
        boolean zBooleanValue14;
        boolean zBooleanValue15;
        boolean zBooleanValue16;
        int iIntValue4;
        boolean zBooleanValue17;
        int iIntValue5;
        boolean zBooleanValue18;
        boolean zBooleanValue19;
        Boolean stealthModeEnabled = filteringSettingsImpExData.getStealthModeEnabled();
        if (stealthModeEnabled != null && mo16485I2() != (zBooleanValue19 = stealthModeEnabled.booleanValue())) {
            mo16585ub(zBooleanValue19);
        }
        Boolean selfDestructingFirstPartyCookie = filteringSettingsImpExData.getSelfDestructingFirstPartyCookie();
        if (selfDestructingFirstPartyCookie != null && mo16492O0() != (zBooleanValue18 = selfDestructingFirstPartyCookie.booleanValue())) {
            mo16474E6(zBooleanValue18);
        }
        Integer firstPartyCookieValue = filteringSettingsImpExData.getFirstPartyCookieValue();
        if (firstPartyCookieValue != null && mo16510X0() != (iIntValue5 = firstPartyCookieValue.intValue())) {
            mo16522b7(Integer.valueOf(iIntValue5));
        }
        Boolean selfDestructingThirdPartyCookie = filteringSettingsImpExData.getSelfDestructingThirdPartyCookie();
        if (selfDestructingThirdPartyCookie != null && mo16467C() != (zBooleanValue17 = selfDestructingThirdPartyCookie.booleanValue())) {
            mo16462A4(zBooleanValue17);
        }
        Integer thirdPartyCookieValue = filteringSettingsImpExData.getThirdPartyCookieValue();
        if (thirdPartyCookieValue != null && mo16481H() != (iIntValue4 = thirdPartyCookieValue.intValue())) {
            mo16527c5(Integer.valueOf(iIntValue4));
        }
        Boolean hideUserAgent = filteringSettingsImpExData.getHideUserAgent();
        if (hideUserAgent != null && mo16507V2() != (zBooleanValue16 = hideUserAgent.booleanValue())) {
            mo16523ba(zBooleanValue16);
        }
        String customUserAgent = filteringSettingsImpExData.getCustomUserAgent();
        if (customUserAgent != null && !Intrinsics3.m34262b(mo16581t3(), customUserAgent)) {
            mo16521b4(customUserAgent);
        }
        Boolean hideIpAddress = filteringSettingsImpExData.getHideIpAddress();
        if (hideIpAddress != null && mo16540h() != (zBooleanValue15 = hideIpAddress.booleanValue())) {
            mo16589w9(zBooleanValue15);
        }
        String customIpAddress = filteringSettingsImpExData.getCustomIpAddress();
        if (customIpAddress != null && !Intrinsics3.m34262b(mo16580t2(), customIpAddress)) {
            mo16592x5(customIpAddress);
        }
        Boolean hideRefererFromThirdParties = filteringSettingsImpExData.getHideRefererFromThirdParties();
        if (hideRefererFromThirdParties != null && mo16461A3() != (zBooleanValue14 = hideRefererFromThirdParties.booleanValue())) {
            mo16551j7(zBooleanValue14);
        }
        String customReferer = filteringSettingsImpExData.getCustomReferer();
        if (customReferer != null && !Intrinsics3.m34262b(mo16553k0(), customReferer)) {
            m16675Ic(customReferer);
        }
        Boolean blockLocation = filteringSettingsImpExData.getBlockLocation();
        if (blockLocation != null && mo16593y1() != (zBooleanValue13 = blockLocation.booleanValue())) {
            mo16466B7(zBooleanValue13);
        }
        Boolean blockPushApi = filteringSettingsImpExData.getBlockPushApi();
        if (blockPushApi != null && mo16560m2() != (zBooleanValue12 = blockPushApi.booleanValue())) {
            mo16509W5(zBooleanValue12);
        }
        Boolean blockWebRtc = filteringSettingsImpExData.getBlockWebRtc();
        if (blockWebRtc != null && mo16460A() != (zBooleanValue11 = blockWebRtc.booleanValue())) {
            mo16497Q3(zBooleanValue11);
        }
        Boolean disableThirdPartyRequestsAuthorization = filteringSettingsImpExData.getDisableThirdPartyRequestsAuthorization();
        if (disableThirdPartyRequestsAuthorization != null && mo16543i0() != (zBooleanValue10 = disableThirdPartyRequestsAuthorization.booleanValue())) {
            mo16576s5(zBooleanValue10);
        }
        Boolean disableCacheForThirdPartyRequests = filteringSettingsImpExData.getDisableCacheForThirdPartyRequests();
        if (disableCacheForThirdPartyRequests != null && mo16478G3() != (zBooleanValue9 = disableCacheForThirdPartyRequests.booleanValue())) {
            mo16556l6(zBooleanValue9);
        }
        Boolean removeXClientDataHeader = filteringSettingsImpExData.getRemoveXClientDataHeader();
        if (removeXClientDataHeader != null && mo16464B2() != (zBooleanValue8 = removeXClientDataHeader.booleanValue())) {
            mo16491N8(zBooleanValue8);
        }
        Boolean protectFromDpi = filteringSettingsImpExData.getProtectFromDpi();
        if (protectFromDpi != null && mo16536g1() != (zBooleanValue7 = protectFromDpi.booleanValue())) {
            mo16529c9(zBooleanValue7);
        }
        Boolean sendDoNotTrackSignals = filteringSettingsImpExData.getSendDoNotTrackSignals();
        if (sendDoNotTrackSignals != null && mo16482H1() != (zBooleanValue6 = sendDoNotTrackSignals.booleanValue())) {
            mo16557l9(zBooleanValue6);
        }
        Boolean hideSearchQuery = filteringSettingsImpExData.getHideSearchQuery();
        if (hideSearchQuery != null && mo16563o() != (zBooleanValue5 = hideSearchQuery.booleanValue())) {
            mo16573r4(zBooleanValue5);
        }
        Boolean clientHelloSplitFragmentEnabled = filteringSettingsImpExData.getClientHelloSplitFragmentEnabled();
        if (clientHelloSplitFragmentEnabled != null && mo16519b0() != (zBooleanValue4 = clientHelloSplitFragmentEnabled.booleanValue())) {
            mo16578sa(zBooleanValue4);
        }
        Integer clientHelloSplitFragmentSize = filteringSettingsImpExData.getClientHelloSplitFragmentSize();
        if (clientHelloSplitFragmentSize != null && mo16566p1() != (iIntValue3 = clientHelloSplitFragmentSize.intValue())) {
            mo16545i8(Integer.valueOf(iIntValue3));
        }
        ClientHelloSplitStrategy clientHelloSplitStrategy = filteringSettingsImpExData.getClientHelloSplitStrategy();
        if (clientHelloSplitStrategy != null && mo16559m1() != clientHelloSplitStrategy) {
            mo16472Da(clientHelloSplitStrategy);
        }
        Integer splitDelayMs = filteringSettingsImpExData.getSplitDelayMs();
        if (splitDelayMs != null && mo16562n1() != (iIntValue2 = splitDelayMs.intValue())) {
            mo16501Qa(Integer.valueOf(iIntValue2));
        }
        Boolean httpSplitFragmentEnabled = filteringSettingsImpExData.getHttpSplitFragmentEnabled();
        if (httpSplitFragmentEnabled != null && mo16504S0() != (zBooleanValue3 = httpSplitFragmentEnabled.booleanValue())) {
            mo16499Q5(zBooleanValue3);
        }
        Integer httpSplitFragmentSize = filteringSettingsImpExData.getHttpSplitFragmentSize();
        if (httpSplitFragmentSize != null && mo16496Q0() != (iIntValue = httpSplitFragmentSize.intValue())) {
            mo16571qa(Integer.valueOf(iIntValue));
        }
        Boolean httpSpaceJuggling = filteringSettingsImpExData.getHttpSpaceJuggling();
        if (httpSpaceJuggling != null && mo16590x0() != (zBooleanValue2 = httpSpaceJuggling.booleanValue())) {
            mo16542h6(zBooleanValue2);
        }
        Boolean increaseFirstPacketSize = filteringSettingsImpExData.getIncreaseFirstPacketSize();
        if (increaseFirstPacketSize == null || mo16483H2() == (zBooleanValue = increaseFirstPacketSize.booleanValue())) {
            return;
        }
        mo16535f9(zBooleanValue);
    }

    /* JADX INFO: renamed from: Hc */
    public void m16673Hc(long j10) {
        this.filteringSettingsStorage.mo2689I3(Long.valueOf(j10));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: I2 */
    public boolean mo16485I2() {
        Boolean boolMo2688I2 = this.filteringSettingsStorage.mo2688I2();
        return boolMo2688I2 != null ? boolMo2688I2.booleanValue() : m16688Sb().m16749X();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: I8 */
    public Tuples<Integer, Integer> mo16486I8(FilterGroup group) {
        Intrinsics3.m34267g(group, "group");
        List<FilterWithMeta> listMo16512X5 = mo16512X5(group);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo16512X5) {
            if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList.add(obj);
            }
        }
        return new Tuples<>(Integer.valueOf(arrayList.size()), Integer.valueOf(listMo16512X5.size()));
    }

    /* JADX INFO: renamed from: Ib */
    public final void m16674Ib(FilteringSettingsImpExData filteringSettingsImpExData) {
        boolean zBooleanValue;
        Boolean userFiltersEnabled = filteringSettingsImpExData.getUserFiltersEnabled();
        if (userFiltersEnabled != null && mo16530d() != (zBooleanValue = userFiltersEnabled.booleanValue())) {
            mo16548j2(zBooleanValue);
        }
        List<String> listM12053e = filteringSettingsImpExData.m12053e();
        if (listM12053e != null && !Intrinsics3.m34262b(mo16515a(), listM12053e)) {
            m16669Fc(listM12053e);
        }
        List<String> listM12071w = filteringSettingsImpExData.m12071w();
        if (listM12071w == null || Intrinsics3.m34262b(mo16525c(), listM12071w)) {
            return;
        }
        m16677Jc(listM12071w);
    }

    /* JADX INFO: renamed from: Ic */
    public final void m16675Ic(String value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = m16688Sb().m16726A();
        }
        filteringSettingsStorage.mo2714a3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: J5 */
    public StealthModeLevel mo16487J5() {
        return m16678Kb();
    }

    /* JADX INFO: renamed from: Jb */
    public final List<FilterWithMeta> m16676Jb() {
        List<StoredFilterMetadata> listM2154m = this.flmCrud.m2154m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM2154m) {
            if (((StoredFilterMetadata) obj).getId() != Integer.MIN_VALUE) {
                arrayList.add(obj);
            }
        }
        return FlmModelMapper.m2177n(arrayList);
    }

    /* JADX INFO: renamed from: Jc */
    public final void m16677Jc(List<String> list) {
        this.filtersStorage.mo2758g(list);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0144  */
    /* JADX INFO: renamed from: Kb */
    public final StealthModeLevel m16678Kb() {
        FilterWithMeta filterWithMetaMo16488L3;
        FilterMeta meta;
        FilterMeta meta2;
        for (StealthModeLevel stealthModeLevel : StealthModeLevel.values()) {
            if (mo16492O0() == m16717vc(stealthModeLevel) && mo16510X0() == m16705jc(stealthModeLevel) && mo16467C() == m16718wc(stealthModeLevel) && mo16481H() == m16721zc(stealthModeLevel) && mo16507V2() == m16709nc(stealthModeLevel) && Intrinsics3.m34262b(mo16581t3(), m16698cc(stealthModeLevel)) && mo16540h() == m16706kc(stealthModeLevel) && Intrinsics3.m34262b(mo16580t2(), m16696ac(stealthModeLevel)) && mo16461A3() == m16707lc(stealthModeLevel) && Intrinsics3.m34262b(mo16553k0(), m16697bc(stealthModeLevel)) && mo16593y1() == m16690Ub(stealthModeLevel) && mo16560m2() == m16691Vb(stealthModeLevel) && mo16460A() == m16692Wb(stealthModeLevel) && mo16543i0() == m16700ec(stealthModeLevel) && mo16478G3() == m16699dc(stealthModeLevel) && mo16464B2() == m16716uc(stealthModeLevel) && mo16536g1() == m16715tc(stealthModeLevel) && mo16519b0() == m16693Xb(stealthModeLevel) && mo16566p1() == m16694Yb(stealthModeLevel) && mo16559m1() == m16695Zb(stealthModeLevel) && mo16504S0() == m16711pc(stealthModeLevel) && mo16496Q0() == m16712qc(stealthModeLevel) && mo16562n1() == m16720yc(stealthModeLevel) && mo16590x0() == m16710oc(stealthModeLevel) && mo16483H2() == m16713rc(stealthModeLevel) && mo16482H1() == m16719xc(stealthModeLevel) && mo16563o() == m16708mc(stealthModeLevel)) {
                FilterWithMeta filterWithMetaMo16488L4 = mo16488L3(17);
                if (filterWithMetaMo16488L4 == null || (meta2 = filterWithMetaMo16488L4.getMeta()) == null) {
                    filterWithMetaMo16488L3 = mo16488L3(3);
                    if (filterWithMetaMo16488L3 == null && (meta = filterWithMetaMo16488L3.getMeta()) != null) {
                        if (!(m16659Ac(stealthModeLevel) == meta.getEnabled())) {
                        }
                    }
                    return stealthModeLevel;
                }
                if (m16661Bc(stealthModeLevel) == meta2.getEnabled()) {
                    filterWithMetaMo16488L3 = mo16488L3(3);
                    if (filterWithMetaMo16488L3 == null) {
                    }
                    return stealthModeLevel;
                }
                continue;
            }
        }
        return StealthModeLevel.Custom;
    }

    /* JADX INFO: renamed from: Kc */
    public final List<FilterWithMeta> m16679Kc(List<? extends FilterWithMeta> filtersWithMeta) {
        return _Collections.m28185S0(filtersWithMeta, Comparisons.m29843b(C.f15624e, D.f15625e, E.f15626e));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: L3 */
    public FilterWithMeta mo16488L3(int id) {
        Object next;
        Iterator<T> it = m16676Jb().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((FilterWithMeta) next).m37226b() == id) {
                return (FilterWithMeta) next;
            }
        }
        next = null;
        return (FilterWithMeta) next;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: L8 */
    public FilteringExclusion mo16489L8(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        return this.permissionsProvider.m3076m(PermissionsProvider.e.TrafficFiltering, packageName);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: L9 */
    public void mo16490L9(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        Set<Integer> setM28200c1 = _Collections.m28200c1(mo16568p7());
        setM28200c1.addAll(filterIds);
        m16671Gc(setM28200c1);
    }

    /* JADX INFO: renamed from: Lb */
    public final FilteringManager.ParamsForProtection.CustomIPAddressParams m16680Lb() {
        return mo16540h() ? new FilteringManager.ParamsForProtection.CustomIPAddressParams(mo16540h(), mo16580t2()) : new FilteringManager.ParamsForProtection.CustomIPAddressParams(mo16540h(), m16688Sb().m16733H());
    }

    /* JADX INFO: renamed from: Lc */
    public final FilteringManager.e m16681Lc(CoreLibs.UpdateResult updateResult, Exception exc) {
        if (updateResult == null) {
            return FilteringManager.e.a.f15592a;
        }
        if (exc != null) {
            return FilteringManager.e.a.f15592a;
        }
        long j10 = updateResult.timeToNextUpdateSeconds;
        if (j10 <= 0 || !updateResult.updated) {
            return (j10 <= 0 || updateResult.updated) ? new FilteringManager.e.UpToDate(CoreConstants.MILLIS_IN_ONE_HOUR) : new FilteringManager.e.UpToDate(j10 * 1000);
        }
        return new FilteringManager.e.Success(j10 * 1000);
    }

    /* JADX INFO: renamed from: Mb */
    public final FilteringManager.ParamsForProtection.CustomRefererParams m16682Mb() {
        return mo16461A3() ? new FilteringManager.ParamsForProtection.CustomRefererParams(mo16461A3(), mo16553k0()) : new FilteringManager.ParamsForProtection.CustomRefererParams(mo16461A3(), m16688Sb().m16726A());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: N8 */
    public void mo16491N8(boolean z9) {
        this.filteringSettingsStorage.mo2715a4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Nb */
    public final FilteringManager.ParamsForProtection.CustomUserAgentParams m16683Nb() {
        return mo16507V2() ? new FilteringManager.ParamsForProtection.CustomUserAgentParams(mo16507V2(), mo16581t3()) : new FilteringManager.ParamsForProtection.CustomUserAgentParams(mo16507V2(), m16688Sb().m16727B());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: O0 */
    public boolean mo16492O0() {
        Boolean boolMo2695O0 = this.filteringSettingsStorage.mo2695O0();
        return boolMo2695O0 != null ? boolMo2695O0.booleanValue() : m16688Sb().m16745T();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: O5 */
    public Future<Unit> mo16493O5(int uid, boolean filterTraffic) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new A(uid, filterTraffic));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: O8 */
    public synchronized void mo16494O8() {
        this.filtersStorage.mo2757f(null);
        this.filtersStorage.mo2758g(null);
        this.filtersStorage.mo2759h(null);
    }

    /* JADX INFO: renamed from: Ob */
    public final FilteringManager.ParamsForProtection.FirstPartyCookieParams m16684Ob() {
        return mo16492O0() ? new FilteringManager.ParamsForProtection.FirstPartyCookieParams(mo16492O0(), mo16510X0()) : new FilteringManager.ParamsForProtection.FirstPartyCookieParams(mo16492O0(), m16688Sb().m16732G());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: P8 */
    public void mo16495P8(boolean z9) {
        this.filteringSettingsStorage.mo2711Y3(Boolean.valueOf(z9));
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: Pb, reason: merged with bridge method [inline-methods] */
    public FilteringSettingsImpExData mo1066sb() {
        String str;
        int i10;
        File file = new File(this.context.getFilesDir(), "filters");
        file.mkdirs();
        Map<Integer, FilteringPermissionsBundle> mapMo16469C1 = mo16469C1();
        Boolean boolValueOf = Boolean.valueOf(mo16565p0());
        Boolean boolValueOf2 = Boolean.valueOf(mo16583u());
        Boolean boolValueOf3 = Boolean.valueOf(mo16549j3());
        Boolean boolValueOf4 = Boolean.valueOf(mo16506T0());
        Boolean boolValueOf5 = Boolean.valueOf(mo16485I2());
        Boolean boolValueOf6 = Boolean.valueOf(mo16492O0());
        Integer numValueOf = Integer.valueOf(mo16510X0());
        Boolean boolValueOf7 = Boolean.valueOf(mo16467C());
        Integer numValueOf2 = Integer.valueOf(mo16481H());
        Boolean boolValueOf8 = Boolean.valueOf(mo16507V2());
        String strMo16581t3 = mo16581t3();
        Boolean boolValueOf9 = Boolean.valueOf(mo16540h());
        String strMo16580t2 = mo16580t2();
        Boolean boolValueOf10 = Boolean.valueOf(mo16461A3());
        String strMo16553k0 = mo16553k0();
        Boolean boolValueOf11 = Boolean.valueOf(mo16593y1());
        Boolean boolValueOf12 = Boolean.valueOf(mo16560m2());
        Boolean boolValueOf13 = Boolean.valueOf(mo16460A());
        Boolean boolValueOf14 = Boolean.valueOf(mo16543i0());
        Boolean boolValueOf15 = Boolean.valueOf(mo16478G3());
        Boolean boolValueOf16 = Boolean.valueOf(mo16464B2());
        Boolean boolValueOf17 = Boolean.valueOf(mo16536g1());
        Boolean boolValueOf18 = Boolean.valueOf(mo16519b0());
        Integer numValueOf3 = Integer.valueOf(mo16566p1());
        ClientHelloSplitStrategy clientHelloSplitStrategyMo16559m1 = mo16559m1();
        Boolean boolValueOf19 = Boolean.valueOf(mo16504S0());
        Integer numValueOf4 = Integer.valueOf(mo16496Q0());
        Integer numValueOf5 = Integer.valueOf(mo16562n1());
        Boolean boolValueOf20 = Boolean.valueOf(mo16590x0());
        Boolean boolValueOf21 = Boolean.valueOf(mo16483H2());
        Boolean boolValueOf22 = Boolean.valueOf(mo16482H1());
        Boolean boolValueOf23 = Boolean.valueOf(mo16563o());
        Boolean boolValueOf24 = Boolean.valueOf(mo16554k1());
        Collection<FilteringPermissionsBundle> collectionValues = mapMo16469C1.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            str = strMo16581t3;
            i10 = 10;
            if (!it.hasNext()) {
                break;
            }
            FilteringPermissionsBundle filteringPermissionsBundle = (FilteringPermissionsBundle) it.next();
            Iterator it2 = it;
            List<String> listM40673d = filteringPermissionsBundle.m40673d();
            Boolean bool = boolValueOf8;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM40673d, 10));
            for (Iterator it3 = listM40673d.iterator(); it3.hasNext(); it3 = it3) {
                arrayList2.add(Tuples3.m27680a((String) it3.next(), filteringPermissionsBundle.getBlockAds()));
            }
            MutableCollections.m28640C(arrayList, arrayList2);
            strMo16581t3 = str;
            it = it2;
            boolValueOf8 = bool;
        }
        Boolean bool2 = boolValueOf8;
        Map mapM28289s = Maps2.m28289s(arrayList);
        Collection<FilteringPermissionsBundle> collectionValues2 = mapMo16469C1.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = collectionValues2.iterator();
        while (it4.hasNext()) {
            FilteringPermissionsBundle filteringPermissionsBundle2 = (FilteringPermissionsBundle) it4.next();
            List<String> listM40673d2 = filteringPermissionsBundle2.m40673d();
            Iterator it5 = it4;
            Integer num = numValueOf2;
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listM40673d2, i10));
            Iterator<T> it6 = listM40673d2.iterator();
            while (it6.hasNext()) {
                arrayList4.add(Tuples3.m27680a((String) it6.next(), filteringPermissionsBundle2.getFilterTraffic()));
            }
            MutableCollections.m28640C(arrayList3, arrayList4);
            it4 = it5;
            numValueOf2 = num;
            i10 = 10;
        }
        Integer num2 = numValueOf2;
        Map mapM28289s2 = Maps2.m28289s(arrayList3);
        Boolean boolValueOf25 = Boolean.valueOf(mo16530d());
        List<String> listMo16515a = mo16515a();
        List<String> listMo16525c = mo16525c();
        Boolean boolValueOf26 = Boolean.valueOf(mo16546j());
        String strMo16471D8 = mo16471D8();
        String strMo16591x3 = mo16591x3();
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(listM16676Jb, 10));
        Iterator it7 = listM16676Jb.iterator();
        while (it7.hasNext()) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) it7.next();
            Iterator it8 = it7;
            int iM37226b = filterWithMeta.m37226b();
            List<String> list = listMo16515a;
            StringBuilder sb = new StringBuilder();
            Map map = mapM28289s2;
            sb.append("filter_");
            sb.append(iM37226b);
            sb.append(".txt");
            String absolutePath = new File(file, sb.toString()).getAbsolutePath();
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM37226b2 = filterWithMeta.m37226b();
            Intrinsics3.m34264d(absolutePath);
            flmFilterCrudDelegate.m2162u(iM37226b2, absolutePath);
            arrayList5.add(Tuples3.m27680a(filterWithMeta, absolutePath));
            it7 = it8;
            listMo16515a = list;
            mapM28289s2 = map;
        }
        return new FilteringSettingsImpExData(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, numValueOf, boolValueOf7, num2, bool2, str, boolValueOf9, strMo16580t2, boolValueOf10, strMo16553k0, boolValueOf11, boolValueOf12, boolValueOf13, boolValueOf14, boolValueOf15, boolValueOf16, boolValueOf17, boolValueOf18, numValueOf3, clientHelloSplitStrategyMo16559m1, boolValueOf19, numValueOf4, numValueOf5, boolValueOf20, boolValueOf21, boolValueOf22, boolValueOf23, boolValueOf24, mapM28289s, mapM28289s2, boolValueOf25, listMo16515a, listMo16525c, boolValueOf26, strMo16471D8, strMo16591x3, arrayList5, _Collections.m28174H0(mo16512X5(FilterGroup.Annoyances), mo16512X5(FilterGroup.Social)));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q0 */
    public int mo16496Q0() {
        Integer numMo2698Q0 = this.filteringSettingsStorage.mo2698Q0();
        return numMo2698Q0 != null ? numMo2698Q0.intValue() : m16688Sb().m16740O();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q3 */
    public void mo16497Q3(boolean z9) {
        this.filteringSettingsStorage.mo2693M3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q4 */
    public void mo16498Q4(FilterGroup group) {
        Intrinsics3.m34267g(group, "group");
        Set<String> setM1503a = FilteringDefaults.f913a.m1503a(this.context);
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == group) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj2;
            if (filterWithMeta.getFilter().m37206j() && filterWithMeta.getFilter().m37210n(setM1503a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (true ^ _Collections.m28202d1(arrayList3).contains(Integer.valueOf(((FilterWithMeta) obj3).m37226b()))) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(arrayList4, 10));
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            arrayList5.add(Integer.valueOf(((FilterWithMeta) it2.next()).m37226b()));
        }
        if (!arrayList3.isEmpty()) {
            this.flmCrud.m2145d(arrayList3, true);
        }
        if (!arrayList5.isEmpty()) {
            this.flmCrud.m2145d(arrayList5, false);
        }
        m16663Cc();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q5 */
    public void mo16499Q5(boolean z9) {
        this.filteringSettingsStorage.mo2694N3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q6 */
    public Future<Unit> mo16500Q6(int uid) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new v(uid));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Qa */
    public void mo16501Qa(Integer value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = Integer.valueOf(m16688Sb().m16748W());
        }
        filteringSettingsStorage.mo2696O3(value);
    }

    /* JADX INFO: renamed from: Qb */
    public final FilteringManager.ParamsForProtection.ProtectAgainstDPIParams m16686Qb() {
        if (!mo16536g1()) {
            return new FilteringManager.ParamsForProtection.ProtectAgainstDPIParams(mo16536g1(), m16688Sb().m16794y(), m16688Sb().m16795z(), m16688Sb().m16740O(), m16688Sb().m16738M(), m16688Sb().m16741P());
        }
        return new FilteringManager.ParamsForProtection.ProtectAgainstDPIParams(mo16536g1(), mo16519b0() ? mo16566p1() : 0, mo16519b0() ? mo16559m1() : m16688Sb().m16755b0(), mo16504S0() ? mo16496Q0() : 0, mo16590x0(), mo16483H2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: R1 */
    public void mo16502R1(String value) {
        Intrinsics3.m34267g(value, "value");
        this.filtersStorage.mo2751R1(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: R9 */
    public void mo16503R9() {
        this.filteringSettingsStorage.mo2727i4(null);
    }

    /* JADX INFO: renamed from: Rb */
    public final FilteringManager.ParamsForProtection.ThirdPartyCookieParams m16687Rb() {
        return mo16467C() ? new FilteringManager.ParamsForProtection.ThirdPartyCookieParams(mo16467C(), mo16481H()) : new FilteringManager.ParamsForProtection.ThirdPartyCookieParams(mo16467C(), m16688Sb().m16750Y());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: S0 */
    public boolean mo16504S0() {
        Boolean boolMo2701S0 = this.filteringSettingsStorage.mo2701S0();
        return boolMo2701S0 != null ? boolMo2701S0.booleanValue() : m16688Sb().m16739N();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Sa */
    public FilteringExclusion mo16505Sa(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        return this.permissionsProvider.m3076m(PermissionsProvider.e.AdBlocking, packageName);
    }

    /* JADX INFO: renamed from: Sb */
    public final C11883c m16688Sb() {
        return (C11883c) this.assistant.getValue();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: T0 */
    public boolean mo16506T0() {
        Boolean boolMo2703T0 = this.filteringSettingsStorage.mo2703T0();
        return boolMo2703T0 != null ? boolMo2703T0.booleanValue() : m16688Sb().m16742Q();
    }

    /* JADX INFO: renamed from: Tb */
    public final Map<FilterWithMeta, String> m16689Tb(List<? extends FilterWithMeta> eligibleFilters) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(eligibleFilters, 10));
        Iterator<T> it = eligibleFilters.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        List<ActiveRulesInfoRaw> listM2148g = this.flmCrud.m2148g(arrayList);
        boolean z9 = listM2148g != null;
        if (listM2148g == null) {
            listM2148g = Collections4.m28624m();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM2148g, 10)), 16));
        for (ActiveRulesInfoRaw activeRulesInfoRaw : listM2148g) {
            Tuples tuplesM27680a = Tuples3.m27680a(Integer.valueOf(activeRulesInfoRaw.getFilter_id()), activeRulesInfoRaw.getRules());
            linkedHashMap.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(eligibleFilters, 10)), 16));
        for (Object obj : eligibleFilters) {
            String str = (String) linkedHashMap.get(Integer.valueOf(((FilterWithMeta) obj).m37226b()));
            if (str == null) {
                str = "";
            }
            linkedHashMap2.put(obj, str);
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) entry.getKey();
            boolean z10 = ((String) entry.getValue()).length() > 0;
            if (!z10) {
                f15598u.mo1128k(new n(filterWithMeta));
                arrayList2.add(Integer.valueOf(filterWithMeta.m37226b()));
            }
            if (z10) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        if (mo16530d()) {
            map.put(g.f15635c, m16704ic());
        }
        if (mo16546j()) {
            map.put(C11882b.f15627c, m16703hc());
        }
        if (!arrayList2.isEmpty()) {
            this.threading.getBackground().mo34931d(new m(arrayList2, this, z9));
        }
        return map;
    }

    /* JADX INFO: renamed from: Ub */
    public final boolean m16690Ub(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16752a(stealthModeLevel, mo16593y1());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: V2 */
    public boolean mo16507V2() {
        Boolean boolMo2706V2 = this.filteringSettingsStorage.mo2706V2();
        return boolMo2706V2 != null ? boolMo2706V2.booleanValue() : m16688Sb().m16737L();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: V3 */
    public void mo16508V3() {
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == FilterGroup.Custom) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        if (!arrayList2.isEmpty()) {
            this.flmCrud.m2142a(arrayList2);
        }
        m16663Cc();
    }

    /* JADX INFO: renamed from: Vb */
    public final boolean m16691Vb(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16754b(stealthModeLevel, mo16560m2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: W5 */
    public void mo16509W5(boolean z9) {
        this.filteringSettingsStorage.mo2687H3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Wb */
    public final boolean m16692Wb(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16756c(stealthModeLevel, mo16460A());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: X0 */
    public int mo16510X0() {
        Integer numMo2709X0 = this.filteringSettingsStorage.mo2709X0();
        return numMo2709X0 != null ? numMo2709X0.intValue() : m16688Sb().m16732G();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: X4 */
    public Future<Unit> mo16511X4() {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new x());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: X5 */
    public List<FilterWithMeta> mo16512X5(FilterGroup group) {
        Intrinsics3.m34267g(group, "group");
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == group) {
                arrayList.add(obj);
            }
        }
        return m16679Kc(arrayList);
    }

    /* JADX INFO: renamed from: Xb */
    public final boolean m16693Xb(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16758d(stealthModeLevel, mo16519b0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Y9 */
    public void mo16513Y9(FilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        if (filterWithMeta.getMeta().getEnabled() == enabled) {
            return;
        }
        this.flmCrud.m2145d(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m37226b())), enabled);
        m16663Cc();
    }

    /* JADX INFO: renamed from: Yb */
    public final int m16694Yb(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16760e(stealthModeLevel, mo16566p1());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Z2 */
    public long mo16514Z2() {
        Long lMo2712Z2 = this.filteringSettingsStorage.mo2712Z2();
        return lMo2712Z2 != null ? lMo2712Z2.longValue() : m16688Sb().m16792w();
    }

    /* JADX INFO: renamed from: Zb */
    public final ClientHelloSplitStrategy m16695Zb(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16762f(stealthModeLevel, mo16559m1());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: a */
    public List<String> mo16515a() {
        List<String> listMo2752a = this.filtersStorage.mo2752a();
        return listMo2752a == null ? m16688Sb().m16778n() : listMo2752a;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: a3 */
    public void mo16516a3(String value) {
        Intrinsics3.m34267g(value, "value");
        this.filteringSettingsStorage.mo2714a3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: a9 */
    public FilteringManager.ParamsForProtection mo16517a9(boolean fullFunctionalityAvailable) {
        FilteringManager.ParamsForProtection paramsForProtectionMo16518b = mo16518b(fullFunctionalityAvailable);
        m16667Ec(paramsForProtectionMo16518b);
        return paramsForProtectionMo16518b;
    }

    /* JADX INFO: renamed from: ac */
    public final String m16696ac(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16764g(stealthModeLevel, mo16580t2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b */
    public FilteringManager.ParamsForProtection mo16518b(boolean fullFunctionalityAvailable) {
        Set setM28202d1 = _Collections.m28202d1(m16702gc(fullFunctionalityAvailable));
        boolean zMo16530d = mo16530d();
        String strM16704ic = m16704ic();
        if (!mo16530d()) {
            strM16704ic = null;
        }
        String str = strM16704ic == null ? "" : strM16704ic;
        boolean zMo16546j = mo16546j();
        String strM16703hc = m16703hc();
        if (!mo16546j()) {
            strM16703hc = null;
        }
        return new FilteringManager.ParamsForProtection(mo16477G0(), mo16549j3() && fullFunctionalityAvailable, mo16554k1(), (mo16485I2() && fullFunctionalityAvailable) ? new FilteringManager.ParamsForProtection.StealthModeParams(m16684Ob(), m16687Rb(), m16683Nb(), m16680Lb(), m16682Mb(), mo16593y1(), mo16560m2(), mo16460A(), mo16543i0(), mo16478G3(), mo16464B2(), m16686Qb(), mo16562n1(), mo16482H1(), mo16563o()) : null, new FilteringManager.RulesSnapshot(setM28202d1, zMo16530d, str, zMo16546j, strM16703hc == null ? "" : strM16703hc));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b0 */
    public boolean mo16519b0() {
        Boolean boolMo2716b0 = this.filteringSettingsStorage.mo2716b0();
        return boolMo2716b0 != null ? boolMo2716b0.booleanValue() : m16688Sb().m16793x();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b1 */
    public synchronized void mo16520b1(List<String> rules, List<String> disabledRules) {
        Intrinsics3.m34267g(rules, "rules");
        Intrinsics3.m34267g(disabledRules, "disabledRules");
        m16669Fc(rules);
        m16677Jc(disabledRules);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b4 */
    public void mo16521b4(String value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = m16688Sb().m16727B();
        }
        filteringSettingsStorage.mo2691K3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b7 */
    public void mo16522b7(Integer value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = Integer.valueOf(m16688Sb().m16732G());
        }
        filteringSettingsStorage.mo2710X3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: ba */
    public void mo16523ba(boolean z9) {
        this.filteringSettingsStorage.mo2708W3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: bb */
    public List<String> mo16524bb() {
        List<FilteringExclusion> listM3081r = this.permissionsProvider.m3081r();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3081r, 10));
        Iterator<T> it = listM3081r.iterator();
        while (it.hasNext()) {
            arrayList.add(((FilteringExclusion) it.next()).getPackageName());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: bc */
    public final String m16697bc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16766h(stealthModeLevel, mo16553k0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c */
    public List<String> mo16525c() {
        List<String> listMo2754c = this.filtersStorage.mo2754c();
        return listMo2754c == null ? m16688Sb().m16731F() : listMo2754c;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c4 */
    public FilterWithMeta mo16526c4(FilterWithMeta filterWithMeta, int position, String filterBody) {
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
        boolean trusted = filterWithMeta.getMeta().getTrusted();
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
        FullFilterList fullFilterListM2157p = flmFilterCrudDelegate.m2157p(str2, time, enabled, trusted, filterBody, str4, str);
        if (fullFilterListM2157p == null) {
            return null;
        }
        m16663Cc();
        return FlmModelMapper.m2175l(fullFilterListM2157p);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c5 */
    public void mo16527c5(Integer value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = Integer.valueOf(m16688Sb().m16750Y());
        }
        filteringSettingsStorage.mo2725h4(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c6 */
    public void mo16528c6(boolean z9) {
        this.filteringSettingsStorage.mo2692L3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c9 */
    public void mo16529c9(boolean z9) {
        this.filteringSettingsStorage.mo2702S3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: cc */
    public final String m16698cc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16768i(stealthModeLevel, mo16581t3());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: d */
    public boolean mo16530d() {
        Boolean boolMo2755d = this.filtersStorage.mo2755d();
        return boolMo2755d != null ? boolMo2755d.booleanValue() : m16688Sb().m16751Z();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: d7 */
    public Future<Unit> mo16531d7(int uid) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new w(uid));
    }

    /* JADX INFO: renamed from: dc */
    public final boolean m16699dc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16770j(stealthModeLevel, mo16478G3());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: e9 */
    public void mo16532e9(boolean z9) {
        this.filteringSettingsStorage.mo2704T3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: ec */
    public final boolean m16700ec(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16772k(stealthModeLevel, mo16543i0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: f5 */
    public void mo16533f5() {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        filteringSettingsStorage.mo2707V3(null);
        filteringSettingsStorage.mo2740o4(null);
        filteringSettingsStorage.mo2710X3(null);
        filteringSettingsStorage.mo2697P3(null);
        filteringSettingsStorage.mo2725h4(null);
        filteringSettingsStorage.mo2708W3(null);
        filteringSettingsStorage.mo2691K3(null);
        filteringSettingsStorage.mo2719d4(null);
        filteringSettingsStorage.mo2720e4(null);
        filteringSettingsStorage.mo2732k4(null);
        filteringSettingsStorage.mo2714a3(null);
        filteringSettingsStorage.mo2738n4(null);
        filteringSettingsStorage.mo2687H3(null);
        filteringSettingsStorage.mo2693M3(null);
        filteringSettingsStorage.mo2729j4(null);
        filteringSettingsStorage.mo2733l4(null);
        filteringSettingsStorage.mo2715a4(null);
        filteringSettingsStorage.mo2723g4(null);
        filteringSettingsStorage.mo2705U3(null);
        filteringSettingsStorage.mo2702S3(null);
        filteringSettingsStorage.mo2700R3(null);
        filteringSettingsStorage.mo2690J3(null);
        filteringSettingsStorage.mo2717b4(null);
        filteringSettingsStorage.mo2694N3(null);
        filteringSettingsStorage.mo2699Q3(null);
        filteringSettingsStorage.mo2696O3(null);
        filteringSettingsStorage.mo2736m4(null);
        filteringSettingsStorage.mo2721f4(null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: f8 */
    public boolean mo16534f8() {
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        if ((listM16676Jb instanceof Collection) && listM16676Jb.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM16676Jb.iterator();
        while (it.hasNext()) {
            if (((FilterWithMeta) it.next()).getMeta().getEnabled()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: f9 */
    public void mo16535f9(boolean z9) {
        this.filteringSettingsStorage.mo2721f4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: fc */
    public final HashSet<FilterGroup> m16701fc() {
        HashSet<FilterGroup> hashSet = new HashSet<>();
        if (!mo16565p0()) {
            hashSet.addAll(FilteringManager.INSTANCE.m16594a());
        }
        if (!mo16506T0()) {
            hashSet.add(FilterGroup.Language);
        }
        if (!mo16583u()) {
            hashSet.addAll(FilteringManager.INSTANCE.m16596c());
        }
        if (!mo16485I2()) {
            hashSet.add(FilterGroup.Privacy);
        }
        return hashSet;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g1 */
    public boolean mo16536g1() {
        Boolean boolMo2722g1 = this.filteringSettingsStorage.mo2722g1();
        return boolMo2722g1 != null ? boolMo2722g1.booleanValue() : m16688Sb().m16743R();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g3 */
    public synchronized void mo16537g3(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        m16677Jc(_Collections.m28171E0(mo16525c(), rule));
        m16669Fc(_Collections.m28171E0(mo16515a(), rule));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g7 */
    public FilterInfo mo16538g7(String url) {
        Intrinsics3.m34267g(url, "url");
        f15598u.info("Request 'provide filter info sync' received");
        FilterListMetadataWithBody filterListMetadataWithBodyM2147f = this.flmCrud.m2147f(url);
        if (filterListMetadataWithBodyM2147f == null) {
            return null;
        }
        FilterInfo filterInfo = new FilterInfo(null, filterListMetadataWithBodyM2147f.getFilter_body(), url);
        FilterListMetadata metadata = filterListMetadataWithBodyM2147f.getMetadata();
        if (metadata != null) {
            if (!StringsJVM.m8997y(metadata.getTitle())) {
                filterInfo.m1492i(metadata.getTitle());
            }
            if (!StringsJVM.m8997y(metadata.getDescription())) {
                filterInfo.m1490g(metadata.getDescription());
            }
            if (!StringsJVM.m8997y(metadata.getHomepage())) {
                filterInfo.m1491h(metadata.getHomepage());
            }
            if (!StringsJVM.m8997y(metadata.getVersion())) {
                filterInfo.m1493j(metadata.getVersion());
            }
        }
        return filterInfo;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g9 */
    public List<String> mo16539g9() {
        List<FilteringExclusion> listM3075l = this.permissionsProvider.m3075l();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3075l, 10));
        Iterator<T> it = listM3075l.iterator();
        while (it.hasNext()) {
            arrayList.add(((FilteringExclusion) it.next()).getPackageName());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: gc */
    public final List<FilterWithMeta> m16702gc(boolean fullFunctionalityAvailable) {
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
            if (fullFunctionalityAvailable || !_Collections.m28197b0(FilteringManager.INSTANCE.m16599f(), filterWithMeta.getFilter().getGroup())) {
                if (!_Collections.m28197b0(m16701fc(), filterWithMeta.getFilter().getGroup()) && filterWithMeta.getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: h */
    public boolean mo16540h() {
        Boolean boolMo2724h = this.filteringSettingsStorage.mo2724h();
        return boolMo2724h != null ? boolMo2724h.booleanValue() : m16688Sb().m16734I();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: h0 */
    public synchronized void mo16541h0(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        m16669Fc(_Collections.m28175I0(mo16515a(), rule));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: h6 */
    public void mo16542h6(boolean z9) {
        this.filteringSettingsStorage.mo2736m4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: hc */
    public final String m16703hc() {
        return _Collections.m28223u0(_Collections.m28170D0(Strings2.m9002D0(mo16471D8(), new String[]{"\n"}, false, 0, 6, null), _Collections.m28202d1(Strings2.m9002D0(mo16591x3(), new String[]{"\n"}, false, 0, 6, null))), "\n", null, null, 0, null, o.f15652e, 30, null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: i0 */
    public boolean mo16543i0() {
        Boolean boolMo2726i0 = this.filteringSettingsStorage.mo2726i0();
        return boolMo2726i0 != null ? boolMo2726i0.booleanValue() : m16688Sb().m16729D();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: i5 */
    public void mo16544i5(boolean z9) {
        this.filteringSettingsStorage.mo2727i4(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: i8 */
    public void mo16545i8(Integer value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = Integer.valueOf(m16688Sb().m16794y());
        }
        filteringSettingsStorage.mo2690J3(value);
    }

    /* JADX INFO: renamed from: ic */
    public final String m16704ic() {
        return _Collections.m28223u0(_Collections.m28170D0(mo16515a(), _Collections.m28202d1(mo16525c())), "\n", null, null, 0, null, null, 62, null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j */
    public boolean mo16546j() {
        Boolean boolMo2760j = this.filtersStorage.mo2760j();
        return boolMo2760j != null ? boolMo2760j.booleanValue() : m16688Sb().m16780o();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j1 */
    public synchronized void mo16547j1(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        if (mo16515a().contains(rule)) {
            if (mo16525c().contains(rule)) {
                return;
            }
            m16677Jc(_Collections.m28175I0(mo16525c(), rule));
        }
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j2 */
    public void mo16548j2(boolean z9) {
        this.filtersStorage.mo2759h(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j3 */
    public boolean mo16549j3() {
        Boolean boolMo2728j3 = this.filteringSettingsStorage.mo2728j3();
        return boolMo2728j3 != null ? boolMo2728j3.booleanValue() : m16688Sb().m16791v();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j6 */
    public void mo16550j6(FilteringSettings filteringSettings) {
        Object next;
        boolean zBooleanValue;
        StealthModeLevel stealthModeLevelM1363a;
        Intrinsics3.m34267g(filteringSettings, "filteringSettings");
        Boolean browsingSecurityEnabled = filteringSettings.getBrowsingSecurityEnabled();
        if (browsingSecurityEnabled != null) {
            boolean zBooleanValue2 = browsingSecurityEnabled.booleanValue();
            if (mo16549j3() != zBooleanValue2) {
                mo16544i5(zBooleanValue2);
            }
            if (!zBooleanValue2) {
                mo16552ja(FilterGroup.Security);
            }
        }
        String allowListRules = filteringSettings.getAllowListRules();
        if (allowListRules != null) {
            mo16586v9(allowListRules);
            mo16502R1("");
        }
        OptionalHolder<StealthModeLevel> optionalHolderM1514j = filteringSettings.m1514j();
        if (optionalHolderM1514j != null && (stealthModeLevelM1363a = optionalHolderM1514j.m1363a()) != null && mo16487J5() != stealthModeLevelM1363a) {
            mo16561m6(stealthModeLevelM1363a);
        }
        Boolean stealthModeEnabled = filteringSettings.getStealthModeEnabled();
        if (stealthModeEnabled != null && mo16485I2() != (zBooleanValue = stealthModeEnabled.booleanValue())) {
            mo16585ub(zBooleanValue);
        }
        List<String> listM1515k = filteringSettings.m1515k();
        if (listM1515k != null) {
            List<String> arrayList = new ArrayList<>();
            List<String> listM28198b1 = _Collections.m28198b1(mo16525c());
            for (String str : _Collections.m28202d1(listM1515k)) {
                if (!mo16515a().contains(str) || Intrinsics3.m34262b(filteringSettings.getOverrideUserRules(), Boolean.TRUE)) {
                    arrayList.add(str);
                } else if (Intrinsics3.m34262b(filteringSettings.getOverrideUserRules(), Boolean.FALSE) || filteringSettings.getOverrideUserRules() == null) {
                    if (!mo16525c().isEmpty()) {
                        listM28198b1.remove(str);
                    }
                }
            }
            if (Intrinsics3.m34262b(filteringSettings.getOverrideUserRules(), Boolean.TRUE)) {
                mo16520b1(arrayList, Collections4.m28624m());
            } else {
                mo16520b1(_Collections.m28174H0(mo16515a(), arrayList), listM28198b1);
            }
        }
        List<String> listM1506b = filteringSettings.m1506b();
        if (listM1506b != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM1506b, 10)), 16));
            for (Object obj : listM1506b) {
                linkedHashMap.put(obj, Boolean.FALSE);
            }
            m16662Cb(linkedHashMap, EnumC11885e.Keep, k.f15646e);
        }
        Map<FilterWithMeta, Boolean> mapM1512h = filteringSettings.m1512h();
        if (mapM1512h != null) {
            if (Intrinsics3.m34262b(filteringSettings.getOverridePresetFilters(), Boolean.TRUE)) {
                List<FilterWithMeta> listM16676Jb = m16676Jb();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listM16676Jb) {
                    if (((FilterWithMeta) obj2).getFilter().getGroup() != FilterGroup.Custom) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                if (!arrayList3.isEmpty()) {
                    this.flmCrud.m2145d(arrayList3, false);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<FilterWithMeta, Boolean> entry : mapM1512h.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
            Iterator it2 = linkedHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList4.add(Integer.valueOf(((FilterWithMeta) ((Map.Entry) it2.next()).getKey()).m37226b()));
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry<FilterWithMeta, Boolean> entry2 : mapM1512h.entrySet()) {
                if (!entry2.getValue().booleanValue()) {
                    linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                }
            }
            ArrayList arrayList5 = new ArrayList(linkedHashMap3.size());
            Iterator it3 = linkedHashMap3.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList5.add(Integer.valueOf(((FilterWithMeta) ((Map.Entry) it3.next()).getKey()).m37226b()));
            }
            if (!arrayList4.isEmpty()) {
                this.flmCrud.m2145d(arrayList4, true);
            }
            if (!arrayList5.isEmpty()) {
                this.flmCrud.m2145d(arrayList5, false);
            }
        }
        List<FilterInfo> listM1508d = filteringSettings.m1508d();
        if (listM1508d != null) {
            List<FilterWithMeta> listMo16512X5 = mo16512X5(FilterGroup.Custom);
            if (Intrinsics3.m34262b(filteringSettings.getOverrideCustomFilters(), Boolean.TRUE)) {
                Iterator<T> it4 = listMo16512X5.iterator();
                while (it4.hasNext()) {
                    mo16572qb((FilterWithMeta) it4.next());
                }
                listMo16512X5 = mo16512X5(FilterGroup.Custom);
            }
            for (FilterInfo filterInfo : listM1508d) {
                Iterator<T> it5 = listMo16512X5.iterator();
                do {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!Intrinsics3.m34262b(((FilterWithMeta) next).getFilter().getSubscriptionUrl(), filterInfo.getUrl()));
                FilterWithMeta filterWithMeta = (FilterWithMeta) next;
                if (filterWithMeta != null) {
                    mo16513Y9(filterWithMeta, true);
                } else {
                    mo16574r5(filterInfo, false);
                }
            }
        }
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j7 */
    public void mo16551j7(boolean z9) {
        this.filteringSettingsStorage.mo2732k4(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: ja */
    public void mo16552ja(FilterGroup group) {
        Intrinsics3.m34267g(group, "group");
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == group) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        if (!arrayList2.isEmpty()) {
            this.flmCrud.m2145d(arrayList2, false);
        }
        m16663Cc();
    }

    /* JADX INFO: renamed from: jc */
    public final int m16705jc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16774l(stealthModeLevel, mo16510X0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: k0 */
    public String mo16553k0() {
        String strMo2730k0 = this.filteringSettingsStorage.mo2730k0();
        return strMo2730k0 == null ? m16688Sb().m16726A() : strMo2730k0;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: k1 */
    public boolean mo16554k1() {
        Boolean boolMo2731k1 = this.filteringSettingsStorage.mo2731k1();
        return boolMo2731k1 != null ? boolMo2731k1.booleanValue() : m16688Sb().m16753a0();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: k4 */
    public void mo16555k4(List<? extends FilterWithMeta> filterWithMeta, boolean enabled) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(filterWithMeta, 10));
        Iterator<T> it = filterWithMeta.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
        }
        if (!arrayList.isEmpty()) {
            this.flmCrud.m2145d(arrayList, enabled);
        }
        m16663Cc();
    }

    /* JADX INFO: renamed from: kc */
    public final boolean m16706kc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16759d0(stealthModeLevel, mo16540h());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: l6 */
    public void mo16556l6(boolean z9) {
        this.filteringSettingsStorage.mo2733l4(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: l9 */
    public void mo16557l9(boolean z9) {
        this.filteringSettingsStorage.mo2723g4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: lc */
    public final boolean m16707lc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16761e0(stealthModeLevel, mo16461A3());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: m */
    public synchronized boolean mo16558m() {
        if (mo16525c().isEmpty()) {
            return false;
        }
        m16677Jc(Collections4.m28624m());
        return true;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: m1 */
    public ClientHelloSplitStrategy mo16559m1() {
        DecodedValue<ClientHelloSplitStrategy, Integer> decodedValueMo2713Z3 = this.filteringSettingsStorage.mo2713Z3();
        if (decodedValueMo2713Z3 instanceof DecodedValue.Recognized) {
            return (ClientHelloSplitStrategy) ((DecodedValue.Recognized) decodedValueMo2713Z3).m27609b();
        }
        if (decodedValueMo2713Z3 instanceof DecodedValue.Unrecognized) {
            return m16688Sb().getUndecodableClientHelloSplitStrategy();
        }
        if (Intrinsics3.m34262b(decodedValueMo2713Z3, DecodedValue.a.f31203a)) {
            return m16688Sb().m16795z();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: m2 */
    public boolean mo16560m2() {
        Boolean boolMo2735m2 = this.filteringSettingsStorage.mo2735m2();
        return boolMo2735m2 != null ? boolMo2735m2.booleanValue() : m16688Sb().m16789t();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: m6 */
    public void mo16561m6(StealthModeLevel value) {
        Intrinsics3.m34267g(value, "value");
        m16670Gb(value);
    }

    /* JADX INFO: renamed from: mc */
    public final boolean m16708mc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16763f0(stealthModeLevel, mo16563o());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: n1 */
    public int mo16562n1() {
        Integer numMo2737n1 = this.filteringSettingsStorage.mo2737n1();
        return numMo2737n1 != null ? numMo2737n1.intValue() : m16688Sb().m16748W();
    }

    /* JADX INFO: renamed from: nc */
    public final boolean m16709nc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16765g0(stealthModeLevel, mo16507V2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: o */
    public boolean mo16563o() {
        Boolean boolMo2739o = this.filteringSettingsStorage.mo2739o();
        return boolMo2739o != null ? boolMo2739o.booleanValue() : m16688Sb().m16736K();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: o3 */
    public void mo16564o3(String url) {
        Intrinsics3.m34267g(url, "url");
        this.threading.getBackground().mo34931d(new s(url));
    }

    /* JADX INFO: renamed from: oc */
    public final boolean m16710oc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16767h0(stealthModeLevel, mo16590x0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: p0 */
    public boolean mo16565p0() {
        Boolean boolMo2741p0 = this.filteringSettingsStorage.mo2741p0();
        return boolMo2741p0 != null ? boolMo2741p0.booleanValue() : m16688Sb().m16776m();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: p1 */
    public int mo16566p1() {
        Integer numMo2742p1 = this.filteringSettingsStorage.mo2742p1();
        return numMo2742p1 != null ? numMo2742p1.intValue() : m16688Sb().m16794y();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: p5 */
    public Future<Unit> mo16567p5(List<Integer> uids, boolean blockAds) {
        Intrinsics3.m34267g(uids, "uids");
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new z(uids, blockAds));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: p7 */
    public Set<Integer> mo16568p7() {
        Set<Integer> setMo2748A3 = this.filtersStorage.mo2748A3();
        return setMo2748A3 == null ? m16688Sb().m16784q() : setMo2748A3;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: pb */
    public void mo16569pb() {
        this.filteringSettingsStorage.mo2718c4(null);
    }

    /* JADX INFO: renamed from: pc */
    public final boolean m16711pc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16769i0(stealthModeLevel, mo16504S0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: q5 */
    public synchronized void mo16570q5() {
        this.filtersStorage.mo2763z3(null);
        this.filtersStorage.mo2751R1(null);
        this.filtersStorage.mo2762y3(null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: qa */
    public void mo16571qa(Integer value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = Integer.valueOf(m16688Sb().m16740O());
        }
        filteringSettingsStorage.mo2699Q3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: qb */
    public FilterRemovalResult mo16572qb(FilterWithMeta filterWithMeta) {
        String rules;
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        List<FilterWithMeta> listM16676Jb = m16676Jb();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16676Jb) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == FilterGroup.Custom) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (((FilterWithMeta) it.next()).m37226b() == filterWithMeta.m37226b()) {
                break;
            }
            i10++;
        }
        FilterListRulesRaw filterListRulesRaw = (FilterListRulesRaw) _Collections.m28216n0(this.flmCrud.m2152k(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m37226b()))));
        if (filterListRulesRaw == null || (rules = filterListRulesRaw.getRules()) == null) {
            rules = "";
        }
        this.flmCrud.m2142a(CollectionsJVM.m28616e(Integer.valueOf(filterWithMeta.m37226b())));
        m16663Cc();
        return new FilterRemovalResult(i10, rules);
    }

    /* JADX INFO: renamed from: qc */
    public final int m16712qc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16771j0(stealthModeLevel, mo16496Q0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: r4 */
    public void mo16573r4(boolean z9) {
        this.filteringSettingsStorage.mo2705U3(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: r5 */
    public FilterWithMeta mo16574r5(FilterInfo filterInfo, boolean trusted) {
        FullFilterList fullFilterListM2155n;
        Intrinsics3.m34267g(filterInfo, "filterInfo");
        String strM1488e = filterInfo.m1488e();
        if (filterInfo.getContent().length() > 0) {
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            if (strM1488e == null) {
                strM1488e = "";
            }
            String str = strM1488e;
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            String content = filterInfo.getContent();
            String title = filterInfo.getTitle();
            String str2 = title.length() > 0 ? title : null;
            String description = filterInfo.getDescription();
            fullFilterListM2155n = flmFilterCrudDelegate.m2157p(str, jCurrentTimeMillis, true, trusted, content, str2, description.length() > 0 ? description : null);
        } else {
            fullFilterListM2155n = strM1488e != null ? this.flmCrud.m2155n(strM1488e, trusted, filterInfo.getTitle(), filterInfo.getDescription()) : null;
        }
        if (fullFilterListM2155n != null) {
            m16663Cc();
        } else {
            fullFilterListM2155n = null;
        }
        if (fullFilterListM2155n != null) {
            return FlmModelMapper.m2175l(fullFilterListM2155n);
        }
        return null;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: rb */
    public void mo16575rb() {
        this.filteringSettingsStorage.mo2692L3(null);
    }

    /* JADX INFO: renamed from: rc */
    public final boolean m16713rc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16773k0(stealthModeLevel, mo16483H2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: s5 */
    public void mo16576s5(boolean z9) {
        this.filteringSettingsStorage.mo2729j4(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: s9 */
    public Future<Unit> mo16577s9() {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new u());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: sa */
    public void mo16578sa(boolean z9) {
        this.filteringSettingsStorage.mo2700R3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: sc */
    public final String m16714sc(FilteringManager.e eVar) {
        if (eVar instanceof FilteringManager.e.a) {
            return "Safebrowsing DB update failed";
        }
        if (eVar instanceof FilteringManager.e.UpToDate) {
            return "Safebrowsing DB is up to date and should be updated next time " + ((FilteringManager.e.UpToDate) eVar).getMillis() + " milliseconds later";
        }
        if (!(eVar instanceof FilteringManager.e.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        return "Safebrowsing DB has been updated and should be updated next time " + ((FilteringManager.e.Success) eVar).getMillis() + " milliseconds later";
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: t0 */
    public Integer mo16579t0(int id) {
        RulesCountByFilter rulesCountByFilter = (RulesCountByFilter) _Collections.m28216n0(this.flmCrud.m2153l(CollectionsJVM.m28616e(Integer.valueOf(id))));
        if (rulesCountByFilter != null) {
            return Integer.valueOf(rulesCountByFilter.getRules_count());
        }
        return null;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: t2 */
    public String mo16580t2() {
        String strMo2743t2 = this.filteringSettingsStorage.mo2743t2();
        return strMo2743t2 == null ? m16688Sb().m16733H() : strMo2743t2;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: t3 */
    public String mo16581t3() {
        String strMo2744t3 = this.filteringSettingsStorage.mo2744t3();
        return strMo2744t3 == null ? m16688Sb().m16727B() : strMo2744t3;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: t6 */
    public Future<Unit> mo16582t6(int uid, boolean blockAds) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new y(uid, blockAds));
    }

    /* JADX INFO: renamed from: tc */
    public final boolean m16715tc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16775l0(stealthModeLevel, mo16536g1());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: u */
    public boolean mo16583u() {
        Boolean boolMo2745u = this.filteringSettingsStorage.mo2745u();
        return boolMo2745u != null ? boolMo2745u.booleanValue() : m16688Sb().m16786r();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: u9 */
    public void mo16584u9() {
        this.filteringSettingsStorage.mo2704T3(null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: ub */
    public void mo16585ub(boolean z9) {
        this.filteringSettingsStorage.mo2707V3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: uc */
    public final boolean m16716uc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16777m0(stealthModeLevel, mo16464B2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: v9 */
    public void mo16586v9(String value) {
        Intrinsics3.m34267g(value, "value");
        this.filtersStorage.mo2763z3(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: va */
    public Set<FilterWithMeta> mo16587va(boolean fullFunctionalityAvailable) {
        return _Collections.m28202d1(m16702gc(fullFunctionalityAvailable));
    }

    /* JADX INFO: renamed from: vc */
    public final boolean m16717vc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16779n0(stealthModeLevel, mo16492O0());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: w7 */
    public Future<Unit> mo16588w7(List<Integer> uids, boolean filterTraffic) {
        Intrinsics3.m34267g(uids, "uids");
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new B(uids, filterTraffic));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: w9 */
    public void mo16589w9(boolean z9) {
        this.filteringSettingsStorage.mo2719d4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: wc */
    public final boolean m16718wc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16781o0(stealthModeLevel, mo16467C());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: x0 */
    public boolean mo16590x0() {
        Boolean boolMo2746x0 = this.filteringSettingsStorage.mo2746x0();
        return boolMo2746x0 != null ? boolMo2746x0.booleanValue() : m16688Sb().m16738M();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: x3 */
    public String mo16591x3() {
        String strMo2761x3 = this.filtersStorage.mo2761x3();
        return strMo2761x3 == null ? m16688Sb().m16730E() : strMo2761x3;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: x5 */
    public void mo16592x5(String value) {
        FilteringSettingsStorage filteringSettingsStorage = this.filteringSettingsStorage;
        if (value == null) {
            value = m16688Sb().m16733H();
        }
        filteringSettingsStorage.mo2720e4(value);
    }

    /* JADX INFO: renamed from: xc */
    public final boolean m16719xc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16783p0(stealthModeLevel, mo16482H1());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: y1 */
    public boolean mo16593y1() {
        Boolean boolMo2747y1 = this.filteringSettingsStorage.mo2747y1();
        return boolMo2747y1 != null ? boolMo2747y1.booleanValue() : m16688Sb().m16788s();
    }

    /* JADX INFO: renamed from: yc */
    public final int m16720yc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16785q0(stealthModeLevel, mo16562n1());
    }

    @Override // p124M3.UpdatableModule
    /* JADX INFO: renamed from: z */
    public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
        return Collections4.m28627p(p.f15653e, new q());
    }

    /* JADX INFO: renamed from: zc */
    public final int m16721zc(StealthModeLevel stealthModeLevel) {
        return m16688Sb().m16787r0(stealthModeLevel, mo16481H());
    }
}
