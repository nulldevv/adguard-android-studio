package p414q4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text.TextBlockGravity;
import p012B2.ColorExtensions;
import p012B2.ColorStateListExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p175T3.FontStyleExtensions;
import p175T3.ViewExtensionsForState;
import p374m4.C6579c;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bl\b&\u0018\u00002\u00020\u0001B½\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0013\u0012\u0006\u0010\u001f\u001a\u00020\u0013\u0012\u0006\u0010 \u001a\u00020\u0004\u0012\u0006\u0010!\u001a\u00020\u0017\u0012\b\u0010\"\u001a\u0004\u0018\u00010\t\u0012\b\u0010#\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010$\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010%\u001a\u00020\u000e\u0012\b\b\u0001\u0010&\u001a\u00020\u0004\u0012\u0006\u0010'\u001a\u00020\u0004\u0012\u0006\u0010(\u001a\u00020\u0013\u0012\u0006\u0010)\u001a\u00020\u0004\u0012\u0006\u0010*\u001a\u00020\u0017\u0012\b\b\u0001\u0010+\u001a\u00020\u0004\u0012\b\b\u0001\u0010,\u001a\u00020\u0004\u0012\b\b\u0001\u0010-\u001a\u00020\u0004\u0012\b\b\u0001\u0010.\u001a\u00020\u0004\u0012\b\b\u0001\u0010/\u001a\u00020\u0004\u0012\b\b\u0001\u00100\u001a\u00020\u0004\u0012\b\b\u0001\u00101\u001a\u00020\u0004\u0012\b\b\u0001\u00102\u001a\u00020\u0004\u0012\u0006\u00104\u001a\u000203\u0012\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605\u0012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001308¢\u0006\u0004\b:\u0010;J%\u0010=\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b?\u0010>J%\u0010@\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b@\u0010>J%\u0010A\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\bA\u0010>J\u000f\u0010B\u001a\u00020<H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\bD\u0010EJ#\u0010I\u001a\u00020<*\u00020F2\u0006\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020<2\u0006\u0010K\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020<2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bR\u0010SJ\u0019\u0010T\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bT\u0010SJ\u0019\u0010U\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bU\u0010SJ\u0019\u0010W\u001a\u00020<2\b\b\u0001\u0010V\u001a\u00020\u0004H\u0004¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u00020<2\b\b\u0001\u0010V\u001a\u00020\u0004H\u0004¢\u0006\u0004\bY\u0010XJ\u0017\u0010[\u001a\u00020<2\u0006\u0010Z\u001a\u00020\u0004H\u0004¢\u0006\u0004\b[\u0010XJ\u0019\u0010^\u001a\u00020<2\b\u0010]\u001a\u0004\u0018\u00010\\H\u0004¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u00020<2\b\u0010]\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020<2\b\b\u0001\u0010b\u001a\u00020\u0004H\u0004¢\u0006\u0004\bc\u0010XJ\u0019\u0010e\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\be\u0010XJ\u0019\u0010f\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\bf\u0010XJ\u0017\u0010i\u001a\u00020<2\u0006\u0010h\u001a\u00020gH\u0004¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020<2\u0006\u0010k\u001a\u00020\u0004H\u0004¢\u0006\u0004\bl\u0010XJ\u0017\u0010n\u001a\u00020<2\u0006\u0010m\u001a\u00020\u0017H\u0004¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020<2\u0006\u0010Z\u001a\u00020\u0004H\u0004¢\u0006\u0004\bp\u0010XJ\u0019\u0010r\u001a\u00020<2\b\u0010q\u001a\u0004\u0018\u00010\\H\u0004¢\u0006\u0004\br\u0010_J\u0019\u0010s\u001a\u00020<2\b\u0010q\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\bs\u0010aJ\u0019\u0010t\u001a\u00020<2\b\b\u0001\u0010b\u001a\u00020\u0004H\u0004¢\u0006\u0004\bt\u0010XJ\u0019\u0010u\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\bu\u0010XJ\u0019\u0010v\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\bv\u0010XJ\u0019\u0010w\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\bw\u0010XJ\u0017\u0010x\u001a\u00020<2\u0006\u0010h\u001a\u00020gH\u0004¢\u0006\u0004\bx\u0010jJ\u0017\u0010y\u001a\u00020<2\u0006\u0010k\u001a\u00020\u0004H\u0004¢\u0006\u0004\by\u0010XJ\u0017\u0010z\u001a\u00020<2\u0006\u0010m\u001a\u00020\u0017H\u0004¢\u0006\u0004\bz\u0010oJ\u0019\u0010{\u001a\u00020<2\b\u0010\"\u001a\u0004\u0018\u00010\\H\u0004¢\u0006\u0004\b{\u0010_J\u0019\u0010|\u001a\u00020<2\b\b\u0001\u0010b\u001a\u00020\u0004H\u0004¢\u0006\u0004\b|\u0010XJ\u0019\u0010}\u001a\u00020<2\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b}\u0010aJ\u0019\u0010~\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\b~\u0010XJ\u0019\u0010\u007f\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u007f\u0010XJ\u001b\u0010\u0080\u0001\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0080\u0001\u0010XJ\u001b\u0010\u0081\u0001\u001a\u00020<2\b\b\u0001\u0010d\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0081\u0001\u0010XJ\u0019\u0010\u0082\u0001\u001a\u00020<2\u0006\u0010h\u001a\u00020gH\u0004¢\u0006\u0005\b\u0082\u0001\u0010jJ\u0019\u0010\u0083\u0001\u001a\u00020<2\u0006\u0010k\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0083\u0001\u0010XJ\u0019\u0010\u0084\u0001\u001a\u00020<2\u0006\u0010m\u001a\u00020\u0017H\u0004¢\u0006\u0005\b\u0084\u0001\u0010oJ\u0019\u0010\u0085\u0001\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0085\u0001\u0010MJ\u0019\u0010\u0086\u0001\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0086\u0001\u0010MJ\u0019\u0010\u0087\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0087\u0001\u0010MJ\u0019\u0010\u0088\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0088\u0001\u0010MJ\u0019\u0010\u0089\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0089\u0001\u0010MJ\u0011\u0010\u008a\u0001\u001a\u00020<H\u0004¢\u0006\u0005\b\u008a\u0001\u0010CR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b@\u0010\u008b\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0086\u0001R\u0015\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010\u0086\u0001R\u0015\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010\u0086\u0001R\u0015\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b{\u0010\u0086\u0001R)\u0010\n\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0089\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0005\b\u008f\u0001\u0010aR)\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b~\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\r\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0086\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0005\b\u0097\u0001\u0010XR&\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bY\u0010v\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R&\u0010\u0010\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bU\u0010\u0086\u0001\u001a\u0006\b\u009c\u0001\u0010\u0096\u0001\"\u0005\b\u009d\u0001\u0010XR'\u0010\u0011\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010\u0086\u0001\u001a\u0006\b\u009e\u0001\u0010\u0096\u0001\"\u0005\b\u009f\u0001\u0010XR&\u0010\u0012\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u007f\u0010\u0086\u0001\u001a\u0006\b \u0001\u0010\u0096\u0001\"\u0005\b¡\u0001\u0010XR'\u0010\u0014\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0005\b¥\u0001\u0010MR\u0018\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010¢\u0001R\u0018\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0086\u0001R\u0017\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010¦\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bt\u0010\u008c\u0001\u001a\u0006\b§\u0001\u0010\u008e\u0001\"\u0005\b¨\u0001\u0010aR)\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bs\u0010\u0090\u0001\u001a\u0006\b©\u0001\u0010\u0092\u0001\"\u0006\bª\u0001\u0010\u0094\u0001R)\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\br\u0010\u0090\u0001\u001a\u0006\b«\u0001\u0010\u0092\u0001\"\u0006\b¬\u0001\u0010\u0094\u0001R'\u0010\u001c\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0088\u0001\u0010v\u001a\u0006\b\u00ad\u0001\u0010\u0099\u0001\"\u0006\b®\u0001\u0010\u009b\u0001R&\u0010\u001d\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bu\u0010\u0086\u0001\u001a\u0006\b¯\u0001\u0010\u0096\u0001\"\u0005\b°\u0001\u0010XR&\u0010\u001e\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bw\u0010¢\u0001\u001a\u0006\b±\u0001\u0010¤\u0001\"\u0005\b²\u0001\u0010MR\u0017\u0010\u001f\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010¢\u0001R\u0017\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0086\u0001R\u0017\u0010!\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bv\u0010¦\u0001R(\u0010\"\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\by\u0010\u008c\u0001\u001a\u0006\b³\u0001\u0010\u008e\u0001\"\u0005\b´\u0001\u0010aR)\u0010#\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bx\u0010\u0090\u0001\u001a\u0006\bµ\u0001\u0010\u0092\u0001\"\u0006\b¶\u0001\u0010\u0094\u0001R*\u0010$\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0090\u0001\u001a\u0006\b·\u0001\u0010\u0092\u0001\"\u0006\b¸\u0001\u0010\u0094\u0001R&\u0010%\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b[\u0010v\u001a\u0006\b¹\u0001\u0010\u0099\u0001\"\u0006\bº\u0001\u0010\u009b\u0001R&\u0010&\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bc\u0010\u0086\u0001\u001a\u0006\b»\u0001\u0010\u0096\u0001\"\u0005\b¼\u0001\u0010XR&\u0010'\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b`\u0010\u0086\u0001\u001a\u0006\b½\u0001\u0010\u0096\u0001\"\u0005\b¾\u0001\u0010XR&\u0010(\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b^\u0010¢\u0001\u001a\u0006\b¿\u0001\u0010¤\u0001\"\u0005\bÀ\u0001\u0010MR\u0018\u0010)\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R\u0017\u0010*\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010¦\u0001R\u0017\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bf\u0010\u0086\u0001R\u0017\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010\u0086\u0001R\u0017\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0086\u0001R\u0017\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u0086\u0001R\u0018\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R\u0017\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bl\u0010\u0086\u0001R\u0017\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u0086\u0001R\u0018\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bp\u0010Á\u0001R\u001b\u00109\u001a\b\u0012\u0004\u0012\u00020\u0013088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010Â\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010Ã\u0001R\u001b\u0010Æ\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Ã\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010Ã\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Ê\u0001R\u001b\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ê\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001¨\u0006Ó\u0001"}, m19802d2 = {"Lq4/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "textBlockId", "titleId", "summaryId", "noteId", "", "titleText", "Landroid/content/res/ColorStateList;", "titleColor", "titleFontResId", "", "titleSize", "titleMarginTop", "titleCompoundDrawablePadding", "noteCompoundDrawablePadding", "", "titleAllCaps", "titleSingleLine", "titleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "titleEllipsize", "summaryText", "summaryColor", "summaryLinkColor", "summarySize", "summaryMarginTop", "summaryAllCaps", "summarySingleLine", "summaryMaxLines", "summaryEllipsize", "noteText", "noteColor", "noteLinkColor", "noteSize", "noteMarginTop", "noteVisibility", "noteAllCaps", "noteMaxLines", "noteEllipsize", "textPaddingStart", "textPaddingEnd", "textPaddingTop", "textPaddingBottom", "textMarginTop", "textMarginBottom", "textMarginStart", "textMarginEnd", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;", "textBlockGravity", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/Context;IIIILjava/lang/CharSequence;Landroid/content/res/ColorStateList;IFIIIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;IIIIIIIILcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;Lkotlin/jvm/functions/Function1;LB6/a;)V", "Lm6/E;", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "e", DateTokenConverter.CONVERTER_KEY, "Y", "()V", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;)I", "Landroid/widget/TextView;", "state", "allCaps", "w", "(Landroid/widget/TextView;ZZ)V", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "gainFocus", "isParentEnabled", "a", "(ZZ)V", "R", "(Ljava/lang/Boolean;)V", "D", "q", "drawableId", "Q", "(I)V", "p", "visibility", "J", "", "title", "M", "(Ljava/lang/String;)V", "L", "(Ljava/lang/CharSequence;)V", "resId", "K", TypedValues.Custom.S_COLOR, "O", "P", "Landroid/text/method/MovementMethod;", "method", "V", "(Landroid/text/method/MovementMethod;)V", "maxLines", "U", "ellipsize", "S", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "X", "summary", "z", "y", "x", "B", "F", "C", "H", "G", "E", "l", "j", "k", "n", "s", "t", "o", "v", "u", "r", "W", "I", "N", "A", "m", "T", "Landroid/content/Context;", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "setTitleText$common_release", "Landroid/content/res/ColorStateList;", "getTitleColor$common_release", "()Landroid/content/res/ColorStateList;", "setTitleColor$common_release", "(Landroid/content/res/ColorStateList;)V", "getTitleFontResId$common_release", "()I", "setTitleFontResId$common_release", "getTitleSize$common_release", "()F", "setTitleSize$common_release", "(F)V", "getTitleMarginTop$common_release", "setTitleMarginTop$common_release", "getTitleCompoundDrawablePadding$common_release", "setTitleCompoundDrawablePadding$common_release", "getNoteCompoundDrawablePadding$common_release", "setNoteCompoundDrawablePadding$common_release", "Z", "getTitleAllCaps$common_release", "()Z", "setTitleAllCaps$common_release", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "getSummaryText$common_release", "setSummaryText$common_release", "getSummaryColor$common_release", "setSummaryColor$common_release", "getSummaryLinkColor$common_release", "setSummaryLinkColor$common_release", "getSummarySize$common_release", "setSummarySize$common_release", "getSummaryMarginTop$common_release", "setSummaryMarginTop$common_release", "getSummaryAllCaps$common_release", "setSummaryAllCaps$common_release", "getNoteText$common_release", "setNoteText$common_release", "getNoteColor$common_release", "setNoteColor$common_release", "getNoteLinkColor$common_release", "setNoteLinkColor$common_release", "getNoteSize$common_release", "setNoteSize$common_release", "getNoteMarginTop$common_release", "setNoteMarginTop$common_release", "getNoteVisibility$common_release", "setNoteVisibility$common_release", "getNoteAllCaps$common_release", "setNoteAllCaps$common_release", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;", "LB6/a;", "Landroid/widget/TextView;", "titleView", "a0", "summaryView", "b0", "noteView", "c0", "Ljava/lang/Boolean;", "titleViewCustomEnabled", "d0", "summaryViewCustomEnabled", "e0", "noteViewCustomEnabled", "f0", "Landroid/view/View;", "blockView", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractTextBlockWrapper {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public float summarySize;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int summaryMarginTop;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean summaryAllCaps;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean summarySingleLine;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public int summaryMaxLines;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Ellipsize summaryEllipsize;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public CharSequence noteText;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public ColorStateList noteColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public ColorStateList noteLinkColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public float noteSize;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public int noteMarginTop;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public int noteVisibility;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public boolean noteAllCaps;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public int noteMaxLines;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public Ellipsize noteEllipsize;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public int textPaddingStart;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public int textPaddingEnd;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public int textPaddingTop;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public int textPaddingBottom;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public int textMarginTop;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public int textMarginBottom;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public int textMarginStart;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public int textMarginEnd;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public TextBlockGravity textBlockGravity;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final InterfaceC0107a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public TextView summaryView;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public TextView noteView;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public Boolean titleViewCustomEnabled;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public Boolean summaryViewCustomEnabled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public Boolean noteViewCustomEnabled;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public View blockView;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int textBlockId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int titleId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int summaryId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int noteId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public CharSequence titleText;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ColorStateList titleColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int titleFontResId;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public float titleSize;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int titleMarginTop;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int titleCompoundDrawablePadding;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public int noteCompoundDrawablePadding;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean titleAllCaps;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean titleSingleLine;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public int titleMaxLines;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Ellipsize titleEllipsize;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public CharSequence summaryText;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ColorStateList summaryColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ColorStateList summaryLinkColor;

    /* JADX INFO: renamed from: q4.a$a */
    /* JADX INFO: compiled from: AbstractTextBlockWrapper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19778a;

        static {
            int[] iArr = new int[TextBlockGravity.values().length];
            try {
                iArr[TextBlockGravity.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextBlockGravity.Center.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextBlockGravity.Bottom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextBlockGravity.TopOrSingleTitleCenter.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19778a = iArr;
        }
    }

    public AbstractTextBlockWrapper(Context context, @IdRes int i9, @IdRes int i10, @IdRes int i11, @IdRes int i12, CharSequence charSequence, ColorStateList colorStateList, int i13, @Px float f9, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, boolean z9, boolean z10, int i17, Ellipsize titleEllipsize, CharSequence charSequence2, ColorStateList colorStateList2, ColorStateList colorStateList3, @Px float f10, @DimenRes int i18, boolean z11, boolean z12, int i19, Ellipsize summaryEllipsize, CharSequence charSequence3, ColorStateList colorStateList4, ColorStateList colorStateList5, @Px float f11, @DimenRes int i20, int i21, boolean z13, int i22, Ellipsize noteEllipsize, @DimenRes int i23, @DimenRes int i24, @DimenRes int i25, @DimenRes int i26, @DimenRes int i27, @DimenRes int i28, @DimenRes int i29, @DimenRes int i30, TextBlockGravity textBlockGravity, Function1<? super Integer, ? extends View> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(titleEllipsize, "titleEllipsize");
        Intrinsics.m19859f(summaryEllipsize, "summaryEllipsize");
        Intrinsics.m19859f(noteEllipsize, "noteEllipsize");
        Intrinsics.m19859f(textBlockGravity, "textBlockGravity");
        Intrinsics.m19859f(findViewById, "findViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.context = context;
        this.textBlockId = i9;
        this.titleId = i10;
        this.summaryId = i11;
        this.noteId = i12;
        this.titleText = charSequence;
        this.titleColor = colorStateList;
        this.titleFontResId = i13;
        this.titleSize = f9;
        this.titleMarginTop = i14;
        this.titleCompoundDrawablePadding = i15;
        this.noteCompoundDrawablePadding = i16;
        this.titleAllCaps = z9;
        this.titleSingleLine = z10;
        this.titleMaxLines = i17;
        this.titleEllipsize = titleEllipsize;
        this.summaryText = charSequence2;
        this.summaryColor = colorStateList2;
        this.summaryLinkColor = colorStateList3;
        this.summarySize = f10;
        this.summaryMarginTop = i18;
        this.summaryAllCaps = z11;
        this.summarySingleLine = z12;
        this.summaryMaxLines = i19;
        this.summaryEllipsize = summaryEllipsize;
        this.noteText = charSequence3;
        this.noteColor = colorStateList4;
        this.noteLinkColor = colorStateList5;
        this.noteSize = f11;
        this.noteMarginTop = i20;
        this.noteVisibility = i21;
        this.noteAllCaps = z13;
        this.noteMaxLines = i22;
        this.noteEllipsize = noteEllipsize;
        this.textPaddingStart = i23;
        this.textPaddingEnd = i24;
        this.textPaddingTop = i25;
        this.textPaddingBottom = i26;
        this.textMarginTop = i27;
        this.textMarginBottom = i28;
        this.textMarginStart = i29;
        this.textMarginEnd = i30;
        this.textBlockGravity = textBlockGravity;
        this.getParentEnabled = getParentEnabled;
        m23430h(findViewById);
        m23429g(findViewById);
        m23428e(findViewById);
        m23427d(findViewById);
    }

    /* JADX INFO: renamed from: A */
    public final void m23399A(boolean allCaps) {
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: B */
    public final void m23400B(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.summaryColor = colorStateList;
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m23401C(@AttrRes int color) {
        ColorStateList colorStateListM278a = ColorStateListExtensions.m278a(this.context, color);
        this.summaryColor = colorStateListM278a;
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setTextColor(colorStateListM278a);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m23402D(Boolean enabled) {
        this.summaryViewCustomEnabled = enabled;
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: E */
    public final void m23403E(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: F */
    public final void m23404F(@AttrRes int color) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m275a(this.context, color));
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m23405G(int maxLines) {
        if (maxLines >= 0) {
            TextView textView = this.summaryView;
            if (textView == null) {
                return;
            }
            textView.setMaxLines(maxLines);
            return;
        }
        TextView textView2 = this.summaryView;
        if (textView2 == null) {
            return;
        }
        textView2.setMaxLines(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: H */
    public final void m23406H(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: I */
    public final void m23407I(boolean state) {
        this.summarySingleLine = state;
        TextView textView = this.summaryView;
        if (textView != null) {
            m23445w(textView, state, this.summaryAllCaps);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m23408J(int visibility) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
        m23423Y();
    }

    /* JADX INFO: renamed from: K */
    public final void m23409K(@StringRes int resId) {
        if (resId != 0) {
            String string = this.context.getString(resId);
            this.titleText = string;
            TextView textView = this.titleView;
            if (textView == null) {
                return;
            }
            textView.setText(string);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m23410L(CharSequence title) {
        this.titleText = title;
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    /* JADX INFO: renamed from: M */
    public final void m23411M(String title) {
        this.titleText = title;
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    /* JADX INFO: renamed from: N */
    public final void m23412N(boolean allCaps) {
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: O */
    public final void m23413O(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.titleColor = colorStateList;
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m23414P(@AttrRes int color) {
        ColorStateList colorStateListM278a = ColorStateListExtensions.m278a(this.context, color);
        this.titleColor = colorStateListM278a;
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(colorStateListM278a);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m23415Q(@DrawableRes int drawableId) {
        TextView textView;
        if (drawableId == 0 || (textView = this.titleView) == null) {
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, drawableId, 0);
        textView.setCompoundDrawablePadding(this.titleCompoundDrawablePadding);
    }

    /* JADX INFO: renamed from: R */
    public final void m23416R(Boolean enabled) {
        this.titleViewCustomEnabled = enabled;
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: S */
    public final void m23417S(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: T */
    public final void m23418T() {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setFocusable(true);
        }
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            return;
        }
        textView2.setFocusableInTouchMode(false);
    }

    /* JADX INFO: renamed from: U */
    public final void m23419U(int maxLines) {
        if (maxLines >= 0) {
            TextView textView = this.titleView;
            if (textView == null) {
                return;
            }
            textView.setMaxLines(maxLines);
            return;
        }
        TextView textView2 = this.titleView;
        if (textView2 == null) {
            return;
        }
        textView2.setMaxLines(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: V */
    public final void m23420V(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: W */
    public final void m23421W(boolean state) {
        this.titleSingleLine = state;
        TextView textView = this.titleView;
        if (textView != null) {
            m23445w(textView, state, this.titleAllCaps);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m23422X(int visibility) {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
        m23423Y();
    }

    /* JADX INFO: renamed from: Y */
    public final void m23423Y() {
        View view = this.blockView;
        if (view != null) {
            int iM23425b = m23425b(this.textBlockGravity);
            int i9 = this.textPaddingStart;
            int i10 = this.textPaddingEnd;
            int i11 = this.textPaddingTop;
            int i12 = this.textPaddingBottom;
            C6579c.m21440a(view, iM23425b, this.textMarginStart, this.textMarginEnd, this.textMarginTop, this.textMarginBottom, i9, i11, i10, i12);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m23424a(boolean gainFocus, boolean isParentEnabled) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Boolean bool = this.titleViewCustomEnabled;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : isParentEnabled;
        Boolean bool2 = this.summaryViewCustomEnabled;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : isParentEnabled;
        Boolean bool3 = this.noteViewCustomEnabled;
        if (bool3 != null) {
            isParentEnabled = bool3.booleanValue();
        }
        if (gainFocus) {
            TextView textView4 = this.titleView;
            if (textView4 != null) {
                ViewExtensionsForState.m6343a(textView4, this.titleColor, new int[]{R.attr.state_focused, zBooleanValue ? 16842910 : -16842910});
            }
            TextView textView5 = this.summaryView;
            if (textView5 != null) {
                ViewExtensionsForState.m6343a(textView5, this.summaryColor, new int[]{R.attr.state_focused, zBooleanValue2 ? 16842910 : -16842910});
            }
            TextView textView6 = this.noteView;
            if (textView6 != null) {
                ViewExtensionsForState.m6343a(textView6, this.noteColor, new int[]{R.attr.state_focused, isParentEnabled ? 16842910 : -16842910});
                return;
            }
            return;
        }
        ColorStateList colorStateList = this.titleColor;
        if (colorStateList != null && (textView3 = this.titleView) != null) {
            textView3.setTextColor(colorStateList);
        }
        ColorStateList colorStateList2 = this.summaryColor;
        if (colorStateList2 != null && (textView2 = this.summaryView) != null) {
            textView2.setTextColor(colorStateList2);
        }
        ColorStateList colorStateList3 = this.noteColor;
        if (colorStateList3 == null || (textView = this.noteView) == null) {
            return;
        }
        textView.setTextColor(colorStateList3);
    }

    /* JADX INFO: renamed from: b */
    public final int m23425b(TextBlockGravity textBlockGravity) {
        TextView textView;
        TextView textView2;
        int i9 = a.f19778a[textBlockGravity.ordinal()];
        if (i9 == 1) {
            return 0;
        }
        if (i9 != 2) {
            if (i9 == 3) {
                return 2;
            }
            if (i9 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            TextView textView3 = this.summaryView;
            CharSequence text = textView3 != null ? textView3.getText() : null;
            if (text != null && text.length() != 0 && (textView2 = this.summaryView) != null && textView2.getVisibility() == 0) {
                return 0;
            }
            TextView textView4 = this.noteView;
            CharSequence text2 = textView4 != null ? textView4.getText() : null;
            if (text2 != null && text2.length() != 0 && (textView = this.noteView) != null && textView.getVisibility() == 0) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CharSequence getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: d */
    public final void m23427d(Function1<? super Integer, ? extends View> findViewById) {
        this.blockView = findViewById.invoke(Integer.valueOf(this.textBlockId));
        m23423Y();
    }

    /* JADX INFO: renamed from: e */
    public final void m23428e(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.noteId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            textView2.setText(this.noteText);
            TextView textView3 = textView2;
            FontStyleExtensions.m6311b(textView3, 0, this.noteColor, this.noteSize, this.noteAllCaps, 1, null);
            textView2.setLinkTextColor(this.noteLinkColor);
            ApplyConfigExtensions.m6293e(textView3, 0, this.noteMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            textView2.setVisibility(this.noteVisibility);
            textView = textView2;
        }
        this.noteView = textView;
        m23443u(this.noteMaxLines);
        m23440r(this.noteEllipsize);
    }

    /* JADX INFO: renamed from: g */
    public final void m23429g(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.summaryId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            TextView textView3 = textView2;
            FontStyleExtensions.m6311b(textView3, 0, this.summaryColor, this.summarySize, this.summaryAllCaps, 1, null);
            ApplyConfigExtensions.m6293e(textView3, 0, this.summaryMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            CharSequence charSequence = this.summaryText;
            if (charSequence == null || charSequence.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(this.summaryText);
            }
            textView = textView2;
        }
        this.summaryView = textView;
        m23407I(this.summarySingleLine);
        m23405G(this.summaryMaxLines);
        m23403E(this.summaryEllipsize);
    }

    /* JADX INFO: renamed from: h */
    public final void m23430h(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.titleId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            FontStyleExtensions.m6310a(textView2, this.titleFontResId, this.titleColor, this.titleSize, this.titleAllCaps);
            CharSequence charSequence = this.titleText;
            if (charSequence != null) {
                textView2.setText(charSequence);
            }
            ApplyConfigExtensions.m6293e(textView2, 0, this.titleMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            textView = textView2;
        }
        this.titleView = textView;
        m23421W(this.titleSingleLine);
        m23419U(this.titleMaxLines);
        m23443u(this.noteMaxLines);
    }

    /* JADX INFO: renamed from: i */
    public void m23431i(boolean enabled) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (this.titleViewCustomEnabled == null && (textView3 = this.titleView) != null) {
            textView3.setEnabled(enabled);
        }
        if (this.summaryViewCustomEnabled == null && (textView2 = this.summaryView) != null) {
            textView2.setEnabled(enabled);
        }
        if (this.noteViewCustomEnabled != null || (textView = this.noteView) == null) {
            return;
        }
        textView.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: j */
    public final void m23432j(@StringRes int resId) {
        if (resId != 0) {
            m23434l(this.context.getString(resId));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m23433k(CharSequence noteText) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setText(noteText);
        }
        TextView textView2 = this.noteView;
        if (textView2 != null) {
            textView2.setVisibility(noteText == null ? 8 : 0);
        }
        m23423Y();
    }

    /* JADX INFO: renamed from: l */
    public final void m23434l(String noteText) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setText(noteText);
        }
        TextView textView2 = this.noteView;
        if (textView2 != null) {
            textView2.setVisibility(noteText == null ? 8 : 0);
        }
        m23423Y();
    }

    /* JADX INFO: renamed from: m */
    public final void m23435m(boolean allCaps) {
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: n */
    public final void m23436n(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.noteColor = colorStateList;
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m23437o(@AttrRes int color) {
        ColorStateList colorStateListM278a = ColorStateListExtensions.m278a(this.context, color);
        this.noteColor = colorStateListM278a;
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setTextColor(colorStateListM278a);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m23438p(@DrawableRes int drawableId) {
        TextView textView;
        if (drawableId == 0 || (textView = this.noteView) == null) {
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableId, 0, 0, 0);
        textView.setCompoundDrawablePadding(this.noteCompoundDrawablePadding);
    }

    /* JADX INFO: renamed from: q */
    public final void m23439q(Boolean enabled) {
        this.noteViewCustomEnabled = enabled;
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        textView.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: r */
    public final void m23440r(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: s */
    public final void m23441s(@ColorRes int color) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m276b(this.context, color));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m23442t(@AttrRes int color) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m275a(this.context, color));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m23443u(int maxLines) {
        if (maxLines >= 0) {
            TextView textView = this.noteView;
            if (textView == null) {
                return;
            }
            textView.setMaxLines(maxLines);
            return;
        }
        TextView textView2 = this.noteView;
        if (textView2 == null) {
            return;
        }
        textView2.setMaxLines(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: v */
    public final void m23444v(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: w */
    public final void m23445w(TextView textView, boolean z9, boolean z10) {
        textView.setSingleLine(z9);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setAllCaps(z10);
    }

    /* JADX INFO: renamed from: x */
    public final void m23446x(@StringRes int resId) {
        if (resId != 0) {
            m23448z(this.context.getString(resId));
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m23447y(CharSequence summary) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setText(summary);
        }
        TextView textView2 = this.summaryView;
        if (textView2 != null) {
            textView2.setVisibility(summary == null ? 8 : 0);
        }
        m23423Y();
    }

    /* JADX INFO: renamed from: z */
    public final void m23448z(String summary) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setText(summary);
        }
        TextView textView2 = this.summaryView;
        if (textView2 != null) {
            textView2.setVisibility(summary == null ? 8 : 0);
        }
        m23423Y();
    }

    public /* synthetic */ AbstractTextBlockWrapper(Context context, int i9, int i10, int i11, int i12, CharSequence charSequence, ColorStateList colorStateList, int i13, float f9, int i14, int i15, int i16, boolean z9, boolean z10, int i17, Ellipsize ellipsize, CharSequence charSequence2, ColorStateList colorStateList2, ColorStateList colorStateList3, float f10, int i18, boolean z11, boolean z12, int i19, Ellipsize ellipsize2, CharSequence charSequence3, ColorStateList colorStateList4, ColorStateList colorStateList5, float f11, int i20, int i21, boolean z13, int i22, Ellipsize ellipsize3, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, TextBlockGravity textBlockGravity, Function1 function1, InterfaceC0107a interfaceC0107a, int i31, int i32, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i9, i10, i11, i12, charSequence, colorStateList, (i31 & 128) != 0 ? 0 : i13, f9, i14, i15, i16, z9, z10, i17, ellipsize, charSequence2, colorStateList2, colorStateList3, f10, i18, z11, z12, i19, ellipsize2, charSequence3, colorStateList4, colorStateList5, f11, i20, i21, z13, i22, ellipsize3, i23, i24, i25, i26, i27, i28, i29, i30, textBlockGravity, function1, interfaceC0107a);
    }
}
