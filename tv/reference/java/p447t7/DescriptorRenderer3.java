package p447t7;

import java.util.ArrayList;
import java.util.Set;
import p386n6._Arrays;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: t7.e, reason: use source file name */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum DescriptorRenderer3 {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set<DescriptorRenderer3> ALL;
    public static final Set<DescriptorRenderer3> ALL_EXCEPT_ANNOTATIONS;
    private final boolean includeByDefault;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: t7.e$a */
    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DescriptorRenderer3[] descriptorRenderer3ArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (DescriptorRenderer3 descriptorRenderer3 : descriptorRenderer3ArrValues) {
            if (descriptorRenderer3.includeByDefault) {
                arrayList.add(descriptorRenderer3);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = _Collections.m21910d1(arrayList);
        ALL = _Arrays.m22171G0(values());
    }

    DescriptorRenderer3(boolean z9) {
        this.includeByDefault = z9;
    }
}
