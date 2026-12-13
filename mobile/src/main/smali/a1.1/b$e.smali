.class public final La1/b$e;
.super Lkotlin/jvm/internal/r;
.source "SettingsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = La1/b;-><init>(LE1/x;LD1/a;Lx/a;LF5/f;LE3/a;Lx5/c;LX3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lb1/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lb1/a;",
        "a",
        "()Lb1/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:La1/b;


# direct methods
.method public constructor <init>(La1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, La1/b$e;->e:La1/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lb1/a;
    .locals 4

    .line 1
    iget-object v0, p0, La1/b$e;->e:La1/b;

    .line 2
    .line 3
    invoke-static {v0}, La1/b;->U0(La1/b;)LE1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LE1/x;->W3()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 14
    .line 15
    sget-object v1, Lz1/s;->j:Lz1/s$a;

    .line 16
    .line 17
    iget-object v2, p0, La1/b$e;->e:La1/b;

    .line 18
    .line 19
    invoke-static {v2}, La1/b;->R0(La1/b;)LX3/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "/install.id"

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v3, 0x0

    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    move-object v0, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v2, v0, v1}, LX3/c;->b(Ljava/lang/String;LX3/a;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    check-cast v0, Lz1/s;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lz1/s;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v1, p0, La1/b$e;->e:La1/b;

    .line 49
    .line 50
    invoke-static {v1}, La1/b;->U0(La1/b;)LE1/x;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v1, v0}, LE1/x;->Z3(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v0, v3

    .line 59
    :cond_2
    :goto_1
    iget-object v1, p0, La1/b$e;->e:La1/b;

    .line 60
    .line 61
    invoke-static {v1}, La1/b;->D(La1/b;)Lx5/c;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    new-instance v2, Lb1/a;

    .line 66
    .line 67
    invoke-direct {v2, v0, v1}, Lb1/a;-><init>(Ljava/lang/String;Lx5/c;)V

    .line 68
    .line 69
    .line 70
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, La1/b$e;->a()Lb1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
