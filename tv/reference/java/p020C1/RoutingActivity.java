package p020C1;

import android.app.Activity;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p289e.C5311f;
import p376m6.Unit;
import p402p2.Future;
import p463v3.RoutingActivity2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: C1.g, reason: use source file name */
/* JADX INFO: compiled from: RoutingActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m19802d2 = {"LC1/g;", "Lv3/a;", "", "threadName", "<init>", "(Ljava/lang/String;)V", "Lm6/E;", "E", "()V", "D", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class RoutingActivity extends RoutingActivity2 {

    /* JADX INFO: renamed from: C1.g$a */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public static final a f464e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(C5311f.f12419a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingActivity(String threadName) {
        super(threadName, a.f464e);
        Intrinsics.m19859f(threadName, "threadName");
    }

    @Override // p463v3.RoutingActivity2
    /* JADX INFO: renamed from: D */
    public void mo596D() {
        Future<Unit> futureM8434g = Respawner.f6781a.m8434g(ContextExtensions.m6944a(this));
        if (futureM8434g != null) {
            futureM8434g.m23065c();
        }
    }

    @Override // p463v3.RoutingActivity2
    /* JADX INFO: renamed from: E */
    public void mo597E() {
        Respawner.f6781a.m8434g(ContextExtensions.m6944a(this));
    }
}
