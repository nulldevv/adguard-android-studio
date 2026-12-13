.class public LY4/F$a;
.super Lf5/m;
.source "KmsEnvelopeAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY4/F;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/m<",
        "LX4/a;",
        "Lk5/M;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lf5/m;-><init>(Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/google/crypto/tink/shaded/protobuf/S;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk5/M;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY4/F$a;->c(Lk5/M;)LX4/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lk5/M;)LX4/a;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/M;->Y()Lk5/N;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lk5/N;->Y()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, LX4/s;->a(Ljava/lang/String;)LX4/r;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1, v0}, LX4/r;->b(Ljava/lang/String;)LX4/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LY4/E;

    .line 18
    .line 19
    invoke-virtual {p1}, Lk5/M;->Y()Lk5/N;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lk5/N;->X()Lk5/G;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v1, p1, v0}, LY4/E;-><init>(Lk5/G;LX4/a;)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method
