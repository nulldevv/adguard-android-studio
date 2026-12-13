package p057F6;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: F6.t, reason: use source file name */
/* JADX INFO: compiled from: SpannableBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class SpannableBuilder2 implements Appendable, CharSequence {

    /* JADX INFO: renamed from: e */
    public final StringBuilder f2136e;

    /* JADX INFO: renamed from: i */
    public final Deque<a> f2137i;

    /* JADX INFO: renamed from: F6.t$a */
    /* JADX INFO: compiled from: SpannableBuilder.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Object f2138a;

        /* JADX INFO: renamed from: b */
        public int f2139b;

        /* JADX INFO: renamed from: c */
        public int f2140c;

        /* JADX INFO: renamed from: d */
        public final int f2141d;

        public a(@NonNull Object obj, int i10, int i11, int i12) {
            this.f2138a = obj;
            this.f2139b = i10;
            this.f2140c = i11;
            this.f2141d = i12;
        }
    }

    /* JADX INFO: renamed from: F6.t$b */
    /* JADX INFO: compiled from: SpannableBuilder.java */
    public static class b extends SpannableStringBuilder {
        public b(CharSequence charSequence) {
            super(charSequence);
        }
    }

    public SpannableBuilder2() {
        this("");
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: g */
    public static boolean m3277g(int i10, int i11, int i12) {
        return i12 > i11 && i11 >= 0 && i12 <= i10;
    }

    /* JADX INFO: renamed from: j */
    public static void m3278j(@NonNull SpannableBuilder2 spannableBuilder2, @Nullable Object obj, int i10, int i11) {
        if (obj == null || !m3277g(spannableBuilder2.length(), i10, i11)) {
            return;
        }
        m3279k(spannableBuilder2, obj, i10, i11);
    }

    /* JADX INFO: renamed from: k */
    public static void m3279k(@NonNull SpannableBuilder2 spannableBuilder2, @Nullable Object obj, int i10, int i11) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                spannableBuilder2.m3287i(obj, i10, i11, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                m3279k(spannableBuilder2, obj2, i10, i11);
            }
        }
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(char c10) {
        this.f2136e.append(c10);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(@NonNull CharSequence charSequence) {
        m3284e(length(), charSequence);
        this.f2136e.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(CharSequence charSequence, int i10, int i11) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
        m3284e(length(), charSequenceSubSequence);
        this.f2136e.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f2136e.charAt(i10);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public SpannableBuilder2 m3283d(@NonNull String str) {
        this.f2136e.append(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m3284e(int i10, @Nullable CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z9 = spanned instanceof b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z9) {
                    for (int i11 = 0; i11 < length; i11++) {
                        Object obj = spans[i11];
                        m3287i(obj, spanned.getSpanStart(obj) + i10, spanned.getSpanEnd(obj) + i10, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i12 = length - 1; i12 >= 0; i12--) {
                    Object obj2 = spans[i12];
                    m3287i(obj2, spanned.getSpanStart(obj2) + i10, spanned.getSpanEnd(obj2) + i10, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public List<a> m3285f(int i10, int i11) {
        int i12;
        int length = length();
        if (!m3277g(length, i10, i11)) {
            return Collections.emptyList();
        }
        if (i10 == 0 && length == i11) {
            ArrayList arrayList = new ArrayList(this.f2137i);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator<a> itDescendingIterator = this.f2137i.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            int i13 = next.f2139b;
            if ((i13 >= i10 && i13 < i11) || (((i12 = next.f2140c) <= i11 && i12 > i10) || (i13 < i10 && i12 > i11))) {
                arrayList2.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public char m3286h() {
        return this.f2136e.charAt(length() - 1);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public SpannableBuilder2 m3287i(@NonNull Object obj, int i10, int i11, int i12) {
        this.f2137i.push(new a(obj, i10, i11, i12));
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public SpannableStringBuilder m3288l() {
        b bVar = new b(this.f2136e);
        for (a aVar : this.f2137i) {
            bVar.setSpan(aVar.f2138a, aVar.f2139b, aVar.f2140c, aVar.f2141d);
        }
        return bVar;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f2136e.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        List<a> listM3285f = m3285f(i10, i11);
        if (listM3285f.isEmpty()) {
            return this.f2136e.subSequence(i10, i11);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f2136e.subSequence(i10, i11));
        int length = spannableStringBuilder.length();
        for (a aVar : listM3285f) {
            int iMax = Math.max(0, aVar.f2139b - i10);
            spannableStringBuilder.setSpan(aVar.f2138a, iMax, Math.min(length, (aVar.f2140c - aVar.f2139b) + iMax), aVar.f2141d);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f2136e.toString();
    }

    public SpannableBuilder2(@NonNull CharSequence charSequence) {
        this.f2137i = new ArrayDeque(8);
        this.f2136e = new StringBuilder(charSequence);
        m3284e(0, charSequence);
    }
}
