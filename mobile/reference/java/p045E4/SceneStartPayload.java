package p045E4;

import android.view.View;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E4.j, reason: use source file name */
/* JADX INFO: compiled from: SceneStartPayload.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LE4/j;", "", "", "showPreloader", "Lkotlin/Function1;", "Landroid/view/View;", "", "payload", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "a", "Z", "b", "()Z", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneStartPayload {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean showPreloader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<View, Integer> payload;

    /* JADX WARN: Multi-variable type inference failed */
    public SceneStartPayload(boolean z9, Function1<? super View, Integer> payload) {
        Intrinsics3.m34267g(payload, "payload");
        this.showPreloader = z9;
        this.payload = payload;
    }

    /* JADX INFO: renamed from: a */
    public final Function1<View, Integer> m2912a() {
        return this.payload;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getShowPreloader() {
        return this.showPreloader;
    }
}
