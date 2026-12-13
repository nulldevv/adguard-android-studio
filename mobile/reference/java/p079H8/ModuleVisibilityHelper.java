package p079H8;

import p098J7.DeclarationDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.l, reason: use source file name */
/* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ModuleVisibilityHelper {

    /* JADX INFO: renamed from: H8.l$a */
    /* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
    public static final class a implements ModuleVisibilityHelper {

        /* JADX INFO: renamed from: a */
        public static final a f3304a = new a();

        @Override // p079H8.ModuleVisibilityHelper
        /* JADX INFO: renamed from: a */
        public boolean mo4485a(DeclarationDescriptor what, DeclarationDescriptor from) {
            Intrinsics3.m34267g(what, "what");
            Intrinsics3.m34267g(from, "from");
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo4485a(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2);
}
