.class public LY4/F$b;
.super Lf5/d$a;
.source "KmsEnvelopeAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY4/F;->f()Lf5/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/d$a<",
        "Lk5/N;",
        "Lk5/M;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:LY4/F;


# direct methods
.method public constructor <init>(LY4/F;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY4/F$b;->b:LY4/F;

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
    check-cast p1, Lk5/N;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/F$b;->f(Lk5/N;)Lk5/M;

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
    invoke-virtual {p0, p1}, LY4/F$b;->g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/N;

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
    check-cast p1, Lk5/N;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/F$b;->h(Lk5/N;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lk5/N;)Lk5/M;
    .locals 1

    .line 1
    invoke-static {}, Lk5/M;->a0()Lk5/M$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lk5/M$b;->y(Lk5/N;)Lk5/M$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LY4/F$b;->b:LY4/F;

    .line 10
    .line 11
    invoke-virtual {v0}, LY4/F;->k()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1, v0}, Lk5/M$b;->z(I)Lk5/M$b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/y$a;->n()Lcom/google/crypto/tink/shaded/protobuf/y;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lk5/M;

    .line 24
    .line 25
    return-object p1
.end method

.method public g(Lcom/google/crypto/tink/shaded/protobuf/h;)Lk5/N;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lk5/N;->a0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lk5/N;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public h(Lk5/N;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lk5/N;->Y()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lk5/N;->Z()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/security/GeneralSecurityException;

    .line 19
    .line 20
    const-string v0, "invalid key format: missing KEK URI or DEK template"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method
