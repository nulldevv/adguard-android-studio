.class public final Lc6/e;
.super Lj6/d;
.source "AesCtrHmacAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d<",
        "Lo6/d;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lc6/e$a;

    .line 2
    .line 3
    const-class v1, Lb6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lc6/e$a;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Lj6/m;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object v0, v1, v2

    .line 13
    .line 14
    const-class v0, Lo6/d;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lj6/d;-><init>(Ljava/lang/Class;[Lj6/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic k(IIIILo6/A;Lb6/l$b;)Lj6/d$a$a;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lc6/e;->l(IIIILo6/A;Lb6/l$b;)Lj6/d$a$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static l(IIIILo6/A;Lb6/l$b;)Lj6/d$a$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIII",
            "Lo6/A;",
            "Lb6/l$b;",
            ")",
            "Lj6/d$a$a<",
            "Lo6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lj6/d$a$a;

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, p4}, Lc6/e;->m(IIIILo6/A;)Lo6/e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0, p5}, Lj6/d$a$a;-><init>(Ljava/lang/Object;Lb6/l$b;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static m(IIIILo6/A;)Lo6/e;
    .locals 2

    .line 1
    invoke-static {}, Lo6/j;->b0()Lo6/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lo6/k;->Z()Lo6/k$b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1}, Lo6/k$b;->y(I)Lo6/k$b;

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
    check-cast p1, Lo6/k;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lo6/j$b;->z(Lo6/k;)Lo6/j$b;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1, p0}, Lo6/j$b;->y(I)Lo6/j$b;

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
    check-cast p0, Lo6/j;

    .line 32
    .line 33
    invoke-static {}, Lo6/C;->b0()Lo6/C$b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {}, Lo6/D;->b0()Lo6/D$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, p4}, Lo6/D$b;->y(Lo6/A;)Lo6/D$b;

    .line 42
    .line 43
    .line 44
    move-result-object p4

    .line 45
    invoke-virtual {p4, p3}, Lo6/D$b;->z(I)Lo6/D$b;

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
    check-cast p3, Lo6/D;

    .line 54
    .line 55
    invoke-virtual {p1, p3}, Lo6/C$b;->z(Lo6/D;)Lo6/C$b;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, p2}, Lo6/C$b;->y(I)Lo6/C$b;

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
    check-cast p1, Lo6/C;

    .line 68
    .line 69
    invoke-static {}, Lo6/e;->a0()Lo6/e$b;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p2, p0}, Lo6/e$b;->y(Lo6/j;)Lo6/e$b;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0, p1}, Lo6/e$b;->z(Lo6/C;)Lo6/e$b;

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
    check-cast p0, Lo6/e;

    .line 86
    .line 87
    return-object p0
.end method

.method public static p(Z)V
    .locals 1

    .line 1
    new-instance v0, Lc6/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lc6/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0, p0}, Lb6/x;->l(Lj6/d;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a()Lg6/b$b;
    .locals 1

    .line 1
    sget-object v0, Lg6/b$b;->ALGORITHM_REQUIRES_BORINGCRYPTO:Lg6/b$b;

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

.method public f()Lj6/d$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lj6/d$a<",
            "Lo6/e;",
            "Lo6/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/e$b;

    .line 2
    .line 3
    const-class v1, Lo6/e;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lc6/e$b;-><init>(Lc6/e;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g()Lo6/E$c;
    .locals 1

    .line 1
    sget-object v0, Lo6/E$c;->SYMMETRIC:Lo6/E$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc6/e;->o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/d;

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
    check-cast p1, Lo6/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/e;->q(Lo6/d;)V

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

.method public o(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/d;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/d;->d0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public q(Lo6/d;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lo6/d;->b0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lc6/e;->n()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v0, v1}, Lq6/z;->c(II)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lc6/f;

    .line 13
    .line 14
    invoke-direct {v0}, Lc6/f;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lo6/d;->Z()Lo6/i;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lc6/f;->n(Lo6/i;)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lk6/k;

    .line 25
    .line 26
    invoke-direct {v0}, Lk6/k;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lo6/d;->a0()Lo6/B;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Lk6/k;->q(Lo6/B;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
