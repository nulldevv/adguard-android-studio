.class public final LI2/W$i;
.super Lkotlin/jvm/internal/r;
.source "QuickActionsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/W;->q(ILI2/W$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/W$i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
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
.field public final synthetic e:LI2/W$c;

.field public final synthetic i:LI2/W;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LI2/W$c;LI2/W;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/W$i;->e:LI2/W$c;

    .line 2
    .line 3
    iput-object p2, p0, LI2/W$i;->i:LI2/W;

    .line 4
    .line 5
    iput p3, p0, LI2/W$i;->j:I

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/W$i;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/W$i;->e:LI2/W$c;

    sget-object v1, LI2/W$i$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 3
    :pswitch_0
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$i;->j:I

    invoke-interface {v0, v1}, LH/x;->y8(I)Z

    goto :goto_0

    .line 4
    :pswitch_1
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$i;->j:I

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, LH/x;->e5(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    goto :goto_0

    .line 5
    :pswitch_2
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$i;->j:I

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, LH/x;->e5(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    goto :goto_0

    .line 6
    :pswitch_3
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$i;->j:I

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, LH/x;->U6(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    goto :goto_0

    .line 7
    :pswitch_4
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/W$i;->j:I

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, LH/x;->U6(ILjava/lang/Boolean;)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 8
    :goto_0
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->i(LI2/W;)Ljava/util/HashMap;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LI2/W$i;->i:LI2/W;

    invoke-static {v0}, LI2/W;->g(LI2/W;)LH/x;

    move-result-object v0

    invoke-interface {v0}, LH/x;->F8()Ljava/util/Map;

    move-result-object v0

    .line 9
    :goto_1
    iget-object v1, p0, LI2/W$i;->i:LI2/W;

    const/4 v2, 0x0

    invoke-static {v1, v0, v2}, LI2/W;->m(LI2/W;Ljava/util/Map;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
