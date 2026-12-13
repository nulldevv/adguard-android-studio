package kotlinx.datetime.internal.format;

import java.util.Iterator;
import java.util.List;
import p386n6.CollectionsJVM;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0002¨\u0006\u0006"}, m19802d2 = {"basicFormats", "", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "T", "format", "Lkotlinx/datetime/internal/format/FormatStructure;", "kotlinx-datetime"}, m19803k = 2, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class FormatStructureKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<FieldFormatDirective<T>> basicFormats(FormatStructure<? super T> formatStructure) {
        List listM22315c = CollectionsJVM.m22315c();
        basicFormats$lambda$2$rec(listM22315c, formatStructure);
        return CollectionsJVM.m22313a(listM22315c);
    }

    private static final <T> void basicFormats$lambda$2$rec(List<FieldFormatDirective<T>> list, FormatStructure<? super T> formatStructure) {
        if (formatStructure instanceof BasicFormatStructure) {
            list.add(((BasicFormatStructure) formatStructure).getDirective());
            return;
        }
        if (formatStructure instanceof ConcatenatedFormatStructure) {
            Iterator<T> it = ((ConcatenatedFormatStructure) formatStructure).getFormats().iterator();
            while (it.hasNext()) {
                basicFormats$lambda$2$rec(list, (NonConcatenatedFormatStructure) it.next());
            }
            return;
        }
        if (formatStructure instanceof ConstantFormatStructure) {
            return;
        }
        if (formatStructure instanceof SignedFormatStructure) {
            basicFormats$lambda$2$rec(list, ((SignedFormatStructure) formatStructure).getFormat());
            return;
        }
        if (!(formatStructure instanceof AlternativesParsing)) {
            if (formatStructure instanceof OptionalFormatStructure) {
                basicFormats$lambda$2$rec(list, ((OptionalFormatStructure) formatStructure).getFormat());
            }
        } else {
            AlternativesParsing alternativesParsing = (AlternativesParsing) formatStructure;
            basicFormats$lambda$2$rec(list, alternativesParsing.getMainFormat());
            Iterator<T> it2 = alternativesParsing.getFormats().iterator();
            while (it2.hasNext()) {
                basicFormats$lambda$2$rec(list, (FormatStructure) it2.next());
            }
        }
    }
}
