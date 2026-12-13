package p518w4;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p365i5.DimenHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w4.g, reason: use source file name */
/* JADX INFO: compiled from: LegendHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010$\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0011\u0010\u001f\"\u0004\b#\u0010!R\"\u0010&\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0015\u0010\u001f\"\u0004\b%\u0010!R$\u0010-\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"Lw4/g;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "()Landroid/content/Context;", "", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "startText", "c", IntegerTokenConverter.CONVERTER_KEY, "endText", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "setTextColor", "(Ljava/lang/Integer;)V", "textColor", "Li5/b;", "Li5/b;", "g", "()Li5/b;", "setTextSize", "(Li5/b;)V", "textSize", "setMarginHorizontal", "marginHorizontal", "setMarginVertical", "marginVertical", "Landroid/graphics/Typeface;", "h", "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "setTypeface", "(Landroid/graphics/Typeface;)V", "typeface", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class LegendHandler2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String startText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String endText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @ColorInt
    public Integer textColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DimenHolder textSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DimenHolder marginHorizontal;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public DimenHolder marginVertical;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Typeface typeface;

    public LegendHandler2(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.textSize = new DimenHolder(context);
        this.marginHorizontal = new DimenHolder(context);
        this.marginVertical = new DimenHolder(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEndText() {
        return this.endText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DimenHolder getMarginHorizontal() {
        return this.marginHorizontal;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DimenHolder getMarginVertical() {
        return this.marginVertical;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getStartText() {
        return this.startText;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final DimenHolder getTextSize() {
        return this.textSize;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    /* JADX INFO: renamed from: i */
    public final void m39561i(String str) {
        this.endText = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m39562j(String str) {
        this.startText = str;
    }
}
