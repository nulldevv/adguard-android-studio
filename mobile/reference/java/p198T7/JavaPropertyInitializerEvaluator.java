package p198T7;

import p098J7.PropertyDescriptor2;
import p258Z7.InterfaceC2688n;
import p434o8.AbstractC9874g;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T7.f, reason: use source file name */
/* JADX INFO: compiled from: JavaPropertyInitializerEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaPropertyInitializerEvaluator {

    /* JADX INFO: renamed from: T7.f$a */
    /* JADX INFO: compiled from: JavaPropertyInitializerEvaluator.kt */
    public static final class a implements JavaPropertyInitializerEvaluator {

        /* JADX INFO: renamed from: a */
        public static final a f10142a = new a();

        @Override // p198T7.JavaPropertyInitializerEvaluator
        /* JADX INFO: renamed from: a */
        public AbstractC9874g<?> mo11652a(InterfaceC2688n field, PropertyDescriptor2 descriptor) {
            Intrinsics3.m34267g(field, "field");
            Intrinsics3.m34267g(descriptor, "descriptor");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    AbstractC9874g<?> mo11652a(InterfaceC2688n interfaceC2688n, PropertyDescriptor2 propertyDescriptor2);
}
