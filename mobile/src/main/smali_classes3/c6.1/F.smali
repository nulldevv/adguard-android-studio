.class public Lc6/F;
.super Lj6/d;
.source "KmsEnvelopeAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/d<",
        "Lo6/M;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    new-instance v0, Lc6/F$a;

    .line 2
    .line 3
    const-class v1, Lb6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lc6/F$a;-><init>(Ljava/lang/Class;)V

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
    const-class v0, Lo6/M;

    .line 15
    .line 16
    invoke-direct {p0, v0, v1}, Lj6/d;-><init>(Ljava/lang/Class;[Lj6/m;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static m(Z)V
    .locals 1

    .line 1
    new-instance v0, Lc6/F;

    .line 2
    .line 3
    invoke-direct {v0}, Lc6/F;-><init>()V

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
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey"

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
            "Lo6/N;",
            "Lo6/M;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lc6/F$b;

    .line 2
    .line 3
    const-class v1, Lo6/N;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lc6/F$b;-><init>(Lc6/F;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g()Lo6/E$c;
    .locals 1

    .line 1
    sget-object v0, Lo6/E$c;->REMOTE:Lo6/E$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Lcom/google/crypto/tink/shaded/protobuf/h;)Lcom/google/crypto/tink/shaded/protobuf/S;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lc6/F;->l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/M;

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
    check-cast p1, Lo6/M;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/F;->n(Lo6/M;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public l(Lcom/google/crypto/tink/shaded/protobuf/h;)Lo6/M;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/p;->b()Lcom/google/crypto/tink/shaded/protobuf/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, v0}, Lo6/M;->b0(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/p;)Lo6/M;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n(Lo6/M;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lo6/M;->Z()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Lc6/F;->k()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {p1, v0}, Lq6/z;->c(II)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
