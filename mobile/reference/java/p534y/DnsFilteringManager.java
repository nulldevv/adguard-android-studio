package p534y;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.FilterParams;
import java.util.List;
import p030D.FilterRemovalResult;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p084I3.Feature2;
import p190T.DnsSettingsImpexParamsApplier;
import p190T.DnsSettingsImpexParamsProvider;
import p427o1.DnsFilterWithMeta;
import p438p1.Filter2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y.c, reason: use source file name */
/* JADX INFO: compiled from: DnsFilteringManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u00012\u00020\u0002:\bü\u0001Í\u0001È\u0001ý\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\rJ+\u0010\u0013\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H&¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0003H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0003H&¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010%\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u000bH&¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020!H&¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u00103\u001a\u00020!H&¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u0004\u0018\u00010'2\u0006\u0010:\u001a\u000209H&¢\u0006\u0004\b;\u0010<J)\u0010>\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'2\u0006\u00103\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0003H&¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0005H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H&¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u00020\u0005H&¢\u0006\u0004\bC\u0010AJ\u000f\u0010D\u001a\u00020\u0005H&¢\u0006\u0004\bD\u0010AJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0003H&¢\u0006\u0004\bL\u0010\u0007J\u0019\u0010M\u001a\u0004\u0018\u0001092\u0006\u0010K\u001a\u00020\u0003H&¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u0004\u0018\u00010!2\u0006\u00100\u001a\u00020!H&¢\u0006\u0004\bO\u0010PJ'\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010Q\u001a\u00020\u000b2\b\b\u0002\u0010R\u001a\u00020\u000bH&¢\u0006\u0004\bS\u0010TJ)\u0010Y\u001a\u0004\u0018\u00010X2\u0006\u0010U\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u000bH&¢\u0006\u0004\bY\u0010ZJ\u0019\u0010[\u001a\u0004\u0018\u00010'2\u0006\u00100\u001a\u00020!H&¢\u0006\u0004\b[\u0010\\J\u0019\u0010^\u001a\u0004\u0018\u00010]2\u0006\u00100\u001a\u00020!H&¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u0004\u0018\u00010]2\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\b`\u0010aJ\u0019\u0010b\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020!H&¢\u0006\u0004\bb\u0010cJ\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020e0\u00102\u0006\u0010d\u001a\u00020!H&¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0005H&¢\u0006\u0004\bh\u0010AJ\u000f\u0010i\u001a\u00020\u0005H&¢\u0006\u0004\bi\u0010AJ\u000f\u0010j\u001a\u00020\u0005H&¢\u0006\u0004\bj\u0010AJ\u000f\u0010k\u001a\u00020\u0005H&¢\u0006\u0004\bk\u0010AJ\u000f\u0010l\u001a\u00020\u0005H&¢\u0006\u0004\bl\u0010AJ\u000f\u0010m\u001a\u00020\u0005H&¢\u0006\u0004\bm\u0010AJ\u000f\u0010n\u001a\u00020\u0005H&¢\u0006\u0004\bn\u0010AJ\u000f\u0010o\u001a\u00020\u0005H&¢\u0006\u0004\bo\u0010AJ\u000f\u0010p\u001a\u00020\u0005H&¢\u0006\u0004\bp\u0010AJ\u000f\u0010q\u001a\u00020\u0005H&¢\u0006\u0004\bq\u0010AJ\u000f\u0010r\u001a\u00020\u0005H&¢\u0006\u0004\br\u0010AJ\u000f\u0010s\u001a\u00020\u0005H&¢\u0006\u0004\bs\u0010AJ\u000f\u0010t\u001a\u00020\u0005H&¢\u0006\u0004\bt\u0010AJ\u000f\u0010u\u001a\u00020\u0005H&¢\u0006\u0004\bu\u0010AJ\u000f\u0010v\u001a\u00020\u0005H&¢\u0006\u0004\bv\u0010AJ\u000f\u0010w\u001a\u00020\u0005H&¢\u0006\u0004\bw\u0010AJ\u000f\u0010x\u001a\u00020\u0005H&¢\u0006\u0004\bx\u0010AJ\u000f\u0010y\u001a\u00020\u0005H&¢\u0006\u0004\by\u0010AJ\u000f\u0010z\u001a\u00020\u0005H&¢\u0006\u0004\bz\u0010AJ\u000f\u0010{\u001a\u00020\u0005H&¢\u0006\u0004\b{\u0010AJ\u000f\u0010|\u001a\u00020\u0005H&¢\u0006\u0004\b|\u0010AJ\u000f\u0010}\u001a\u00020\u0005H&¢\u0006\u0004\b}\u0010AJ\u000f\u0010~\u001a\u00020\u0005H&¢\u0006\u0004\b~\u0010AJ\u001b\u0010\u0081\u0001\u001a\u00020\u00052\u0007\u0010\u0080\u0001\u001a\u00020\u007fH&¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00052\b\u0010\u0080\u0001\u001a\u00030\u0083\u0001H&¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0013\u0010\u0087\u0001\u001a\u00030\u0086\u0001H&¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u0004\u0018\u00010]8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R \u0010\u008f\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u008c\u0001\u0010\r\"\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0092\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b\u0090\u0001\u0010\r\"\u0006\b\u0091\u0001\u0010\u008e\u0001R#\u0010\u0097\u0001\u001a\u0004\u0018\u00010,8&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u00108&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\"\u0010¢\u0001\u001a\u00030\u009d\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R'\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b£\u0001\u0010\u0099\u0001\"\u0006\b¤\u0001\u0010\u009b\u0001R\"\u0010«\u0001\u001a\u00030¦\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R'\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u0099\u0001\"\u0006\b\u00ad\u0001\u0010\u009b\u0001R'\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b¯\u0001\u0010\u0099\u0001\"\u0006\b°\u0001\u0010\u009b\u0001R \u0010´\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\b²\u0001\u0010\r\"\u0006\b³\u0001\u0010\u008e\u0001R \u0010·\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bµ\u0001\u0010\r\"\u0006\b¶\u0001\u0010\u008e\u0001R\u0016\u0010¹\u0001\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010\rR\"\u0010¿\u0001\u001a\u00030º\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R\"\u0010Â\u0001\u001a\u00030º\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bÀ\u0001\u0010¼\u0001\"\u0006\bÁ\u0001\u0010¾\u0001R\u0017\u0010Å\u0001\u001a\u00020\u00158&X¦\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020'0\u00108&X¦\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010\u0099\u0001R \u0010Ê\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÈ\u0001\u0010\r\"\u0006\bÉ\u0001\u0010\u008e\u0001R\u001d\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&X¦\u0004¢\u0006\b\u001a\u0006\bË\u0001\u0010\u0099\u0001R\u001d\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&X¦\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010\u0099\u0001R\u001d\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020]0\u00108&X¦\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010\u0099\u0001R\u0017\u0010Ò\u0001\u001a\u00020\u00158&X¦\u0004¢\u0006\b\u001a\u0006\bÑ\u0001\u0010Ä\u0001R \u0010Ö\u0001\u001a\u00020\u00038&@&X¦\u000e¢\u0006\u000f\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0005\bÕ\u0001\u0010\u0007R \u0010Ù\u0001\u001a\u00020\u00038&@&X¦\u000e¢\u0006\u000f\u001a\u0006\b×\u0001\u0010Ô\u0001\"\u0005\bØ\u0001\u0010\u0007R \u0010Ü\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÚ\u0001\u0010\r\"\u0006\bÛ\u0001\u0010\u008e\u0001R \u0010ß\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bÝ\u0001\u0010\r\"\u0006\bÞ\u0001\u0010\u008e\u0001R \u0010â\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bà\u0001\u0010\r\"\u0006\bá\u0001\u0010\u008e\u0001R \u0010å\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bã\u0001\u0010\r\"\u0006\bä\u0001\u0010\u008e\u0001R \u0010è\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bæ\u0001\u0010\r\"\u0006\bç\u0001\u0010\u008e\u0001R\u0017\u0010ê\u0001\u001a\u00020\u00158&X¦\u0004¢\u0006\b\u001a\u0006\bé\u0001\u0010Ä\u0001R'\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bë\u0001\u0010\u0099\u0001\"\u0006\bì\u0001\u0010\u009b\u0001R\u001d\u0010ï\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00108&X¦\u0004¢\u0006\b\u001a\u0006\bî\u0001\u0010\u0099\u0001R \u0010ò\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bð\u0001\u0010\r\"\u0006\bñ\u0001\u0010\u008e\u0001R\"\u0010ø\u0001\u001a\u00030ó\u00018&@&X¦\u000e¢\u0006\u0010\u001a\u0006\bô\u0001\u0010õ\u0001\"\u0006\bö\u0001\u0010÷\u0001R \u0010û\u0001\u001a\u00020\u000b8&@&X¦\u000e¢\u0006\u000f\u001a\u0005\bù\u0001\u0010\r\"\u0006\bú\u0001\u0010\u008e\u0001¨\u0006þ\u0001"}, m34209d2 = {"Ly/c;", "LT/e;", "LT/d;", "", "rule", "Le7/E;", "h0", "(Ljava/lang/String;)V", "g3", "j1", "E1", "", "D0", "()Z", "m", "C0", "", "rules", "disabledRules", "b1", "(Ljava/util/List;Ljava/util/List;)V", "", "value", "H9", "(Ljava/lang/Long;)Z", "za", "R4", "r9", "(Ljava/util/List;)Z", "D4", "K7", "(Ljava/lang/String;)Z", "ia", "", "providerId", "LI3/c;", "serverType", "T8", "(ILI3/c;)V", "Lo1/b;", "filterWithMeta", "enabled", "Q7", "(Lo1/b;Z)V", "LI3/b;", "server", "r8", "(LI3/b;)LI3/b;", "id", "n8", "(I)V", "position", "J6", "(LI3/b;I)V", "LD/c;", "w5", "(Lo1/b;)LD/c;", "Ly/b;", "filterInfo", "o9", "(Ly/b;)Lo1/b;", "filterBody", "r6", "(Lo1/b;ILjava/lang/String;)Lo1/b;", "f7", "()V", "M3", "g5", "wa", "Lp1/a;", "filter", "S7", "(Lp1/a;)Z", "ob", "(LI3/b;)Z", "url", "o3", "ib", "(Ljava/lang/String;)Ly/b;", "t0", "(I)Ljava/lang/Integer;", "skipVpnInterfaces", "useFallbackDns", "ca", "(ZZ)Ljava/util/List;", "ipv6FilteringEnabled", "httpsFilteringEnabled", "http3FilteringEnabled", "Ly/c$e;", "mb", "(ZZZ)Ly/c$e;", "L3", "(I)Lo1/b;", "LI3/a;", "q4", "(I)LI3/a;", "P9", "(LI3/b;)LI3/a;", "R3", "(I)LI3/b;", "serverId", "LI3/d;", "P5", "(I)Ljava/util/List;", "s4", "o6", "L4", "o4", "C6", "a6", "ka", "Ca", "h8", "X3", "E5", "A7", "j4", "S3", "Q8", "C8", "ab", "n4", "d6", "g8", "I5", "K8", "z9", "Ly/f;", "dnsSettings", "J9", "(Ly/f;)V", "Ly/g;", "oa", "(Ly/g;)V", "Ly/c$d;", "G1", "()Ly/c$d;", "e4", "()LI3/a;", "systemProvider", "d2", "L6", "(Z)V", "dnsModuleEnabled", "i3", "m5", "dnsFilteringEnabled", "D7", "()LI3/b;", "Z9", "(LI3/b;)V", "selectedServer", "N1", "()Ljava/util/List;", "setCustomServers", "(Ljava/util/List;)V", "customServers", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "X1", "()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "F3", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V", "fallbackUpstreamsType", "J0", "setFallbackUpstreams", "fallbackUpstreams", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "A0", "()Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "i1", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;)V", "bootstrapUpstreamsType", "L", "setBootstrapUpstreams", "bootstrapUpstreams", "P", "W0", "fallbackDomains", "x2", "b5", "detectSearchDomains", "R", "N3", "useSystemDnsResolverForAutomaticDns", "C5", "systemResolverUsedForAutomaticDns", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "J1", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "e1", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "adBlockRulesBlockingMode", "m3", "n0", "hostsRulesBlockingMode", "t", "()J", "requestTimeout", "V5", "filtersWithMeta", DateTokenConverter.CONVERTER_KEY, "j2", "userFiltersEnabled", "a", "allUserRules", "c", "disabledUserRules", "u3", "providers", "f1", "blockedResponseTtlSecs", "W", "()Ljava/lang/String;", "setCustomBlockingIpv4", "customBlockingIpv4", "B", "setCustomBlockingIpv6", "customBlockingIpv6", "r0", "O9", "blockEch", "U", "Oa", "tryHttp3ForDoH", "r1", "g6", "enableServfailOnUpstreamsFailure", "G", "v5", "enableFallbackForNonFallbackDomains", "M2", "n5", "enableUpstreamsValidation", "W1", "dnsCacheSize", "i2", "U2", "outboundProxyUpstreams", "l4", "defaultOutboundProxyUpstreams", "L2", "tb", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "B1", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "v", "(Lcom/adguard/android/storage/FilterSecureDnsType;)V", "filterSecureDnsType", "E3", "X7", "postQuantumCryptographyEnabled", "b", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DnsFilteringManager extends DnsSettingsImpexParamsProvider, DnsSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: y.c$a */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ List m40143a(DnsFilteringManager dnsFilteringManager, boolean z9, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSystemUpstreams");
            }
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            return dnsFilteringManager.mo40087ca(z9, z10);
        }
    }

    /* JADX INFO: renamed from: y.c$b */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Ly/c$b;", "", "Ly/b;", "filterInfo", "<init>", "(Ly/b;)V", "a", "Ly/b;", "()Ly/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DnsFilterInfo filterInfo;

        public b(DnsFilterInfo dnsFilterInfo) {
            this.filterInfo = dnsFilterInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsFilterInfo getFilterInfo() {
            return this.filterInfo;
        }
    }

    /* JADX INFO: renamed from: y.c$c */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Ly/c$c;", "", "a", "b", "Ly/c$c$a;", "Ly/c$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: y.c$c$a */
        /* JADX INFO: compiled from: DnsFilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Ly/c$c$a;", "Ly/c$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a */
            public static final a f41852a = new a();

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 630666882;
            }

            public String toString() {
                return "DnsServerLink";
            }
        }

        /* JADX INFO: renamed from: y.c$c$b, reason: from toString */
        /* JADX INFO: compiled from: DnsFilteringManager.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Ly/c$c$b;", "Ly/c$c;", "", Action.NAME_ATTRIBUTE, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class FromResource implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String name;

            public FromResource(String name) {
                Intrinsics3.m34267g(name, "name");
                this.name = name;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FromResource) && Intrinsics3.m34262b(this.name, ((FromResource) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "FromResource(name=" + this.name + ")";
            }
        }
    }

    /* JADX INFO: renamed from: y.c$d, reason: from toString */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Ly/c$d;", "", "", "", "systemUpstreams", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForNetworkEnvironment {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreams;

        public ParamsForNetworkEnvironment(List<String> systemUpstreams) {
            Intrinsics3.m34267g(systemUpstreams, "systemUpstreams");
            this.systemUpstreams = systemUpstreams;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m40146a() {
            return this.systemUpstreams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForNetworkEnvironment) && Intrinsics3.m34262b(this.systemUpstreams, ((ParamsForNetworkEnvironment) other).systemUpstreams);
        }

        public int hashCode() {
            return this.systemUpstreams.hashCode();
        }

        public String toString() {
            return "ParamsForNetworkEnvironment(systemUpstreams=" + this.systemUpstreams + ")";
        }
    }

    /* JADX INFO: renamed from: y.c$e, reason: from toString */
    /* JADX INFO: compiled from: DnsFilteringManager.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b8\u00109R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u00104\u001a\u0004\bA\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010=R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\bD\u0010=R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bF\u00109R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u00109R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u0010=R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b3\u0010MR\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bN\u0010L\u001a\u0004\bO\u0010MR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u00104\u001a\u0004\bK\u00106R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u00104\u001a\u0004\b@\u00106R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u00106R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bB\u00109R\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bA\u0010U\u001a\u0004\bE\u0010,R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u0010U\u001a\u0004\bG\u0010,R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bN\u00109R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\b:\u00106R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u00104\u001a\u0004\bW\u00106R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u00104\u001a\u0004\bT\u00106R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u00104\u001a\u0004\bP\u00106R\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u00104\u001a\u0004\bQ\u00106R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bY\u0010;\u001a\u0004\bY\u0010=R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b8\u0010;\u001a\u0004\bI\u0010=R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bZ\u0010;\u001a\u0004\b[\u0010=R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b[\u0010;\u001a\u0004\bZ\u0010=R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u00104\u001a\u0004\bV\u00106R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b<\u0010\\\u001a\u0004\bX\u0010]R\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bR\u00106R\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00104\u001a\u0004\b>\u00106¨\u0006^"}, m34209d2 = {"Ly/c$e;", "", "", "automaticDns", "", "requestTimeout", "", "", "upstreams", "bootstrapUpstreams", "fallbackDisabled", "fallbackUpstreams", "fallbackDomains", "waitTimeForDNS64", "maxTriesForDNS64", "Lcom/adguard/dnslibs/proxy/FilterParams;", "filterParams", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "adblockRulesBlockingMode", "hostsRulesBlockingMode", "detectSearchDomains", "blockIPv6", "isIPv6Available", "blockedResponseTtlSecs", "customBlockingIpv4", "customBlockingIpv6", "dnsCacheSize", "blockEch", "tryHttp3ForDoH", "enableServfailOnUpstreamsFailure", "enableFallbackForNonFallbackDomains", "enableParallelUpstreamQueries", "outboundProxyUpstreams", "defaultUpstreams", "systemUpstreamsWithoutVpnInterfaces", "systemUpstreamsWithVpnInterfaces", "filterSecureDnsEnabled", "Lcom/adguard/android/storage/FilterSecureDnsType;", "filterSecureDnsType", "enablePostQuantumCryptography", "blockH3Alpn", "<init>", "(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "J", "z", "()J", "c", "Ljava/util/List;", "D", "()Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "g", "e", "q", "f", "s", "r", "h", "E", IntegerTokenConverter.CONVERTER_KEY, "x", "j", "t", "k", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "l", "w", "m", "n", "o", "F", "p", "Ljava/lang/String;", "u", "C", "v", "y", "A", "B", "Lcom/adguard/android/storage/FilterSecureDnsType;", "()Lcom/adguard/android/storage/FilterSecureDnsType;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreamsWithoutVpnInterfaces;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
        public final List<String> systemUpstreamsWithVpnInterfaces;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
        public final boolean filterSecureDnsEnabled;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
        public final FilterSecureDnsType filterSecureDnsType;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
        public final boolean enablePostQuantumCryptography;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
        public final boolean blockH3Alpn;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean automaticDns;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long requestTimeout;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> upstreams;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> bootstrapUpstreams;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean fallbackDisabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<String> fallbackUpstreams;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final List<String> fallbackDomains;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final long waitTimeForDNS64;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long maxTriesForDNS64;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final List<FilterParams> filterParams;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final DnsProxySettings.BlockingMode adblockRulesBlockingMode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public final DnsProxySettings.BlockingMode hostsRulesBlockingMode;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public final boolean detectSearchDomains;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean blockIPv6;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        public final boolean isIPv6Available;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        public final long blockedResponseTtlSecs;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv4;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv6;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        public final long dnsCacheSize;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean blockEch;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        public final boolean tryHttp3ForDoH;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
        public final boolean enableServfailOnUpstreamsFailure;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
        public final boolean enableFallbackForNonFallbackDomains;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
        public final boolean enableParallelUpstreamQueries;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
        public final List<String> outboundProxyUpstreams;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
        public final List<String> defaultUpstreams;

        /* JADX WARN: Multi-variable type inference failed */
        public ParamsForProtection(boolean z9, long j10, List<String> list, List<String> list2, boolean z10, List<String> list3, List<String> fallbackDomains, long j11, long j12, List<? extends FilterParams> filterParams, DnsProxySettings.BlockingMode adblockRulesBlockingMode, DnsProxySettings.BlockingMode hostsRulesBlockingMode, boolean z11, boolean z12, boolean z13, long j13, String customBlockingIpv4, String customBlockingIpv6, long j14, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, List<String> outboundProxyUpstreams, List<String> defaultUpstreams, List<String> systemUpstreamsWithoutVpnInterfaces, List<String> systemUpstreamsWithVpnInterfaces, boolean z19, FilterSecureDnsType filterSecureDnsType, boolean z20, boolean z21) {
            Intrinsics3.m34267g(fallbackDomains, "fallbackDomains");
            Intrinsics3.m34267g(filterParams, "filterParams");
            Intrinsics3.m34267g(adblockRulesBlockingMode, "adblockRulesBlockingMode");
            Intrinsics3.m34267g(hostsRulesBlockingMode, "hostsRulesBlockingMode");
            Intrinsics3.m34267g(customBlockingIpv4, "customBlockingIpv4");
            Intrinsics3.m34267g(customBlockingIpv6, "customBlockingIpv6");
            Intrinsics3.m34267g(outboundProxyUpstreams, "outboundProxyUpstreams");
            Intrinsics3.m34267g(defaultUpstreams, "defaultUpstreams");
            Intrinsics3.m34267g(systemUpstreamsWithoutVpnInterfaces, "systemUpstreamsWithoutVpnInterfaces");
            Intrinsics3.m34267g(systemUpstreamsWithVpnInterfaces, "systemUpstreamsWithVpnInterfaces");
            Intrinsics3.m34267g(filterSecureDnsType, "filterSecureDnsType");
            this.automaticDns = z9;
            this.requestTimeout = j10;
            this.upstreams = list;
            this.bootstrapUpstreams = list2;
            this.fallbackDisabled = z10;
            this.fallbackUpstreams = list3;
            this.fallbackDomains = fallbackDomains;
            this.waitTimeForDNS64 = j11;
            this.maxTriesForDNS64 = j12;
            this.filterParams = filterParams;
            this.adblockRulesBlockingMode = adblockRulesBlockingMode;
            this.hostsRulesBlockingMode = hostsRulesBlockingMode;
            this.detectSearchDomains = z11;
            this.blockIPv6 = z12;
            this.isIPv6Available = z13;
            this.blockedResponseTtlSecs = j13;
            this.customBlockingIpv4 = customBlockingIpv4;
            this.customBlockingIpv6 = customBlockingIpv6;
            this.dnsCacheSize = j14;
            this.blockEch = z14;
            this.tryHttp3ForDoH = z15;
            this.enableServfailOnUpstreamsFailure = z16;
            this.enableFallbackForNonFallbackDomains = z17;
            this.enableParallelUpstreamQueries = z18;
            this.outboundProxyUpstreams = outboundProxyUpstreams;
            this.defaultUpstreams = defaultUpstreams;
            this.systemUpstreamsWithoutVpnInterfaces = systemUpstreamsWithoutVpnInterfaces;
            this.systemUpstreamsWithVpnInterfaces = systemUpstreamsWithVpnInterfaces;
            this.filterSecureDnsEnabled = z19;
            this.filterSecureDnsType = filterSecureDnsType;
            this.enablePostQuantumCryptography = z20;
            this.blockH3Alpn = z21;
        }

        /* JADX INFO: renamed from: A */
        public final List<String> m40147A() {
            return this.systemUpstreamsWithVpnInterfaces;
        }

        /* JADX INFO: renamed from: B */
        public final List<String> m40148B() {
            return this.systemUpstreamsWithoutVpnInterfaces;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final boolean getTryHttp3ForDoH() {
            return this.tryHttp3ForDoH;
        }

        /* JADX INFO: renamed from: D */
        public final List<String> m40150D() {
            return this.upstreams;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final long getWaitTimeForDNS64() {
            return this.waitTimeForDNS64;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final boolean getIsIPv6Available() {
            return this.isIPv6Available;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final DnsProxySettings.BlockingMode getAdblockRulesBlockingMode() {
            return this.adblockRulesBlockingMode;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAutomaticDns() {
            return this.automaticDns;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBlockEch() {
            return this.blockEch;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBlockH3Alpn() {
            return this.blockH3Alpn;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getBlockIPv6() {
            return this.blockIPv6;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.automaticDns == paramsForProtection.automaticDns && this.requestTimeout == paramsForProtection.requestTimeout && Intrinsics3.m34262b(this.upstreams, paramsForProtection.upstreams) && Intrinsics3.m34262b(this.bootstrapUpstreams, paramsForProtection.bootstrapUpstreams) && this.fallbackDisabled == paramsForProtection.fallbackDisabled && Intrinsics3.m34262b(this.fallbackUpstreams, paramsForProtection.fallbackUpstreams) && Intrinsics3.m34262b(this.fallbackDomains, paramsForProtection.fallbackDomains) && this.waitTimeForDNS64 == paramsForProtection.waitTimeForDNS64 && this.maxTriesForDNS64 == paramsForProtection.maxTriesForDNS64 && Intrinsics3.m34262b(this.filterParams, paramsForProtection.filterParams) && this.adblockRulesBlockingMode == paramsForProtection.adblockRulesBlockingMode && this.hostsRulesBlockingMode == paramsForProtection.hostsRulesBlockingMode && this.detectSearchDomains == paramsForProtection.detectSearchDomains && this.blockIPv6 == paramsForProtection.blockIPv6 && this.isIPv6Available == paramsForProtection.isIPv6Available && this.blockedResponseTtlSecs == paramsForProtection.blockedResponseTtlSecs && Intrinsics3.m34262b(this.customBlockingIpv4, paramsForProtection.customBlockingIpv4) && Intrinsics3.m34262b(this.customBlockingIpv6, paramsForProtection.customBlockingIpv6) && this.dnsCacheSize == paramsForProtection.dnsCacheSize && this.blockEch == paramsForProtection.blockEch && this.tryHttp3ForDoH == paramsForProtection.tryHttp3ForDoH && this.enableServfailOnUpstreamsFailure == paramsForProtection.enableServfailOnUpstreamsFailure && this.enableFallbackForNonFallbackDomains == paramsForProtection.enableFallbackForNonFallbackDomains && this.enableParallelUpstreamQueries == paramsForProtection.enableParallelUpstreamQueries && Intrinsics3.m34262b(this.outboundProxyUpstreams, paramsForProtection.outboundProxyUpstreams) && Intrinsics3.m34262b(this.defaultUpstreams, paramsForProtection.defaultUpstreams) && Intrinsics3.m34262b(this.systemUpstreamsWithoutVpnInterfaces, paramsForProtection.systemUpstreamsWithoutVpnInterfaces) && Intrinsics3.m34262b(this.systemUpstreamsWithVpnInterfaces, paramsForProtection.systemUpstreamsWithVpnInterfaces) && this.filterSecureDnsEnabled == paramsForProtection.filterSecureDnsEnabled && this.filterSecureDnsType == paramsForProtection.filterSecureDnsType && this.enablePostQuantumCryptography == paramsForProtection.enablePostQuantumCryptography && this.blockH3Alpn == paramsForProtection.blockH3Alpn;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getBlockedResponseTtlSecs() {
            return this.blockedResponseTtlSecs;
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m40159g() {
            return this.bootstrapUpstreams;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getCustomBlockingIpv4() {
            return this.customBlockingIpv4;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.automaticDns) * 31) + Long.hashCode(this.requestTimeout)) * 31;
            List<String> list = this.upstreams;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.bootstrapUpstreams;
            int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.fallbackDisabled)) * 31;
            List<String> list3 = this.fallbackUpstreams;
            return ((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31) + this.fallbackDomains.hashCode()) * 31) + Long.hashCode(this.waitTimeForDNS64)) * 31) + Long.hashCode(this.maxTriesForDNS64)) * 31) + this.filterParams.hashCode()) * 31) + this.adblockRulesBlockingMode.hashCode()) * 31) + this.hostsRulesBlockingMode.hashCode()) * 31) + Boolean.hashCode(this.detectSearchDomains)) * 31) + Boolean.hashCode(this.blockIPv6)) * 31) + Boolean.hashCode(this.isIPv6Available)) * 31) + Long.hashCode(this.blockedResponseTtlSecs)) * 31) + this.customBlockingIpv4.hashCode()) * 31) + this.customBlockingIpv6.hashCode()) * 31) + Long.hashCode(this.dnsCacheSize)) * 31) + Boolean.hashCode(this.blockEch)) * 31) + Boolean.hashCode(this.tryHttp3ForDoH)) * 31) + Boolean.hashCode(this.enableServfailOnUpstreamsFailure)) * 31) + Boolean.hashCode(this.enableFallbackForNonFallbackDomains)) * 31) + Boolean.hashCode(this.enableParallelUpstreamQueries)) * 31) + this.outboundProxyUpstreams.hashCode()) * 31) + this.defaultUpstreams.hashCode()) * 31) + this.systemUpstreamsWithoutVpnInterfaces.hashCode()) * 31) + this.systemUpstreamsWithVpnInterfaces.hashCode()) * 31) + Boolean.hashCode(this.filterSecureDnsEnabled)) * 31) + this.filterSecureDnsType.hashCode()) * 31) + Boolean.hashCode(this.enablePostQuantumCryptography)) * 31) + Boolean.hashCode(this.blockH3Alpn);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getCustomBlockingIpv6() {
            return this.customBlockingIpv6;
        }

        /* JADX INFO: renamed from: j */
        public final List<String> m40162j() {
            return this.defaultUpstreams;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getDetectSearchDomains() {
            return this.detectSearchDomains;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final long getDnsCacheSize() {
            return this.dnsCacheSize;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getEnableFallbackForNonFallbackDomains() {
            return this.enableFallbackForNonFallbackDomains;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getEnableParallelUpstreamQueries() {
            return this.enableParallelUpstreamQueries;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getEnablePostQuantumCryptography() {
            return this.enablePostQuantumCryptography;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getEnableServfailOnUpstreamsFailure() {
            return this.enableServfailOnUpstreamsFailure;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getFallbackDisabled() {
            return this.fallbackDisabled;
        }

        /* JADX INFO: renamed from: r */
        public final List<String> m40170r() {
            return this.fallbackDomains;
        }

        /* JADX INFO: renamed from: s */
        public final List<String> m40171s() {
            return this.fallbackUpstreams;
        }

        /* JADX INFO: renamed from: t */
        public final List<FilterParams> m40172t() {
            return this.filterParams;
        }

        public String toString() {
            return "ParamsForProtection(automaticDns=" + this.automaticDns + ", requestTimeout=" + this.requestTimeout + ", upstreams=" + this.upstreams + ", bootstrapUpstreams=" + this.bootstrapUpstreams + ", fallbackDisabled=" + this.fallbackDisabled + ", fallbackUpstreams=" + this.fallbackUpstreams + ", fallbackDomains=" + this.fallbackDomains + ", waitTimeForDNS64=" + this.waitTimeForDNS64 + ", maxTriesForDNS64=" + this.maxTriesForDNS64 + ", filterParams=" + this.filterParams + ", adblockRulesBlockingMode=" + this.adblockRulesBlockingMode + ", hostsRulesBlockingMode=" + this.hostsRulesBlockingMode + ", detectSearchDomains=" + this.detectSearchDomains + ", blockIPv6=" + this.blockIPv6 + ", isIPv6Available=" + this.isIPv6Available + ", blockedResponseTtlSecs=" + this.blockedResponseTtlSecs + ", customBlockingIpv4=" + this.customBlockingIpv4 + ", customBlockingIpv6=" + this.customBlockingIpv6 + ", dnsCacheSize=" + this.dnsCacheSize + ", blockEch=" + this.blockEch + ", tryHttp3ForDoH=" + this.tryHttp3ForDoH + ", enableServfailOnUpstreamsFailure=" + this.enableServfailOnUpstreamsFailure + ", enableFallbackForNonFallbackDomains=" + this.enableFallbackForNonFallbackDomains + ", enableParallelUpstreamQueries=" + this.enableParallelUpstreamQueries + ", outboundProxyUpstreams=" + this.outboundProxyUpstreams + ", defaultUpstreams=" + this.defaultUpstreams + ", systemUpstreamsWithoutVpnInterfaces=" + this.systemUpstreamsWithoutVpnInterfaces + ", systemUpstreamsWithVpnInterfaces=" + this.systemUpstreamsWithVpnInterfaces + ", filterSecureDnsEnabled=" + this.filterSecureDnsEnabled + ", filterSecureDnsType=" + this.filterSecureDnsType + ", enablePostQuantumCryptography=" + this.enablePostQuantumCryptography + ", blockH3Alpn=" + this.blockH3Alpn + ")";
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final boolean getFilterSecureDnsEnabled() {
            return this.filterSecureDnsEnabled;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final FilterSecureDnsType getFilterSecureDnsType() {
            return this.filterSecureDnsType;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final DnsProxySettings.BlockingMode getHostsRulesBlockingMode() {
            return this.hostsRulesBlockingMode;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final long getMaxTriesForDNS64() {
            return this.maxTriesForDNS64;
        }

        /* JADX INFO: renamed from: y */
        public final List<String> m40177y() {
            return this.outboundProxyUpstreams;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final long getRequestTimeout() {
            return this.requestTimeout;
        }
    }

    /* JADX INFO: renamed from: A0 */
    DnsBootstrapUpstreamsType mo40023A0();

    /* JADX INFO: renamed from: A7 */
    void mo40024A7();

    /* JADX INFO: renamed from: B */
    String mo40025B();

    /* JADX INFO: renamed from: B1 */
    FilterSecureDnsType mo40026B1();

    /* JADX INFO: renamed from: C0 */
    boolean mo40027C0();

    /* JADX INFO: renamed from: C5 */
    boolean mo40028C5();

    /* JADX INFO: renamed from: C6 */
    void mo40029C6();

    /* JADX INFO: renamed from: C8 */
    void mo40030C8();

    /* JADX INFO: renamed from: Ca */
    void mo40031Ca();

    /* JADX INFO: renamed from: D0 */
    boolean mo40032D0();

    /* JADX INFO: renamed from: D4 */
    boolean mo40033D4(List<String> value);

    /* JADX INFO: renamed from: D7 */
    DnsServer mo40034D7();

    /* JADX INFO: renamed from: E1 */
    void mo40035E1(String rule);

    /* JADX INFO: renamed from: E3 */
    boolean mo40036E3();

    /* JADX INFO: renamed from: E5 */
    void mo40037E5();

    /* JADX INFO: renamed from: F3 */
    void mo40038F3(DnsFallbackUpstreamsType dnsFallbackUpstreamsType);

    /* JADX INFO: renamed from: G */
    boolean mo40039G();

    /* JADX INFO: renamed from: G1 */
    ParamsForNetworkEnvironment mo40040G1();

    /* JADX INFO: renamed from: H9 */
    boolean mo40041H9(Long value);

    /* JADX INFO: renamed from: I5 */
    void mo40042I5();

    /* JADX INFO: renamed from: J0 */
    List<String> mo40043J0();

    /* JADX INFO: renamed from: J1 */
    DnsProxySettings.BlockingMode mo40044J1();

    /* JADX INFO: renamed from: J6 */
    void mo40045J6(DnsServer server, int position);

    /* JADX INFO: renamed from: J9 */
    void mo40046J9(DnsSettings dnsSettings);

    /* JADX INFO: renamed from: K7 */
    boolean mo40047K7(String value);

    /* JADX INFO: renamed from: K8 */
    void mo40048K8();

    /* JADX INFO: renamed from: L */
    List<String> mo40049L();

    /* JADX INFO: renamed from: L2 */
    boolean mo40050L2();

    /* JADX INFO: renamed from: L3 */
    DnsFilterWithMeta mo40051L3(int id);

    /* JADX INFO: renamed from: L4 */
    void mo40052L4();

    /* JADX INFO: renamed from: L6 */
    void mo40053L6(boolean z9);

    /* JADX INFO: renamed from: M2 */
    boolean mo40054M2();

    /* JADX INFO: renamed from: M3 */
    void mo40055M3();

    /* JADX INFO: renamed from: N1 */
    List<DnsServer> mo40056N1();

    /* JADX INFO: renamed from: N3 */
    void mo40057N3(boolean z9);

    /* JADX INFO: renamed from: O9 */
    void mo40058O9(boolean z9);

    /* JADX INFO: renamed from: Oa */
    void mo40059Oa(boolean z9);

    /* JADX INFO: renamed from: P */
    List<String> mo40060P();

    /* JADX INFO: renamed from: P5 */
    List<Feature2> mo40061P5(int serverId);

    /* JADX INFO: renamed from: P9 */
    DnsProvider mo40062P9(DnsServer server);

    /* JADX INFO: renamed from: Q7 */
    void mo40063Q7(DnsFilterWithMeta filterWithMeta, boolean enabled);

    /* JADX INFO: renamed from: Q8 */
    void mo40064Q8();

    /* JADX INFO: renamed from: R */
    boolean mo40065R();

    /* JADX INFO: renamed from: R3 */
    DnsServer mo40066R3(int id);

    /* JADX INFO: renamed from: R4 */
    boolean mo40067R4(Long value);

    /* JADX INFO: renamed from: S3 */
    void mo40068S3();

    /* JADX INFO: renamed from: S7 */
    boolean mo40069S7(Filter2 filter);

    /* JADX INFO: renamed from: T8 */
    void mo40070T8(int providerId, DnsServerType serverType);

    /* JADX INFO: renamed from: U */
    boolean mo40071U();

    /* JADX INFO: renamed from: U2 */
    void mo40072U2(List<String> list);

    /* JADX INFO: renamed from: V5 */
    List<DnsFilterWithMeta> mo40073V5();

    /* JADX INFO: renamed from: W */
    String mo40074W();

    /* JADX INFO: renamed from: W0 */
    void mo40075W0(List<String> list);

    /* JADX INFO: renamed from: W1 */
    long mo40076W1();

    /* JADX INFO: renamed from: X1 */
    DnsFallbackUpstreamsType mo40077X1();

    /* JADX INFO: renamed from: X3 */
    void mo40078X3();

    /* JADX INFO: renamed from: X7 */
    void mo40079X7(boolean z9);

    /* JADX INFO: renamed from: Z9 */
    void mo40080Z9(DnsServer dnsServer);

    /* JADX INFO: renamed from: a */
    List<String> mo40081a();

    /* JADX INFO: renamed from: a6 */
    void mo40082a6();

    /* JADX INFO: renamed from: ab */
    void mo40083ab();

    /* JADX INFO: renamed from: b1 */
    void mo40084b1(List<String> rules, List<String> disabledRules);

    /* JADX INFO: renamed from: b5 */
    void mo40085b5(boolean z9);

    /* JADX INFO: renamed from: c */
    List<String> mo40086c();

    /* JADX INFO: renamed from: ca */
    List<String> mo40087ca(boolean skipVpnInterfaces, boolean useFallbackDns);

    /* JADX INFO: renamed from: d */
    boolean mo40088d();

    /* JADX INFO: renamed from: d2 */
    boolean mo40089d2();

    /* JADX INFO: renamed from: d6 */
    void mo40090d6();

    /* JADX INFO: renamed from: e1 */
    void mo40091e1(DnsProxySettings.BlockingMode blockingMode);

    /* JADX INFO: renamed from: e4 */
    DnsProvider mo40092e4();

    /* JADX INFO: renamed from: f1 */
    long mo40093f1();

    /* JADX INFO: renamed from: f7 */
    void mo40094f7();

    /* JADX INFO: renamed from: g3 */
    void mo40095g3(String rule);

    /* JADX INFO: renamed from: g5 */
    void mo40096g5();

    /* JADX INFO: renamed from: g6 */
    void mo40097g6(boolean z9);

    /* JADX INFO: renamed from: g8 */
    void mo40098g8();

    /* JADX INFO: renamed from: h0 */
    void mo40099h0(String rule);

    /* JADX INFO: renamed from: h8 */
    void mo40100h8();

    /* JADX INFO: renamed from: i1 */
    void mo40101i1(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType);

    /* JADX INFO: renamed from: i2 */
    List<String> mo40102i2();

    /* JADX INFO: renamed from: i3 */
    boolean mo40103i3();

    /* JADX INFO: renamed from: ia */
    boolean mo40104ia(String value);

    /* JADX INFO: renamed from: ib */
    DnsFilterInfo mo40105ib(String url);

    /* JADX INFO: renamed from: j1 */
    void mo40106j1(String rule);

    /* JADX INFO: renamed from: j2 */
    void mo40107j2(boolean z9);

    /* JADX INFO: renamed from: j4 */
    void mo40108j4();

    /* JADX INFO: renamed from: ka */
    void mo40109ka();

    /* JADX INFO: renamed from: l4 */
    List<String> mo40110l4();

    /* JADX INFO: renamed from: m */
    boolean mo40111m();

    /* JADX INFO: renamed from: m3 */
    DnsProxySettings.BlockingMode mo40112m3();

    /* JADX INFO: renamed from: m5 */
    void mo40113m5(boolean z9);

    /* JADX INFO: renamed from: mb */
    ParamsForProtection mo40114mb(boolean ipv6FilteringEnabled, boolean httpsFilteringEnabled, boolean http3FilteringEnabled);

    /* JADX INFO: renamed from: n0 */
    void mo40115n0(DnsProxySettings.BlockingMode blockingMode);

    /* JADX INFO: renamed from: n4 */
    void mo40116n4();

    /* JADX INFO: renamed from: n5 */
    void mo40117n5(boolean z9);

    /* JADX INFO: renamed from: n8 */
    void mo40118n8(int id);

    /* JADX INFO: renamed from: o3 */
    void mo40119o3(String url);

    /* JADX INFO: renamed from: o4 */
    void mo40120o4();

    /* JADX INFO: renamed from: o6 */
    void mo40121o6();

    /* JADX INFO: renamed from: o9 */
    DnsFilterWithMeta mo40122o9(DnsFilterInfo filterInfo);

    /* JADX INFO: renamed from: oa */
    void mo40123oa(DnsSettingsFromLink dnsSettings);

    /* JADX INFO: renamed from: ob */
    boolean mo40124ob(DnsServer server);

    /* JADX INFO: renamed from: q4 */
    DnsProvider mo40125q4(int id);

    /* JADX INFO: renamed from: r0 */
    boolean mo40126r0();

    /* JADX INFO: renamed from: r1 */
    boolean mo40127r1();

    /* JADX INFO: renamed from: r6 */
    DnsFilterWithMeta mo40128r6(DnsFilterWithMeta filterWithMeta, int position, String filterBody);

    /* JADX INFO: renamed from: r8 */
    DnsServer mo40129r8(DnsServer server);

    /* JADX INFO: renamed from: r9 */
    boolean mo40130r9(List<String> value);

    /* JADX INFO: renamed from: s4 */
    void mo40131s4();

    /* JADX INFO: renamed from: t */
    long mo40132t();

    /* JADX INFO: renamed from: t0 */
    Integer mo40133t0(int id);

    /* JADX INFO: renamed from: tb */
    void mo40134tb(boolean z9);

    /* JADX INFO: renamed from: u3 */
    List<DnsProvider> mo40135u3();

    /* JADX INFO: renamed from: v */
    void mo40136v(FilterSecureDnsType filterSecureDnsType);

    /* JADX INFO: renamed from: v5 */
    void mo40137v5(boolean z9);

    /* JADX INFO: renamed from: w5 */
    FilterRemovalResult mo40138w5(DnsFilterWithMeta filterWithMeta);

    /* JADX INFO: renamed from: wa */
    void mo40139wa();

    /* JADX INFO: renamed from: x2 */
    boolean mo40140x2();

    /* JADX INFO: renamed from: z9 */
    void mo40141z9();

    /* JADX INFO: renamed from: za */
    boolean mo40142za(Long value);
}
