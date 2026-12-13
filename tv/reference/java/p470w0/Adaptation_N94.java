package p470w0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p413q3.Adaptation;
import p413q3.AdaptationResult;
import p413q3.InterfaceC6946g;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N94.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Lw0/a;", "Lq3/a;", "Lq3/g;", "adapterFactory", "<init>", "(Lq3/g;)V", "Lq3/b;", "a", "()Lq3/b;", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Adaptation_N94 extends Adaptation {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f21254e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation_N94.class));

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N94(InterfaceC6946g adapterFactory) {
        super(adapterFactory);
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
    }

    @Override // p413q3.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        Logger2 logger2 = f21254e;
        logger2.info("Applying adaptation N94: cleanup legacy hprof dump directory");
        InterfaceC6790a interfaceC6790aMo21179d = getAdapterFactory().mo21179d();
        InterfaceC6792c interfaceC6792cMo22546b = interfaceC6790aMo21179d.mo18832q().mo22546b("dump");
        if (!interfaceC6790aMo21179d.mo18833r(interfaceC6792cMo22546b)) {
            logger2.info("Legacy dump directory does not exist, nothing to clean up");
            return AdaptationResult.a.f19660a;
        }
        try {
            interfaceC6790aMo21179d.mo18828m(interfaceC6792cMo22546b);
            logger2.info("Successfully removed legacy dump directory: " + interfaceC6792cMo22546b.mo22545a());
            return AdaptationResult.a.f19660a;
        } catch (Exception e9) {
            f21254e.warn("Failed to remove legacy dump directory", e9);
            return new AdaptationResult.c("Failed to remove legacy dump directory: " + e9.getMessage());
        }
    }
}
