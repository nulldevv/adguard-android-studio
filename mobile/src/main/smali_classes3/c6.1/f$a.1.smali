.class public Lc6/f$a;
.super Lj6/m;
.source "AesCtrKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc6/f;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/m<",
        "Lq6/o;",
        "Lo6/i;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lj6/m;-><init>(Ljava/lang/Class;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/google/crypto/tink/shaded/protobuf/S;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo6/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/f$a;->c(Lo6/i;)Lq6/o;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lo6/i;)Lq6/o;
    .locals 2

    .line 1
    new-instance v0, Lq6/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Lo6/i;->a0()Lcom/google/crypto/tink/shaded/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/google/crypto/tink/shaded/protobuf/h;->w()[B

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lo6/i;->b0()Lo6/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Lo6/k;->Y()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-direct {v0, v1, p1}, Lq6/b;-><init>([BI)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
