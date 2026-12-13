.class public final synthetic Lu6/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lu6/q;

.field public final synthetic i:F


# direct methods
.method public synthetic constructor <init>(Lu6/q;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu6/f;->e:Lu6/q;

    .line 5
    .line 6
    iput p2, p0, Lu6/f;->i:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lu6/f;->e:Lu6/q;

    .line 2
    .line 3
    iget v1, p0, Lu6/f;->i:F

    .line 4
    .line 5
    invoke-static {v0, v1}, Lu6/q;->a(Lu6/q;F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
