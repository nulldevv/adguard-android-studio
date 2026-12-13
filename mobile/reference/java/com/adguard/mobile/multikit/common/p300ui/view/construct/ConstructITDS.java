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
import p442p5.ActiveStartIcon;
import p442p5.MiddleTextBlock;
import p442p5.StartImage;
import p442p5.Switch;
import p486t5.DivSwitchWrapper;
import p488t7.InterfaceC10177a;
import p497u5.StartAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITDS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u000b2\b\b\u0001\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001b\u001a\u00020\u00132\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ\u0019\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00132\b\b\u0001\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u001fJ\u0017\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\u001fJ\u0017\u0010-\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b/\u0010\u001cJ\u0019\u0010/\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b/\u0010\u001dJ\u0019\u0010/\u001a\u00020\u00132\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u001fJ\u0019\u00100\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u001fJ\u0019\u00101\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u001fJ\u0019\u00102\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u001fJ\u0017\u00103\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b3\u0010&J\u0017\u00104\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u001fJ\u0017\u00105\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b5\u0010.J\u0019\u00107\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b7\u0010\u001cJ\u0019\u00107\u001a\u00020\u00132\b\b\u0001\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\u001fJ\u0019\u00107\u001a\u00020\u00132\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b7\u0010\u001dJ\u0017\u00108\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u001fJ\u0017\u00109\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\u001fJ\u0017\u0010:\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u001fJ\u0019\u0010<\u001a\u00020\u00132\b\b\u0001\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u001fJ\u0017\u0010=\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b=\u0010&J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b>\u0010\u001fJ\u0017\u0010?\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b?\u0010\u001fJ\u0017\u0010@\u001a\u00020\u00132\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b@\u0010.J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bB\u0010\u001fJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bG\u0010FJ!\u0010I\u001a\u00020\u00132\b\b\u0001\u0010'\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020CH\u0016¢\u0006\u0004\bI\u0010JJ!\u0010M\u001a\u00020\u00132\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010H\u001a\u00020CH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00132\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u001d\u0010U\u001a\u00020\u00132\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u000bH\u0016¢\u0006\u0004\bX\u0010\u001fJ\u0017\u0010X\u001a\u00020\u00132\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u00132\u0006\u0010W\u001a\u00020\u000bH\u0016¢\u0006\u0004\bZ\u0010\u001fJ\u0017\u0010Z\u001a\u00020\u00132\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bZ\u0010YJ\u0019\u0010\\\u001a\u00020\u00132\b\u0010[\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\\\u0010\u001cJ\u0017\u0010\\\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\\\u0010\u001fJ\u0017\u0010^\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u000bH\u0016¢\u0006\u0004\b^\u0010\u001fJ\u0017\u0010_\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u000bH\u0016¢\u0006\u0004\b_\u0010\u001fJ\u0019\u0010a\u001a\u00020\u00132\b\b\u0001\u0010`\u001a\u00020\u000bH\u0016¢\u0006\u0004\ba\u0010\u001fJ\u0017\u0010b\u001a\u00020\u00132\u0006\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010\u001fJ\u0017\u0010c\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\bc\u0010\u001fJ\u0019\u0010c\u001a\u00020\u00132\b\u0010d\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bc\u0010YJ\u0019\u0010f\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bf\u0010gJ\u0019\u0010h\u001a\u00020\u00132\b\u0010[\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bh\u0010\u001cJ\u0017\u0010h\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\bh\u0010\u001fJ\u0017\u0010j\u001a\u00020\u00132\u0006\u0010i\u001a\u00020CH\u0016¢\u0006\u0004\bj\u0010FJ+\u0010m\u001a\u00020\u00132\u0006\u0010i\u001a\u00020C2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00130kH\u0016¢\u0006\u0004\bm\u0010nJ%\u0010o\u001a\u00020\u00132\u0014\u0010T\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u0013\u0018\u00010kH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00132\u0006\u0010i\u001a\u00020CH\u0016¢\u0006\u0004\bq\u0010FJ\u000f\u0010r\u001a\u00020CH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0013H\u0016¢\u0006\u0004\bt\u0010uJ\u0019\u0010w\u001a\u00020\u00132\b\u0010T\u001a\u0004\u0018\u00010vH\u0016¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\by\u0010gJ\u0017\u0010{\u001a\u00020\u00132\u0006\u0010z\u001a\u00020CH\u0016¢\u0006\u0004\b{\u0010FJ\u0017\u0010|\u001a\u00020\u00132\u0006\u0010z\u001a\u00020CH\u0016¢\u0006\u0004\b|\u0010FJ\u0017\u0010}\u001a\u00020\u00132\u0006\u0010z\u001a\u00020CH\u0016¢\u0006\u0004\b}\u0010FJ\u000f\u0010~\u001a\u00020\u0013H\u0016¢\u0006\u0004\b~\u0010uJ\u0019\u0010\u007f\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\b\u007f\u0010gJ\u001b\u0010\u0080\u0001\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0005\b\u0080\u0001\u0010gJ\u001b\u0010\u0081\u0001\u001a\u00020\u00132\b\u0010e\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0005\b\u0081\u0001\u0010gJ\u0019\u0010\u0082\u0001\u001a\u00020\u00132\u0006\u0010e\u001a\u00020CH\u0016¢\u0006\u0005\b\u0082\u0001\u0010FJ'\u0010\u0086\u0001\u001a\u00020\u00132\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010v2\b\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0014¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J1\u0010\u0089\u0001\u001a\u00020\u00132\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J0\u0010\u008f\u0001\u001a\u00020\u00132\u0007\u0010\u008b\u0001\u001a\u00020C2\u0007\u0010\u008c\u0001\u001a\u00020\u000b2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0014¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009c\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "Lp5/l;", "Lp5/m;", "Lp5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "summary", "Le7/E;", "t", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "titleId", "summaryId", "s", "(II)V", "", "setMiddleTitle", "(Ljava/lang/String;)V", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "iconId", "setActiveStartIcon", "(Landroid/graphics/drawable/Drawable;)V", "setNonActiveStartIcon", "text", "setSwitchTalkback", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "setStartIconTalkback", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "onCheckChanged", "u", "(ZLkotlin/jvm/functions/Function1;)V", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "setSwitchCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lt5/j;", "m", "Lt5/j;", "divSwitchWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITDS extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, Switch, ActiveStartIcon {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DivSwitchWrapper divSwitchWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS$a */
    /* JADX INFO: compiled from: ConstructITDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6960a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6960a(Object obj) {
            super(1, obj, ConstructITDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24277b(int i10) {
            return ((ConstructITDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24277b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS$b */
    /* JADX INFO: compiled from: ConstructITDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6961b extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6961b(Object obj) {
            super(1, obj, ConstructITDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24278b(int i10) {
            return (AnimationView) ((ConstructITDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24278b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS$c */
    /* JADX INFO: compiled from: ConstructITDS.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6962c extends Lambda implements Function1<Drawable, Unit> {
        public C6962c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24279a(Drawable drawable) {
            StartAnimationImageWrapper startAnimationImageWrapper = ConstructITDS.this.startImageViewWrapper;
            if (startAnimationImageWrapper != null) {
                StartImage.a.m37261b(startAnimationImageWrapper, drawable, false, 2, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m24279a(drawable);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS$d */
    /* JADX INFO: compiled from: ConstructITDS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6963d extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6963d(Object obj) {
            super(1, obj, ConstructITDS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24280b(int i10) {
            return ((ConstructITDS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24280b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS$e */
    /* JADX INFO: compiled from: ConstructITDS.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6964e extends Lambda implements InterfaceC10177a<Boolean> {
        public C6964e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITDS.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITDS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
            Unit unit = Unit.f31232a;
            DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
            if (divSwitchWrapper != null) {
                AnimationView iconView = startAnimationImageWrapper.getIconView();
                divSwitchWrapper.m38135w(iconView != null ? iconView.getDrawable() : null);
            }
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: g */
    public void mo23414g(Drawable icon, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23414g(icon, startAnimation);
            Unit unit = Unit.f31232a;
            DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
            if (divSwitchWrapper != null) {
                AnimationView iconView = startAnimationImageWrapper.getIconView();
                divSwitchWrapper.m38135w(iconView != null ? iconView.getDrawable() : null);
            }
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
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38173b(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C6964e c6964e = new C6964e();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITDS = C8503j.f33494Z;
        Intrinsics3.m34266f(ConstructITDS, "ConstructITDS");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITDS, defStyleAttr, defStyleRes, C8503j.f33502a0, C8495b.f33153p);
        MiddleTextBlockWrapper2.Companion companion = MiddleTextBlockWrapper2.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.middleTextBlockWrapper = companion.m24452a(context2, set, iM36311a, defStyleRes, new C6960a(this), c6964e);
        StartAnimationImageWrapper.Companion companion2 = StartAnimationImageWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.startImageViewWrapper = companion2.m38430a(context3, set, iM36311a, defStyleRes, new C6961b(this), c6964e);
        DivSwitchWrapper.Companion companion3 = DivSwitchWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        this.divSwitchWrapper = companion3.m38139a(context4, set, iM36311a, defStyleRes, startAnimationImageWrapper != null ? startAnimationImageWrapper.getIcon() : null, new C6962c(), new C6963d(this), c6964e);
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
    public void m24274s(@StringRes int titleId, @StringRes int summaryId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24447w0(titleId, summaryId);
        }
    }

    @Override // p442p5.ActiveStartIcon
    public void setActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38133t(getContext().getDrawable(iconId));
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
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.mo38126h(enabled);
        }
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.m38365w(enabled);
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

    @Override // p442p5.ActiveStartIcon
    public void setNonActiveStartIcon(int iconId) {
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38136x(getContext().getDrawable(iconId));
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
    public void m24275t(CharSequence title, CharSequence summary) {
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
    public void m24276u(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38179l(checked, onCheckChanged);
        }
    }

    public /* synthetic */ ConstructITDS(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33156q : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38133t(icon);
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

    public void setNonActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        DivSwitchWrapper divSwitchWrapper = this.divSwitchWrapper;
        if (divSwitchWrapper != null) {
            divSwitchWrapper.m38136x(icon);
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
    public ConstructITDS(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33260N, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
    }
}
