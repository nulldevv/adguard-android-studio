package p279b3;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p032D1.Configurations;
import p032D1.Links;
import p323e7.Unit;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p504v1.PlatformRespawnConfigurator;
import p506v3.C10450g;
import p506v3.DI;
import p506v3.DIDependencyBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b3.c, reason: use source file name */
/* JADX INFO: compiled from: AppRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lb3/c;", "Lv1/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lm3/N;)V", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "()V", "app_productionProdBackendMobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppRespawnConfigurator extends PlatformRespawnConfigurator {

    /* JADX INFO: renamed from: b3.c$a */
    /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lv3/e;", "Lv3/g;", "it", "Le7/E;", "a", "(Lv3/e;Lv3/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C10450g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f14196e = new a();

        /* JADX INFO: renamed from: b3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/h;", "a", "()LD1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11084a extends Lambda implements InterfaceC10177a<Links> {

            /* JADX INFO: renamed from: e */
            public static final C11084a f14197e = new C11084a();

            public C11084a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Links invoke() {
                return new AdGuardLinks();
            }
        }

        /* JADX INFO: renamed from: b3.c$a$b */
        /* JADX INFO: compiled from: AppRespawnConfigurator.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LD1/a;", "a", "()LD1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Configurations> {

            /* JADX INFO: renamed from: e */
            public static final b f14198e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configurations invoke() {
                return new AdGuardConfigurations();
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m15528a(DIDependencyBundle inflate, C10450g it) {
            Intrinsics3.m34267g(inflate, "$this$inflate");
            Intrinsics3.m34267g(it, "it");
            inflate.m39281a(Reflection.m34216b(Links.class), C11084a.f14197e);
            inflate.m39281a(Reflection.m34216b(Configurations.class), b.f14198e);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(DIDependencyBundle dIDependencyBundle, C10450g c10450g) {
            m15528a(dIDependencyBundle, c10450g);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppRespawnConfigurator(Context context, Threading threading) {
        super(context, threading, "App");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(threading, "threading");
    }

    @Override // p504v1.PlatformRespawnConfigurator, p504v1.BaseRespawnConfigurator, p224W3.AndroidRespawnConfigurator, p224W3.CommonRespawnConfigurator, p224W3.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo12888d() {
        super.mo12888d();
        DI.m39271h(DI.f41138a, getRequisite(), null, true, a.f14196e, 2, null);
    }
}
