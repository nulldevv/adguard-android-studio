.class public final synthetic Lu6/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lu6/q;

.field public final synthetic i:Lu6/a;


# direct methods
.method public synthetic constructor <init>(Lu6/q;Lu6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu6/h;->e:Lu6/q;

    .line 5
    .line 6
    iput-object p2, p0, Lu6/h;->i:Lu6/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu6/h;->e:Lu6/q;

    .line 2
    .line 3
    iget-object v1, p0, Lu6/h;->i:Lu6/a;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lu6/q;->d(Lu6/q;Lu6/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
