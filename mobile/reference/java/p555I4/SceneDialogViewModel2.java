package p555I4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p005A4.SceneInflater;
import p015B4.ActInflater;
import p045E4.SceneStartPayload;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p539y4.NavigationBackPolicy;
import p539y4.NavigationBackStack2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I4.i, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001\u0013Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001fR*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010#\u001a\u0004\b\u0019\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m34209d2 = {"LI4/i;", "", "", "confirmationCode", "", "LB4/a;", "actInflaters", "LA4/A;", "sceneInflater", "Lkotlin/Function1;", "LE4/j;", "Le7/E;", "setupStartPayload", "Ly4/n;", "setupNavigationPolicy", "Ly4/l;", "setupNavigationBackPolicy", "<init>", "(JLjava/util/List;LA4/A;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "J", "b", "()J", "Ljava/util/List;", "()Ljava/util/List;", "c", "LA4/A;", DateTokenConverter.CONVERTER_KEY, "()LA4/A;", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "e", "f", "Lkotlin/Function0;", "Lt7/a;", "()Lt7/a;", "setProcessDismiss", "(Lt7/a;)V", "processDismiss", "h", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneDialogViewModel2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long confirmationCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<ActInflater> actInflaters;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SceneInflater sceneInflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<SceneStartPayload, Unit> setupStartPayload;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<NavigationBackStack2, Unit> setupNavigationPolicy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function1<NavigationBackPolicy, Unit> setupNavigationBackPolicy;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> processDismiss;

    /* JADX WARN: Multi-variable type inference failed */
    public SceneDialogViewModel2(long j10, List<? extends ActInflater> actInflaters, SceneInflater sceneInflater, Function1<? super SceneStartPayload, Unit> setupStartPayload, Function1<? super NavigationBackStack2, Unit> setupNavigationPolicy, Function1<? super NavigationBackPolicy, Unit> setupNavigationBackPolicy) {
        Intrinsics3.m34267g(actInflaters, "actInflaters");
        Intrinsics3.m34267g(sceneInflater, "sceneInflater");
        Intrinsics3.m34267g(setupStartPayload, "setupStartPayload");
        Intrinsics3.m34267g(setupNavigationPolicy, "setupNavigationPolicy");
        Intrinsics3.m34267g(setupNavigationBackPolicy, "setupNavigationBackPolicy");
        this.confirmationCode = j10;
        this.actInflaters = actInflaters;
        this.sceneInflater = sceneInflater;
        this.setupStartPayload = setupStartPayload;
        this.setupNavigationPolicy = setupNavigationPolicy;
        this.setupNavigationBackPolicy = setupNavigationBackPolicy;
    }

    /* JADX INFO: renamed from: a */
    public final List<ActInflater> m6300a() {
        return this.actInflaters;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getConfirmationCode() {
        return this.confirmationCode;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Unit> m6302c() {
        return this.processDismiss;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SceneInflater getSceneInflater() {
        return this.sceneInflater;
    }

    /* JADX INFO: renamed from: e */
    public final Function1<NavigationBackPolicy, Unit> m6304e() {
        return this.setupNavigationBackPolicy;
    }

    /* JADX INFO: renamed from: f */
    public final Function1<NavigationBackStack2, Unit> m6305f() {
        return this.setupNavigationPolicy;
    }

    /* JADX INFO: renamed from: g */
    public final Function1<SceneStartPayload, Unit> m6306g() {
        return this.setupStartPayload;
    }
}
