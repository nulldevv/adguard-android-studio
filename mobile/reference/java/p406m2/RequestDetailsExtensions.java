package p406m2;

import android.content.Context;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.AppliedStealthmodeOptions;
import com.adguard.corelibs.proxy.ModifiedContentReason;
import com.adguard.corelibs.proxy.ModifiedMetaReason;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.corelibs.proxy.RequestFailedReason;
import com.adguard.dnslibs.proxy.DnsBlockingReason;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import p060G.ProxyRequestType;
import p060G.TlsConnectionDetails;
import p070H.AbstractC0712w;
import p070H.C0700k;
import p070H.C0701l;
import p070H.C0702m;
import p070H.C0703n;
import p070H.C0704o;
import p070H.C0705p;
import p070H.C0706q;
import p070H.C0707r;
import p070H.C0708s;
import p070H.C0709t;
import p139N8._Strings;
import p308d3.ResourceType;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p334f7._Arrays;
import p334f7._Collections;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m2.b, reason: use source file name */
/* JADX INFO: compiled from: RequestDetailsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\u0004*\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0012\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00110\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0006\u001a!\u0010\u0014\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00130\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0006\u001a!\u0010\u0016\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00150\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0006\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u0004*\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u0004*\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u001e0\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010\u0006\u001a!\u0010!\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020 0\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u0006\"\u0015\u0010%\u001a\u00020\"*\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m34209d2 = {"Ljava/util/EnumSet;", "Lcom/adguard/corelibs/proxy/AppliedStealthmodeOptions;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;", "LG/r;", IntegerTokenConverter.CONVERTER_KEY, "(LG/r;Landroid/content/Context;)Ljava/lang/String;", "LG/q;", "h", "(LG/q;Landroid/content/Context;)Ljava/lang/String;", "LH/w;", "", "g", "(LH/w;)I", "Ld3/a;", "f", "Lcom/adguard/corelibs/proxy/ModifiedContentReason;", "b", "Lcom/adguard/corelibs/proxy/ModifiedMetaReason;", "c", "l", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;", "j", "(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;Landroid/content/Context;)Ljava/lang/String;", "k", "(Ld3/a;Landroid/content/Context;)Ljava/lang/String;", "Lcom/adguard/corelibs/proxy/RequestBlockedReason;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/corelibs/proxy/RequestFailedReason;", "e", "", "m", "(LH/w;)Z", "globalRule", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RequestDetailsExtensions {

    /* JADX INFO: renamed from: m2.b$a */
    /* JADX INFO: compiled from: RequestDetailsExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37227a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37228b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f37229c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f37230d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f37231e;

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int[] f37232f;

        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ int[] f37233g;

        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ int[] f37234h;

        static {
            int[] iArr = new int[AppliedStealthmodeOptions.values().length];
            try {
                iArr[AppliedStealthmodeOptions.HIDING_IP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppliedStealthmodeOptions.PREVENTING_WEBRTC_IP_LEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppliedStealthmodeOptions.HIDING_REFERRER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppliedStealthmodeOptions.REMOVING_XCLIENT_DATA_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_BROWSER_LOCATION_API.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppliedStealthmodeOptions.HIDING_USER_AGENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppliedStealthmodeOptions.SENDING_DO_NOT_TRACK_SIGNALS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_BROWSER_PUSH_API.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AppliedStealthmodeOptions.DISABLING_THIRD_PARTY_CACHE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_AUTHORIZATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_FIRST_PARTY_COOKIES.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_THIRD_PARTY_COOKIES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AppliedStealthmodeOptions.ANTI_DPI.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AppliedStealthmodeOptions.NONE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_BROWSER_FLASH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AppliedStealthmodeOptions.BLOCKING_BROWSER_JAVA.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            f37227a = iArr;
            int[] iArr2 = new int[ProxyRequestType.values().length];
            try {
                iArr2[ProxyRequestType.WebRequest.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ProxyRequestType.TunnelRequest.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ProxyRequestType.Connection.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            f37228b = iArr2;
            int[] iArr3 = new int[ModifiedContentReason.values().length];
            try {
                iArr3[ModifiedContentReason.REPLACE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[ModifiedContentReason.HTML_ELEM_REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[ModifiedContentReason.COSMETIC_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[ModifiedContentReason.HLS_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[ModifiedContentReason.JSONPRUNE_RULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[ModifiedContentReason.XMLPRUNE_RULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[ModifiedContentReason.SERVICE_WORKER_INJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[ModifiedContentReason.NONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused27) {
            }
            f37229c = iArr3;
            int[] iArr4 = new int[ModifiedMetaReason.values().length];
            try {
                iArr4[ModifiedMetaReason.CSP_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[ModifiedMetaReason.COOKIE_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[ModifiedMetaReason.STEALTHMODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[ModifiedMetaReason.PARENTAL_CONTROL.ordinal()] = 4;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[ModifiedMetaReason.REMOVEHEADER_RULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[ModifiedMetaReason.REMOVEPARAM_RULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[ModifiedMetaReason.PERMISSIONS_RULE.ordinal()] = 7;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr4[ModifiedMetaReason.REFERRERPOLICY_RULE.ordinal()] = 8;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr4[ModifiedMetaReason.URLTRANSFORM_RULE.ordinal()] = 9;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr4[ModifiedMetaReason.NONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused37) {
            }
            f37230d = iArr4;
            int[] iArr5 = new int[DnsBlockingReason.values().length];
            try {
                iArr5[DnsBlockingReason.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr5[DnsBlockingReason.MOZILLA_DOH_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr5[DnsBlockingReason.DDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr5[DnsBlockingReason.IPV6.ordinal()] = 4;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr5[DnsBlockingReason.QUERY_MATCHED_BY_RULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr5[DnsBlockingReason.CNAME_MATCHED_BY_RULE.ordinal()] = 6;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr5[DnsBlockingReason.IP_MATCHED_BY_RULE.ordinal()] = 7;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr5[DnsBlockingReason.HTTPS_MATCHED_BY_RULE.ordinal()] = 8;
            } catch (NoSuchFieldError unused45) {
            }
            f37231e = iArr5;
            int[] iArr6 = new int[ResourceType.values().length];
            try {
                iArr6[ResourceType.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr6[ResourceType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr6[ResourceType.SCRIPT.ordinal()] = 3;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr6[ResourceType.STYLESHEET.ordinal()] = 4;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr6[ResourceType.OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr6[ResourceType.XML_HTTP_REQUEST.ordinal()] = 6;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr6[ResourceType.MEDIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr6[ResourceType.FONT.ordinal()] = 8;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr6[ResourceType.DOCUMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr6[ResourceType.WEBSOCKET.ordinal()] = 10;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr6[ResourceType.PING.ordinal()] = 11;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr6[ResourceType.SUBDOCUMENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr6[ResourceType.ANY.ordinal()] = 13;
            } catch (NoSuchFieldError unused58) {
            }
            f37232f = iArr6;
            int[] iArr7 = new int[RequestBlockedReason.values().length];
            try {
                iArr7[RequestBlockedReason.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr7[RequestBlockedReason.APP_REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr7[RequestBlockedReason.RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr7[RequestBlockedReason.NETWORK_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr7[RequestBlockedReason.ESTABLISHED_QUIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr7[RequestBlockedReason.HTTP3_DISABLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused64) {
            }
            f37233g = iArr7;
            int[] iArr8 = new int[RequestFailedReason.values().length];
            try {
                iArr8[RequestFailedReason.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr8[RequestFailedReason.UNKNOWN_CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr8[RequestFailedReason.CLIENT_CERT.ordinal()] = 3;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr8[RequestFailedReason.LOCAL_TLS_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr8[RequestFailedReason.REMOTE_TLS_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused69) {
            }
            f37234h = iArr8;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m34912a(EnumSet<AppliedStealthmodeOptions> enumSet, Context context) {
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        List listM28519y0 = _Arrays.m28519y0(new AppliedStealthmodeOptions[]{AppliedStealthmodeOptions.NONE});
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            if (!listM28519y0.contains(it.next())) {
                ArrayList arrayList = new ArrayList();
                Iterator<AppliedStealthmodeOptions> it2 = enumSet.iterator();
                while (it2.hasNext()) {
                    AppliedStealthmodeOptions next = it2.next();
                    switch (next == null ? -1 : a.f37227a[next.ordinal()]) {
                        case 1:
                            arrayList.add(context.getString(C7996l.f30404ry));
                            break;
                        case 2:
                            arrayList.add(context.getString(C7996l.f30318py));
                            break;
                        case 3:
                            arrayList.add(context.getString(C7996l.f30447sy));
                            break;
                        case 4:
                            arrayList.add(context.getString(C7996l.f30533uy));
                            break;
                        case 5:
                            arrayList.add(context.getString(C7996l.f30146ly));
                            break;
                        case 6:
                            arrayList.add(context.getString(C7996l.f30490ty));
                            break;
                        case 7:
                            arrayList.add(context.getString(C7996l.f30017iy));
                            break;
                        case 8:
                            arrayList.add(context.getString(C7996l.f30189my));
                            break;
                        case 9:
                            arrayList.add(context.getString(C7996l.f30361qy));
                            break;
                        case 10:
                            arrayList.add(context.getString(C7996l.f30232ny));
                            break;
                        case 11:
                            arrayList.add(context.getString(C7996l.f30103ky));
                            break;
                        case 12:
                            arrayList.add(context.getString(C7996l.f30275oy));
                            break;
                        case 13:
                            arrayList.add(context.getString(C7996l.f30060jy));
                            break;
                    }
                }
                ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    return _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m34913b(EnumSet<ModifiedContentReason> enumSet, Context context) {
        String string;
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        List listM28519y0 = _Arrays.m28519y0(new ModifiedContentReason[]{ModifiedContentReason.NONE});
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            if (!listM28519y0.contains(it.next())) {
                ArrayList arrayList = new ArrayList(enumSet.size());
                Iterator<ModifiedContentReason> it2 = enumSet.iterator();
                while (it2.hasNext()) {
                    ModifiedContentReason next = it2.next();
                    switch (next == null ? -1 : a.f37229c[next.ordinal()]) {
                        case -1:
                        case 8:
                            continue;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            string = context.getString(C7996l.f30704yx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 2:
                            string = context.getString(C7996l.f30403rx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 3:
                            string = context.getString(C7996l.f30274ox);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 4:
                            string = context.getString(C7996l.f30360qx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 5:
                            string = context.getString(C7996l.f30446sx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 6:
                            string = context.getString(C7996l.f28661Cx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 7:
                            string = context.getString(C7996l.f30747zx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                    }
                    arrayList.add(string);
                }
                ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    return _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final String m34914c(EnumSet<ModifiedMetaReason> enumSet, Context context) {
        String string;
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        List listM28519y0 = _Arrays.m28519y0(new ModifiedMetaReason[]{ModifiedMetaReason.NONE});
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            if (!listM28519y0.contains(it.next())) {
                ArrayList arrayList = new ArrayList(enumSet.size());
                Iterator<ModifiedMetaReason> it2 = enumSet.iterator();
                while (it2.hasNext()) {
                    ModifiedMetaReason next = it2.next();
                    switch (next == null ? -1 : a.f37230d[next.ordinal()]) {
                        case -1:
                        case 10:
                            continue;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 1:
                            string = context.getString(C7996l.f30317px);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 2:
                            string = context.getString(C7996l.f30231nx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 3:
                            string = context.getString(C7996l.f28575Ax);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 4:
                            string = context.getString(C7996l.f30489tx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 5:
                            string = context.getString(C7996l.f30618wx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 6:
                            string = context.getString(C7996l.f30661xx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 7:
                            string = context.getString(C7996l.f30532ux);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 8:
                            string = context.getString(C7996l.f30575vx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                        case 9:
                            string = context.getString(C7996l.f28618Bx);
                            Intrinsics3.m34266f(string, "getString(...)");
                            break;
                    }
                    arrayList.add(string);
                }
                ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    return _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final String m34915d(EnumSet<RequestBlockedReason> enumSet, Context context) {
        String string;
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        List listM28519y0 = _Arrays.m28519y0(new RequestBlockedReason[]{RequestBlockedReason.NONE});
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            if (!listM28519y0.contains(it.next())) {
                ArrayList arrayList = new ArrayList();
                for (RequestBlockedReason requestBlockedReason : enumSet) {
                    switch (requestBlockedReason == null ? -1 : a.f37233g[requestBlockedReason.ordinal()]) {
                        case -1:
                        case 1:
                        case 2:
                            string = null;
                            break;
                        case 0:
                        default:
                            throw new NoWhenBranchMatchedException();
                        case 3:
                            string = context.getString(C7996l.f29041Lv);
                            break;
                        case 4:
                            string = context.getString(C7996l.f28999Kv);
                            break;
                        case 5:
                            string = context.getString(C7996l.f28915Iv);
                            break;
                        case 6:
                            string = context.getString(C7996l.f28957Jv);
                            break;
                    }
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    return _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final String m34916e(EnumSet<RequestFailedReason> enumSet, Context context) {
        String string;
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        List listM28519y0 = _Arrays.m28519y0(new RequestFailedReason[]{RequestFailedReason.NONE});
        Iterator<T> it = enumSet.iterator();
        while (it.hasNext()) {
            if (!listM28519y0.contains(it.next())) {
                ArrayList arrayList = new ArrayList();
                for (RequestFailedReason requestFailedReason : enumSet) {
                    int i10 = requestFailedReason == null ? -1 : a.f37234h[requestFailedReason.ordinal()];
                    if (i10 == -1 || i10 == 1) {
                        string = null;
                    } else if (i10 == 2) {
                        string = context.getString(C7996l.f28832Gw);
                    } else if (i10 == 3) {
                        string = context.getString(C7996l.f28703Dw);
                    } else if (i10 == 4) {
                        string = context.getString(C7996l.f28746Ew);
                    } else {
                        if (i10 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        string = context.getString(C7996l.f28789Fw);
                    }
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                ArrayList arrayList2 = arrayList.isEmpty() ^ true ? arrayList : null;
                if (arrayList2 != null) {
                    return _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final String m34917f(EnumSet<ResourceType> enumSet, Context context) {
        Intrinsics3.m34267g(enumSet, "<this>");
        Intrinsics3.m34267g(context, "context");
        ArrayList arrayList = new ArrayList();
        for (ResourceType resourceType : enumSet) {
            Intrinsics3.m34264d(resourceType);
            String strM34922k = m34922k(resourceType, context);
            if (strM34922k != null) {
                arrayList.add(strM34922k);
            }
        }
        List list = (List) CollectionExtensions.m39815b(arrayList);
        if (list != null) {
            return _Collections.m28223u0(list, "\n", null, null, 0, null, null, 62, null);
        }
        return null;
    }

    @StringRes
    /* JADX INFO: renamed from: g */
    public static final int m34918g(AbstractC0712w abstractC0712w) {
        Intrinsics3.m34267g(abstractC0712w, "<this>");
        if (abstractC0712w instanceof C0700k) {
            return C7996l.f29378Tw;
        }
        if (abstractC0712w instanceof C0701l) {
            return C7996l.f29420Uw;
        }
        if (abstractC0712w instanceof C0703n) {
            return C7996l.f29504Ww;
        }
        if (abstractC0712w instanceof C0704o) {
            return C7996l.f29546Xw;
        }
        if (abstractC0712w instanceof C0705p) {
            return C7996l.f29588Yw;
        }
        if (abstractC0712w instanceof C0706q) {
            return C7996l.f29630Zw;
        }
        if (abstractC0712w instanceof C0708s) {
            return C7996l.f29717bx;
        }
        if (abstractC0712w instanceof C0709t) {
            return C7996l.f29759cx;
        }
        if (abstractC0712w instanceof C0702m) {
            return C7996l.f29462Vw;
        }
        if (abstractC0712w instanceof C0707r) {
            return C7996l.f29674ax;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public static final String m34919h(ProxyRequestType proxyRequestType, Context context) {
        int i10;
        Intrinsics3.m34267g(proxyRequestType, "<this>");
        Intrinsics3.m34267g(context, "context");
        int i11 = a.f37228b[proxyRequestType.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f28617Bw;
        } else if (i11 == 2) {
            i10 = C7996l.f28574Aw;
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f30617ww;
        }
        String string = context.getString(i10);
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: i */
    public static final String m34920i(TlsConnectionDetails tlsConnectionDetails, Context context) {
        Intrinsics3.m34267g(tlsConnectionDetails, "<this>");
        Intrinsics3.m34267g(context, "context");
        StringBuilder sb = new StringBuilder();
        sb.append(context.getString(C7996l.f28576Ay, tlsConnectionDetails.getProtocol()));
        sb.append("\n");
        sb.append(context.getString(C7996l.f30662xy, tlsConnectionDetails.getCipher()));
        sb.append("\n");
        sb.append(context.getString(tlsConnectionDetails.getEch() ? C7996l.f30705yy : C7996l.f30748zy));
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: j */
    public static final String m34921j(DnsBlockingReason dnsBlockingReason, Context context) {
        Intrinsics3.m34267g(dnsBlockingReason, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f37231e[dnsBlockingReason.ordinal()]) {
            case 1:
                return null;
            case 2:
                return context.getString(C7996l.f30230nw);
            case 3:
                return context.getString(C7996l.f30058jw);
            case 4:
                return context.getString(C7996l.f30187mw);
            case 5:
                return context.getString(C7996l.f30273ow);
            case 6:
                return context.getString(C7996l.f30015iw);
            case 7:
                return context.getString(C7996l.f30144lw);
            case 8:
                return context.getString(C7996l.f30101kw);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: k */
    public static final String m34922k(ResourceType resourceType, Context context) {
        switch (a.f37232f[resourceType.ordinal()]) {
            case 1:
                return context.getString(C7996l.f29461Vv);
            case 2:
                return context.getString(C7996l.f29335Sv);
            case 3:
                return context.getString(C7996l.f29545Xv);
            case 4:
                return context.getString(C7996l.f29209Pv);
            case 5:
                return context.getString(C7996l.f29419Uv);
            case 6:
                return context.getString(C7996l.f29167Ov);
            case 7:
                return context.getString(C7996l.f29377Tv);
            case 8:
                return context.getString(C7996l.f29293Rv);
            case 9:
                return context.getString(C7996l.f29251Qv);
            case 10:
                return context.getString(C7996l.f29629Zv);
            case 11:
                return context.getString(C7996l.f29503Wv);
            case 12:
                return context.getString(C7996l.f29587Yv);
            case 13:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: l */
    public static final String m34923l(String str) {
        return (str == null || _Strings.m8828k1(str) != '.') ? str : _Strings.m8826i1(str, 1);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m34924m(AbstractC0712w abstractC0712w) {
        Intrinsics3.m34267g(abstractC0712w, "<this>");
        if ((abstractC0712w instanceof C0700k) || (abstractC0712w instanceof C0701l) || (abstractC0712w instanceof C0703n) || (abstractC0712w instanceof C0702m) || (abstractC0712w instanceof C0704o)) {
            return false;
        }
        if ((abstractC0712w instanceof C0705p) || (abstractC0712w instanceof C0706q) || (abstractC0712w instanceof C0708s) || (abstractC0712w instanceof C0707r) || (abstractC0712w instanceof C0709t)) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
