.class public Lc6/e$a;
.super Lj6/m;
.source "AesCtrHmacAeadKeyManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc6/e;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lj6/m<",
        "Lb6/a;",
        "Lo6/d;",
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
    check-cast p1, Lo6/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lc6/e$a;->c(Lo6/d;)Lb6/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(Lo6/d;)Lb6/a;
    .locals 5

    .line 1
    new-instance v0, Lq6/j;

    .line 2
    .line 3
    new-instance v1, Lc6/f;

    .line 4
    .line 5
    invoke-direct {v1}, Lc6/f;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lo6/d;->Z()Lo6/i;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-class v3, Lq6/o;

    .line 13
    .line 14
    invoke-virtual {v1, v2, v3}, Lj6/d;->e(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/Class;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lq6/o;

    .line 19
    .line 20
    new-instance v2, Lk6/k;

    .line 21
    .line 22
    invoke-direct {v2}, Lk6/k;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lo6/d;->a0()Lo6/B;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const-class v4, Lb6/t;

    .line 30
    .line 31
    invoke-virtual {v2, v3, v4}, Lj6/d;->e(Lcom/google/crypto/tink/shaded/protobuf/S;Ljava/lang/Class;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Lb6/t;

    .line 36
    .line 37
    invoke-virtual {p1}, Lo6/d;->a0()Lo6/B;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lo6/B;->b0()Lo6/D;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Lo6/D;->a0()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    invoke-direct {v0, v1, v2, p1}, Lq6/j;-><init>(Lq6/o;Lb6/t;I)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method
