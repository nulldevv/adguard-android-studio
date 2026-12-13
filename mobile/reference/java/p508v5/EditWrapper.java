package p508v5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import p225W4.ApplyConfigExtensions;
import p225W4.FontStyleExtensions;
import p225W4.ListenerExtensions;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8498e;
import p363i3.C8499f;
import p363i3.C8503j;
import p385k3.AndroidVersion;
import p442p5.Edit;
import p488t7.InterfaceC10177a;
import p538y3.DimensionExtensions;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v5.d, reason: use source file name */
/* JADX INFO: compiled from: EditWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b2\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0083\u0001B\u0091\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0003\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0003\u0010\u001c\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u001d\u001a\u00020\u000b\u0012\u0006\u0010\u001e\u001a\u00020\u000b\u0012\u0006\u0010\u001f\u001a\u00020\u000b\u0012\u0006\u0010 \u001a\u00020\u000b\u0012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0&¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020#2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020#2\u0006\u0010-\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020#H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020#2\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020#2\u0006\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020#2\u0006\u0010=\u001a\u00020\u000fH\u0016¢\u0006\u0004\b>\u00102J\u0017\u0010A\u001a\u00020#2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020#2\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bC\u0010BJ\u0019\u0010E\u001a\u00020#2\b\u0010@\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bE\u0010FJ+\u0010J\u001a\u00020D2\u001a\u0010I\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010H\u0012\u0004\u0012\u00020\u000f0GH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020#2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0011\u0010P\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bP\u0010QJ\u0011\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bS\u0010TJ%\u0010V\u001a\u0004\u0018\u00010\t2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020#0!H\u0016¢\u0006\u0004\bV\u0010WJ-\u0010X\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u000b2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020#0!H\u0016¢\u0006\u0004\bX\u0010YJ\u0011\u0010Z\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bZ\u0010[J\u0011\u0010\\\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\\\u0010]J\u0011\u0010^\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u00109J\u0019\u0010a\u001a\u00020#2\b\b\u0001\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\ba\u0010<J\r\u0010b\u001a\u00020#¢\u0006\u0004\bb\u00106J\r\u0010c\u001a\u00020#¢\u0006\u0004\bc\u00106R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010fR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010gR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010hR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010fR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010hR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010iR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010jR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010kR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010hR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010hR\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010hR\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010iR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010jR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010mR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010hR\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010hR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010hR\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010hR\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010hR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR(\u0010y\u001a\u0004\u0018\u00010\"2\b\u0010t\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0018\u0010{\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010zR\u0018\u0010~\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010mR\u0017\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010m¨\u0006\u0084\u0001"}, m34209d2 = {"Lv5/d;", "Lp5/c;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "hint", "", "autofillHints", "", "imeOptions", "contentDescriptionValue", "inputType", "", "isSingleLine", "Landroid/content/res/ColorStateList;", "editTextColor", "", "editTextSize", "editTextMarginStart", "editTextMarginEnd", "editTextVerticalGravity", "editTextAllCaps", "editTextHintColor", "Landroid/graphics/drawable/Drawable;", "editTextDrawableStart", "editTextCompoundDrawablePadding", "editTextHorizontalPadding", "maxLength", "minLength", "minHeightStrategy", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Le7/E;", "onEditTextConfigured", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/CharSequence;IZLandroid/content/res/ColorStateList;FIIIZLandroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;IIIIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V", "findViewById", IntegerTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "editText", "z", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V", "enabled", "p", "(Z)V", "o", "(Ljava/lang/Boolean;)V", "n", "()V", "text", "x", "(Ljava/lang/CharSequence;)V", "type", "s", "(I)V", "singleLine", "w", "Landroid/text/TextWatcher;", "listener", "k", "(Landroid/text/TextWatcher;)V", "m", "Landroid/widget/TextView$OnEditorActionListener;", "u", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Lkotlin/Function2;", "Landroid/view/KeyEvent;", "block", "t", "(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;", "Landroid/text/method/TransformationMethod;", "method", "y", "(Landroid/text/method/TransformationMethod;)V", "b", "()Ljava/lang/Boolean;", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "payloadIfTooLong", "h", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "g", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/String;", "f", "()Ljava/lang/CharSequence;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Landroid/text/method/TransformationMethod;", "r", "q", "l", "j", "Landroid/content/res/TypedArray;", "Landroid/content/Context;", "Ljava/lang/CharSequence;", "Ljava/lang/String;", "I", "Z", "Landroid/content/res/ColorStateList;", "F", "v", "Landroid/graphics/drawable/Drawable;", "A", "B", "C", "Lkotlin/jvm/functions/Function1;", "D", "Lt7/a;", "<set-?>", "E", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "c", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editTextView", "Ljava/lang/Boolean;", "editTextViewCustomEnabled", "G", "Landroid/text/TextWatcher;", "contentHeightTextWatcher", "H", "normalBackground", "mistakeBackground", "J", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EditWrapper implements Edit {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final int minLength;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final int minHeightStrategy;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Function1<ConstructEditText, Unit> onEditTextConfigured;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> getParentEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public ConstructEditText editTextView;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Boolean editTextViewCustomEnabled;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public TextWatcher contentHeightTextWatcher;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Drawable normalBackground;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Drawable mistakeBackground;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TypedArray attrs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CharSequence hint;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final String autofillHints;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int imeOptions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final CharSequence contentDescriptionValue;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int inputType;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final boolean isSingleLine;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final ColorStateList editTextColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final float editTextSize;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int editTextMarginStart;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final int editTextMarginEnd;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int editTextVerticalGravity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final boolean editTextAllCaps;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final ColorStateList editTextHintColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Drawable editTextDrawableStart;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int editTextCompoundDrawablePadding;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final int editTextHorizontalPadding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final int maxLength;

    /* JADX INFO: renamed from: v5.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jm\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lv5/d$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Le7/E;", "onEditTextConfigured", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lv5/d;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)Lv5/d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: v5.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EditWrapper.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Lv5/d;", "a", "(Landroid/content/res/TypedArray;)Lv5/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11721a extends Lambda implements Function1<TypedArray, EditWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f41294e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<ConstructEditText, Unit> f41295i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Integer, ConstructEditText> f41296j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Boolean> f41297k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11721a(Context context, Function1<? super ConstructEditText, Unit> function1, Function1<? super Integer, ConstructEditText> function2, InterfaceC10177a<Boolean> interfaceC10177a) {
                super(1);
                this.f41294e = context;
                this.f41295i = function1;
                this.f41296j = function2;
                this.f41297k = interfaceC10177a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EditWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
                Context context = this.f41294e;
                String string = useStyledAttributes.getString(C8503j.f33355F0);
                String string2 = useStyledAttributes.getString(C8503j.f33390K0);
                int i10 = useStyledAttributes.getInt(C8503j.f33376I0, 0);
                String string3 = useStyledAttributes.getString(C8503j.f33383J0);
                int i11 = useStyledAttributes.getInt(C8503j.f33369H0, 1);
                boolean z9 = useStyledAttributes.getBoolean(C8503j.f33362G0, true);
                ColorStateList colorStateList = useStyledAttributes.getColorStateList(C8503j.f33453T0);
                float fM24010c = TypedArrayExtensions.m24010c(useStyledAttributes, C8503j.f33488Y0, this.f41294e, C8495b.f33124f0, 0, 8, null);
                int resourceId = useStyledAttributes.getResourceId(C8503j.f33467V0, 0);
                int resourceId2 = useStyledAttributes.getResourceId(C8503j.f33460U0, 0);
                int i12 = useStyledAttributes.getInt(C8503j.f33495Z0, 1);
                boolean z10 = useStyledAttributes.getBoolean(C8503j.f33446S0, false);
                ColorStateList colorStateList2 = useStyledAttributes.getColorStateList(C8503j.f33425P0);
                Drawable drawable = useStyledAttributes.getDrawable(C8503j.f33418O0);
                int resourceId3 = useStyledAttributes.getResourceId(C8503j.f33411N0, 0);
                int resourceId4 = useStyledAttributes.getResourceId(C8503j.f33432Q0, 0);
                Integer numValueOf = Integer.valueOf(useStyledAttributes.getInt(C8503j.f33474W0, 0));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                return new EditWrapper(useStyledAttributes, context, string, string2, i10, string3, i11, z9, colorStateList, fM24010c, resourceId, resourceId2, i12, z10, colorStateList2, drawable, resourceId3, resourceId4, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE, useStyledAttributes.getInt(C8503j.f33481X0, 0), useStyledAttributes.getInt(C8503j.f33439R0, 0), this.f41295i, this.f41296j, this.f41297k);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EditWrapper m39400a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super ConstructEditText, Unit> onEditTextConfigured, Function1<? super Integer, ConstructEditText> findViewById, InterfaceC10177a<Boolean> getParentEnabled) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(onEditTextConfigured, "onEditTextConfigured");
            Intrinsics3.m34267g(findViewById, "findViewById");
            Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
            int[] Edit = C8503j.f33348E0;
            Intrinsics3.m34266f(Edit, "Edit");
            return (EditWrapper) ResourceExtensions.m40385d(context, set, Edit, defStyleAttr, defStyleRes, new C11721a(context, onEditTextConfigured, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: v5.d$b */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ConstructEditText, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m39402a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
            ConstructEditText editTextView = EditWrapper.this.getEditTextView();
            if (editTextView != null) {
                editTextView.setFocusableInTouchMode(false);
            }
            ConstructEditText editTextView2 = EditWrapper.this.getEditTextView();
            if (editTextView2 != null) {
                editTextView2.clearFocus();
            }
            ConstructEditText editTextView3 = EditWrapper.this.getEditTextView();
            if (editTextView3 == null) {
                return;
            }
            editTextView3.setFocusableInTouchMode(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m39402a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v5.d$c */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ConstructEditText, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f41299e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructEditText f41300i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Boolean, Unit> function1, ConstructEditText constructEditText) {
            super(1);
            this.f41299e = function1;
            this.f41300i = constructEditText;
        }

        /* JADX INFO: renamed from: a */
        public final void m39403a(ConstructEditText it) {
            Intrinsics3.m34267g(it, "it");
            Function1<Boolean, Unit> function1 = this.f41299e;
            Editable text = this.f41300i.getText();
            function1.invoke(Boolean.valueOf(text == null || text.length() == 0));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m39403a(constructEditText);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v5.d$e */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isEmpty", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructEditText f41302e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CharSequence f41303i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstructEditText constructEditText, CharSequence charSequence) {
            super(1);
            this.f41302e = constructEditText;
            this.f41303i = charSequence;
        }

        /* JADX INFO: renamed from: a */
        public final void m39404a(boolean z9) {
            this.f41302e.setHint(z9 ? this.f41303i : null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m39404a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditWrapper(TypedArray attrs, Context context, CharSequence charSequence, String str, int i10, CharSequence charSequence2, int i11, boolean z9, ColorStateList colorStateList, @Px float f10, @DimenRes int i12, @DimenRes int i13, int i14, boolean z10, ColorStateList colorStateList2, Drawable drawable, @DimenRes int i15, @DimenRes int i16, int i17, int i18, int i19, Function1<? super ConstructEditText, Unit> onEditTextConfigured, Function1<? super Integer, ConstructEditText> findTextViewById, InterfaceC10177a<Boolean> getParentEnabled) {
        Intrinsics3.m34267g(attrs, "attrs");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(onEditTextConfigured, "onEditTextConfigured");
        Intrinsics3.m34267g(findTextViewById, "findTextViewById");
        Intrinsics3.m34267g(getParentEnabled, "getParentEnabled");
        this.attrs = attrs;
        this.context = context;
        this.hint = charSequence;
        this.autofillHints = str;
        this.imeOptions = i10;
        this.contentDescriptionValue = charSequence2;
        this.inputType = i11;
        this.isSingleLine = z9;
        this.editTextColor = colorStateList;
        this.editTextSize = f10;
        this.editTextMarginStart = i12;
        this.editTextMarginEnd = i13;
        this.editTextVerticalGravity = i14;
        this.editTextAllCaps = z10;
        this.editTextHintColor = colorStateList2;
        this.editTextDrawableStart = drawable;
        this.editTextCompoundDrawablePadding = i15;
        this.editTextHorizontalPadding = i16;
        this.maxLength = i17;
        this.minLength = i18;
        this.minHeightStrategy = i19;
        this.onEditTextConfigured = onEditTextConfigured;
        this.getParentEnabled = getParentEnabled;
        Drawable drawableM24011d = TypedArrayExtensions.m24011d(attrs, C8503j.f33404M0);
        this.normalBackground = drawableM24011d == null ? ContextCompat.getDrawable(context, C8498e.f33184c) : drawableM24011d;
        Drawable drawableM24011d2 = TypedArrayExtensions.m24011d(attrs, C8503j.f33397L0);
        this.mistakeBackground = drawableM24011d2 == null ? ContextCompat.getDrawable(context, C8498e.f33185d) : drawableM24011d2;
        m39384i(findTextViewById);
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m39376v(Function2 block, TextView textView, int i10, KeyEvent keyEvent) {
        Intrinsics3.m34267g(block, "$block");
        return ((Boolean) block.mo40893invoke(Integer.valueOf(i10), keyEvent)).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public Boolean m39377b() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return Boolean.valueOf(EditTextExtensions.m23990a(constructEditText));
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ConstructEditText getEditTextView() {
        return this.editTextView;
    }

    /* JADX INFO: renamed from: d */
    public TransformationMethod m39379d() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return constructEditText.getTransformationMethod();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m39380e() {
        CharSequence charSequenceM23991b;
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null || (charSequenceM23991b = EditTextExtensions.m23991b(constructEditText)) == null) {
            return null;
        }
        return charSequenceM23991b.toString();
    }

    /* JADX INFO: renamed from: f */
    public CharSequence m39381f() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return EditTextExtensions.m23991b(constructEditText);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public String m39382g(int maxLength, Function1<? super Integer, Unit> payloadIfTooLong) {
        CharSequence charSequenceM23991b;
        String string;
        Intrinsics3.m34267g(payloadIfTooLong, "payloadIfTooLong");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null || (charSequenceM23991b = EditTextExtensions.m23991b(constructEditText)) == null || (string = charSequenceM23991b.toString()) == null) {
            return null;
        }
        if (string.length() < maxLength) {
            return string;
        }
        payloadIfTooLong.invoke(Integer.valueOf(maxLength));
        return null;
    }

    @Override // p442p5.Edit
    public Editable getText() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return constructEditText.getText();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public String m39383h(Function1<? super Integer, Unit> payloadIfTooLong) {
        Intrinsics3.m34267g(payloadIfTooLong, "payloadIfTooLong");
        return m39382g(this.maxLength, payloadIfTooLong);
    }

    /* JADX INFO: renamed from: i */
    public final void m39384i(Function1<? super Integer, ConstructEditText> findViewById) {
        ConstructEditText constructEditTextInvoke = findViewById.invoke(Integer.valueOf(C8499f.f33229i));
        if (constructEditTextInvoke != null) {
            constructEditTextInvoke.setBackground(this.normalBackground);
            constructEditTextInvoke.setHint(this.hint);
            constructEditTextInvoke.setSingleLine(this.isSingleLine);
            constructEditTextInvoke.setContentDescription(this.contentDescriptionValue);
            constructEditTextInvoke.setImeOptions(this.imeOptions);
            Context context = constructEditTextInvoke.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            constructEditTextInvoke.setCompoundDrawablePadding(DimensionExtensions.m40374c(context, this.editTextCompoundDrawablePadding, 0));
            Typeface typeface = constructEditTextInvoke.getTypeface();
            constructEditTextInvoke.setInputType(this.inputType);
            constructEditTextInvoke.setTypeface(typeface);
            constructEditTextInvoke.setHintTextColor(this.editTextHintColor);
            int i10 = this.editTextVerticalGravity;
            int i11 = 8388659;
            if (i10 != 0) {
                if (i10 == 1) {
                    i11 = 8388627;
                } else if (i10 == 2) {
                    i11 = 8388691;
                }
            }
            constructEditTextInvoke.setGravity(i11);
            if (this.minHeightStrategy == 1) {
                m39399z(constructEditTextInvoke);
            }
            constructEditTextInvoke.setAutofillHints(this.autofillHints);
            if (AndroidVersion.f36465a.m33744a() == 26) {
                ListenerExtensions.m13000b(constructEditTextInvoke, new b());
            }
            constructEditTextInvoke.setCompoundDrawablesWithIntrinsicBounds(this.editTextDrawableStart, (Drawable) null, (Drawable) null, (Drawable) null);
            FontStyleExtensions.m12997b(constructEditTextInvoke, 0, this.editTextColor, this.editTextSize, this.editTextAllCaps, 1, null);
            int i12 = this.editTextMarginStart;
            int i13 = this.editTextMarginEnd;
            int i14 = this.editTextHorizontalPadding;
            ApplyConfigExtensions.m12976e(constructEditTextInvoke, i12, 0, i13, 0, i14, 0, i14, 0, 170, null);
            this.onEditTextConfigured.invoke(constructEditTextInvoke);
        } else {
            constructEditTextInvoke = null;
        }
        this.editTextView = constructEditTextInvoke;
    }

    /* JADX INFO: renamed from: j */
    public final void m39385j() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setBackground(this.normalBackground);
    }

    @Override // p442p5.Edit
    /* JADX INFO: renamed from: k */
    public void mo23417k(TextWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.addTextChangedListener(listener);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m39386l() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setBackground(this.mistakeBackground);
    }

    /* JADX INFO: renamed from: m */
    public void m39387m(TextWatcher listener) {
        Intrinsics3.m34267g(listener, "listener");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.removeTextChangedListener(listener);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m39388n() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.selectAll();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m39389o(Boolean enabled) {
        this.editTextViewCustomEnabled = enabled;
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        if (enabled == null) {
            enabled = this.getParentEnabled.invoke();
        }
        constructEditText.setEnabled(enabled.booleanValue());
    }

    /* JADX INFO: renamed from: p */
    public void m39390p(boolean enabled) {
        ConstructEditText constructEditText;
        if (this.editTextViewCustomEnabled != null || (constructEditText = this.editTextView) == null) {
            return;
        }
        constructEditText.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: q */
    public void m39391q(@StringRes int hint) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setHint(hint);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m39392r(CharSequence hint) {
        Intrinsics3.m34267g(hint, "hint");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setHint(hint);
    }

    /* JADX INFO: renamed from: s */
    public void m39393s(int type) {
        ConstructEditText constructEditText = this.editTextView;
        Typeface typeface = constructEditText != null ? constructEditText.getTypeface() : null;
        ConstructEditText constructEditText2 = this.editTextView;
        if (constructEditText2 != null) {
            constructEditText2.setInputType(type);
        }
        ConstructEditText constructEditText3 = this.editTextView;
        if (constructEditText3 == null) {
            return;
        }
        constructEditText3.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: t */
    public TextView.OnEditorActionListener m39394t(final Function2<? super Integer, ? super KeyEvent, Boolean> block) {
        Intrinsics3.m34267g(block, "block");
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: v5.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return EditWrapper.m39376v(block, textView, i10, keyEvent);
            }
        };
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setOnEditorActionListener(onEditorActionListener);
        }
        return onEditorActionListener;
    }

    /* JADX INFO: renamed from: u */
    public void m39395u(TextView.OnEditorActionListener listener) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setOnEditorActionListener(listener);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m39396w(boolean singleLine) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setSingleLine(singleLine);
    }

    /* JADX INFO: renamed from: x */
    public void m39397x(CharSequence text) {
        Intrinsics3.m34267g(text, "text");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setText(text);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m39398y(TransformationMethod method) {
        Intrinsics3.m34267g(method, "method");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setTransformationMethod(method);
    }

    /* JADX INFO: renamed from: z */
    public final void m39399z(ConstructEditText editText) {
        e eVar = new e(editText, editText.getHint());
        ListenerExtensions.m13000b(editText, new c(eVar, editText));
        d dVar = new d(eVar);
        this.contentHeightTextWatcher = dVar;
        editText.addTextChangedListener(dVar);
    }

    /* JADX INFO: renamed from: v5.d$d */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"v5/d$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f41301e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Boolean, Unit> function1) {
            this.f41301e = function1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            this.f41301e.invoke(Boolean.valueOf(s10 == null || s10.length() == 0));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
        }
    }
}
