package p035D4;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.StyleRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p365i5.TextLambdaHolder;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D4.e, reason: use source file name */
/* JADX INFO: compiled from: Buttons.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\"\u0010 \u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\"\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m34209d2 = {"LD4/e;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "styleRes", "progressBarColor", "order", "<init>", "(Landroid/content/Context;III)V", "Ly4/d$b;", "Ly4/b;", "lambda", "Le7/E;", "e", "(Ly4/d$b;)V", "LD4/c;", "b", "()LD4/c;", "a", "I", "getProgressBarColor", "()I", "setProgressBarColor", "(I)V", "c", "Li5/d;", DateTokenConverter.CONVERTER_KEY, "Li5/d;", "()Li5/d;", "setText", "(Li5/d;)V", "text", "setProgressText", "progressText", "f", "Ly4/d$b;", "onClickListener", "LD4/o;", "g", "LD4/o;", "getSide", "()LD4/o;", "setSide", "(LD4/o;)V", "side", "LD4/n;", "h", "LD4/n;", "getDisableStrategy", "()LD4/n;", "setDisableStrategy", "(LD4/n;)V", "disableStrategy", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Buttons2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int styleRes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int progressBarColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int order;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TextLambdaHolder text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TextLambdaHolder progressText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DialogInterface.b<Dialog> onClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Buttons4 side;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public DialogProgressAnimation3 disableStrategy;

    public Buttons2(Context context, @StyleRes int i10, @ColorInt int i11, int i12) {
        Intrinsics3.m34267g(context, "context");
        this.styleRes = i10;
        this.progressBarColor = i11;
        this.order = i12;
        this.text = new TextLambdaHolder(context);
        this.progressText = new TextLambdaHolder(context);
        this.onClickListener = new DialogInterface.b() { // from class: D4.d
            @Override // p539y4.DialogInterface.b
            /* JADX INFO: renamed from: a */
            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                Buttons2.m1753f((Dialog) dialogInterface, dialogProgressAnimation);
            }
        };
        this.side = Buttons4.End;
        this.disableStrategy = DialogProgressAnimation3.a.f1091a;
    }

    /* JADX INFO: renamed from: f */
    public static final void m1753f(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
        Intrinsics3.m34267g(dialog, "<anonymous parameter 0>");
        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
    }

    /* JADX INFO: renamed from: b */
    public final Buttons m1754b() {
        return new Buttons(this.text, this.progressText, this.onClickListener, this.styleRes, this.progressBarColor, this.side, this.order, this.disableStrategy);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextLambdaHolder getProgressText() {
        return this.progressText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextLambdaHolder getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e */
    public final void m1757e(DialogInterface.b<Dialog> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.onClickListener = lambda;
    }
}
