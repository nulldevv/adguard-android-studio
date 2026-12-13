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
import com.adguard.mobile.multikit.common.p300ui.view.ConstructSwitch;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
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
import p486t5.SwitchTextIconSyncWrapper;
import p488t7.InterfaceC10177a;
import p497u5.StartAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructITS.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B1\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0010\u001a\u00020\u000b2\b\b\u0001\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001aJ\u0019\u0010\u0017\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\u00122\b\b\u0001\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u0017\u0010'\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b-\u0010\u0018J\u0019\u0010-\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u0019\u0010-\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\u001cJ\u0019\u0010.\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u001cJ\u0019\u0010/\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010\u001cJ\u0019\u00100\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u001cJ\u0017\u00101\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b1\u0010#J\u0017\u00102\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u001cJ\u0017\u00103\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b3\u0010+J\u0019\u00105\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b5\u0010\u0018J\u0019\u00105\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u001cJ\u0019\u00105\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b5\u0010\u001aJ\u0017\u00106\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u001cJ\u0017\u00107\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\u001cJ\u0017\u00108\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\u001cJ\u0019\u0010:\u001a\u00020\u00122\b\b\u0001\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u001cJ\u0017\u0010;\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b;\u0010#J\u0017\u0010<\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b<\u0010\u001cJ\u0017\u0010=\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\u001cJ\u0017\u0010>\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010+J\u0017\u0010@\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010\u001cJ\u0017\u0010C\u001a\u00020\u00122\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00122\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bE\u0010DJ!\u0010G\u001a\u00020\u00122\b\b\u0001\u0010$\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020AH\u0016¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\u00122\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010F\u001a\u00020AH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00122\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ\u001d\u0010S\u001a\u00020\u00122\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00120QH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u000bH\u0016¢\u0006\u0004\bV\u0010\u001cJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u000bH\u0016¢\u0006\u0004\bX\u0010\u001cJ\u0017\u0010X\u001a\u00020\u00122\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bX\u0010WJ\u0019\u0010Z\u001a\u00020\u00122\b\b\u0001\u0010Y\u001a\u00020\u000bH\u0016¢\u0006\u0004\bZ\u0010\u001cJ\u0017\u0010[\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u000bH\u0016¢\u0006\u0004\b[\u0010\u001cJ\u0017\u0010\\\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\\\u0010\u001cJ\u0019\u0010\\\u001a\u00020\u00122\b\u0010]\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\b\\\u0010WJ\u0019\u0010_\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bb\u0010\u0018J\u0017\u0010b\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010\u001cJ\u0017\u0010d\u001a\u00020\u00122\u0006\u0010c\u001a\u00020AH\u0016¢\u0006\u0004\bd\u0010DJ+\u0010g\u001a\u00020\u00122\u0006\u0010c\u001a\u00020A2\u0012\u0010f\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u00120eH\u0016¢\u0006\u0004\bg\u0010hJ%\u0010i\u001a\u00020\u00122\u0014\u0010R\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u0012\u0018\u00010eH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010k\u001a\u00020\u00122\u0006\u0010c\u001a\u00020AH\u0016¢\u0006\u0004\bk\u0010DJ\u000f\u0010l\u001a\u00020AH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u0012H\u0016¢\u0006\u0004\bn\u0010oJ\u0019\u0010q\u001a\u00020\u00122\b\u0010R\u001a\u0004\u0018\u00010pH\u0016¢\u0006\u0004\bq\u0010rJ\u0019\u0010s\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bs\u0010`J\u0019\u0010t\u001a\u00020\u00122\b\u0010a\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bt\u0010\u0018J\u0017\u0010t\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\bt\u0010\u001cJ\u0017\u0010v\u001a\u00020\u00122\u0006\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bv\u0010\u001cJ\u0017\u0010w\u001a\u00020\u00122\u0006\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bw\u0010\u001cJ\u0017\u0010y\u001a\u00020\u00122\u0006\u0010x\u001a\u00020AH\u0016¢\u0006\u0004\by\u0010DJ\u0017\u0010z\u001a\u00020\u00122\u0006\u0010x\u001a\u00020AH\u0016¢\u0006\u0004\bz\u0010DJ\u0017\u0010{\u001a\u00020\u00122\u0006\u0010x\u001a\u00020AH\u0016¢\u0006\u0004\b{\u0010DJ\u000f\u0010|\u001a\u00020\u0012H\u0016¢\u0006\u0004\b|\u0010oJ\u0019\u0010}\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\b}\u0010`J\u0019\u0010~\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\b~\u0010`J\u0019\u0010\u007f\u001a\u00020\u00122\b\u0010^\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\b\u007f\u0010`J\u0019\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010^\u001a\u00020AH\u0016¢\u0006\u0005\b\u0080\u0001\u0010DJ&\u0010\u0083\u0001\u001a\u00020\u00122\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010p2\u0007\u0010\u0013\u001a\u00030\u0082\u0001H\u0014¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J1\u0010\u0086\u0001\u001a\u00020\u00122\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J0\u0010\u008c\u0001\u001a\u00020\u00122\u0007\u0010\u0088\u0001\u001a\u00020A2\u0007\u0010\u0089\u0001\u001a\u00020\u000b2\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u0001H\u0014¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0099\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "Lp5/l;", "Lp5/m;", "Lp5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "titleId", "summaryId", "Le7/E;", "v", "(II)V", "", "title", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "b", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "g", "(Landroid/graphics/drawable/Drawable;Z)V", "LX4/a;", "colorStrategy", "setStartIconTintByColorStrategy", "(LX4/a;)V", "Lkotlin/Function0;", "listener", "setStartIconClickListener", "(Lt7/a;)V", "iconId", "setActiveStartIcon", "(Landroid/graphics/drawable/Drawable;)V", "setNonActiveStartIcon", "size", "setStartIconSize", "setStartIconVisibility", "setStartIconBackground", "iconBackground", "enabled", "setStartIconCustomEnabled", "(Ljava/lang/Boolean;)V", "text", "setStartIconTalkback", "checked", "setCheckedQuietly", "Lkotlin/Function1;", "onCheckChanged", "w", "(ZLkotlin/jvm/functions/Function1;)V", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "setChecked", "isChecked", "()Z", "toggle", "()V", "Landroid/view/View$OnClickListener;", "setOnSwitchClickListener", "(Landroid/view/View$OnClickListener;)V", "setSwitchCustomEnabled", "setSwitchTalkback", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "onClickListener", "Landroid/view/View;", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/p;", "Lu5/p;", "startImageViewWrapper", "Lt5/n;", "m", "Lt5/n;", "switchWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructITS extends ConstructBase implements CompactableView, MiddleTextBlock, StartImage, Switch, ActiveStartIcon {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public StartAnimationImageWrapper startImageViewWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public SwitchTextIconSyncWrapper switchWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$a */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7022a extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C7022a(Object obj) {
            super(1, obj, ConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24351b(int i10) {
            return (AnimationView) ((ConstructITS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24351b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$b */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7023b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C7023b(Object obj) {
            super(1, obj, ConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24352b(int i10) {
            return ((ConstructITS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24352b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$c */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/CharSequence;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7024c extends Lambda implements Function1<CharSequence, Unit> {
        public C7024c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24353a(CharSequence charSequence) {
            MiddleTextBlockWrapper2 middleTextBlockWrapper2 = ConstructITS.this.middleTextBlockWrapper;
            if (middleTextBlockWrapper2 != null) {
                middleTextBlockWrapper2.setMiddleTitle(charSequence);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
            m24353a(charSequence);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$d */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C7025d extends Lambda implements Function1<Drawable, Unit> {
        public C7025d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24354a(Drawable drawable) {
            StartAnimationImageWrapper startAnimationImageWrapper = ConstructITS.this.startImageViewWrapper;
            if (startAnimationImageWrapper != null) {
                StartImage.a.m37261b(startAnimationImageWrapper, drawable, false, 2, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
            m24354a(drawable);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$e */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C7026e extends FunctionReferenceImpl implements Function1<Integer, ConstructSwitch> {
        public C7026e(Object obj) {
            super(1, obj, ConstructITS.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final ConstructSwitch m24355b(int i10) {
            return (ConstructSwitch) ((ConstructITS) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ConstructSwitch invoke(Integer num) {
            return m24355b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS$f */
    /* JADX INFO: compiled from: ConstructITS.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C7027f extends Lambda implements InterfaceC10177a<Boolean> {
        public C7027f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructITS.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructITS(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: s */
    public static final void m24346s(ConstructITS this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this$0.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38178g();
        }
    }

    @Override // p442p5.StartImage
    /* JADX INFO: renamed from: b */
    public void mo23412b(@DrawableRes int drawableId, boolean startAnimation) {
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        if (startAnimationImageWrapper != null) {
            startAnimationImageWrapper.mo23412b(drawableId, startAnimation);
            Unit unit = Unit.f31232a;
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                AnimationView iconView = startAnimationImageWrapper.getIconView();
                switchTextIconSyncWrapper.m38161o(iconView != null ? iconView.getDrawable() : null);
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
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                AnimationView iconView = startAnimationImageWrapper.getIconView();
                switchTextIconSyncWrapper.m38161o(iconView != null ? iconView.getDrawable() : null);
            }
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            return switchTextIconSyncWrapper.isChecked();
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
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38173b(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C7027f c7027f = new C7027f();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructITS = C8503j.f33638r0;
        Intrinsics3.m34266f(ConstructITS, "ConstructITS");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructITS, defStyleAttr, defStyleRes, C8503j.f33645s0, C8495b.f33066F);
        StartAnimationImageWrapper.Companion companion = StartAnimationImageWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.startImageViewWrapper = companion.m38430a(context2, set, iM36311a, defStyleRes, new C7022a(this), c7027f);
        MiddleTextBlockWrapper2.Companion bVar = MiddleTextBlockWrapper2.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleTextBlockWrapper = bVar.m24452a(context3, set, iM36311a, defStyleRes, new C7023b(this), c7027f);
        SwitchTextIconSyncWrapper.Companion aVar = SwitchTextIconSyncWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        CharSequence charSequenceM24427c0 = middleTextBlockWrapper2 != null ? middleTextBlockWrapper2.m24427c0() : null;
        C7024c c7024c = new C7024c();
        StartAnimationImageWrapper startAnimationImageWrapper = this.startImageViewWrapper;
        this.switchWrapper = aVar.m38166a(context4, set, iM36311a, defStyleRes, charSequenceM24427c0, c7024c, startAnimationImageWrapper != null ? startAnimationImageWrapper.getIcon() : null, new C7025d(), new C7026e(this), c7027f);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    @Override // p442p5.ActiveStartIcon
    public void setActiveStartIcon(int iconId) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38160n(getContext().getDrawable(iconId));
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setChecked(checked);
        }
    }

    @Override // p442p5.Switch
    public void setCheckedQuietly(boolean checked) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setCheckedQuietly(checked);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.mo38126h(enabled);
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
            Unit unit = Unit.f31232a;
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                switchTextIconSyncWrapper.m38162p(middleTextBlockWrapper2.m24427c0());
            }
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
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38163q(getContext().getDrawable(iconId));
        }
    }

    @Override // p442p5.Switch
    public void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setOnSwitchCheckedChangeListener(listener);
        }
    }

    public void setOnSwitchClickListener(View.OnClickListener listener) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.mo38128j(listener);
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
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.mo38129k(enabled);
        }
    }

    @Override // p442p5.Switch
    public void setSwitchTalkback(String text) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setSwitchTalkback(text);
        }
    }

    @Override // p442p5.Switch
    public void setThumbTintListColorByAttribute(int attrId) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setThumbTintListColorByAttribute(attrId);
        }
    }

    @Override // p442p5.Switch
    public void setTrackTintListColorByAttribute(int attrId) {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setTrackTintListColorByAttribute(attrId);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.toggle();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m24349v(@StringRes int titleId, @StringRes int summaryId) {
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m24447w0(titleId, summaryId);
            Unit unit = Unit.f31232a;
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                switchTextIconSyncWrapper.m38162p(middleTextBlockWrapper2.m24427c0());
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m24350w(boolean checked, Function1<? super Boolean, Unit> onCheckChanged) {
        Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38179l(checked, onCheckChanged);
        }
    }

    public /* synthetic */ ConstructITS(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33068G : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38160n(icon);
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
            Unit unit = Unit.f31232a;
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                switchTextIconSyncWrapper.m38162p(middleTextBlockWrapper2.m24427c0());
            }
        }
    }

    public void setNonActiveStartIcon(Drawable icon) {
        Intrinsics3.m34267g(icon, "icon");
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.m38163q(icon);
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
        SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
        if (switchTextIconSyncWrapper != null) {
            switchTextIconSyncWrapper.setSwitchTalkback(resId);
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
            Unit unit = Unit.f31232a;
            SwitchTextIconSyncWrapper switchTextIconSyncWrapper = this.switchWrapper;
            if (switchTextIconSyncWrapper != null) {
                switchTextIconSyncWrapper.m38162p(middleTextBlockWrapper2.m24427c0());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructITS(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33269W, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
        setOnClickListener(new View.OnClickListener() { // from class: o5.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConstructITS.m24346s(this.f38792e, view);
            }
        });
    }
}
