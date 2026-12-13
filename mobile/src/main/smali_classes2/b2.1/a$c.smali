.class public final Lb2/a$c;
.super Lkotlin/jvm/internal/r;
.source "AdGuardVPNIntegrationSupport.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/a;->c(Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V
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
.field public final synthetic e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lt7/a;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/a$c;->e:Lt7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/a$c;->i:Lt7/a;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lt7/a;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lb2/a$c;->c(Lt7/a;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lt7/a;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "$onShow"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(LC4/b;)V
    .locals 2

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget v0, Le/g;->V4:I

    .line 7
    .line 8
    sget-object v1, Lb2/a$c$a;->e:Lb2/a$c$a;

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, LC4/b;->C(ILkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lb2/a$c$b;

    .line 14
    .line 15
    iget-object v1, p0, Lb2/a$c;->e:Lt7/a;

    .line 16
    .line 17
    invoke-direct {v0, v1}, Lb2/a$c$b;-><init>(Lt7/a;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lb2/a$c;->i:Lt7/a;

    .line 24
    .line 25
    new-instance v1, Lb2/d;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lb2/d;-><init>(Lt7/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v1}, LC4/a;->x(Ly4/d$f;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/a$c;->b(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
