package com.adguard.mobile.multikit.common.p300ui.view.construct;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructHybridCheckBox;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructHTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p300ui.view.construct.wrapper.text.MiddleTextBlockWrapper2;
import p235X4.ColorStrategy;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8500g;
import p363i3.C8503j;
import p431o5.CompactableView;
import p431o5.ConstructExtensions;
import p442p5.CompoundButton;
import p442p5.EndImage;
import p442p5.MiddleTextBlock;
import p486t5.HybridCheckBoxWrapper;
import p488t7.InterfaceC10177a;
import p497u5.EndAnimationImageWrapper;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructHTI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b(\u0010\u0015J\u0019\u0010(\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0017J\u0019\u0010)\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0017J\u0019\u0010*\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0017J\u0019\u0010+\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001eJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010&J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b0\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0017J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b0\u0010\u0015J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u0019\u00105\u001a\u00020\u00112\b\b\u0001\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0017J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b6\u0010\u001eJ\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\u0017J\u0017\u00108\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\u0017J\u0017\u00109\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010&J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b@\u0010?J!\u0010B\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\n2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\u0017J\u001d\u0010K\u001a\u00020\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\u0017J\u0019\u0010M\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010OJ\u0019\u0010Q\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bQ\u0010\u0013J\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\u0017J\u0019\u0010S\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0004\bU\u0010?J\u0017\u0010V\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0004\bV\u0010?J\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00112\u0006\u0010[\u001a\u00020<H\u0016¢\u0006\u0004\b\\\u0010?J\u0019\u0010^\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b`\u0010\u0013J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b`\u0010\u0017J\u001d\u0010a\u001a\u00020\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110IH\u0016¢\u0006\u0004\ba\u0010LJ\u0017\u0010b\u001a\u00020\u00112\u0006\u0010[\u001a\u00020<H\u0016¢\u0006\u0004\bb\u0010?J\u000f\u0010c\u001a\u00020<H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0011H\u0016¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\bg\u0010?J#\u0010k\u001a\u00020\u00112\u0012\u0010j\u001a\u000e\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u00110hH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020iH\u0016¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020\u00112\u0006\u0010=\u001a\u00020iH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00112\u0006\u0010=\u001a\u00020iH\u0016¢\u0006\u0004\bq\u0010pJ-\u0010s\u001a\u00020\u00112\u0006\u0010=\u001a\u00020i2\u0014\u0010r\u001a\u0010\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020\u0011\u0018\u00010hH\u0016¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u00020\u00112\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\by\u0010TJ\u0017\u0010{\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b{\u0010?J\u0017\u0010|\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b|\u0010?J\u0017\u0010}\u001a\u00020\u00112\u0006\u0010z\u001a\u00020<H\u0016¢\u0006\u0004\b}\u0010?J\u000f\u0010~\u001a\u00020\u0011H\u0016¢\u0006\u0004\b~\u0010fJ\u0019\u0010\u007f\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b\u007f\u0010TJ\u001b\u0010\u0080\u0001\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0005\b\u0080\u0001\u0010TJ\u001b\u0010\u0081\u0001\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0005\b\u0081\u0001\u0010TJ\u0019\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0005\b\u0082\u0001\u0010?J(\u0010\u0087\u0001\u001a\u00020\u00112\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0014¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J1\u0010\u008a\u0001\u001a\u00020\u00112\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J0\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020<2\u0007\u0010\u008d\u0001\u001a\u00020\n2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0014¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b~\u0010\u0097\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009d\u0001"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Lo5/a;", "Lp5/j;", "", "Lp5/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Le7/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "j", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", "h", "(Landroid/graphics/drawable/Drawable;Z)V", "setEndIconVisibility", "Lkotlin/Function0;", "listener", "setEndIconClickListener", "(Lt7/a;)V", "setEndIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "text", "setEndImageTalkback", "enabled", "setEndIconCustomEnabled", "(Ljava/lang/Boolean;)V", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "LX4/a;", "colorStrategy", "setEndIconTintByColorStrategy", "(LX4/a;)V", "checked", "setCheckedQuietly", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "setCompoundButtonTalkback", "setOnToggleListener", "setChecked", "isChecked", "()Z", "toggle", "()V", "setIndeterminate", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "block", "setOnStateChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "getState", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "setState", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V", "setStateQuietly", "newListener", "t", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setCompoundButtonDrawableColorFilter", "(Landroid/graphics/ColorFilter;)V", "setCompoundButtonCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "l", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "q", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", "p", "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lt5/k;", "k", "Lt5/k;", "checkBoxWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lu5/g;", "m", "Lu5/g;", "endImageViewWrapper", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ConstructHTI extends ConstructBase implements CompactableView, MiddleTextBlock, CompoundButton, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public HybridCheckBoxWrapper checkBoxWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper2 middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndAnimationImageWrapper endImageViewWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI$a */
    /* JADX INFO: compiled from: ConstructHTI.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6956a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6956a(Object obj) {
            super(1, obj, ConstructHTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24270b(int i10) {
            return ((ConstructHTI) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24270b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI$b */
    /* JADX INFO: compiled from: ConstructHTI.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6957b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C6957b(Object obj) {
            super(1, obj, ConstructHTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final View m24271b(int i10) {
            return ((ConstructHTI) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m24271b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI$c */
    /* JADX INFO: compiled from: ConstructHTI.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6958c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C6958c(Object obj) {
            super(1, obj, ConstructHTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        /* JADX INFO: renamed from: b */
        public final AnimationView m24272b(int i10) {
            return (AnimationView) ((ConstructHTI) this.receiver).findViewById(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m24272b(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI$d */
    /* JADX INFO: compiled from: ConstructHTI.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6959d extends Lambda implements InterfaceC10177a<Boolean> {
        public C6959d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructHTI.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructHTI(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: s */
    public static final void m24268s(ConstructHTI this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.toggle();
    }

    public ConstructHybridCheckBox.EnumC6925c getState() {
        ConstructHybridCheckBox.EnumC6925c enumC6925cM38146A;
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        return (hybridCheckBoxWrapper == null || (enumC6925cM38146A = hybridCheckBoxWrapper.m38146A()) == null) ? HybridCheckBoxWrapper.INSTANCE.m38153b() : enumC6925cM38146A;
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: h */
    public void mo23415h(Drawable icon, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23415h(icon, startAnimation);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            return hybridCheckBoxWrapper.isChecked();
        }
        return false;
    }

    @Override // p442p5.EndImage
    /* JADX INFO: renamed from: j */
    public void mo23416j(@DrawableRes int drawableId, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo23416j(drawableId, startAnimation);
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
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38106h(gainFocus, isEnabled());
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38354k(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: p */
    public void mo23418p(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C6959d c6959d = new C6959d();
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ConstructHTI = C8503j.f33473W;
        Intrinsics3.m34266f(ConstructHTI, "ConstructHTI");
        int iM36311a = ConstructExtensions.m36311a(this, context, set, ConstructHTI, defStyleAttr, defStyleRes, C8503j.f33480X, C8495b.f33141l);
        HybridCheckBoxWrapper.Companion companion = HybridCheckBoxWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        this.checkBoxWrapper = companion.m38152a(context2, set, iM36311a, defStyleRes, new C6956a(this), c6959d);
        MiddleTextBlockWrapper2.Companion companion2 = MiddleTextBlockWrapper2.INSTANCE;
        Context context3 = getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m24452a(context3, set, iM36311a, defStyleRes, new C6957b(this), c6959d);
        EndAnimationImageWrapper.Companion companion3 = EndAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        this.endImageViewWrapper = companion3.m38383a(context4, set, iM36311a, defStyleRes, new C6958c(this), c6959d);
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: q */
    public void mo23419q(View.OnClickListener onClickListener, View v10) {
        Intrinsics3.m34267g(v10, "v");
        if (onClickListener != null) {
            onClickListener.onClick(v10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.setChecked(checked);
        }
    }

    public void setCheckedQuietly(boolean checked) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.setCheckedQuietly(checked);
        }
    }

    public void setCompoundButtonCustomEnabled(Boolean enabled) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38111o(enabled);
        }
    }

    @Override // p442p5.CompoundButton
    public void setCompoundButtonDrawableColorFilter(ColorFilter colorFilter) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.setCompoundButtonDrawableColorFilter(colorFilter);
        }
    }

    public void setCompoundButtonTalkback(String text) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38113q(text);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper2 middleTextBlockWrapper2 = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper2 != null) {
            middleTextBlockWrapper2.m39344i(enabled);
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38365w(enabled);
        }
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38114r(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38374L(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38376N(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38377P(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38378Q(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38379R(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38380S(colorStrategy);
        }
    }

    @Override // p442p5.EndImage
    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.setEndIconVisibility(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38382U(text);
        }
    }

    public void setIndeterminate(boolean state) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38147B(state);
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

    public void setOnCheckedChangeListener(android.widget.CompoundButton.OnCheckedChangeListener listener) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38115s(listener);
        }
    }

    public void setOnStateChangedListener(Function1<? super ConstructHybridCheckBox.EnumC6925c, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38148C(block);
        }
    }

    @Override // p442p5.Toggleable
    public void setOnToggleListener(InterfaceC10177a<Unit> listener) {
        Intrinsics3.m34267g(listener, "listener");
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.setOnToggleListener(listener);
        }
    }

    public void setState(ConstructHybridCheckBox.EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38149D(state);
        }
    }

    public void setStateQuietly(ConstructHybridCheckBox.EnumC6925c state) {
        Intrinsics3.m34267g(state, "state");
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38150E(state);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m24269t(ConstructHybridCheckBox.EnumC6925c state, Function1<? super ConstructHybridCheckBox.EnumC6925c, Unit> newListener) {
        Intrinsics3.m34267g(state, "state");
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38151F(state, newListener);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.toggle();
        }
    }

    public /* synthetic */ ConstructHTI(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33144m : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    public void setCompoundButtonTalkback(int resId) {
        HybridCheckBoxWrapper hybridCheckBoxWrapper = this.checkBoxWrapper;
        if (hybridCheckBoxWrapper != null) {
            hybridCheckBoxWrapper.m38112p(resId);
        }
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38375M(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m38381T(resId);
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
    public ConstructHTI(Context context, AttributeSet attributeSet, int i10, @StyleRes int i11) {
        super(C8500g.f33259M, context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
        setOnClickListener(new View.OnClickListener() { // from class: o5.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConstructHTI.m24268s(this.f38791e, view);
            }
        });
    }
}
