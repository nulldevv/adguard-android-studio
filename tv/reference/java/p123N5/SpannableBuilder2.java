package p123N5;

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

/* JADX INFO: renamed from: N5.t, reason: use source file name */
/* JADX INFO: compiled from: SpannableBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class SpannableBuilder2 implements Appendable, CharSequence {

    /* JADX INFO: renamed from: e */
    public final StringBuilder f3876e;

    /* JADX INFO: renamed from: i */
    public final Deque<a> f3877i;

    /* JADX INFO: renamed from: N5.t$a */
    /* JADX INFO: compiled from: SpannableBuilder.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Object f3878a;

        /* JADX INFO: renamed from: b */
        public int f3879b;

        /* JADX INFO: renamed from: c */
        public int f3880c;

        /* JADX INFO: renamed from: d */
        public final int f3881d;

        public a(@NonNull Object obj, int i9, int i10, int i11) {
            this.f3878a = obj;
            this.f3879b = i9;
            this.f3880c = i10;
            this.f3881d = i11;
        }
    }

    /* JADX INFO: renamed from: N5.t$b */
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
    public static boolean m4648g(int i9, int i10, int i11) {
        return i11 > i10 && i10 >= 0 && i11 <= i9;
    }

    /* JADX INFO: renamed from: j */
    public static void m4649j(@NonNull SpannableBuilder2 spannableBuilder2, @Nullable Object obj, int i9, int i10) {
        if (obj == null || !m4648g(spannableBuilder2.length(), i9, i10)) {
            return;
        }
        m4650k(spannableBuilder2, obj, i9, i10);
    }

    /* JADX INFO: renamed from: k */
    public static void m4650k(@NonNull SpannableBuilder2 spannableBuilder2, @Nullable Object obj, int i9, int i10) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                spannableBuilder2.m4658i(obj, i9, i10, 33);
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                m4650k(spannableBuilder2, obj2, i9, i10);
            }
        }
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(char c9) {
        this.f3876e.append(c9);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(@NonNull CharSequence charSequence) {
        m4655e(length(), charSequence);
        this.f3876e.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SpannableBuilder2 append(CharSequence charSequence, int i9, int i10) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i9, i10);
        m4655e(length(), charSequenceSubSequence);
        this.f3876e.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i9) {
        return this.f3876e.charAt(i9);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public SpannableBuilder2 m4654d(@NonNull String str) {
        this.f3876e.append(str);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m4655e(int i9, @Nullable CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z9 = spanned instanceof b;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                if (!z9) {
                    for (int i10 = 0; i10 < length; i10++) {
                        Object obj = spans[i10];
                        m4658i(obj, spanned.getSpanStart(obj) + i9, spanned.getSpanEnd(obj) + i9, spanned.getSpanFlags(obj));
                    }
                    return;
                }
                for (int i11 = length - 1; i11 >= 0; i11--) {
                    Object obj2 = spans[i11];
                    m4658i(obj2, spanned.getSpanStart(obj2) + i9, spanned.getSpanEnd(obj2) + i9, spanned.getSpanFlags(obj2));
                }
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public List<a> m4656f(int i9, int i10) {
        int i11;
        int length = length();
        if (!m4648g(length, i9, i10)) {
            return Collections.emptyList();
        }
        if (i9 == 0 && length == i10) {
            ArrayList arrayList = new ArrayList(this.f3877i);
            Collections.reverse(arrayList);
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(0);
        Iterator<a> itDescendingIterator = this.f3877i.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            int i12 = next.f3879b;
            if ((i12 >= i9 && i12 < i10) || (((i11 = next.f3880c) <= i10 && i11 > i9) || (i12 < i9 && i11 > i10))) {
                arrayList2.add(next);
            }
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public char m4657h() {
        return this.f3876e.charAt(length() - 1);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public SpannableBuilder2 m4658i(@NonNull Object obj, int i9, int i10, int i11) {
        this.f3877i.push(new a(obj, i9, i10, i11));
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public SpannableStringBuilder m4659l() {
        b bVar = new b(this.f3876e);
        for (a aVar : this.f3877i) {
            bVar.setSpan(aVar.f3878a, aVar.f3879b, aVar.f3880c, aVar.f3881d);
        }
        return bVar;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f3876e.length();
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i9, int i10) {
        List<a> listM4656f = m4656f(i9, i10);
        if (listM4656f.isEmpty()) {
            return this.f3876e.subSequence(i9, i10);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f3876e.subSequence(i9, i10));
        int length = spannableStringBuilder.length();
        for (a aVar : listM4656f) {
            int iMax = Math.max(0, aVar.f3879b - i9);
            spannableStringBuilder.setSpan(aVar.f3878a, iMax, Math.min(length, (aVar.f3880c - aVar.f3879b) + iMax), aVar.f3881d);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    @NonNull
    public String toString() {
        return this.f3876e.toString();
    }

    public SpannableBuilder2(@NonNull CharSequence charSequence) {
        this.f3877i = new ArrayDeque(8);
        this.f3876e = new StringBuilder(charSequence);
        m4655e(0, charSequence);
    }
}
