.class public Lc6/f$b;
.super Lj6/d$a;
.source "AesCtrKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc6/f;->f()Lj6/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d$a<",
        "Lo6/j;",
        "Lo6/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lc6/f;


# direct methods
.method public constructor <init>(Lc6/f;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc6/f$b;->b:Lc6/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lj6/d$a;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    check-cast p1, Lo6/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/f$b;->f(Lo6/j;)Lo6/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc6/f$b;->g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/j;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Lcom/google/crypto/tink/shaded/protobuf/S;)V
    .locals 0

    .line 1
    check-cast p1, Lo6/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/f$b;->h(Lo6/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lo6/j;)Lo6/i;
    .locals 2

    .line 1
    invoke-static {}, Lo6/i;->d0()Lo6/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lo6/j;->a0()Lo6/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lo6/i$b;->z(Lo6/k;)Lo6/i$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lo6/j;->Z()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Lq6/t;->c(I)[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->e([B)Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lo6/i$b;->y(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/i$b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Lc6/f$b;->b:Lc6/f;

    .line 30
    .line 31
    invoke-virtual {v0}, Lc6/f;->l()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1, v0}, Lo6/i$b;->A(I)Lo6/i$b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lo6/i;

    .line 44
    .line 45
    return-object p1
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/j;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/j;->c0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(Lo6/j;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lo6/j;->Z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lq6/z;->a(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lc6/f$b;->b:Lc6/f;

    .line 9
    .line 10
    invoke-virtual {p1}, Lo6/j;->a0()Lo6/k;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0, p1}, Lc6/f;->k(Lc6/f;Lo6/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
