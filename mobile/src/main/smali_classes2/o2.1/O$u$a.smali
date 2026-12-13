.class public final Lo2/O$u$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$u;->b(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "usageStatsPermission",
        "scheduleExactAlarmsPermission",
        "Le7/E;",
        "a",
        "(ZZ)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/D;

.field public final synthetic i:Lkotlin/jvm/internal/D;

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Ly4/p;

.field public final synthetic l:I

.field public final synthetic m:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;ILt7/a;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/jvm/internal/D;",
            "Lkotlin/jvm/internal/D;",
            "Ly4/p;",
            "I",
            "Lt7/a<",
            "Le7/E;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$u$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$u$a;->i:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$u$a;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$u$a;->k:Ly4/p;

    .line 8
    .line 9
    iput p5, p0, Lo2/O$u$a;->l:I

    .line 10
    .line 11
    iput-object p6, p0, Lo2/O$u$a;->m:Lt7/a;

    .line 12
    .line 13
    iput p7, p0, Lo2/O$u$a;->n:I

    .line 14
    .line 15
    iput p8, p0, Lo2/O$u$a;->o:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(ZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo2/O$u$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-boolean p1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 4
    .line 5
    iget-object p1, p0, Lo2/O$u$a;->i:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-boolean p2, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 8
    .line 9
    iget-object p1, p0, Lo2/O$u$a;->j:Lkotlin/jvm/internal/D;

    .line 10
    .line 11
    iget-boolean p1, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lo2/O$u$a;->k:Ly4/p;

    .line 16
    .line 17
    iget p2, p0, Lo2/O$u$a;->l:I

    .line 18
    .line 19
    invoke-interface {p1, p2}, Ly4/p;->e(I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    iget-boolean p1, v0, Lkotlin/jvm/internal/D;->e:Z

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lo2/O$u$a;->m:Lt7/a;

    .line 30
    .line 31
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lo2/O$u$a;->k:Ly4/p;

    .line 35
    .line 36
    invoke-interface {p1}, Ly4/d;->dismiss()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object p2, p0, Lo2/O$u$a;->k:Ly4/p;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    iget p1, p0, Lo2/O$u$a;->n:I

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget p1, p0, Lo2/O$u$a;->o:I

    .line 48
    .line 49
    :goto_0
    invoke-interface {p2, p1}, Ly4/p;->e(I)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    invoke-virtual {p0, p1, p2}, Lo2/O$u$a;->a(ZZ)V

    .line 14
    .line 15
    .line 16
    sget-object p1, Le7/E;->a:Le7/E;

    .line 17
    .line 18
    return-object p1
.end method
