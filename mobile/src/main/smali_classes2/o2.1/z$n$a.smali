.class public final Lo2/z$n$a;
.super Lkotlin/jvm/internal/r;
.source "GeneralSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/z$n;->a(ZLo2/z0;)Lo2/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lo2/N0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo2/N0;",
        "a",
        "()Lo2/N0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/z;

.field public final synthetic i:Z

.field public final synthetic j:Lo2/z0;


# direct methods
.method public constructor <init>(Lo2/z;ZLo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 2
    .line 3
    iput-boolean p2, p0, Lo2/z$n$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lo2/z$n$a;->j:Lo2/z0;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lo2/N0;
    .locals 8

    .line 1
    iget-object v0, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 2
    .line 3
    invoke-static {v0}, Lo2/z;->g(Lo2/z;)La1/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, La1/a;->e()Lcom/adguard/android/storage/Theme;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    iget-object v0, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 12
    .line 13
    invoke-static {v0}, Lo2/z;->g(Lo2/z;)La1/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, La1/a;->J3()Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    iget-object v0, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 22
    .line 23
    invoke-static {v0}, Lo2/z;->g(Lo2/z;)La1/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-boolean v1, p0, Lo2/z$n$a;->i:Z

    .line 28
    .line 29
    invoke-interface {v0, v1}, La1/a;->M4(Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 33
    .line 34
    invoke-static {v0}, Lo2/z;->h(Lo2/z;)Lm3/N;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v7, Lo2/z$n$a$a;

    .line 43
    .line 44
    iget-object v2, p0, Lo2/z$n$a;->j:Lo2/z0;

    .line 45
    .line 46
    iget-object v3, p0, Lo2/z$n$a;->e:Lo2/z;

    .line 47
    .line 48
    iget-boolean v6, p0, Lo2/z$n$a;->i:Z

    .line 49
    .line 50
    move-object v1, v7

    .line 51
    invoke-direct/range {v1 .. v6}, Lo2/z$n$a$a;-><init>(Lo2/z0;Lo2/z;Lcom/adguard/android/storage/Theme;ZZ)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0, v7}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 58
    .line 59
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/z$n$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
