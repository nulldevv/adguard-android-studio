.class public final synthetic LW3/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:LB6/a;

.field public final synthetic i:LW3/e;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LB6/a;LW3/e;IILkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW3/d;->e:LB6/a;

    .line 5
    .line 6
    iput-object p2, p0, LW3/d;->i:LW3/e;

    .line 7
    .line 8
    iput p3, p0, LW3/d;->j:I

    .line 9
    .line 10
    iput p4, p0, LW3/d;->k:I

    .line 11
    .line 12
    iput-object p5, p0, LW3/d;->l:Lkotlin/jvm/functions/Function1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 6

    .line 1
    iget-object v0, p0, LW3/d;->e:LB6/a;

    .line 2
    .line 3
    iget-object v1, p0, LW3/d;->i:LW3/e;

    .line 4
    .line 5
    iget v2, p0, LW3/d;->j:I

    .line 6
    .line 7
    iget v3, p0, LW3/d;->k:I

    .line 8
    .line 9
    iget-object v4, p0, LW3/d;->l:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-static/range {v0 .. v5}, LW3/e;->c(LB6/a;LW3/e;IILkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
