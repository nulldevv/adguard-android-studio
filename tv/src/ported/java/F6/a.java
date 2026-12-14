package F6;

/** PlatformRandom.kt */
public abstract class a extends F6.c {
    public a() {
        super();
    }

    public int b(int value) {
        java.util.Random random = this.h();
        int value2 = random.nextInt();
        return F6.d.e(value2, value);
    }

    public int c() {
        java.util.Random random = this.h();
        return random.nextInt();
    }

    public int d(int value) {
        java.util.Random random = this.h();
        return random.nextInt(value);
    }

    public long f() {
        java.util.Random random = this.h();
        return random.nextLong();
    }

    public abstract java.util.Random h();
}
