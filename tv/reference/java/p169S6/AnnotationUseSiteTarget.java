package p169S6;

import p152Q7.capitalizeDecapitalize;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: S6.e, reason: use source file name */
/* JADX INFO: compiled from: AnnotationUseSiteTarget.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum AnnotationUseSiteTarget {
    FIELD(null, 1, null),
    FILE(null, 1, null),
    PROPERTY(null, 1, null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null, 1, null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final String renderName;

    AnnotationUseSiteTarget(String str) {
        this.renderName = str == null ? capitalizeDecapitalize.m5631f(name()) : str;
    }

    public final String getRenderName() {
        return this.renderName;
    }

    /* synthetic */ AnnotationUseSiteTarget(String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : str);
    }
}
