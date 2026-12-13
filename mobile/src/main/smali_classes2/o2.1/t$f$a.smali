.class public final Lo2/t$f$a;
.super Lkotlin/jvm/internal/r;
.source "FiltersCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/t$f;->a(ZLo2/z0;)Lo2/N0;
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
.field public final synthetic e:Lcom/adguard/android/management/filtering/a;

.field public final synthetic i:I

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/a;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/t$f$a;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    iput p2, p0, Lo2/t$f$a;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/t$f$a;->j:Z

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
    .locals 5

    .line 1
    iget-object v0, p0, Lo2/t$f$a;->e:Lcom/adguard/android/management/filtering/a;

    .line 2
    .line 3
    iget v1, p0, Lo2/t$f$a;->i:I

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 12
    .line 13
    iget v1, p0, Lo2/t$f$a;->i:I

    .line 14
    .line 15
    invoke-static {}, Lo2/t;->j()LC3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v4, "The filter "

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " is gone, nothing to switch"

    .line 33
    .line 34
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v2, v1}, LC3/a;->warn(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_0
    iget-object v1, p0, Lo2/t$f$a;->e:Lcom/adguard/android/management/filtering/a;

    .line 46
    .line 47
    iget-boolean v2, p0, Lo2/t$f$a;->j:Z

    .line 48
    .line 49
    invoke-static {v1, v0, v2}, Lt2/a;->b(Lcom/adguard/android/management/filtering/a;Lp1/d;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    new-instance v0, Lo2/N0$c;

    .line 56
    .line 57
    new-instance v1, Lo2/w0$a;

    .line 58
    .line 59
    iget v2, p0, Lo2/t$f$a;->i:I

    .line 60
    .line 61
    invoke-direct {v1, v2}, Lo2/w0$a;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-direct {v0, v1}, Lo2/N0$c;-><init>(Lo2/w0;)V

    .line 65
    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_1
    iget-object v1, p0, Lo2/t$f$a;->e:Lcom/adguard/android/management/filtering/a;

    .line 69
    .line 70
    iget-boolean v2, p0, Lo2/t$f$a;->j:Z

    .line 71
    .line 72
    invoke-interface {v1, v0, v2}, Lcom/adguard/android/management/filtering/a;->Y9(Lp1/d;Z)V

    .line 73
    .line 74
    .line 75
    sget-object v0, Lo2/N0$a;->a:Lo2/N0$a;

    .line 76
    .line 77
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/t$f$a;->a()Lo2/N0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
