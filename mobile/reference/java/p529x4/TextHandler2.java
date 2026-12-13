package p529x4;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.Number;
import p365i5.DimenHolder;
import p409m5.Points;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x4.g, reason: use source file name */
/* JADX INFO: compiled from: TextHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006B\u0011\b\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR$\u0010%\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010,\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b\u0011\u0010)\"\u0004\b*\u0010+R0\u00100\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010-\u001a\u0004\b'\u0010.\"\u0004\b/\u0010\u0010¨\u00061"}, m34209d2 = {"Lx4/g;", "", "X", "Y", "Lm5/a;", "P", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "", "lambda", "Le7/E;", "g", "(Lkotlin/jvm/functions/Function1;)V", "a", "Landroid/content/Context;", "b", "()Landroid/content/Context;", "Li5/b;", "Li5/b;", DateTokenConverter.CONVERTER_KEY, "()Li5/b;", "setSize", "(Li5/b;)V", "size", "c", "setPadding", "padding", "Landroid/graphics/Typeface;", "Landroid/graphics/Typeface;", "f", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "typeface", "", "e", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setColor", "(Ljava/lang/Integer;)V", TypedValues.Custom.S_COLOR, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setTextCreator$common_release", "textCreator", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class TextHandler2<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DimenHolder size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DimenHolder padding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Typeface typeface;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @ColorInt
    public Integer color;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1<? super P, String> textCreator;

    public TextHandler2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.size = new DimenHolder(context);
        this.padding = new DimenHolder(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DimenHolder getPadding() {
        return this.padding;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DimenHolder getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: e */
    public final Function1<P, String> m39871e() {
        return this.textCreator;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    /* JADX INFO: renamed from: g */
    public final void m39873g(Function1<? super P, String> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.textCreator = lambda;
    }
}
