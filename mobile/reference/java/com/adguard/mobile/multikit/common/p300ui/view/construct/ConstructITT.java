package com.adguard.mobile.multikit.common.p300ui.view.construct;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.EndTextBlockWrapper2;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.MiddleTextBlockWrapper2;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p363i3.C8503j;
import p431o5.CompactableView;
import p431o5.ConstructExtensions;
import p442p5.EndTextBlock;
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p497u5.StartAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITT.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b(\u0010\u0015J\u0019\u0010(\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0017J\u0019\u0010)\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0017J\u0019\u0010*\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0017J\u0019\u0010+\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001eJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010&J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b0\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0017J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b0\u0010\u0015J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u0019\u00105\u001a\u00020\u00112\b\b\u0001\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0017J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b6\u0010\u001eJ\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\u0017J\u0017\u00108\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\u0017J\u0017\u00109\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010&J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b@\u0010?J!\u0010B\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\n2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020\u00112\b\b\u0001\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010\u0017J\u0017\u0010J\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010\u0017J\u0017\u0010K\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\u0017J\u0019\u0010K\u001a\u00020\u00112\b\u0010L\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bK\u0010MJ\u0019\u0010O\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u00112\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ\u001d\u0010W\u001a\u00020\u00112\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00110UH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010Z\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bZ\u0010\u0013J\u0017\u0010Z\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\bZ\u0010\u0017J#\u0010[\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b]\u0010\u0013J\u0019\u0010]\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b]\u0010\u0015J\u0019\u0010]\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b]\u0010\u0017J\u0019\u0010^\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b^\u0010\u0017J\u0019\u0010_\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b_\u0010\u0017J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b`\u0010\u001eJ\u0019\u0010a\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\ba\u0010\u0017J\u0017\u0010b\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\bb\u0010\u0017J\u0017\u0010c\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\bc\u0010&J\u0017\u0010d\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bd\u0010\u0017J\u0019\u0010e\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\be\u0010\u0013J\u0019\u0010e\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\be\u0010\u0015J\u0019\u0010e\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\be\u0010\u0017J\u0019\u0010f\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\bf\u0010\u0017J\u0019\u0010g\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\bg\u0010\u0017J\u0017\u0010h\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bh\u0010\u001eJ\u0017\u0010i\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\bi\u0010\u0017J\u0017\u0010j\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\bj\u0010&J\u0019\u0010k\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bk\u0010\u0013J\u0019\u0010k\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\bk\u0010\u0017J\u0017\u0010l\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\bl\u0010\u0017J\u0017\u0010m\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\bm\u0010&J\u0017\u0010n\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bn\u0010\u0017J\u0017\u0010o\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bo\u0010?J\u0017\u0010p\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bp\u0010?J\u0019\u0010q\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bq\u0010PJ\u0019\u0010r\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\br\u0010PJ\u0019\u0010s\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bs\u0010PJ\u0017\u0010u\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016¢\u0006\u0004\bu\u0010?J\u0017\u0010v\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016¢\u0006\u0004\bv\u0010?J\u0017\u0010w\u001a\u00020\u00112\u0006\u0010t\u001a\u00020<H\u0016¢\u0006\u0004\bw\u0010?J\u000f\u0010x\u001a\u00020\u0011H\u0016¢\u0006\u0004\bx\u0010yJ\u0019\u0010z\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bz\u0010PJ\u0019\u0010{\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b{\u0010PJ\u0019\u0010|\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b|\u0010PJ\u0017\u0010}\u001a\u00020\u00112\u0006\u0010N\u001a\u00020<H\u0016¢\u0006\u0004\b}\u0010?J&\u0010\u0082\u0001\u001a\u00020\u00112\b\u0010\u007f\u001a\u0004\u0018\u00010~2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J1\u0010\u0085\u0001\u001a\u00020\u00112\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J0\u0010\u008b\u0001\u001a\u00020\u00112\u0007\u0010\u0087\u0001\u001a\u00020<2\u0007\u0010\u0088\u0001\u001a\u00020\n2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0014¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010\u0092\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u0098\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "Lp5/l;", "Lp5/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "text", "setStartIconTalkback", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)V", "setEndTitle", "setEndTitleColor", "setEndTitleColorByAttr", "setEndTitleMovementMethod", "setEndTitleCompoundEndIcon", "setEndTitleMaxLines", "setEndTitleEllipsize", "setEndTitleVisibility", "setEndSummary", "setEndSummaryColor", "setEndSummaryColorByAttr", "setEndSummaryMovementMethod", "setEndSummaryMaxLines", "setEndSummaryEllipsize", "setEndNote", "setEndNoteMaxLines", "setEndNoteEllipsize", "setEndSummaryVisibility", "setEndTitleSingleLine", "setEndSummarySingleLine", "setEndTitleCustomEnabled", "setEndSummaryCustomEnabled", "setEndNoteCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "m", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/a;", "endTextBlockWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITT extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, EndTextBlock {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndTextBlockWrapper2 endTextBlockWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$a */
    /* JADX INFO: compiled from: ConstructITT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7028a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C7028a(Object obj) {
            super(1, obj, ConstructITT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24357b(int i10) {
            return ((ConstructITT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24357b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$b */
    /* JADX INFO: compiled from: ConstructITT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7029b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C7029b(Object obj) {
            super(1, obj, ConstructITT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24358b(int i10) {
            return ((ConstructITT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24358b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$c */
    /* JADX INFO: compiled from: ConstructITT.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7030c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7030c(Object obj) {
            super(1, obj, ConstructITT.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24359b(int i10) {
            return (AnimationView) ((ConstructITT) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24359b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT$d */
    /* JADX INFO: compiled from: ConstructITT.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C7031d extends Lambda implements InterfaceC10177a<Boolean> {
        public C7031d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITT.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
        }
    }

    @Override // p442p5.EndTextBlock
    /* JADX INFO: renamed from: d */
    public void mo24356d(String title, String summary) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.mo24356d(title, summary);
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: g */
    public void mo23414g(Drawable icon, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23414g(icon, startAnimation);
        }
    }

    @Override // p442p5.MiddleTextBlock
    /* JADX INFO: renamed from: l */
    public void mo24175l() {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.mo24175l();
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39335a(gainFocus, isEnabled());
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m39335a(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C7031d c7031d = new C7031d();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITT = C8503j.f33652t0;
        Intrinsics3.m34266f(ConstructITT, "ConstructITT");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITT, defStyleAttr, defStyleRes, C8503j.f33659u0, C8495b.f33070H);
        EndTextBlockWrapper2.Companion companion = EndTextBlockWrapper2.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.endTextBlockWrapper = companion.m24421a(context2, set, iM36311a, defStyleRes, new C7028a(this), c7031d);
        MiddleTextBlockWrapper2.Companion companion2 = MiddleTextBlockWrapper2.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m24452a(context3, set, iM36311a, defStyleRes, new C7029b(this), c7031d);
        StartAnimationImageWrapper.Companion companion3 = StartAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.startImageViewWrapper = companion3.m38430a(context4, set, iM36311a, defStyleRes, new C7030c(this), c7031d);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m39344i(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
        }
    }

    public void setEndNote(String noteText) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24397d0(noteText);
        }
    }

    public void setEndNoteCustomEnabled(Boolean enabled) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24398e0(enabled);
        }
    }

    public void setEndNoteEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24399f0(ellipsize);
        }
    }

    public void setEndNoteMaxLines(int maxLines) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24400g0(maxLines);
        }
    }

    public void setEndSummary(String summary) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24403j0(summary);
        }
    }

    public void setEndSummaryColor(@ColorRes int color) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24404k0(color);
        }
    }

    public void setEndSummaryColorByAttr(@AttrRes int color) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24405l0(color);
        }
    }

    public void setEndSummaryCustomEnabled(Boolean enabled) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24406m0(enabled);
        }
    }

    public void setEndSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24407n0(ellipsize);
        }
    }

    public void setEndSummaryMaxLines(int maxLines) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24408o0(maxLines);
        }
    }

    public void setEndSummaryMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24409p0(method);
        }
    }

    public void setEndSummarySingleLine(boolean state) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24410q0(state);
        }
    }

    public void setEndSummaryVisibility(int visibility) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24411r0(visibility);
        }
    }

    public void setEndTitle(String title) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24414u0(title);
        }
    }

    public void setEndTitleColor(@ColorRes int color) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24415v0(color);
        }
    }

    public void setEndTitleColorByAttr(@AttrRes int color) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24416w0(color);
        }
    }

    public void setEndTitleCompoundEndIcon(@DrawableRes int drawableId) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24417x0(drawableId);
        }
    }

    public void setEndTitleCustomEnabled(Boolean enabled) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24418y0(enabled);
        }
    }

    public void setEndTitleEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24419z0(ellipsize);
        }
    }

    public void setEndTitleMaxLines(int maxLines) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24392A0(maxLines);
        }
    }

    public void setEndTitleMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24393B0(method);
        }
    }

    public void setEndTitleSingleLine(boolean state) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24394C0(state);
        }
    }

    public void setEndTitleVisibility(int visibility) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24395D0(visibility);
        }
    }

    public void setMiddleNote(String noteText) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24429e0(noteText);
        }
    }

    public void setMiddleNoteAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24430f0(allCaps);
        }
    }

    public void setMiddleNoteColor(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24431g0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteColorByAttr(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNoteColorByAttr(color);
        }
    }

    public void setMiddleNoteCompoundStartIcon(int drawableId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24432h0(drawableId);
        }
    }

    public void setMiddleNoteCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24433i0(enabled);
        }
    }

    public void setMiddleNoteEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24434j0(ellipsize);
        }
    }

    public void setMiddleNoteLinkColor(int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24435k0(color);
        }
    }

    public void setMiddleNoteLinkColorByAttr(@AttrRes int colorAttr) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24436l0(colorAttr);
        }
    }

    public void setMiddleNoteMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24437m0(maxLines);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNoteMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNoteMovementMethod(method);
        }
    }

    public void setMiddleSummary(String summary) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24439o0(summary);
        }
    }

    public void setMiddleSummaryAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24440p0(allCaps);
        }
    }

    public void setMiddleSummaryColor(@ColorRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24441q0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryColorByAttr(color);
        }
    }

    public void setMiddleSummaryCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24442r0(enabled);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryEllipsize(ellipsize);
        }
    }

    public void setMiddleSummaryLinkColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24443s0(color);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummaryMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummaryMaxLines(maxLines);
        }
    }

    public void setMiddleSummaryMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24444t0(method);
        }
    }

    public void setMiddleSummarySingleLine(boolean state) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24445u0(state);
        }
    }

    public void setMiddleSummaryVisibility(int visibility) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24446v0(visibility);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(String title) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(title);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleAllCaps(boolean allCaps) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleAllCaps(allCaps);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleColor(@ColorRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleColor(color);
        }
    }

    public void setMiddleTitleColorByAttr(@AttrRes int color) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24449y0(color);
        }
    }

    public void setMiddleTitleCompoundEndIcon(@DrawableRes int drawableId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24450z0(drawableId);
        }
    }

    public void setMiddleTitleCustomEnabled(Boolean enabled) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24423A0(enabled);
        }
    }

    public void setMiddleTitleEllipsize(Ellipsize ellipsize) {
        Intrinsics3.m34267g(ellipsize, "ellipsize");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24424B0(ellipsize);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitleMaxLines(int maxLines) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitleMaxLines(maxLines);
        }
    }

    public void setMiddleTitleMovementMethod(MovementMethod method) {
        Intrinsics3.m34267g(method, "method");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24425C0(method);
        }
    }

    public void setMiddleTitleSingleLine(boolean state) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24426D0(state);
        }
    }

    public void setStartIconBackground(int drawableId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38423K(drawableId);
        }
    }

    public void setStartIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38425M(listener);
        }
    }

    public void setStartIconCustomEnabled(Boolean enabled) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38426N(enabled);
        }
    }

    public void setStartIconSize(@Px int size) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38427O(size);
        }
    }

    public void setStartIconTalkback(String text) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38429Q(text);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconTintByColorStrategy(colorStrategy);
        }
    }

    @Override // p442p5.StartImage
    public void setStartIconVisibility(int visibility) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.setStartIconVisibility(visibility);
        }
    }

    public /* synthetic */ ConstructITT(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33072I : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setEndNote(@StringRes int resId) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24396c0(resId);
        }
    }

    public void setEndSummary(CharSequence summary) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24402i0(summary);
        }
    }

    public void setEndTitle(CharSequence title) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24413t0(title);
        }
    }

    public void setMiddleNote(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24428d0(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleSummary(CharSequence summary) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleSummary(summary);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(CharSequence title) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(title);
        }
    }

    public void setStartIconBackground(Drawable iconBackground) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38424L(iconBackground);
        }
    }

    public void setStartIconTalkback(int resId) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38428P(resId);
        }
    }

    public void setEndSummary(@StringRes int resId) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24401h0(resId);
        }
    }

    public void setEndTitle(@StringRes int resId) {
        EndTextBlockWrapper2 endTextBlockWrapper2 = this.endTextBlockWrapper;
        if (endTextBlockWrapper2 != null) {
            endTextBlockWrapper2.m24412s0(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleNote(CharSequence noteText) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleNote(noteText);
        }
    }

    public void setMiddleSummary(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24438n0(resId);
        }
    }

    @Override // p442p5.MiddleTextBlock
    public void setMiddleTitle(@StringRes int resId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.setMiddleTitle(resId);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructITT(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33270X, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
