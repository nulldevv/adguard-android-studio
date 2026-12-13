package p413q3;

import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q3.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lq3/a;", "", "Lq3/g;", "adapterFactory", "<init>", "(Lq3/g;)V", "Lq3/b;", "b", "()Lq3/b;", "a", "Lq3/g;", "c", "()Lq3/g;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Adaptation {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f19658c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Adaptation.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6946g adapterFactory;

    public Adaptation(InterfaceC6946g adapterFactory) {
        Intrinsics.m19859f(adapterFactory, "adapterFactory");
        this.adapterFactory = adapterFactory;
    }

    /* JADX INFO: renamed from: a */
    public AdaptationResult mo60a() {
        return AdaptationResult.b.f19661a;
    }

    /* JADX INFO: renamed from: b */
    public final AdaptationResult m23353b() {
        AdaptationResult.b bVar = AdaptationResult.b.f19661a;
        Logger2 logger2 = f19658c;
        try {
            return mo60a();
        } catch (Throwable th) {
            logger2.error("Adaptation has crashed and can't be applied", th);
            return bVar;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC6946g getAdapterFactory() {
        return this.adapterFactory;
    }
}
