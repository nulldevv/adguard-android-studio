.class public final synthetic Ld2/K;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ly4/d$b;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/FragmentActivity;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld2/K;->a:Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    iput-object p2, p0, Ld2/K;->b:Landroid/view/View;

    .line 7
    .line 8
    iput p3, p0, Ld2/K;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ly4/d;LD4/j;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ld2/K;->a:Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    iget-object v1, p0, Ld2/K;->b:Landroid/view/View;

    .line 4
    .line 5
    iget v2, p0, Ld2/K;->c:I

    .line 6
    .line 7
    check-cast p1, Ly4/b;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p1, p2}, Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$K$b$a;->a(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;ILy4/b;LD4/j;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
