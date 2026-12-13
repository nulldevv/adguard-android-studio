.class public final Lo2/a0$y1;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/a0;->N(Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lo2/z0;",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "T",
        "Lo2/z0;",
        "host",
        "Landroid/view/View;",
        "sourceView",
        "Le7/E;",
        "a",
        "(Lo2/z0;Landroid/view/View;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/K0;

.field public final synthetic i:Lo2/A0$d;

.field public final synthetic j:Lt7/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/o<",
            "Lo2/z0;",
            "Landroid/content/Context;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lo2/O$a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic l:Lo2/a0;

.field public final synthetic m:Lo2/O$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo2/O$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Lo2/K0;Lo2/A0$d;Lt7/o;Lt7/a;Lo2/a0;Lo2/O$b;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/K0;",
            "Lo2/A0$d;",
            "Lt7/o<",
            "-",
            "Lo2/z0;",
            "-",
            "Landroid/content/Context;",
            "-",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lo2/O$a;",
            ">;",
            "Lt7/a<",
            "+TT;>;",
            "Lo2/a0;",
            "Lo2/O$b<",
            "TT;>;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/a0$y1;->e:Lo2/K0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/a0$y1;->i:Lo2/A0$d;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/a0$y1;->j:Lt7/o;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/a0$y1;->k:Lt7/a;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/a0$y1;->l:Lo2/a0;

    .line 10
    .line 11
    iput-object p6, p0, Lo2/a0$y1;->m:Lo2/O$b;

    .line 12
    .line 13
    iput p7, p0, Lo2/a0$y1;->n:I

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lo2/z0;Landroid/view/View;)V
    .locals 12

    .line 1
    const-string v0, "host"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sourceView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lo2/N;->a:Lo2/N;

    .line 12
    .line 13
    iget-object v1, p0, Lo2/a0$y1;->e:Lo2/K0;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lo2/N;->c(Lo2/K0;)I

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    new-instance v6, Lo2/a0$y1$b;

    .line 20
    .line 21
    iget-object v0, p0, Lo2/a0$y1;->i:Lo2/A0$d;

    .line 22
    .line 23
    invoke-direct {v6, p1, v0}, Lo2/a0$y1$b;-><init>(Lo2/z0;Lo2/A0$d;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, Lo2/o;->a:Lo2/o;

    .line 27
    .line 28
    invoke-virtual {v0}, Lo2/o;->b()Lm3/L;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    new-instance v1, Lo2/a0$y1$a;

    .line 33
    .line 34
    iget-object v3, p0, Lo2/a0$y1;->j:Lt7/o;

    .line 35
    .line 36
    iget-object v7, p0, Lo2/a0$y1;->k:Lt7/a;

    .line 37
    .line 38
    iget-object v8, p0, Lo2/a0$y1;->l:Lo2/a0;

    .line 39
    .line 40
    iget-object v9, p0, Lo2/a0$y1;->m:Lo2/O$b;

    .line 41
    .line 42
    iget v11, p0, Lo2/a0$y1;->n:I

    .line 43
    .line 44
    move-object v2, v1

    .line 45
    move-object v4, p1

    .line 46
    move-object v5, p2

    .line 47
    invoke-direct/range {v2 .. v11}, Lo2/a0$y1$a;-><init>(Lt7/o;Lo2/z0;Landroid/view/View;Lt7/a;Lt7/a;Lo2/a0;Lo2/O$b;II)V

    .line 48
    .line 49
    .line 50
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo2/z0;

    .line 2
    .line 3
    check-cast p2, Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo2/a0$y1;->a(Lo2/z0;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
