package p444t4;

import java.util.List;
import p386n6._Collections;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t4.l, reason: use source file name */
/* JADX INFO: compiled from: IdGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0005*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lt4/l;", "", "<init>", "()V", "", "", "firstCustomId", "a", "(Ljava/util/List;I)I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IdGenerator3 {

    /* JADX INFO: renamed from: a */
    public static final IdGenerator3 f20774a = new IdGenerator3();

    /* JADX INFO: renamed from: a */
    public final int m24717a(List<Integer> list, int i9) {
        List listM21891Q0;
        if (list == null || (listM21891Q0 = _Collections.m21891Q0(list)) == null) {
            return i9;
        }
        Integer num = (Integer) _Collections.m21925o0(listM21891Q0);
        Object obj = null;
        if (num == null || num.intValue() != i9) {
            listM21891Q0 = null;
        }
        if (listM21891Q0 == null) {
            return i9;
        }
        int i10 = 0;
        for (Object obj2 : listM21891Q0) {
            Integer num2 = (Integer) (i10 == listM21891Q0.size() - 1 ? null : _Collections.m21913f0(listM21891Q0, i10 + 1));
            int iIntValue = ((Number) obj2).intValue();
            if (num2 == null || num2.intValue() - iIntValue > 1) {
                obj = obj2;
                break;
            }
            i10++;
        }
        Integer num3 = (Integer) obj;
        return num3 != null ? num3.intValue() + 1 : i9;
    }
}
