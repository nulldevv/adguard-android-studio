.class public final synthetic LI3/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroid/view/ViewGroup;

.field public final synthetic i:LI3/k;

.field public final synthetic j:Lz3/n;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroid/view/ViewGroup;LI3/k;Lz3/n;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/j;->e:Landroid/view/ViewGroup;

    .line 5
    .line 6
    iput-object p2, p0, LI3/j;->i:LI3/k;

    .line 7
    .line 8
    iput-object p3, p0, LI3/j;->j:Lz3/n;

    .line 9
    .line 10
    iput p4, p0, LI3/j;->k:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LI3/j;->e:Landroid/view/ViewGroup;

    .line 2
    .line 3
    iget-object v1, p0, LI3/j;->i:LI3/k;

    .line 4
    .line 5
    iget-object v2, p0, LI3/j;->j:Lz3/n;

    .line 6
    .line 7
    iget v3, p0, LI3/j;->k:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LI3/k;->l(Landroid/view/ViewGroup;LI3/k;Lz3/n;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
