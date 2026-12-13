package p551z6;

import android.content.Context;
import android.graphics.Typeface;
import android.text.method.MovementMethod;
import androidx.annotation.ColorInt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z6.u, reason: use source file name */
/* JADX INFO: compiled from: TextForm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0007\u0010\u001eR\u0017\u0010!\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b \u0010\u0014R\u0019\u0010&\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b$\u0010\u0013\u001a\u0004\b\u0017\u0010\u0014¨\u0006("}, m34209d2 = {"Lz6/u;", "", "Lz6/u$a;", "builder", "<init>", "(Lz6/u$a;)V", "", "a", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "text", "", "F", "f", "()F", "textSize", "", "c", "I", "()I", "textColor", "", DateTokenConverter.CONVERTER_KEY, "Z", "e", "()Z", "textIsHtml", "Landroid/text/method/MovementMethod;", "Landroid/text/method/MovementMethod;", "()Landroid/text/method/MovementMethod;", "movementMethod", "g", "textStyle", "Landroid/graphics/Typeface;", "Landroid/graphics/Typeface;", "h", "()Landroid/graphics/Typeface;", "textTypeface", "textGravity", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
public final class TextForm {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CharSequence text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float textSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @ColorInt
    public final int textColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean textIsHtml;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MovementMethod movementMethod;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int textStyle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Typeface textTypeface;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int textGravity;

    /* JADX INFO: renamed from: z6.u$a */
    /* JADX INFO: compiled from: TextForm.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u000fJ\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001e\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001e\u0010!\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u001e\u0010#\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00108\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\"\u0010&\u001a\u0004\u0018\u00010$2\b\u0010\u001b\u001a\u0004\u0018\u00010$8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u001e\u0010'\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 R\"\u0010)\u001a\u0004\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u001e\u0010*\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8\u0006@FX\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m34209d2 = {"Lz6/u$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "value", "b", "(Ljava/lang/CharSequence;)Lz6/u$a;", "", "f", "(F)Lz6/u$a;", "", "c", "(I)Lz6/u$a;", "", "e", "(Z)Lz6/u$a;", "g", "Landroid/graphics/Typeface;", "h", "(Landroid/graphics/Typeface;)Lz6/u$a;", DateTokenConverter.CONVERTER_KEY, "Lz6/u;", "a", "()Lz6/u;", "<set-?>", "Ljava/lang/CharSequence;", "text", "F", "textSize", "I", "textColor", "Z", "textIsHtml", "Landroid/text/method/MovementMethod;", "Landroid/text/method/MovementMethod;", "movementMethod", "textTypeface", "Landroid/graphics/Typeface;", "textTypefaceObject", "textGravity", IntegerTokenConverter.CONVERTER_KEY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "balloon_release"}, m34210k = 1, m34211mv = {1, 4, 2})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public CharSequence text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public float textSize;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @ColorInt
        public int textColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public boolean textIsHtml;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public MovementMethod movementMethod;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int textTypeface;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public Typeface textTypefaceObject;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int textGravity;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Context context;

        public a(Context context) {
            Intrinsics3.m34267g(context, "context");
            this.context = context;
            this.text = "";
            this.textSize = 12.0f;
            this.textColor = -1;
            this.textGravity = 17;
        }

        /* JADX INFO: renamed from: a */
        public final TextForm m40764a() {
            return new TextForm(this);
        }

        /* JADX INFO: renamed from: b */
        public final a m40765b(CharSequence value) {
            Intrinsics3.m34267g(value, "value");
            this.text = value;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m40766c(@ColorInt int value) {
            this.textColor = value;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m40767d(int value) {
            this.textGravity = value;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m40768e(boolean value) {
            this.textIsHtml = value;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final a m40769f(float value) {
            this.textSize = value;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final a m40770g(int value) {
            this.textTypeface = value;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final a m40771h(Typeface value) {
            this.textTypefaceObject = value;
            return this;
        }
    }

    public TextForm(a builder) {
        Intrinsics3.m34267g(builder, "builder");
        this.text = builder.text;
        this.textSize = builder.textSize;
        this.textColor = builder.textColor;
        this.textIsHtml = builder.textIsHtml;
        this.movementMethod = builder.movementMethod;
        this.textStyle = builder.textTypeface;
        this.textTypeface = builder.textTypefaceObject;
        this.textGravity = builder.textGravity;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MovementMethod getMovementMethod() {
        return this.movementMethod;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTextGravity() {
        return this.textGravity;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getTextIsHtml() {
        return this.textIsHtml;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getTextSize() {
        return this.textSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTextStyle() {
        return this.textStyle;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Typeface getTextTypeface() {
        return this.textTypeface;
    }
}
