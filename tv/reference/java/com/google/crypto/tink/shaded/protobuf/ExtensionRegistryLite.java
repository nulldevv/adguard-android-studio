package com.google.crypto.tink.shaded.protobuf;

import androidx.core.internal.view.SupportMenu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b */
    public static boolean f11900b = true;

    /* JADX INFO: renamed from: c */
    public static volatile ExtensionRegistryLite f11901c;

    /* JADX INFO: renamed from: d */
    public static final ExtensionRegistryLite f11902d = new ExtensionRegistryLite(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, GeneratedMessageLite.e<?, ?>> f11903a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f11904a;

        /* JADX INFO: renamed from: b */
        public final int f11905b;

        public a(Object obj, int i9) {
            this.f11904a = obj;
            this.f11905b = i9;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11904a == aVar.f11904a && this.f11905b == aVar.f11905b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f11904a) * SupportMenu.USER_MASK) + this.f11905b;
        }
    }

    public ExtensionRegistryLite() {
        this.f11903a = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionRegistryLite m13692b() {
        ExtensionRegistryLite extensionRegistryLiteM13669a = f11901c;
        if (extensionRegistryLiteM13669a == null) {
            synchronized (ExtensionRegistryLite.class) {
                try {
                    extensionRegistryLiteM13669a = f11901c;
                    if (extensionRegistryLiteM13669a == null) {
                        extensionRegistryLiteM13669a = f11900b ? ExtensionRegistryFactory.m13669a() : f11902d;
                        f11901c = extensionRegistryLiteM13669a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return extensionRegistryLiteM13669a;
    }

    /* JADX INFO: renamed from: a */
    public <ContainingType extends MessageLite> GeneratedMessageLite.e<ContainingType, ?> m13693a(ContainingType containingtype, int i9) {
        return (GeneratedMessageLite.e) this.f11903a.get(new a(containingtype, i9));
    }

    public ExtensionRegistryLite(boolean z9) {
        this.f11903a = Collections.emptyMap();
    }
}
