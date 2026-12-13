.class public final Lcom/adguard/android/ui/fragment/HomeFragment$D$a;
.super Lkotlin/jvm/internal/r;
.source "HomeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/HomeFragment$D;->a(Lt7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "b",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/HomeFragment;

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
.method public constructor <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/HomeFragment;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->i:Lt7/a;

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

.method public static synthetic a(Lt7/a;Ly4/p;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->c(Lt7/a;Ly4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lt7/a;Ly4/p;)V
    .locals 1

    .line 1
    const-string v0, "$queueElementDoneHandler"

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
.method public final b(LC4/h;)V
    .locals 4

    .line 1
    const-string v0, "$this$sceneDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/h;->e()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    new-instance v2, Lcom/adguard/android/ui/fragment/HomeFragment$D$a$a;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->e:Lcom/adguard/android/ui/fragment/HomeFragment;

    .line 17
    .line 18
    invoke-direct {v2, v3, v1}, Lcom/adguard/android/ui/fragment/HomeFragment$D$a$a;-><init>(Lcom/adguard/android/ui/fragment/HomeFragment;I)V

    .line 19
    .line 20
    .line 21
    const-string v3, "HTTPS filtering is disabled"

    .line 22
    .line 23
    invoke-virtual {p1, v0, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 24
    .line 25
    .line 26
    const-string v2, "HTTPS filtering is active"

    .line 27
    .line 28
    sget-object v3, Lcom/adguard/android/ui/fragment/HomeFragment$D$a$b;->e:Lcom/adguard/android/ui/fragment/HomeFragment$D$a$b;

    .line 29
    .line 30
    invoke-virtual {p1, v1, v2, v3}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lcom/adguard/android/ui/fragment/HomeFragment$D$a$c;

    .line 34
    .line 35
    invoke-direct {v1, v0}, Lcom/adguard/android/ui/fragment/HomeFragment$D$a$c;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1}, LC4/h;->j(Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->i:Lt7/a;

    .line 42
    .line 43
    new-instance v1, LP1/a0;

    .line 44
    .line 45
    invoke-direct {v1, v0}, LP1/a0;-><init>(Lt7/a;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, LC4/h;->g(Ly4/d$c;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$D$a;->b(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
