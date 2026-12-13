package p011B0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p419n4.Adaptation;
import p419n4.AdaptationResult;
import p419n4.InterfaceC9676g;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B0.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation_N94.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LB0/a;", "Ln4/a;", "Ln4/g;", "adapterFactory", "<init>", "(Ln4/g;)V", "Ln4/b;", "a", "()Ln4/b;", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Adaptation_N94 extends Adaptation {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f444e = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation_N94.class));

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Adaptation_N94(InterfaceC9676g adapterFactory) {
        super(adapterFactory);
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
    }

    @Override // p419n4.Adaptation
    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        Logger2 logger2 = f444e;
        logger2.info("Applying adaptation N94: cleanup legacy hprof dump directory");
        InterfaceC9494c interfaceC9494cMo9079d = getAdapterFactory().mo9079d();
        InterfaceC9496e interfaceC9496eMo34367b = interfaceC9494cMo9079d.getVirtualRootDir().mo34367b("dump");
        if (!interfaceC9494cMo9079d.mo9418o(interfaceC9496eMo34367b)) {
            logger2.info("Legacy dump directory does not exist, nothing to clean up");
            return AdaptationResult.a.f37562a;
        }
        try {
            interfaceC9494cMo9079d.mo9416m(interfaceC9496eMo34367b);
            logger2.info("Successfully removed legacy dump directory: " + interfaceC9496eMo34367b.mo34366a());
            return AdaptationResult.a.f37562a;
        } catch (Exception e10) {
            f444e.warn("Failed to remove legacy dump directory", e10);
            return new AdaptationResult.c("Failed to remove legacy dump directory: " + e10.getMessage());
        }
    }
}
