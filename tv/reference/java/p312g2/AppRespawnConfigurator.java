package p312g2;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p371m1.PlatformRespawnConfigurator;
import p376m6.Unit;
import p402p2.Threading;
import p431s1.Configurations;
import p431s1.Links;
import p492y2.C7566g;
import p492y2.DI;
import p492y2.DIDependencyBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g2.c, reason: use source file name */
/* JADX INFO: compiled from: AppRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lg2/c;", "Lm1/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp2/M;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "app_productionProdBackendTvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AppRespawnConfigurator extends PlatformRespawnConfigurator {

    /* JADX INFO: renamed from: g2.c$a */
    /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f13371e = new a();

        /* JADX INFO: renamed from: g2.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/h;", "a", "()Ls1/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7800a extends Lambda implements InterfaceC0107a<Links> {

            /* JADX INFO: renamed from: e */
            public static final C7800a f13372e = new C7800a();

            public C7800a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Links invoke() {
                return new AdGuardLinks();
            }
        }

        /* JADX INFO: renamed from: g2.c$a$b */
        /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ls1/a;", "a", "()Ls1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Configurations> {

            /* JADX INFO: renamed from: e */
            public static final b f13373e = new b();

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configurations invoke() {
                return new AdGuardConfigurations();
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m15086a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(Links.class), C7800a.f13372e);
            inflate.m26167a(Reflection.m19809b(Configurations.class), b.f13373e);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m15086a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppRespawnConfigurator(Context context, Threading threading) {
        super(context, threading, "App");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threading, "threading");
    }

    @Override // p371m1.PlatformRespawnConfigurator, p371m1.BaseRespawnConfigurator, p228Z2.AndroidRespawnConfigurator, p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo8352d() {
        super.mo8352d();
        DI.m26158h(DI.f21784a, getRequisite(), null, true, a.f13371e, 2, null);
    }
}
