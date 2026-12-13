.class public final LY4/e;
.super Lf5/d;
.source "AesCtrHmacAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d<",
        "Lk5/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, LY4/e$a;

    .line 2
    .line 3
    const-class v1, LX4/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LY4/e$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Lf5/m;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-class v0, Lk5/d;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lf5/d;-><init>(Ljava/lang/Class;[Lf5/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LY4/e;->l(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Lk5/A;",
            "LX4/l$b;",
            ")",
            "Lf5/d$a$a<",
            "Lk5/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lf5/d$a$a;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, p4}, LY4/e;->m(IIIILk5/A;)Lk5/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0, p5}, Lf5/d$a$a;-><init>(Ljava/lang/Object;LX4/l$b;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static m(IIIILk5/A;)Lk5/e;
    .locals 2

    .line 1
    invoke-static {}, Lk5/j;->b0()Lk5/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lk5/k;->Z()Lk5/k$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lk5/k$b;->y(I)Lk5/k$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lk5/k;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lk5/j$b;->z(Lk5/k;)Lk5/j$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p0}, Lk5/j$b;->y(I)Lk5/j$b;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Lk5/j;

    .line 32
    .line 33
    invoke-static {}, Lk5/C;->b0()Lk5/C$b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {}, Lk5/D;->b0()Lk5/D$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p4}, Lk5/D$b;->y(Lk5/A;)Lk5/D$b;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    invoke-virtual {p4, p3}, Lk5/D$b;->z(I)Lk5/D$b;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p3}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 50
    .line 51
    .line 52
    move-result-object p3

    .line 53
    check-cast p3, Lk5/D;

    .line 54
    .line 55
    invoke-virtual {p1, p3}, Lk5/C$b;->z(Lk5/D;)Lk5/C$b;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, p2}, Lk5/C$b;->y(I)Lk5/C$b;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lk5/C;

    .line 68
    .line 69
    invoke-static {}, Lk5/e;->a0()Lk5/e$b;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2, p0}, Lk5/e$b;->y(Lk5/j;)Lk5/e$b;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0, p1}, Lk5/e$b;->z(Lk5/C;)Lk5/e$b;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Lk5/e;

    .line 86
    .line 87
    return-object p0
.end method

.method public static p(Z)V
    .locals 1

    .line 1
    new-instance v0, LY4/e;

    .line 2
    .line 3
    invoke-direct {v0}, LY4/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, LX4/x;->l(Lf5/d;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a()Lc5/b$b;
    .locals 1

    .line 1
    sget-object v0, Lc5/b$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lc5/b$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Lf5/d$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lf5/d$a<",
            "Lk5/e;",
            "Lk5/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LY4/e$b;

    .line 2
    .line 3
    const-class v1, Lk5/e;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LY4/e$b;-><init>(LY4/e;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g()Lk5/E$c;
    .locals 1

    .line 1
    sget-object v0, Lk5/E$c;->SYMMETRIC:Lk5/E$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY4/e;->o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic j(Lcom/google/crypto/tink/shaded/protobuf/S;)V
    .locals 0

    .line 1
    check-cast p1, Lk5/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/e;->q(Lk5/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public n()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/d;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/d;->d0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public q(Lk5/d;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/d;->b0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, LY4/e;->n()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lm5/z;->c(II)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LY4/f;

    .line 13
    .line 14
    invoke-direct {v0}, LY4/f;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lk5/d;->Z()Lk5/i;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, LY4/f;->n(Lk5/i;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lg5/k;

    .line 25
    .line 26
    invoke-direct {v0}, Lg5/k;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lk5/d;->a0()Lk5/B;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lg5/k;->q(Lk5/B;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
