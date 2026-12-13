package p055F4;

import android.view.View;
import p045E4.SceneStartPayload;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: F4.d, reason: use source file name */
/* JADX INFO: compiled from: SceneStartPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R&\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LF4/d;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/View;", "", "lambda", "Le7/E;", "b", "(Lkotlin/jvm/functions/Function1;)V", "LE4/j;", "a", "()LE4/j;", "", "Z", "getShowPreloader", "()Z", "c", "(Z)V", "showPreloader", "Lkotlin/jvm/functions/Function1;", "payload", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneStartPackager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean showPreloader = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1<? super View, Integer> payload;

    /* JADX INFO: renamed from: a */
    public final SceneStartPayload m3174a() {
        Function1<? super View, Integer> function1 = this.payload;
        if (function1 != null) {
            return new SceneStartPayload(this.showPreloader, function1);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m3175b(Function1<? super View, Integer> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.payload = lambda;
    }

    /* JADX INFO: renamed from: c */
    public final void m3176c(boolean z9) {
        this.showPreloader = z9;
    }
}
