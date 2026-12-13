.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;
.super Lkotlin/jvm/internal/r;
.source "ExtensionEditorFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/v$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/v$b;",
        "conf",
        "Le7/E;",
        "a",
        "(LI2/v$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->i:Landroid/view/View;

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


# virtual methods
.method public final a(LI2/v$b;)V
    .locals 7

    .line 1
    const-string v0, "conf"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lh5/a;->a:Lh5/a;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;->F(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v2, 0x1

    .line 15
    new-array v2, v2, [Landroid/view/View;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    aput-object v0, v2, v3

    .line 19
    .line 20
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->i:Landroid/view/View;

    .line 21
    .line 22
    sget v3, Le/f;->u2:I

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->i:Landroid/view/View;

    .line 29
    .line 30
    sget v4, Le/f;->v8:I

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    filled-new-array {v0, v3}, [Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    new-instance v6, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c$a;

    .line 41
    .line 42
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 43
    .line 44
    invoke-direct {v6, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;)V

    .line 45
    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    const/4 v5, 0x1

    .line 49
    invoke-virtual/range {v1 .. v6}, Lh5/a;->o([Landroid/view/View;Z[Landroid/view/View;ZLt7/a;)Landroid/animation/Animator;

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;

    .line 53
    .line 54
    invoke-static {v0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;->J(Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment;LI2/v$b;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/v$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionEditorFragment$c;->a(LI2/v$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
