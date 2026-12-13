package com.adguard.android.p298ui.activity;

import android.os.Bundle;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p023C2.SymbioticConfiguration;
import p195T4.SymbioticActivity;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p343g5.Navigation2;
import p469s.ConflictCaseManager;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: NotificationWebsiteRedirectionActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/activity/NotificationWebsiteRedirectionActivity;", "LT4/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "LC2/g;", "q", "LC2/g;", "J", "()LC2/g;", "symbioticConfiguration", "Ls/b;", "Le7/g;", "I", "()Ls/b;", "appConflictManager", "s", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NotificationWebsiteRedirectionActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: t */
    public static final AsyncLoggerDecorator f16228t = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(NotificationWebsiteRedirectionActivity.class)));

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SymbioticConfiguration symbioticConfiguration = new SymbioticConfiguration(false, false, false, 6, null);

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 appConflictManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4584b extends Lambda implements InterfaceC10177a<ConflictCaseManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16231e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4584b(String str) {
            super(0);
            this.f16231e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s.b] */
        @Override // p488t7.InterfaceC10177a
        public final ConflictCaseManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ConflictCaseManager.class), this.f16231e);
        }
    }

    public NotificationWebsiteRedirectionActivity() {
        DI di = DI.f41138a;
        this.appConflictManager = LazyJVM.m27662b(new C4584b(null));
    }

    /* JADX INFO: renamed from: I */
    public final ConflictCaseManager m17309I() {
        return (ConflictCaseManager) this.appConflictManager.getValue();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: J, reason: from getter */
    public SymbioticConfiguration getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        String[] stringArrayExtra = getIntent().getStringArrayExtra("extra_package_name");
        if (stringArrayExtra != null) {
            m17309I().mo37820U7(stringArrayExtra);
        }
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra != null) {
            f16228t.debug("Redirecting user to the website " + stringExtra);
            Navigation2.m29027F(Navigation2.f32346a, this, stringExtra, null, false, 12, null);
        } else {
            stringExtra = null;
        }
        if (stringExtra == null) {
            f16228t.debug("No url passed");
        }
        finish();
    }
}
