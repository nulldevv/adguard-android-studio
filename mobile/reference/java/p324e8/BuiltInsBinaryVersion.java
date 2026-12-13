package p324e8;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p334f7.Iterables2;
import p334f7.PrimitiveIterators;
import p334f7._Collections;
import p335f8.BinaryVersion;
import p552z7.PrimitiveRanges2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e8.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInsBinaryVersion extends BinaryVersion {

    /* JADX INFO: renamed from: g */
    public static final a f31274g = new a(null);

    /* JADX INFO: renamed from: h */
    public static final BuiltInsBinaryVersion f31275h = new BuiltInsBinaryVersion(1, 0, 7);

    /* JADX INFO: renamed from: i */
    public static final BuiltInsBinaryVersion f31276i = new BuiltInsBinaryVersion(new int[0]);

    /* JADX INFO: renamed from: e8.a$a */
    /* JADX INFO: compiled from: BuiltInsBinaryVersion.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsBinaryVersion m27736a(InputStream stream) {
            Intrinsics3.m34267g(stream, "stream");
            DataInputStream dataInputStream = new DataInputStream(stream);
            PrimitiveRanges2 primitiveRanges2 = new PrimitiveRanges2(1, dataInputStream.readInt());
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(primitiveRanges2, 10));
            Iterator<Integer> it = primitiveRanges2.iterator();
            while (it.hasNext()) {
                ((PrimitiveIterators) it).nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
            int[] iArrM28192Y0 = _Collections.m28192Y0(arrayList);
            return new BuiltInsBinaryVersion(Arrays.copyOf(iArrM28192Y0, iArrM28192Y0.length));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuiltInsBinaryVersion(int... numbers) {
        super(Arrays.copyOf(numbers, numbers.length));
        Intrinsics3.m34267g(numbers, "numbers");
    }

    /* JADX INFO: renamed from: h */
    public boolean m27735h() {
        return m28667f(f31275h);
    }
}
