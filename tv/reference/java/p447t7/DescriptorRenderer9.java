package p447t7;

import p197V7.StringsJVM;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t7.m, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorRenderer9 {
    PLAIN { // from class: t7.m.b
        @Override // p447t7.DescriptorRenderer9
        public String escape(String string) {
            Intrinsics.m19859f(string, "string");
            return string;
        }
    },
    HTML { // from class: t7.m.a
        @Override // p447t7.DescriptorRenderer9
        public String escape(String string) {
            Intrinsics.m19859f(string, "string");
            return StringsJVM.m7128E(StringsJVM.m7128E(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* synthetic */ DescriptorRenderer9(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String escape(String str);
}
