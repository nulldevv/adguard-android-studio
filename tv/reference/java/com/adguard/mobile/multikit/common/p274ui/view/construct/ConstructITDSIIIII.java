package com.adguard.mobile.multikit.common.p274ui.view.construct;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text.MiddleTextBlockWrapper;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p334i4.CompactableView;
import p334i4.ConstructExtensions;
import p344j4.MiddleTextBlock;
import p344j4.StartImage;
import p362l2.C6502b;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Unit;
import p394o4.DivSwitchWrapper;
import p404p4.FifthBottomAnimationImageWrapper;
import p404p4.FirstBottomAnimationImageWrapper;
import p404p4.FourthBottomAnimationImageWrapper;
import p404p4.SecondBottomAnimationImageWrapper;
import p404p4.StartAnimationImageWrapper;
import p404p4.ThirdBottomAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITDSIIIII.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u00052\u00020\u0005B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b(\u0010\u0015J\u0019\u0010(\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0017J\u0019\u0010)\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0017J\u0019\u0010*\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0017J\u0019\u0010+\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001eJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010&J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b0\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0017J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b0\u0010\u0015J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u0019\u00105\u001a\u00020\u00112\b\b\u0001\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0017J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b6\u0010\u001eJ\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\u0017J\u0017\u00108\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\u0017J\u0017\u00109\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010&J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b@\u0010?J!\u0010B\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\n2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00112\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\u0017J\u0017\u0010M\u001a\u00020\u00112\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\u0017J\u0017\u0010O\u001a\u00020\u00112\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bO\u0010NJ\u0019\u0010Q\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bQ\u0010\u0013J\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\u0017J\u0017\u0010S\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\u0017J\u0017\u0010T\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010\u0017J\u0019\u0010V\u001a\u00020\u00112\b\b\u0001\u0010U\u001a\u00020\nH\u0016¢\u0006\u0004\bV\u0010\u0017J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010\u0017J\u0017\u0010X\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010\u0017J\u0019\u0010X\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bX\u0010NJ\u0019\u0010[\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b[\u0010\\J\u001d\u0010_\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00110]H\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010a\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\ba\u0010\u0013J\u0017\u0010a\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\ba\u0010\u0017J\u0017\u0010c\u001a\u00020\u00112\u0006\u0010b\u001a\u00020<H\u0016¢\u0006\u0004\bc\u0010?J%\u0010e\u001a\u00020\u00112\u0014\u0010^\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u0011\u0018\u00010dH\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u00112\u0006\u0010b\u001a\u00020<H\u0016¢\u0006\u0004\bg\u0010?J\u000f\u0010h\u001a\u00020<H\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u0011H\u0016¢\u0006\u0004\bj\u0010kJ\u0019\u0010m\u001a\u00020\u00112\b\u0010^\u001a\u0004\u0018\u00010lH\u0016¢\u0006\u0004\bm\u0010nJ\u0019\u0010o\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bo\u0010\\J\u0017\u0010p\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bp\u0010\u0017J\u0019\u0010q\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bq\u0010\\J\u0017\u0010r\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\br\u0010\u0017J\u0019\u0010s\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bs\u0010\\J\u0017\u0010t\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bt\u0010\u0017J\u0019\u0010u\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bu\u0010\\J\u0017\u0010v\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bv\u0010\u0017J\u0019\u0010w\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bw\u0010\\J\u0017\u0010x\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bx\u0010\u0017J\u0019\u0010y\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\by\u0010\\J\u0017\u0010{\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b{\u0010?J\u0017\u0010|\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b|\u0010?J\u0017\u0010}\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b}\u0010?J\u000f\u0010~\u001a\u00020\u0011H\u0016¢\u0006\u0004\b~\u0010kJ\u0019\u0010\u007f\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b\u007f\u0010\\J\u001b\u0010\u0080\u0001\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0005\b\u0080\u0001\u0010\\J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\\J\u0019\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u0010Z\u001a\u00020<H\u0016¢\u0006\u0005\b\u0082\u0001\u0010?J'\u0010\u0086\u0001\u001a\u00020\u00112\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010l2\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0014¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J1\u0010\u0089\u0001\u001a\u00020\u00112\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J0\u0010\u008f\u0001\u001a\u00020\u00112\u0007\u0010\u008b\u0001\u001a\u00020<2\u0007\u0010\u008c\u0001\u001a\u00020\n2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0014¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001¨\u0006±\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Li4/a;", "Lj4/c;", "Lj4/d;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Lm6/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "a", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "b", "(Landroid/graphics/drawable/Drawable;Z)V", "LU3/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LU3/a;)V", "iconId", "setActiveStartIcon", "(Landroid/graphics/drawable/Drawable;)V", "setNonActiveStartIcon", "text", "setSwitchTalkback", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(LB6/a;)V", "setStartIconTalkback", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "setSwitchCustomEnabled", "setFirstBottomIconVisibility", "setFirstBottomIconCustomEnabled", "setSecondBottomIconVisibility", "setSecondBottomIconCustomEnabled", "setThirdBottomIconVisibility", "setThirdBottomIconCustomEnabled", "setFourthBottomIconVisibility", "setFourthBottomIconCustomEnabled", "setFifthBottomIconVisibility", "setFifthBottomIconCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "f", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lp4/p;", "l", "Lp4/p;", "startImageViewWrapper", "Lo4/i;", "m", "Lo4/i;", "divSwitchWrapper", "Lp4/k;", "n", "Lp4/k;", "firstBottomImageWrapper", "Lp4/o;", "o", "Lp4/o;", "secondBottomImageWrapper", "Lp4/q;", "p", "Lp4/q;", "thirdBottomImageWrapper", "Lp4/l;", "q", "Lp4/l;", "fourthBottomImageWrapper", "Lp4/j;", "r", "Lp4/j;", "fifthBottomImageWrapper", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructITDSIIIII extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, Checkable {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DivSwitchWrapper divSwitchWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FirstBottomAnimationImageWrapper firstBottomImageWrapper;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public SecondBottomAnimationImageWrapper secondBottomImageWrapper;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ThirdBottomAnimationImageWrapper thirdBottomImageWrapper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public FourthBottomAnimationImageWrapper fourthBottomImageWrapper;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FifthBottomAnimationImageWrapper fifthBottomImageWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$a */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4346a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4346a(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12203t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12203t(int i9) {
            return ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$b */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4347b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4347b(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12204t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12204t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$c */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4348c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4348c(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12205t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12205t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$d */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4349d extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4349d(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12206t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12206t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$e */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4350e extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4350e(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12207t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12207t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$f */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4351f extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4351f(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12208t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12208t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$g */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4352g extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4352g(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12209t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12209t(int i9) {
            return (AnimationView) ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$h */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Lm6/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4353h extends Lambda implements Function1<Drawable, Unit> {
        public C4353h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m12210a(Drawable drawable) {
            StartAnimationImageWrapper startAnimationImageWrapper = ConstructITDSIIIII.this.startImageViewWrapper;
            if (startAnimationImageWrapper != null) {
                StartImage.a.m18845b(startAnimationImageWrapper, drawable, false, 2, null);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m12210a(drawable);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$i */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4354i extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4354i(Object obj) {
            super(1, obj, ConstructITDSIIIII.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12211t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12211t(int i9) {
            return ((ConstructITDSIIIII) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII$j */
    /* JADX INFO: compiled from: ConstructITDSIIIII.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4355j extends Lambda implements InterfaceC0107a<Boolean> {
        public C4355j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITDSIIIII.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITDSIIIII(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // p344j4.StartImage
    /* JADX INFO: renamed from: a */
    public void mo12175a(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo12175a(drawableId, startAnimation);
        }
    }

    @Override // p344j4.StartImage
    /* JADX INFO: renamed from: b */
    public void mo12176b(Drawable icon, boolean startAnimation) {
        AnimationView iconView;
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo12176b(icon, startAnimation);
            Unit unit = Unit.f18551a;
            DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
            if (divSwitchWrapper != null) {
                StartAnimationImageWrapper startAnimationImageWrapper2 = this.startImageViewWrapper;
                divSwitchWrapper.m22594y((startAnimationImageWrapper2 == null || (iconView = startAnimationImageWrapper2.getIconView()) == null) ? null : iconView.getDrawable());
            }
        }
    }

    @Override // p344j4.MiddleTextBlock
    /* JADX INFO: renamed from: f */
    public void mo12179f() {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.mo12179f();
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: i */
    public void mo12167i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C4355j c4355j = new C4355j();
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] ConstructITDSIIIII = C6509i.f17140E;
        Intrinsics.m19858e(ConstructITDSIIIII, "ConstructITDSIIIII");
        int iM15618a = ConstructExtensions.m15618a(this, context, set, ConstructITDSIIIII, defStyleAttr, defStyleRes, C6509i.f17148F, C6502b.f16961i);
        MiddleTextBlockWrapper.Companion companion = MiddleTextBlockWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.middleTextBlockWrapper = companion.m12377a(context2, set, iM15618a, defStyleRes, new C4346a(this), c4355j);
        StartAnimationImageWrapper.Companion companion2 = StartAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.startImageViewWrapper = companion2.m23184a(context3, set, iM15618a, defStyleRes, new C4347b(this), c4355j);
        FirstBottomAnimationImageWrapper.Companion companion3 = FirstBottomAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics.m19858e(context4, "getContext(...)");
        this.firstBottomImageWrapper = companion3.m23157a(context4, set, iM15618a, defStyleRes, new C4348c(this), c4355j);
        SecondBottomAnimationImageWrapper.Companion companion4 = SecondBottomAnimationImageWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics.m19858e(context5, "getContext(...)");
        this.secondBottomImageWrapper = companion4.m23173a(context5, set, iM15618a, defStyleRes, new C4349d(this), c4355j);
        ThirdBottomAnimationImageWrapper.Companion companion5 = ThirdBottomAnimationImageWrapper.INSTANCE;
        Context context6 = getContext();
        Intrinsics.m19858e(context6, "getContext(...)");
        this.thirdBottomImageWrapper = companion5.m23186a(context6, set, iM15618a, defStyleRes, new C4350e(this), c4355j);
        FourthBottomAnimationImageWrapper.Companion companion6 = FourthBottomAnimationImageWrapper.INSTANCE;
        Context context7 = getContext();
        Intrinsics.m19858e(context7, "getContext(...)");
        this.fourthBottomImageWrapper = companion6.m23159a(context7, set, iM15618a, defStyleRes, new C4351f(this), c4355j);
        FifthBottomAnimationImageWrapper.Companion companion7 = FifthBottomAnimationImageWrapper.INSTANCE;
        Context context8 = getContext();
        Intrinsics.m19858e(context8, "getContext(...)");
        this.fifthBottomImageWrapper = companion7.m23155a(context8, set, iM15618a, defStyleRes, new C4352g(this), c4355j);
        DivSwitchWrapper.Companion companion8 = DivSwitchWrapper.INSTANCE;
        Context context9 = getContext();
        Intrinsics.m19858e(context9, "getContext(...)");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        this.divSwitchWrapper = companion8.m22597a(context9, set, iM15618a, defStyleRes, startAnimationImageWrapper != null ? startAnimationImageWrapper.getIcon() : null, new C4353h(), new C4354i(this), c4355j);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            return divSwitchWrapper.isChecked();
        }
        return false;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: j */
    public void mo12168j(View.OnClickListener onClickListener, View v9) {
        Intrinsics.m19859f(v9, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v9);
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23424a(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22630b(gainFocus, isEnabled());
        }
    }

    public void setActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22593x(getContext().getDrawable(iconId));
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setChecked(checked);
        }
    }

    public void setCheckedQuietly(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22583h(checked);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23431i(enabled);
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22584i(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23111q(enabled);
        }
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23111q(enabled);
        }
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23111q(enabled);
        }
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23111q(enabled);
        }
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23111q(enabled);
        }
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23111q(enabled);
        }
    }

    public void setFifthBottomIconCustomEnabled(Boolean enabled) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFifthBottomIconVisibility(int visibility) {
        FifthBottomAnimationImageWrapper fifthBottomAnimationImageWrapper = this.fifthBottomImageWrapper;
        if (fifthBottomAnimationImageWrapper != null) {
            fifthBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setFirstBottomIconCustomEnabled(Boolean enabled) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFirstBottomIconVisibility(int visibility) {
        FirstBottomAnimationImageWrapper firstBottomAnimationImageWrapper = this.firstBottomImageWrapper;
        if (firstBottomAnimationImageWrapper != null) {
            firstBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setFourthBottomIconCustomEnabled(Boolean enabled) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setFourthBottomIconVisibility(int visibility) {
        FourthBottomAnimationImageWrapper fourthBottomAnimationImageWrapper = this.fourthBottomImageWrapper;
        if (fourthBottomAnimationImageWrapper != null) {
            fourthBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setMiddleNote(String noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12352c0(noteText);
        }
    }

    public void setMiddleNoteAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12353d0(allCaps);
        }
    }

    public void setMiddleNoteColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12354e0(color);
        }
    }

    public void setMiddleNoteColorByAttr(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12355f0(color);
        }
    }

    public void setMiddleNoteCompoundStartIcon(int drawableId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12356g0(drawableId);
        }
    }

    public void setMiddleNoteCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12357h0(enabled);
        }
    }

    public void setMiddleNoteEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12358i0(ellipsize);
        }
    }

    public void setMiddleNoteLinkColor(int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12359j0(color);
        }
    }

    public void setMiddleNoteLinkColorByAttr(@AttrRes int colorAttr) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12360k0(colorAttr);
        }
    }

    public void setMiddleNoteMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12361l0(maxLines);
        }
    }

    public void setMiddleNoteMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12362m0(method);
        }
    }

    public void setMiddleSummary(String summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12365p0(summary);
        }
    }

    public void setMiddleSummaryAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12366q0(allCaps);
        }
    }

    public void setMiddleSummaryColor(@ColorRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12367r0(color);
        }
    }

    public void setMiddleSummaryColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12368s0(color);
        }
    }

    public void setMiddleSummaryCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12369t0(enabled);
        }
    }

    public void setMiddleSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12370u0(ellipsize);
        }
    }

    public void setMiddleSummaryLinkColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12371v0(color);
        }
    }

    public void setMiddleSummaryMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12372w0(maxLines);
        }
    }

    public void setMiddleSummaryMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12373x0(method);
        }
    }

    public void setMiddleSummarySingleLine(boolean state) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12374y0(state);
        }
    }

    public void setMiddleSummaryVisibility(int visibility) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12375z0(visibility);
        }
    }

    public void setMiddleTitle(String title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12342B0(title);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleAllCaps(allCaps);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleColor(@ColorRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleColor(color);
        }
    }

    public void setMiddleTitleColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12343C0(color);
        }
    }

    public void setMiddleTitleCompoundEndIcon(@DrawableRes int drawableId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12344D0(drawableId);
        }
    }

    public void setMiddleTitleCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12345E0(enabled);
        }
    }

    public void setMiddleTitleEllipsize(Ellipsize ellipsize) {
        Intrinsics.m19859f(ellipsize, "ellipsize");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12346F0(ellipsize);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitleMaxLines(maxLines);
        }
    }

    public void setMiddleTitleMovementMethod(MovementMethod method) {
        Intrinsics.m19859f(method, "method");
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12347G0(method);
        }
    }

    public void setMiddleTitleSingleLine(boolean state) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12348H0(state);
        }
    }

    public void setNonActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22595z(getContext().getDrawable(iconId));
        }
    }

    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22636k(listener);
        }
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22586l(listener);
        }
    }

    public void setSecondBottomIconCustomEnabled(Boolean enabled) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setSecondBottomIconVisibility(int visibility) {
        SecondBottomAnimationImageWrapper secondBottomAnimationImageWrapper = this.secondBottomImageWrapper;
        if (secondBottomAnimationImageWrapper != null) {
            secondBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23175E(drawableId);
        }
    }

    public void setStartIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23177G(listener);
        }
    }

    public void setStartIconCustomEnabled(Boolean enabled) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23178H(enabled);
        }
    }

    public void setStartIconSize(@Px int size) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23179I(size);
        }
    }

    public void setStartIconTalkback(String text) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23181K(text);
        }
    }

    public void setStartIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23182L(colorStrategy);
        }
    }

    public void setStartIconVisibility(int visibility) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23183M(visibility);
        }
    }

    public void setSwitchCustomEnabled(Boolean enabled) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22587m(enabled);
        }
    }

    public void setSwitchTalkback(String text) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22589o(text);
        }
    }

    public void setThirdBottomIconCustomEnabled(Boolean enabled) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23120E(enabled);
        }
    }

    public void setThirdBottomIconVisibility(int visibility) {
        ThirdBottomAnimationImageWrapper thirdBottomAnimationImageWrapper = this.thirdBottomImageWrapper;
        if (thirdBottomAnimationImageWrapper != null) {
            thirdBottomAnimationImageWrapper.m23121F(visibility);
        }
    }

    public void setThumbTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22637p(attrId);
        }
    }

    public void setTrackTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22638q(attrId);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.toggle();
        }
    }

    public /* synthetic */ ConstructITDSIIIII(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16963j : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setActiveStartIcon(Drawable icon) {
        Intrinsics.m19859f(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22593x(icon);
        }
    }

    public void setMiddleNote(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12350a0(resId);
        }
    }

    public void setMiddleSummary(CharSequence summary) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12364o0(summary);
        }
    }

    @Override // p344j4.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.setMiddleTitle(title);
        }
    }

    public void setNonActiveStartIcon(Drawable icon) {
        Intrinsics.m19859f(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m22595z(icon);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23176F(iconBackground);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m23180J(resId);
        }
    }

    public void setSwitchTalkback(int resId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo22588n(resId);
        }
    }

    public void setMiddleNote(CharSequence noteText) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12351b0(noteText);
        }
    }

    public void setMiddleSummary(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12363n0(resId);
        }
    }

    public void setMiddleTitle(@StringRes int resId) {
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m12341A0(resId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructITDSIIIII(Context context, AttributeSet attributeSet, int i9, @StyleRes int i10) {
        super(C6506f.f17094v, context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
    }
}
