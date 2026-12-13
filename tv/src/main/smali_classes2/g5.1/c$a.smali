.class public Lg5/c$a;
.super Lf5/m;
.source "AesCmacKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg5/c;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf5/m<",
        "LX4/t;",
        "Lk5/a;",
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
    check-cast p1, Lk5/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg5/c$a;->c(Lk5/a;)LX4/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lk5/a;)LX4/t;
    .locals 3

    .line 1
    new-instance v0, Lm5/s;

    .line 2
    .line 3
    new-instance v1, Lm5/q;

    .line 4
    .line 5
    invoke-virtual {p1}, Lk5/a;->Z()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/h;->w()[B

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v1, v2}, Lm5/q;-><init>([B)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lk5/a;->a0()Lk5/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lk5/c;->Y()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-direct {v0, v1, p1}, Lm5/s;-><init>(Lj5/a;I)V

    .line 25
    .line 26
    .line 27
    return-object v0
.end method
