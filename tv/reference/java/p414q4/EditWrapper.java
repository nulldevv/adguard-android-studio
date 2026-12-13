package p414q4;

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
import com.adguard.mobile.multikit.common.p274ui.extension.EditTextExtensions;
import com.adguard.mobile.multikit.common.p274ui.extension.TypedArrayExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.ConstructEditText;
import p012B2.DimensionExtensions;
import p012B2.ResourceExtensions;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p175T3.FontStyleExtensions;
import p175T3.ListenerExtensions;
import p344j4.Edit;
import p362l2.C6502b;
import p362l2.C6504d;
import p362l2.C6505e;
import p362l2.C6509i;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: q4.d, reason: use source file name */
/* JADX INFO: compiled from: EditWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\u0018\u0000 ~2\u00020\u00012\u00020\u0002:\u0001\u007fB\u0091\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0003\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u000b\u0012\u0006\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0003\u0010\u001c\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u001d\u001a\u00020\u000b\u0012\u0006\u0010\u001e\u001a\u00020\u000b\u0012\u0006\u0010\u001f\u001a\u00020\u000b\u0012\u0006\u0010 \u001a\u00020\u000b\u0012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0&¢\u0006\u0004\b(\u0010)J%\u0010+\u001a\u00020#2\u0014\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020#2\u0006\u0010-\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020#2\u0006\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020#2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020#2\u0006\u00105\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020#2\u0006\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020#2\u0006\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u00102J\u0017\u0010?\u001a\u00020#2\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020#2\b\u0010>\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010CJ+\u0010G\u001a\u00020A2\u001a\u0010F\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010E\u0012\u0004\u0012\u00020\u000f0DH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020#2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bN\u0010OJ\u0011\u0010P\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bP\u0010QJ\u0011\u0010R\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bR\u0010SJ\u0011\u0010T\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u00107J\u0019\u0010W\u001a\u00020#2\b\b\u0001\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\bW\u0010:J\r\u0010X\u001a\u00020#¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020#¢\u0006\u0004\bZ\u0010YR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010[R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010\\R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010]R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010^R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010_R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010]R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010_R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010`R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010aR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010_R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010_R\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010_R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010`R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010_R\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010_R\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010_R\u0014\u0010\u001f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010_R\u0014\u0010 \u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010_R \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR(\u0010u\u001a\u0004\u0018\u00010\"2\b\u0010p\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010fR\u0016\u0010}\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010f¨\u0006\u0080\u0001"}, m19802d2 = {"Lq4/d;", "Lj4/a;", "", "Landroid/content/res/TypedArray;", "attrs", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "hint", "", "autofillHints", "", "imeOptions", "contentDescriptionValue", "inputType", "", "isSingleLine", "Landroid/content/res/ColorStateList;", "editTextColor", "", "editTextSize", "editTextMarginStart", "editTextMarginEnd", "editTextVerticalGravity", "editTextAllCaps", "editTextHintColor", "Landroid/graphics/drawable/Drawable;", "editTextDrawableStart", "editTextCompoundDrawablePadding", "editTextHorizontalPadding", "maxLength", "minLength", "minHeightStrategy", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Lm6/E;", "onEditTextConfigured", "findTextViewById", "Lkotlin/Function0;", "getParentEnabled", "<init>", "(Landroid/content/res/TypedArray;Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/CharSequence;IZLandroid/content/res/ColorStateList;FIIIZLandroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;IIIIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V", "findViewById", "g", "(Lkotlin/jvm/functions/Function1;)V", "editText", "u", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V", "enabled", "k", "(Z)V", "j", "(Ljava/lang/Boolean;)V", "text", "s", "(Ljava/lang/CharSequence;)V", "type", "n", "(I)V", "singleLine", "r", "Landroid/text/TextWatcher;", "listener", "b", "(Landroid/text/TextWatcher;)V", "Landroid/widget/TextView$OnEditorActionListener;", "p", "(Landroid/widget/TextView$OnEditorActionListener;)V", "Lkotlin/Function2;", "Landroid/view/KeyEvent;", "block", "o", "(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener;", "Landroid/text/method/TransformationMethod;", "method", "t", "(Landroid/text/method/TransformationMethod;)V", "Landroid/text/Editable;", "getText", "()Landroid/text/Editable;", "f", "()Ljava/lang/CharSequence;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Landroid/text/method/TransformationMethod;", "m", "l", IntegerTokenConverter.CONVERTER_KEY, "()V", "h", "Landroid/content/res/TypedArray;", "Landroid/content/Context;", "Ljava/lang/CharSequence;", "Ljava/lang/String;", "I", "Z", "Landroid/content/res/ColorStateList;", "q", "F", "v", "w", "Landroid/graphics/drawable/Drawable;", "x", "y", "z", "A", "B", "C", "Lkotlin/jvm/functions/Function1;", "D", "LB6/a;", "<set-?>", "E", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "c", "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "editTextView", "Ljava/lang/Boolean;", "editTextViewCustomEnabled", "G", "Landroid/text/TextWatcher;", "contentHeightTextWatcher", "H", "normalBackground", "mistakeBackground", "J", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public final InterfaceC0107a<Boolean> getParentEnabled;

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

    /* JADX INFO: renamed from: q4.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jm\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Lq4/d$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "Lm6/E;", "onEditTextConfigured", "findViewById", "Lkotlin/Function0;", "", "getParentEnabled", "Lq4/d;", "a", "(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)Lq4/d;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: q4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EditWrapper.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "Lq4/d;", "a", "(Landroid/content/res/TypedArray;)Lq4/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7870a extends Lambda implements Function1<TypedArray, EditWrapper> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f19832e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<ConstructEditText, Unit> f19833i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Integer, ConstructEditText> f19834j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC0107a<Boolean> f19835k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C7870a(Context context, Function1<? super ConstructEditText, Unit> function1, Function1<? super Integer, ConstructEditText> function2, InterfaceC0107a<Boolean> interfaceC0107a) {
                super(1);
                this.f19832e = context;
                this.f19833i = function1;
                this.f19834j = function2;
                this.f19835k = interfaceC0107a;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final EditWrapper invoke(TypedArray useStyledAttributes) {
                Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
                Context context = this.f19832e;
                String string = useStyledAttributes.getString(C6509i.f17380i0);
                String string2 = useStyledAttributes.getString(C6509i.f17420n0);
                int i9 = useStyledAttributes.getInt(C6509i.f17404l0, 0);
                String string3 = useStyledAttributes.getString(C6509i.f17412m0);
                int i10 = useStyledAttributes.getInt(C6509i.f17396k0, 1);
                boolean z9 = useStyledAttributes.getBoolean(C6509i.f17388j0, true);
                ColorStateList colorStateList = useStyledAttributes.getColorStateList(C6509i.f17492w0);
                float fM12075c = TypedArrayExtensions.m12075c(useStyledAttributes, C6509i.f17117B0, this.f19832e, C6502b.f16938T, 0, 8, null);
                int resourceId = useStyledAttributes.getResourceId(C6509i.f17508y0, 0);
                int resourceId2 = useStyledAttributes.getResourceId(C6509i.f17500x0, 0);
                int i11 = useStyledAttributes.getInt(C6509i.f17125C0, 1);
                boolean z10 = useStyledAttributes.getBoolean(C6509i.f17484v0, false);
                ColorStateList colorStateList2 = useStyledAttributes.getColorStateList(C6509i.f17460s0);
                Drawable drawable = useStyledAttributes.getDrawable(C6509i.f17452r0);
                int resourceId3 = useStyledAttributes.getResourceId(C6509i.f17444q0, 0);
                int resourceId4 = useStyledAttributes.getResourceId(C6509i.f17468t0, 0);
                Integer numValueOf = Integer.valueOf(useStyledAttributes.getInt(C6509i.f17516z0, 0));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                return new EditWrapper(useStyledAttributes, context, string, string2, i9, string3, i10, z9, colorStateList, fM12075c, resourceId, resourceId2, i11, z10, colorStateList2, drawable, resourceId3, resourceId4, numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE, useStyledAttributes.getInt(C6509i.f17109A0, 0), useStyledAttributes.getInt(C6509i.f17476u0, 0), this.f19833i, this.f19834j, this.f19835k);
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final EditWrapper m23484a(Context context, AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes, Function1<? super ConstructEditText, Unit> onEditTextConfigured, Function1<? super Integer, ConstructEditText> findViewById, InterfaceC0107a<Boolean> getParentEnabled) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(onEditTextConfigured, "onEditTextConfigured");
            Intrinsics.m19859f(findViewById, "findViewById");
            Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
            int[] Edit = C6509i.f17372h0;
            Intrinsics.m19858e(Edit, "Edit");
            return (EditWrapper) ResourceExtensions.m290c(context, set, Edit, defStyleAttr, defStyleRes, new C7870a(context, onEditTextConfigured, findViewById, getParentEnabled));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: q4.d$b */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Lm6/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ConstructEditText, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m23486a(ConstructEditText it) {
            Intrinsics.m19859f(it, "it");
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

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m23486a(constructEditText);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q4.d$c */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;", "it", "Lm6/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<ConstructEditText, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f19837e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructEditText f19838i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super Boolean, Unit> function1, ConstructEditText constructEditText) {
            super(1);
            this.f19837e = function1;
            this.f19838i = constructEditText;
        }

        /* JADX INFO: renamed from: a */
        public final void m23487a(ConstructEditText it) {
            Intrinsics.m19859f(it, "it");
            Function1<Boolean, Unit> function1 = this.f19837e;
            Editable text = this.f19838i.getText();
            function1.invoke(Boolean.valueOf(text == null || text.length() == 0));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructEditText constructEditText) {
            m23487a(constructEditText);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: q4.d$e */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "isEmpty", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructEditText f19840e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CharSequence f19841i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstructEditText constructEditText, CharSequence charSequence) {
            super(1);
            this.f19840e = constructEditText;
            this.f19841i = charSequence;
        }

        /* JADX INFO: renamed from: a */
        public final void m23488a(boolean z9) {
            this.f19840e.setHint(z9 ? this.f19841i : null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m23488a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EditWrapper(TypedArray attrs, Context context, CharSequence charSequence, String str, int i9, CharSequence charSequence2, int i10, boolean z9, ColorStateList colorStateList, @Px float f9, @DimenRes int i11, @DimenRes int i12, int i13, boolean z10, ColorStateList colorStateList2, Drawable drawable, @DimenRes int i14, @DimenRes int i15, int i16, int i17, int i18, Function1<? super ConstructEditText, Unit> onEditTextConfigured, Function1<? super Integer, ConstructEditText> findTextViewById, InterfaceC0107a<Boolean> getParentEnabled) {
        Intrinsics.m19859f(attrs, "attrs");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(onEditTextConfigured, "onEditTextConfigured");
        Intrinsics.m19859f(findTextViewById, "findTextViewById");
        Intrinsics.m19859f(getParentEnabled, "getParentEnabled");
        this.attrs = attrs;
        this.context = context;
        this.hint = charSequence;
        this.autofillHints = str;
        this.imeOptions = i9;
        this.contentDescriptionValue = charSequence2;
        this.inputType = i10;
        this.isSingleLine = z9;
        this.editTextColor = colorStateList;
        this.editTextSize = f9;
        this.editTextMarginStart = i11;
        this.editTextMarginEnd = i12;
        this.editTextVerticalGravity = i13;
        this.editTextAllCaps = z10;
        this.editTextHintColor = colorStateList2;
        this.editTextDrawableStart = drawable;
        this.editTextCompoundDrawablePadding = i14;
        this.editTextHorizontalPadding = i15;
        this.maxLength = i16;
        this.minLength = i17;
        this.minHeightStrategy = i18;
        this.onEditTextConfigured = onEditTextConfigured;
        this.getParentEnabled = getParentEnabled;
        Drawable drawableM12076d = TypedArrayExtensions.m12076d(attrs, C6509i.f17436p0);
        this.normalBackground = drawableM12076d == null ? ContextCompat.getDrawable(context, C6504d.f17000c) : drawableM12076d;
        Drawable drawableM12076d2 = TypedArrayExtensions.m12076d(attrs, C6509i.f17428o0);
        this.mistakeBackground = drawableM12076d2 == null ? ContextCompat.getDrawable(context, C6504d.f17001d) : drawableM12076d2;
        m23470g(findTextViewById);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m23464q(Function2 block, TextView textView, int i9, KeyEvent keyEvent) {
        Intrinsics.m19859f(block, "$block");
        return ((Boolean) block.mo26418invoke(Integer.valueOf(i9), keyEvent)).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public void m23465b(TextWatcher listener) {
        Intrinsics.m19859f(listener, "listener");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.addTextChangedListener(listener);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final ConstructEditText getEditTextView() {
        return this.editTextView;
    }

    /* JADX INFO: renamed from: d */
    public TransformationMethod m23467d() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return constructEditText.getTransformationMethod();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m23468e() {
        CharSequence charSequenceM12045b;
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null || (charSequenceM12045b = EditTextExtensions.m12045b(constructEditText)) == null) {
            return null;
        }
        return charSequenceM12045b.toString();
    }

    /* JADX INFO: renamed from: f */
    public CharSequence m23469f() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return EditTextExtensions.m12045b(constructEditText);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m23470g(Function1<? super Integer, ConstructEditText> findViewById) {
        ConstructEditText constructEditTextInvoke = findViewById.invoke(Integer.valueOf(C6505e.f17044j));
        if (constructEditTextInvoke != null) {
            constructEditTextInvoke.setBackground(this.normalBackground);
            constructEditTextInvoke.setHint(this.hint);
            constructEditTextInvoke.setSingleLine(this.isSingleLine);
            constructEditTextInvoke.setContentDescription(this.contentDescriptionValue);
            constructEditTextInvoke.setImeOptions(this.imeOptions);
            Context context = constructEditTextInvoke.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            constructEditTextInvoke.setCompoundDrawablePadding(DimensionExtensions.m283c(context, this.editTextCompoundDrawablePadding, 0));
            Typeface typeface = constructEditTextInvoke.getTypeface();
            constructEditTextInvoke.setInputType(this.inputType);
            constructEditTextInvoke.setTypeface(typeface);
            constructEditTextInvoke.setHintTextColor(this.editTextHintColor);
            int i9 = this.editTextVerticalGravity;
            int i10 = 8388659;
            if (i9 != 0) {
                if (i9 == 1) {
                    i10 = 8388627;
                } else if (i9 == 2) {
                    i10 = 8388691;
                }
            }
            constructEditTextInvoke.setGravity(i10);
            if (this.minHeightStrategy == 1) {
                m23483u(constructEditTextInvoke);
            }
            constructEditTextInvoke.setAutofillHints(this.autofillHints);
            if (AndroidVersion.f18740a.m21828a() == 26) {
                ListenerExtensions.m6314b(constructEditTextInvoke, new b());
            }
            constructEditTextInvoke.setCompoundDrawablesWithIntrinsicBounds(this.editTextDrawableStart, (Drawable) null, (Drawable) null, (Drawable) null);
            FontStyleExtensions.m6311b(constructEditTextInvoke, 0, this.editTextColor, this.editTextSize, this.editTextAllCaps, 1, null);
            int i11 = this.editTextMarginStart;
            int i12 = this.editTextMarginEnd;
            int i13 = this.editTextHorizontalPadding;
            ApplyConfigExtensions.m6293e(constructEditTextInvoke, i11, 0, i12, 0, i13, 0, i13, 0, 170, null);
            this.onEditTextConfigured.invoke(constructEditTextInvoke);
        } else {
            constructEditTextInvoke = null;
        }
        this.editTextView = constructEditTextInvoke;
    }

    @Override // p344j4.Edit
    public Editable getText() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            return constructEditText.getText();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m23471h() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setBackground(this.normalBackground);
    }

    /* JADX INFO: renamed from: i */
    public final void m23472i() {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setBackground(this.mistakeBackground);
    }

    /* JADX INFO: renamed from: j */
    public void m23473j(Boolean enabled) {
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

    /* JADX INFO: renamed from: k */
    public void m23474k(boolean enabled) {
        ConstructEditText constructEditText;
        if (this.editTextViewCustomEnabled != null || (constructEditText = this.editTextView) == null) {
            return;
        }
        constructEditText.setEnabled(enabled);
    }

    /* JADX INFO: renamed from: l */
    public void m23475l(@StringRes int hint) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setHint(hint);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m23476m(CharSequence hint) {
        Intrinsics.m19859f(hint, "hint");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setHint(hint);
    }

    /* JADX INFO: renamed from: n */
    public void m23477n(int type) {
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

    /* JADX INFO: renamed from: o */
    public TextView.OnEditorActionListener m23478o(final Function2<? super Integer, ? super KeyEvent, Boolean> block) {
        Intrinsics.m19859f(block, "block");
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: q4.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
                return EditWrapper.m23464q(block, textView, i9, keyEvent);
            }
        };
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setOnEditorActionListener(onEditorActionListener);
        }
        return onEditorActionListener;
    }

    /* JADX INFO: renamed from: p */
    public void m23479p(TextView.OnEditorActionListener listener) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setOnEditorActionListener(listener);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m23480r(boolean singleLine) {
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setSingleLine(singleLine);
    }

    /* JADX INFO: renamed from: s */
    public void m23481s(CharSequence text) {
        Intrinsics.m19859f(text, "text");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText != null) {
            constructEditText.setText(text);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m23482t(TransformationMethod method) {
        Intrinsics.m19859f(method, "method");
        ConstructEditText constructEditText = this.editTextView;
        if (constructEditText == null) {
            return;
        }
        constructEditText.setTransformationMethod(method);
    }

    /* JADX INFO: renamed from: u */
    public final void m23483u(ConstructEditText editText) {
        e eVar = new e(editText, editText.getHint());
        ListenerExtensions.m6314b(editText, new c(eVar, editText));
        d dVar = new d(eVar);
        this.contentHeightTextWatcher = dVar;
        editText.addTextChangedListener(dVar);
    }

    /* JADX INFO: renamed from: q4.d$d */
    /* JADX INFO: compiled from: EditWrapper.kt */
    @Metadata(m19801d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"q4/d$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lm6/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1<Boolean, Unit> f19839e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Boolean, Unit> function1) {
            this.f19839e = function1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s9) {
            this.f19839e.invoke(Boolean.valueOf(s9 == null || s9.length() == 0));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s9, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s9, int start, int before, int count) {
        }
    }
}
