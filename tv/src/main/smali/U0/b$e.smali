.class public final LU0/b$e;
.super Lkotlin/jvm/internal/r;
.source "SettingsManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU0/b;-><init>(Lt1/x;Ls1/a;Lv/a;LB4/f;LH2/a;Lt4/c;La3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LV0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LV0/a;",
        "a",
        "()LV0/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LU0/b;


# direct methods
.method public constructor <init>(LU0/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU0/b$e;->e:LU0/b;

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
.method public final a()LV0/a;
    .locals 4

    .line 1
    iget-object v0, p0, LU0/b$e;->e:LU0/b;

    .line 2
    .line 3
    invoke-static {v0}, LU0/b;->S1(LU0/b;)Lt1/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt1/x;->n()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 14
    .line 15
    sget-object v1, Lo1/s;->j:Lo1/s$a;

    .line 16
    .line 17
    iget-object v2, p0, LU0/b$e;->e:LU0/b;

    .line 18
    .line 19
    invoke-static {v2}, LU0/b;->R1(LU0/b;)La3/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "/install.id"

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-interface {v2, v0, v1}, La3/c;->a(Ljava/lang/String;La3/a;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    :goto_0
    check-cast v0, Lo1/s;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-virtual {v0}, Lo1/s;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v1, p0, LU0/b$e;->e:LU0/b;

    .line 49
    .line 50
    invoke-static {v1}, LU0/b;->S1(LU0/b;)Lt1/x;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-interface {v1, v0}, Lt1/x;->q(Ljava/lang/String;)V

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
    iget-object v1, p0, LU0/b$e;->e:LU0/b;

    .line 60
    .line 61
    invoke-static {v1}, LU0/b;->O0(LU0/b;)Lt4/c;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    new-instance v2, LV0/a;

    .line 66
    .line 67
    invoke-direct {v2, v0, v1}, LV0/a;-><init>(Ljava/lang/String;Lt4/c;)V

    .line 68
    .line 69
    .line 70
    return-object v2
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU0/b$e;->a()LV0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
