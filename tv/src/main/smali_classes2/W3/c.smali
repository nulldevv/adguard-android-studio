.class public final synthetic LW3/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:LW3/e;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(LW3/e;ILjava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW3/c;->e:LW3/e;

    .line 5
    .line 6
    iput p2, p0, LW3/c;->i:I

    .line 7
    .line 8
    iput-object p3, p0, LW3/c;->j:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LW3/c;->k:Landroid/os/Bundle;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LW3/c;->e:LW3/e;

    .line 2
    .line 3
    iget v1, p0, LW3/c;->i:I

    .line 4
    .line 5
    iget-object v2, p0, LW3/c;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LW3/c;->k:Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, LW3/e;->b(LW3/e;ILjava/lang/String;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
