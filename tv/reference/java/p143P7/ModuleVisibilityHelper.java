package p143P7;

import p160R6.DeclarationDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.l, reason: use source file name */
/* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ModuleVisibilityHelper {

    /* JADX INFO: renamed from: P7.l$a */
    /* JADX INFO: compiled from: ModuleVisibilityHelper.kt */
    public static final class a implements ModuleVisibilityHelper {

        /* JADX INFO: renamed from: a */
        public static final a f4502a = new a();

        @Override // p143P7.ModuleVisibilityHelper
        /* JADX INFO: renamed from: a */
        public boolean mo5282a(DeclarationDescriptor what, DeclarationDescriptor from) {
            Intrinsics.m19859f(what, "what");
            Intrinsics.m19859f(from, "from");
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo5282a(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2);
}
