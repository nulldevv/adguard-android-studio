package p508v5;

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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.TextBlockGravity;
import p225W4.ApplyConfigExtensions;
import p225W4.FontStyleExtensions;
import p225W4.ViewExtensionsForState;
import p323e7.NoWhenBranchMatchedException;
import p464r5.C10075a;
import p488t7.InterfaceC10177a;
import p538y3.ColorExtensions;
import p538y3.ColorStateListExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v5.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractTextBlockWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bi\b&\u0018\u00002\u00020\u0001B½\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0013\u0012\u0006\u0010\u001f\u001a\u00020\u0013\u0012\u0006\u0010 \u001a\u00020\u0004\u0012\u0006\u0010!\u001a\u00020\u0017\u0012\b\u0010\"\u001a\u0004\u0018\u00010\t\u0012\b\u0010#\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010$\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010%\u001a\u00020\u000e\u0012\b\b\u0001\u0010&\u001a\u00020\u0004\u0012\u0006\u0010'\u001a\u00020\u0004\u0012\u0006\u0010(\u001a\u00020\u0013\u0012\u0006\u0010)\u001a\u00020\u0004\u0012\u0006\u0010*\u001a\u00020\u0017\u0012\b\b\u0001\u0010+\u001a\u00020\u0004\u0012\b\b\u0001\u0010,\u001a\u00020\u0004\u0012\b\b\u0001\u0010-\u001a\u00020\u0004\u0012\b\b\u0001\u0010.\u001a\u00020\u0004\u0012\b\b\u0001\u0010/\u001a\u00020\u0004\u0012\b\b\u0001\u00100\u001a\u00020\u0004\u0012\b\b\u0001\u00101\u001a\u00020\u0004\u0012\b\b\u0001\u00102\u001a\u00020\u0004\u0012\u0006\u00104\u001a\u000203\u0012\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605\u0012\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001308¢\u0006\u0004\b:\u0010;J%\u0010=\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b=\u0010>J%\u0010?\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b?\u0010>J%\u0010@\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\b@\u0010>J%\u0010A\u001a\u00020<2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010605H\u0002¢\u0006\u0004\bA\u0010>J\u000f\u0010B\u001a\u00020<H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\bD\u0010EJ#\u0010I\u001a\u00020<*\u00020F2\u0006\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020<2\u0006\u0010K\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010MJ\u001d\u0010P\u001a\u00020<2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bR\u0010SJ\u0019\u0010T\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bT\u0010SJ\u0019\u0010U\u001a\u00020<2\b\u0010K\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\bU\u0010SJ\u0019\u0010W\u001a\u00020<2\b\b\u0001\u0010V\u001a\u00020\u0004H\u0004¢\u0006\u0004\bW\u0010XJ\u0019\u0010Y\u001a\u00020<2\b\b\u0001\u0010V\u001a\u00020\u0004H\u0004¢\u0006\u0004\bY\u0010XJ\u0017\u0010[\u001a\u00020<2\u0006\u0010Z\u001a\u00020\u0004H\u0004¢\u0006\u0004\b[\u0010XJ#\u0010^\u001a\u00020<2\b\u0010\\\u001a\u0004\u0018\u00010\t2\b\u0010]\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\b^\u0010_J#\u0010`\u001a\u00020<2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0004H\u0004¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020<2\b\u0010\\\u001a\u0004\u0018\u00010bH\u0004¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020<2\b\u0010\\\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\be\u0010fJ\u0019\u0010h\u001a\u00020<2\b\b\u0001\u0010g\u001a\u00020\u0004H\u0004¢\u0006\u0004\bh\u0010XJ\u0019\u0010j\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0004\bj\u0010XJ\u0019\u0010k\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0004\bk\u0010XJ\u0017\u0010n\u001a\u00020<2\u0006\u0010m\u001a\u00020lH\u0004¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020<2\u0006\u0010p\u001a\u00020\u0004H\u0004¢\u0006\u0004\bq\u0010XJ\u0017\u0010s\u001a\u00020<2\u0006\u0010r\u001a\u00020\u0017H\u0004¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020<2\u0006\u0010Z\u001a\u00020\u0004H\u0004¢\u0006\u0004\bu\u0010XJ\u0019\u0010v\u001a\u00020<2\b\u0010]\u001a\u0004\u0018\u00010bH\u0004¢\u0006\u0004\bv\u0010dJ\u0019\u0010w\u001a\u00020<2\b\u0010]\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0004\bw\u0010fJ\u0019\u0010x\u001a\u00020<2\b\b\u0001\u0010g\u001a\u00020\u0004H\u0004¢\u0006\u0004\bx\u0010XJ\u0019\u0010y\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0004\by\u0010XJ\u0019\u0010z\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0004\bz\u0010XJ\u0019\u0010{\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0004\b{\u0010XJ\u0017\u0010|\u001a\u00020<2\u0006\u0010m\u001a\u00020lH\u0004¢\u0006\u0004\b|\u0010oJ\u0017\u0010}\u001a\u00020<2\u0006\u0010p\u001a\u00020\u0004H\u0004¢\u0006\u0004\b}\u0010XJ\u0017\u0010~\u001a\u00020<2\u0006\u0010r\u001a\u00020\u0017H\u0004¢\u0006\u0004\b~\u0010tJ\u0019\u0010\u007f\u001a\u00020<2\b\u0010\"\u001a\u0004\u0018\u00010bH\u0004¢\u0006\u0004\b\u007f\u0010dJ\u001b\u0010\u0080\u0001\u001a\u00020<2\b\b\u0001\u0010g\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0080\u0001\u0010XJ\u001b\u0010\u0081\u0001\u001a\u00020<2\b\u0010\"\u001a\u0004\u0018\u00010\tH\u0004¢\u0006\u0005\b\u0081\u0001\u0010fJ\u001b\u0010\u0082\u0001\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0082\u0001\u0010XJ\u001b\u0010\u0083\u0001\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0083\u0001\u0010XJ\u001b\u0010\u0084\u0001\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0084\u0001\u0010XJ\u001b\u0010\u0085\u0001\u001a\u00020<2\b\b\u0001\u0010i\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0085\u0001\u0010XJ\u0019\u0010\u0086\u0001\u001a\u00020<2\u0006\u0010m\u001a\u00020lH\u0004¢\u0006\u0005\b\u0086\u0001\u0010oJ\u0019\u0010\u0087\u0001\u001a\u00020<2\u0006\u0010p\u001a\u00020\u0004H\u0004¢\u0006\u0005\b\u0087\u0001\u0010XJ\u0019\u0010\u0088\u0001\u001a\u00020<2\u0006\u0010r\u001a\u00020\u0017H\u0004¢\u0006\u0005\b\u0088\u0001\u0010tJ\u0019\u0010\u0089\u0001\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u0089\u0001\u0010MJ\u0019\u0010\u008a\u0001\u001a\u00020<2\u0006\u0010G\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u008a\u0001\u0010MJ\u0019\u0010\u008b\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u008b\u0001\u0010MJ\u0019\u0010\u008c\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u008c\u0001\u0010MJ\u0019\u0010\u008d\u0001\u001a\u00020<2\u0006\u0010H\u001a\u00020\u0013H\u0004¢\u0006\u0005\b\u008d\u0001\u0010MJ\u0011\u0010\u008e\u0001\u001a\u00020<H\u0004¢\u0006\u0005\b\u008e\u0001\u0010CR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u008f\u0001R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010|R\u0015\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010|R\u0015\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010|R\u0015\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010|R(\u0010\n\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u007f\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0005\b\u0094\u0001\u0010fR*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R&\u0010\r\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0082\u0001\u0010|\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0005\b\u009c\u0001\u0010XR'\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0085\u0001\u0010~\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R%\u0010\u0010\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bY\u0010|\u001a\u0006\b¡\u0001\u0010\u009b\u0001\"\u0005\b¢\u0001\u0010XR%\u0010\u0011\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bU\u0010|\u001a\u0006\b£\u0001\u0010\u009b\u0001\"\u0005\b¤\u0001\u0010XR&\u0010\u0012\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0088\u0001\u0010|\u001a\u0006\b¥\u0001\u0010\u009b\u0001\"\u0005\b¦\u0001\u0010XR'\u0010\u0014\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0089\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0005\b©\u0001\u0010MR\u0018\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0089\u0001R\u0017\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010|R\u0018\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010ª\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bI\u0010\u0091\u0001\u001a\u0006\b«\u0001\u0010\u0093\u0001\"\u0005\b¬\u0001\u0010fR)\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bx\u0010\u0095\u0001\u001a\u0006\b\u00ad\u0001\u0010\u0097\u0001\"\u0006\b®\u0001\u0010\u0099\u0001R)\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bw\u0010\u0095\u0001\u001a\u0006\b¯\u0001\u0010\u0097\u0001\"\u0006\b°\u0001\u0010\u0099\u0001R&\u0010\u001c\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bv\u0010~\u001a\u0006\b±\u0001\u0010\u009e\u0001\"\u0006\b²\u0001\u0010 \u0001R&\u0010\u001d\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u008c\u0001\u0010|\u001a\u0006\b³\u0001\u0010\u009b\u0001\"\u0005\b´\u0001\u0010XR&\u0010\u001e\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\by\u0010\u0089\u0001\u001a\u0006\bµ\u0001\u0010¨\u0001\"\u0005\b¶\u0001\u0010MR\u0017\u0010\u001f\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010\u0089\u0001R\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010|R\u0017\u0010!\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010ª\u0001R(\u0010\"\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\bz\u0010\u0091\u0001\u001a\u0006\b·\u0001\u0010\u0093\u0001\"\u0005\b¸\u0001\u0010fR)\u0010#\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b}\u0010\u0095\u0001\u001a\u0006\b¹\u0001\u0010\u0097\u0001\"\u0006\bº\u0001\u0010\u0099\u0001R)\u0010$\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b|\u0010\u0095\u0001\u001a\u0006\b»\u0001\u0010\u0097\u0001\"\u0006\b¼\u0001\u0010\u0099\u0001R'\u0010%\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u008a\u0001\u0010~\u001a\u0006\b½\u0001\u0010\u009e\u0001\"\u0006\b¾\u0001\u0010 \u0001R%\u0010&\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b[\u0010|\u001a\u0006\b¿\u0001\u0010\u009b\u0001\"\u0005\bÀ\u0001\u0010XR%\u0010'\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b`\u0010|\u001a\u0006\bÁ\u0001\u0010\u009b\u0001\"\u0005\bÂ\u0001\u0010XR&\u0010(\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b^\u0010\u0089\u0001\u001a\u0006\bÃ\u0001\u0010¨\u0001\"\u0005\bÄ\u0001\u0010MR\u0016\u0010)\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010|R\u0017\u0010*\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010ª\u0001R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010|R\u0017\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010|R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010|R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010|R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010|R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010|R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010|R\u0017\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010|R\u0017\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bq\u0010Å\u0001R\u001b\u00109\u001a\b\u0012\u0004\u0012\u00020\u0013088\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010Æ\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010Ç\u0001R\u001a\u0010É\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bu\u0010Ç\u0001R\u001a\u0010Ê\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bB\u0010Ç\u0001R\u001b\u0010Í\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001b\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ì\u0001R\u001b\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ì\u0001R\u001b\u0010Ô\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001¨\u0006Õ\u0001"}, m34209d2 = {"Lv5/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "textBlockId", "titleId", "summaryId", "noteId", "", "titleText", "Landroid/content/res/ColorStateList;", "titleColor", "titleFontResId", "", "titleSize", "titleMarginTop", "titleCompoundDrawablePadding", "noteCompoundDrawablePadding", "", "titleAllCaps", "titleSingleLine", "titleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "titleEllipsize", "summaryText", "summaryColor", "summaryLinkColor", "summarySize", "summaryMarginTop", "summaryAllCaps", "summarySingleLine", "summaryMaxLines", "summaryEllipsize", "noteText", "noteColor", "noteLinkColor", "noteSize", "noteMarginTop", "noteVisibility", "noteAllCaps", "noteMaxLines", "noteEllipsize", "textPaddingStart", "textPaddingEnd", "textPaddingTop", "textPaddingBottom", "textMarginTop", "textMarginBottom", "textMarginStart", "textMarginEnd", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;", "textBlockGravity", "Lkotlin/Function1;", "Landroid/view/View;", "findViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/Context;IIIILjava/lang/CharSequence;Landroid/content/res/ColorStateList;IFIIIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIZZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIZILcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;IIIIIIIILcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "Le7/E;", "h", "(Lkotlin/jvm/functions/Function1;)V", "g", "f", "e", "b0", "()V", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;)I", "Landroid/widget/TextView;", "state", "allCaps", "x", "(Landroid/widget/TextView;ZZ)V", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "gainFocus", "isParentEnabled", "a", "(ZZ)V", "U", "(Ljava/lang/Boolean;)V", "E", "r", "drawableId", "T", "(I)V", "q", "visibility", "K", "title", "summary", "M", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "L", "(II)V", "", "P", "(Ljava/lang/String;)V", "O", "(Ljava/lang/CharSequence;)V", "resId", "N", TypedValues.Custom.S_COLOR, "R", "S", "Landroid/text/method/MovementMethod;", "method", "Y", "(Landroid/text/method/MovementMethod;)V", "maxLines", "X", "ellipsize", "V", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "a0", "A", "z", "y", "C", "G", "D", "I", "H", "F", "m", "j", "k", "o", "t", "u", "p", "w", "v", "s", "Z", "J", "Q", "B", "n", "W", "Landroid/content/Context;", "l", "Ljava/lang/CharSequence;", "c", "()Ljava/lang/CharSequence;", "setTitleText$common_release", "Landroid/content/res/ColorStateList;", "getTitleColor$common_release", "()Landroid/content/res/ColorStateList;", "setTitleColor$common_release", "(Landroid/content/res/ColorStateList;)V", "getTitleFontResId$common_release", "()I", "setTitleFontResId$common_release", "getTitleSize$common_release", "()F", "setTitleSize$common_release", "(F)V", "getTitleMarginTop$common_release", "setTitleMarginTop$common_release", "getTitleCompoundDrawablePadding$common_release", "setTitleCompoundDrawablePadding$common_release", "getNoteCompoundDrawablePadding$common_release", "setNoteCompoundDrawablePadding$common_release", "getTitleAllCaps$common_release", "()Z", "setTitleAllCaps$common_release", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "getSummaryText$common_release", "setSummaryText$common_release", "getSummaryColor$common_release", "setSummaryColor$common_release", "getSummaryLinkColor$common_release", "setSummaryLinkColor$common_release", "getSummarySize$common_release", "setSummarySize$common_release", "getSummaryMarginTop$common_release", "setSummaryMarginTop$common_release", "getSummaryAllCaps$common_release", "setSummaryAllCaps$common_release", "getNoteText$common_release", "setNoteText$common_release", "getNoteColor$common_release", "setNoteColor$common_release", "getNoteLinkColor$common_release", "setNoteLinkColor$common_release", "getNoteSize$common_release", "setNoteSize$common_release", "getNoteMarginTop$common_release", "setNoteMarginTop$common_release", "getNoteVisibility$common_release", "setNoteVisibility$common_release", "getNoteAllCaps$common_release", "setNoteAllCaps$common_release", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/TextBlockGravity;", "Lt7/a;", "Landroid/widget/TextView;", "titleView", "summaryView", "noteView", "c0", "Ljava/lang/Boolean;", "titleViewCustomEnabled", "d0", "summaryViewCustomEnabled", "e0", "noteViewCustomEnabled", "f0", "Landroid/view/View;", "blockView", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final InterfaceC10177a<Boolean> getParentEnabled;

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

    /* JADX INFO: renamed from: v5.a$a */
    /* JADX INFO: compiled from: AbstractTextBlockWrapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41240a;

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
            f41240a = iArr;
        }
    }

    public AbstractTextBlockWrapper(Context context, @IdRes int i10, @IdRes int i11, @IdRes int i12, @IdRes int i13, CharSequence charSequence, ColorStateList colorStateList, int i14, @Px float f10, @DimenRes int i15, @DimenRes int i16, @DimenRes int i17, boolean z9, boolean z10, int i18, Ellipsize titleEllipsize, CharSequence charSequence2, ColorStateList colorStateList2, ColorStateList colorStateList3, @Px float f11, @DimenRes int i19, boolean z11, boolean z12, int i20, Ellipsize summaryEllipsize, CharSequence charSequence3, ColorStateList colorStateList4, ColorStateList colorStateList5, @Px float f12, @DimenRes int i21, int i22, boolean z13, int i23, Ellipsize noteEllipsize, @DimenRes int i24, @DimenRes int i25, @DimenRes int i26, @DimenRes int i27, @DimenRes int i28, @DimenRes int i29, @DimenRes int i30, @DimenRes int i31, TextBlockGravity textBlockGravity, Function1<? super Integer, ? extends View> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(titleEllipsize, "titleEllipsize");
        Intrinsics3.m34267g(summaryEllipsize, "summaryEllipsize");
        Intrinsics3.m34267g(noteEllipsize, "noteEllipsize");
        Intrinsics3.m34267g(textBlockGravity, "textBlockGravity");
        Intrinsics3.m34267g(findViewById, "findViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.context = context;
        this.textBlockId = i10;
        this.titleId = i11;
        this.summaryId = i12;
        this.noteId = i13;
        this.titleText = charSequence;
        this.titleColor = colorStateList;
        this.titleFontResId = i14;
        this.titleSize = f10;
        this.titleMarginTop = i15;
        this.titleCompoundDrawablePadding = i16;
        this.noteCompoundDrawablePadding = i17;
        this.titleAllCaps = z9;
        this.titleSingleLine = z10;
        this.titleMaxLines = i18;
        this.titleEllipsize = titleEllipsize;
        this.summaryText = charSequence2;
        this.summaryColor = colorStateList2;
        this.summaryLinkColor = colorStateList3;
        this.summarySize = f11;
        this.summaryMarginTop = i19;
        this.summaryAllCaps = z11;
        this.summarySingleLine = z12;
        this.summaryMaxLines = i20;
        this.summaryEllipsize = summaryEllipsize;
        this.noteText = charSequence3;
        this.noteColor = colorStateList4;
        this.noteLinkColor = colorStateList5;
        this.noteSize = f12;
        this.noteMarginTop = i21;
        this.noteVisibility = i22;
        this.noteAllCaps = z13;
        this.noteMaxLines = i23;
        this.noteEllipsize = noteEllipsize;
        this.textPaddingStart = i24;
        this.textPaddingEnd = i25;
        this.textPaddingTop = i26;
        this.textPaddingBottom = i27;
        this.textMarginTop = i28;
        this.textMarginBottom = i29;
        this.textMarginStart = i30;
        this.textMarginEnd = i31;
        this.textBlockGravity = textBlockGravity;
        this.getParentEnabled = getParentEnabled;
        m39343h(findViewById);
        m39342g(findViewById);
        m39341f(findViewById);
        m39340e(findViewById);
    }

    /* JADX INFO: renamed from: A */
    public final void m39309A(String summary) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setText(summary);
        }
        TextView textView2 = this.summaryView;
        if (textView2 != null) {
            textView2.setVisibility(summary == null ? 8 : 0);
        }
        m39338b0();
    }

    /* JADX INFO: renamed from: B */
    public final void m39310B(boolean allCaps) {
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: C */
    public final void m39311C(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.summaryColor = colorStateList;
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m39312D(@AttrRes int color) {
        ColorStateList colorStateListM40368a = ColorStateListExtensions.m40368a(this.context, color);
        this.summaryColor = colorStateListM40368a;
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setTextColor(colorStateListM40368a);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m39313E(Boolean enabled) {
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

    /* JADX INFO: renamed from: F */
    public final void m39314F(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: G */
    public final void m39315G(@AttrRes int color) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m40365a(this.context, color));
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m39316H(int maxLines) {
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

    /* JADX INFO: renamed from: I */
    public final void m39317I(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        TextView textView = this.summaryView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: J */
    public final void m39318J(boolean state) {
        this.summarySingleLine = state;
        TextView textView = this.summaryView;
        if (textView != null) {
            m39358x(textView, state, this.summaryAllCaps);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m39319K(int visibility) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
        m39338b0();
    }

    /* JADX INFO: renamed from: L */
    public final void m39320L(@StringRes int titleId, @StringRes int summaryId) {
        m39322N(titleId);
        m39359y(summaryId);
    }

    /* JADX INFO: renamed from: M */
    public final void m39321M(CharSequence title, CharSequence summary) {
        if (title != null) {
            m39323O(title);
        }
        if (summary != null) {
            m39360z(summary);
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m39322N(@StringRes int resId) {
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

    /* JADX INFO: renamed from: O */
    public final void m39323O(CharSequence title) {
        this.titleText = title;
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    /* JADX INFO: renamed from: P */
    public final void m39324P(String title) {
        this.titleText = title;
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setText(title);
    }

    /* JADX INFO: renamed from: Q */
    public final void m39325Q(boolean allCaps) {
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: R */
    public final void m39326R(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.titleColor = colorStateList;
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m39327S(@AttrRes int color) {
        ColorStateList colorStateListM40368a = ColorStateListExtensions.m40368a(this.context, color);
        this.titleColor = colorStateListM40368a;
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(colorStateListM40368a);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m39328T(@DrawableRes int drawableId) {
        TextView textView;
        if (drawableId == 0 || (textView = this.titleView) == null) {
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, drawableId, 0);
        textView.setCompoundDrawablePadding(this.titleCompoundDrawablePadding);
    }

    /* JADX INFO: renamed from: U */
    public final void m39329U(Boolean enabled) {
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

    /* JADX INFO: renamed from: V */
    public final void m39330V(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: W */
    public final void m39331W() {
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

    /* JADX INFO: renamed from: X */
    public final void m39332X(int maxLines) {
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

    /* JADX INFO: renamed from: Y */
    public final void m39333Y(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        TextView textView = this.titleView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: Z */
    public final void m39334Z(boolean state) {
        this.titleSingleLine = state;
        TextView textView = this.titleView;
        if (textView != null) {
            m39358x(textView, state, this.titleAllCaps);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m39335a(boolean gainFocus, boolean isParentEnabled) {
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
                ViewExtensionsForState.m13031a(textView4, this.titleColor, new int[]{R.attr.state_focused, zBooleanValue ? 16842910 : -16842910});
            }
            TextView textView5 = this.summaryView;
            if (textView5 != null) {
                ViewExtensionsForState.m13031a(textView5, this.summaryColor, new int[]{R.attr.state_focused, zBooleanValue2 ? 16842910 : -16842910});
            }
            TextView textView6 = this.noteView;
            if (textView6 != null) {
                ViewExtensionsForState.m13031a(textView6, this.noteColor, new int[]{R.attr.state_focused, isParentEnabled ? 16842910 : -16842910});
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

    /* JADX INFO: renamed from: a0 */
    public final void m39336a0(int visibility) {
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setVisibility(visibility);
        }
        m39338b0();
    }

    /* JADX INFO: renamed from: b */
    public final int m39337b(TextBlockGravity textBlockGravity) {
        TextView textView;
        TextView textView2;
        int i10 = a.f41240a[textBlockGravity.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                return 2;
            }
            if (i10 != 4) {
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

    /* JADX INFO: renamed from: b0 */
    public final void m39338b0() {
        View view = this.blockView;
        if (view != null) {
            int iM39337b = m39337b(this.textBlockGravity);
            int i10 = this.textPaddingStart;
            int i11 = this.textPaddingEnd;
            int i12 = this.textPaddingTop;
            int i13 = this.textPaddingBottom;
            C10075a.m37764a(view, iM39337b, this.textMarginStart, this.textMarginEnd, this.textMarginTop, this.textMarginBottom, i10, i12, i11, i13);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CharSequence getTitleText() {
        return this.titleText;
    }

    /* JADX INFO: renamed from: e */
    public final void m39340e(Function1<? super Integer, ? extends View> findViewById) {
        this.blockView = findViewById.invoke(Integer.valueOf(this.textBlockId));
        m39338b0();
    }

    /* JADX INFO: renamed from: f */
    public final void m39341f(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.noteId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            textView2.setText(this.noteText);
            TextView textView3 = textView2;
            FontStyleExtensions.m12997b(textView3, 0, this.noteColor, this.noteSize, this.noteAllCaps, 1, null);
            textView2.setLinkTextColor(this.noteLinkColor);
            ApplyConfigExtensions.m12976e(textView3, 0, this.noteMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            textView2.setVisibility(this.noteVisibility);
            textView = textView2;
        }
        this.noteView = textView;
        m39356v(this.noteMaxLines);
        m39353s(this.noteEllipsize);
    }

    /* JADX INFO: renamed from: g */
    public final void m39342g(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.summaryId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            TextView textView3 = textView2;
            FontStyleExtensions.m12997b(textView3, 0, this.summaryColor, this.summarySize, this.summaryAllCaps, 1, null);
            ApplyConfigExtensions.m12976e(textView3, 0, this.summaryMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            CharSequence charSequence = this.summaryText;
            if (charSequence == null || charSequence.length() == 0) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(this.summaryText);
            }
            textView = textView2;
        }
        this.summaryView = textView;
        m39318J(this.summarySingleLine);
        m39316H(this.summaryMaxLines);
        m39314F(this.summaryEllipsize);
    }

    /* JADX INFO: renamed from: h */
    public final void m39343h(Function1<? super Integer, ? extends View> findViewById) {
        View viewInvoke = findViewById.invoke(Integer.valueOf(this.titleId));
        TextView textView = null;
        TextView textView2 = viewInvoke instanceof TextView ? (TextView) viewInvoke : null;
        if (textView2 != null) {
            FontStyleExtensions.m12996a(textView2, this.titleFontResId, this.titleColor, this.titleSize, this.titleAllCaps);
            CharSequence charSequence = this.titleText;
            if (charSequence != null) {
                textView2.setText(charSequence);
            }
            ApplyConfigExtensions.m12976e(textView2, 0, this.titleMarginTop, 0, 0, 0, 0, 0, 0, 253, null);
            textView = textView2;
        }
        this.titleView = textView;
        m39334Z(this.titleSingleLine);
        m39332X(this.titleMaxLines);
        m39356v(this.noteMaxLines);
    }

    /* JADX INFO: renamed from: i */
    public void m39344i(boolean enabled) {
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
    public final void m39345j(@StringRes int resId) {
        if (resId != 0) {
            m39347m(this.context.getString(resId));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m39346k(CharSequence noteText) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setText(noteText);
        }
        TextView textView2 = this.noteView;
        if (textView2 != null) {
            textView2.setVisibility(noteText == null ? 8 : 0);
        }
        m39338b0();
    }

    /* JADX INFO: renamed from: m */
    public final void m39347m(String noteText) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setText(noteText);
        }
        TextView textView2 = this.noteView;
        if (textView2 != null) {
            textView2.setVisibility(noteText == null ? 8 : 0);
        }
        m39338b0();
    }

    /* JADX INFO: renamed from: n */
    public final void m39348n(boolean allCaps) {
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setAllCaps(allCaps);
    }

    /* JADX INFO: renamed from: o */
    public final void m39349o(@ColorRes int color) {
        ColorStateList colorStateList = this.context.getColorStateList(color);
        this.noteColor = colorStateList;
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m39350p(@AttrRes int color) {
        ColorStateList colorStateListM40368a = ColorStateListExtensions.m40368a(this.context, color);
        this.noteColor = colorStateListM40368a;
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setTextColor(colorStateListM40368a);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m39351q(@DrawableRes int drawableId) {
        TextView textView;
        if (drawableId == 0 || (textView = this.noteView) == null) {
            return;
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableId, 0, 0, 0);
        textView.setCompoundDrawablePadding(this.noteCompoundDrawablePadding);
    }

    /* JADX INFO: renamed from: r */
    public final void m39352r(Boolean enabled) {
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

    /* JADX INFO: renamed from: s */
    public final void m39353s(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setEllipsize(Ellipsize.INSTANCE.toTruncateAt(ellipsize));
    }

    /* JADX INFO: renamed from: t */
    public final void m39354t(@ColorRes int color) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m40366b(this.context, color));
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m39355u(@AttrRes int color) {
        TextView textView = this.noteView;
        if (textView != null) {
            textView.setLinkTextColor(ColorExtensions.m40365a(this.context, color));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m39356v(int maxLines) {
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

    /* JADX INFO: renamed from: w */
    public final void m39357w(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        TextView textView = this.noteView;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(method);
    }

    /* JADX INFO: renamed from: x */
    public final void m39358x(TextView textView, boolean z9, boolean z10) {
        textView.setSingleLine(z9);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setAllCaps(z10);
    }

    /* JADX INFO: renamed from: y */
    public final void m39359y(@StringRes int resId) {
        if (resId != 0) {
            m39309A(this.context.getString(resId));
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m39360z(CharSequence summary) {
        TextView textView = this.summaryView;
        if (textView != null) {
            textView.setText(summary);
        }
        TextView textView2 = this.summaryView;
        if (textView2 != null) {
            textView2.setVisibility(summary == null ? 8 : 0);
        }
        m39338b0();
    }

    public /* synthetic */ AbstractTextBlockWrapper(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence, ColorStateList colorStateList, int i14, float f10, int i15, int i16, int i17, boolean z9, boolean z10, int i18, Ellipsize ellipsize, CharSequence charSequence2, ColorStateList colorStateList2, ColorStateList colorStateList3, float f11, int i19, boolean z11, boolean z12, int i20, Ellipsize ellipsize2, CharSequence charSequence3, ColorStateList colorStateList4, ColorStateList colorStateList5, float f12, int i21, int i22, boolean z13, int i23, Ellipsize ellipsize3, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, TextBlockGravity textBlockGravity, Function1 function1, InterfaceC10177a interfaceC10177a, int i32, int i33, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i10, i11, i12, i13, charSequence, colorStateList, (i32 & 128) != 0 ? 0 : i14, f10, i15, i16, i17, z9, z10, i18, ellipsize, charSequence2, colorStateList2, colorStateList3, f11, i19, z11, z12, i20, ellipsize2, charSequence3, colorStateList4, colorStateList5, f12, i21, i22, z13, i23, ellipsize3, i24, i25, i26, i27, i28, i29, i30, i31, textBlockGravity, function1, interfaceC10177a);
    }
}
