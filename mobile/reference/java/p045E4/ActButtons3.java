package p045E4;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p035D4.Buttons4;
import p035D4.DialogProgressAnimation;
import p035D4.DialogProgressAnimation3;
import p365i5.TextLambdaHolder;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E4.i, reason: use source file name */
/* JADX INFO: compiled from: ActButtons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b\"\u00102¨\u00064"}, m34209d2 = {"LE4/i;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "styleRes", "progressBarColor", "order", "<init>", "(Landroid/content/Context;III)V", "Ly4/d$b;", "Ly4/p;", "lambda", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Ly4/d$b;)V", "LE4/g;", "b", "()LE4/g;", "a", "I", "getProgressBarColor", "()I", "c", "Li5/d;", "Li5/d;", "()Li5/d;", "setText", "(Li5/d;)V", "text", "e", "getProgressText", "setProgressText", "progressText", "f", "Ly4/d$b;", "onClickListener", "LD4/o;", "g", "LD4/o;", "getSide", "()LD4/o;", "setSide", "(LD4/o;)V", "side", "LD4/n;", "h", "LD4/n;", "getDisableStrategy", "()LD4/n;", "(LD4/n;)V", "disableStrategy", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActButtons3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int styleRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int progressBarColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int order;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextLambdaHolder text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextLambdaHolder progressText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DialogInterface.b<SceneDialog> onClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Buttons4 side;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DialogProgressAnimation3 disableStrategy;

    public ActButtons3(Context context, @StyleRes int i10, @ColorInt int i11, int i12) {
        Intrinsics3.m34267g(context, "context");
        this.styleRes = i10;
        this.progressBarColor = i11;
        this.order = i12;
        this.text = new TextLambdaHolder(context);
        this.progressText = new TextLambdaHolder(context);
        this.onClickListener = new DialogInterface.b() { // from class: E4.h
            @Override // p539y4.DialogInterface.b
            /* JADX INFO: renamed from: a */
            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                ActButtons3.m2907e((SceneDialog) dialogInterface, dialogProgressAnimation);
            }
        };
        this.side = Buttons4.End;
        this.disableStrategy = DialogProgressAnimation3.a.f1091a;
    }

    /* JADX INFO: renamed from: e */
    public static final void m2907e(SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation) {
        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 0>");
        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
    }

    /* JADX INFO: renamed from: b */
    public final ActButtons2 m2908b() {
        return new ActButtons2(this.text, this.progressText, this.onClickListener, this.styleRes, this.progressBarColor, this.side, this.order, this.disableStrategy);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextLambdaHolder getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: d */
    public final void m2910d(DialogInterface.b<SceneDialog> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.onClickListener = lambda;
    }

    /* JADX INFO: renamed from: f */
    public final void m2911f(DialogProgressAnimation3 dialogProgressAnimation3) {
        Intrinsics3.m34267g(dialogProgressAnimation3, "<set-?>");
        this.disableStrategy = dialogProgressAnimation3;
    }
}
