package com.adguard.mobile.multikit.common.p274ui.view.construct;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.customview.view.AbsSavedState;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.support.Ellipsize;
import com.adguard.mobile.multikit.common.p274ui.view.construct.wrapper.text.MiddleTextBlockWrapper;
import p016B6.InterfaceC0107a;
import p184U3.ColorStrategy;
import p334i4.CompactableView;
import p334i4.ConstructExtensions;
import p344j4.EndImage;
import p344j4.MiddleTextBlock;
import p344j4.Toggleable;
import p362l2.C6502b;
import p362l2.C6506f;
import p362l2.C6509i;
import p376m6.Unit;
import p394o4.CheckBoxWrapper;
import p404p4.EndAnimationImageWrapper;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ConstructCTI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0099\u0001B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0017J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\u0017J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b(\u0010\u0013J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b(\u0010\u0015J\u0019\u0010(\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b(\u0010\u0017J\u0019\u0010)\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\u0017J\u0019\u0010*\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010\u0017J\u0019\u0010+\u001a\u00020\u00112\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\u001eJ\u0017\u0010-\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010&J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b0\u0010\u0013J\u0019\u00100\u001a\u00020\u00112\b\b\u0001\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\u0017J\u0019\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b0\u0010\u0015J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0017J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0017J\u0019\u00105\u001a\u00020\u00112\b\b\u0001\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\u0017J\u0017\u00106\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b6\u0010\u001eJ\u0017\u00107\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010\u0017J\u0017\u00108\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b8\u0010\u0017J\u0017\u00109\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b9\u0010&J\u0017\u0010;\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0017J\u0017\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b@\u0010?J!\u0010B\u001a\u00020\u00112\b\b\u0001\u0010\u001f\u001a\u00020\n2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020<H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\u0017J\u001d\u0010K\u001a\u00020\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010\u0017J\u0019\u0010M\u001a\u00020\u00112\b\u0010N\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010OJ\u0019\u0010Q\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bQ\u0010\u0013J\u0017\u0010Q\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\u0017J\u0019\u0010S\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0004\bU\u0010?J\u0017\u0010V\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0004\bV\u0010?J\u0017\u0010Y\u001a\u00020\u00112\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u00112\u0006\u0010[\u001a\u00020<H\u0016¢\u0006\u0004\b\\\u0010?J\u0019\u0010^\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b`\u0010\u0013J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b`\u0010\u0017J\u001d\u0010a\u001a\u00020\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110IH\u0016¢\u0006\u0004\ba\u0010LJ\u0017\u0010b\u001a\u00020\u00112\u0006\u0010[\u001a\u00020<H\u0016¢\u0006\u0004\bb\u0010?J\u000f\u0010c\u001a\u00020<H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0011H\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010i\u001a\u00020\u00112\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bk\u0010TJ\u0017\u0010m\u001a\u00020\u00112\u0006\u0010l\u001a\u00020<H\u0016¢\u0006\u0004\bm\u0010?J\u0017\u0010n\u001a\u00020\u00112\u0006\u0010l\u001a\u00020<H\u0016¢\u0006\u0004\bn\u0010?J\u0017\u0010o\u001a\u00020\u00112\u0006\u0010l\u001a\u00020<H\u0016¢\u0006\u0004\bo\u0010?J\u000f\u0010p\u001a\u00020\u0011H\u0016¢\u0006\u0004\bp\u0010fJ\u0019\u0010q\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bq\u0010TJ\u0019\u0010r\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\br\u0010TJ\u0019\u0010s\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bs\u0010TJ\u0017\u0010t\u001a\u00020\u00112\u0006\u0010R\u001a\u00020<H\u0016¢\u0006\u0004\bt\u0010?J!\u0010y\u001a\u00020\u00112\b\u0010v\u001a\u0004\u0018\u00010u2\u0006\u0010x\u001a\u00020wH\u0014¢\u0006\u0004\by\u0010zJ-\u0010|\u001a\u00020\u00112\b\u0010{\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH\u0014¢\u0006\u0004\b|\u0010}J.\u0010\u0082\u0001\u001a\u00020\u00112\u0006\u0010~\u001a\u00020<2\u0006\u0010\u007f\u001a\u00020\n2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0013\u0010\u0085\u0001\u001a\u00030\u0084\u0001H\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u0087\u0001\u001a\u00020\u00112\t\u0010=\u001a\u0005\u0018\u00010\u0084\u0001H\u0014¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u009a\u0001"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;", "Li4/a;", "Lj4/c;", "", "Lj4/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "title", "Lm6/E;", "setMiddleTitle", "(Ljava/lang/String;)V", "", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", TypedValues.Custom.S_COLOR, "setMiddleTitleColor", "setMiddleTitleColorByAttr", "Landroid/text/method/MovementMethod;", "method", "setMiddleTitleMovementMethod", "(Landroid/text/method/MovementMethod;)V", "drawableId", "setMiddleTitleCompoundEndIcon", "maxLines", "setMiddleTitleMaxLines", "Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;", "ellipsize", "setMiddleTitleEllipsize", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize;)V", "summary", "setMiddleSummary", "setMiddleSummaryColor", "setMiddleSummaryColorByAttr", "setMiddleSummaryLinkColorByAttr", "setMiddleSummaryMovementMethod", "setMiddleSummaryMaxLines", "setMiddleSummaryEllipsize", "noteText", "setMiddleNote", "setMiddleNoteColor", "setMiddleNoteColorByAttr", "setMiddleNoteLinkColor", "colorAttr", "setMiddleNoteLinkColorByAttr", "setMiddleNoteMovementMethod", "setMiddleNoteCompoundStartIcon", "setMiddleNoteMaxLines", "setMiddleNoteEllipsize", "visibility", "setMiddleSummaryVisibility", "", "state", "setMiddleTitleSingleLine", "(Z)V", "setMiddleSummarySingleLine", "startAnimation", "e", "(IZ)V", "Landroid/graphics/drawable/Drawable;", "icon", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/drawable/Drawable;Z)V", "setEndIconVisibility", "Lkotlin/Function0;", "listener", "setEndIconClickListener", "(LB6/a;)V", "setEndIconBackground", "iconBackground", "(Landroid/graphics/drawable/Drawable;)V", "text", "setEndImageTalkback", "enabled", "setEndIconCustomEnabled", "(Ljava/lang/Boolean;)V", "setEndIconFocusable", "setEndIconFocusableInTouchMode", "LU3/a;", "colorStrategy", "setEndIconTintByColorStrategy", "(LU3/a;)V", "checked", "setCheckedQuietly", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "setOnCheckedChangeListener", "(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V", "setCompoundButtonTalkback", "setOnToggleListener", "setChecked", "isChecked", "()Z", "toggle", "()V", "Landroid/graphics/ColorFilter;", "colorFilter", "setCompoundButtonDrawableColorFilter", "(Landroid/graphics/ColorFilter;)V", "setCompoundButtonCustomEnabled", "allCaps", "setMiddleTitleAllCaps", "setMiddleSummaryAllCaps", "setMiddleNoteAllCaps", "f", "setMiddleTitleCustomEnabled", "setMiddleSummaryCustomEnabled", "setMiddleNoteCustomEnabled", "setEnabled", "Landroid/view/View$OnClickListener;", "onClickListener", "Landroid/view/View;", "v", "j", "(Landroid/view/View$OnClickListener;Landroid/view/View;)V", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Lo4/a;", "k", "Lo4/a;", "getCheckBoxWrapper", "()Lo4/a;", "setCheckBoxWrapper", "(Lo4/a;)V", "checkBoxWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/wrapper/text/b;", "middleTextBlockWrapper", "Lp4/g;", "m", "Lp4/g;", "endImageViewWrapper", "SavedState", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class ConstructCTI extends ConstructBase implements CompactableView, MiddleTextBlock, Checkable, Toggleable, EndImage {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CheckBoxWrapper checkBoxWrapper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public MiddleTextBlockWrapper middleTextBlockWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public EndAnimationImageWrapper endImageViewWrapper;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$a */
    /* JADX INFO: compiled from: ConstructCTI.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4333a extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4333a(Object obj) {
            super(1, obj, ConstructCTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12189t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12189t(int i9) {
            return ((ConstructCTI) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$b */
    /* JADX INFO: compiled from: ConstructCTI.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4334b extends FunctionReferenceImpl implements Function1<Integer, View> {
        public C4334b(Object obj) {
            super(1, obj, ConstructCTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ View invoke(Integer num) {
            return m12190t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final View m12190t(int i9) {
            return ((ConstructCTI) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$c */
    /* JADX INFO: compiled from: ConstructCTI.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4335c extends FunctionReferenceImpl implements Function1<Integer, AnimationView> {
        public C4335c(Object obj) {
            super(1, obj, ConstructCTI.class, "findViewById", "findViewById(I)Landroid/view/View;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ AnimationView invoke(Integer num) {
            return m12191t(num.intValue());
        }

        /* JADX INFO: renamed from: t */
        public final AnimationView m12191t(int i9) {
            return (AnimationView) ((ConstructCTI) this.receiver).findViewById(i9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$d */
    /* JADX INFO: compiled from: ConstructCTI.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4336d extends Lambda implements InterfaceC0107a<Boolean> {
        public C4336d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(ConstructCTI.this.isEnabled());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructCTI(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: l */
    public static final void m12185l(ConstructCTI this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.toggle();
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: d */
    public void mo12177d(Drawable icon, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo12177d(icon, startAnimation);
        }
    }

    @Override // p344j4.EndImage
    /* JADX INFO: renamed from: e */
    public void mo12178e(@DrawableRes int drawableId, boolean startAnimation) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.mo12178e(drawableId, startAnimation);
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

    public final CheckBoxWrapper getCheckBoxWrapper() {
        return this.checkBoxWrapper;
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase
    /* JADX INFO: renamed from: i */
    public void mo12167i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) {
        C4336d c4336d = new C4336d();
        Context context = getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        int[] ConstructCTI = C6509i.f17499x;
        Intrinsics.m19858e(ConstructCTI, "ConstructCTI");
        int iM15618a = ConstructExtensions.m15618a(this, context, set, ConstructCTI, defStyleAttr, defStyleRes, C6509i.f17507y, C6502b.f16951d);
        CheckBoxWrapper.Companion companion = CheckBoxWrapper.INSTANCE;
        Context context2 = getContext();
        Intrinsics.m19858e(context2, "getContext(...)");
        this.checkBoxWrapper = companion.m22550a(context2, set, iM15618a, defStyleRes, new C4333a(this), c4336d);
        MiddleTextBlockWrapper.Companion companion2 = MiddleTextBlockWrapper.INSTANCE;
        Context context3 = getContext();
        Intrinsics.m19858e(context3, "getContext(...)");
        this.middleTextBlockWrapper = companion2.m12377a(context3, set, iM15618a, defStyleRes, new C4334b(this), c4336d);
        EndAnimationImageWrapper.Companion companion3 = EndAnimationImageWrapper.INSTANCE;
        Context context4 = getContext();
        Intrinsics.m19858e(context4, "getContext(...)");
        this.endImageViewWrapper = companion3.m23134a(context4, set, iM15618a, defStyleRes, new C4335c(this), c4336d);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            return checkBoxWrapper.isChecked();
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
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22563h(gainFocus, isEnabled());
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23100f(gainFocus, isEnabled());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        SavedState savedState = state instanceof SavedState ? (SavedState) state : null;
        if (savedState == null) {
            if (state != null) {
                super.onRestoreInstanceState(state);
            }
        } else {
            Parcelable superState = savedState.getSuperState();
            if (superState != null) {
                super.onRestoreInstanceState(superState);
            }
            setCheckedQuietly(savedState.getIsChecked());
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = AbsSavedState.EMPTY_STATE;
        }
        Intrinsics.m19856c(parcelableOnSaveInstanceState);
        return new SavedState(parcelableOnSaveInstanceState, isChecked());
    }

    public final void setCheckBoxWrapper(CheckBoxWrapper checkBoxWrapper) {
        this.checkBoxWrapper = checkBoxWrapper;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.setChecked(checked);
        }
    }

    public void setCheckedQuietly(boolean checked) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22568n(checked);
        }
    }

    public void setCompoundButtonCustomEnabled(Boolean enabled) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22569p(enabled);
        }
    }

    public void setCompoundButtonDrawableColorFilter(ColorFilter colorFilter) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22570q(colorFilter);
        }
    }

    public void setCompoundButtonTalkback(String text) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22572s(text);
        }
    }

    @Override // com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructBase, android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        MiddleTextBlockWrapper middleTextBlockWrapper = this.middleTextBlockWrapper;
        if (middleTextBlockWrapper != null) {
            middleTextBlockWrapper.m23431i(enabled);
        }
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23111q(enabled);
        }
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22573t(enabled);
        }
    }

    public void setEndIconBackground(int drawableId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23124F(drawableId);
        }
    }

    public void setEndIconClickListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23126H(listener);
        }
    }

    public void setEndIconCustomEnabled(Boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23127J(enabled);
        }
    }

    public void setEndIconFocusable(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23128K(enabled);
        }
    }

    public void setEndIconFocusableInTouchMode(boolean enabled) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23129L(enabled);
        }
    }

    public void setEndIconTintByColorStrategy(ColorStrategy colorStrategy) {
        Intrinsics.m19859f(colorStrategy, "colorStrategy");
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23130M(colorStrategy);
        }
    }

    public void setEndIconVisibility(int visibility) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23131N(visibility);
        }
    }

    public void setEndImageTalkback(String text) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23133P(text);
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

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener listener) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22574u(listener);
        }
    }

    @Override // p344j4.Toggleable
    public void setOnToggleListener(InterfaceC0107a<Unit> listener) {
        Intrinsics.m19859f(listener, "listener");
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.setOnToggleListener(listener);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.toggle();
        }
    }

    /* JADX INFO: compiled from: ConstructCTI.kt */
    @Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI$SavedState;", "Landroidx/customview/view/AbsSavedState;", "Landroid/os/Parcelable;", "superState", "", "isChecked", "<init>", "(Landroid/os/Parcelable;Z)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "dest", "", "flags", "Lm6/E;", "writeToParcel", "(Landroid/os/Parcel;I)V", "e", "Z", "a", "()Z", IntegerTokenConverter.CONVERTER_KEY, "b", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class SavedState extends AbsSavedState {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean isChecked;
        public static final Parcelable.Creator<SavedState> CREATOR = new C4331a();

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI$SavedState$a */
        /* JADX INFO: compiled from: ConstructCTI.kt */
        @Metadata(m19801d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI$SavedState$a", "Landroid/os/Parcelable$Creator;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI$SavedState;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI$SavedState;", "", "size", "", "b", "(I)[Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI$SavedState;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C4331a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel source) {
                Intrinsics.m19859f(source, "source");
                return new SavedState(source);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, boolean z9) {
            super(superState);
            Intrinsics.m19859f(superState, "superState");
            this.isChecked = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            Intrinsics.m19859f(dest, "dest");
            super.writeToParcel(dest, flags);
            dest.writeInt(this.isChecked ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics.m19859f(source, "source");
            this.isChecked = source.readInt() == 1;
        }
    }

    public /* synthetic */ ConstructCTI(Context context, AttributeSet attributeSet, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? C6502b.f16953e : i9, (i11 & 8) != 0 ? 0 : i10);
    }

    public void setCompoundButtonTalkback(int resId) {
        CheckBoxWrapper checkBoxWrapper = this.checkBoxWrapper;
        if (checkBoxWrapper != null) {
            checkBoxWrapper.m22571r(resId);
        }
    }

    public void setEndIconBackground(Drawable iconBackground) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23125G(iconBackground);
        }
    }

    public void setEndImageTalkback(int resId) {
        EndAnimationImageWrapper endAnimationImageWrapper = this.endImageViewWrapper;
        if (endAnimationImageWrapper != null) {
            endAnimationImageWrapper.m23132O(resId);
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
    public ConstructCTI(Context context, AttributeSet attributeSet, @AttrRes int i9, @StyleRes int i10) {
        super(C6506f.f17091s, context, attributeSet, i9, i10);
        Intrinsics.m19859f(context, "context");
        setOnClickListener(new View.OnClickListener() { // from class: i4.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConstructCTI.m12185l(this.f13912e, view);
            }
        });
    }
}
