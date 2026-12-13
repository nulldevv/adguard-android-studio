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
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.MiddleTextBlockWrapper2;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p363i3.C8503j;
import p431o5.CompactableView;
import p431o5.ConstructExtensions;
import p442p5.MiddleImage;
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p442p5.Switch;
import p486t5.DivSwitchWrapper;
import p488t7.InterfaceC10177a;
import p497u5.MiddleAnimationImageWrapper;
import p497u5.StartAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITIDS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010!J\u0019\u0010#\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00132\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u0010/\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u001cJ#\u00105\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b7\u00100J\u0019\u00107\u001a\u00020\u00132\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00107\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\u001cJ\u0019\u0010:\u001a\u00020\u00132\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u001cJ\u0019\u0010;\u001a\u00020\u00132\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\u001cJ\u0017\u0010>\u001a\u00020\u00132\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u00132\b\b\u0001\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010\u001cJ\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\u001cJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\u00132\b\u00104\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bG\u00100J\u0019\u0010G\u001a\u00020\u00132\b\u00104\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bG\u00108J\u0019\u0010G\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bG\u0010\u001cJ\u0019\u0010H\u001a\u00020\u00132\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bH\u0010\u001cJ\u0019\u0010I\u001a\u00020\u00132\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bI\u0010\u001cJ\u0019\u0010J\u001a\u00020\u00132\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bJ\u0010\u001cJ\u0017\u0010K\u001a\u00020\u00132\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bK\u0010?J\u0017\u0010L\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bL\u0010\u001cJ\u0017\u0010M\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bM\u0010FJ\u0017\u0010N\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\bN\u0010\u001cJ\u0019\u0010P\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bP\u00100J\u0019\u0010P\u001a\u00020\u00132\b\b\u0001\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bP\u0010\u001cJ\u0019\u0010P\u001a\u00020\u00132\b\u0010O\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bP\u00108J\u0017\u0010Q\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bQ\u0010\u001cJ\u0017\u0010R\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bR\u0010\u001cJ\u0017\u0010S\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\bS\u0010\u001cJ\u0019\u0010U\u001a\u00020\u00132\b\b\u0001\u0010T\u001a\u00020\u000bH\u0016¢\u0006\u0004\bU\u0010\u001cJ\u0017\u0010V\u001a\u00020\u00132\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bV\u0010?J\u0017\u0010W\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010\u001cJ\u0017\u0010X\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bX\u0010FJ\u0017\u0010Y\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bY\u0010\u001cJ\u0017\u0010[\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u0011H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010\\J\u0017\u0010_\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010\\J\u0017\u0010`\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0004\b`\u0010\\J\u0017\u0010a\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0004\ba\u0010\\J\u000f\u0010b\u001a\u00020\u0013H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bd\u0010$J\u0019\u0010e\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\be\u0010$J\u0019\u0010f\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bf\u0010$J\u001f\u0010g\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bg\u0010\u0015J\u0017\u0010h\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010\u001cJ\u0017\u0010i\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\bi\u0010\u001cJ\u0019\u0010i\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bi\u0010!J\u0019\u0010j\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\bj\u0010$J\u001d\u0010k\u001a\u00020\u00132\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130)H\u0016¢\u0006\u0004\bk\u0010,J\u0019\u0010l\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bl\u00100J\u0017\u0010l\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\bl\u0010\u001cJ\u0017\u0010n\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u0011H\u0016¢\u0006\u0004\bn\u0010\\J+\u0010q\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u00112\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00130oH\u0016¢\u0006\u0004\bq\u0010rJ%\u0010s\u001a\u00020\u00132\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0013\u0018\u00010oH\u0016¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u0011H\u0016¢\u0006\u0004\bu\u0010\\J\u000f\u0010v\u001a\u00020\u0011H\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\u0013H\u0016¢\u0006\u0004\bx\u0010cJ\u0019\u0010z\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\bz\u0010{J\u000f\u0010|\u001a\u00020\u0013H\u0016¢\u0006\u0004\b|\u0010cJ\u0019\u0010}\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b}\u0010$J\u0019\u0010~\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b~\u00100J\u0017\u0010~\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b~\u0010\u001cJ\u0019\u0010\u0080\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u001cJ\u0019\u0010\u0081\u0001\u001a\u00020\u00132\u0006\u0010\u007f\u001a\u00020\u000bH\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u001cJ'\u0010\u0085\u0001\u001a\u00020\u00132\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010y2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J/\u0010\u0088\u0001\u001a\u00020\u00132\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0019\u0010\u008a\u0001\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\\J0\u0010\u008f\u0001\u001a\u00020\u00132\u0007\u0010\u008b\u0001\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020\u000b2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0014¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006 \u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/l;", "Lp5/j;", "Lp5/i;", "Lp5/m;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "drawableId", "", "startAnimation", "Le7/E;", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "size", "setStartIconSize", "(I)V", "visibility", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "", "text", "setStartIconTalkback", "(Ljava/lang/String;)V", "resId", "", "title", "summary", "t", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "setMiddleTitle", "(Ljava/lang/CharSequence;)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "setMiddleNoteCompoundStartIcon", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "setMiddleSummaryVisibility", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "()V", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "f", "setMiddleIconVisibility", "setMiddleIconBackground", "setMiddleIconCustomEnabled", "setMiddleIconClickListener", "setMiddleIconTalkback", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "onCheckChanged", "u", "(ZLkotlin/jvm/functions/Function1;)V", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setChecked", "isChecked", "()Z", "toggle", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "s", "setSwitchCustomEnabled", "setSwitchTalkback", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "setEnabled", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lu5/p;", "k", "Lu5/p;", "startImageViewWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/n;", "m", "Lu5/n;", "middleImageWrapper", "Lt5/j;", "n", "Lt5/j;", "divSwitchWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITIDS extends ConstructBase implements CompactableView, StartImage, MiddleTextBlock, MiddleImage, Switch {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public MiddleAnimationImageWrapper middleImageWrapper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public DivSwitchWrapper divSwitchWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$a */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7002a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7002a(Object obj) {
            super(1, obj, ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24328b(int i10) {
            return (AnimationView) ((ConstructITIDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24328b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$b */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7003b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C7003b(Object obj) {
            super(1, obj, ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24329b(int i10) {
            return ((ConstructITIDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24329b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$c */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7004c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7004c(Object obj) {
            super(1, obj, ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24330b(int i10) {
            return (AnimationView) ((ConstructITIDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24330b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$d */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7005d extends Lambda implements Function1<Drawable, Unit> {
        public C7005d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24331a(Drawable drawable) {
            StartAnimationImageWrapper startAnimationImageWrapper = ConstructITIDS.this.startImageViewWrapper;
            if (startAnimationImageWrapper != null) {
                StartImage.a.m37261b(startAnimationImageWrapper, drawable, false, 2, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m24331a(drawable);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$e */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7006e extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C7006e(Object obj) {
            super(1, obj, ConstructITIDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24332b(int i10) {
            return ((ConstructITIDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24332b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS$f */
    /* JADX INFO: compiled from: ConstructITIDS.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C7007f extends Lambda implements InterfaceC10177a<Boolean> {
        public C7007f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITIDS.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITIDS(Context context, AttributeSet attributeSet) {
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

    @Override // p442p5.MiddleImage
    /* JADX INFO: renamed from: f */
    public void mo23413f(int drawableId, boolean startAnimation) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.mo23413f(drawableId, startAnimation);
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

    @Override // android.widget.Checkable
    public boolean isChecked() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            return divSwitchWrapper.isChecked();
        }
        return false;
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
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38173b(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, int defStyleAttr, @StyleRes int defStyleRes) {
        C7007f c7007f = new C7007f();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITIDS = C8503j.f33590l0;
        Intrinsics3.m34266f(ConstructITIDS, "ConstructITIDS");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITIDS, defStyleAttr, defStyleRes, C8503j.f33598m0, C8495b.f33174x);
        StartAnimationImageWrapper.Companion companion = StartAnimationImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.startImageViewWrapper = companion.m38430a(context2, set, iM36311a, defStyleRes, new C7002a(this), c7007f);
        MiddleTextBlockWrapper2.Companion companion2 = MiddleTextBlockWrapper2.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m24452a(context3, set, iM36311a, defStyleRes, new C7003b(this), c7007f);
        MiddleAnimationImageWrapper.Companion companion3 = MiddleAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.middleImageWrapper = companion3.m38419a(context4, set, iM36311a, defStyleRes, new C7004c(this), c7007f);
        DivSwitchWrapper.Companion companion4 = DivSwitchWrapper.INSTANCE;
        Context context5 = getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        this.divSwitchWrapper = companion4.m38139a(context5, set, iM36311a, defStyleRes, startAnimationImageWrapper != null ? startAnimationImageWrapper.getIcon() : null, new C7005d(), new C7006e(this), c7007f);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m24325s() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38134u();
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setChecked(checked);
        }
    }

    @Override // p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setCheckedQuietly(checked);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
        }
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38365w(enabled);
        }
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38126h(enabled);
        }
    }

    public void setMiddleIconBackground(int drawableId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38412K(drawableId);
        }
    }

    public void setMiddleIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38414M(listener);
        }
    }

    public void setMiddleIconCustomEnabled(Boolean enabled) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38415N(enabled);
        }
    }

    public void setMiddleIconTalkback(String text) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38417P(text);
        }
    }

    public void setMiddleIconVisibility(int visibility) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38418Q(visibility);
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

    @Override // p442p5.Switch
    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setOnSwitchCheckedChangeListener(listener);
        }
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38128j(listener);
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

    public void setSwitchCustomEnabled(Boolean enabled) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38129k(enabled);
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(String text) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setSwitchTalkback(text);
        }
    }

    @Override // p442p5.Switch
    public void setThumbTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setThumbTintListColorByAttribute(attrId);
        }
    }

    @Override // p442p5.Switch
    public void setTrackTintListColorByAttribute(int attrId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setTrackTintListColorByAttribute(attrId);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m24326t(CharSequence title, CharSequence summary) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24448x0(title, summary);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.toggle();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m24327u(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38179l(checked, onCheckChanged);
        }
    }

    public /* synthetic */ ConstructITIDS(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33176y : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setMiddleIconBackground(Drawable iconBackground) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38413L(iconBackground);
        }
    }

    public void setMiddleIconTalkback(int resId) {
        MiddleAnimationImageWrapper middleAnimationImageWrapper = this.middleImageWrapper;
        if (middleAnimationImageWrapper != null) {
            middleAnimationImageWrapper.m38416O(resId);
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

    @Override // p442p5.Switch
    public void setSwitchTalkback(int resId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.setSwitchTalkback(resId);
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
    public ConstructITIDS(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33266T, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
