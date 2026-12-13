package p160R6;

import ch.qos.logback.core.joran.action.Action;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;

/* JADX INFO: renamed from: R6.f, reason: use source file name */
/* JADX INFO: compiled from: ClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum ClassKind {
    CLASS(Action.CLASS_ATTRIBUTE),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final String codeRepresentation;

    ClassKind(String str) {
        this.codeRepresentation = str;
    }

    public final boolean isSingleton() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
