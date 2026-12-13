package p045E4;

import androidx.annotation.ColorInt;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.Buttons4;
import p035D4.DialogProgressAnimation3;
import p365i5.TextLambdaHolder;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E4.g, reason: use source file name */
/* JADX INFO: compiled from: ActButtons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b\u001b\u0010!R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b\u0012\u0010#¨\u0006$"}, m34209d2 = {"LE4/g;", "", "Li5/d;", "text", "progressText", "Ly4/d$b;", "Ly4/p;", "onClickListener", "", "styleId", "progressColor", "LD4/o;", "progressBarSide", "order", "LD4/n;", "disableStrategy", "<init>", "(Li5/d;Li5/d;Ly4/d$b;IILD4/o;ILD4/n;)V", "a", "Li5/d;", "h", "()Li5/d;", "b", "f", "c", "Ly4/d$b;", "()Ly4/d$b;", DateTokenConverter.CONVERTER_KEY, "I", "g", "()I", "e", "LD4/o;", "()LD4/o;", "LD4/n;", "()LD4/n;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActButtons2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TextLambdaHolder text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TextLambdaHolder progressText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DialogInterface.b<SceneDialog> onClickListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int styleId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int progressColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Buttons4 progressBarSide;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int order;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final DialogProgressAnimation3 disableStrategy;

    public ActButtons2(TextLambdaHolder text, TextLambdaHolder progressText, DialogInterface.b<SceneDialog> onClickListener, @StyleRes int i10, @ColorInt int i11, Buttons4 progressBarSide, int i12, DialogProgressAnimation3 disableStrategy) {
        Intrinsics3.m34267g(text, "text");
        Intrinsics3.m34267g(progressText, "progressText");
        Intrinsics3.m34267g(onClickListener, "onClickListener");
        Intrinsics3.m34267g(progressBarSide, "progressBarSide");
        Intrinsics3.m34267g(disableStrategy, "disableStrategy");
        this.text = text;
        this.progressText = progressText;
        this.onClickListener = onClickListener;
        this.styleId = i10;
        this.progressColor = i11;
        this.progressBarSide = progressBarSide;
        this.order = i12;
        this.disableStrategy = disableStrategy;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DialogProgressAnimation3 getDisableStrategy() {
        return this.disableStrategy;
    }

    /* JADX INFO: renamed from: b */
    public final DialogInterface.b<SceneDialog> m2899b() {
        return this.onClickListener;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Buttons4 getProgressBarSide() {
        return this.progressBarSide;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getProgressColor() {
        return this.progressColor;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TextLambdaHolder getProgressText() {
        return this.progressText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getStyleId() {
        return this.styleId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextLambdaHolder getText() {
        return this.text;
    }
}
