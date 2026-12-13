.class public final Lo2/O$u$b$c$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$u$b$c;->a(LE4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/i;",
        "Le7/E;",
        "b",
        "(LE4/i;)V"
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

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/O$u$b$c$a;->e:Lkotlin/jvm/internal/D;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$u$b$c$a;->i:Lkotlin/jvm/internal/D;

    .line 4
    .line 5
    iput p3, p0, Lo2/O$u$b$c$a;->j:I

    .line 6
    .line 7
    iput p4, p0, Lo2/O$u$b$c$a;->k:I

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;IILy4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lo2/O$u$b$c$a;->c(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;IILy4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;IILy4/p;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$started"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$hasUsageStatsPermission"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p5, 0x1

    .line 22
    iput-boolean p5, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 23
    .line 24
    iget-boolean p0, p1, Lkotlin/jvm/internal/D;->e:Z

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p2, p3

    .line 30
    :goto_0
    invoke-interface {p4, p2}, Ly4/p;->e(I)V

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 5

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LE4/i;->c()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->y5:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lo2/O$u$b$c$a;->e:Lkotlin/jvm/internal/D;

    .line 16
    .line 17
    iget-object v1, p0, Lo2/O$u$b$c$a;->i:Lkotlin/jvm/internal/D;

    .line 18
    .line 19
    iget v2, p0, Lo2/O$u$b$c$a;->j:I

    .line 20
    .line 21
    iget v3, p0, Lo2/O$u$b$c$a;->k:I

    .line 22
    .line 23
    new-instance v4, Lo2/U;

    .line 24
    .line 25
    invoke-direct {v4, v0, v1, v2, v3}, Lo2/U;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;II)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v4}, LE4/i;->d(Ly4/d$b;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O$u$b$c$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
