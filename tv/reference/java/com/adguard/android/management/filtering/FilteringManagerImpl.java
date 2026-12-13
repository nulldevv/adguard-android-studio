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
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.StoredFilterMetadata;
import com.adguard.flm.protobuf.UpdateResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p018C.FlmFilterCrudDelegate;
import p018C.FlmModelMapper;
import p018C.FlmUpdateDelegate;
import p027D.FilteringPermissionsBundle;
import p027D.PermissionsProvider;
import p070H6._Ranges;
import p138P2.BaseUpdatableModule;
import p138P2.UpdateState;
import p153R.FilteringSettingsImpExData;
import p174T2.HttpClient;
import p197V7.Strings2;
import p282d2.CoreLibsHttpRequestHelper;
import p319h.AppsProvider;
import p321h1.Filter2;
import p321h1.FilterMeta;
import p321h1.FilterWithMeta;
import p323h3.DecodedValue;
import p323h3.StorageChanged;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p386n6.MutableCollections;
import p386n6._Collections;
import p391o1.PersistentFilteringPermissionsBundle;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Future;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p416q6.Comparisons3;
import p441t1.FilteringSettingsStorage;
import p441t1.FiltersStorage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.android.management.filtering.b, reason: use source file name */
/* JADX INFO: compiled from: FilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\bC\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 p2\u00020\u00012\u00020\u0002:\ti\u009e\u0001\u0092\u0002¤\u0002¥\u0002B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010AJ\u001d\u0010E\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ)\u0010I\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020?0H2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\bI\u0010JJ%\u0010P\u001a\u00020O*\u0004\u0018\u00010K2\u000e\u0010N\u001a\n\u0018\u00010Lj\u0004\u0018\u0001`MH\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010T\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020!2\u0006\u0010S\u001a\u00020CH\u0016¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u000e\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020W0HH\u0016¢\u0006\u0004\bX\u0010YJ%\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001d0\\2\u0006\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020CH\u0016¢\u0006\u0004\b]\u0010^J\u0019\u0010`\u001a\u0004\u0018\u00010!2\u0006\u0010_\u001a\u00020VH\u0016¢\u0006\u0004\b`\u0010aJ\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010c\u001a\u00020bH\u0016¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\b\u0012\u0004\u0012\u00020V0 H\u0016¢\u0006\u0004\bf\u0010>J\u000f\u0010g\u001a\u00020CH\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bk\u0010jJ\u000f\u0010m\u001a\u00020lH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020?H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020?H\u0016¢\u0006\u0004\br\u0010qJ\u0017\u0010s\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020?H\u0016¢\u0006\u0004\bs\u0010qJ\u0017\u0010t\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020?H\u0016¢\u0006\u0004\bt\u0010qJ'\u0010x\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020C0v0u0 H\u0016¢\u0006\u0004\bx\u0010>R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R!\u0010\u0094\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R5\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020?0 2\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020?0 8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009a\u0001\u0010>\"\u0006\b\u009b\u0001\u0010\u009c\u0001R5\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020?0 2\r\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020?0 8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009e\u0001\u0010>\"\u0006\b\u009f\u0001\u0010\u009c\u0001R)\u0010¥\u0001\u001a\u0014\u0012\u0004\u0012\u00020b0¡\u0001j\t\u0012\u0004\u0012\u00020b`¢\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010¨\u0001\u001a\u00020?*\u00020O8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R)\u0010¬\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b©\u0001\u0010h\"\u0006\bª\u0001\u0010«\u0001R)\u0010¯\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u00ad\u0001\u0010h\"\u0006\b®\u0001\u0010«\u0001R)\u0010²\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b°\u0001\u0010h\"\u0006\b±\u0001\u0010«\u0001R,\u0010¸\u0001\u001a\u00030³\u00012\b\u0010\u0099\u0001\u001a\u00030³\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R)\u0010»\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¹\u0001\u0010h\"\u0006\bº\u0001\u0010«\u0001R)\u0010¾\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¼\u0001\u0010h\"\u0006\b½\u0001\u0010«\u0001R)\u0010Á\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¿\u0001\u0010h\"\u0006\bÀ\u0001\u0010«\u0001R\u0017\u0010Ä\u0001\u001a\u00020V8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010Ç\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÅ\u0001\u0010h\"\u0006\bÆ\u0001\u0010«\u0001R\u0017\u0010É\u0001\u001a\u00020V8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010Ã\u0001R)\u0010Ì\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÊ\u0001\u0010h\"\u0006\bË\u0001\u0010«\u0001R\u0016\u0010Î\u0001\u001a\u00020?8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010AR)\u0010Ñ\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÏ\u0001\u0010h\"\u0006\bÐ\u0001\u0010«\u0001R(\u0010Ô\u0001\u001a\u00020?2\u0007\u0010\u0099\u0001\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bÒ\u0001\u0010A\"\u0005\bÓ\u0001\u0010qR)\u0010×\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÕ\u0001\u0010h\"\u0006\bÖ\u0001\u0010«\u0001R(\u0010Ú\u0001\u001a\u00020?2\u0007\u0010\u0099\u0001\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\bØ\u0001\u0010A\"\u0005\bÙ\u0001\u0010qR)\u0010Ý\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÛ\u0001\u0010h\"\u0006\bÜ\u0001\u0010«\u0001R)\u0010à\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÞ\u0001\u0010h\"\u0006\bß\u0001\u0010«\u0001R)\u0010ã\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bá\u0001\u0010h\"\u0006\bâ\u0001\u0010«\u0001R)\u0010æ\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bä\u0001\u0010h\"\u0006\bå\u0001\u0010«\u0001R)\u0010é\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bç\u0001\u0010h\"\u0006\bè\u0001\u0010«\u0001R)\u0010ì\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bê\u0001\u0010h\"\u0006\bë\u0001\u0010«\u0001R)\u0010ï\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bí\u0001\u0010h\"\u0006\bî\u0001\u0010«\u0001R)\u0010ò\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bð\u0001\u0010h\"\u0006\bñ\u0001\u0010«\u0001R*\u0010ö\u0001\u001a\u00020V2\u0007\u0010\u0099\u0001\u001a\u00020V8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bó\u0001\u0010Ã\u0001\"\u0006\bô\u0001\u0010õ\u0001R,\u0010ü\u0001\u001a\u00030÷\u00012\b\u0010\u0099\u0001\u001a\u00030÷\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R)\u0010ÿ\u0001\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\bý\u0001\u0010h\"\u0006\bþ\u0001\u0010«\u0001R*\u0010\u0082\u0002\u001a\u00020V2\u0007\u0010\u0099\u0001\u001a\u00020V8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0002\u0010Ã\u0001\"\u0006\b\u0081\u0002\u0010õ\u0001R*\u0010\u0085\u0002\u001a\u00020V2\u0007\u0010\u0099\u0001\u001a\u00020V8V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0002\u0010Ã\u0001\"\u0006\b\u0084\u0002\u0010õ\u0001R)\u0010\u0088\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0086\u0002\u0010h\"\u0006\b\u0087\u0002\u0010«\u0001R)\u0010\u008b\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0089\u0002\u0010h\"\u0006\b\u008a\u0002\u0010«\u0001R)\u0010\u008e\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008c\u0002\u0010h\"\u0006\b\u008d\u0002\u0010«\u0001R)\u0010\u0091\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u008f\u0002\u0010h\"\u0006\b\u0090\u0002\u0010«\u0001R)\u0010\u0094\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u0092\u0002\u0010h\"\u0006\b\u0093\u0002\u0010«\u0001R(\u0010\u0096\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0004\by\u0010h\"\u0006\b\u0095\u0002\u0010«\u0001R(\u0010\u0099\u0002\u001a\u00020?2\u0007\u0010\u0099\u0001\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0097\u0002\u0010A\"\u0005\b\u0098\u0002\u0010qR(\u0010\u009c\u0002\u001a\u00020?2\u0007\u0010\u0099\u0001\u001a\u00020?8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009a\u0002\u0010A\"\u0005\b\u009b\u0002\u0010qR)\u0010\u009f\u0002\u001a\u00020C2\u0007\u0010\u0099\u0001\u001a\u00020C8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009d\u0002\u0010h\"\u0006\b\u009e\u0002\u0010«\u0001R\u0018\u0010£\u0002\u001a\u00030 \u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0002\u0010¢\u0002¨\u0006¦\u0002"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b;", "LP2/a;", "Lcom/adguard/android/management/filtering/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt1/r;", "filteringSettingsStorage", "Lt1/t;", "filtersStorage", "LD/b;", "permissionsProvider", "Lh/d;", "appsProvider", "LB4/f;", "localization", "Lp2/e;", "bus", "LC/d;", "flmCrud", "LC/f;", "flmUpdate", "LT2/a;", "httpClient", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt1/r;Lt1/t;LD/b;Lh/d;LB4/f;Lp2/e;LC/d;LC/f;LT2/a;Lp2/M;)V", "Lcom/adguard/android/management/filtering/a$c;", "params", "Lm6/E;", "e3", "(Lcom/adguard/android/management/filtering/a$c;)V", "", "Lh1/d;", "filtersWithMeta", "i3", "(Ljava/util/List;)Ljava/util/List;", "Lh/d$e;", NotificationCompat.CATEGORY_EVENT, "d3", "(Lh/d$e;)V", "Lcom/adguard/android/management/filtering/a$c$e;", "o2", "()Lcom/adguard/android/management/filtering/a$c$e;", "Lcom/adguard/android/management/filtering/a$c$a;", "j2", "()Lcom/adguard/android/management/filtering/a$c$a;", "Lcom/adguard/android/management/filtering/a$c$c;", "l2", "()Lcom/adguard/android/management/filtering/a$c$c;", "Lcom/adguard/android/management/filtering/a$c$b;", "k2", "()Lcom/adguard/android/management/filtering/a$c$b;", "Lcom/adguard/android/management/filtering/a$c$d;", "m2", "()Lcom/adguard/android/management/filtering/a$c$d;", "Lcom/adguard/android/management/filtering/a$c$g;", "p2", "()Lcom/adguard/android/management/filtering/a$c$g;", "c3", "()V", "i2", "()Ljava/util/List;", "", "H2", "()Ljava/lang/String;", "G2", "", "fullFunctionalityAvailable", "F2", "(Z)Ljava/util/List;", "eligibleFilters", "", "s2", "(Ljava/util/List;)Ljava/util/Map;", "Lcom/adguard/corelibs/CoreLibs$UpdateResult;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lcom/adguard/android/management/filtering/a$e;", "j3", "(Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e;", "filterWithMeta", "enabled", "j1", "(Lh1/d;Z)V", "", "LD/a;", "h1", "()Ljava/util/Map;", "uid", "filterTraffic", "Lp2/r;", "L0", "(IZ)Lp2/r;", "id", "u0", "(I)Lh1/d;", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "J2", "(Lcom/adguard/android/model/filter/FilterGroup;)Ljava/util/List;", "U0", "p1", "()Z", "b", "(Z)Lcom/adguard/android/management/filtering/a$c;", "y1", "LR/c;", "n2", "()LR/c;", "rule", "t", "(Ljava/lang/String;)V", "j0", "D", "H", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "O0", "g", "Landroid/content/Context;", "h", "Lt1/r;", IntegerTokenConverter.CONVERTER_KEY, "Lt1/t;", "j", "LD/b;", "k", "Lh/d;", "l", "LB4/f;", "m", "Lp2/e;", "n", "LC/d;", "o", "LC/f;", "p", "LT2/a;", "q", "Lp2/M;", "Lcom/adguard/android/management/filtering/b$c;", "r", "Lm6/g;", "r2", "()Lcom/adguard/android/management/filtering/b$c;", "assistant", "Lp2/K;", "s", "Lp2/K;", "singleThreadForPermissions", "value", "a", "f3", "(Ljava/util/List;)V", "allUserRules", "c", "h3", "disabledUserRules", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "E2", "()Ljava/util/HashSet;", "disabledFilterGroups", "U2", "(Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String;", "logMessage", "u", "N0", "(Z)V", "adBlockingEnabled", "q2", "setAnnoyancesBlockingEnabled", "annoyancesBlockingEnabled", "m0", "F0", "browsingSecurityEnabled", "", "g0", "()J", "g3", "(J)V", "browsingSecurityRecommendedUpdateTime", "T2", "setLanguageSpecificAdBlockingEnabled", "languageSpecificAdBlockingEnabled", "b0", "Q1", "stealthModeEnabled", "X2", "setSelfDestructingFirstPartyCookie", "selfDestructingFirstPartyCookie", "K2", "()I", "firstPartyCookieValue", "Y2", "setSelfDestructingThirdPartyCookie", "selfDestructingThirdPartyCookie", "b3", "thirdPartyCookieValue", "O2", "setHideUserAgent", "hideUserAgent", "B2", "customUserAgent", "L2", "setHideIpAddress", "hideIpAddress", "z2", "setCustomIpAddress", "customIpAddress", "M2", "setHideRefererFromThirdParties", "hideRefererFromThirdParties", "A2", "setCustomReferer", "customReferer", "t2", "setBlockLocation", "blockLocation", "u2", "setBlockPushApi", "blockPushApi", "v2", "setBlockWebRtc", "blockWebRtc", "D2", "setDisableThirdPartyRequestsAuthorization", "disableThirdPartyRequestsAuthorization", "C2", "setDisableCacheForThirdPartyRequests", "disableCacheForThirdPartyRequests", "W2", "setRemoveXClientDataHeader", "removeXClientDataHeader", "V2", "setProtectFromDpi", "protectFromDpi", "w2", "setClientHelloSplitFragmentEnabled", "clientHelloSplitFragmentEnabled", "x2", "setClientHelloSplitFragmentSize", "(I)V", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "y2", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "setClientHelloSplitStrategy", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)V", "clientHelloSplitStrategy", "Q2", "setHttpSplitFragmentEnabled", "httpSplitFragmentEnabled", "R2", "setHttpSplitFragmentSize", "httpSplitFragmentSize", "a3", "setSplitDelayMs", "splitDelayMs", "P2", "setHttpSpaceJuggling", "httpSpaceJuggling", "S2", "setIncreaseFirstPacketSize", "increaseFirstPacketSize", "Z2", "setSendDoNotTrackSignals", "sendDoNotTrackSignals", "N2", "setHideSearchQuery", "hideSearchQuery", DateTokenConverter.CONVERTER_KEY, "U", "userFiltersEnabled", "K0", "allowListEnabled", "v1", "C1", "allowListRules", "r0", "N", "disabledAllowListRules", "E", "w1", "writeHar", "Lcom/adguard/android/storage/FilteringQuality;", "I2", "()Lcom/adguard/android/storage/FilteringQuality;", "filteringQuality", "e", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringManagerImpl extends BaseUpdatableModule implements FilteringManager {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: u */
    public static final Logger2 f9285u = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FilteringManager.class));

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

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$a */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public a(Object obj) {
            super(1, obj, FilteringManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m10617t(eVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10617t(AppsProvider.e p9) {
            Intrinsics.m19859f(p9, "p0");
            ((FilteringManagerImpl) this.receiver).m10592d3(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$b */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$b;", "Lcom/adguard/android/management/filtering/b$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends e {

        /* JADX INFO: renamed from: c */
        public static final b f9299c = new b();

        public b() {
            super(-2);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$c */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\bC\n\u0002\u0010 \n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000fJ\u001d\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u000fJ\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u000fJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000fJ\u001d\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u000fJ\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b \u0010\u000fJ\u001d\u0010!\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b!\u0010\u000fJ\u001d\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000fJ\u001d\u0010#\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b#\u0010\u000fJ\u001d\u0010$\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b$\u0010\u000fJ\u001d\u0010%\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010\u000fJ\u001d\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b&\u0010\u000fJ\u001d\u0010'\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0012J\u001d\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000fJ\u001d\u0010)\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b)\u0010\u0012J\u001d\u0010*\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b*\u0010\u0012J\u001d\u0010+\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000fJ\u001d\u0010,\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b,\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u001c\u00103\u001a\n 1*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00102R\u0014\u00105\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00104R\u0017\u0010:\u001a\u0002068\u0006¢\u0006\f\n\u0004\b\u001a\u00107\u001a\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b>\u0010<R\u0011\u0010A\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b@\u0010<R\u0011\u0010E\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0011\u0010G\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bF\u0010<R\u0011\u0010I\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bH\u0010<R\u0011\u0010K\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bJ\u0010<R\u0011\u0010N\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010P\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bO\u0010<R\u0011\u0010R\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bQ\u0010MR\u0011\u0010T\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bS\u0010<R\u0011\u0010W\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010Y\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bX\u0010<R\u0011\u0010[\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bZ\u0010VR\u0011\u0010]\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\\\u0010<R\u0011\u0010_\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b^\u0010VR\u0011\u0010a\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b`\u0010<R\u0011\u0010c\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bb\u0010<R\u0011\u0010e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bd\u0010<R\u0011\u0010g\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bf\u0010<R\u0011\u0010i\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bh\u0010<R\u0011\u0010k\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bj\u0010<R\u0011\u0010m\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bl\u0010<R\u0011\u0010o\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bn\u0010<R\u0011\u0010q\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bp\u0010MR\u0011\u0010s\u001a\u0002068F¢\u0006\u0006\u001a\u0004\br\u00109R\u0011\u0010u\u001a\u0002068F¢\u0006\u0006\u001a\u0004\bt\u00109R\u0011\u0010w\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bv\u0010<R\u0011\u0010y\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bx\u0010MR\u0011\u0010{\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\bz\u0010MR\u0011\u0010}\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b|\u0010<R\u0011\u0010\u007f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b~\u0010<R\u0013\u0010\u0081\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010<R\u0013\u0010\u0083\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010<R\u0013\u0010\u0085\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010<R\u001b\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018F¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00160\u0086\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0013\u0010\u008d\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010<R\u0013\u0010\u008f\u0001\u001a\u00020\u00168F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010VR\u0013\u0010\u0091\u0001\u001a\u00020\u00168F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010VR\u0013\u0010\u0093\u0001\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010<¨\u0006\u0094\u0001"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$c;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LB4/f;", "localization", "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;LB4/f;Lp2/e;)V", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "stealthModeLevel", "", "customValue", "l0", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Z)Z", "", "k", "(Lcom/adguard/android/management/filtering/StealthModeLevel;I)I", "p0", "m0", "e0", "", "h", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Ljava/lang/String;)Ljava/lang/String;", "b0", "f", "c0", "g", "a", "b", "c", "j", IntegerTokenConverter.CONVERTER_KEY, "k0", "j0", "n0", "d0", DateTokenConverter.CONVERTER_KEY, "e", "g0", "h0", "o0", "f0", "i0", "Landroid/content/Context;", "LB4/f;", "Lp2/e;", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultSettings", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "defaultStealthModeLevel", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "a0", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "undecodableClientHelloSplitStrategy", "l", "()Z", "defaultAdBlockingEnabled", "p", "defaultAnnoyancesBlockingEnabled", "t", "defaultBrowsingSecurityEnabled", "", "u", "()J", "defaultBrowsingSecurityRecommendedUpdateTime", "O", "defaultLanguageSpecificAdBlockingEnabled", "V", "defaultStealthModeEnabled", "R", "defaultSelfDestructingFirstPartyCookie", "E", "()I", "defaultFirstPartyCookiesTtlMin", "S", "defaultSelfDestructingThirdPartyCookie", "W", "defaultThirdPartyCookiesTtlMin", "J", "defaultHideUserAgent", "z", "()Ljava/lang/String;", "defaultCustomUserAgent", "G", "defaultHideIpAddress", "F", "defaultHiddenIp", "H", "defaultHideRefererFromThirdParties", "y", "defaultCustomReferer", "q", "defaultBlockLocation", "r", "defaultBlockPushApi", "s", "defaultBlockWebRtc", "B", "defaultDisableThirdPartyRequestsAuthorization", "A", "defaultDisableCacheForThirdPartyRequests", "Q", "defaultRemoveXClientDataHeader", "P", "defaultProtectFromDpi", "v", "defaultClientHelloSplitFragmentEnabled", "w", "defaultClientHelloSplitFragmentSize", "x", "defaultClientHelloSplitStrategy", "Z", "disabledClientHelloSplitStrategy", "L", "defaultHttpSplitFragmentEnabled", "M", "defaultHttpSplitFragmentSize", "U", "defaultSplitDelayMs", "K", "defaultHttpSpaceJuggling", "N", "defaultIncreaseFirstPacketSize", "T", "defaultSendDoNotTrackSignals", "I", "defaultHideSearchQuery", "X", "defaultUserFiltersEnabled", "", "m", "()Ljava/util/List;", "defaultAllUserRules", "D", "defaultDisabledUserRules", "n", "defaultAllowListEnabled", "o", "defaultAllowListRules", "C", "defaultDisabledAllowListRules", "Y", "defaultWriteHar", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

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
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9306a;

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
                f9306a = iArr;
            }
        }

        public c(Context context, Localization localization, Bus bus) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(localization, "localization");
            Intrinsics.m19859f(bus, "bus");
            this.context = context;
            this.localization = localization;
            this.bus = bus;
            this.defaultSettings = ProxyUtils.getDefaultFilteringSettings();
            this.defaultStealthModeLevel = StealthModeLevel.Standard;
            this.undecodableClientHelloSplitStrategy = ClientHelloSplitStrategy.TcpFixed;
        }

        /* JADX INFO: renamed from: A */
        public final boolean m10618A() {
            return m10660i(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: B */
        public final boolean m10619B() {
            return m10662j(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: C */
        public final String m10620C() {
            return "";
        }

        /* JADX INFO: renamed from: D */
        public final List<String> m10621D() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: E */
        public final int m10622E() {
            return m10664k(this.defaultStealthModeLevel, this.defaultSettings.getFirstPartyCookiesTtlMin());
        }

        /* JADX INFO: renamed from: F */
        public final String m10623F() {
            StealthModeLevel stealthModeLevel = this.defaultStealthModeLevel;
            String hiddenIp = this.defaultSettings.getHiddenIp();
            Intrinsics.m19858e(hiddenIp, "getHiddenIp(...)");
            return m10654f(stealthModeLevel, hiddenIp);
        }

        /* JADX INFO: renamed from: G */
        public final boolean m10624G() {
            return m10647b0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: H */
        public final boolean m10625H() {
            return m10649c0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: I */
        public final boolean m10626I() {
            return m10651d0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: J */
        public final boolean m10627J() {
            return m10653e0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: K */
        public final boolean m10628K() {
            return m10655f0(this.defaultStealthModeLevel, this.defaultSettings.isHttpSpaceJugglingEnabled());
        }

        /* JADX INFO: renamed from: L */
        public final boolean m10629L() {
            return m10657g0(this.defaultStealthModeLevel, true);
        }

        /* JADX INFO: renamed from: M */
        public final int m10630M() {
            return m10659h0(this.defaultStealthModeLevel, this.defaultSettings.getDefaultHttpSplitFragmentSize());
        }

        /* JADX INFO: renamed from: N */
        public final boolean m10631N() {
            return m10661i0(this.defaultStealthModeLevel, this.defaultSettings.isIncreaseFirstPacketSizeEnabled());
        }

        /* JADX INFO: renamed from: O */
        public final boolean m10632O() {
            return true;
        }

        /* JADX INFO: renamed from: P */
        public final boolean m10633P() {
            return m10663j0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: Q */
        public final boolean m10634Q() {
            return m10665k0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: R */
        public final boolean m10635R() {
            return m10667l0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: S */
        public final boolean m10636S() {
            return m10669m0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: T */
        public final boolean m10637T() {
            return m10671n0(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: U */
        public final int m10638U() {
            return m10673o0(this.defaultStealthModeLevel, this.defaultSettings.getDefaultSplitDelayMs());
        }

        /* JADX INFO: renamed from: V */
        public final boolean m10639V() {
            return false;
        }

        /* JADX INFO: renamed from: W */
        public final int m10640W() {
            return m10675p0(this.defaultStealthModeLevel, this.defaultSettings.getThirdPartyCookiesTtlMin());
        }

        /* JADX INFO: renamed from: X */
        public final boolean m10641X() {
            return true;
        }

        /* JADX INFO: renamed from: Y */
        public final boolean m10642Y() {
            return false;
        }

        /* JADX INFO: renamed from: Z */
        public final ClientHelloSplitStrategy m10643Z() {
            return ClientHelloSplitStrategy.TcpFixed;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m10644a(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2) {
                return false;
            }
            if (i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: a0, reason: from getter */
        public final ClientHelloSplitStrategy getUndecodableClientHelloSplitStrategy() {
            return this.undecodableClientHelloSplitStrategy;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10646b(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2) {
                return false;
            }
            if (i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: b0 */
        public final boolean m10647b0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m10648c(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2) {
                return false;
            }
            if (i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c0 */
        public final boolean m10649c0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2) {
                return false;
            }
            if (i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: d */
        public final boolean m10650d(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: d0 */
        public final boolean m10651d0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1) {
                return false;
            }
            if (i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: e */
        public final int m10652e(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return 1;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: e0 */
        public final boolean m10653e0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2) {
                return false;
            }
            if (i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: f */
        public final String m10654f(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            Intrinsics.m19859f(customValue, "customValue");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                String hiddenIp = this.defaultSettings.getHiddenIp();
                Intrinsics.m19858e(hiddenIp, "getHiddenIp(...)");
                return hiddenIp;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: f0 */
        public final boolean m10655f0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: g */
        public final String m10656g(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            Intrinsics.m19859f(customValue, "customValue");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return "";
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: g0 */
        public final boolean m10657g0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: h */
        public final String m10658h(StealthModeLevel stealthModeLevel, String customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            Intrinsics.m19859f(customValue, "customValue");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return "";
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: h0 */
        public final int m10659h0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return 1;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: i */
        public final boolean m10660i(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: i0 */
        public final boolean m10661i0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: j */
        public final boolean m10662j(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: j0 */
        public final boolean m10663j0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: k */
        public final int m10664k(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return this.defaultSettings.getFirstPartyCookiesTtlMin();
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: k0 */
        public final boolean m10665k0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: l */
        public final boolean m10666l() {
            return true;
        }

        /* JADX INFO: renamed from: l0 */
        public final boolean m10667l0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return false;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: m */
        public final List<String> m10668m() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: m0 */
        public final boolean m10669m0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1) {
                return false;
            }
            if (i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: n */
        public final boolean m10670n() {
            return true;
        }

        /* JADX INFO: renamed from: n0 */
        public final boolean m10671n0(StealthModeLevel stealthModeLevel, boolean customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return true;
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: o */
        public final String m10672o() {
            return "";
        }

        /* JADX INFO: renamed from: o0 */
        public final int m10673o0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return this.defaultSettings.getDefaultSplitDelayMs();
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: p */
        public final boolean m10674p() {
            return false;
        }

        /* JADX INFO: renamed from: p0 */
        public final int m10675p0(StealthModeLevel stealthModeLevel, int customValue) {
            Intrinsics.m19859f(stealthModeLevel, "stealthModeLevel");
            int i9 = a.f9306a[stealthModeLevel.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                return this.defaultSettings.getThirdPartyCookiesTtlMin();
            }
            if (i9 == 4) {
                return customValue;
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: q */
        public final boolean m10676q() {
            return m10644a(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: r */
        public final boolean m10677r() {
            return m10646b(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: s */
        public final boolean m10678s() {
            return m10648c(this.defaultStealthModeLevel, false);
        }

        /* JADX INFO: renamed from: t */
        public final boolean m10679t() {
            return true;
        }

        /* JADX INFO: renamed from: u */
        public final long m10680u() {
            return 0L;
        }

        /* JADX INFO: renamed from: v */
        public final boolean m10681v() {
            return m10650d(this.defaultStealthModeLevel, true);
        }

        /* JADX INFO: renamed from: w */
        public final int m10682w() {
            return m10652e(this.defaultStealthModeLevel, this.defaultSettings.getDefaultChSplitFragmentSize());
        }

        /* JADX INFO: renamed from: x */
        public final ClientHelloSplitStrategy m10683x() {
            ClientHelloSplitStrategy.Companion companion = ClientHelloSplitStrategy.INSTANCE;
            SplitStrategy defaultChSplitStrategy = this.defaultSettings.getDefaultChSplitStrategy();
            Intrinsics.m19858e(defaultChSplitStrategy, "getDefaultChSplitStrategy(...)");
            return companion.toClientHelloSplitStrategy(defaultChSplitStrategy);
        }

        /* JADX INFO: renamed from: y */
        public final String m10684y() {
            return m10656g(this.defaultStealthModeLevel, "");
        }

        /* JADX INFO: renamed from: z */
        public final String m10685z() {
            return m10658h(this.defaultStealthModeLevel, "");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$d;", "", "<init>", "()V", "LF2/n;", "LOG", "LF2/n;", "a", "()LF2/n;", "", "DEFAULT_SAFEBROWSING_UPDATE_INTERVAL_MS", "J", "", "FLM_USER_RULES_FILTER_ID", "I", "SHOW_USEFUL_ADS_FILTER_ID", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Logger2 m10686a() {
            return FilteringManagerImpl.f9285u;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$e */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$e;", "Lh1/d;", "", "id", "<init>", "(I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static class e extends FilterWithMeta {
        public e(int i9) {
            super(new Filter2(i9, 0, "", null, "", null, null, "", Collections5.m22325m(), null), new FilterMeta(i9, true, true));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$f */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$f;", "Lcom/adguard/android/management/filtering/b$e;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends e {

        /* JADX INFO: renamed from: c */
        public static final f f9307c = new f();

        public f() {
            super(-1);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$g */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lcom/adguard/android/management/filtering/b$c;", "a", "()Lcom/adguard/android/management/filtering/b$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<c> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c(FilteringManagerImpl.this.context, FilteringManagerImpl.this.localization, FilteringManagerImpl.this.bus);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$h */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<Integer> f9309e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringManagerImpl f9310i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9311j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<Integer> list, FilteringManagerImpl filteringManagerImpl, boolean z9) {
            super(0);
            this.f9309e = list;
            this.f9310i = filteringManagerImpl;
            this.f9311j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<ActiveRulesInfoRaw> listM459c;
            Logger2 logger2M10686a = FilteringManagerImpl.INSTANCE.m10686a();
            List<Integer> list = this.f9309e;
            FilteringManagerImpl filteringManagerImpl = this.f9310i;
            boolean z9 = this.f9311j;
            try {
                FilteringManagerImpl.INSTANCE.m10686a().debug("Updating missing filters with ids " + list);
                UpdateResult updateResultM475h = FlmUpdateDelegate.m475h(filteringManagerImpl.flmUpdate, list, true, 0, false, 12, null);
                if (updateResultM475h != null) {
                    boolean z10 = true;
                    if (!updateResultM475h.getUpdated_list().isEmpty()) {
                        List<FullFilterList> updated_list = updateResultM475h.getUpdated_list();
                        ArrayList arrayList = new ArrayList(Iterables2.m22336x(updated_list, 10));
                        Iterator<T> it = updated_list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((FullFilterList) it.next()).getId()));
                        }
                        FilteringManagerImpl.INSTANCE.m10686a().debug("The following filters were updated: " + arrayList);
                        if (z9 && (listM459c = filteringManagerImpl.flmCrud.m459c(arrayList)) != null) {
                            if (!listM459c.isEmpty()) {
                                Iterator<T> it2 = listM459c.iterator();
                                do {
                                    if (it2.hasNext()) {
                                    }
                                } while (((ActiveRulesInfoRaw) it2.next()).getRules().length() <= 0);
                            }
                            z10 = false;
                            break;
                        }
                        FilteringManagerImpl.INSTANCE.m10686a().debug("Notify about the updated filters " + arrayList + ": " + z10 + ", initial read succeeded: " + z9);
                        if (z10) {
                            filteringManagerImpl.m10591c3();
                            return;
                        }
                        return;
                    }
                }
                FilteringManagerImpl.INSTANCE.m10686a().warn("Failed to update filters with ids " + list);
            } catch (Throwable th) {
                logger2M10686a.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$i */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilterWithMeta f9312e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FilterWithMeta filterWithMeta) {
            super(0);
            this.f9312e = filterWithMeta;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Can't get available rules (because they don't exist) for the filter with meta " + this.f9312e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$j */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<String, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final j f9313e = new j();

        public j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return "@@||" + it + "^$document";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$k */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Tuples<? extends Object, ? extends Boolean>> {

        /* JADX INFO: renamed from: e */
        public static final k f9314e = new k();

        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            return Tuples3.m21624a(FilteringManager.f.b.f9283a, Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$l */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Tuples<? extends Object, ? extends Boolean>> {
        public l() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Tuples<? extends Object, ? extends Boolean> invoke() {
            CoreLibsHttpRequestHelper coreLibsHttpRequestHelper = new CoreLibsHttpRequestHelper(FilteringManagerImpl.this.httpClient);
            FilteringManager.e eVarM10600j3 = FilteringManagerImpl.this.m10600j3(CoreLibs.performSafeBrowsingUpdate(coreLibsHttpRequestHelper), coreLibsHttpRequestHelper.getException());
            FilteringManagerImpl filteringManagerImpl = FilteringManagerImpl.this;
            FilteringManagerImpl.INSTANCE.m10686a().debug(filteringManagerImpl.m10583U2(eVarM10600j3));
            if (eVarM10600j3 instanceof FilteringManager.e.Success) {
                filteringManagerImpl.m10595g3(((FilteringManager.e.Success) eVarM10600j3).getMillis() + System.currentTimeMillis());
            } else if (eVarM10600j3 instanceof FilteringManager.e.UpToDate) {
                filteringManagerImpl.m10595g3(((FilteringManager.e.UpToDate) eVarM10600j3).getMillis() + System.currentTimeMillis());
            } else if (eVarM10600j3 instanceof FilteringManager.e.a) {
                filteringManagerImpl.m10595g3(System.currentTimeMillis() + CoreConstants.MILLIS_IN_ONE_HOUR);
            }
            return Tuples3.m21624a(new FilteringManager.f.Finished(eVarM10600j3), Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$m */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f9317i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(AppsProvider.e eVar) {
            super(0);
            this.f9317i = eVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, FilteringPermissionsBundle> mapM700r = FilteringManagerImpl.this.permissionsProvider.m700r();
            Collection<FilteringPermissionsBundle> collectionValues = mapM700r.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(arrayList, ((FilteringPermissionsBundle) it.next()).m22499d());
            }
            boolean zContains = _Collections.m21898X0(arrayList).contains(this.f9317i.getPackageName());
            if (!mapM700r.containsKey(Integer.valueOf(this.f9317i.getUid())) && !zContains) {
                FilteringManagerImpl.this.bus.mo23020b(Reflection.m19809b(FilteringManager.a.class), FilteringManager.a.f9228a);
            } else {
                FilteringManagerImpl.this.permissionsProvider.m701s();
                FilteringManagerImpl.this.permissionsProvider.m700r();
                FilteringManagerImpl.this.bus.mo23020b(Reflection.m19809b(FilteringManager.a.class), FilteringManager.a.f9228a);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$n */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LD/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public n() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            return FilteringManagerImpl.this.permissionsProvider.m700r();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$o */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9320i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f9321j;

        /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$o$a */
        /* JADX INFO: compiled from: FilteringManagerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lo1/m;", "list", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManagerImpl f9322e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f9323i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f9324j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManagerImpl filteringManagerImpl, int i9, boolean z9) {
                super(1);
                this.f9322e = filteringManagerImpl;
                this.f9323i = i9;
                this.f9324j = z9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> list) {
                Object next;
                Intrinsics.m19859f(list, "list");
                List<String> list2 = this.f9322e.appsProvider.m15280w(false).get(Integer.valueOf(this.f9323i));
                if (list2 == null) {
                    FilteringManagerImpl.INSTANCE.m10686a().debug("No package names associated with uid " + this.f9323i);
                    return;
                }
                Iterator<T> it = list.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Set setM21910d1 = _Collections.m21910d1(((PersistentFilteringPermissionsBundle) next).m22499d());
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (setM21910d1.contains(it2.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    list.add(new PersistentFilteringPermissionsBundle(list2, Boolean.valueOf(this.f9324j), null, null, 12, null));
                    return;
                }
                persistentFilteringPermissionsBundle.m22502g(Boolean.valueOf(this.f9324j));
                int i9 = this.f9323i;
                List<String> listM22499d = persistentFilteringPermissionsBundle.m22499d();
                if (listM22499d != null && listM22499d.size() == list2.size()) {
                    List listM21906b1 = _Collections.m21906b1(listM22499d);
                    for (String str : list2) {
                        if (listM21906b1.contains(str)) {
                            listM21906b1.remove(str);
                        }
                    }
                    return;
                }
                FilteringManagerImpl.INSTANCE.m10686a().debug("Group for uid " + i9 + " has been changed. Old group: " + persistentFilteringPermissionsBundle.m22499d() + ", new group: " + list2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i9, boolean z9) {
            super(0);
            this.f9320i = i9;
            this.f9321j = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringManagerImpl.this.permissionsProvider.m703u(new a(FilteringManagerImpl.this, this.f9320i, this.f9321j));
            FilteringManagerImpl.this.permissionsProvider.m701s();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$p */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh1/d;", "it", "", "a", "(Lh1/d;)Ljava/lang/Comparable;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final p f9325e = new p();

        public p() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it.getFilter().m15339i());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$q */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh1/d;", "it", "", "a", "(Lh1/d;)Ljava/lang/Comparable;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final q f9326e = new q();

        public q() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it.getFilter().m15338h());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.management.filtering.b$r */
    /* JADX INFO: compiled from: FilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh1/d;", "it", "", "a", "(Lh1/d;)Ljava/lang/Comparable;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<FilterWithMeta, Comparable<?>> {

        /* JADX INFO: renamed from: e */
        public static final r f9327e = new r();

        public r() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(FilterWithMeta it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(it.getFilter().getDisplayOrder());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilteringManagerImpl(Context context, FilteringSettingsStorage filteringSettingsStorage, FiltersStorage filtersStorage, PermissionsProvider permissionsProvider, AppsProvider appsProvider, Localization localization, Bus bus, FlmFilterCrudDelegate flmCrud, FlmUpdateDelegate flmUpdate, HttpClient httpClient, Threading threading) {
        super("safebrowsing", threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(filteringSettingsStorage, "filteringSettingsStorage");
        Intrinsics.m19859f(filtersStorage, "filtersStorage");
        Intrinsics.m19859f(permissionsProvider, "permissionsProvider");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(flmCrud, "flmCrud");
        Intrinsics.m19859f(flmUpdate, "flmUpdate");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(threading, "threading");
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
        this.assistant = LazyJVM.m21605a(new g());
        this.singleThreadForPermissions = threading.mo22973b("filtering-manager-permissions");
        bus.mo23021c(Reflection.m19809b(AppsProvider.e.class), false, false, true, new a(this));
        f9285u.info("Filtering manager is initialized");
    }

    /* JADX INFO: renamed from: A2 */
    public String m10563A2() {
        String strMo24585k = this.filteringSettingsStorage.mo24585k();
        return strMo24585k == null ? m10608r2().m10684y() : strMo24585k;
    }

    /* JADX INFO: renamed from: B2 */
    public String m10564B2() {
        String strMo24570J = this.filteringSettingsStorage.mo24570J();
        return strMo24570J == null ? m10608r2().m10685z() : strMo24570J;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: C1 */
    public void mo10472C1(String value) {
        Intrinsics.m19859f(value, "value");
        this.filtersStorage.mo24613k(value);
    }

    /* JADX INFO: renamed from: C2 */
    public boolean m10565C2() {
        Boolean boolMo24572L = this.filteringSettingsStorage.mo24572L();
        return boolMo24572L != null ? boolMo24572L.booleanValue() : m10608r2().m10618A();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: D */
    public synchronized void mo10473D(String rule) {
        Intrinsics.m19859f(rule, "rule");
        if (mo10484a().contains(rule)) {
            if (mo10487c().contains(rule)) {
                return;
            }
            m10596h3(_Collections.m21883I0(mo10487c(), rule));
        }
    }

    /* JADX INFO: renamed from: D2 */
    public boolean m10566D2() {
        Boolean boolMo24584j = this.filteringSettingsStorage.mo24584j();
        return boolMo24584j != null ? boolMo24584j.booleanValue() : m10608r2().m10619B();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: E */
    public boolean mo10474E() {
        Boolean boolMo24565E = this.filteringSettingsStorage.mo24565E();
        return boolMo24565E != null ? boolMo24565E.booleanValue() : m10608r2().m10642Y();
    }

    /* JADX INFO: renamed from: E2 */
    public final HashSet<FilterGroup> m10567E2() {
        HashSet<FilterGroup> hashSet = new HashSet<>();
        if (!mo10498u()) {
            hashSet.addAll(FilteringManager.INSTANCE.m10503a());
        }
        if (!m10582T2()) {
            hashSet.add(FilterGroup.Language);
        }
        if (!m10607q2()) {
            hashSet.addAll(FilteringManager.INSTANCE.m10505c());
        }
        if (!mo10486b0()) {
            hashSet.add(FilterGroup.Privacy);
        }
        return hashSet;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: F0 */
    public void mo10475F0(boolean z9) {
        this.filteringSettingsStorage.mo24569I(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: F2 */
    public final List<FilterWithMeta> m10568F2(boolean fullFunctionalityAvailable) {
        List<FilterWithMeta> listM10597i2 = m10597i2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM10597i2) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
            if (fullFunctionalityAvailable || !_Collections.m21905b0(FilteringManager.INSTANCE.m10506d(), filterWithMeta.getFilter().getGroup())) {
                if (!_Collections.m21905b0(m10567E2(), filterWithMeta.getFilter().getGroup()) && filterWithMeta.getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G2 */
    public final String m10569G2() {
        return _Collections.m21932v0(_Collections.m21878D0(Strings2.m7148D0(mo10500v1(), new String[]{"\n"}, false, 0, 6, null), _Collections.m21910d1(Strings2.m7148D0(mo10496r0(), new String[]{"\n"}, false, 0, 6, null))), "\n", null, null, 0, null, j.f9313e, 30, null);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: H */
    public synchronized void mo10476H(String rule) {
        Intrinsics.m19859f(rule, "rule");
        if (mo10487c().contains(rule)) {
            m10596h3(_Collections.m21879E0(mo10487c(), rule));
        }
    }

    /* JADX INFO: renamed from: H2 */
    public final String m10570H2() {
        return _Collections.m21932v0(_Collections.m21878D0(mo10484a(), _Collections.m21910d1(mo10487c())), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: I2 */
    public FilteringQuality m10571I2() {
        FilteringQuality filteringQuality = this.filteringSettingsStorage.getFilteringQuality();
        return filteringQuality == null ? FilteringQuality.Full : filteringQuality;
    }

    /* JADX INFO: renamed from: J2 */
    public List<FilterWithMeta> m10572J2(FilterGroup group) {
        Intrinsics.m19859f(group, "group");
        List<FilterWithMeta> listM10597i2 = m10597i2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM10597i2) {
            if (((FilterWithMeta) obj).getFilter().getGroup() == group) {
                arrayList.add(obj);
            }
        }
        return m10598i3(arrayList);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: K0 */
    public void mo10477K0(boolean z9) {
        this.filtersStorage.mo24612j(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: K2 */
    public int m10573K2() {
        Integer numMo24593r = this.filteringSettingsStorage.mo24593r();
        return numMo24593r != null ? numMo24593r.intValue() : m10608r2().m10622E();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: L0 */
    public Future<Unit> mo10478L0(int uid, boolean filterTraffic) {
        return WorkExecutor2.m23010a(this.singleThreadForPermissions, new o(uid, filterTraffic));
    }

    /* JADX INFO: renamed from: L2 */
    public boolean m10574L2() {
        Boolean boolMo24573a = this.filteringSettingsStorage.mo24573a();
        return boolMo24573a != null ? boolMo24573a.booleanValue() : m10608r2().m10624G();
    }

    /* JADX INFO: renamed from: M2 */
    public boolean m10575M2() {
        Boolean boolMo24571K = this.filteringSettingsStorage.mo24571K();
        return boolMo24571K != null ? boolMo24571K.booleanValue() : m10608r2().m10625H();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: N */
    public void mo10479N(String value) {
        Intrinsics.m19859f(value, "value");
        this.filtersStorage.mo24602N(value);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: N0 */
    public void mo10480N0(boolean z9) {
        this.filteringSettingsStorage.mo24582h(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: N2 */
    public boolean m10576N2() {
        Boolean boolMo24574b = this.filteringSettingsStorage.mo24574b();
        return boolMo24574b != null ? boolMo24574b.booleanValue() : m10608r2().m10626I();
    }

    @Override // p138P2.UpdatableModule
    /* JADX INFO: renamed from: O0 */
    public List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0() {
        return Collections5.m22328p(k.f9314e, new l());
    }

    /* JADX INFO: renamed from: O2 */
    public boolean m10577O2() {
        Boolean boolMo24568H = this.filteringSettingsStorage.mo24568H();
        return boolMo24568H != null ? boolMo24568H.booleanValue() : m10608r2().m10627J();
    }

    /* JADX INFO: renamed from: P2 */
    public boolean m10578P2() {
        Boolean boolMo24586l = this.filteringSettingsStorage.mo24586l();
        return boolMo24586l != null ? boolMo24586l.booleanValue() : m10608r2().m10628K();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: Q1 */
    public void mo10481Q1(boolean z9) {
        this.filteringSettingsStorage.mo24594s(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Q2 */
    public boolean m10579Q2() {
        Boolean boolMo24591p = this.filteringSettingsStorage.mo24591p();
        return boolMo24591p != null ? boolMo24591p.booleanValue() : m10608r2().m10629L();
    }

    /* JADX INFO: renamed from: R2 */
    public int m10580R2() {
        Integer numMo24590o = this.filteringSettingsStorage.mo24590o();
        return numMo24590o != null ? numMo24590o.intValue() : m10608r2().m10630M();
    }

    /* JADX INFO: renamed from: S2 */
    public boolean m10581S2() {
        Boolean boolMo24567G = this.filteringSettingsStorage.mo24567G();
        return boolMo24567G != null ? boolMo24567G.booleanValue() : m10608r2().m10631N();
    }

    /* JADX INFO: renamed from: T2 */
    public boolean m10582T2() {
        Boolean boolMo24592q = this.filteringSettingsStorage.mo24592q();
        return boolMo24592q != null ? boolMo24592q.booleanValue() : m10608r2().m10632O();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: U */
    public void mo10482U(boolean z9) {
        this.filtersStorage.mo24611i(Boolean.valueOf(z9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: U0 */
    public List<Integer> mo10483U0() {
        HashSet<FilterGroup> hashSetM10567E2 = m10567E2();
        List<FilterWithMeta> listM10597i2 = m10597i2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM10597i2) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
            if (filterWithMeta.getMeta().getEnabled() && filterWithMeta.getFilter().getGroup() != null && !_Collections.m21905b0(hashSetM10567E2, filterWithMeta.getFilter().getGroup())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((FilterWithMeta) it.next()).m15353b()));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: U2 */
    public final String m10583U2(FilteringManager.e eVar) {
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

    /* JADX INFO: renamed from: V2 */
    public boolean m10584V2() {
        Boolean boolMo24595t = this.filteringSettingsStorage.mo24595t();
        return boolMo24595t != null ? boolMo24595t.booleanValue() : m10608r2().m10633P();
    }

    /* JADX INFO: renamed from: W2 */
    public boolean m10585W2() {
        Boolean boolMo24566F = this.filteringSettingsStorage.mo24566F();
        return boolMo24566F != null ? boolMo24566F.booleanValue() : m10608r2().m10634Q();
    }

    /* JADX INFO: renamed from: X2 */
    public boolean m10586X2() {
        Boolean boolMo24589n = this.filteringSettingsStorage.mo24589n();
        return boolMo24589n != null ? boolMo24589n.booleanValue() : m10608r2().m10635R();
    }

    /* JADX INFO: renamed from: Y2 */
    public boolean m10587Y2() {
        Boolean boolMo24579f = this.filteringSettingsStorage.mo24579f();
        return boolMo24579f != null ? boolMo24579f.booleanValue() : m10608r2().m10636S();
    }

    /* JADX INFO: renamed from: Z2 */
    public boolean m10588Z2() {
        Boolean boolMo24561A = this.filteringSettingsStorage.mo24561A();
        return boolMo24561A != null ? boolMo24561A.booleanValue() : m10608r2().m10637T();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: a */
    public List<String> mo10484a() {
        List<String> listMo24603a = this.filtersStorage.mo24603a();
        return listMo24603a == null ? m10608r2().m10668m() : listMo24603a;
    }

    /* JADX INFO: renamed from: a3 */
    public int m10589a3() {
        Integer numMo24598w = this.filteringSettingsStorage.mo24598w();
        return numMo24598w != null ? numMo24598w.intValue() : m10608r2().m10638U();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b */
    public FilteringManager.ParamsForProtection mo10485b(boolean fullFunctionalityAvailable) {
        Set setM21910d1 = _Collections.m21910d1(m10568F2(fullFunctionalityAvailable));
        boolean zMo10488d = mo10488d();
        String strM10570H2 = m10570H2();
        if (!mo10488d()) {
            strM10570H2 = null;
        }
        String str = strM10570H2 == null ? "" : strM10570H2;
        boolean zMo10489g = mo10489g();
        String strM10569G2 = m10569G2();
        if (!mo10489g()) {
            strM10569G2 = null;
        }
        return new FilteringManager.ParamsForProtection(m10571I2(), mo10494m0() && fullFunctionalityAvailable, mo10474E(), (mo10486b0() && fullFunctionalityAvailable) ? new FilteringManager.ParamsForProtection.StealthModeParams(m10603m2(), m10606p2(), m10602l2(), m10599j2(), m10601k2(), m10610t2(), m10611u2(), m10612v2(), m10566D2(), m10565C2(), m10585W2(), m10605o2(), m10589a3(), m10588Z2(), m10576N2()) : null, new FilteringManager.RulesSnapshot(setM21910d1, zMo10488d, str, zMo10489g, strM10569G2 == null ? "" : strM10569G2));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: b0 */
    public boolean mo10486b0() {
        Boolean boolMo24575b0 = this.filteringSettingsStorage.mo24575b0();
        return boolMo24575b0 != null ? boolMo24575b0.booleanValue() : m10608r2().m10639V();
    }

    /* JADX INFO: renamed from: b3 */
    public int m10590b3() {
        Integer numMo24580g = this.filteringSettingsStorage.mo24580g();
        return numMo24580g != null ? numMo24580g.intValue() : m10608r2().m10640W();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: c */
    public List<String> mo10487c() {
        List<String> listMo24605c = this.filtersStorage.mo24605c();
        return listMo24605c == null ? m10608r2().m10621D() : listMo24605c;
    }

    /* JADX INFO: renamed from: c3 */
    public final void m10591c3() {
        this.bus.mo23020b(Reflection.m19809b(StorageChanged.class), new StorageChanged(StorageKey2.FiltersMeta));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: d */
    public boolean mo10488d() {
        Boolean boolMo24606d = this.filtersStorage.mo24606d();
        return boolMo24606d != null ? boolMo24606d.booleanValue() : m10608r2().m10641X();
    }

    /* JADX INFO: renamed from: d3 */
    public final void m10592d3(AppsProvider.e event) {
        this.singleThreadForPermissions.mo22949a(new m(event));
    }

    /* JADX INFO: renamed from: e3 */
    public final void m10593e3(FilteringManager.ParamsForProtection params) {
        params.m10513g(m10609s2(_Collections.m21902Z0(params.getRulesSnapshot().m10545a())));
    }

    /* JADX INFO: renamed from: f3 */
    public final void m10594f3(List<String> list) {
        this.filtersStorage.mo24608f(list);
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g */
    public boolean mo10489g() {
        Boolean boolMo24609g = this.filtersStorage.mo24609g();
        return boolMo24609g != null ? boolMo24609g.booleanValue() : m10608r2().m10670n();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: g0 */
    public long mo10490g0() {
        Long lMo24581g0 = this.filteringSettingsStorage.mo24581g0();
        return lMo24581g0 != null ? lMo24581g0.longValue() : m10608r2().m10680u();
    }

    /* JADX INFO: renamed from: g3 */
    public void m10595g3(long j9) {
        this.filteringSettingsStorage.mo24577d(Long.valueOf(j9));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: h1 */
    public Map<Integer, FilteringPermissionsBundle> mo10491h1() {
        return (Map) WorkExecutor2.m23010a(this.singleThreadForPermissions, new n()).m23065c();
    }

    /* JADX INFO: renamed from: h3 */
    public final void m10596h3(List<String> list) {
        this.filtersStorage.mo24610h(list);
    }

    /* JADX INFO: renamed from: i2 */
    public final List<FilterWithMeta> m10597i2() {
        List<StoredFilterMetadata> listM461e = this.flmCrud.m461e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM461e) {
            if (((StoredFilterMetadata) obj).getId() != Integer.MIN_VALUE) {
                arrayList.add(obj);
            }
        }
        return FlmModelMapper.m472i(arrayList);
    }

    /* JADX INFO: renamed from: i3 */
    public final List<FilterWithMeta> m10598i3(List<? extends FilterWithMeta> filtersWithMeta) {
        return _Collections.m21893S0(filtersWithMeta, Comparisons3.m23540b(p.f9325e, q.f9326e, r.f9327e));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j0 */
    public synchronized void mo10492j0(String rule) {
        Intrinsics.m19859f(rule, "rule");
        m10596h3(_Collections.m21879E0(mo10487c(), rule));
        m10594f3(_Collections.m21879E0(mo10484a(), rule));
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: j1 */
    public void mo10493j1(FilterWithMeta filterWithMeta, boolean enabled) {
        Intrinsics.m19859f(filterWithMeta, "filterWithMeta");
        if (filterWithMeta.getMeta().getEnabled() == enabled) {
            return;
        }
        this.flmCrud.m458b(CollectionsJVM.m22317e(Integer.valueOf(filterWithMeta.m15353b())), enabled);
        m10591c3();
    }

    /* JADX INFO: renamed from: j2 */
    public final FilteringManager.ParamsForProtection.CustomIPAddressParams m10599j2() {
        return m10574L2() ? new FilteringManager.ParamsForProtection.CustomIPAddressParams(m10574L2(), m10616z2()) : new FilteringManager.ParamsForProtection.CustomIPAddressParams(m10574L2(), m10608r2().m10623F());
    }

    /* JADX INFO: renamed from: j3 */
    public final FilteringManager.e m10600j3(CoreLibs.UpdateResult updateResult, Exception exc) {
        if (updateResult == null) {
            return FilteringManager.e.a.f9279a;
        }
        if (exc != null) {
            return FilteringManager.e.a.f9279a;
        }
        long j9 = updateResult.timeToNextUpdateSeconds;
        if (j9 <= 0 || !updateResult.updated) {
            return (j9 <= 0 || updateResult.updated) ? new FilteringManager.e.UpToDate(CoreConstants.MILLIS_IN_ONE_HOUR) : new FilteringManager.e.UpToDate(j9 * 1000);
        }
        return new FilteringManager.e.Success(j9 * 1000);
    }

    /* JADX INFO: renamed from: k2 */
    public final FilteringManager.ParamsForProtection.CustomRefererParams m10601k2() {
        return m10575M2() ? new FilteringManager.ParamsForProtection.CustomRefererParams(m10575M2(), m10563A2()) : new FilteringManager.ParamsForProtection.CustomRefererParams(m10575M2(), m10608r2().m10684y());
    }

    /* JADX INFO: renamed from: l2 */
    public final FilteringManager.ParamsForProtection.CustomUserAgentParams m10602l2() {
        return m10577O2() ? new FilteringManager.ParamsForProtection.CustomUserAgentParams(m10577O2(), m10564B2()) : new FilteringManager.ParamsForProtection.CustomUserAgentParams(m10577O2(), m10608r2().m10685z());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: m0 */
    public boolean mo10494m0() {
        Boolean boolMo24588m0 = this.filteringSettingsStorage.mo24588m0();
        return boolMo24588m0 != null ? boolMo24588m0.booleanValue() : m10608r2().m10679t();
    }

    /* JADX INFO: renamed from: m2 */
    public final FilteringManager.ParamsForProtection.FirstPartyCookieParams m10603m2() {
        return m10586X2() ? new FilteringManager.ParamsForProtection.FirstPartyCookieParams(m10586X2(), m10573K2()) : new FilteringManager.ParamsForProtection.FirstPartyCookieParams(m10586X2(), m10608r2().m10622E());
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: n2, reason: merged with bridge method [inline-methods] */
    public FilteringSettingsImpExData mo44P1() {
        String str;
        int i9;
        File file = new File(this.context.getFilesDir(), "filters");
        file.mkdirs();
        Map<Integer, FilteringPermissionsBundle> mapMo10491h1 = mo10491h1();
        Boolean boolValueOf = Boolean.valueOf(mo10498u());
        Boolean boolValueOf2 = Boolean.valueOf(m10607q2());
        Boolean boolValueOf3 = Boolean.valueOf(mo10494m0());
        Boolean boolValueOf4 = Boolean.valueOf(m10582T2());
        Boolean boolValueOf5 = Boolean.valueOf(mo10486b0());
        Boolean boolValueOf6 = Boolean.valueOf(m10586X2());
        Integer numValueOf = Integer.valueOf(m10573K2());
        Boolean boolValueOf7 = Boolean.valueOf(m10587Y2());
        Integer numValueOf2 = Integer.valueOf(m10590b3());
        Boolean boolValueOf8 = Boolean.valueOf(m10577O2());
        String strM10564B2 = m10564B2();
        Boolean boolValueOf9 = Boolean.valueOf(m10574L2());
        String strM10616z2 = m10616z2();
        Boolean boolValueOf10 = Boolean.valueOf(m10575M2());
        String strM10563A2 = m10563A2();
        Boolean boolValueOf11 = Boolean.valueOf(m10610t2());
        Boolean boolValueOf12 = Boolean.valueOf(m10611u2());
        Boolean boolValueOf13 = Boolean.valueOf(m10612v2());
        Boolean boolValueOf14 = Boolean.valueOf(m10566D2());
        Boolean boolValueOf15 = Boolean.valueOf(m10565C2());
        Boolean boolValueOf16 = Boolean.valueOf(m10585W2());
        Boolean boolValueOf17 = Boolean.valueOf(m10584V2());
        Boolean boolValueOf18 = Boolean.valueOf(m10613w2());
        Integer numValueOf3 = Integer.valueOf(m10614x2());
        ClientHelloSplitStrategy clientHelloSplitStrategyM10615y2 = m10615y2();
        Boolean boolValueOf19 = Boolean.valueOf(m10579Q2());
        Integer numValueOf4 = Integer.valueOf(m10580R2());
        Integer numValueOf5 = Integer.valueOf(m10589a3());
        Boolean boolValueOf20 = Boolean.valueOf(m10578P2());
        Boolean boolValueOf21 = Boolean.valueOf(m10581S2());
        Boolean boolValueOf22 = Boolean.valueOf(m10588Z2());
        Boolean boolValueOf23 = Boolean.valueOf(m10576N2());
        Boolean boolValueOf24 = Boolean.valueOf(mo10474E());
        Collection<FilteringPermissionsBundle> collectionValues = mapMo10491h1.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            str = strM10564B2;
            i9 = 10;
            if (!it.hasNext()) {
                break;
            }
            FilteringPermissionsBundle filteringPermissionsBundle = (FilteringPermissionsBundle) it.next();
            Iterator it2 = it;
            List<String> listM22499d = filteringPermissionsBundle.m22499d();
            Boolean bool = boolValueOf8;
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM22499d, 10));
            for (Iterator it3 = listM22499d.iterator(); it3.hasNext(); it3 = it3) {
                arrayList2.add(Tuples3.m21624a((String) it3.next(), filteringPermissionsBundle.getBlockAds()));
            }
            MutableCollections.m22341C(arrayList, arrayList2);
            strM10564B2 = str;
            it = it2;
            boolValueOf8 = bool;
        }
        Boolean bool2 = boolValueOf8;
        Map mapM21997s = Maps2.m21997s(arrayList);
        Collection<FilteringPermissionsBundle> collectionValues2 = mapMo10491h1.values();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = collectionValues2.iterator();
        while (it4.hasNext()) {
            FilteringPermissionsBundle filteringPermissionsBundle2 = (FilteringPermissionsBundle) it4.next();
            List<String> listM22499d2 = filteringPermissionsBundle2.m22499d();
            Iterator it5 = it4;
            Integer num = numValueOf2;
            ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(listM22499d2, i9));
            Iterator<T> it6 = listM22499d2.iterator();
            while (it6.hasNext()) {
                arrayList4.add(Tuples3.m21624a((String) it6.next(), filteringPermissionsBundle2.getFilterTraffic()));
            }
            MutableCollections.m22341C(arrayList3, arrayList4);
            it4 = it5;
            numValueOf2 = num;
            i9 = 10;
        }
        Integer num2 = numValueOf2;
        Map mapM21997s2 = Maps2.m21997s(arrayList3);
        Boolean boolValueOf25 = Boolean.valueOf(mo10488d());
        List<String> listMo10484a = mo10484a();
        List<String> listMo10487c = mo10487c();
        Boolean boolValueOf26 = Boolean.valueOf(mo10489g());
        String strMo10500v1 = mo10500v1();
        String strMo10496r0 = mo10496r0();
        List<FilterWithMeta> listM10597i2 = m10597i2();
        ArrayList arrayList5 = new ArrayList(Iterables2.m22336x(listM10597i2, 10));
        Iterator it7 = listM10597i2.iterator();
        while (it7.hasNext()) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) it7.next();
            Iterator it8 = it7;
            int iM15353b = filterWithMeta.m15353b();
            List<String> list = listMo10484a;
            StringBuilder sb = new StringBuilder();
            Map map = mapM21997s2;
            sb.append("filter_");
            sb.append(iM15353b);
            sb.append(".txt");
            String absolutePath = new File(file, sb.toString()).getAbsolutePath();
            FlmFilterCrudDelegate flmFilterCrudDelegate = this.flmCrud;
            int iM15353b2 = filterWithMeta.m15353b();
            Intrinsics.m19856c(absolutePath);
            flmFilterCrudDelegate.m463g(iM15353b2, absolutePath);
            arrayList5.add(Tuples3.m21624a(filterWithMeta, absolutePath));
            it7 = it8;
            listMo10484a = list;
            mapM21997s2 = map;
        }
        return new FilteringSettingsImpExData(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, numValueOf, boolValueOf7, num2, bool2, str, boolValueOf9, strM10616z2, boolValueOf10, strM10563A2, boolValueOf11, boolValueOf12, boolValueOf13, boolValueOf14, boolValueOf15, boolValueOf16, boolValueOf17, boolValueOf18, numValueOf3, clientHelloSplitStrategyM10615y2, boolValueOf19, numValueOf4, numValueOf5, boolValueOf20, boolValueOf21, boolValueOf22, boolValueOf23, boolValueOf24, mapM21997s, mapM21997s2, boolValueOf25, listMo10484a, listMo10487c, boolValueOf26, strMo10500v1, strMo10496r0, arrayList5, _Collections.m21882H0(m10572J2(FilterGroup.Annoyances), m10572J2(FilterGroup.Social)));
    }

    /* JADX INFO: renamed from: o2 */
    public final FilteringManager.ParamsForProtection.ProtectAgainstDPIParams m10605o2() {
        if (!m10584V2()) {
            return new FilteringManager.ParamsForProtection.ProtectAgainstDPIParams(m10584V2(), m10608r2().m10682w(), m10608r2().m10683x(), m10608r2().m10630M(), m10608r2().m10628K(), m10608r2().m10631N());
        }
        return new FilteringManager.ParamsForProtection.ProtectAgainstDPIParams(m10584V2(), m10613w2() ? m10614x2() : 0, m10613w2() ? m10615y2() : m10608r2().m10643Z(), m10579Q2() ? m10580R2() : 0, m10578P2(), m10581S2());
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: p1 */
    public boolean mo10495p1() {
        List<FilterWithMeta> listM10597i2 = m10597i2();
        if ((listM10597i2 instanceof Collection) && listM10597i2.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM10597i2.iterator();
        while (it.hasNext()) {
            if (((FilterWithMeta) it.next()).getMeta().getEnabled()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p2 */
    public final FilteringManager.ParamsForProtection.ThirdPartyCookieParams m10606p2() {
        return m10587Y2() ? new FilteringManager.ParamsForProtection.ThirdPartyCookieParams(m10587Y2(), m10590b3()) : new FilteringManager.ParamsForProtection.ThirdPartyCookieParams(m10587Y2(), m10608r2().m10640W());
    }

    /* JADX INFO: renamed from: q2 */
    public boolean m10607q2() {
        Boolean boolMo24576c = this.filteringSettingsStorage.mo24576c();
        return boolMo24576c != null ? boolMo24576c.booleanValue() : m10608r2().m10674p();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: r0 */
    public String mo10496r0() {
        String strMo24616r0 = this.filtersStorage.mo24616r0();
        return strMo24616r0 == null ? m10608r2().m10620C() : strMo24616r0;
    }

    /* JADX INFO: renamed from: r2 */
    public final c m10608r2() {
        return (c) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: s2 */
    public final Map<FilterWithMeta, String> m10609s2(List<? extends FilterWithMeta> eligibleFilters) {
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(eligibleFilters, 10));
        Iterator<T> it = eligibleFilters.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m15353b()));
        }
        List<ActiveRulesInfoRaw> listM459c = this.flmCrud.m459c(arrayList);
        boolean z9 = listM459c != null;
        if (listM459c == null) {
            listM459c = Collections5.m22325m();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM459c, 10)), 16));
        for (ActiveRulesInfoRaw activeRulesInfoRaw : listM459c) {
            Tuples tuplesM21624a = Tuples3.m21624a(Integer.valueOf(activeRulesInfoRaw.getFilter_id()), activeRulesInfoRaw.getRules());
            linkedHashMap.put(tuplesM21624a.m21610c(), tuplesM21624a.m21611d());
        }
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(eligibleFilters, 10)), 16));
        for (Object obj : eligibleFilters) {
            String str = (String) linkedHashMap.get(Integer.valueOf(((FilterWithMeta) obj).m15353b()));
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
                f9285u.mo1496k(new i(filterWithMeta));
                arrayList2.add(Integer.valueOf(filterWithMeta.m15353b()));
            }
            if (z10) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        if (mo10488d()) {
            map.put(f.f9307c, m10570H2());
        }
        if (mo10489g()) {
            map.put(b.f9299c, m10569G2());
        }
        if (!arrayList2.isEmpty()) {
            this.threading.getBackground().mo22949a(new h(arrayList2, this, z9));
        }
        return map;
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: t */
    public synchronized void mo10497t(String rule) {
        Intrinsics.m19859f(rule, "rule");
        m10594f3(_Collections.m21883I0(mo10484a(), rule));
    }

    /* JADX INFO: renamed from: t2 */
    public boolean m10610t2() {
        Boolean boolMo24600y = this.filteringSettingsStorage.mo24600y();
        return boolMo24600y != null ? boolMo24600y.booleanValue() : m10608r2().m10676q();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: u */
    public boolean mo10498u() {
        Boolean boolMo24596u = this.filteringSettingsStorage.mo24596u();
        return boolMo24596u != null ? boolMo24596u.booleanValue() : m10608r2().m10666l();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: u0 */
    public FilterWithMeta mo10499u0(int id) {
        Object next;
        Iterator<T> it = m10597i2().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((FilterWithMeta) next).m15353b() == id) {
                return (FilterWithMeta) next;
            }
        }
        next = null;
        return (FilterWithMeta) next;
    }

    /* JADX INFO: renamed from: u2 */
    public boolean m10611u2() {
        Boolean boolMo24563C = this.filteringSettingsStorage.mo24563C();
        return boolMo24563C != null ? boolMo24563C.booleanValue() : m10608r2().m10677r();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: v1 */
    public String mo10500v1() {
        String strMo24615m = this.filtersStorage.mo24615m();
        return strMo24615m == null ? m10608r2().m10672o() : strMo24615m;
    }

    /* JADX INFO: renamed from: v2 */
    public boolean m10612v2() {
        Boolean boolMo24578e = this.filteringSettingsStorage.mo24578e();
        return boolMo24578e != null ? boolMo24578e.booleanValue() : m10608r2().m10678s();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: w1 */
    public void mo10501w1(boolean z9) {
        this.filteringSettingsStorage.mo24601z(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: w2 */
    public boolean m10613w2() {
        Boolean boolMo24583i = this.filteringSettingsStorage.mo24583i();
        return boolMo24583i != null ? boolMo24583i.booleanValue() : m10608r2().m10681v();
    }

    /* JADX INFO: renamed from: x2 */
    public int m10614x2() {
        Integer numMo24599x = this.filteringSettingsStorage.mo24599x();
        return numMo24599x != null ? numMo24599x.intValue() : m10608r2().m10682w();
    }

    @Override // com.adguard.android.management.filtering.FilteringManager
    /* JADX INFO: renamed from: y1 */
    public FilteringManager.ParamsForProtection mo10502y1(boolean fullFunctionalityAvailable) {
        FilteringManager.ParamsForProtection paramsForProtectionMo10485b = mo10485b(fullFunctionalityAvailable);
        m10593e3(paramsForProtectionMo10485b);
        return paramsForProtectionMo10485b;
    }

    /* JADX INFO: renamed from: y2 */
    public ClientHelloSplitStrategy m10615y2() {
        DecodedValue<ClientHelloSplitStrategy, Integer> decodedValueMo24562B = this.filteringSettingsStorage.mo24562B();
        if (decodedValueMo24562B instanceof DecodedValue.Recognized) {
            return (ClientHelloSplitStrategy) ((DecodedValue.Recognized) decodedValueMo24562B).m15356b();
        }
        if (decodedValueMo24562B instanceof DecodedValue.Unrecognized) {
            return m10608r2().getUndecodableClientHelloSplitStrategy();
        }
        if (Intrinsics.m19854a(decodedValueMo24562B, DecodedValue.a.f13730a)) {
            return m10608r2().m10683x();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: z2 */
    public String m10616z2() {
        String strMo24564D = this.filteringSettingsStorage.mo24564D();
        return strMo24564D == null ? m10608r2().m10623F() : strMo24564D;
    }
}
