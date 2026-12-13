.class public final Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;
.super Lkotlin/jvm/internal/r;
.source "AssistantWebsiteActionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/List<",
        "LN4/S<",
        "*>;>;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002*\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "LN4/S;",
        "Le7/E;",
        "invoke",
        "(Ljava/util/List;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

.field public final synthetic i:LI2/m$c;

.field public final synthetic j:Lcom/adguard/android/ui/activity/MainActivity$b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;LI2/m$c;Lcom/adguard/android/ui/activity/MainActivity$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->j:Lcom/adguard/android/ui/activity/MainActivity$b;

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


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->invoke(Ljava/util/List;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;)V"
        }
    .end annotation

    const-string v0, "$this$entities"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$f;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v1}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v3

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v1}, LI2/m$c;->e()J

    move-result-wide v4

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v1}, LI2/m$c;->b()Lt1/c;

    move-result-object v6

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$f;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;JLt1/c;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;->y(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;)LI2/m;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v1}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LI2/m;->C(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$d;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v2}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$a;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v2}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    :goto_0
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$c;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v2}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->j:Lcom/adguard/android/ui/activity/MainActivity$b;

    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$c;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v0}, LI2/m$c;->b()Lt1/c;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 8
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$e;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v2}, LI2/m$c;->c()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->i:LI2/m$c;

    invoke-virtual {v3}, LI2/m$c;->b()Lt1/c;

    move-result-object v3

    invoke-virtual {v3}, Lt1/c;->e()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->j:Lcom/adguard/android/ui/activity/MainActivity$b;

    invoke-direct {v0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_1
    new-instance v0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$b;

    iget-object v1, p0, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$g$a;->e:Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;

    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
