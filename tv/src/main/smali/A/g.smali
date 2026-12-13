.class public final synthetic LA/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/corelibs/proxy/DownloadHelper;


# instance fields
.field public final synthetic a:LA/h;


# direct methods
.method public synthetic constructor <init>(LA/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA/g;->a:LA/h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final download(Ljava/lang/String;Ljava/io/OutputStream;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA/g;->a:LA/h;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, LA/h;->V1(LA/h;Ljava/lang/String;Ljava/io/OutputStream;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
