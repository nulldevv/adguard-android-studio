package p530x5;

import java.util.List;
import p334f7._Collections;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x5.l, reason: use source file name */
/* JADX INFO: compiled from: IdGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0005*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lx5/l;", "", "<init>", "()V", "", "", "firstCustomId", "a", "(Ljava/util/List;I)I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IdGenerator3 {

    /* JADX INFO: renamed from: a */
    public static final IdGenerator3 f41768a = new IdGenerator3();

    /* JADX INFO: renamed from: a */
    public final int m39893a(List<Integer> list, int i10) {
        List listM28183Q0;
        if (list == null || (listM28183Q0 = _Collections.m28183Q0(list)) == null) {
            return i10;
        }
        Integer num = (Integer) _Collections.m28216n0(listM28183Q0);
        Object obj = null;
        if (num == null || num.intValue() != i10) {
            listM28183Q0 = null;
        }
        if (listM28183Q0 == null) {
            return i10;
        }
        int i11 = 0;
        for (Object obj2 : listM28183Q0) {
            Integer num2 = (Integer) (i11 == listM28183Q0.size() - 1 ? null : _Collections.m28205f0(listM28183Q0, i11 + 1));
            int iIntValue = ((Number) obj2).intValue();
            if (num2 == null || num2.intValue() - iIntValue > 1) {
                obj = obj2;
                break;
            }
            i11++;
        }
        Integer num3 = (Integer) obj;
        return num3 != null ? num3.intValue() + 1 : i10;
    }
}
