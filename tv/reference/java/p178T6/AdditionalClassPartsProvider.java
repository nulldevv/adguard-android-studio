package p178T6;

import java.util.Collection;
import p080I7.KotlinType2;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p386n6.Collections5;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T6.a, reason: use source file name */
/* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface AdditionalClassPartsProvider {

    /* JADX INFO: renamed from: T6.a$a */
    /* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
    public static final class a implements AdditionalClassPartsProvider {

        /* JADX INFO: renamed from: a */
        public static final a f5510a = new a();

        @Override // p178T6.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: a */
        public Collection<ClassConstructorDescriptor> mo5584a(ClassDescriptor classDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            return Collections5.m22325m();
        }

        @Override // p178T6.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: b */
        public Collection<KotlinType2> mo5585b(ClassDescriptor classDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            return Collections5.m22325m();
        }

        @Override // p178T6.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: d */
        public Collection<SimpleFunctionDescriptor> mo5587d(Name2 name, ClassDescriptor classDescriptor) {
            Intrinsics.m19859f(name, "name");
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            return Collections5.m22325m();
        }

        @Override // p178T6.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: e */
        public Collection<Name2> mo5588e(ClassDescriptor classDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
            return Collections5.m22325m();
        }
    }

    /* JADX INFO: renamed from: a */
    Collection<ClassConstructorDescriptor> mo5584a(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: b */
    Collection<KotlinType2> mo5585b(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: d */
    Collection<SimpleFunctionDescriptor> mo5587d(Name2 name2, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    Collection<Name2> mo5588e(ClassDescriptor classDescriptor);
}
