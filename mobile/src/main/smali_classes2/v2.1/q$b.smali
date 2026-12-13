.class public final Lv2/q$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToCreateShorcutXiaomiExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv2/q;->c(Lv2/w;Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)Ly4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "b",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lt7/a;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lv2/q$b;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lv2/q$b;->i:Lt7/a;

    .line 4
    .line 5
    iput-object p3, p0, Lv2/q$b;->j:Lt7/a;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lv2/q$b;->c(Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/D;Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$dismissActionCalled"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$onDismissAction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "it"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p0, p0, Lkotlin/jvm/internal/D;->e:Z

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 5

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget v2, Le/l;->Lz:I

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lv2/q$b$a;->e:Lv2/q$b$a;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    new-instance v1, Lv2/q$b$b;

    .line 30
    .line 31
    iget-object v2, p0, Lv2/q$b;->e:Landroid/app/Activity;

    .line 32
    .line 33
    iget-object v3, p0, Lv2/q$b;->i:Lt7/a;

    .line 34
    .line 35
    iget-object v4, p0, Lv2/q$b;->j:Lt7/a;

    .line 36
    .line 37
    invoke-direct {v1, v2, v3, v0, v4}, Lv2/q$b$b;-><init>(Landroid/app/Activity;Lt7/a;Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lv2/q$b;->i:Lt7/a;

    .line 44
    .line 45
    new-instance v2, Lv2/t;

    .line 46
    .line 47
    invoke-direct {v2, v0, v1}, Lv2/t;-><init>(Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v2}, LC4/a;->w(Ly4/d$c;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv2/q$b;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
