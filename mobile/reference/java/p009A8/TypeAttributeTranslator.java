package p009A8;

import p098J7.DeclarationDescriptor;
import p108K7.Annotations3;

/* JADX INFO: renamed from: A8.c0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeAttributeTranslator {

    /* JADX INFO: renamed from: A8.c0$a */
    /* JADX INFO: compiled from: TypeAttributeTranslator.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ TypeAttributes2 m397a(TypeAttributeTranslator typeAttributeTranslator, Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i10 & 2) != 0) {
                typeConstructor = null;
            }
            if ((i10 & 4) != 0) {
                declarationDescriptor = null;
            }
            return typeAttributeTranslator.mo396a(annotations3, typeConstructor, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: a */
    TypeAttributes2 mo396a(Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor);
}
