package V7;

/** StringNumberConversionsJVM.kt */
public final class n {
    public static final V7.n a;
    public static final V7.k b;

    static {
        V7.n item = new V7.n();
        a = item;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[eE][+-]?");
        stringBuilder.append("(\\p{Digit}+)");
        String text = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("(0[xX]");
        stringBuilder2.append("(\\p{XDigit}+)");
        stringBuilder2.append("(\\.)?)|(0[xX]");
        stringBuilder2.append("(\\p{XDigit}+)");
        stringBuilder2.append("?(\\.)");
        stringBuilder2.append("(\\p{XDigit}+)");
        stringBuilder2.append((char) 41);
        String text2 = stringBuilder2.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append((char) 40);
        stringBuilder3.append("(\\p{Digit}+)");
        stringBuilder3.append("(\\.)?(");
        stringBuilder3.append("(\\p{Digit}+)");
        stringBuilder3.append("?)(");
        stringBuilder3.append(text);
        stringBuilder3.append(")?)|(\\.(");
        stringBuilder3.append("(\\p{Digit}+)");
        stringBuilder3.append(")(");
        stringBuilder3.append(text);
        stringBuilder3.append(")?)|((");
        stringBuilder3.append(text2);
        stringBuilder3.append(")[pP][+-]?");
        stringBuilder3.append("(\\p{Digit}+)");
        stringBuilder3.append((char) 41);
        String text3 = stringBuilder3.toString();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("[\\x00-\\x20]*[+-]?(NaN|Infinity|((");
        stringBuilder4.append(text3);
        stringBuilder4.append(")[fFdD]?))[\\x00-\\x20]*");
        String text4 = stringBuilder4.toString();
        V7.k item2 = new V7.k(text4);
        b = item2;
    }

    public n() {}
}
