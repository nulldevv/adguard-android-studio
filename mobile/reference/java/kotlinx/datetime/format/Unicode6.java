package kotlinx.datetime.format;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.datetime.format.UnknownUnicodeDirective, reason: use source file name */
/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lkotlinx/datetime/format/UnknownUnicodeDirective;", "Lkotlinx/datetime/format/UnicodeFormat$Directive;", "formatLetter", "", "formatLength", "", "(CI)V", "getFormatLength", "()I", "getFormatLetter", "()C", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class Unicode6 extends Unicode2.Directive {
    private final int formatLength;
    private final char formatLetter;

    public Unicode6(char c10, int i10) {
        super(null);
        this.formatLetter = c10;
        this.formatLength = i10;
    }

    @Override // kotlinx.datetime.format.Unicode2.Directive
    public int getFormatLength() {
        return this.formatLength;
    }

    @Override // kotlinx.datetime.format.Unicode2.Directive
    public char getFormatLetter() {
        return this.formatLetter;
    }
}
