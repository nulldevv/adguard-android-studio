.class public final synthetic Ll2/s0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LD4/i;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:LH0/a;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;LH0/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll2/s0;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Ll2/s0;->b:LH0/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ly4/d;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll2/s0;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Ll2/s0;->b:LH0/a;

    .line 4
    .line 5
    check-cast p2, Ly4/b;

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H$a;->a(Landroid/content/Context;LH0/a;Landroid/view/View;Ly4/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
