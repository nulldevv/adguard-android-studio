.class public LY4/f$b;
.super Lf5/d$a;
.source "AesCtrKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY4/f;->f()Lf5/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d$a<",
        "Lk5/j;",
        "Lk5/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:LY4/f;


# direct methods
.method public constructor <init>(LY4/f;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY4/f$b;->b:LY4/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lf5/d$a;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    check-cast p1, Lk5/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/f$b;->f(Lk5/j;)Lk5/i;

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
    invoke-virtual {p0, p1}, LY4/f$b;->g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/j;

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
    check-cast p1, Lk5/j;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/f$b;->h(Lk5/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lk5/j;)Lk5/i;
    .locals 2

    .line 1
    invoke-static {}, Lk5/i;->d0()Lk5/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lk5/j;->a0()Lk5/k;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lk5/i$b;->z(Lk5/k;)Lk5/i$b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lk5/j;->Z()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Lm5/t;->c(I)[B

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
    invoke-virtual {v0, p1}, Lk5/i$b;->y(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/i$b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, LY4/f$b;->b:LY4/f;

    .line 30
    .line 31
    invoke-virtual {v0}, LY4/f;->l()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1, v0}, Lk5/i$b;->A(I)Lk5/i$b;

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
    check-cast p1, Lk5/i;

    .line 44
    .line 45
    return-object p1
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/j;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/j;->c0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/j;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(Lk5/j;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lk5/j;->Z()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lm5/z;->a(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LY4/f$b;->b:LY4/f;

    .line 9
    .line 10
    invoke-virtual {p1}, Lk5/j;->a0()Lk5/k;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {v0, p1}, LY4/f;->k(LY4/f;Lk5/k;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
