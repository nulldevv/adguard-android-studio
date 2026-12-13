package p419n4;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n4.a, reason: use source file name */
/* JADX INFO: compiled from: Adaptation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Ln4/a;", "", "Ln4/g;", "adapterFactory", "<init>", "(Ln4/g;)V", "Ln4/b;", "b", "()Ln4/b;", "a", "Ln4/g;", "c", "()Ln4/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class Adaptation {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f37560c = LoggerFactory.f756a.m1215b(Reflection.m34216b(Adaptation.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9676g adapterFactory;

    public Adaptation(InterfaceC9676g adapterFactory) {
        Intrinsics3.m34267g(adapterFactory, "adapterFactory");
        this.adapterFactory = adapterFactory;
    }

    /* JADX INFO: renamed from: a */
    public AdaptationResult mo16a() {
        return AdaptationResult.b.f37563a;
    }

    /* JADX INFO: renamed from: b */
    public final AdaptationResult m35385b() {
        AdaptationResult.b bVar = AdaptationResult.b.f37563a;
        Logger2 logger2 = f37560c;
        try {
            return mo16a();
        } catch (Throwable th) {
            logger2.error("Adaptation has crashed and can't be applied", th);
            return bVar;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC9676g getAdapterFactory() {
        return this.adapterFactory;
    }
}
