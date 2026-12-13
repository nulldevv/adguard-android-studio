package p557N4;

import android.content.Context;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p175R4.FutureTextHandler;
import p323e7.Unit;
import p363i3.C8501h;
import p365i5.TextLambdaHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.a0, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000e\u0010\rJ%\u0010\u0010\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\u0004\b\u0010\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R4\u0010\u001b\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b\u001a\u0010\rR4\u0010\u001f\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\rR4\u0010#\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u000f\u0018\u00010\b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\rR\"\u0010*\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)R\"\u00100\u001a\u00020+8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010,\u001a\u0004\b\u001c\u0010-\"\u0004\b.\u0010/R(\u00102\u001a\b\u0012\u0002\b\u0003\u0018\u0001018\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b \u00104\"\u0004\b5\u00106¨\u00067"}, m34209d2 = {"LN4/a0;", "", "LN4/Z;", "direction", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(LN4/Z;Landroid/content/Context;)V", "Lkotlin/Function1;", "LN4/S;", "Le7/E;", "lambda", "j", "(Lkotlin/jvm/functions/Function1;)V", "a", "", IntegerTokenConverter.CONVERTER_KEY, "LN4/Z;", "c", "()LN4/Z;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setActionLambda", "actionLambda", DateTokenConverter.CONVERTER_KEY, "h", "setUndoLambda", "undoLambda", "e", "g", "setSwipeIfLambda", "swipeIfLambda", "Li5/d;", "f", "Li5/d;", "()Li5/d;", "setSnackMessageText", "(Li5/d;)V", "snackMessageText", "", "I", "()I", "setSnackActionText", "(I)V", "snackActionText", "LR4/e;", "snackMessageFutureTextHandler", "LR4/e;", "()LR4/e;", "setSnackMessageFutureTextHandler", "(LR4/e;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SwipeHandlers3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SwipeHandlers2 direction;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, Unit> actionLambda;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, Unit> undoLambda;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, Boolean> swipeIfLambda;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public TextLambdaHolder snackMessageText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @StringRes
    public int snackActionText;

    public SwipeHandlers3(SwipeHandlers2 direction, Context context) {
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(context, "context");
        this.direction = direction;
        this.context = context;
        this.snackMessageText = new TextLambdaHolder(context);
        this.snackActionText = C8501h.f33305e;
    }

    /* JADX INFO: renamed from: a */
    public final void m8743a(Function1<? super AbstractC1350S<?>, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.actionLambda = lambda;
    }

    /* JADX INFO: renamed from: b */
    public final Function1<AbstractC1350S<?>, Unit> m8744b() {
        return this.actionLambda;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SwipeHandlers2 getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public int getSnackActionText() {
        return this.snackActionText;
    }

    /* JADX INFO: renamed from: e */
    public final FutureTextHandler<?> m8747e() {
        return null;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public TextLambdaHolder getSnackMessageText() {
        return this.snackMessageText;
    }

    /* JADX INFO: renamed from: g */
    public final Function1<AbstractC1350S<?>, Boolean> m8749g() {
        return this.swipeIfLambda;
    }

    /* JADX INFO: renamed from: h */
    public final Function1<AbstractC1350S<?>, Unit> m8750h() {
        return this.undoLambda;
    }

    /* JADX INFO: renamed from: i */
    public final void m8751i(Function1<? super AbstractC1350S<?>, Boolean> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.swipeIfLambda = lambda;
    }

    /* JADX INFO: renamed from: j */
    public final void m8752j(Function1<? super AbstractC1350S<?>, Unit> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.undoLambda = lambda;
    }
}
