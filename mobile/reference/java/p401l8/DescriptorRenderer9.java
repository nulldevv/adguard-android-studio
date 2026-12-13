package p401l8;

import p139N8.StringsJVM;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l8.m, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorRenderer9 {
    PLAIN { // from class: l8.m.b
        @Override // p401l8.DescriptorRenderer9
        public String escape(String string) {
            Intrinsics3.m34267g(string, "string");
            return string;
        }
    },
    HTML { // from class: l8.m.a
        @Override // p401l8.DescriptorRenderer9
        public String escape(String string) {
            Intrinsics3.m34267g(string, "string");
            return StringsJVM.m8982E(StringsJVM.m8982E(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* synthetic */ DescriptorRenderer9(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String escape(String str);
}
