package C8;

import A8.G;
import A8.O;
import A8.d0;
import A8.h0;
import A8.w0;
import B8.g;
import f7.q;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.L;
import kotlin.jvm.internal.p;

/** ErrorType.kt */
public final class h extends O {
    public final h0 i;
    public final t8.h j;
    public final j k;
    public final List l;
    public final boolean m;
    public final String[] n;
    public final String o;

    public h(h0 constructor, t8.h memberScope, j kind, List arguments, boolean flag, String... formatParams) {
        p.g(constructor, "constructor");
        p.g(memberScope, "memberScope");
        p.g(kind, "kind");
        p.g(arguments, "arguments");
        p.g(formatParams, "formatParams");
        this.i = constructor;
        this.j = memberScope;
        this.k = kind;
        this.l = arguments;
        this.m = flag;
        this.n = formatParams;
        L value = L.a;
        String debugMessage = kind.getDebugMessage();
        Object[] items = Arrays.copyOf((Object[])formatParams, formatParams.length);
        String text = String.format(debugMessage, Arrays.copyOf(items, items.length));
        p.f(text, "format(...)");
        this.o = text;
    }

    public h(h0 value, t8.h value2, j value3, List list, boolean flag, String[] strings, int number, kotlin.jvm.internal.h value4) {
        this(value, value2, value3, ((number & 8) != 0 ? q.m() : list), ((number & 16) != 0 ? false : flag), strings);
    }

    public List H0() {
        return this.l;
    }

    public d0 I0() {
        return d0.i.i();
    }

    public h0 J0() {
        return this.i;
    }

    public boolean K0() {
        return this.m;
    }

    public G L0(g value) {
        return this.U0(value);
    }

    public w0 N0(boolean flag) {
        return this.Q0(flag);
    }

    public w0 O0(g value) {
        return this.U0(value);
    }

    public w0 P0(d0 value) {
        return this.R0(value);
    }

    public O Q0(boolean flag) {
        h0 value = this.J0();
        t8.h value2 = this.p();
        j value3 = this.k;
        List list = this.H0();
        String[] strings = this.n;
        return new h(value, value2, value3, list, flag, (String[])Arrays.copyOf((Object[])strings, strings.length));
    }

    public O R0(d0 newAttributes) {
        p.g(newAttributes, "newAttributes");
        return this;
    }

    public final String S0() {
        return this.o;
    }

    public final j T0() {
        return this.k;
    }

    public h U0(g kotlinTypeRefiner) {
        p.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    public final h V0(List newArguments) {
        p.g(newArguments, "newArguments");
        h0 value = this.J0();
        t8.h value2 = this.p();
        j value3 = this.k;
        boolean flag = this.K0();
        String[] strings = this.n;
        return new h(value, value2, value3, newArguments, flag, (String[])Arrays.copyOf((Object[])strings, strings.length));
    }

    public t8.h p() {
        return this.j;
    }
}
