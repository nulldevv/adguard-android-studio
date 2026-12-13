package p132N1;

import android.app.Activity;
import p063G2.ContextExtensions;
import p224W3.Respawner;
import p315e.C7991g;
import p323e7.Unit;
import p407m3.Future;
import p474s4.RoutingActivity2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N1.t, reason: use source file name */
/* JADX INFO: compiled from: RoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m34209d2 = {"LN1/t;", "Ls4/a;", "", "threadName", "<init>", "(Ljava/lang/String;)V", "Le7/E;", "M", "()V", "L", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RoutingActivity extends RoutingActivity2 {

    /* JADX INFO: renamed from: N1.t$a */
    /* JADX INFO: compiled from: RoutingActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public static final a f7319e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(C7991g.f28343h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingActivity(String threadName) {
        super(threadName, a.f7319e);
        Intrinsics3.m34267g(threadName, "threadName");
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: L */
    public void mo8438L() {
        Future<Unit> futureM12970g = Respawner.f11701a.m12970g(ContextExtensions.m3748a(this));
        if (futureM12970g != null) {
            futureM12970g.m35048c();
        }
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: M */
    public void mo8439M() {
        Respawner.f11701a.m12970g(ContextExtensions.m3748a(this));
    }
}
