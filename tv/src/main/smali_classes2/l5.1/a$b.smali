.class public Ll5/a$b;
.super Lf5/d$a;
.source "AesCtrHmacStreamingKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/a;->f()Lf5/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d$a<",
        "Lk5/g;",
        "Lk5/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Ll5/a;


# direct methods
.method public constructor <init>(Ll5/a;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/a$b;->b:Ll5/a;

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
    check-cast p1, Lk5/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/a$b;->f(Lk5/g;)Lk5/f;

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
            "Lk5/g;",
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
    new-instance v1, Lf5/d$a$a;

    .line 7
    .line 8
    sget-object v8, Lk5/A;->SHA256:Lk5/A;

    .line 9
    .line 10
    const/16 v6, 0x20

    .line 11
    .line 12
    const/16 v7, 0x1000

    .line 13
    .line 14
    const/16 v2, 0x10

    .line 15
    .line 16
    const/16 v4, 0x10

    .line 17
    .line 18
    move-object v3, v8

    .line 19
    move-object v5, v8

    .line 20
    invoke-static/range {v2 .. v7}, Ll5/a;->l(ILk5/A;ILk5/A;II)Lk5/g;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    sget-object v9, LX4/l$b;->RAW:LX4/l$b;

    .line 25
    .line 26
    invoke-direct {v1, v2, v9}, Lf5/d$a$a;-><init>(Ljava/lang/Object;LX4/l$b;)V

    .line 27
    .line 28
    .line 29
    const-string v2, "AES128_CTR_HMAC_SHA256_4KB"

    .line 30
    .line 31
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    new-instance v1, Lf5/d$a$a;

    .line 35
    .line 36
    const/high16 v7, 0x100000

    .line 37
    .line 38
    const/16 v2, 0x10

    .line 39
    .line 40
    invoke-static/range {v2 .. v7}, Ll5/a;->l(ILk5/A;ILk5/A;II)Lk5/g;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-direct {v1, v2, v9}, Lf5/d$a$a;-><init>(Ljava/lang/Object;LX4/l$b;)V

    .line 45
    .line 46
    .line 47
    const-string v2, "AES128_CTR_HMAC_SHA256_1MB"

    .line 48
    .line 49
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    new-instance v1, Lf5/d$a$a;

    .line 53
    .line 54
    const/16 v7, 0x1000

    .line 55
    .line 56
    const/16 v2, 0x20

    .line 57
    .line 58
    const/16 v4, 0x20

    .line 59
    .line 60
    invoke-static/range {v2 .. v7}, Ll5/a;->l(ILk5/A;ILk5/A;II)Lk5/g;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-direct {v1, v2, v9}, Lf5/d$a$a;-><init>(Ljava/lang/Object;LX4/l$b;)V

    .line 65
    .line 66
    .line 67
    const-string v2, "AES256_CTR_HMAC_SHA256_4KB"

    .line 68
    .line 69
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    new-instance v1, Lf5/d$a$a;

    .line 73
    .line 74
    const/high16 v7, 0x100000

    .line 75
    .line 76
    const/16 v2, 0x20

    .line 77
    .line 78
    invoke-static/range {v2 .. v7}, Ll5/a;->l(ILk5/A;ILk5/A;II)Lk5/g;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-direct {v1, v2, v9}, Lf5/d$a$a;-><init>(Ljava/lang/Object;LX4/l$b;)V

    .line 83
    .line 84
    .line 85
    const-string v2, "AES256_CTR_HMAC_SHA256_1MB"

    .line 86
    .line 87
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    return-object v0
.end method

.method public bridge synthetic d(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/a$b;->g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/g;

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
    check-cast p1, Lk5/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/a$b;->h(Lk5/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lk5/g;)Lk5/f;
    .locals 2

    .line 1
    invoke-static {}, Lk5/f;->c0()Lk5/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lk5/g;->Y()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {v1}, Lm5/t;->c(I)[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->e([B)Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lk5/f$b;->y(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/f$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p1}, Lk5/g;->Z()Lk5/h;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v0, p1}, Lk5/f$b;->z(Lk5/h;)Lk5/f$b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object v0, p0, Ll5/a$b;->b:Ll5/a;

    .line 30
    .line 31
    invoke-virtual {v0}, Ll5/a;->n()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p1, v0}, Lk5/f$b;->A(I)Lk5/f$b;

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
    check-cast p1, Lk5/f;

    .line 44
    .line 45
    return-object p1
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/g;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/g;->b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(Lk5/g;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/g;->Y()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x10

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lk5/g;->Z()Lk5/h;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Ll5/a;->k(Lk5/h;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 18
    .line 19
    const-string v0, "key_size must be at least 16 bytes"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1
.end method
