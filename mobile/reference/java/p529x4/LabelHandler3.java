package p529x4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.Number;
import p323e7.Unit;
import p409m5.Points;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x4.d, reason: use source file name */
/* JADX INFO: compiled from: LabelHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u00020\r2$\u0010\u000e\u001a \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R,\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006#"}, m34209d2 = {"Lx4/d;", "", "X", "Y", "Lm5/a;", "P", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lx4/g;", "Le7/E;", "block", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lx4/a;", "b", "Lx4/a;", "()Lx4/a;", "line", "Lx4/c;", "c", "Lx4/c;", "()Lx4/c;", "text", "Lx4/b;", "Lx4/b;", "()Lx4/b;", "marker", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class LabelHandler3<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final LineHandler line;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TextHandler<X, Y, P> text;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MarkerHandler marker;

    public LabelHandler3(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.line = new LineHandler(context);
        this.text = new TextHandler<>(context);
        this.marker = new MarkerHandler(context);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LineHandler getLine() {
        return this.line;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MarkerHandler getMarker() {
        return this.marker;
    }

    /* JADX INFO: renamed from: c */
    public final TextHandler<X, Y, P> m39858c() {
        return this.text;
    }

    /* JADX INFO: renamed from: d */
    public final void m39859d(Function1<? super TextHandler2<X, Y, P>, Unit> block) {
        Intrinsics3.m34267g(block, "block");
        block.invoke(this.text);
    }
}
