.class public Ld5/a$a;
.super Lf5/m;
.source "AesSivKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld5/a;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/m<",
        "LX4/e;",
        "Lk5/v;",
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
    check-cast p1, Lk5/v;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ld5/a$a;->c(Lk5/v;)LX4/e;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lk5/v;)LX4/e;
    .locals 1

    .line 1
    new-instance v0, Lm5/f;

    .line 2
    .line 3
    invoke-virtual {p1}, Lk5/v;->Y()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/google/crypto/tink/shaded/protobuf/h;->w()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Lm5/f;-><init>([B)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
