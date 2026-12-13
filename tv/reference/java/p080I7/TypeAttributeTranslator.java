package p080I7;

import p160R6.DeclarationDescriptor;
import p169S6.Annotations3;

/* JADX INFO: renamed from: I7.c0, reason: use source file name */
/* JADX INFO: compiled from: TypeAttributeTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface TypeAttributeTranslator {

    /* JADX INFO: renamed from: I7.c0$a */
    /* JADX INFO: compiled from: TypeAttributeTranslator.kt */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ TypeAttributes2 m2626a(TypeAttributeTranslator typeAttributeTranslator, Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i9 & 2) != 0) {
                typeConstructor = null;
            }
            if ((i9 & 4) != 0) {
                declarationDescriptor = null;
            }
            return typeAttributeTranslator.mo2625a(annotations3, typeConstructor, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: a */
    TypeAttributes2 mo2625a(Annotations3 annotations3, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor);
}
