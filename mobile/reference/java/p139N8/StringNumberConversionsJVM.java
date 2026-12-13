package p139N8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: N8.n, reason: use source file name */
/* JADX INFO: compiled from: StringNumberConversionsJVM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"LN8/n;", "", "<init>", "()V", "LN8/k;", "b", "LN8/k;", "value", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StringNumberConversionsJVM {

    /* JADX INFO: renamed from: a */
    public static final StringNumberConversionsJVM f7625a = new StringNumberConversionsJVM();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Regex4 value;

    static {
        String str = "[eE][+-]?(\\p{Digit}+)";
        value = new Regex4("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + (CoreConstants.LEFT_PARENTHESIS_CHAR + "(\\p{Digit}+)(\\.)?((\\p{Digit}+)?)(" + str + ")?)|(\\.((\\p{Digit}+))(" + str + ")?)|((" + ("(0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)" + CoreConstants.RIGHT_PARENTHESIS_CHAR) + ")[pP][+-]?(\\p{Digit}+)" + CoreConstants.RIGHT_PARENTHESIS_CHAR) + ")[fFdD]?))[\\x00-\\x20]*");
    }
}
