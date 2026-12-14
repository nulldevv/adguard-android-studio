package R6;

/** ScopesHolderForClass.kt */
public final class Z$a {
    public Z$a() {}

    public Z$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final R6.Z a(R6.e classDescriptor, H7.n storageManager, J7.g kotlinTypeRefinerForOwnerModule, kotlin.jvm.functions.Function1 scopeFactory) {
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefinerForOwnerModule, "kotlinTypeRefinerForOwnerModule");
        kotlin.jvm.internal.p.f((Object) scopeFactory, "scopeFactory");
        R6.Z item = new R6.Z(classDescriptor, storageManager, scopeFactory, kotlinTypeRefinerForOwnerModule, (kotlin.jvm.internal.h) null);
        return item;
    }
}
