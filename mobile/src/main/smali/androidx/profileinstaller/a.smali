.class public final synthetic Landroidx/profileinstaller/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/profileinstaller/DeviceProfileWriter;

.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/profileinstaller/DeviceProfileWriter;ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/profileinstaller/a;->e:Landroidx/profileinstaller/DeviceProfileWriter;

    .line 5
    .line 6
    iput p2, p0, Landroidx/profileinstaller/a;->i:I

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/profileinstaller/a;->j:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/profileinstaller/a;->e:Landroidx/profileinstaller/DeviceProfileWriter;

    .line 2
    .line 3
    iget v1, p0, Landroidx/profileinstaller/a;->i:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/profileinstaller/a;->j:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Landroidx/profileinstaller/DeviceProfileWriter;->a(Landroidx/profileinstaller/DeviceProfileWriter;ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
