package p090J;

import android.content.Intent;
import android.net.Uri;
import android.security.KeyChain;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p032D1.Configurations;
import p032D1.FilteringExclusion;
import p042E1.HttpsFilteringSettingsStorage;
import p050F.FilteringPermissionsBundle;
import p050F.PermissionsProvider;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p240Y.HttpsFilteringSettingsImpExData;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p343g5.FileValidator;
import p348h.AppsProvider;
import p407m3.Bus;
import p407m3.Future;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p426o0.ProcessInfoProvider;
import p452q4.InterfaceC9980a;
import p455q7.Closeable;
import p488t7.InterfaceC10177a;
import p530x5.AssetsProvider;
import p546z1.PersistentFilteringPermissionsBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J.j, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bC\u0018\u0000 ÷\u00012\u00020\u0001:\u0004\u0097\u0001\u0099\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010 \u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b \u0010!J)\u0010\"\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b\"\u0010!J)\u0010#\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b#\u0010!J)\u0010$\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b$\u0010!J)\u0010%\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b%\u0010!J)\u0010&\u001a\u00020\u00162\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b&\u0010!J1\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0004\u0012\u00020\u00160\u001cH\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u0004\u0018\u000100*\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\u001e*\u00020/H\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020\u001e*\u00020/H\u0002¢\u0006\u0004\b5\u00104J\u0017\u00107\u001a\u00020\u00162\u0006\u00106\u001a\u00020+H\u0016¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010<\u001a\u00020/H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0016H\u0016¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020\u0016H\u0016¢\u0006\u0004\bE\u0010CJ\u000f\u0010F\u001a\u00020\u0016H\u0016¢\u0006\u0004\bF\u0010CJ\u000f\u0010G\u001a\u00020\u0016H\u0016¢\u0006\u0004\bG\u0010CJ\u000f\u0010H\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010CJ\u0017\u0010I\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020/H\u0016¢\u0006\u0004\bI\u00104J!\u0010L\u001a\u00020\u00162\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010<\u001a\u00020/H\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bO\u0010PJ\u001b\u0010T\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020S0QH\u0016¢\u0006\u0004\bT\u0010UJ9\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00160Y2\u0006\u0010V\u001a\u00020R2\u001a\u0010X\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0W\u0012\u0006\u0012\u0004\u0018\u00010+0\u001cH\u0016¢\u0006\u0004\bZ\u0010[J?\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160Y2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020R0W2\u001a\u0010X\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0W\u0012\u0006\u0012\u0004\u0018\u00010+0\u001cH\u0016¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00160Y2\u0006\u0010V\u001a\u00020RH\u0016¢\u0006\u0004\b_\u0010`J\u0015\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00160YH\u0016¢\u0006\u0004\ba\u0010bJ'\u0010e\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010d\u001a\u00020+H\u0016¢\u0006\u0004\be\u0010fJ'\u0010h\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020+H\u0016¢\u0006\u0004\bh\u0010fJ\u0019\u0010k\u001a\u0004\u0018\u00010j2\u0006\u0010i\u001a\u00020\u001eH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020+2\u0006\u0010i\u001a\u00020\u001eH\u0016¢\u0006\u0004\bm\u0010nJ'\u0010p\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001e2\u0006\u0010o\u001a\u00020RH\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020R2\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001eH\u0016¢\u0006\u0004\br\u0010sJ/\u0010v\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010t\u001a\u00020\u001e2\u0006\u0010u\u001a\u00020\u001e2\u0006\u0010g\u001a\u00020+H\u0016¢\u0006\u0004\bv\u0010wJ\u001f\u0010x\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001eH\u0016¢\u0006\u0004\bx\u0010yJ\u001f\u0010z\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001eH\u0016¢\u0006\u0004\bz\u0010yJ\u0011\u0010|\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001e0WH\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0017\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0WH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ\u0013\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J!\u0010\u0084\u0001\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010c\u001a\u00020\u001eH\u0016¢\u0006\u0005\b\u0084\u0001\u0010yJ\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u001c\u0010\u0089\u0001\u001a\u00020\u00162\b\u0010\u0088\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001c\u0010\u008d\u0001\u001a\u00020\u00162\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0006\u0010<\u001a\u00020/H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0093\u0001\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0095\u0001\u0010CJ\u0011\u0010\u0096\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0096\u0001\u0010CR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R!\u0010¬\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0018\u0010´\u0001\u001a\u00030±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R.\u0010¾\u0001\u001a\u0004\u0018\u0001092\t\u0010¹\u0001\u001a\u0004\u0018\u0001098\u0002@BX\u0082\u000e¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R4\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¿\u0001\u0010\u007f\"\u0006\bÀ\u0001\u0010Á\u0001R5\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÂ\u0001\u0010\u007f\"\u0006\bÃ\u0001\u0010Á\u0001R5\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÅ\u0001\u0010\u007f\"\u0006\bÆ\u0001\u0010Á\u0001R5\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÈ\u0001\u0010\u007f\"\u0006\bÉ\u0001\u0010Á\u0001R5\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bË\u0001\u0010\u007f\"\u0006\bÌ\u0001\u0010Á\u0001R5\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0001\u0010\u007f\"\u0006\bÏ\u0001\u0010Á\u0001R5\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÑ\u0001\u0010\u007f\"\u0006\bÒ\u0001\u0010Á\u0001R5\u0010Ö\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\bÔ\u0001\u0010\u007f\"\u0006\bÕ\u0001\u0010Á\u0001R5\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W2\r\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8V@RX\u0096\u000e¢\u0006\u000f\u001a\u0005\b×\u0001\u0010\u007f\"\u0006\bØ\u0001\u0010Á\u0001R)\u0010Ý\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8B@BX\u0082\u000e¢\u0006\u000f\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0005\bÜ\u0001\u00108R)\u0010à\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bÞ\u0001\u0010Û\u0001\"\u0005\bß\u0001\u00108R(\u0010(\u001a\u00020'2\u0007\u0010¹\u0001\u001a\u00020'8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bá\u0001\u0010â\u0001\"\u0005\bã\u0001\u0010AR)\u0010æ\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bä\u0001\u0010Û\u0001\"\u0005\bå\u0001\u00108R)\u0010é\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bç\u0001\u0010Û\u0001\"\u0005\bè\u0001\u00108R\u001c\u0010ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0001\u0010\u007fR\u001c\u0010í\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0W8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bì\u0001\u0010\u007fR)\u0010ð\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bî\u0001\u0010Û\u0001\"\u0005\bï\u0001\u00108R)\u0010ó\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bñ\u0001\u0010Û\u0001\"\u0005\bò\u0001\u00108R)\u0010ö\u0001\u001a\u00020+2\u0007\u0010¹\u0001\u001a\u00020+8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\bô\u0001\u0010Û\u0001\"\u0005\bõ\u0001\u00108¨\u0006ø\u0001"}, m34209d2 = {"LJ/j;", "LJ/i;", "LE1/B;", "storage", "LD1/a;", "configurations", "Lo0/a;", "processInfoProvider", "LF/b;", "permissionsProvider", "Lh/d;", "appsProvider", "Lq4/a;", "fsAdapter", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LE1/B;LD1/a;Lo0/a;LF/b;Lh/d;Lq4/a;Lm3/e;Lm3/N;)V", "LJ/d;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "Hb", "(LJ/d;)V", "Lh/d$e;", "Gb", "(Lh/d$e;)V", "Lkotlin/Function1;", "", "", "block", "Wb", "(Lkotlin/jvm/functions/Function1;)V", "Vb", "Zb", "Yb", "ac", "Xb", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "bc", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;)V", "", "allowlist", "s6", "(Ljava/lang/String;Z)Ljava/lang/String;", "LJ/q;", "LJ/a;", "xb", "(LJ/q;)LJ/a;", "zb", "(LJ/q;)Ljava/lang/String;", "yb", "state", "R7", "(Z)V", "LJ/l;", "B4", "()LJ/l;", "certificateType", "Landroid/content/Intent;", "V7", "(LJ/q;)Landroid/content/Intent;", "u7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "Xa", "()V", "p9", "u4", "T4", "Y6", "j8", "K5", "Landroid/net/Uri;", "uri", "E8", "(Landroid/net/Uri;LJ/q;)V", "LJ/h;", "m4", "()LJ/h;", "", "", "LF/a;", "C1", "()Ljava/util/Map;", "uid", "", "getFilterHttpsTraffic", "Lm3/s;", "T6", "(ILkotlin/jvm/functions/Function1;)Lm3/s;", "uids", "B6", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lm3/s;", "p8", "(I)Lm3/s;", "i7", "()Lm3/s;", "rule", "enabled", "W7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V", "excludeSubdomains", "t4", "packageName", "LD1/g;", "B8", "(Ljava/lang/String;)LD1/g;", "y7", "(Ljava/lang/String;)Z", "index", "J7", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;I)V", "c8", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)I", "oldRule", "newRule", "w4", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Ljava/lang/String;Z)V", "H4", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;)Z", "Ua", "LJ/i$e;", "R2", "()LJ/i$e;", "N6", "()Ljava/util/List;", "o7", "LJ/i$d;", "G1", "()LJ/i$d;", "aa", "LY/a;", "C7", "()LY/a;", "params", "A5", "(LY/a;)V", "LJ/k;", "httpsFilteringSettingsFromLink", "b6", "(LJ/k;)V", "LJ/g;", "k9", "(LJ/q;)LJ/g;", "LJ/f;", "J4", "()LJ/f;", "ta", "s7", "c", "LE1/B;", DateTokenConverter.CONVERTER_KEY, "LD1/a;", "e", "Lo0/a;", "f", "LF/b;", "g", "Lh/d;", "h", "Lq4/a;", IntegerTokenConverter.CONVERTER_KEY, "Lm3/e;", "j", "Lm3/N;", "LJ/j$c;", "k", "Le7/g;", "fa", "()LJ/j$c;", "assistant", "LJ/e;", "l", "LJ/e;", "httpCertificateAssistant", "", "m", "Ljava/lang/Object;", "stateSync", "Lm3/L;", "n", "Lm3/L;", "singleThreadForPermissions", "value", "o", "LJ/l;", "Ub", "(LJ/l;)V", "httpsFilteringState", "eb", "Ib", "(Ljava/util/List;)V", "a8", "Lb", "blocklist", "Cb", "Qb", "disabledBlocklistRules", "Db", "Rb", "excludedSubdomainsAllowlistRules", "w2", "Nb", "deletedAllowlistDefaultRules", "Bb", "Pb", "disabledAllowlistDefaultRules", "E", "Jb", "allowlistCustomRules", "Ab", "Ob", "disabledAllowlistCustomRules", "Eb", "Sb", "excludedSubdomainsBlocklistRules", "Fb", "()Z", "Tb", "httpsFilteringEnabledState", "F", "K4", "filterWithEvCertificate", "v1", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "A1", "T9", "Kb", "allowlistEnabled", "wb", "Mb", "blocklistEnabled", "S8", "filterHttpsTrafficDefaultExclusions", "a4", "filterHttpsTrafficDefaultInclusions", "D3", "t9", "ocspCheckEnabled", "M1", "Na", "enableEch", "o2", "x6", "http3FilteringEnabled", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteringManagerImpl implements HttpsFilteringManager {

    /* JADX INFO: renamed from: q */
    public static final AsyncLoggerDecorator f5582q = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsFilteringManagerImpl.class)));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpsFilteringSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProcessInfoProvider processInfoProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PermissionsProvider permissionsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final HttpCertificateAssistant httpCertificateAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Object stateSync;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForPermissions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public HttpsFilteringState httpsFilteringState;

    /* JADX INFO: renamed from: J.j$A */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f5596e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5597i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(boolean z9, String str) {
            super(1);
            this.f5596e = z9;
            this.f5597i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            if (this.f5596e) {
                it.remove(this.f5597i);
            } else {
                it.add(this.f5597i);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$B */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f5598e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5599i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(boolean z9, String str) {
            super(1);
            this.f5598e = z9;
            this.f5599i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            if (this.f5598e && it.contains(this.f5599i)) {
                return;
            }
            if (this.f5598e) {
                it.add(this.f5599i);
            } else {
                it.remove(this.f5599i);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11800a extends FunctionReferenceImpl implements Function1<CheckHttpsCaEvent, Unit> {
        public C11800a(Object obj) {
            super(1, obj, HttpsFilteringManagerImpl.class, "onCheckHttpsCaEvent", "onCheckHttpsCaEvent(Lcom/adguard/android/management/https/CheckHttpsCaEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6656b(CheckHttpsCaEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsFilteringManagerImpl) this.receiver).m6626Hb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CheckHttpsCaEvent checkHttpsCaEvent) {
            m6656b(checkHttpsCaEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J.j$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11801b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public C11801b(Object obj) {
            super(1, obj, HttpsFilteringManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6657b(AppsProvider.e p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsFilteringManagerImpl) this.receiver).m6609Gb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m6657b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: J.j$c */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b!\u0010\u0017R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010\u0017R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b%\u0010\u0017R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b'\u0010\u0017R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\u000bR\u0011\u0010,\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u000bR\u0011\u0010.\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b-\u0010\u000bR\u0011\u00100\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b/\u0010\u000bR\u0011\u00102\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b1\u0010\u000bR\u0011\u00104\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000b¨\u00065"}, m34209d2 = {"LJ/j$c;", "", "<init>", "()V", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "a", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultSettings", "", "o", "()Z", "defaultFilterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "r", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "defaultHttpsFilteringMode", "c", "defaultAllowlistEnabled", "e", "defaultBlocklistEnabled", "", "", "()Ljava/util/List;", "defaultAllowlist", DateTokenConverter.CONVERTER_KEY, "defaultBlocklist", IntegerTokenConverter.CONVERTER_KEY, "defaultDisabledBlocklistRules", "m", "defaultExcludedSubdomainsAllowlistRules", "f", "defaultDeletedAllowlistDefaultRules", "h", "defaultDisabledAllowlistDefaultRules", "b", "defaultAllowlistCustomRules", "g", "defaultDisabledAllowlistCustomRules", "n", "defaultExcludedSubdomainsBlocklistRules", "s", "defaultOcspEnabled", "j", "defaultEnableEch", "p", "defaultHttp3FilteringEnabled", "q", "defaultHttpsFilteringEnabledState", "l", "defaultEnforceCertificateTransparency", "k", "defaultEnableTls13", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DefaultFilteringSettings defaultSettings = ProxyUtils.getDefaultFilteringSettings();

        /* JADX INFO: renamed from: a */
        public final List<String> m6658a() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m6659b() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m6660c() {
            return true;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m6661d() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m6662e() {
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final List<String> m6663f() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m6664g() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: h */
        public final List<String> m6665h() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: i */
        public final List<String> m6666i() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: j */
        public final boolean m6667j() {
            return this.defaultSettings.isEnableEch();
        }

        /* JADX INFO: renamed from: k */
        public final boolean m6668k() {
            return this.defaultSettings.isEnableTLS13();
        }

        /* JADX INFO: renamed from: l */
        public final boolean m6669l() {
            return this.defaultSettings.isEnforceCertificateTransparency();
        }

        /* JADX INFO: renamed from: m */
        public final List<String> m6670m() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: n */
        public final List<String> m6671n() {
            return Collections4.m28624m();
        }

        /* JADX INFO: renamed from: o */
        public final boolean m6672o() {
            return true;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m6673p() {
            return this.defaultSettings.isHttp3FilteringEnabled();
        }

        /* JADX INFO: renamed from: q */
        public final boolean m6674q() {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public final HttpsFilteringMode m6675r() {
            return HttpsFilteringMode.AllExceptDomainsFromList;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m6676s() {
            return this.defaultSettings.isOcspCheckEnabled();
        }
    }

    /* JADX INFO: renamed from: J.j$e */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5601a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f5602b;

        static {
            int[] iArr = new int[HttpsFilteringMode.values().length];
            try {
                iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5601a = iArr;
            int[] iArr2 = new int[SecurityCertificateType.values().length];
            try {
                iArr2[SecurityCertificateType.Personal.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SecurityCertificateType.Intermediate.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f5602b = iArr2;
        }
    }

    /* JADX INFO: renamed from: J.j$f */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5603e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f5603e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            it.remove(this.f5603e);
        }
    }

    /* JADX INFO: renamed from: J.j$g */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f5604e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5605i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i10, String str) {
            super(1);
            this.f5604e = i10;
            this.f5605i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            int i10 = this.f5604e;
            if (i10 == -1) {
                it.add(this.f5605i);
            } else {
                it.add(i10, this.f5605i);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$h */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringSettingsImpExData f5606e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringManagerImpl f5607i;

        /* JADX INFO: renamed from: J.j$h$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "oldPermissions", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringManagerImpl f5608e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Map<String, Boolean> f5609i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteringManagerImpl httpsFilteringManagerImpl, Map<String, Boolean> map) {
                super(1);
                this.f5608e = httpsFilteringManagerImpl;
                this.f5609i = map;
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
                Map<String, Boolean> map = this.f5609i;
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
                    persistentFilteringPermissionsBundle.m40675f(bool);
                    Iterator<T> it2 = persistentFilteringPermissionsBundle.m40673d().iterator();
                    while (it2.hasNext()) {
                        map.remove((String) it2.next());
                    }
                }
                Map<Integer, List<String>> mapM29385w = this.f5608e.appsProvider.m29385w(false);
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
                for (Map.Entry<String, Boolean> entry2 : this.f5609i.entrySet()) {
                    String key = entry2.getKey();
                    Boolean value2 = entry2.getValue();
                    if (!hashSet.contains(key)) {
                        Integer num = (Integer) mapM28289s.get(key);
                        if (num == null || (listM28616e = mapM29385w.get(Integer.valueOf(num.intValue()))) == null) {
                            listM28616e = CollectionsJVM.m28616e(key);
                            HttpsFilteringManagerImpl.f5582q.debug("No group associated with packageName " + key);
                        } else {
                            hashSet.addAll(listM28616e);
                        }
                        oldPermissions.add(new PersistentFilteringPermissionsBundle(listM28616e, null, null, value2, 6, null));
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(HttpsFilteringSettingsImpExData httpsFilteringSettingsImpExData, HttpsFilteringManagerImpl httpsFilteringManagerImpl) {
            super(0);
            this.f5606e = httpsFilteringSettingsImpExData;
            this.f5607i = httpsFilteringManagerImpl;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<String, Boolean> mapM13648p = this.f5606e.m13648p();
            HttpsFilteringManagerImpl httpsFilteringManagerImpl = this.f5607i;
            if (mapM13648p != null) {
                httpsFilteringManagerImpl.permissionsProvider.m3088y(new a(httpsFilteringManagerImpl, Maps2.m28293w(mapM13648p)));
            }
        }
    }

    /* JADX INFO: renamed from: J.j$i */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LJ/j$c;", "a", "()LJ/j$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<c> {

        /* JADX INFO: renamed from: e */
        public static final i f5610e = new i();

        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: J.j$j */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f5611e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5612i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HttpsFilteringManagerImpl f5613j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f5614k;

        /* JADX INFO: renamed from: J.j$j$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "deletedRules", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<String>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f5615e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f5615e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<String> deletedRules) {
                Intrinsics3.m34267g(deletedRules, "deletedRules");
                deletedRules.remove(this.f5615e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Ref2 ref2, String str, HttpsFilteringManagerImpl httpsFilteringManagerImpl, String str2) {
            super(1);
            this.f5611e = ref2;
            this.f5612i = str;
            this.f5613j = httpsFilteringManagerImpl;
            this.f5614k = str2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            this.f5611e.f36705e = it.indexOf(this.f5612i);
            int i10 = this.f5611e.f36705e;
            if (i10 != -1) {
                it.remove(i10);
                if (this.f5613j.mo6592w2().contains(this.f5614k)) {
                    this.f5613j.m6644Xb(new a(this.f5614k));
                } else {
                    it.add(this.f5611e.f36705e, this.f5614k);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J.j$k */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5617i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str) {
            super(1);
            this.f5617i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            if (!HttpsFilteringManagerImpl.this.mo6577eb().contains(this.f5617i) || it.contains(this.f5617i)) {
                return;
            }
            it.add(this.f5617i);
        }
    }

    /* JADX INFO: renamed from: J.j$l */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5619i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f5620j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2) {
            super(1);
            this.f5619i = str;
            this.f5620j = str2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            if (HttpsFilteringManagerImpl.this.mo6577eb().contains(this.f5619i)) {
                it.add(this.f5620j);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$m */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f5621e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5622i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f5623j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Ref2 ref2, String str, String str2) {
            super(1);
            this.f5621e = ref2;
            this.f5622i = str;
            this.f5623j = str2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            this.f5621e.f36705e = it.indexOf(this.f5622i);
            if (this.f5621e.f36705e != -1) {
                it.remove(this.f5622i);
                it.add(this.f5621e.f36705e, this.f5623j);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$n */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5624e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5625i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f5626j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, boolean z9, String str2) {
            super(1);
            this.f5624e = str;
            this.f5625i = z9;
            this.f5626j = str2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            it.remove(this.f5624e);
            if (this.f5625i) {
                it.add(this.f5626j);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$o */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SecurityCertificateType f5628i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f5629j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(SecurityCertificateType securityCertificateType, Uri uri) {
            super(0);
            this.f5628i = securityCertificateType;
            this.f5629j = uri;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            byte[] bArrM6483a;
            CertKeyPair certKeyPairM6653xb = HttpsFilteringManagerImpl.this.m6653xb(this.f5628i);
            try {
                if (this.f5629j == null) {
                    throw new IOException("The passed URI is null, can't export CA certificate");
                }
                String strMo9408e = HttpsFilteringManagerImpl.this.fsAdapter.mo9408e(this.f5629j);
                FileValidator.f32340a.m29013a(strMo9408e, "crt");
                if (certKeyPairM6653xb == null || (bArrM6483a = certKeyPairM6653xb.m6483a()) == null) {
                    throw new Exception("No certificate CA to export");
                }
                OutputStream outputStreamMo9424u = HttpsFilteringManagerImpl.this.fsAdapter.mo9424u(this.f5629j);
                Unit unit = null;
                if (outputStreamMo9424u != null) {
                    try {
                        outputStreamMo9424u.write(bArrM6483a);
                        Unit unit2 = Unit.f31232a;
                        Closeable.m37581a(outputStreamMo9424u, null);
                        unit = Unit.f31232a;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m37581a(outputStreamMo9424u, th);
                            throw th2;
                        }
                    }
                }
                if (unit != null) {
                    HttpsFilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(HttpsFilteringManager.c.b.class), new HttpsFilteringManager.c.b(strMo9408e));
                    return;
                }
                throw new IOException("Unable to open a file " + strMo9408e + " to export a certificate CA");
            } catch (Throwable th3) {
                HttpsFilteringManagerImpl.f5582q.error("The error occurred while exporting a certificate CA", th3);
                HttpsFilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(HttpsFilteringManager.c.a.class), HttpsFilteringManager.c.a.f5569a);
                if (this.f5629j == null) {
                    return;
                }
                HttpsFilteringManagerImpl.this.fsAdapter.mo9415l(this.f5629j);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$p */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f5631i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(AppsProvider.e eVar) {
            super(0);
            this.f5631i = eVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, FilteringPermissionsBundle> mapM3085v = HttpsFilteringManagerImpl.this.permissionsProvider.m3085v();
            Collection<FilteringPermissionsBundle> collectionValues = mapM3085v.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MutableCollections.m28640C(arrayList, ((FilteringPermissionsBundle) it.next()).m40673d());
            }
            boolean zContains = _Collections.m28190X0(arrayList).contains(this.f5631i.getPackageName());
            if (!mapM3085v.containsKey(Integer.valueOf(this.f5631i.getUid())) && !zContains) {
                HttpsFilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(HttpsFilteringManager.a.class), HttpsFilteringManager.a.f5568a);
            } else {
                HttpsFilteringManagerImpl.this.permissionsProvider.m3086w();
                HttpsFilteringManagerImpl.this.permissionsProvider.m3085v();
                HttpsFilteringManagerImpl.this.bus.mo35001a(Reflection.m34216b(HttpsFilteringManager.a.class), HttpsFilteringManager.a.f5568a);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$q */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "LF/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            return HttpsFilteringManagerImpl.this.permissionsProvider.m3085v();
        }
    }

    /* JADX INFO: renamed from: J.j$r */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f5633e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5634i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HttpsFilteringManagerImpl f5635j;

        /* JADX INFO: renamed from: J.j$r$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<String>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f5636e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f5636e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<String> it) {
                Intrinsics3.m34267g(it, "it");
                it.add(this.f5636e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Ref2 ref2, String str, HttpsFilteringManagerImpl httpsFilteringManagerImpl) {
            super(1);
            this.f5633e = ref2;
            this.f5634i = str;
            this.f5635j = httpsFilteringManagerImpl;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            this.f5633e.f36705e = it.indexOf(this.f5634i);
            int i10 = this.f5633e.f36705e;
            if (i10 != -1) {
                it.remove(i10);
            } else if (this.f5635j.mo6577eb().contains(this.f5634i)) {
                this.f5635j.m6644Xb(new a(this.f5634i));
            }
        }
    }

    /* JADX INFO: renamed from: J.j$s */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str) {
            super(1);
            this.f5637e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            it.remove(this.f5637e);
        }
    }

    /* JADX INFO: renamed from: J.j$t */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f5638e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5639i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Ref2 ref2, String str) {
            super(1);
            this.f5638e = ref2;
            this.f5639i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            this.f5638e.f36705e = it.indexOf(this.f5639i);
            int i10 = this.f5638e.f36705e;
            if (i10 != -1) {
                it.remove(i10);
            }
        }
    }

    /* JADX INFO: renamed from: J.j$u */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5640e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str) {
            super(1);
            this.f5640e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            it.remove(this.f5640e);
        }
    }

    /* JADX INFO: renamed from: J.j$v */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements Function1<List<String>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5641e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(String str) {
            super(1);
            this.f5641e = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
            invoke2(list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<String> it) {
            Intrinsics3.m34267g(it, "it");
            it.remove(this.f5641e);
        }
    }

    /* JADX INFO: renamed from: J.j$w */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5643i;

        /* JADX INFO: renamed from: J.j$w$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringManagerImpl f5644e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f5645i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteringManagerImpl httpsFilteringManagerImpl, int i10) {
                super(1);
                this.f5644e = httpsFilteringManagerImpl;
                this.f5645i = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> it) {
                Object next;
                Intrinsics3.m34267g(it, "it");
                List<String> list = this.f5644e.appsProvider.m29385w(false).get(Integer.valueOf(this.f5645i));
                if (list == null) {
                    return;
                }
                Iterator<T> it2 = it.iterator();
                loop0: while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (setM28202d1.contains(it3.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle == null) {
                    return;
                }
                persistentFilteringPermissionsBundle.m40675f(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(int i10) {
            super(0);
            this.f5643i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteringManagerImpl.this.permissionsProvider.m3088y(new a(HttpsFilteringManagerImpl.this, this.f5643i));
            HttpsFilteringManagerImpl.this.permissionsProvider.m3071h(PermissionsProvider.e.HttpsFiltering).m35048c();
            HttpsFilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: J.j$x */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: J.j$x$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "list", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f5647e = new a();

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
                    ((PersistentFilteringPermissionsBundle) it.next()).m40675f(null);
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
            HttpsFilteringManagerImpl.this.permissionsProvider.m3088y(a.f5647e);
            HttpsFilteringManagerImpl.this.permissionsProvider.m3071h(PermissionsProvider.e.HttpsFiltering).m35048c();
            HttpsFilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: J.j$y */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f5649i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<List<String>, Boolean> f5650j;

        /* JADX INFO: renamed from: J.j$y$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringManagerImpl f5651e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f5652i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<List<String>, Boolean> f5653j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(HttpsFilteringManagerImpl httpsFilteringManagerImpl, int i10, Function1<? super List<String>, Boolean> function1) {
                super(1);
                this.f5651e = httpsFilteringManagerImpl;
                this.f5652i = i10;
                this.f5653j = function1;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> it) {
                Object next;
                List<String> listM40673d;
                Intrinsics3.m34267g(it, "it");
                List<String> list = this.f5651e.appsProvider.m29385w(false).get(Integer.valueOf(this.f5652i));
                if (list == null) {
                    HttpsFilteringManagerImpl.f5582q.debug("No group associated with uid " + this.f5652i + ", cannot update permissions list");
                    return;
                }
                Iterator<T> it2 = it.iterator();
                loop0: while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (setM28202d1.contains(it3.next())) {
                            break loop0;
                        }
                    }
                }
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                if (persistentFilteringPermissionsBundle != null && (listM40673d = persistentFilteringPermissionsBundle.m40673d()) != null) {
                    if (listM40673d.size() != list.size()) {
                        HttpsFilteringManagerImpl.f5582q.debug("App group with id has been changed. Old packages list: " + persistentFilteringPermissionsBundle + ", new packages list: " + list);
                        break;
                    }
                    List listM28198b1 = _Collections.m28198b1(listM40673d);
                    for (String str : list) {
                        if (!listM28198b1.contains(str)) {
                            HttpsFilteringManagerImpl.f5582q.debug("App group with id has been changed. Old packages list: " + persistentFilteringPermissionsBundle + ", new packages list: " + list);
                            break;
                        }
                        listM28198b1.remove(str);
                    }
                }
                if (persistentFilteringPermissionsBundle != null) {
                    persistentFilteringPermissionsBundle.m40675f(this.f5653j.invoke(list));
                } else {
                    it.add(new PersistentFilteringPermissionsBundle(list, null, null, this.f5653j.invoke(list), 6, null));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(int i10, Function1<? super List<String>, Boolean> function1) {
            super(0);
            this.f5649i = i10;
            this.f5650j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteringManagerImpl.this.permissionsProvider.m3088y(new a(HttpsFilteringManagerImpl.this, this.f5649i, this.f5650j));
            HttpsFilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    /* JADX INFO: renamed from: J.j$z */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f5655i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<List<String>, Boolean> f5656j;

        /* JADX INFO: renamed from: J.j$z$a */
        /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "Lz1/m;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<PersistentFilteringPermissionsBundle>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<Integer> f5657e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteringManagerImpl f5658i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<List<String>, Boolean> f5659j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<Integer> list, HttpsFilteringManagerImpl httpsFilteringManagerImpl, Function1<? super List<String>, Boolean> function1) {
                super(1);
                this.f5657e = list;
                this.f5658i = httpsFilteringManagerImpl;
                this.f5659j = function1;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<PersistentFilteringPermissionsBundle> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringPermissionsBundle> it) {
                Object next;
                List<String> listM40673d;
                Intrinsics3.m34267g(it, "it");
                List<Integer> list = this.f5657e;
                HttpsFilteringManagerImpl httpsFilteringManagerImpl = this.f5658i;
                Function1<List<String>, Boolean> function1 = this.f5659j;
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    List<String> list2 = httpsFilteringManagerImpl.appsProvider.m29385w(false).get(Integer.valueOf(iIntValue));
                    if (list2 == null) {
                        HttpsFilteringManagerImpl.f5582q.debug("No group associated with uid " + iIntValue + ", cannot update permissions list");
                    } else {
                        Iterator<T> it3 = it.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            Set setM28202d1 = _Collections.m28202d1(((PersistentFilteringPermissionsBundle) next).m40673d());
                            Iterator<T> it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (setM28202d1.contains(it4.next())) {
                                    break;
                                }
                            }
                        }
                        PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) next;
                        if (persistentFilteringPermissionsBundle != null && (listM40673d = persistentFilteringPermissionsBundle.m40673d()) != null) {
                            if (listM40673d.size() != list2.size()) {
                                HttpsFilteringManagerImpl.f5582q.debug("App group with id has been changed. Old packages list: " + persistentFilteringPermissionsBundle + ", new packages list: " + list2);
                                break;
                            }
                            List listM28198b1 = _Collections.m28198b1(listM40673d);
                            for (String str : list2) {
                                if (!listM28198b1.contains(str)) {
                                    HttpsFilteringManagerImpl.f5582q.debug("App group with id has been changed. Old packages list: " + persistentFilteringPermissionsBundle + ", new packages list: " + list2);
                                    break;
                                }
                                listM28198b1.remove(str);
                            }
                        }
                        if (persistentFilteringPermissionsBundle != null) {
                            persistentFilteringPermissionsBundle.m40675f(function1.invoke(list2));
                        } else {
                            it.add(new PersistentFilteringPermissionsBundle(list2, null, null, function1.invoke(list2), 6, null));
                        }
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z(List<Integer> list, Function1<? super List<String>, Boolean> function1) {
            super(0);
            this.f5655i = list;
            this.f5656j = function1;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteringManagerImpl.this.permissionsProvider.m3088y(new a(this.f5655i, HttpsFilteringManagerImpl.this, this.f5656j));
            HttpsFilteringManagerImpl.this.permissionsProvider.m3086w();
        }
    }

    public HttpsFilteringManagerImpl(HttpsFilteringSettingsStorage storage, Configurations configurations, ProcessInfoProvider processInfoProvider, PermissionsProvider permissionsProvider, AppsProvider appsProvider, InterfaceC9980a fsAdapter, Bus bus, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(processInfoProvider, "processInfoProvider");
        Intrinsics3.m34267g(permissionsProvider, "permissionsProvider");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.configurations = configurations;
        this.processInfoProvider = processInfoProvider;
        this.permissionsProvider = permissionsProvider;
        this.appsProvider = appsProvider;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.threading = threading;
        this.assistant = LazyJVM.m27662b(i.f5610e);
        this.httpCertificateAssistant = new HttpCertificateAssistant(storage, configurations);
        this.stateSync = new Object();
        this.singleThreadForPermissions = threading.mo34954b("https-filtering-manager-permissions");
        bus.mo35002b(Reflection.m34216b(CheckHttpsCaEvent.class), false, false, true, new C11800a(this));
        bus.mo35002b(Reflection.m34216b(AppsProvider.e.class), false, false, true, new C11801b(this));
        f5582q.info("HTTPS filtering manager is initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Gb */
    public final void m6609Gb(AppsProvider.e event) {
        this.singleThreadForPermissions.mo34931d(new p(event));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: A1 */
    public void mo6545A1(HttpsFilteringMode value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2195A1(value);
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: A5, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(HttpsFilteringSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        Intrinsics3.m34267g(params, "params");
        Boolean httpsFilteringEnabled = params.getHttpsFilteringEnabled();
        if (httpsFilteringEnabled != null && !Intrinsics3.m34262b(this.storage.mo2218W3(), httpsFilteringEnabled)) {
            this.storage.mo2221Z3(httpsFilteringEnabled);
        }
        Boolean filterWithEvCertificate = params.getFilterWithEvCertificate();
        if (filterWithEvCertificate != null && mo6553F() != (zBooleanValue6 = filterWithEvCertificate.booleanValue())) {
            mo6558K4(zBooleanValue6);
        }
        HttpsFilteringMode mode = params.getMode();
        if (mode != null && mo6591v1() != mode) {
            mo6545A1(mode);
        }
        Boolean allowlistEnabled = params.getAllowlistEnabled();
        if (allowlistEnabled != null && m6639T9() != (zBooleanValue5 = allowlistEnabled.booleanValue())) {
            m6629Kb(zBooleanValue5);
        }
        Boolean blocklistEnabled = params.getBlocklistEnabled();
        if (blocklistEnabled != null && m6652wb() != (zBooleanValue4 = blocklistEnabled.booleanValue())) {
            m6631Mb(zBooleanValue4);
        }
        List<String> listM13635c = params.m13635c();
        if (listM13635c != null && !Intrinsics3.m34262b(mo6577eb(), listM13635c)) {
            m6627Ib(listM13635c);
        }
        List<String> listM13638f = params.m13638f();
        if (listM13638f != null && !Intrinsics3.m34262b(mo6573a8(), listM13638f)) {
            m6630Lb(listM13638f);
        }
        List<String> listM13640h = params.m13640h();
        if (listM13640h != null && !Intrinsics3.m34262b(mo6592w2(), listM13640h)) {
            m6633Nb(listM13640h);
        }
        List<String> listM13642j = params.m13642j();
        if (listM13642j != null && !Intrinsics3.m34262b(m6620Bb(), listM13642j)) {
            m6635Pb(listM13642j);
        }
        List<String> listM13636d = params.m13636d();
        if (listM13636d != null && !Intrinsics3.m34262b(mo6551E(), listM13636d)) {
            m6628Jb(listM13636d);
        }
        List<String> listM13641i = params.m13641i();
        if (listM13641i != null && !Intrinsics3.m34262b(m6619Ab(), listM13641i)) {
            m6634Ob(listM13641i);
        }
        List<String> listM13643k = params.m13643k();
        if (listM13643k != null && !Intrinsics3.m34262b(m6622Cb(), listM13643k)) {
            m6636Qb(listM13643k);
        }
        List<String> listM13645m = params.m13645m();
        if (listM13645m != null && !Intrinsics3.m34262b(m6623Db(), listM13645m)) {
            m6637Rb(listM13645m);
        }
        List<String> listM13646n = params.m13646n();
        if (listM13646n != null && !Intrinsics3.m34262b(m6624Eb(), listM13646n)) {
            m6638Sb(listM13646n);
        }
        Boolean enableEch = params.getEnableEch();
        if (enableEch != null && mo6560M1() != (zBooleanValue3 = enableEch.booleanValue())) {
            mo6561Na(zBooleanValue3);
        }
        Boolean http3FilteringEnabled = params.getHttp3FilteringEnabled();
        if (http3FilteringEnabled != null && mo6582o2() != (zBooleanValue2 = http3FilteringEnabled.booleanValue())) {
            mo6594x6(zBooleanValue2);
        }
        Boolean ocspCheckEnabled = params.getOcspCheckEnabled();
        if (ocspCheckEnabled != null && mo6550D3() != (zBooleanValue = ocspCheckEnabled.booleanValue())) {
            mo6587t9(zBooleanValue);
        }
        WorkExecutor2.m34992a(this.singleThreadForPermissions, new h(params, this)).m35048c();
    }

    /* JADX INFO: renamed from: Ab */
    public List<String> m6619Ab() {
        List<String> listMo2209N3 = this.storage.mo2209N3();
        return listMo2209N3 == null ? m6649fa().m6664g() : listMo2209N3;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: B4 */
    public HttpsFilteringState mo6546B4() {
        HttpsFilteringState httpsFilteringState = new HttpsFilteringState(m6625Fb(), this.httpCertificateAssistant.m6517o());
        m6641Ub(httpsFilteringState);
        return httpsFilteringState;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: B6 */
    public Future<Unit> mo6547B6(List<Integer> uids, Function1<? super List<String>, Boolean> getFilterHttpsTraffic) {
        Intrinsics3.m34267g(uids, "uids");
        Intrinsics3.m34267g(getFilterHttpsTraffic, "getFilterHttpsTraffic");
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new z(uids, getFilterHttpsTraffic));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: B8 */
    public FilteringExclusion mo6548B8(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        return this.permissionsProvider.m3076m(PermissionsProvider.e.HttpsFiltering, packageName);
    }

    /* JADX INFO: renamed from: Bb */
    public List<String> m6620Bb() {
        List<String> listMo2212Q3 = this.storage.mo2212Q3();
        return listMo2212Q3 == null ? m6649fa().m6665h() : listMo2212Q3;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: C1 */
    public Map<Integer, FilteringPermissionsBundle> mo6549C1() {
        return (Map) WorkExecutor2.m34992a(this.singleThreadForPermissions, new q()).m35048c();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: C7, reason: merged with bridge method [inline-methods] */
    public HttpsFilteringSettingsImpExData mo1066sb() {
        Boolean boolMo2218W3 = this.storage.mo2218W3();
        Boolean boolValueOf = Boolean.valueOf(mo6553F());
        HttpsFilteringMode httpsFilteringModeMo6591v1 = mo6591v1();
        Boolean boolValueOf2 = Boolean.valueOf(m6639T9());
        Boolean boolValueOf3 = Boolean.valueOf(m6652wb());
        List<String> listMo6577eb = mo6577eb();
        List<String> listMo6573a8 = mo6573a8();
        List<String> listMo6592w2 = mo6592w2();
        List<String> listM6620Bb = m6620Bb();
        List<String> listMo6551E = mo6551E();
        List<String> listM6619Ab = m6619Ab();
        List<String> listM6622Cb = m6622Cb();
        List<String> listM6623Db = m6623Db();
        List<String> listM6624Eb = m6624Eb();
        Boolean boolValueOf4 = Boolean.valueOf(mo6560M1());
        Boolean boolValueOf5 = Boolean.valueOf(mo6582o2());
        Boolean boolValueOf6 = Boolean.valueOf(mo6550D3());
        Collection<FilteringPermissionsBundle> collectionValues = mo6549C1().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            FilteringPermissionsBundle filteringPermissionsBundle = (FilteringPermissionsBundle) it.next();
            List<String> listM40673d = filteringPermissionsBundle.m40673d();
            Iterator it2 = it;
            List<String> list = listM6623Db;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM40673d, 10));
            for (Iterator it3 = listM40673d.iterator(); it3.hasNext(); it3 = it3) {
                arrayList2.add(Tuples3.m27680a((String) it3.next(), filteringPermissionsBundle.getFilterHttpsTraffic()));
            }
            MutableCollections.m28640C(arrayList, arrayList2);
            it = it2;
            listM6623Db = list;
        }
        return new HttpsFilteringSettingsImpExData(boolMo2218W3, boolValueOf, httpsFilteringModeMo6591v1, boolValueOf2, boolValueOf3, listMo6577eb, listMo6573a8, listMo6592w2, listM6620Bb, listMo6551E, listM6619Ab, listM6622Cb, listM6623Db, listM6624Eb, boolValueOf4, boolValueOf5, boolValueOf6, Maps2.m28289s(arrayList));
    }

    /* JADX INFO: renamed from: Cb */
    public List<String> m6622Cb() {
        List<String> listMo2219X3 = this.storage.mo2219X3();
        return listMo2219X3 == null ? m6649fa().m6666i() : listMo2219X3;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: D3 */
    public boolean mo6550D3() {
        Boolean boolMo2196D3 = this.storage.mo2196D3();
        return boolMo2196D3 != null ? boolMo2196D3.booleanValue() : m6649fa().m6676s();
    }

    /* JADX INFO: renamed from: Db */
    public List<String> m6623Db() {
        List<String> listMo2206L3 = this.storage.mo2206L3();
        return listMo2206L3 == null ? m6649fa().m6670m() : listMo2206L3;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: E */
    public List<String> mo6551E() {
        List<String> listMo2197E = this.storage.mo2197E();
        return listMo2197E == null ? m6649fa().m6659b() : listMo2197E;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: E8 */
    public void mo6552E8(Uri uri, SecurityCertificateType certificateType) {
        Intrinsics3.m34267g(certificateType, "certificateType");
        this.threading.getBackground().mo34931d(new o(certificateType, uri));
    }

    /* JADX INFO: renamed from: Eb */
    public List<String> m6624Eb() {
        List<String> listMo2227f4 = this.storage.mo2227f4();
        return listMo2227f4 == null ? m6649fa().m6671n() : listMo2227f4;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: F */
    public boolean mo6553F() {
        Boolean boolMo2199F = this.storage.mo2199F();
        return boolMo2199F != null ? boolMo2199F.booleanValue() : m6649fa().m6672o();
    }

    /* JADX INFO: renamed from: Fb */
    public final boolean m6625Fb() {
        Boolean boolMo2218W3 = this.storage.mo2218W3();
        return boolMo2218W3 != null ? boolMo2218W3.booleanValue() : m6649fa().m6674q();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: G1 */
    public HttpsFilteringManager.ParamsForNetworkEnvironment mo6554G1() {
        return new HttpsFilteringManager.ParamsForNetworkEnvironment(mo6546B4());
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: H4 */
    public boolean mo6555H4(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (m6622Cb().contains(rule)) {
                return false;
            }
        } else if (m6619Ab().contains(rule) && m6620Bb().contains(rule)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: Hb */
    public final void m6626Hb(CheckHttpsCaEvent event) {
        f5582q.debug("HTTPS CA state may changed, let's reset the cache");
        this.httpCertificateAssistant.m6501F();
        m6641Ub(new HttpsFilteringState(m6625Fb(), this.httpCertificateAssistant.m6517o()));
    }

    /* JADX INFO: renamed from: Ib */
    public final void m6627Ib(List<String> list) {
        this.storage.mo2224c4(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: J4 */
    public HttpsCertificateMoveResult mo6556J4() {
        return this.httpCertificateAssistant.m6510h();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: J7 */
    public void mo6557J7(HttpsFilteringMode mode, String rule, int index) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        if (mode == HttpsFilteringMode.AllExceptDomainsFromList && mo6577eb().contains(rule)) {
            m6644Xb(new f(rule));
            return;
        }
        g gVar = new g(index, rule);
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            m6642Vb(gVar);
        } else {
            if (i10 != 2) {
                return;
            }
            m6643Wb(gVar);
        }
    }

    /* JADX INFO: renamed from: Jb */
    public final void m6628Jb(List<String> list) {
        this.storage.mo2222a4(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: K4 */
    public void mo6558K4(boolean z9) {
        this.storage.mo2201G3(Boolean.valueOf(z9));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: K5 */
    public String mo6559K5(SecurityCertificateType certificateType) {
        Intrinsics3.m34267g(certificateType, "certificateType");
        return m6654yb(certificateType) + "_" + new SimpleDateFormat("ddMM_HHmmss", Locale.US).format(new Date()) + ".crt";
    }

    /* JADX INFO: renamed from: Kb */
    public void m6629Kb(boolean z9) {
        this.storage.mo2205K3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Lb */
    public final void m6630Lb(List<String> list) {
        this.storage.mo2216U3(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: M1 */
    public boolean mo6560M1() {
        Boolean boolMo2207M1 = this.storage.mo2207M1();
        return boolMo2207M1 != null ? boolMo2207M1.booleanValue() : m6649fa().m6667j();
    }

    /* JADX INFO: renamed from: Mb */
    public void m6631Mb(boolean z9) {
        this.storage.mo2214S3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: N6 */
    public List<String> m6632N6() {
        List listM28170D0 = _Collections.m28170D0(_Collections.m28170D0(_Collections.m28170D0(_Collections.m28174H0(mo6577eb(), mo6551E()), _Collections.m28202d1(m6619Ab())), _Collections.m28202d1(m6620Bb())), _Collections.m28202d1(mo6592w2()));
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28170D0, 10));
        Iterator it = listM28170D0.iterator();
        while (it.hasNext()) {
            arrayList.add(m6651s6((String) it.next(), true));
        }
        return arrayList;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: Na */
    public void mo6561Na(boolean z9) {
        this.storage.mo2200F3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: Nb */
    public final void m6633Nb(List<String> list) {
        this.storage.mo2203I3(list);
    }

    /* JADX INFO: renamed from: Ob */
    public final void m6634Ob(List<String> list) {
        this.storage.mo2229h4(list);
    }

    /* JADX INFO: renamed from: Pb */
    public final void m6635Pb(List<String> list) {
        this.storage.mo2226e4(list);
    }

    /* JADX INFO: renamed from: Qb */
    public final void m6636Qb(List<String> list) {
        this.storage.mo2211P3(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: R2 */
    public HttpsFilteringManager.ParamsForProtection mo6562R2() {
        List<String> listM6632N6;
        HttpsFilteringState httpsFilteringStateMo6546B4 = mo6546B4();
        int i10 = e.f5601a[mo6591v1().ordinal()];
        if (i10 == 1) {
            listM6632N6 = m6632N6();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listM6632N6 = m6650o7();
        }
        HttpsFilteringManager.ParamsForProtection paramsForProtection = new HttpsFilteringManager.ParamsForProtection(mo6591v1(), httpsFilteringStateMo6546B4, listM6632N6, mo6553F(), mo6560M1(), mo6550D3(), m6649fa().m6668k(), m6649fa().m6669l(), mo6582o2());
        HttpsFilteringState httpsFilteringState = paramsForProtection.getHttpsFilteringState();
        if (httpsFilteringState.m6684e() && httpsFilteringState.getHttpsFilteringEnabled()) {
            return paramsForProtection;
        }
        return null;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: R7 */
    public synchronized void mo6563R7(boolean state) {
        f5582q.info("Request 'enable/disable HTTPS filtering' received, the current state is " + this.storage.mo2218W3() + ", the new one is " + state);
        if (m6625Fb() == state) {
            return;
        }
        m6640Tb(state);
    }

    /* JADX INFO: renamed from: Rb */
    public final void m6637Rb(List<String> list) {
        this.storage.mo2204J3(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: S8 */
    public List<String> mo6564S8() {
        List<FilteringExclusion> listM3077n = this.permissionsProvider.m3077n();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3077n, 10));
        Iterator<T> it = listM3077n.iterator();
        while (it.hasNext()) {
            arrayList.add(((FilteringExclusion) it.next()).getPackageName());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Sb */
    public final void m6638Sb(List<String> list) {
        this.storage.mo2210O3(list);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: T4 */
    public void mo6565T4() {
        this.storage.mo2201G3(null);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: T6 */
    public Future<Unit> mo6566T6(int uid, Function1<? super List<String>, Boolean> getFilterHttpsTraffic) {
        Intrinsics3.m34267g(getFilterHttpsTraffic, "getFilterHttpsTraffic");
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new y(uid, getFilterHttpsTraffic));
    }

    /* JADX INFO: renamed from: T9 */
    public boolean m6639T9() {
        Boolean boolMo2215T3 = this.storage.mo2215T3();
        return boolMo2215T3 != null ? boolMo2215T3.booleanValue() : m6649fa().m6660c();
    }

    /* JADX INFO: renamed from: Tb */
    public final void m6640Tb(boolean z9) {
        this.storage.mo2221Z3(Boolean.valueOf(z9));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: Ua */
    public boolean mo6567Ua(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            return m6623Db().contains(rule);
        }
        if (i10 == 2) {
            return m6624Eb().contains(rule);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: Ub */
    public final void m6641Ub(HttpsFilteringState httpsFilteringState) {
        synchronized (this.stateSync) {
            try {
                if (!Intrinsics3.m34262b(this.httpsFilteringState, httpsFilteringState)) {
                    f5582q.info("HTTPS Filtering state changed, old: " + this.httpsFilteringState + ", new: " + httpsFilteringState);
                    this.httpsFilteringState = httpsFilteringState;
                    this.bus.mo35001a(Reflection.m34216b(HttpsFilteringStateChangedEvent.class), HttpsFilteringStateChangedEvent.f5664a);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: V7 */
    public Intent mo6568V7(SecurityCertificateType certificateType) {
        Intent intentCreateInstallIntent;
        Intrinsics3.m34267g(certificateType, "certificateType");
        CertKeyPair certKeyPairM6653xb = m6653xb(certificateType);
        String strM6655zb = m6655zb(certificateType);
        AsyncLoggerDecorator asyncLoggerDecorator = f5582q;
        asyncLoggerDecorator.info("Request 'create an intent to install CA " + strM6655zb + " to the system' received");
        if (certKeyPairM6653xb != null) {
            try {
                byte[] bArrM6483a = certKeyPairM6653xb.m6483a();
                if (bArrM6483a != null) {
                    intentCreateInstallIntent = KeyChain.createInstallIntent();
                    intentCreateInstallIntent.putExtra(Action.NAME_ATTRIBUTE, strM6655zb);
                    intentCreateInstallIntent.putExtra("CERT", bArrM6483a);
                    if (intentCreateInstallIntent == null) {
                        return null;
                    }
                    this.httpCertificateAssistant.m6501F();
                    return intentCreateInstallIntent;
                }
            } catch (Throwable th) {
                f5582q.error("Error while creating an 'install CA to System' intent for " + strM6655zb, th);
                intentCreateInstallIntent = null;
            }
        }
        asyncLoggerDecorator.warn("Can't create an intent to install CA " + strM6655zb + " to the system: can't get the certificate or it is null");
        return null;
    }

    /* JADX INFO: renamed from: Vb */
    public final void m6642Vb(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(mo6551E());
        block.invoke(listM28198b1);
        m6628Jb(listM28198b1);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: W7 */
    public void mo6569W7(HttpsFilteringMode mode, String rule, boolean enabled) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        A a10 = new A(enabled, rule);
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            m6645Yb(a10);
            m6646Zb(a10);
        } else {
            if (i10 != 2) {
                return;
            }
            m6647ac(a10);
        }
    }

    /* JADX INFO: renamed from: Wb */
    public final void m6643Wb(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(mo6573a8());
        block.invoke(listM28198b1);
        m6630Lb(listM28198b1);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: Xa */
    public void mo6570Xa() {
        this.storage.mo2200F3(null);
    }

    /* JADX INFO: renamed from: Xb */
    public final void m6644Xb(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(mo6592w2());
        block.invoke(listM28198b1);
        m6633Nb(listM28198b1);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: Y6 */
    public void mo6571Y6() {
        this.storage.mo2195A1(null);
    }

    /* JADX INFO: renamed from: Yb */
    public final void m6645Yb(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(m6619Ab());
        block.invoke(listM28198b1);
        m6634Ob(listM28198b1);
    }

    /* JADX INFO: renamed from: Zb */
    public final void m6646Zb(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(m6620Bb());
        block.invoke(listM28198b1);
        m6635Pb(listM28198b1);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: a4 */
    public List<String> mo6572a4() {
        return this.permissionsProvider.m3078o();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: a8 */
    public List<String> mo6573a8() {
        List<String> listMo2223b4 = this.storage.mo2223b4();
        if (listMo2223b4 != null) {
            return listMo2223b4;
        }
        List<String> listM39881e = AssetsProvider.f41761a.m39881e("/preset/https/ssl_block_list.txt", true);
        return listM39881e == null ? m6649fa().m6661d() : listM39881e;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: aa */
    public boolean mo6574aa(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return mo6573a8().contains(rule);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (mo6551E().contains(rule)) {
            return true;
        }
        return mo6577eb().contains(rule) && !mo6592w2().contains(rule);
    }

    /* JADX INFO: renamed from: ac */
    public final void m6647ac(Function1<? super List<String>, Unit> block) {
        List<String> listM28198b1 = _Collections.m28198b1(m6622Cb());
        block.invoke(listM28198b1);
        m6636Qb(listM28198b1);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: b6 */
    public void mo6575b6(HttpsFilteringSettingsFromLink httpsFilteringSettingsFromLink) {
        Intrinsics3.m34267g(httpsFilteringSettingsFromLink, "httpsFilteringSettingsFromLink");
        Boolean httpsFilteringEnabled = httpsFilteringSettingsFromLink.getHttpsFilteringEnabled();
        if (httpsFilteringEnabled == null || Intrinsics3.m34262b(this.storage.mo2218W3(), httpsFilteringEnabled)) {
            return;
        }
        this.storage.mo2221Z3(httpsFilteringEnabled);
    }

    /* JADX INFO: renamed from: bc */
    public final void m6648bc(HttpsFilteringMode mode, Function1<? super List<String>, Unit> block) {
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            List<String> listM28198b1 = _Collections.m28198b1(m6623Db());
            block.invoke(listM28198b1);
            m6637Rb(listM28198b1);
        } else {
            if (i10 != 2) {
                return;
            }
            List<String> listM28198b2 = _Collections.m28198b1(m6624Eb());
            block.invoke(listM28198b2);
            m6638Sb(listM28198b2);
        }
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: c8 */
    public int mo6576c8(HttpsFilteringMode mode, String rule) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        Ref2 ref2 = new Ref2();
        ref2.f36705e = -1;
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            m6642Vb(new r(ref2, rule, this));
            m6645Yb(new s(rule));
        } else if (i10 == 2) {
            m6643Wb(new t(ref2, rule));
            m6647ac(new u(rule));
        }
        m6648bc(mode, new v(rule));
        return ref2.f36705e;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: eb */
    public List<String> mo6577eb() {
        List<String> listMo2220Y3 = this.storage.mo2220Y3();
        if (listMo2220Y3 != null) {
            return listMo2220Y3;
        }
        List<String> listM39881e = AssetsProvider.f41761a.m39881e("/preset/https/ssl_allow_list.txt", true);
        return listM39881e == null ? m6649fa().m6658a() : listM39881e;
    }

    /* JADX INFO: renamed from: fa */
    public final c m6649fa() {
        return (c) this.assistant.getValue();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: i7 */
    public Future<Unit> mo6578i7() {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new x());
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: j8 */
    public void mo6579j8() {
        this.storage.mo2221Z3(null);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: k9 */
    public HttpsCertificateRemoveResult mo6580k9(SecurityCertificateType certificateType) {
        Intrinsics3.m34267g(certificateType, "certificateType");
        HttpsCertificateRemoveResult httpsCertificateRemoveResultM6498C = this.httpCertificateAssistant.m6498C(certificateType);
        f5582q.debug("HTTPS CA " + certificateType.name() + " remove result: " + httpsCertificateRemoveResultM6498C.getMessageForLog());
        return httpsCertificateRemoveResultM6498C;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: m4 */
    public HttpsFilteringChecker mo6581m4() {
        return new HttpsFilteringChecker(mo6546B4(), mo6549C1(), mo6572a4(), this.processInfoProvider);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: o2 */
    public boolean mo6582o2() {
        Boolean boolMo2230o2 = this.storage.mo2230o2();
        return boolMo2230o2 != null ? boolMo2230o2.booleanValue() : m6649fa().m6673p();
    }

    /* JADX INFO: renamed from: o7 */
    public List<String> m6650o7() {
        List listM28170D0 = _Collections.m28170D0(mo6573a8(), _Collections.m28202d1(m6622Cb()));
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28170D0, 10));
        Iterator it = listM28170D0.iterator();
        while (it.hasNext()) {
            arrayList.add(m6651s6((String) it.next(), false));
        }
        return arrayList;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: p8 */
    public Future<Unit> mo6583p8(int uid) {
        return WorkExecutor2.m34992a(this.singleThreadForPermissions, new w(uid));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: p9 */
    public void mo6584p9() {
        this.storage.mo2228g4(null);
    }

    /* JADX INFO: renamed from: s6 */
    public final String m6651s6(String str, boolean z9) {
        if (!z9) {
            if (!m6624Eb().contains(str)) {
                return str;
            }
            return "\"" + str + "\"";
        }
        if (!m6623Db().contains(str)) {
            return str;
        }
        if (Strings2.m9018P(str, "$app=", false, 2, null)) {
            return "\"" + StringsJVM.m8984G(str, "$app", "\"$app", false, 4, null);
        }
        return "\"" + str + "\"";
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: s7 */
    public void mo6585s7() {
        this.httpCertificateAssistant.m6507e();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: t4 */
    public void mo6586t4(HttpsFilteringMode mode, String rule, boolean excludeSubdomains) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(rule, "rule");
        m6648bc(mode, new B(excludeSubdomains, rule));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: t9 */
    public void mo6587t9(boolean z9) {
        this.storage.mo2225d4(Boolean.valueOf(z9));
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: ta */
    public void mo6588ta() {
        this.httpCertificateAssistant.m6508f();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: u4 */
    public void mo6589u4() {
        this.storage.mo2225d4(null);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: u7 */
    public void mo6590u7(HttpsFilteringMode mode) {
        Intrinsics3.m34267g(mode, "mode");
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            this.storage.mo2211P3(null);
            this.storage.mo2210O3(null);
            this.storage.mo2216U3(null);
            return;
        }
        this.storage.mo2226e4(null);
        this.storage.mo2229h4(null);
        this.storage.mo2222a4(null);
        this.storage.mo2204J3(null);
        this.storage.mo2203I3(null);
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: v1 */
    public HttpsFilteringMode mo6591v1() {
        HttpsFilteringMode httpsFilteringModeMo2231v1 = this.storage.mo2231v1();
        return httpsFilteringModeMo2231v1 == null ? m6649fa().m6675r() : httpsFilteringModeMo2231v1;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: w2 */
    public List<String> mo6592w2() {
        List<String> listMo2232w2 = this.storage.mo2232w2();
        return listMo2232w2 == null ? m6649fa().m6663f() : listMo2232w2;
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: w4 */
    public void mo6593w4(HttpsFilteringMode mode, String oldRule, String newRule, boolean excludeSubdomains) {
        Intrinsics3.m34267g(mode, "mode");
        Intrinsics3.m34267g(oldRule, "oldRule");
        Intrinsics3.m34267g(newRule, "newRule");
        Ref2 ref2 = new Ref2();
        ref2.f36705e = -1;
        int i10 = e.f5601a[mode.ordinal()];
        if (i10 == 1) {
            m6642Vb(new j(ref2, oldRule, this, newRule));
            m6644Xb(new k(oldRule));
            m6642Vb(new l(oldRule, newRule));
        } else if (i10 == 2) {
            m6643Wb(new m(ref2, oldRule, newRule));
        }
        m6648bc(mode, new n(oldRule, excludeSubdomains, newRule));
    }

    /* JADX INFO: renamed from: wb */
    public boolean m6652wb() {
        Boolean boolMo2217V3 = this.storage.mo2217V3();
        return boolMo2217V3 != null ? boolMo2217V3.booleanValue() : m6649fa().m6662e();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: x6 */
    public void mo6594x6(boolean z9) {
        this.storage.mo2228g4(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: xb */
    public final CertKeyPair m6653xb(SecurityCertificateType securityCertificateType) {
        int i10 = e.f5602b[securityCertificateType.ordinal()];
        if (i10 == 1) {
            return this.httpCertificateAssistant.m6524v();
        }
        if (i10 == 2) {
            return this.httpCertificateAssistant.m6519q();
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p090J.HttpsFilteringManager
    /* JADX INFO: renamed from: y7 */
    public boolean mo6595y7(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        return this.permissionsProvider.m3083t(packageName);
    }

    /* JADX INFO: renamed from: yb */
    public final String m6654yb(SecurityCertificateType securityCertificateType) {
        int i10 = e.f5602b[securityCertificateType.ordinal()];
        if (i10 == 1) {
            return this.configurations.getHttpsCAFileName();
        }
        if (i10 == 2) {
            return this.configurations.getIntermediateHttpsCAFileName();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: zb */
    public final String m6655zb(SecurityCertificateType securityCertificateType) {
        int i10 = e.f5602b[securityCertificateType.ordinal()];
        if (i10 == 1) {
            return this.configurations.getCertificateNameInSystem();
        }
        if (i10 == 2) {
            return this.configurations.getIntermediateCertificateNameInSystem();
        }
        throw new NoWhenBranchMatchedException();
    }
}
