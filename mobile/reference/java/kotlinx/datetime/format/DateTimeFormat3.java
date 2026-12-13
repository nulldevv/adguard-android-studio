package kotlinx.datetime.format;

import java.util.List;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFormatKt, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001e\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0080\b¢\u0006\u0004\b\b\u0010\t\"1\u0010\u0011\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lkotlinx/datetime/format/Padding;", "", "toKotlinCode", "(Lkotlinx/datetime/format/Padding;)Ljava/lang/String;", "", "width", "minDigits", "(Lkotlinx/datetime/format/Padding;I)I", "spaces", "(Lkotlinx/datetime/format/Padding;I)Ljava/lang/Integer;", "", "Le7/n;", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "allFormatConstants$delegate", "Le7/g;", "getAllFormatConstants", "()Ljava/util/List;", "allFormatConstants", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DateTimeFormat3 {
    private static final Lazy5 allFormatConstants$delegate = LazyJVM.m27662b(DateTimeFormat4.INSTANCE);

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeFormatKt$WhenMappings */
    /* JADX INFO: compiled from: DateTimeFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DateTimeFormat5.values().length];
            try {
                iArr[DateTimeFormat5.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DateTimeFormat5.ZERO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DateTimeFormat5.SPACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Tuples<String, CachedFormatStructure<?>>> getAllFormatConstants() {
        return (List) allFormatConstants$delegate.getValue();
    }

    public static final int minDigits(DateTimeFormat5 dateTimeFormat5, int i10) {
        Intrinsics3.m34267g(dateTimeFormat5, "<this>");
        if (dateTimeFormat5 == DateTimeFormat5.ZERO) {
            return i10;
        }
        return 1;
    }

    public static final Integer spaces(DateTimeFormat5 dateTimeFormat5, int i10) {
        Intrinsics3.m34267g(dateTimeFormat5, "<this>");
        if (dateTimeFormat5 == DateTimeFormat5.SPACE) {
            return Integer.valueOf(i10);
        }
        return null;
    }

    public static final String toKotlinCode(DateTimeFormat5 dateTimeFormat5) {
        Intrinsics3.m34267g(dateTimeFormat5, "<this>");
        int i10 = WhenMappings.$EnumSwitchMapping$0[dateTimeFormat5.ordinal()];
        if (i10 == 1) {
            return "Padding.NONE";
        }
        if (i10 == 2) {
            return "Padding.ZERO";
        }
        if (i10 == 3) {
            return "Padding.SPACE";
        }
        throw new NoWhenBranchMatchedException();
    }
}
