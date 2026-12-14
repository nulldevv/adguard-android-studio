package c3;

/** A typed slice of the length-prefixed payload returned by the JSON driver. */
public final class b {
    public final char a;
    public final char b;
    public final int c;
    public final int d;

    public b(char type, char subtype, int start, int end) {
        this.a = type;
        this.b = subtype;
        this.c = start;
        this.d = end;
    }

    public final char a() { return a; }
    public final char b() { return b; }
    public final int c() { return d; }
    public final int d() { return c; }

    static int length(String packed, int start, int colon) {
        int length = 0;
        for (int i = start; i < colon; i++) {
            length = length * 10 + (packed.charAt(i) - '0');
        }
        return length;
    }

    // A type can carry a second character for a packed object or an array element type.
    static b read(String packed, int offset) {
        int colon = packed.indexOf(':', offset);
        if (colon < 0) return null;
        int width = length(packed, offset, colon);
        char type = packed.charAt(colon + 1);
        char subtype = width > 1 ? packed.charAt(colon + 2) : 0;
        int sizeStart = colon + 1 + width;
        int sizeEnd = packed.indexOf(':', sizeStart);
        if (sizeEnd < 0) return null;
        int start = sizeEnd + 1;
        int end = start + length(packed, sizeStart, sizeEnd);
        return end > packed.length() ? null : new b(type, subtype, start, end);
    }
}
