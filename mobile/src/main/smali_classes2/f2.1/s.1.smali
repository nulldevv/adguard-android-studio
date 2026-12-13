.class public final synthetic Lf2/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lf2/t;

.field public final synthetic i:Z

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lf2/t;ZLandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/s;->e:Lf2/t;

    .line 5
    .line 6
    iput-boolean p2, p0, Lf2/s;->i:Z

    .line 7
    .line 8
    iput-object p3, p0, Lf2/s;->j:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/s;->e:Lf2/t;

    .line 2
    .line 3
    iget-boolean v1, p0, Lf2/s;->i:Z

    .line 4
    .line 5
    iget-object v2, p0, Lf2/s;->j:Landroid/view/View;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lf2/t$a;->a(Lf2/t;ZLandroid/view/View;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
