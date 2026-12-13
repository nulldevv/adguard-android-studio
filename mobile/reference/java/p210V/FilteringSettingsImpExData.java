package p210V;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import java.util.List;
import java.util.Map;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p280b4.PrimitiveValueMapDeserializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7._Collections;
import p438p1.FilterWithMeta;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b@\b\u0086\b\u0018\u0000 \u0081\u00012\u00020\u0001:\u0001<B÷\u0003\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\t\u0012\b\u0010!\u001a\u0004\u0018\u00010\t\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u0016\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'\u0012\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+\u0012\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010/\u001a\u0004\u0018\u00010\u000e\u0012\b\u00100\u001a\u0004\u0018\u00010\u000e\u0012\u001c\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u000e01\u0018\u00010+\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010+¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;JÖ\u0004\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00022\u0018\b\u0002\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'2\u0018\b\u0002\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+2\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000e2\u001e\b\u0002\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u000e01\u0018\u00010+2\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010+HÆ\u0001¢\u0006\u0004\b<\u0010=J\u0010\u0010>\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010D\u001a\u00020\u00022\b\u0010C\u001a\u0004\u0018\u00010BHÖ\u0003¢\u0006\u0004\bD\u0010ER\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010G\u001a\u0004\bK\u0010IR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010G\u001a\u0004\bM\u0010IR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bN\u0010G\u001a\u0004\bO\u0010IR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bP\u0010G\u001a\u0004\bQ\u0010IR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u0010G\u001a\u0004\bR\u0010IR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u0010G\u001a\u0004\bX\u0010IR\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010G\u001a\u0004\b\\\u0010IR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010?R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b_\u0010G\u001a\u0004\b`\u0010IR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\b[\u0010?R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010G\u001a\u0004\bc\u0010IR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\b]\u0010?R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\be\u0010G\u001a\u0004\bL\u0010IR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bf\u0010G\u001a\u0004\bN\u0010IR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010G\u001a\u0004\bP\u0010IR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b`\u0010G\u001a\u0004\bb\u0010IR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bc\u0010G\u001a\u0004\ba\u0010IR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bg\u0010G\u001a\u0004\bh\u0010IR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010G\u001a\u0004\bi\u0010IR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bj\u0010G\u001a\u0004\bS\u0010IR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bk\u0010T\u001a\u0004\bW\u0010VR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bY\u0010nR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bo\u0010G\u001a\u0004\bk\u0010IR\u0019\u0010 \u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bO\u0010T\u001a\u0004\bl\u0010VR\u0019\u0010!\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bi\u0010T\u001a\u0004\bp\u0010VR\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bh\u0010G\u001a\u0004\bj\u0010IR\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bR\u0010G\u001a\u0004\bo\u0010IR\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bX\u0010G\u001a\u0004\bq\u0010IR\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bq\u0010G\u001a\u0004\bg\u0010IR\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010G\u001a\u0004\br\u0010IR'\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'8\u0006¢\u0006\f\n\u0004\bQ\u0010s\u001a\u0004\bJ\u0010tR'\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010'8\u0006¢\u0006\f\n\u0004\bZ\u0010s\u001a\u0004\bu\u0010tR\u0019\u0010*\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bu\u0010G\u001a\u0004\bv\u0010IR\u001f\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bF\u0010xR\u001f\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010+8\u0006¢\u0006\f\n\u0004\br\u0010w\u001a\u0004\be\u0010xR\u0019\u0010.\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\by\u0010G\u001a\u0004\bz\u0010IR\u0019\u0010/\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b{\u0010^\u001a\u0004\b|\u0010?R\u0019\u00100\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b}\u0010^\u001a\u0004\bd\u0010?R-\u00103\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000202\u0012\u0006\u0012\u0004\u0018\u00010\u000e01\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b~\u0010w\u001a\u0004\bf\u0010xR \u00104\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010+8\u0006¢\u0006\r\n\u0004\b\u007f\u0010w\u001a\u0005\b\u0080\u0001\u0010x¨\u0006\u0082\u0001"}, m34209d2 = {"LV/c;", "LX3/b;", "", "adBlockingEnabled", "annoyancesBlockingEnabled", "browsingSecurityEnabled", "languageSpecificAdBlockingEnabled", "stealthModeEnabled", "selfDestructingFirstPartyCookie", "", "firstPartyCookieValue", "selfDestructingThirdPartyCookie", "thirdPartyCookieValue", "hideUserAgent", "", "customUserAgent", "hideIpAddress", "customIpAddress", "hideRefererFromThirdParties", "customReferer", "blockLocation", "blockPushApi", "blockWebRtc", "disableThirdPartyRequestsAuthorization", "disableCacheForThirdPartyRequests", "removeXClientDataHeader", "protectFromDpi", "clientHelloSplitFragmentEnabled", "clientHelloSplitFragmentSize", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "clientHelloSplitStrategy", "httpSplitFragmentEnabled", "httpSplitFragmentSize", "splitDelayMs", "httpSpaceJuggling", "increaseFirstPacketSize", "sendDoNotTrackSignals", "hideSearchQuery", "writeHar", "", "blockAdsPermissions", "trafficFilteringPermissions", "userFiltersEnabled", "", "allUserRules", "disabledUserRules", "allowListEnabled", "allAllowListRules", "disabledAllowListRules", "Le7/n;", "Lp1/d;", "filtersWithPaths", "annoyancesAndSocialFilters", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)LV/c;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", IntegerTokenConverter.CONVERTER_KEY, "h", "j", "m", "k", "H", "l", "O", "K", "n", "Ljava/lang/Integer;", "y", "()Ljava/lang/Integer;", "o", "L", "p", "P", "q", "C", "r", "Ljava/lang/String;", "s", "z", "t", "u", "A", "v", "w", "x", "B", "J", "I", "D", "E", "F", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "()Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "G", "N", "M", "S", "Ljava/util/Map;", "()Ljava/util/Map;", "Q", "R", "Ljava/util/List;", "()Ljava/util/List;", "T", "f", "U", DateTokenConverter.CONVERTER_KEY, "V", "W", "X", "g", "Y", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilteringSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final Boolean disableCacheForThirdPartyRequests;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final Boolean removeXClientDataHeader;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final Boolean protectFromDpi;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final Boolean clientHelloSplitFragmentEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final Integer clientHelloSplitFragmentSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final ClientHelloSplitStrategy clientHelloSplitStrategy;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final Boolean httpSplitFragmentEnabled;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final Integer httpSplitFragmentSize;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Integer splitDelayMs;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final Boolean httpSpaceJuggling;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final Boolean increaseFirstPacketSize;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final Boolean sendDoNotTrackSignals;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final Boolean hideSearchQuery;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final Boolean writeHar;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final Map<String, Boolean> blockAdsPermissions;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final Map<String, Boolean> trafficFilteringPermissions;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final Boolean userFiltersEnabled;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final List<String> allUserRules;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final List<String> disabledUserRules;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    public final Boolean allowListEnabled;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
    public final String allAllowListRules;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
    public final String disabledAllowListRules;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata and from toString */
    public final List<Tuples<FilterWithMeta, String>> filtersWithPaths;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata and from toString */
    public final List<FilterWithMeta> annoyancesAndSocialFilters;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean adBlockingEnabled;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean annoyancesBlockingEnabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean browsingSecurityEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean languageSpecificAdBlockingEnabled;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean stealthModeEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean selfDestructingFirstPartyCookie;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer firstPartyCookieValue;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final Boolean selfDestructingThirdPartyCookie;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Integer thirdPartyCookieValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Boolean hideUserAgent;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final String customUserAgent;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final Boolean hideIpAddress;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final String customIpAddress;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Boolean hideRefererFromThirdParties;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final String customReferer;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Boolean blockLocation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Boolean blockPushApi;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Boolean blockWebRtc;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final Boolean disableThirdPartyRequestsAuthorization;

    /* JADX INFO: renamed from: V.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LV/c$a;", "LX3/a;", "LV/c;", "<init>", "()V", "c", "()LV/c;", "Lc4/a;", "view", "b", "(Lc4/a;)LV/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringSettingsImpExData> {

        /* JADX INFO: renamed from: V.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10993a extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final C10993a f10613e = new C10993a();

            public C10993a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        /* JADX INFO: renamed from: V.c$a$b */
        /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DeserializedJsonView, String> {

            /* JADX INFO: renamed from: e */
            public static final b f10614e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return arrayView.mo13967e();
            }
        }

        public Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:31:0x0154  */
        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilteringSettingsImpExData mo0a(DeserializedJsonView view) {
            ClientHelloSplitStrategy clientHelloSplitStrategy;
            Intrinsics3.m34267g(view, "view");
            Boolean boolMo13969g = view.mo13969g(DataKey.AdBlockingEnabled.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.AnnoyancesBlockingEnabled.getIdentifier());
            Boolean boolMo13969g3 = view.mo13969g(DataKey.BrowsingSecurityEnabled.getIdentifier());
            Boolean boolMo13969g4 = view.mo13969g(DataKey.LanguageSpecificAdBlockingEnabled.getIdentifier());
            Boolean boolMo13969g5 = view.mo13969g(DataKey.StealthModeEnabled.getIdentifier());
            Boolean boolMo13969g6 = view.mo13969g(DataKey.SelfDestructingFirstPartyCookie.getIdentifier());
            Integer numMo13964b = view.mo13964b(DataKey.FirstPartyCookieValue.getIdentifier());
            Boolean boolMo13969g7 = view.mo13969g(DataKey.SelfDestructingThirdPartyCookie.getIdentifier());
            Integer numMo13964b2 = view.mo13964b(DataKey.ThirdPartyCookieValue.getIdentifier());
            Boolean boolMo13969g8 = view.mo13969g(DataKey.HideUserAgent.getIdentifier());
            String strMo13978p = view.mo13978p(DataKey.CustomUserAgent.getIdentifier());
            Boolean boolMo13969g9 = view.mo13969g(DataKey.HideIpAddress.getIdentifier());
            String strMo13978p2 = view.mo13978p(DataKey.CustomIpAddress.getIdentifier());
            Boolean boolMo13969g10 = view.mo13969g(DataKey.HideRefererFromThirdParties.getIdentifier());
            String strMo13978p3 = view.mo13978p(DataKey.CustomReferer.getIdentifier());
            Boolean boolMo13969g11 = view.mo13969g(DataKey.BlockLocation.getIdentifier());
            Boolean boolMo13969g12 = view.mo13969g(DataKey.BlockPushApi.getIdentifier());
            Boolean boolMo13969g13 = view.mo13969g(DataKey.BlockWebRtc.getIdentifier());
            Boolean boolMo13969g14 = view.mo13969g(DataKey.DisableThirdPartyRequestsAuthorization.getIdentifier());
            Boolean boolMo13969g15 = view.mo13969g(DataKey.DisableCacheForThirdPartyRequests.getIdentifier());
            Boolean boolMo13969g16 = view.mo13969g(DataKey.RemoveXClientDataHeader.getIdentifier());
            Boolean boolMo13969g17 = view.mo13969g(DataKey.ProtectFromDpi.getIdentifier());
            Boolean boolMo13969g18 = view.mo13969g(DataKey.ClientHelloSplitFragmentEnabled.getIdentifier());
            Integer numMo13964b3 = view.mo13964b(DataKey.ClientHelloSplitFragmentSize.getIdentifier());
            String strMo13978p4 = view.mo13978p(DataKey.ClientHelloSplitStrategy.getIdentifier());
            if (strMo13978p4 != null) {
                switch (strMo13978p4) {
                    case "SniEnd":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.SniEnd;
                        break;
                    case "SniMiddle":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.SniMiddle;
                        break;
                    case "SniRandom":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.SniRandom;
                        break;
                    case "Fixed":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.Fixed;
                        break;
                    case "SniStart":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.SniStart;
                        break;
                    case "TcpFixed":
                        clientHelloSplitStrategy = ClientHelloSplitStrategy.TcpFixed;
                        break;
                    default:
                        clientHelloSplitStrategy = null;
                        break;
                }
            } else {
                clientHelloSplitStrategy = null;
            }
            Boolean boolMo13969g19 = view.mo13969g(DataKey.HttpSplitFragmentEnabled.getIdentifier());
            Integer numMo13964b4 = view.mo13964b(DataKey.HttpSplitFragmentSize.getIdentifier());
            Integer numMo13964b5 = view.mo13964b(DataKey.SplitDelayMs.getIdentifier());
            Boolean boolMo13969g20 = view.mo13969g(DataKey.HttpSpaceJuggling.getIdentifier());
            Boolean boolMo13969g21 = view.mo13969g(DataKey.IncreaseFirstPacketSize.getIdentifier());
            Boolean boolMo13969g22 = view.mo13969g(DataKey.SendDoNotTrackSignals.getIdentifier());
            Boolean boolMo13969g23 = view.mo13969g(DataKey.HideSearchQuery.getIdentifier());
            Boolean boolMo13969g24 = view.mo13969g(DataKey.WriteHar.getIdentifier());
            String identifier = DataKey.AdBlockingPermissionsList.getIdentifier();
            PrimitiveValueMapDeserializer.Companion companion = PrimitiveValueMapDeserializer.INSTANCE;
            ClientHelloSplitStrategy clientHelloSplitStrategy2 = clientHelloSplitStrategy;
            Map map = (Map) view.mo13979q(identifier, companion.m15535a());
            Map map2 = (Map) view.mo13979q(DataKey.TrafficFilteringPermissionsList.getIdentifier(), companion.m15535a());
            Boolean boolMo13969g25 = view.mo13969g(DataKey.UserFiltersEnabled.getIdentifier());
            List listMo13975m = view.mo13975m(DataKey.AllUserRules.getIdentifier(), C10993a.f10613e);
            List listM28211i0 = listMo13975m != null ? _Collections.m28211i0(listMo13975m) : null;
            List listMo13975m2 = view.mo13975m(DataKey.DisabledUserRules.getIdentifier(), b.f10614e);
            return new FilteringSettingsImpExData(boolMo13969g, boolMo13969g2, boolMo13969g3, boolMo13969g4, boolMo13969g5, boolMo13969g6, numMo13964b, boolMo13969g7, numMo13964b2, boolMo13969g8, strMo13978p, boolMo13969g9, strMo13978p2, boolMo13969g10, strMo13978p3, boolMo13969g11, boolMo13969g12, boolMo13969g13, boolMo13969g14, boolMo13969g15, boolMo13969g16, boolMo13969g17, boolMo13969g18, numMo13964b3, clientHelloSplitStrategy2, boolMo13969g19, numMo13964b4, numMo13964b5, boolMo13969g20, boolMo13969g21, boolMo13969g22, boolMo13969g23, boolMo13969g24, map, map2, boolMo13969g25, listM28211i0, listMo13975m2 != null ? _Collections.m28211i0(listMo13975m2) : null, view.mo13969g(DataKey.AllowListEnabled.getIdentifier()), view.mo13978p(DataKey.AllAllowListRules.getIdentifier()), view.mo13978p(DataKey.DisabledAllowListRules.getIdentifier()), null, null);
        }

        /* JADX INFO: renamed from: c */
        public final FilteringSettingsImpExData m12076c() {
            return new FilteringSettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: V.c$b */
    /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "nestedView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f10615e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map<String, Boolean> map) {
            super(1);
            this.f10615e = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m12079a(SerializedJsonView nestedView) {
            Intrinsics3.m34267g(nestedView, "nestedView");
            for (Map.Entry<String, Boolean> entry : this.f10615e.entrySet()) {
                nestedView.mo14007o(entry.getKey(), entry.getValue());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m12079a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V.c$c */
    /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/b;", "nestedView", "Le7/E;", "a", "(Lc4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SerializedJsonView, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, Boolean> f10616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Map<String, Boolean> map) {
            super(1);
            this.f10616e = map;
        }

        /* JADX INFO: renamed from: a */
        public final void m12080a(SerializedJsonView nestedView) {
            Intrinsics3.m34267g(nestedView, "nestedView");
            for (Map.Entry<String, Boolean> entry : this.f10616e.entrySet()) {
                nestedView.mo14007o(entry.getKey(), entry.getValue());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SerializedJsonView serializedJsonView) {
            m12080a(serializedJsonView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V.c$d */
    /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final d f10617e = new d();

        public d() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12081a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m12081a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V.c$e */
    /* JADX INFO: compiled from: FilteringSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "", "item", "Le7/E;", "a", "(Lc4/b;Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<SerializedJsonView, String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f10618e = new e();

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m12082a(SerializedJsonView arrayView, String item) {
            Intrinsics3.m34267g(arrayView, "arrayView");
            Intrinsics3.m34267g(item, "item");
            arrayView.mo13999g(item);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, String str) {
            m12082a(serializedJsonView, str);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilteringSettingsImpExData(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num, Boolean bool7, Integer num2, Boolean bool8, String str, Boolean bool9, String str2, Boolean bool10, String str3, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, Boolean bool15, Boolean bool16, Boolean bool17, Boolean bool18, Integer num3, ClientHelloSplitStrategy clientHelloSplitStrategy, Boolean bool19, Integer num4, Integer num5, Boolean bool20, Boolean bool21, Boolean bool22, Boolean bool23, Boolean bool24, Map<String, Boolean> map, Map<String, Boolean> map2, Boolean bool25, List<String> list, List<String> list2, Boolean bool26, String str4, String str5, List<? extends Tuples<? extends FilterWithMeta, String>> list3, List<? extends FilterWithMeta> list4) {
        this.adBlockingEnabled = bool;
        this.annoyancesBlockingEnabled = bool2;
        this.browsingSecurityEnabled = bool3;
        this.languageSpecificAdBlockingEnabled = bool4;
        this.stealthModeEnabled = bool5;
        this.selfDestructingFirstPartyCookie = bool6;
        this.firstPartyCookieValue = num;
        this.selfDestructingThirdPartyCookie = bool7;
        this.thirdPartyCookieValue = num2;
        this.hideUserAgent = bool8;
        this.customUserAgent = str;
        this.hideIpAddress = bool9;
        this.customIpAddress = str2;
        this.hideRefererFromThirdParties = bool10;
        this.customReferer = str3;
        this.blockLocation = bool11;
        this.blockPushApi = bool12;
        this.blockWebRtc = bool13;
        this.disableThirdPartyRequestsAuthorization = bool14;
        this.disableCacheForThirdPartyRequests = bool15;
        this.removeXClientDataHeader = bool16;
        this.protectFromDpi = bool17;
        this.clientHelloSplitFragmentEnabled = bool18;
        this.clientHelloSplitFragmentSize = num3;
        this.clientHelloSplitStrategy = clientHelloSplitStrategy;
        this.httpSplitFragmentEnabled = bool19;
        this.httpSplitFragmentSize = num4;
        this.splitDelayMs = num5;
        this.httpSpaceJuggling = bool20;
        this.increaseFirstPacketSize = bool21;
        this.sendDoNotTrackSignals = bool22;
        this.hideSearchQuery = bool23;
        this.writeHar = bool24;
        this.blockAdsPermissions = map;
        this.trafficFilteringPermissions = map2;
        this.userFiltersEnabled = bool25;
        this.allUserRules = list;
        this.disabledUserRules = list2;
        this.allowListEnabled = bool26;
        this.allAllowListRules = str4;
        this.disabledAllowListRules = str5;
        this.filtersWithPaths = list3;
        this.annoyancesAndSocialFilters = list4;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Boolean getHideRefererFromThirdParties() {
        return this.hideRefererFromThirdParties;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Boolean getHideSearchQuery() {
        return this.hideSearchQuery;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Boolean getHideUserAgent() {
        return this.hideUserAgent;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Boolean getHttpSpaceJuggling() {
        return this.httpSpaceJuggling;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final Boolean getHttpSplitFragmentEnabled() {
        return this.httpSplitFragmentEnabled;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final Integer getHttpSplitFragmentSize() {
        return this.httpSplitFragmentSize;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final Boolean getIncreaseFirstPacketSize() {
        return this.increaseFirstPacketSize;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final Boolean getLanguageSpecificAdBlockingEnabled() {
        return this.languageSpecificAdBlockingEnabled;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final Boolean getProtectFromDpi() {
        return this.protectFromDpi;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final Boolean getRemoveXClientDataHeader() {
        return this.removeXClientDataHeader;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final Boolean getSelfDestructingFirstPartyCookie() {
        return this.selfDestructingFirstPartyCookie;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Boolean getSelfDestructingThirdPartyCookie() {
        return this.selfDestructingThirdPartyCookie;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final Boolean getSendDoNotTrackSignals() {
        return this.sendDoNotTrackSignals;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final Integer getSplitDelayMs() {
        return this.splitDelayMs;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final Boolean getStealthModeEnabled() {
        return this.stealthModeEnabled;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final Integer getThirdPartyCookieValue() {
        return this.thirdPartyCookieValue;
    }

    /* JADX INFO: renamed from: Q */
    public final Map<String, Boolean> m12047Q() {
        return this.trafficFilteringPermissions;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final Boolean getUserFiltersEnabled() {
        return this.userFiltersEnabled;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final Boolean getWriteHar() {
        return this.writeHar;
    }

    /* JADX INFO: renamed from: a */
    public final FilteringSettingsImpExData m12050a(Boolean adBlockingEnabled, Boolean annoyancesBlockingEnabled, Boolean browsingSecurityEnabled, Boolean languageSpecificAdBlockingEnabled, Boolean stealthModeEnabled, Boolean selfDestructingFirstPartyCookie, Integer firstPartyCookieValue, Boolean selfDestructingThirdPartyCookie, Integer thirdPartyCookieValue, Boolean hideUserAgent, String customUserAgent, Boolean hideIpAddress, String customIpAddress, Boolean hideRefererFromThirdParties, String customReferer, Boolean blockLocation, Boolean blockPushApi, Boolean blockWebRtc, Boolean disableThirdPartyRequestsAuthorization, Boolean disableCacheForThirdPartyRequests, Boolean removeXClientDataHeader, Boolean protectFromDpi, Boolean clientHelloSplitFragmentEnabled, Integer clientHelloSplitFragmentSize, ClientHelloSplitStrategy clientHelloSplitStrategy, Boolean httpSplitFragmentEnabled, Integer httpSplitFragmentSize, Integer splitDelayMs, Boolean httpSpaceJuggling, Boolean increaseFirstPacketSize, Boolean sendDoNotTrackSignals, Boolean hideSearchQuery, Boolean writeHar, Map<String, Boolean> blockAdsPermissions, Map<String, Boolean> trafficFilteringPermissions, Boolean userFiltersEnabled, List<String> allUserRules, List<String> disabledUserRules, Boolean allowListEnabled, String allAllowListRules, String disabledAllowListRules, List<? extends Tuples<? extends FilterWithMeta, String>> filtersWithPaths, List<? extends FilterWithMeta> annoyancesAndSocialFilters) {
        return new FilteringSettingsImpExData(adBlockingEnabled, annoyancesBlockingEnabled, browsingSecurityEnabled, languageSpecificAdBlockingEnabled, stealthModeEnabled, selfDestructingFirstPartyCookie, firstPartyCookieValue, selfDestructingThirdPartyCookie, thirdPartyCookieValue, hideUserAgent, customUserAgent, hideIpAddress, customIpAddress, hideRefererFromThirdParties, customReferer, blockLocation, blockPushApi, blockWebRtc, disableThirdPartyRequestsAuthorization, disableCacheForThirdPartyRequests, removeXClientDataHeader, protectFromDpi, clientHelloSplitFragmentEnabled, clientHelloSplitFragmentSize, clientHelloSplitStrategy, httpSplitFragmentEnabled, httpSplitFragmentSize, splitDelayMs, httpSpaceJuggling, increaseFirstPacketSize, sendDoNotTrackSignals, hideSearchQuery, writeHar, blockAdsPermissions, trafficFilteringPermissions, userFiltersEnabled, allUserRules, disabledUserRules, allowListEnabled, allAllowListRules, disabledAllowListRules, filtersWithPaths, annoyancesAndSocialFilters);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getAdBlockingEnabled() {
        return this.adBlockingEnabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAllAllowListRules() {
        return this.allAllowListRules;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m12053e() {
        return this.allUserRules;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilteringSettingsImpExData)) {
            return false;
        }
        FilteringSettingsImpExData filteringSettingsImpExData = (FilteringSettingsImpExData) other;
        return Intrinsics3.m34262b(this.adBlockingEnabled, filteringSettingsImpExData.adBlockingEnabled) && Intrinsics3.m34262b(this.annoyancesBlockingEnabled, filteringSettingsImpExData.annoyancesBlockingEnabled) && Intrinsics3.m34262b(this.browsingSecurityEnabled, filteringSettingsImpExData.browsingSecurityEnabled) && Intrinsics3.m34262b(this.languageSpecificAdBlockingEnabled, filteringSettingsImpExData.languageSpecificAdBlockingEnabled) && Intrinsics3.m34262b(this.stealthModeEnabled, filteringSettingsImpExData.stealthModeEnabled) && Intrinsics3.m34262b(this.selfDestructingFirstPartyCookie, filteringSettingsImpExData.selfDestructingFirstPartyCookie) && Intrinsics3.m34262b(this.firstPartyCookieValue, filteringSettingsImpExData.firstPartyCookieValue) && Intrinsics3.m34262b(this.selfDestructingThirdPartyCookie, filteringSettingsImpExData.selfDestructingThirdPartyCookie) && Intrinsics3.m34262b(this.thirdPartyCookieValue, filteringSettingsImpExData.thirdPartyCookieValue) && Intrinsics3.m34262b(this.hideUserAgent, filteringSettingsImpExData.hideUserAgent) && Intrinsics3.m34262b(this.customUserAgent, filteringSettingsImpExData.customUserAgent) && Intrinsics3.m34262b(this.hideIpAddress, filteringSettingsImpExData.hideIpAddress) && Intrinsics3.m34262b(this.customIpAddress, filteringSettingsImpExData.customIpAddress) && Intrinsics3.m34262b(this.hideRefererFromThirdParties, filteringSettingsImpExData.hideRefererFromThirdParties) && Intrinsics3.m34262b(this.customReferer, filteringSettingsImpExData.customReferer) && Intrinsics3.m34262b(this.blockLocation, filteringSettingsImpExData.blockLocation) && Intrinsics3.m34262b(this.blockPushApi, filteringSettingsImpExData.blockPushApi) && Intrinsics3.m34262b(this.blockWebRtc, filteringSettingsImpExData.blockWebRtc) && Intrinsics3.m34262b(this.disableThirdPartyRequestsAuthorization, filteringSettingsImpExData.disableThirdPartyRequestsAuthorization) && Intrinsics3.m34262b(this.disableCacheForThirdPartyRequests, filteringSettingsImpExData.disableCacheForThirdPartyRequests) && Intrinsics3.m34262b(this.removeXClientDataHeader, filteringSettingsImpExData.removeXClientDataHeader) && Intrinsics3.m34262b(this.protectFromDpi, filteringSettingsImpExData.protectFromDpi) && Intrinsics3.m34262b(this.clientHelloSplitFragmentEnabled, filteringSettingsImpExData.clientHelloSplitFragmentEnabled) && Intrinsics3.m34262b(this.clientHelloSplitFragmentSize, filteringSettingsImpExData.clientHelloSplitFragmentSize) && this.clientHelloSplitStrategy == filteringSettingsImpExData.clientHelloSplitStrategy && Intrinsics3.m34262b(this.httpSplitFragmentEnabled, filteringSettingsImpExData.httpSplitFragmentEnabled) && Intrinsics3.m34262b(this.httpSplitFragmentSize, filteringSettingsImpExData.httpSplitFragmentSize) && Intrinsics3.m34262b(this.splitDelayMs, filteringSettingsImpExData.splitDelayMs) && Intrinsics3.m34262b(this.httpSpaceJuggling, filteringSettingsImpExData.httpSpaceJuggling) && Intrinsics3.m34262b(this.increaseFirstPacketSize, filteringSettingsImpExData.increaseFirstPacketSize) && Intrinsics3.m34262b(this.sendDoNotTrackSignals, filteringSettingsImpExData.sendDoNotTrackSignals) && Intrinsics3.m34262b(this.hideSearchQuery, filteringSettingsImpExData.hideSearchQuery) && Intrinsics3.m34262b(this.writeHar, filteringSettingsImpExData.writeHar) && Intrinsics3.m34262b(this.blockAdsPermissions, filteringSettingsImpExData.blockAdsPermissions) && Intrinsics3.m34262b(this.trafficFilteringPermissions, filteringSettingsImpExData.trafficFilteringPermissions) && Intrinsics3.m34262b(this.userFiltersEnabled, filteringSettingsImpExData.userFiltersEnabled) && Intrinsics3.m34262b(this.allUserRules, filteringSettingsImpExData.allUserRules) && Intrinsics3.m34262b(this.disabledUserRules, filteringSettingsImpExData.disabledUserRules) && Intrinsics3.m34262b(this.allowListEnabled, filteringSettingsImpExData.allowListEnabled) && Intrinsics3.m34262b(this.allAllowListRules, filteringSettingsImpExData.allAllowListRules) && Intrinsics3.m34262b(this.disabledAllowListRules, filteringSettingsImpExData.disabledAllowListRules) && Intrinsics3.m34262b(this.filtersWithPaths, filteringSettingsImpExData.filtersWithPaths) && Intrinsics3.m34262b(this.annoyancesAndSocialFilters, filteringSettingsImpExData.annoyancesAndSocialFilters);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getAllowListEnabled() {
        return this.allowListEnabled;
    }

    /* JADX INFO: renamed from: g */
    public final List<FilterWithMeta> m12055g() {
        return this.annoyancesAndSocialFilters;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getAnnoyancesBlockingEnabled() {
        return this.annoyancesBlockingEnabled;
    }

    public int hashCode() {
        Boolean bool = this.adBlockingEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.annoyancesBlockingEnabled;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.browsingSecurityEnabled;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.languageSpecificAdBlockingEnabled;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.stealthModeEnabled;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.selfDestructingFirstPartyCookie;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Integer num = this.firstPartyCookieValue;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool7 = this.selfDestructingThirdPartyCookie;
        int iHashCode8 = (iHashCode7 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Integer num2 = this.thirdPartyCookieValue;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool8 = this.hideUserAgent;
        int iHashCode10 = (iHashCode9 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str = this.customUserAgent;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool9 = this.hideIpAddress;
        int iHashCode12 = (iHashCode11 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str2 = this.customIpAddress;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool10 = this.hideRefererFromThirdParties;
        int iHashCode14 = (iHashCode13 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        String str3 = this.customReferer;
        int iHashCode15 = (iHashCode14 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool11 = this.blockLocation;
        int iHashCode16 = (iHashCode15 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.blockPushApi;
        int iHashCode17 = (iHashCode16 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.blockWebRtc;
        int iHashCode18 = (iHashCode17 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        Boolean bool14 = this.disableThirdPartyRequestsAuthorization;
        int iHashCode19 = (iHashCode18 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
        Boolean bool15 = this.disableCacheForThirdPartyRequests;
        int iHashCode20 = (iHashCode19 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
        Boolean bool16 = this.removeXClientDataHeader;
        int iHashCode21 = (iHashCode20 + (bool16 == null ? 0 : bool16.hashCode())) * 31;
        Boolean bool17 = this.protectFromDpi;
        int iHashCode22 = (iHashCode21 + (bool17 == null ? 0 : bool17.hashCode())) * 31;
        Boolean bool18 = this.clientHelloSplitFragmentEnabled;
        int iHashCode23 = (iHashCode22 + (bool18 == null ? 0 : bool18.hashCode())) * 31;
        Integer num3 = this.clientHelloSplitFragmentSize;
        int iHashCode24 = (iHashCode23 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ClientHelloSplitStrategy clientHelloSplitStrategy = this.clientHelloSplitStrategy;
        int iHashCode25 = (iHashCode24 + (clientHelloSplitStrategy == null ? 0 : clientHelloSplitStrategy.hashCode())) * 31;
        Boolean bool19 = this.httpSplitFragmentEnabled;
        int iHashCode26 = (iHashCode25 + (bool19 == null ? 0 : bool19.hashCode())) * 31;
        Integer num4 = this.httpSplitFragmentSize;
        int iHashCode27 = (iHashCode26 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.splitDelayMs;
        int iHashCode28 = (iHashCode27 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Boolean bool20 = this.httpSpaceJuggling;
        int iHashCode29 = (iHashCode28 + (bool20 == null ? 0 : bool20.hashCode())) * 31;
        Boolean bool21 = this.increaseFirstPacketSize;
        int iHashCode30 = (iHashCode29 + (bool21 == null ? 0 : bool21.hashCode())) * 31;
        Boolean bool22 = this.sendDoNotTrackSignals;
        int iHashCode31 = (iHashCode30 + (bool22 == null ? 0 : bool22.hashCode())) * 31;
        Boolean bool23 = this.hideSearchQuery;
        int iHashCode32 = (iHashCode31 + (bool23 == null ? 0 : bool23.hashCode())) * 31;
        Boolean bool24 = this.writeHar;
        int iHashCode33 = (iHashCode32 + (bool24 == null ? 0 : bool24.hashCode())) * 31;
        Map<String, Boolean> map = this.blockAdsPermissions;
        int iHashCode34 = (iHashCode33 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Boolean> map2 = this.trafficFilteringPermissions;
        int iHashCode35 = (iHashCode34 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Boolean bool25 = this.userFiltersEnabled;
        int iHashCode36 = (iHashCode35 + (bool25 == null ? 0 : bool25.hashCode())) * 31;
        List<String> list = this.allUserRules;
        int iHashCode37 = (iHashCode36 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.disabledUserRules;
        int iHashCode38 = (iHashCode37 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool26 = this.allowListEnabled;
        int iHashCode39 = (iHashCode38 + (bool26 == null ? 0 : bool26.hashCode())) * 31;
        String str4 = this.allAllowListRules;
        int iHashCode40 = (iHashCode39 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disabledAllowListRules;
        int iHashCode41 = (iHashCode40 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Tuples<FilterWithMeta, String>> list3 = this.filtersWithPaths;
        int iHashCode42 = (iHashCode41 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<FilterWithMeta> list4 = this.annoyancesAndSocialFilters;
        return iHashCode42 + (list4 != null ? list4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final Map<String, Boolean> m12057i() {
        return this.blockAdsPermissions;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getBlockLocation() {
        return this.blockLocation;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getBlockPushApi() {
        return this.blockPushApi;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getBlockWebRtc() {
        return this.blockWebRtc;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getBrowsingSecurityEnabled() {
        return this.browsingSecurityEnabled;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getClientHelloSplitFragmentEnabled() {
        return this.clientHelloSplitFragmentEnabled;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Integer getClientHelloSplitFragmentSize() {
        return this.clientHelloSplitFragmentSize;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ClientHelloSplitStrategy getClientHelloSplitStrategy() {
        return this.clientHelloSplitStrategy;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getCustomIpAddress() {
        return this.customIpAddress;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getCustomReferer() {
        return this.customReferer;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getCustomUserAgent() {
        return this.customUserAgent;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.AdBlockingEnabled.getIdentifier(), this.adBlockingEnabled);
        view.mo14007o(DataKey.AnnoyancesBlockingEnabled.getIdentifier(), this.annoyancesBlockingEnabled);
        view.mo14007o(DataKey.BrowsingSecurityEnabled.getIdentifier(), this.browsingSecurityEnabled);
        view.mo14007o(DataKey.LanguageSpecificAdBlockingEnabled.getIdentifier(), this.languageSpecificAdBlockingEnabled);
        view.mo14007o(DataKey.StealthModeEnabled.getIdentifier(), this.stealthModeEnabled);
        view.mo14007o(DataKey.SelfDestructingFirstPartyCookie.getIdentifier(), this.selfDestructingFirstPartyCookie);
        view.mo14002j(DataKey.FirstPartyCookieValue.getIdentifier(), this.firstPartyCookieValue);
        view.mo14007o(DataKey.SelfDestructingThirdPartyCookie.getIdentifier(), this.selfDestructingThirdPartyCookie);
        view.mo14002j(DataKey.ThirdPartyCookieValue.getIdentifier(), this.thirdPartyCookieValue);
        view.mo14007o(DataKey.HideUserAgent.getIdentifier(), this.hideUserAgent);
        view.mo13997e(DataKey.CustomUserAgent.getIdentifier(), this.customUserAgent);
        view.mo14007o(DataKey.HideIpAddress.getIdentifier(), this.hideIpAddress);
        view.mo13997e(DataKey.CustomIpAddress.getIdentifier(), this.customIpAddress);
        view.mo14007o(DataKey.HideRefererFromThirdParties.getIdentifier(), this.hideRefererFromThirdParties);
        view.mo13997e(DataKey.CustomReferer.getIdentifier(), this.customReferer);
        view.mo14007o(DataKey.BlockLocation.getIdentifier(), this.blockLocation);
        view.mo14007o(DataKey.BlockPushApi.getIdentifier(), this.blockPushApi);
        view.mo14007o(DataKey.BlockWebRtc.getIdentifier(), this.blockWebRtc);
        view.mo14007o(DataKey.DisableThirdPartyRequestsAuthorization.getIdentifier(), this.disableThirdPartyRequestsAuthorization);
        view.mo14007o(DataKey.DisableCacheForThirdPartyRequests.getIdentifier(), this.disableCacheForThirdPartyRequests);
        view.mo14007o(DataKey.RemoveXClientDataHeader.getIdentifier(), this.removeXClientDataHeader);
        view.mo14007o(DataKey.ProtectFromDpi.getIdentifier(), this.protectFromDpi);
        view.mo14007o(DataKey.ClientHelloSplitFragmentEnabled.getIdentifier(), this.clientHelloSplitFragmentEnabled);
        view.mo14002j(DataKey.ClientHelloSplitFragmentSize.getIdentifier(), this.clientHelloSplitFragmentSize);
        String identifier = DataKey.ClientHelloSplitStrategy.getIdentifier();
        ClientHelloSplitStrategy clientHelloSplitStrategy = this.clientHelloSplitStrategy;
        view.mo13997e(identifier, clientHelloSplitStrategy != null ? clientHelloSplitStrategy.name() : null);
        view.mo14007o(DataKey.HttpSplitFragmentEnabled.getIdentifier(), this.httpSplitFragmentEnabled);
        view.mo14002j(DataKey.HttpSplitFragmentSize.getIdentifier(), this.httpSplitFragmentSize);
        view.mo14002j(DataKey.SplitDelayMs.getIdentifier(), this.splitDelayMs);
        view.mo14007o(DataKey.HttpSpaceJuggling.getIdentifier(), this.httpSpaceJuggling);
        view.mo14007o(DataKey.IncreaseFirstPacketSize.getIdentifier(), this.increaseFirstPacketSize);
        view.mo14007o(DataKey.SendDoNotTrackSignals.getIdentifier(), this.sendDoNotTrackSignals);
        view.mo14007o(DataKey.HideSearchQuery.getIdentifier(), this.hideSearchQuery);
        view.mo14007o(DataKey.WriteHar.getIdentifier(), this.writeHar);
        view.mo14007o(DataKey.UserFiltersEnabled.getIdentifier(), this.userFiltersEnabled);
        view.mo14007o(DataKey.AllowListEnabled.getIdentifier(), this.allowListEnabled);
        view.mo13997e(DataKey.AllAllowListRules.getIdentifier(), this.allAllowListRules);
        view.mo13997e(DataKey.DisabledAllowListRules.getIdentifier(), this.disabledAllowListRules);
        Map<String, Boolean> map = this.blockAdsPermissions;
        if (map != null) {
            view.mo13994b(DataKey.AdBlockingPermissionsList.getIdentifier(), new b(map));
        }
        Map<String, Boolean> map2 = this.trafficFilteringPermissions;
        if (map2 != null) {
            view.mo13994b(DataKey.TrafficFilteringPermissionsList.getIdentifier(), new c(map2));
        }
        List<String> list = this.allUserRules;
        if (list != null) {
            view.mo14000h(DataKey.AllUserRules.getIdentifier(), list, d.f10617e);
        }
        List<String> list2 = this.disabledUserRules;
        if (list2 != null) {
            view.mo14000h(DataKey.DisabledUserRules.getIdentifier(), list2, e.f10618e);
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getDisableCacheForThirdPartyRequests() {
        return this.disableCacheForThirdPartyRequests;
    }

    public String toString() {
        return "FilteringSettingsImpExData(adBlockingEnabled=" + this.adBlockingEnabled + ", annoyancesBlockingEnabled=" + this.annoyancesBlockingEnabled + ", browsingSecurityEnabled=" + this.browsingSecurityEnabled + ", languageSpecificAdBlockingEnabled=" + this.languageSpecificAdBlockingEnabled + ", stealthModeEnabled=" + this.stealthModeEnabled + ", selfDestructingFirstPartyCookie=" + this.selfDestructingFirstPartyCookie + ", firstPartyCookieValue=" + this.firstPartyCookieValue + ", selfDestructingThirdPartyCookie=" + this.selfDestructingThirdPartyCookie + ", thirdPartyCookieValue=" + this.thirdPartyCookieValue + ", hideUserAgent=" + this.hideUserAgent + ", customUserAgent=" + this.customUserAgent + ", hideIpAddress=" + this.hideIpAddress + ", customIpAddress=" + this.customIpAddress + ", hideRefererFromThirdParties=" + this.hideRefererFromThirdParties + ", customReferer=" + this.customReferer + ", blockLocation=" + this.blockLocation + ", blockPushApi=" + this.blockPushApi + ", blockWebRtc=" + this.blockWebRtc + ", disableThirdPartyRequestsAuthorization=" + this.disableThirdPartyRequestsAuthorization + ", disableCacheForThirdPartyRequests=" + this.disableCacheForThirdPartyRequests + ", removeXClientDataHeader=" + this.removeXClientDataHeader + ", protectFromDpi=" + this.protectFromDpi + ", clientHelloSplitFragmentEnabled=" + this.clientHelloSplitFragmentEnabled + ", clientHelloSplitFragmentSize=" + this.clientHelloSplitFragmentSize + ", clientHelloSplitStrategy=" + this.clientHelloSplitStrategy + ", httpSplitFragmentEnabled=" + this.httpSplitFragmentEnabled + ", httpSplitFragmentSize=" + this.httpSplitFragmentSize + ", splitDelayMs=" + this.splitDelayMs + ", httpSpaceJuggling=" + this.httpSpaceJuggling + ", increaseFirstPacketSize=" + this.increaseFirstPacketSize + ", sendDoNotTrackSignals=" + this.sendDoNotTrackSignals + ", hideSearchQuery=" + this.hideSearchQuery + ", writeHar=" + this.writeHar + ", blockAdsPermissions=" + this.blockAdsPermissions + ", trafficFilteringPermissions=" + this.trafficFilteringPermissions + ", userFiltersEnabled=" + this.userFiltersEnabled + ", allUserRules=" + this.allUserRules + ", disabledUserRules=" + this.disabledUserRules + ", allowListEnabled=" + this.allowListEnabled + ", allAllowListRules=" + this.allAllowListRules + ", disabledAllowListRules=" + this.disabledAllowListRules + ", filtersWithPaths=" + this.filtersWithPaths + ", annoyancesAndSocialFilters=" + this.annoyancesAndSocialFilters + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Boolean getDisableThirdPartyRequestsAuthorization() {
        return this.disableThirdPartyRequestsAuthorization;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getDisabledAllowListRules() {
        return this.disabledAllowListRules;
    }

    /* JADX INFO: renamed from: w */
    public final List<String> m12071w() {
        return this.disabledUserRules;
    }

    /* JADX INFO: renamed from: x */
    public final List<Tuples<FilterWithMeta, String>> m12072x() {
        return this.filtersWithPaths;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Integer getFirstPartyCookieValue() {
        return this.firstPartyCookieValue;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Boolean getHideIpAddress() {
        return this.hideIpAddress;
    }
}
