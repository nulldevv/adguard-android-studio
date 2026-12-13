package p118L7;

import java.util.Collection;
import p009A8.KotlinType2;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p334f7.Collections4;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L7.a, reason: use source file name */
/* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface AdditionalClassPartsProvider {

    /* JADX INFO: renamed from: L7.a$a */
    /* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
    public static final class a implements AdditionalClassPartsProvider {

        /* JADX INFO: renamed from: a */
        public static final a f6685a = new a();

        @Override // p118L7.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: a */
        public Collection<KotlinType2> mo6433a(ClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            return Collections4.m28624m();
        }

        @Override // p118L7.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: b */
        public Collection<SimpleFunctionDescriptor> mo6434b(Name2 name, ClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            return Collections4.m28624m();
        }

        @Override // p118L7.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: c */
        public Collection<ClassConstructorDescriptor> mo6435c(ClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            return Collections4.m28624m();
        }

        @Override // p118L7.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: e */
        public Collection<Name2> mo6437e(ClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
            return Collections4.m28624m();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<KotlinType2> mo6433a(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: b */
    Collection<SimpleFunctionDescriptor> mo6434b(Name2 name2, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: c */
    Collection<ClassConstructorDescriptor> mo6435c(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    Collection<Name2> mo6437e(ClassDescriptor classDescriptor);
}
