.class public final synthetic Lp2/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lp2/r;

.field public final synthetic i:LB6/a;


# direct methods
.method public synthetic constructor <init>(Lp2/r;LB6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp2/w;->e:Lp2/r;

    .line 5
    .line 6
    iput-object p2, p0, Lp2/w;->i:LB6/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp2/w;->e:Lp2/r;

    .line 2
    .line 3
    iget-object v1, p0, Lp2/w;->i:LB6/a;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lp2/y;->e(Lp2/r;LB6/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
