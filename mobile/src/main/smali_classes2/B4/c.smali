.class public final synthetic LB4/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:LE4/g;

.field public final synthetic i:Ly4/p;

.field public final synthetic j:LD4/m;


# direct methods
.method public synthetic constructor <init>(LE4/g;Ly4/p;LD4/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB4/c;->e:LE4/g;

    .line 5
    .line 6
    iput-object p2, p0, LB4/c;->i:Ly4/p;

    .line 7
    .line 8
    iput-object p3, p0, LB4/c;->j:LD4/m;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, LB4/c;->e:LE4/g;

    .line 2
    .line 3
    iget-object v1, p0, LB4/c;->i:Ly4/p;

    .line 4
    .line 5
    iget-object v2, p0, LB4/c;->j:LD4/m;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, LB4/d;->f(LE4/g;Ly4/p;LD4/m;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
