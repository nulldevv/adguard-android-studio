package p049E8;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;

/* JADX INFO: renamed from: E8.t */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC0522t {
    IN("in"),
    OUT("out"),
    INV("");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String presentation;

    EnumC0522t(String str) {
        this.presentation = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.presentation;
    }
}
