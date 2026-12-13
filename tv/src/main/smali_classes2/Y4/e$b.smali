.class public LY4/e$b;
.super Lf5/d$a;
.source "AesCtrHmacAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY4/e;->f()Lf5/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d$a<",
        "Lk5/e;",
        "Lk5/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:LY4/e;


# direct methods
.method public constructor <init>(LY4/e;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY4/e$b;->b:LY4/e;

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
    check-cast p1, Lk5/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/e$b;->f(Lk5/e;)Lk5/d;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c()Ljava/util/Map;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lf5/d$a$a<",
            "Lk5/e;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v7, Lk5/A;->SHA256:Lk5/A;

    .line 7
    .line 8
    sget-object v8, LX4/l$b;->TINK:LX4/l$b;

    .line 9
    .line 10
    const/16 v1, 0x10

    .line 11
    .line 12
    const/16 v2, 0x10

    .line 13
    .line 14
    const/16 v3, 0x20

    .line 15
    .line 16
    const/16 v4, 0x10

    .line 17
    .line 18
    move-object v5, v7

    .line 19
    move-object v6, v8

    .line 20
    invoke-static/range {v1 .. v6}, LY4/e;->k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v2, "AES128_CTR_HMAC_SHA256"

    .line 25
    .line 26
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    sget-object v9, LX4/l$b;->RAW:LX4/l$b;

    .line 30
    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    const/16 v2, 0x10

    .line 34
    .line 35
    move-object v6, v9

    .line 36
    invoke-static/range {v1 .. v6}, LY4/e;->k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const-string v2, "AES128_CTR_HMAC_SHA256_RAW"

    .line 41
    .line 42
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    const/16 v1, 0x20

    .line 48
    .line 49
    const/16 v2, 0x10

    .line 50
    .line 51
    move-object v6, v8

    .line 52
    invoke-static/range {v1 .. v6}, LY4/e;->k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "AES256_CTR_HMAC_SHA256"

    .line 57
    .line 58
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    const/16 v1, 0x20

    .line 62
    .line 63
    const/16 v2, 0x10

    .line 64
    .line 65
    move-object v6, v9

    .line 66
    invoke-static/range {v1 .. v6}, LY4/e;->k(IIIILk5/A;LX4/l$b;)Lf5/d$a$a;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v2, "AES256_CTR_HMAC_SHA256_RAW"

    .line 71
    .line 72
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    return-object v0
.end method

.method public bridge synthetic d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LY4/e$b;->g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/e;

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
    check-cast p1, Lk5/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/e$b;->h(Lk5/e;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lk5/e;)Lk5/d;
    .locals 2

    .line 1
    new-instance v0, LY4/f;

    .line 2
    .line 3
    invoke-direct {v0}, LY4/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LY4/f;->f()Lf5/d$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lk5/e;->Y()Lk5/j;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lf5/d$a;->a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lk5/i;

    .line 19
    .line 20
    new-instance v1, Lg5/k;

    .line 21
    .line 22
    invoke-direct {v1}, Lg5/k;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Lg5/k;->f()Lf5/d$a;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p1}, Lk5/e;->Z()Lk5/C;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v1, p1}, Lf5/d$a;->a(Lcom/google/crypto/tink/shaded/protobuf/S;)Lcom/google/crypto/tink/shaded/protobuf/S;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lk5/B;

    .line 38
    .line 39
    invoke-static {}, Lk5/d;->c0()Lk5/d$b;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Lk5/d$b;->y(Lk5/i;)Lk5/d$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1}, Lk5/d$b;->z(Lk5/B;)Lk5/d$b;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, LY4/e$b;->b:LY4/e;

    .line 52
    .line 53
    invoke-virtual {v0}, LY4/e;->n()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-virtual {p1, v0}, Lk5/d$b;->A(I)Lk5/d$b;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Lk5/d;

    .line 66
    .line 67
    return-object p1
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/e;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/e;->b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(Lk5/e;)V
    .locals 2

    .line 1
    new-instance v0, LY4/f;

    .line 2
    .line 3
    invoke-direct {v0}, LY4/f;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LY4/f;->f()Lf5/d$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lk5/e;->Y()Lk5/j;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lf5/d$a;->e(Lcom/google/crypto/tink/shaded/protobuf/S;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lg5/k;

    .line 18
    .line 19
    invoke-direct {v0}, Lg5/k;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lg5/k;->f()Lf5/d$a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Lk5/e;->Z()Lk5/C;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lf5/d$a;->e(Lcom/google/crypto/tink/shaded/protobuf/S;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Lk5/e;->Y()Lk5/j;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lk5/j;->Z()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-static {p1}, Lm5/z;->a(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
