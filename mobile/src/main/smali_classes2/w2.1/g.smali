.class public final synthetic Lw2/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:LM5/a;

.field public final synthetic i:Lz/e;

.field public final synthetic j:Lz/e;

.field public final synthetic k:Ly4/p;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(LM5/a;Lz/e;Lz/e;Ly4/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw2/g;->e:LM5/a;

    .line 5
    .line 6
    iput-object p2, p0, Lw2/g;->i:Lz/e;

    .line 7
    .line 8
    iput-object p3, p0, Lw2/g;->j:Lz/e;

    .line 9
    .line 10
    iput-object p4, p0, Lw2/g;->k:Ly4/p;

    .line 11
    .line 12
    iput p5, p0, Lw2/g;->l:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lw2/g;->e:LM5/a;

    .line 2
    .line 3
    iget-object v1, p0, Lw2/g;->i:Lz/e;

    .line 4
    .line 5
    iget-object v2, p0, Lw2/g;->j:Lz/e;

    .line 6
    .line 7
    iget-object v3, p0, Lw2/g;->k:Ly4/p;

    .line 8
    .line 9
    iget v4, p0, Lw2/g;->l:I

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, Lw2/i$a$a$a;->b(LM5/a;Lz/e;Lz/e;Ly4/p;ILandroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
