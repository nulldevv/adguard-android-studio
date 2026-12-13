package p510I3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p013B3.SceneInflater;
import p022C3.ActInflater;
import p049F3.SceneStartPayload;
import p376m6.Unit;
import p503z3.NavigationBackPolicy;
import p503z3.NavigationBackStack2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: I3.i, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 '2\u00020\u0001:\u0001\u0013Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"¨\u0006("}, m19802d2 = {"LI3/i;", "", "", "confirmationCode", "", "LC3/a;", "actInflaters", "LB3/t;", "sceneInflater", "Lkotlin/Function1;", "LF3/c;", "Lm6/E;", "setupStartPayload", "Lz3/l;", "setupNavigationPolicy", "Lz3/j;", "setupNavigationBackPolicy", "<init>", "(JLjava/util/List;LB3/t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "a", "J", "getConfirmationCode", "()J", "b", "Ljava/util/List;", "getActInflaters", "()Ljava/util/List;", "c", "LB3/t;", "getSceneInflater", "()LB3/t;", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "getSetupStartPayload", "()Lkotlin/jvm/functions/Function1;", "e", "getSetupNavigationPolicy", "f", "getSetupNavigationBackPolicy", "g", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX WARN: Multi-variable type inference failed */
    public SceneDialogViewModel2(long j9, List<? extends ActInflater> actInflaters, SceneInflater sceneInflater, Function1<? super SceneStartPayload, Unit> setupStartPayload, Function1<? super NavigationBackStack2, Unit> setupNavigationPolicy, Function1<? super NavigationBackPolicy, Unit> setupNavigationBackPolicy) {
        Intrinsics.m19859f(actInflaters, "actInflaters");
        Intrinsics.m19859f(sceneInflater, "sceneInflater");
        Intrinsics.m19859f(setupStartPayload, "setupStartPayload");
        Intrinsics.m19859f(setupNavigationPolicy, "setupNavigationPolicy");
        Intrinsics.m19859f(setupNavigationBackPolicy, "setupNavigationBackPolicy");
        this.confirmationCode = j9;
        this.actInflaters = actInflaters;
        this.sceneInflater = sceneInflater;
        this.setupStartPayload = setupStartPayload;
        this.setupNavigationPolicy = setupNavigationPolicy;
        this.setupNavigationBackPolicy = setupNavigationBackPolicy;
    }
}
