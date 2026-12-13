.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;
.super Lkotlin/jvm/internal/r;
.source "RequestDetailsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b;->a(LD4/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/e;",
        "Le7/E;",
        "b",
        "(LD4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

.field public final synthetic k:LT2/k;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
            "LT2/k;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->k:LT2/k;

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

.method public static synthetic a(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->c(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;Ly4/b;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$payload"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$rule"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "this$0"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "$ruleType"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "dialog"

    .line 22
    .line 23
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string v0, "<anonymous parameter 1>"

    .line 27
    .line 28
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    invoke-interface {p4}, Ly4/d;->dismiss()V

    .line 35
    .line 36
    .line 37
    invoke-static {p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->N(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)LT2/g;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, p3}, LT2/g;->x(LT2/k;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 5

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->e:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->i:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->j:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->k:LT2/k;

    .line 13
    .line 14
    new-instance v4, Ll2/u0;

    .line 15
    .line 16
    invoke-direct {v4, v0, v1, v2, v3}, Ll2/u0;-><init>(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v4}, LD4/e;->e(Ly4/d$b;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I$b$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
