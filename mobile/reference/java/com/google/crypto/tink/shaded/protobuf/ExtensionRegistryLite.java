package com.google.crypto.tink.shaded.protobuf;

import androidx.core.internal.view.SupportMenu;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p, reason: use source file name */
/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtensionRegistryLite {

    /* JADX INFO: renamed from: b */
    public static boolean f26287b = true;

    /* JADX INFO: renamed from: c */
    public static volatile ExtensionRegistryLite f26288c;

    /* JADX INFO: renamed from: d */
    public static final ExtensionRegistryLite f26289d = new ExtensionRegistryLite(true);

    /* JADX INFO: renamed from: a */
    public final Map<a, GeneratedMessageLite.e<?, ?>> f26290a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p$a */
    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Object f26291a;

        /* JADX INFO: renamed from: b */
        public final int f26292b;

        public a(Object obj, int i10) {
            this.f26291a = obj;
            this.f26292b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26291a == aVar.f26291a && this.f26292b == aVar.f26292b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f26291a) * SupportMenu.USER_MASK) + this.f26292b;
        }
    }

    public ExtensionRegistryLite() {
        this.f26290a = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public static ExtensionRegistryLite m25671b() {
        ExtensionRegistryLite extensionRegistryLiteM25648a = f26288c;
        if (extensionRegistryLiteM25648a == null) {
            synchronized (ExtensionRegistryLite.class) {
                try {
                    extensionRegistryLiteM25648a = f26288c;
                    if (extensionRegistryLiteM25648a == null) {
                        extensionRegistryLiteM25648a = f26287b ? ExtensionRegistryFactory.m25648a() : f26289d;
                        f26288c = extensionRegistryLiteM25648a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return extensionRegistryLiteM25648a;
    }

    /* JADX INFO: renamed from: a */
    public <ContainingType extends MessageLite> GeneratedMessageLite.e<ContainingType, ?> m25672a(ContainingType containingtype, int i10) {
        return (GeneratedMessageLite.e) this.f26290a.get(new a(containingtype, i10));
    }

    public ExtensionRegistryLite(boolean z9) {
        this.f26290a = Collections.emptyMap();
    }
}
