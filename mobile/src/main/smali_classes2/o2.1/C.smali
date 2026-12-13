.class public final synthetic Lo2/C;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lo2/t0$b;

.field public final synthetic i:Lo2/z0;


# direct methods
.method public synthetic constructor <init>(Lo2/t0$b;Lo2/z0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo2/C;->e:Lo2/t0$b;

    .line 5
    .line 6
    iput-object p2, p0, Lo2/C;->i:Lo2/z0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo2/C;->e:Lo2/t0$b;

    .line 2
    .line 3
    iget-object v1, p0, Lo2/C;->i:Lo2/z0;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lo2/D$a;->a(Lo2/t0$b;Lo2/z0;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
