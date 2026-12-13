package com.adguard.android.p269ui.activity;

import android.os.Bundle;
import p016B6.InterfaceC0107a;
import p148Q3.SymbioticActivity;
import p155R1.SymbioticConfiguration2;
import p263c4.Navigation2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p409q.ConflictCaseManager;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: NotificationWebsiteRedirectionActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;", "LQ3/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "LR1/f;", "q", "LR1/f;", "B", "()LR1/f;", "symbioticConfiguration", "Lq/b;", "r", "Lm6/g;", "A", "()Lq/b;", "appConflictManager", "s", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NotificationWebsiteRedirectionActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: t */
    public static final AsyncLoggerDecorator f9663t = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(NotificationWebsiteRedirectionActivity.class)));

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SymbioticConfiguration2 symbioticConfiguration = new SymbioticConfiguration2(false, false, false, 6, null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 appConflictManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3706b extends Lambda implements InterfaceC0107a<ConflictCaseManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9666e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3706b(String str) {
            super(0);
            this.f9666e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, q.b] */
        @Override // p016B6.InterfaceC0107a
        public final ConflictCaseManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ConflictCaseManager.class), this.f9666e);
        }
    }

    public NotificationWebsiteRedirectionActivity() {
        DI di = DI.f21784a;
        this.appConflictManager = LazyJVM.m21605a(new C3706b(null));
    }

    /* JADX INFO: renamed from: A */
    public final ConflictCaseManager m11018A() {
        return (ConflictCaseManager) this.appConflictManager.getValue();
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: B, reason: from getter */
    public SymbioticConfiguration2 getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("extra_package_name");
        if (stringArrayExtra != null) {
            m11018A().mo23244m1(stringArrayExtra);
        }
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra != null) {
            f9663t.debug("Redirecting user to the website " + stringExtra);
            Navigation2.m10262m(Navigation2.f8517a, this, stringExtra, null, false, 12, null);
        } else {
            stringExtra = null;
        }
        if (stringExtra == null) {
            f9663t.debug("No url passed");
        }
        finish();
    }
}
