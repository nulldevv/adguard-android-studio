.class public final Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;
.super LZ4/m;
.source "RequestDetailsFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$h;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$k;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;,
        Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$m;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\r\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u0000 \u00cf\u00012\u00020\u0001:\u0018\u00d0\u0001\u00d1\u0001\u00d2\u0001\u00d3\u0001\u00d4\u0001\u00d5\u0001\u00d6\u0001\u00d7\u0001\u00d8\u0001\u00d9\u0001\u00ab\u0001\u00b1\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0005\u001a\u0006\u0012\u0002\u0008\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0001\u0010\u0012\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J+\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0013\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u0014\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00060\u001cR\u00020\u0000*\u00020\u00082\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00060\u001fR\u00020\u0000*\u00020\rH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00060\u001fR\u00020\u0000*\u00020\rH\u0002\u00a2\u0006\u0004\u0008\"\u0010!J\u0017\u0010#\u001a\u00060\u001fR\u00020\u0000*\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008#\u0010$J!\u0010&\u001a\u00060\u001fR\u00020\u0000*\u00020\r2\u0008\u0008\u0001\u0010%\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u001b\u0010(\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\u001b\u0010*\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u0008*\u0010)J\u001b\u0010,\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0004\u0008,\u0010-J%\u0010.\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\u00082\u0008\u0008\u0001\u0010%\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u001b\u00100\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u00080\u0010)J\u001b\u00101\u001a\u0008\u0018\u00010\u001fR\u00020\u0000*\u0004\u0018\u00010\u0008H\u0002\u00a2\u0006\u0004\u00081\u0010)J\u001b\u00104\u001a\u0008\u0018\u000103R\u00020\u0000*\u0004\u0018\u000102H\u0002\u00a2\u0006\u0004\u00084\u00105J\u001b\u00108\u001a\u0008\u0018\u000107R\u00020\u0000*\u0004\u0018\u000106H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0013\u0010;\u001a\u00020\u0015*\u00020:H\u0002\u00a2\u0006\u0004\u0008;\u0010<J\u001d\u0010@\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0>*\u00020=H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u0019\u0010B\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010?*\u00020=H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ-\u0010F\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020D2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008F\u0010GJ%\u0010I\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020H2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008I\u0010JJ%\u0010L\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020K2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008L\u0010MJ%\u0010O\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020N2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008O\u0010PJ%\u0010R\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020Q2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008R\u0010SJ%\u0010U\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020T2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008U\u0010VJ%\u0010X\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020W2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008X\u0010YJ%\u0010[\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020Z2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008[\u0010\\J%\u0010^\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020]2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008^\u0010_J\u001d\u0010a\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020`H\u0002\u00a2\u0006\u0004\u0008a\u0010bJ\u001d\u0010d\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020cH\u0002\u00a2\u0006\u0004\u0008d\u0010eJ\u001d\u0010g\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020fH\u0002\u00a2\u0006\u0004\u0008g\u0010hJ\u001d\u0010j\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020iH\u0002\u00a2\u0006\u0004\u0008j\u0010kJ\u001d\u0010m\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020lH\u0002\u00a2\u0006\u0004\u0008m\u0010nJ\u001d\u0010p\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\u00020oH\u0002\u00a2\u0006\u0004\u0008p\u0010qJ-\u0010v\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010?*\u00020o2\u0008\u0010s\u001a\u0004\u0018\u00010r2\u0008\u0010u\u001a\u0004\u0018\u00010tH\u0002\u00a2\u0006\u0004\u0008v\u0010wJ!\u0010z\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010?*\u00020o2\u0006\u0010y\u001a\u00020xH\u0002\u00a2\u0006\u0004\u0008z\u0010{J\u0019\u0010|\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010?*\u00020`H\u0002\u00a2\u0006\u0004\u0008|\u0010}J&\u0010\u007f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0>*\u00020~2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J>\u0010\u0083\u0001\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030?0E*\n\u0012\u0004\u0012\u00020r\u0018\u00010>2\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u00020r\u0012\u0004\u0012\u00020t0\u0081\u0001H\u0002\u00a2\u0006\u0006\u0008\u0083\u0001\u0010\u0084\u0001J!\u0010\u0086\u0001\u001a\u00030\u0085\u0001*\u00020r2\u0008\u0010u\u001a\u0004\u0018\u00010tH\u0002\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001JF\u0010\u008f\u0001\u001a\u00030\u008b\u00012\u0006\u0010s\u001a\u00020\u00082\u0008\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0015\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00012\u0008\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u0090\u0001JF\u0010\u0091\u0001\u001a\u00030\u008b\u00012\u0006\u0010s\u001a\u00020\u00082\u0008\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0015\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0005\u0012\u00030\u008b\u00010\u008a\u00012\u0008\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0090\u0001JE\u0010\u0096\u0001\u001a\u00030\u008b\u00012\t\u0008\u0001\u0010\u0092\u0001\u001a\u00020\u00062\t\u0008\u0001\u0010\u0093\u0001\u001a\u00020\u00062\u0008\u0010\u0095\u0001\u001a\u00030\u0094\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0006\u0008\u0096\u0001\u0010\u0097\u0001J&\u0010\u0099\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0098\u0001\u001a\u0002022\u0008\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002\u00a2\u0006\u0006\u0008\u0099\u0001\u0010\u009a\u0001J\u001b\u0010\u009b\u0001\u001a\u00030\u008b\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0006\u0008\u009b\u0001\u0010\u009c\u0001J7\u0010\u00a3\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0008\u0010\u009e\u0001\u001a\u00030\u009d\u00012\n\u0010\u00a0\u0001\u001a\u0005\u0018\u00010\u009f\u00012\n\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u00a1\u0001H\u0016\u00a2\u0006\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001J)\u0010\u00a6\u0001\u001a\u00030\u008b\u00012\u0008\u0010\u00a5\u0001\u001a\u00030\u008d\u00012\n\u0010\u00a2\u0001\u001a\u0005\u0018\u00010\u00a1\u0001H\u0016\u00a2\u0006\u0006\u0008\u00a6\u0001\u0010\u00a7\u0001J\u0012\u0010\u00a8\u0001\u001a\u00030\u008b\u0001H\u0016\u00a2\u0006\u0005\u0008\u00a8\u0001\u0010\u0003J\u0012\u0010\u00a9\u0001\u001a\u00030\u008b\u0001H\u0016\u00a2\u0006\u0005\u0008\u00a9\u0001\u0010\u0003R!\u0010\u00af\u0001\u001a\u00030\u00aa\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00ab\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00ad\u0001\u0010\u00ae\u0001R!\u0010\u00b4\u0001\u001a\u00030\u00b0\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00b1\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001R.\u0010\u00ba\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0008\u0012\u0005\u0012\u00030\u00b6\u00010\u00b5\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00b7\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00b8\u0001\u0010\u00b9\u0001R!\u0010\u00bf\u0001\u001a\u00030\u00bb\u00018BX\u0082\u0084\u0002\u00a2\u0006\u0010\n\u0006\u0008\u00bc\u0001\u0010\u00ac\u0001\u001a\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R\u001a\u0010\u00c3\u0001\u001a\u00030\u00c0\u00018\u0002@\u0002X\u0082.\u00a2\u0006\u0008\n\u0006\u0008\u00c1\u0001\u0010\u00c2\u0001R\u001a\u0010\u00c7\u0001\u001a\u00030\u00c4\u00018\u0002@\u0002X\u0082.\u00a2\u0006\u0008\n\u0006\u0008\u00c5\u0001\u0010\u00c6\u0001R\u0019\u0010\u00ca\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00c8\u0001\u0010\u00c9\u0001R\u001c\u0010\u00ce\u0001\u001a\u0005\u0018\u00010\u00cb\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00cc\u0001\u0010\u00cd\u0001\u00a8\u0006\u00da\u0001"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;",
        "LZ4/m;",
        "<init>",
        "()V",
        "LT2/g$b$b;",
        "configuration",
        "",
        "uid",
        "",
        "label",
        "LN4/Q;",
        "N0",
        "(LT2/g$b$b;ILjava/lang/String;)LN4/Q;",
        "",
        "bytesSent",
        "bytesReceived",
        "u0",
        "(JJ)Ljava/lang/String;",
        "valueId",
        "coloredValueId",
        "valueColorAttrRes",
        "",
        "w0",
        "(III)Ljava/lang/CharSequence;",
        "value",
        "x0",
        "(Ljava/lang/String;II)Ljava/lang/CharSequence;",
        "startTime",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;",
        "s0",
        "(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "a0",
        "(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "e0",
        "d0",
        "(I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "title",
        "Y",
        "(JI)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "c0",
        "(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "q0",
        "Ljava/net/InetSocketAddress;",
        "b0",
        "(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "Z",
        "(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;",
        "t0",
        "p0",
        "LH0/a;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;",
        "n0",
        "(LH0/a;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;",
        "Lcom/adguard/dnslibs/proxy/DnsBlockingReason;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;",
        "X",
        "(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;",
        "Lcom/adguard/corelibs/proxy/RequestStatus;",
        "V",
        "(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;",
        "LG/h;",
        "",
        "LN4/S;",
        "H0",
        "(LG/h;)[LN4/S;",
        "v0",
        "(LG/h;)LN4/S;",
        "LT2/g$b$b$a;",
        "",
        "y0",
        "(LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$b;",
        "z0",
        "(LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$c;",
        "A0",
        "(LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$d;",
        "B0",
        "(LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$i;",
        "G0",
        "(LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$g;",
        "E0",
        "(LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$h;",
        "F0",
        "(LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$f;",
        "D0",
        "(LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List;",
        "LT2/g$b$b$e;",
        "C0",
        "(LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List;",
        "LG/h$k;",
        "g0",
        "(LG/h$k;)Ljava/util/List;",
        "LG/h$r;",
        "j0",
        "(LG/h$r;)Ljava/util/List;",
        "LG/h$d;",
        "f0",
        "(LG/h$d;)Ljava/util/List;",
        "LG/h$n;",
        "h0",
        "(LG/h$n;)Ljava/util/List;",
        "LG/h$s;",
        "k0",
        "(LG/h$s;)Ljava/util/List;",
        "LG/h$o;",
        "i0",
        "(LG/h$o;)Ljava/util/List;",
        "Lcom/adguard/filter/NativeFilterRule;",
        "rule",
        "LT2/c;",
        "filterRuleAction",
        "l0",
        "(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;",
        "Landroid/content/Context;",
        "context",
        "o0",
        "(LG/h$o;Landroid/content/Context;)LN4/S;",
        "W",
        "(LG/h$k;)LN4/S;",
        "LG/h$c;",
        "I0",
        "(LG/h$c;I)[LN4/S;",
        "",
        "actionsByRule",
        "r0",
        "([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;",
        "Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;",
        "m0",
        "(Lcom/adguard/filter/NativeFilterRule;LT2/c;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;",
        "LT2/k;",
        "ruleType",
        "Lkotlin/Function1;",
        "Le7/E;",
        "payload",
        "Landroid/view/View;",
        "sourceView",
        "R0",
        "(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V",
        "P0",
        "titleId",
        "messageId",
        "LH/w;",
        "strategy",
        "O0",
        "(IILH/w;ILandroid/view/View;)V",
        "originalCertificateInfo",
        "Q0",
        "(LH0/a;Landroid/view/View;)V",
        "M0",
        "(I)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onDestroyView",
        "Lm3/e;",
        "k",
        "Le7/g;",
        "w",
        "()Lm3/e;",
        "bus",
        "Lm3/N;",
        "l",
        "K0",
        "()Lm3/N;",
        "threading",
        "Lx5/n;",
        "LE5/b;",
        "m",
        "J0",
        "()Lx5/n;",
        "iconsCache",
        "LT2/g;",
        "n",
        "L0",
        "()LT2/g;",
        "vm",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "o",
        "Landroidx/recyclerview/widget/RecyclerView;",
        "recyclerView",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "p",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "progress",
        "q",
        "J",
        "eventId",
        "Lb5/a;",
        "r",
        "Lb5/a;",
        "filterRuleSnack",
        "s",
        "a",
        "b",
        "c",
        "d",
        "e",
        "f",
        "g",
        "h",
        "i",
        "j",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final s:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c;


# instance fields
.field public final k:Le7/g;

.field public final l:Le7/g;

.field public final m:Le7/g;

.field public final n:Le7/g;

.field public o:Landroidx/recyclerview/widget/RecyclerView;

.field public p:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public q:J

.field public r:Lb5/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s:Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$c;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LZ4/m;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$J;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$J;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->k:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$K;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$K;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$L;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$L;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->m:Le7/g;

    .line 39
    .line 40
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$M;

    .line 41
    .line 42
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$M;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$N;

    .line 46
    .line 47
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$N;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 48
    .line 49
    .line 50
    sget-object v3, Le7/k;->NONE:Le7/k;

    .line 51
    .line 52
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$O;

    .line 53
    .line 54
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$O;-><init>(Lt7/a;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v3, v4}, Le7/h;->a(Le7/k;Lt7/a;)Le7/g;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-class v3, LT2/g;

    .line 62
    .line 63
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$P;

    .line 68
    .line 69
    invoke-direct {v4, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$P;-><init>(Le7/g;)V

    .line 70
    .line 71
    .line 72
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$Q;

    .line 73
    .line 74
    invoke-direct {v5, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$Q;-><init>(Lt7/a;Le7/g;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p0, v3, v4, v5, v0}, Landroidx/fragment/app/FragmentViewModelLazyKt;->createViewModelLazy(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lt7/a;Lt7/a;Lt7/a;)Le7/g;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->n:Le7/g;

    .line 82
    .line 83
    const-wide/16 v0, -0x1

    .line 84
    .line 85
    iput-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q:J

    .line 86
    .line 87
    return-void
.end method

.method public static final synthetic A(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->y0(LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic B(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->z0(LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->A0(LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->B0(LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->C0(LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->D0(LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->E0(LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic H(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->F0(LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic I(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->G0(LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic J(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lb5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r:Lb5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic K(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    return-object p0
.end method

.method private final K0()Lm3/N;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final synthetic L(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->o:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic M(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/N;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->K0()Lm3/N;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final M0(I)V
    .locals 3

    .line 1
    sget v0, Le/f;->A:I

    .line 2
    .line 3
    new-instance v1, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "uid"

    .line 9
    .line 10
    invoke-virtual {v1, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lz/e;->StatisticsScreen:Lz/e;

    .line 14
    .line 15
    invoke-static {v1, p1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    sget-object p1, Le7/E;->a:Le7/E;

    .line 19
    .line 20
    invoke-virtual {p0, v0, v1}, LZ4/k;->o(ILandroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static final synthetic N(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)LT2/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic O(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->M0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic P(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lb5/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r:Lb5/a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic Q(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b;ILjava/lang/String;)LN4/Q;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->N0(LT2/g$b$b;ILjava/lang/String;)LN4/Q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic R(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IILH/w;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->O0(IILH/w;ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->P0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic T(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH0/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Q0(LH0/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic U(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->R0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final w()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->k:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final synthetic x(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)Lm3/e;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic y(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;III)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic z(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;II)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->x0(Ljava/lang/String;II)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final A0(LT2/g$b$b$c;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$c;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$f;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$f;->e()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/h$f;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$f;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    move-object v2, p0

    .line 33
    move-object v6, p2

    .line 34
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 42
    .line 43
    sget v3, Le/l;->Xx:I

    .line 44
    .line 45
    sget v4, Le/l;->Yx:I

    .line 46
    .line 47
    sget v5, Le/l;->ay:I

    .line 48
    .line 49
    sget v6, Le/b;->G:I

    .line 50
    .line 51
    move-object v1, p2

    .line 52
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 59
    .line 60
    sget v1, Le/l;->zw:I

    .line 61
    .line 62
    sget v2, Le/l;->ww:I

    .line 63
    .line 64
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    check-cast p2, LG/h$f;

    .line 75
    .line 76
    invoke-virtual {p2}, LG/h$f;->c()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, LG/h$f;

    .line 92
    .line 93
    invoke-virtual {p2}, LG/h$f;->f()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, LG/h$f;

    .line 109
    .line 110
    invoke-virtual {p2}, LG/h$f;->b()Ljava/net/InetSocketAddress;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, LG/h$f;

    .line 126
    .line 127
    invoke-virtual {p2}, LG/h$f;->a()J

    .line 128
    .line 129
    .line 130
    move-result-wide v1

    .line 131
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    check-cast p2, LG/h$f;

    .line 143
    .line 144
    invoke-virtual {p2}, LG/h$f;->d()J

    .line 145
    .line 146
    .line 147
    move-result-wide v1

    .line 148
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    new-array p1, p1, [LN4/S;

    .line 171
    .line 172
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    return-object p1
.end method

.method public final B0(LT2/g$b$b$d;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$d;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$h;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$h;->e()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/h$h;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$h;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    move-object v2, p0

    .line 33
    move-object v6, p2

    .line 34
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 42
    .line 43
    sget v1, Le/l;->Xx:I

    .line 44
    .line 45
    sget v2, Le/l;->Zx:I

    .line 46
    .line 47
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 54
    .line 55
    sget v1, Le/l;->zw:I

    .line 56
    .line 57
    sget v2, Le/l;->ww:I

    .line 58
    .line 59
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    check-cast p2, LG/h$h;

    .line 70
    .line 71
    invoke-virtual {p2}, LG/h$h;->c()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, LG/h$h;

    .line 87
    .line 88
    invoke-virtual {p2}, LG/h$h;->g()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    check-cast p2, LG/h$h;

    .line 104
    .line 105
    invoke-virtual {p2}, LG/h$h;->b()Ljava/net/InetSocketAddress;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, LG/h$h;

    .line 121
    .line 122
    invoke-virtual {p2}, LG/h$h;->a()J

    .line 123
    .line 124
    .line 125
    move-result-wide v1

    .line 126
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    check-cast p2, LG/h$h;

    .line 138
    .line 139
    invoke-virtual {p2}, LG/h$h;->d()J

    .line 140
    .line 141
    .line 142
    move-result-wide v1

    .line 143
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    check-cast p2, LG/h$h;

    .line 155
    .line 156
    invoke-virtual {p2}, LG/h$h;->h()J

    .line 157
    .line 158
    .line 159
    move-result-wide v1

    .line 160
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    check-cast p2, LG/h$h;

    .line 165
    .line 166
    invoke-virtual {p2}, LG/h$h;->f()J

    .line 167
    .line 168
    .line 169
    move-result-wide v3

    .line 170
    invoke-virtual {p0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->u0(JJ)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    new-array p1, p1, [LN4/S;

    .line 197
    .line 198
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    return-object p1
.end method

.method public final C0(LT2/g$b$b$e;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$e;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$k;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$k;->b()LG/a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, LG/a;->e()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, LG/h$k;

    .line 27
    .line 28
    invoke-virtual {v1}, LG/h$k;->b()LG/a;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, LG/a;->j()J

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    move-object v2, p0

    .line 41
    move-object v6, p2

    .line 42
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 50
    .line 51
    sget v1, Le/l;->Xx:I

    .line 52
    .line 53
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, LG/h$k;

    .line 58
    .line 59
    invoke-virtual {v2}, LG/h$k;->a()Lcom/adguard/corelibs/proxy/RequestStatus;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 74
    .line 75
    sget v1, Le/l;->zw:I

    .line 76
    .line 77
    sget v3, Le/l;->pw:I

    .line 78
    .line 79
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, LG/h$k;

    .line 84
    .line 85
    invoke-virtual {v2}, LG/h$k;->b()LG/a;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v2}, LG/a;->g()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    const/4 v6, 0x4

    .line 98
    const/4 v7, 0x0

    .line 99
    const/4 v5, 0x0

    .line 100
    move-object v2, p0

    .line 101
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    check-cast p2, LG/h$k;

    .line 116
    .line 117
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->W(LG/h$k;)LN4/S;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    check-cast p2, LG/h$k;

    .line 129
    .line 130
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {p2}, LG/a;->b()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    invoke-static {p2}, Lm2/b;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    check-cast p2, LG/h$k;

    .line 154
    .line 155
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    invoke-virtual {p2}, LG/a;->k()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    sget v1, Le/l;->sw:I

    .line 164
    .line 165
    invoke-virtual {p0, p2, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    check-cast p2, LG/h$k;

    .line 177
    .line 178
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    invoke-virtual {p2}, LG/a;->h()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    sget v1, Le/l;->Ux:I

    .line 187
    .line 188
    invoke-virtual {p0, p2, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    check-cast p2, LG/h$k;

    .line 200
    .line 201
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p2}, LG/a;->a()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    sget v1, Le/l;->gw:I

    .line 210
    .line 211
    invoke-virtual {p0, p2, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    check-cast p2, LG/h$k;

    .line 223
    .line 224
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    invoke-virtual {p2}, LG/a;->d()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    sget v1, Le/l;->qw:I

    .line 233
    .line 234
    invoke-virtual {p0, p2, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    check-cast p2, LG/h$k;

    .line 246
    .line 247
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    invoke-virtual {p2}, LG/a;->j()J

    .line 252
    .line 253
    .line 254
    move-result-wide v1

    .line 255
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 256
    .line 257
    .line 258
    move-result-object p2

    .line 259
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    check-cast p2, LG/h$k;

    .line 267
    .line 268
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    invoke-virtual {p2}, LG/a;->c()I

    .line 273
    .line 274
    .line 275
    move-result p2

    .line 276
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->d0(I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 284
    .line 285
    .line 286
    move-result-object p2

    .line 287
    check-cast p2, LG/h$k;

    .line 288
    .line 289
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p2}, LG/a;->i()J

    .line 294
    .line 295
    .line 296
    move-result-wide v1

    .line 297
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    check-cast p2, LG/h$k;

    .line 302
    .line 303
    invoke-virtual {p2}, LG/h$k;->b()LG/a;

    .line 304
    .line 305
    .line 306
    move-result-object p2

    .line 307
    invoke-virtual {p2}, LG/a;->f()J

    .line 308
    .line 309
    .line 310
    move-result-wide v3

    .line 311
    invoke-virtual {p0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->u0(JJ)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p2

    .line 315
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 316
    .line 317
    .line 318
    move-result-object p2

    .line 319
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 334
    .line 335
    .line 336
    move-result p1

    .line 337
    new-array p1, p1, [LN4/S;

    .line 338
    .line 339
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 344
    .line 345
    .line 346
    move-result-object p1

    .line 347
    return-object p1
.end method

.method public final D0(LT2/g$b$b$f;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$f;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LG/h$n;

    .line 12
    .line 13
    invoke-virtual {v1}, LG/h$n;->j()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LG/h$n;

    .line 22
    .line 23
    invoke-virtual {v1}, LG/h$n;->d()J

    .line 24
    .line 25
    .line 26
    move-result-wide v4

    .line 27
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    move-object v2, p0

    .line 32
    move-object v6, p2

    .line 33
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 41
    .line 42
    sget v1, Le/l;->Xx:I

    .line 43
    .line 44
    sget-object v2, Lcom/adguard/corelibs/proxy/RequestStatus;->MODIFIED_META:Lcom/adguard/corelibs/proxy/RequestStatus;

    .line 45
    .line 46
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 57
    .line 58
    sget v1, Le/l;->zw:I

    .line 59
    .line 60
    sget v2, Le/l;->xw:I

    .line 61
    .line 62
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    check-cast p2, LG/h$n;

    .line 73
    .line 74
    invoke-virtual {p2}, LG/h$n;->e()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    check-cast p2, LG/h$n;

    .line 90
    .line 91
    invoke-virtual {p2}, LG/h$n;->l()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    check-cast p2, LG/h$n;

    .line 107
    .line 108
    invoke-virtual {p2}, LG/h$n;->d()J

    .line 109
    .line 110
    .line 111
    move-result-wide v1

    .line 112
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    new-array p1, p1, [LN4/S;

    .line 135
    .line 136
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    return-object p1
.end method

.method public final E0(LT2/g$b$b$g;Ljava/lang/String;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$g;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v1, Lkotlin/jvm/internal/K;

    .line 13
    .line 14
    const/16 v2, 0x15

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LG/h$o;

    .line 24
    .line 25
    invoke-virtual {v2}, LG/h$o;->b()LG/p;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, LG/p;->m()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, LG/h$o;

    .line 38
    .line 39
    invoke-virtual {v2}, LG/h$o;->b()LG/p;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v2}, LG/p;->e()J

    .line 44
    .line 45
    .line 46
    move-result-wide v5

    .line 47
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    move-object v3, p0

    .line 52
    move-object v7, p2

    .line 53
    invoke-virtual/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 61
    .line 62
    sget v2, Le/l;->Xx:I

    .line 63
    .line 64
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    check-cast v3, LG/h$o;

    .line 69
    .line 70
    invoke-virtual {v3}, LG/h$o;->a()Lcom/adguard/corelibs/proxy/RequestStatus;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {p0, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    invoke-direct {p2, p0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 85
    .line 86
    sget v2, Le/l;->zw:I

    .line 87
    .line 88
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    check-cast v3, LG/h$o;

    .line 93
    .line 94
    invoke-virtual {v3}, LG/h$o;->b()LG/p;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, LG/p;->z()LG/q;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-static {v3, v0}, Lm2/b;->h(LG/q;Landroid/content/Context;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-direct {p2, p0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    check-cast p2, LG/h$o;

    .line 117
    .line 118
    invoke-virtual {p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->o0(LG/h$o;Landroid/content/Context;)LN4/S;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, LG/h$o;

    .line 130
    .line 131
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p2}, LG/p;->g()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    check-cast p2, LG/h$o;

    .line 151
    .line 152
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-virtual {p2}, LG/p;->s()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    check-cast p2, LG/h$o;

    .line 172
    .line 173
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 174
    .line 175
    .line 176
    move-result-object p2

    .line 177
    invoke-virtual {p2}, LG/p;->f()Ljava/net/InetSocketAddress;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 182
    .line 183
    .line 184
    move-result-object p2

    .line 185
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    check-cast p2, LG/h$o;

    .line 193
    .line 194
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, LG/p;->l()Ljava/util/EnumSet;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    const/4 v2, 0x0

    .line 203
    if-eqz p2, :cond_1

    .line 204
    .line 205
    invoke-static {p2, v0}, Lm2/b;->c(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    goto :goto_0

    .line 210
    :cond_1
    move-object p2, v2

    .line 211
    :goto_0
    sget v3, Le/l;->mx:I

    .line 212
    .line 213
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    check-cast p2, LG/h$o;

    .line 225
    .line 226
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    invoke-virtual {p2}, LG/p;->k()Ljava/util/EnumSet;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    if-eqz p2, :cond_2

    .line 235
    .line 236
    invoke-static {p2, v0}, Lm2/b;->b(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    goto :goto_1

    .line 241
    :cond_2
    move-object p2, v2

    .line 242
    :goto_1
    sget v3, Le/l;->lx:I

    .line 243
    .line 244
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    check-cast p2, LG/h$o;

    .line 256
    .line 257
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-virtual {p2}, LG/p;->e()J

    .line 262
    .line 263
    .line 264
    move-result-wide v3

    .line 265
    invoke-virtual {p0, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    check-cast p2, LG/h$o;

    .line 277
    .line 278
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 279
    .line 280
    .line 281
    move-result-object p2

    .line 282
    invoke-virtual {p2}, LG/p;->h()J

    .line 283
    .line 284
    .line 285
    move-result-wide v3

    .line 286
    invoke-virtual {p0, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    check-cast p2, LG/h$o;

    .line 298
    .line 299
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 300
    .line 301
    .line 302
    move-result-object p2

    .line 303
    invoke-virtual {p2}, LG/p;->v()J

    .line 304
    .line 305
    .line 306
    move-result-wide v3

    .line 307
    sget p2, Le/l;->Mv:I

    .line 308
    .line 309
    invoke-virtual {p0, v3, v4, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Y(JI)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 310
    .line 311
    .line 312
    move-result-object p2

    .line 313
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    check-cast p2, LG/h$o;

    .line 321
    .line 322
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    invoke-virtual {p2}, LG/p;->i()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object p2

    .line 330
    sget v3, Le/l;->kx:I

    .line 331
    .line 332
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 333
    .line 334
    .line 335
    move-result-object p2

    .line 336
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    check-cast p2, LG/h$o;

    .line 344
    .line 345
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    invoke-virtual {p2}, LG/p;->q()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p2

    .line 353
    sget v3, Le/l;->Sx:I

    .line 354
    .line 355
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 356
    .line 357
    .line 358
    move-result-object p2

    .line 359
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 363
    .line 364
    .line 365
    move-result-object p2

    .line 366
    check-cast p2, LG/h$o;

    .line 367
    .line 368
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 369
    .line 370
    .line 371
    move-result-object p2

    .line 372
    invoke-virtual {p2}, LG/p;->p()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object p2

    .line 376
    sget v3, Le/l;->Rx:I

    .line 377
    .line 378
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 379
    .line 380
    .line 381
    move-result-object p2

    .line 382
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 386
    .line 387
    .line 388
    move-result-object p2

    .line 389
    check-cast p2, LG/h$o;

    .line 390
    .line 391
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 392
    .line 393
    .line 394
    move-result-object p2

    .line 395
    invoke-virtual {p2}, LG/p;->t()Ljava/util/EnumSet;

    .line 396
    .line 397
    .line 398
    move-result-object p2

    .line 399
    if-eqz p2, :cond_3

    .line 400
    .line 401
    invoke-static {p2, v0}, Lm2/b;->f(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object p2

    .line 405
    goto :goto_2

    .line 406
    :cond_3
    move-object p2, v2

    .line 407
    :goto_2
    sget v3, Le/l;->Nv:I

    .line 408
    .line 409
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 417
    .line 418
    .line 419
    move-result-object p2

    .line 420
    check-cast p2, LG/h$o;

    .line 421
    .line 422
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 423
    .line 424
    .line 425
    move-result-object p2

    .line 426
    invoke-virtual {p2}, LG/p;->d()Ljava/util/EnumSet;

    .line 427
    .line 428
    .line 429
    move-result-object p2

    .line 430
    if-eqz p2, :cond_4

    .line 431
    .line 432
    invoke-static {p2, v0}, Lm2/b;->a(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object p2

    .line 436
    goto :goto_3

    .line 437
    :cond_4
    move-object p2, v2

    .line 438
    :goto_3
    sget v3, Le/l;->hy:I

    .line 439
    .line 440
    invoke-virtual {p0, p2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 448
    .line 449
    .line 450
    move-result-object p2

    .line 451
    check-cast p2, LG/h$o;

    .line 452
    .line 453
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 454
    .line 455
    .line 456
    move-result-object p2

    .line 457
    invoke-virtual {p2}, LG/p;->u()J

    .line 458
    .line 459
    .line 460
    move-result-wide v3

    .line 461
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 462
    .line 463
    .line 464
    move-result-object p2

    .line 465
    check-cast p2, LG/h$o;

    .line 466
    .line 467
    invoke-virtual {p2}, LG/h$o;->b()LG/p;

    .line 468
    .line 469
    .line 470
    move-result-object p2

    .line 471
    invoke-virtual {p2}, LG/p;->o()J

    .line 472
    .line 473
    .line 474
    move-result-wide v5

    .line 475
    invoke-virtual {p0, v3, v4, v5, v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->u0(JJ)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object p2

    .line 479
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 480
    .line 481
    .line 482
    move-result-object p2

    .line 483
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {p1}, LT2/g$b$b$g;->e()LG/r;

    .line 487
    .line 488
    .line 489
    move-result-object p2

    .line 490
    if-eqz p2, :cond_5

    .line 491
    .line 492
    invoke-static {p2, v0}, Lm2/b;->i(LG/r;Landroid/content/Context;)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v2

    .line 496
    :cond_5
    sget p2, Le/l;->wy:I

    .line 497
    .line 498
    invoke-virtual {p0, v2, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 499
    .line 500
    .line 501
    move-result-object p2

    .line 502
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {p1}, LT2/g$b$b$g;->d()LH0/a;

    .line 506
    .line 507
    .line 508
    move-result-object p2

    .line 509
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->n0(LH0/a;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 517
    .line 518
    .line 519
    move-result-object p1

    .line 520
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 521
    .line 522
    .line 523
    move-result-object p1

    .line 524
    invoke-virtual {v1, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 525
    .line 526
    .line 527
    invoke-virtual {v1}, Lkotlin/jvm/internal/K;->c()I

    .line 528
    .line 529
    .line 530
    move-result p1

    .line 531
    new-array p1, p1, [LN4/S;

    .line 532
    .line 533
    invoke-virtual {v1, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object p1

    .line 537
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 538
    .line 539
    .line 540
    move-result-object p1

    .line 541
    return-object p1
.end method

.method public final F0(LT2/g$b$b$h;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$h;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$r;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$r;->g()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/h$r;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$r;->c()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    move-object v2, p0

    .line 33
    move-object v6, p2

    .line 34
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 42
    .line 43
    sget v1, Le/l;->Xx:I

    .line 44
    .line 45
    sget-object v2, Lcom/adguard/corelibs/proxy/RequestStatus;->MODIFIED_CONTENT:Lcom/adguard/corelibs/proxy/RequestStatus;

    .line 46
    .line 47
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 58
    .line 59
    sget v1, Le/l;->zw:I

    .line 60
    .line 61
    sget v2, Le/l;->yw:I

    .line 62
    .line 63
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, LG/h$r;

    .line 74
    .line 75
    invoke-virtual {p2}, LG/h$r;->d()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, LG/h$r;

    .line 91
    .line 92
    invoke-virtual {p2}, LG/h$r;->i()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    check-cast p2, LG/h$r;

    .line 108
    .line 109
    invoke-virtual {p2}, LG/h$r;->c()J

    .line 110
    .line 111
    .line 112
    move-result-wide v1

    .line 113
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    check-cast p2, LG/h$r;

    .line 125
    .line 126
    invoke-virtual {p2}, LG/h$r;->e()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->p0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    new-array p1, p1, [LN4/S;

    .line 153
    .line 154
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    return-object p1
.end method

.method public final G0(LT2/g$b$b$i;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$i;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$s;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$s;->f()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/h$s;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$s;->b()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    move-object v2, p0

    .line 33
    move-object v6, p2

    .line 34
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 42
    .line 43
    sget v3, Le/l;->Xx:I

    .line 44
    .line 45
    sget v4, Le/l;->gy:I

    .line 46
    .line 47
    sget v5, Le/l;->ay:I

    .line 48
    .line 49
    sget v6, Le/b;->I:I

    .line 50
    .line 51
    move-object v1, p2

    .line 52
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 59
    .line 60
    sget v1, Le/l;->zw:I

    .line 61
    .line 62
    sget v2, Le/l;->ww:I

    .line 63
    .line 64
    invoke-direct {p2, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    check-cast p2, LG/h$s;

    .line 75
    .line 76
    invoke-virtual {p2}, LG/h$s;->d()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    check-cast p2, LG/h$s;

    .line 92
    .line 93
    invoke-virtual {p2}, LG/h$s;->h()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    check-cast p2, LG/h$s;

    .line 109
    .line 110
    invoke-virtual {p2}, LG/h$s;->c()Ljava/net/InetSocketAddress;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    check-cast p2, LG/h$s;

    .line 126
    .line 127
    invoke-virtual {p2}, LG/h$s;->b()J

    .line 128
    .line 129
    .line 130
    move-result-wide v1

    .line 131
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    check-cast p2, LG/h$s;

    .line 143
    .line 144
    invoke-virtual {p2}, LG/h$s;->e()J

    .line 145
    .line 146
    .line 147
    move-result-wide v1

    .line 148
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    check-cast p2, LG/h$s;

    .line 160
    .line 161
    invoke-virtual {p2}, LG/h$s;->i()J

    .line 162
    .line 163
    .line 164
    move-result-wide v1

    .line 165
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 166
    .line 167
    .line 168
    move-result-object p2

    .line 169
    check-cast p2, LG/h$s;

    .line 170
    .line 171
    invoke-virtual {p2}, LG/h$s;->g()J

    .line 172
    .line 173
    .line 174
    move-result-wide v3

    .line 175
    invoke-virtual {p0, v1, v2, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->u0(JJ)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {v0, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    new-array p1, p1, [LN4/S;

    .line 202
    .line 203
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    return-object p1
.end method

.method public final H0(LG/h;)[LN4/S;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h;",
            ")[",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    instance-of v2, p1, LG/h$c;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    instance-of v2, p1, LG/h$f;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    instance-of v2, p1, LG/h$h;

    .line 14
    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    :goto_0
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    instance-of v2, p1, LG/h$n;

    .line 23
    .line 24
    if-eqz v2, :cond_3

    .line 25
    .line 26
    move-object v2, p1

    .line 27
    check-cast v2, LG/h$n;

    .line 28
    .line 29
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->h0(LG/h$n;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    instance-of v2, p1, LG/h$s;

    .line 35
    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    move-object v2, p1

    .line 39
    check-cast v2, LG/h$s;

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->k0(LG/h$s;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    goto :goto_1

    .line 46
    :cond_4
    instance-of v2, p1, LG/h$d;

    .line 47
    .line 48
    if-eqz v2, :cond_5

    .line 49
    .line 50
    move-object v2, p1

    .line 51
    check-cast v2, LG/h$d;

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->f0(LG/h$d;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    goto :goto_1

    .line 58
    :cond_5
    instance-of v2, p1, LG/h$k;

    .line 59
    .line 60
    if-eqz v2, :cond_6

    .line 61
    .line 62
    move-object v2, p1

    .line 63
    check-cast v2, LG/h$k;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->g0(LG/h$k;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    goto :goto_1

    .line 70
    :cond_6
    instance-of v2, p1, LG/h$r;

    .line 71
    .line 72
    if-eqz v2, :cond_7

    .line 73
    .line 74
    move-object v2, p1

    .line 75
    check-cast v2, LG/h$r;

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->j0(LG/h$r;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_1

    .line 82
    :cond_7
    instance-of v2, p1, LG/h$o;

    .line 83
    .line 84
    if-eqz v2, :cond_a

    .line 85
    .line 86
    move-object v2, p1

    .line 87
    check-cast v2, LG/h$o;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->i0(LG/h$o;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :goto_1
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    xor-int/2addr v3, v1

    .line 98
    if-eqz v3, :cond_8

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_8
    const/4 v2, 0x0

    .line 102
    :goto_2
    if-eqz v2, :cond_9

    .line 103
    .line 104
    invoke-static {v2}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-eqz v2, :cond_9

    .line 109
    .line 110
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;

    .line 111
    .line 112
    sget v4, Le/l;->Rw:I

    .line 113
    .line 114
    invoke-direct {v3, p0, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v2, v0, v3}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    new-array v3, v0, [LN4/S;

    .line 121
    .line 122
    invoke-interface {v2, v3}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    check-cast v2, [LN4/S;

    .line 127
    .line 128
    if-eqz v2, :cond_9

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_9
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;

    .line 132
    .line 133
    sget v3, Le/l;->Rw:I

    .line 134
    .line 135
    invoke-direct {v2, p0, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V

    .line 136
    .line 137
    .line 138
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$k;

    .line 139
    .line 140
    sget v4, Le/l;->Sw:I

    .line 141
    .line 142
    invoke-direct {v3, p0, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$k;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->v0(LG/h;)LN4/S;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    const/4 v4, 0x3

    .line 150
    new-array v4, v4, [LN4/S;

    .line 151
    .line 152
    aput-object v2, v4, v0

    .line 153
    .line 154
    aput-object v3, v4, v1

    .line 155
    .line 156
    const/4 v1, 0x2

    .line 157
    aput-object p1, v4, v1

    .line 158
    .line 159
    invoke-static {v4}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    new-array v0, v0, [LN4/S;

    .line 164
    .line 165
    invoke-interface {p1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    move-object v2, p1

    .line 170
    check-cast v2, [LN4/S;

    .line 171
    .line 172
    :goto_3
    return-object v2

    .line 173
    :cond_a
    new-instance p1, Le7/l;

    .line 174
    .line 175
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 176
    .line 177
    .line 178
    throw p1
.end method

.method public final I0(LG/h$c;I)[LN4/S;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$c;",
            "I)[",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    new-array p1, v1, [LN4/S;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-virtual {p1}, LG/h$c;->e()LH/w;

    .line 9
    .line 10
    .line 11
    move-result-object v7

    .line 12
    if-nez v7, :cond_1

    .line 13
    .line 14
    new-array p1, v1, [LN4/S;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_1
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;

    .line 18
    .line 19
    sget v0, Le/l;->Rw:I

    .line 20
    .line 21
    invoke-direct {p1, p0, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$j;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;I)V

    .line 22
    .line 23
    .line 24
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;

    .line 25
    .line 26
    invoke-static {v7}, Lm2/b;->g(LH/w;)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    invoke-static {v7}, Lm2/b;->m(LH/w;)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    move-object v2, v0

    .line 35
    move-object v3, p0

    .line 36
    move v5, p2

    .line 37
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$g;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIZLH/w;)V

    .line 38
    .line 39
    .line 40
    const/4 p2, 0x2

    .line 41
    new-array p2, p2, [LN4/S;

    .line 42
    .line 43
    aput-object p1, p2, v1

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    aput-object v0, p2, p1

    .line 47
    .line 48
    invoke-static {p2}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    new-array p2, v1, [LN4/S;

    .line 53
    .line 54
    invoke-interface {p1, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    check-cast p1, [LN4/S;

    .line 59
    .line 60
    return-object p1
.end method

.method public final J0()Lx5/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lx5/n<",
            "Ljava/lang/String;",
            "LE5/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lx5/n;

    .line 8
    .line 9
    return-object v0
.end method

.method public final L0()LT2/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LT2/g;

    .line 8
    .line 9
    return-object v0
.end method

.method public final N0(LT2/g$b$b;ILjava/lang/String;)LN4/Q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b<",
            "*>;I",
            "Ljava/lang/String;",
            ")",
            "LN4/Q;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->o:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const-string v0, "recyclerView"

    .line 7
    .line 8
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, v1

    .line 12
    :cond_0
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;

    .line 13
    .line 14
    invoke-direct {v2, p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$E;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/g$b$b;ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-static {v0, v1, v2, p1, v1}, LN4/K;->d(Landroidx/recyclerview/widget/RecyclerView;LN4/T;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)LN4/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final O0(IILH/w;ILandroid/view/View;)V
    .locals 8
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;

    .line 9
    .line 10
    move-object v1, v7

    .line 11
    move v2, p1

    .line 12
    move v3, p2

    .line 13
    move-object v4, p0

    .line 14
    move-object v5, p3

    .line 15
    move v6, p4

    .line 16
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$F;-><init>(IILcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V

    .line 17
    .line 18
    .line 19
    const/4 v5, 0x4

    .line 20
    const/4 v6, 0x0

    .line 21
    const-string v1, "Disable firewall blocking rule"

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    move-object v3, p5

    .line 25
    move-object v4, v7

    .line 26
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final P0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LT2/k;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$G;

    .line 9
    .line 10
    invoke-direct {v4, p1, p3, p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$G;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Remove filtering rule"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p4

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final Q0(LH0/a;Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;

    .line 16
    .line 17
    invoke-direct {v4, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$H;-><init>(Landroid/content/Context;LH0/a;)V

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x4

    .line 21
    const/4 v6, 0x0

    .line 22
    const-string v1, "Original certificate info"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    move-object v3, p2

    .line 26
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final R0(Ljava/lang/String;LT2/k;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LT2/k;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Le7/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v4, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I;

    .line 9
    .line 10
    invoke-direct {v4, p1, p3, p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$I;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/k;)V

    .line 11
    .line 12
    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const-string v1, "Remove filtering rule"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    move-object v3, p4

    .line 19
    invoke-static/range {v0 .. v6}, LC4/c;->b(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly4/d;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final V(Lcom/adguard/corelibs/proxy/RequestStatus;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$m;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, Le7/l;

    .line 13
    .line 14
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    sget p1, Le/l;->cy:I

    .line 19
    .line 20
    sget v0, Le/l;->ay:I

    .line 21
    .line 22
    sget v1, Le/b;->G:I

    .line 23
    .line 24
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :pswitch_1
    sget p1, Le/l;->Yx:I

    .line 30
    .line 31
    sget v0, Le/l;->ay:I

    .line 32
    .line 33
    sget v1, Le/b;->G:I

    .line 34
    .line 35
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    goto :goto_0

    .line 40
    :pswitch_2
    sget p1, Le/l;->gy:I

    .line 41
    .line 42
    sget v0, Le/l;->ay:I

    .line 43
    .line 44
    sget v1, Le/b;->I:I

    .line 45
    .line 46
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    goto :goto_0

    .line 51
    :pswitch_3
    sget p1, Le/l;->dy:I

    .line 52
    .line 53
    sget v0, Le/l;->ay:I

    .line 54
    .line 55
    sget v1, Le/b;->E:I

    .line 56
    .line 57
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    goto :goto_0

    .line 62
    :pswitch_4
    sget p1, Le/l;->ey:I

    .line 63
    .line 64
    sget v0, Le/l;->ay:I

    .line 65
    .line 66
    sget v1, Le/b;->r:I

    .line 67
    .line 68
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_0

    .line 73
    :pswitch_5
    sget p1, Le/l;->fy:I

    .line 74
    .line 75
    sget v0, Le/l;->ay:I

    .line 76
    .line 77
    sget v1, Le/b;->r:I

    .line 78
    .line 79
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->w0(III)Ljava/lang/CharSequence;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :goto_0
    return-object p1

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final W(LG/h$k;)LN4/S;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$k;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LG/h$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LG/h$e;

    .line 6
    .line 7
    invoke-virtual {p1}, LG/h$e;->d()Lcom/adguard/dnslibs/proxy/DnsBlockingReason;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->X(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    instance-of v0, p1, LG/h$a;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    instance-of p1, p1, LG/h$p;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    :goto_0
    const/4 p1, 0x0

    .line 26
    :goto_1
    return-object p1

    .line 27
    :cond_2
    new-instance p1, Le7/l;

    .line 28
    .line 29
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public final X(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-static {p1, v0}, Lm2/b;->j(Lcom/adguard/dnslibs/proxy/DnsBlockingReason;Landroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object p1, v1

    .line 16
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 19
    .line 20
    sget v0, Le/l;->hw:I

    .line 21
    .line 22
    invoke-direct {v1, p0, v0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-object v1
.end method

.method public final Y(JI)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 1
    .param p3    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p0, p3, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 1
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return-object v0
.end method

.method public final a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 5

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 2
    .line 3
    sget v1, Le/l;->Wx:I

    .line 4
    .line 5
    new-instance v2, Ljava/text/SimpleDateFormat;

    .line 6
    .line 7
    const-string v3, "HH:mm:ss"

    .line 8
    .line 9
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 10
    .line 11
    invoke-direct {v2, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, Ljava/util/Date;

    .line 15
    .line 16
    invoke-direct {v3, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string p2, "format(...)"

    .line 24
    .line 25
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public final b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    sget v1, Le/l;->aw:I

    .line 6
    .line 7
    sget-object v2, LG5/e;->n:LG5/e;

    .line 8
    .line 9
    invoke-virtual {v2, p1}, LG5/e;->z(Ljava/net/InetSocketAddress;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return-object v0
.end method

.method public final c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    sget v1, Le/l;->tw:I

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final d0(I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 8

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 2
    .line 3
    sget v1, Le/l;->vw:I

    .line 4
    .line 5
    sget v3, Le/l;->uw:I

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v6, 0x4

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    move-object v2, p0

    .line 19
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 8

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 2
    .line 3
    sget v1, Le/l;->vw:I

    .line 4
    .line 5
    sget v3, Le/l;->uw:I

    .line 6
    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    const/4 v6, 0x4

    .line 16
    const/4 v7, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    move-object v2, p0

    .line 19
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public final f0(LG/h$d;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$d;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG/h$d;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, LG/h$d;->c()Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p1}, LG/h$d;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget v3, v0, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget v0, v0, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 37
    .line 38
    const/4 v2, -0x1

    .line 39
    if-ne v0, v2, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;

    .line 42
    .line 43
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$p;

    .line 44
    .line 45
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$p;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$d;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$q;

    .line 49
    .line 50
    invoke-direct {v3, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$q;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$d;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {v0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;-><init>(LT2/c;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 71
    .line 72
    invoke-virtual {p1}, LG/h$d;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p1, p1, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 77
    .line 78
    const-string v3, "ruleText"

    .line 79
    .line 80
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v2, p0, v0, p1, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    move-object p1, v2

    .line 87
    :goto_1
    invoke-static {p1}, Lf7/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_3
    :goto_2
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final g0(LG/h$k;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$k;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG/h$k;->c()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_b

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    xor-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_1
    invoke-virtual {p1}, LG/h$k;->b()LG/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, LG/a;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_a

    .line 30
    .line 31
    invoke-static {v1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    goto/16 :goto_6

    .line 38
    .line 39
    :cond_2
    instance-of v1, p1, LG/h$e;

    .line 40
    .line 41
    new-instance v2, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_9

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    check-cast v3, Ljava/util/Map$Entry;

    .line 65
    .line 66
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    check-cast v4, Ljava/lang/Number;

    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Ljava/util/List;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-virtual {v5, v6, v4}, LT2/g;->p(Landroid/content/Context;I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    if-nez v5, :cond_3

    .line 95
    .line 96
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    goto :goto_5

    .line 101
    :cond_3
    new-instance v6, Ljava/util/ArrayList;

    .line 102
    .line 103
    const/16 v7, 0xa

    .line 104
    .line 105
    invoke-static {v3, v7}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 110
    .line 111
    .line 112
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-eqz v7, :cond_8

    .line 121
    .line 122
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    check-cast v7, Ljava/lang/String;

    .line 127
    .line 128
    const/4 v8, -0x1

    .line 129
    if-ne v4, v8, :cond_6

    .line 130
    .line 131
    if-eqz v1, :cond_4

    .line 132
    .line 133
    sget-object v8, LT2/k;->Block:LT2/k;

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_4
    sget-object v8, LT2/k;->Whitelist:LT2/k;

    .line 137
    .line 138
    :goto_3
    new-instance v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$o;

    .line 139
    .line 140
    invoke-direct {v9, p0, v7, v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$o;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;)V

    .line 141
    .line 142
    .line 143
    new-instance v10, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$n;

    .line 144
    .line 145
    invoke-direct {v10, p0, v7, v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$n;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Ljava/lang/String;LT2/k;)V

    .line 146
    .line 147
    .line 148
    if-eqz v1, :cond_5

    .line 149
    .line 150
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;

    .line 151
    .line 152
    invoke-direct {v8, v9, v10}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 153
    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;

    .line 157
    .line 158
    invoke-direct {v8, v9, v10}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 159
    .line 160
    .line 161
    goto :goto_4

    .line 162
    :cond_6
    if-eqz v1, :cond_7

    .line 163
    .line 164
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    invoke-virtual {v9, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    invoke-direct {v8, v9}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;-><init>(LT2/c;)V

    .line 175
    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_7
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;

    .line 179
    .line 180
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    invoke-virtual {v9, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 185
    .line 186
    .line 187
    move-result-object v9

    .line 188
    invoke-direct {v8, v9}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;-><init>(LT2/c;)V

    .line 189
    .line 190
    .line 191
    :goto_4
    new-instance v9, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 192
    .line 193
    invoke-direct {v9, p0, v8, v7, v5}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v6, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_8
    move-object v3, v6

    .line 201
    :goto_5
    invoke-static {v2, v3}, Lf7/q;->C(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 202
    .line 203
    .line 204
    goto/16 :goto_1

    .line 205
    .line 206
    :cond_9
    return-object v2

    .line 207
    :cond_a
    :goto_6
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    return-object p1

    .line 212
    :cond_b
    :goto_7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    return-object p1
.end method

.method public final h0(LG/h$n;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$n;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG/h$n;->c()[Lcom/adguard/filter/NativeFilterRule;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    array-length v0, v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_3

    .line 11
    :cond_0
    invoke-virtual {p1}, LG/h$n;->c()[Lcom/adguard/filter/NativeFilterRule;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    array-length v2, v0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_4

    .line 23
    .line 24
    aget-object v4, v0, v3

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v6

    .line 34
    iget v7, v4, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 35
    .line 36
    invoke-virtual {v5, v6, v7}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    if-nez v5, :cond_1

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    iget v6, v4, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 45
    .line 46
    const/4 v7, -0x1

    .line 47
    if-ne v6, v7, :cond_2

    .line 48
    .line 49
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;

    .line 50
    .line 51
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$r;

    .line 52
    .line 53
    invoke-direct {v7, p0, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$r;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;)V

    .line 54
    .line 55
    .line 56
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$s;

    .line 57
    .line 58
    invoke-direct {v8, p0, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$s;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;)V

    .line 59
    .line 60
    .line 61
    invoke-direct {v6, v7, v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v7, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-direct {v6, v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;-><init>(LT2/c;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    new-instance v7, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 79
    .line 80
    iget-object v4, v4, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 81
    .line 82
    const-string v8, "ruleText"

    .line 83
    .line 84
    invoke-static {v4, v8}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-direct {v7, p0, v6, v4, v5}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    move-object v4, v7

    .line 91
    :goto_2
    if-eqz v4, :cond_3

    .line 92
    .line 93
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    return-object v1

    .line 100
    :cond_5
    :goto_3
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method public final i0(LG/h$o;)Ljava/util/List;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$o;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual/range {p1 .. p1}, LG/h$o;->b()LG/p;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, LG/p;->c()Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    return-object v1

    .line 20
    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3, v1}, LT2/g;->s(LG/h;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_3

    .line 42
    .line 43
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    check-cast v5, LT2/c;

    .line 48
    .line 49
    invoke-interface {v5}, LT2/c;->q()Lcom/adguard/filter/NativeFilterRule;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    if-eqz v7, :cond_2

    .line 54
    .line 55
    invoke-static {v7, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const/4 v6, 0x0

    .line 61
    :goto_1
    if-eqz v6, :cond_1

    .line 62
    .line 63
    invoke-interface {v4, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-static {v4}, Lf7/L;->s(Ljava/lang/Iterable;)Ljava/util/Map;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iget-object v4, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->cookie:[Lcom/adguard/filter/NativeFilterRule;

    .line 72
    .line 73
    invoke-virtual {v0, v4, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-object v5, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->stealth:[Lcom/adguard/filter/NativeFilterRule;

    .line 78
    .line 79
    invoke-virtual {v0, v5, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iget-object v7, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->csp:[Lcom/adguard/filter/NativeFilterRule;

    .line 84
    .line 85
    invoke-virtual {v0, v7, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    iget-object v8, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->replace:[Lcom/adguard/filter/NativeFilterRule;

    .line 90
    .line 91
    invoke-virtual {v0, v8, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    iget-object v9, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeheader:[Lcom/adguard/filter/NativeFilterRule;

    .line 96
    .line 97
    invoke-virtual {v0, v9, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    iget-object v10, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->url:Lcom/adguard/filter/NativeFilterRule;

    .line 102
    .line 103
    invoke-interface {v3, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    check-cast v11, LT2/c;

    .line 108
    .line 109
    invoke-virtual {v0, v1, v10, v11}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    iget-object v11, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrer:Lcom/adguard/filter/NativeFilterRule;

    .line 114
    .line 115
    invoke-interface {v3, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    check-cast v12, LT2/c;

    .line 120
    .line 121
    invoke-virtual {v0, v1, v11, v12}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    iget-object v12, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->removeparam:[Lcom/adguard/filter/NativeFilterRule;

    .line 126
    .line 127
    if-eqz v12, :cond_5

    .line 128
    .line 129
    new-instance v14, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    array-length v15, v12

    .line 135
    const/4 v6, 0x0

    .line 136
    :goto_2
    if-ge v6, v15, :cond_6

    .line 137
    .line 138
    aget-object v13, v12, v6

    .line 139
    .line 140
    invoke-interface {v3, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v17

    .line 144
    move-object/from16 v18, v12

    .line 145
    .line 146
    move-object/from16 v12, v17

    .line 147
    .line 148
    check-cast v12, LT2/c;

    .line 149
    .line 150
    invoke-virtual {v0, v1, v13, v12}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    if-eqz v12, :cond_4

    .line 155
    .line 156
    invoke-interface {v14, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 160
    .line 161
    move-object/from16 v12, v18

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_5
    const/4 v14, 0x0

    .line 165
    :cond_6
    if-nez v14, :cond_7

    .line 166
    .line 167
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v14

    .line 171
    :cond_7
    iget-object v6, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->urltransform:[Lcom/adguard/filter/NativeFilterRule;

    .line 172
    .line 173
    if-eqz v6, :cond_9

    .line 174
    .line 175
    new-instance v12, Ljava/util/ArrayList;

    .line 176
    .line 177
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 178
    .line 179
    .line 180
    array-length v13, v6

    .line 181
    const/4 v15, 0x0

    .line 182
    :goto_3
    if-ge v15, v13, :cond_a

    .line 183
    .line 184
    move/from16 v17, v13

    .line 185
    .line 186
    aget-object v13, v6, v15

    .line 187
    .line 188
    invoke-interface {v3, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v18

    .line 192
    move-object/from16 v19, v6

    .line 193
    .line 194
    move-object/from16 v6, v18

    .line 195
    .line 196
    check-cast v6, LT2/c;

    .line 197
    .line 198
    invoke-virtual {v0, v1, v13, v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;

    .line 199
    .line 200
    .line 201
    move-result-object v6

    .line 202
    if-eqz v6, :cond_8

    .line 203
    .line 204
    invoke-interface {v12, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 208
    .line 209
    move/from16 v13, v17

    .line 210
    .line 211
    move-object/from16 v6, v19

    .line 212
    .line 213
    goto :goto_3

    .line 214
    :cond_9
    const/4 v12, 0x0

    .line 215
    :cond_a
    if-nez v12, :cond_b

    .line 216
    .line 217
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 218
    .line 219
    .line 220
    move-result-object v12

    .line 221
    :cond_b
    iget-object v1, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->xmlprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 222
    .line 223
    invoke-virtual {v0, v1, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    iget-object v6, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->basicContent:Lcom/adguard/filter/NativeFilterRule;

    .line 228
    .line 229
    if-eqz v6, :cond_c

    .line 230
    .line 231
    const/4 v13, 0x1

    .line 232
    new-array v13, v13, [Lcom/adguard/filter/NativeFilterRule;

    .line 233
    .line 234
    const/4 v15, 0x0

    .line 235
    aput-object v6, v13, v15

    .line 236
    .line 237
    move-object v6, v13

    .line 238
    goto :goto_4

    .line 239
    :cond_c
    const/4 v6, 0x0

    .line 240
    :goto_4
    invoke-virtual {v0, v6, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    iget-object v13, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->extension:[Lcom/adguard/filter/NativeFilterRule;

    .line 245
    .line 246
    invoke-virtual {v0, v13, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 247
    .line 248
    .line 249
    move-result-object v13

    .line 250
    iget-object v15, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->jsonprune:[Lcom/adguard/filter/NativeFilterRule;

    .line 251
    .line 252
    invoke-virtual {v0, v15, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v15

    .line 256
    move-object/from16 p1, v13

    .line 257
    .line 258
    iget-object v13, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->hls:[Lcom/adguard/filter/NativeFilterRule;

    .line 259
    .line 260
    invoke-virtual {v0, v13, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    move-object/from16 v16, v5

    .line 265
    .line 266
    iget-object v5, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->permissions:[Lcom/adguard/filter/NativeFilterRule;

    .line 267
    .line 268
    invoke-virtual {v0, v5, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 269
    .line 270
    .line 271
    move-result-object v5

    .line 272
    iget-object v2, v2, Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;->referrerpolicy:[Lcom/adguard/filter/NativeFilterRule;

    .line 273
    .line 274
    invoke-virtual {v0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    new-instance v3, Lkotlin/jvm/internal/K;

    .line 279
    .line 280
    const/16 v0, 0x10

    .line 281
    .line 282
    invoke-direct {v3, v0}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v3, v10}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v3, v11}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    const/4 v0, 0x0

    .line 292
    new-array v10, v0, [LN4/S;

    .line 293
    .line 294
    invoke-interface {v14, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    invoke-virtual {v3, v10}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    new-array v10, v0, [LN4/S;

    .line 302
    .line 303
    invoke-interface {v12, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    invoke-virtual {v3, v10}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    new-array v10, v0, [LN4/S;

    .line 311
    .line 312
    invoke-interface {v6, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object v6

    .line 316
    invoke-virtual {v3, v6}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    new-array v6, v0, [LN4/S;

    .line 320
    .line 321
    invoke-interface {v1, v6}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    new-array v1, v0, [LN4/S;

    .line 329
    .line 330
    invoke-interface {v15, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 335
    .line 336
    .line 337
    new-array v1, v0, [LN4/S;

    .line 338
    .line 339
    invoke-interface {v13, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    new-array v1, v0, [LN4/S;

    .line 347
    .line 348
    invoke-interface {v7, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    new-array v1, v0, [LN4/S;

    .line 356
    .line 357
    invoke-interface {v8, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    new-array v1, v0, [LN4/S;

    .line 365
    .line 366
    invoke-interface {v9, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    new-array v1, v0, [LN4/S;

    .line 374
    .line 375
    invoke-interface {v5, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 380
    .line 381
    .line 382
    new-array v1, v0, [LN4/S;

    .line 383
    .line 384
    invoke-interface {v2, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 389
    .line 390
    .line 391
    new-array v1, v0, [LN4/S;

    .line 392
    .line 393
    invoke-interface {v4, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v1

    .line 397
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 398
    .line 399
    .line 400
    new-array v1, v0, [LN4/S;

    .line 401
    .line 402
    move-object/from16 v2, v16

    .line 403
    .line 404
    invoke-interface {v2, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    move-result-object v1

    .line 408
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 409
    .line 410
    .line 411
    new-array v0, v0, [LN4/S;

    .line 412
    .line 413
    move-object/from16 v1, p1

    .line 414
    .line 415
    invoke-interface {v1, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-virtual {v3, v0}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v3}, Lkotlin/jvm/internal/K;->c()I

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    new-array v0, v0, [LN4/S;

    .line 427
    .line 428
    invoke-virtual {v3, v0}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-static {v0}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    return-object v0
.end method

.method public final j0(LG/h$r;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$r;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG/h$r;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_3

    .line 10
    .line 11
    invoke-virtual {p1}, LG/h$r;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p1}, LG/h$r;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget v2, v2, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_1
    invoke-virtual {p1}, LG/h$r;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget v1, v1, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 48
    .line 49
    const/4 v2, -0x1

    .line 50
    if-ne v1, v2, :cond_2

    .line 51
    .line 52
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;

    .line 53
    .line 54
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$v;

    .line 55
    .line 56
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$v;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$r;)V

    .line 57
    .line 58
    .line 59
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$w;

    .line 60
    .line 61
    invoke-direct {v3, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$w;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$r;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {v1, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;-><init>(LT2/c;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 82
    .line 83
    invoke-virtual {p1}, LG/h$r;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iget-object p1, p1, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 88
    .line 89
    const-string v3, "ruleText"

    .line 90
    .line 91
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {v2, p0, v1, p1, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_3
    :goto_1
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    return-object p1
.end method

.method public final k0(LG/h$s;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$s;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LG/h$s;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p1}, LG/h$s;->c()Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p1}, LG/h$s;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget v3, v0, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget v0, v0, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 37
    .line 38
    const/4 v2, -0x1

    .line 39
    if-ne v0, v2, :cond_2

    .line 40
    .line 41
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;

    .line 42
    .line 43
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;

    .line 44
    .line 45
    invoke-direct {v2, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$t;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$s;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$u;

    .line 49
    .line 50
    invoke-direct {v3, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$u;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LG/h$s;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {v0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-virtual {v2, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v0, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;-><init>(LT2/c;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 71
    .line 72
    invoke-virtual {p1}, LG/h$s;->a()Lcom/adguard/filter/NativeFilterRule;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p1, p1, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 77
    .line 78
    const-string v3, "ruleText"

    .line 79
    .line 80
    invoke-static {p1, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v2, p0, v0, p1, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    move-object p1, v2

    .line 87
    :goto_1
    invoke-static {p1}, Lf7/q;->q(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_3
    :goto_2
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    return-object p1
.end method

.method public final l0(LG/h$o;Lcom/adguard/filter/NativeFilterRule;LT2/c;)LN4/S;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$o;",
            "Lcom/adguard/filter/NativeFilterRule;",
            "LT2/c;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget v3, p2, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 14
    .line 15
    invoke-virtual {v1, v2, v3}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    iget v2, p2, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    if-ne v2, v3, :cond_5

    .line 26
    .line 27
    instance-of p1, p1, LG/h$b;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    sget-object p1, LT2/k;->Whitelist:LT2/k;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    sget-object p1, LT2/k;->Block:LT2/k;

    .line 35
    .line 36
    :goto_0
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$y;

    .line 37
    .line 38
    invoke-direct {p3, p0, p2, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$y;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;LT2/k;)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$x;

    .line 42
    .line 43
    invoke-direct {v0, p0, p2, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$x;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;LT2/k;)V

    .line 44
    .line 45
    .line 46
    sget-object v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$m;->b:[I

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    aget p1, v2, p1

    .line 53
    .line 54
    const/4 v2, 0x1

    .line 55
    if-eq p1, v2, :cond_4

    .line 56
    .line 57
    const/4 v2, 0x2

    .line 58
    if-ne p1, v2, :cond_3

    .line 59
    .line 60
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;

    .line 61
    .line 62
    invoke-direct {p1, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$b;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    new-instance p1, Le7/l;

    .line 67
    .line 68
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_4
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;

    .line 73
    .line 74
    invoke-direct {p1, p3, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_5
    instance-of v2, p1, LG/h$q;

    .line 79
    .line 80
    if-eqz v2, :cond_6

    .line 81
    .line 82
    return-object v0

    .line 83
    :cond_6
    instance-of v0, p1, LG/h$m;

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;

    .line 88
    .line 89
    invoke-direct {p1, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;-><init>(LT2/c;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_7
    instance-of v0, p1, LG/h$j;

    .line 94
    .line 95
    if-eqz v0, :cond_8

    .line 96
    .line 97
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;

    .line 98
    .line 99
    invoke-direct {p1, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;-><init>(LT2/c;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_8
    instance-of v0, p1, LG/h$b;

    .line 104
    .line 105
    if-eqz v0, :cond_9

    .line 106
    .line 107
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;

    .line 108
    .line 109
    invoke-direct {p1, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$a;-><init>(LT2/c;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_9
    instance-of v0, p1, LG/h$g;

    .line 114
    .line 115
    if-eqz v0, :cond_a

    .line 116
    .line 117
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;

    .line 118
    .line 119
    invoke-direct {p1, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$b;-><init>(LT2/c;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_a
    instance-of p1, p1, LG/h$l;

    .line 124
    .line 125
    if-eqz p1, :cond_b

    .line 126
    .line 127
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$c;

    .line 128
    .line 129
    invoke-direct {p1, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$c;-><init>(LT2/c;)V

    .line 130
    .line 131
    .line 132
    :goto_1
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 133
    .line 134
    iget-object p2, p2, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 135
    .line 136
    const-string v0, "ruleText"

    .line 137
    .line 138
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-direct {p3, p0, p1, p2, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    return-object p3

    .line 145
    :cond_b
    new-instance p1, Le7/l;

    .line 146
    .line 147
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 148
    .line 149
    .line 150
    throw p1
.end method

.method public final m0(Lcom/adguard/filter/NativeFilterRule;LT2/c;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;
    .locals 2

    .line 1
    iget v0, p1, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/adguard/filter/NativeFilterRule;->isContentModifyingRule()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;

    .line 13
    .line 14
    invoke-direct {p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$d;-><init>(LT2/c;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;

    .line 19
    .line 20
    invoke-direct {p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$d$e;-><init>(LT2/c;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-object p1

    .line 24
    :cond_1
    iget-boolean p2, p1, Lcom/adguard/filter/NativeFilterRule;->isWhitelist:Z

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    sget-object p2, LT2/k;->Whitelist:LT2/k;

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    sget-object p2, LT2/k;->Block:LT2/k;

    .line 32
    .line 33
    :goto_1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$A;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$A;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;LT2/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$z;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$z;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/filter/NativeFilterRule;LT2/k;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/adguard/filter/NativeFilterRule;->isContentModifyingRule()Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;

    .line 50
    .line 51
    invoke-direct {p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$c;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$d;

    .line 56
    .line 57
    invoke-direct {p1, v0, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f$g$d;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 58
    .line 59
    .line 60
    :goto_2
    return-object p1
.end method

.method public final n0(LH0/a;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v6, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;

    .line 4
    .line 5
    sget v2, Le/l;->Dx:I

    .line 6
    .line 7
    invoke-virtual {p1}, LH0/a;->c()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget v4, Le/e;->x1:I

    .line 12
    .line 13
    move-object v0, v6

    .line 14
    move-object v1, p0

    .line 15
    move-object v5, p1

    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$i;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;ILH0/a;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v6, 0x0

    .line 21
    :goto_0
    return-object v6
.end method

.method public final o0(LG/h$o;Landroid/content/Context;)LN4/S;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h$o;",
            "Landroid/content/Context;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, LG/h$g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    check-cast p1, LG/h$g;

    .line 7
    .line 8
    invoke-virtual {p1}, LG/h$g;->h()Ljava/util/EnumSet;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-static {p1, p2}, Lm2/b;->d(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :cond_0
    sget p1, Le/l;->Hv:I

    .line 19
    .line 20
    invoke-virtual {p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    instance-of v0, p1, LG/h$l;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    check-cast p1, LG/h$l;

    .line 30
    .line 31
    invoke-virtual {p1}, LG/h$l;->f()Ljava/util/EnumSet;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    invoke-static {p1, p2}, Lm2/b;->e(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :cond_2
    sget p1, Le/l;->Cw:I

    .line 42
    .line 43
    invoke-virtual {p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_0

    .line 48
    :cond_3
    instance-of p2, p1, LG/h$b;

    .line 49
    .line 50
    if-eqz p2, :cond_4

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    instance-of p2, p1, LG/h$m;

    .line 54
    .line 55
    if-eqz p2, :cond_5

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_5
    instance-of p2, p1, LG/h$j;

    .line 59
    .line 60
    if-eqz p2, :cond_6

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_6
    instance-of p1, p1, LG/h$q;

    .line 64
    .line 65
    if-eqz p1, :cond_7

    .line 66
    .line 67
    :goto_0
    return-object v1

    .line 68
    :cond_7
    new-instance p1, Le7/l;

    .line 69
    .line 70
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 71
    .line 72
    .line 73
    throw p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->b2:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r:Lb5/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lb5/c;->a()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->r:Lb5/a;

    .line 13
    .line 14
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->c(Landroidx/fragment/app/Fragment;)Landroidx/navigation/NavController;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/navigation/NavController;->getCurrentBackStackEntry()Landroidx/navigation/NavBackStackEntry;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/navigation/NavBackStackEntry;->getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const-string v1, "filter_rule_added"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroidx/lifecycle/SavedStateHandle;->remove(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LT2/k;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x0

    .line 32
    :goto_0
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, LT2/g;->w(LT2/k;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LZ4/m;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget p2, Le/f;->U7:I

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    const-string v0, "findViewById(...)"

    .line 16
    .line 17
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->o:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    sget p2, Le/f;->x7:I

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->p:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const/4 v0, 0x0

    .line 42
    if-eqz p2, :cond_1

    .line 43
    .line 44
    const-string v1, "event_id"

    .line 45
    .line 46
    const-wide/16 v2, -0x1

    .line 47
    .line 48
    invoke-virtual {p2, v1, v2, v3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 57
    .line 58
    .line 59
    move-result-wide v4

    .line 60
    cmp-long v1, v4, v2

    .line 61
    .line 62
    if-eqz v1, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move-object p2, v0

    .line 66
    :goto_0
    if-eqz p2, :cond_1

    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    iput-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q:J

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2}, LT2/g;->v()Lg5/l;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const-string v1, "getViewLifecycleOwner(...)"

    .line 87
    .line 88
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$B;

    .line 92
    .line 93
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$B;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;)V

    .line 94
    .line 95
    .line 96
    new-instance v3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$D;

    .line 97
    .line 98
    invoke-direct {v3, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$D;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2, v0, v3}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, LT2/g;->t()Lg5/l;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getViewLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$C;

    .line 120
    .line 121
    invoke-direct {v1, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$C;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/view/View;)V

    .line 122
    .line 123
    .line 124
    new-instance p1, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$D;

    .line 125
    .line 126
    invoke-direct {p1, v1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$D;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, v0, p1}, Lg5/l;->observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iget-wide v0, p0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q:J

    .line 137
    .line 138
    invoke-virtual {p1, v0, v1}, LT2/g;->A(J)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_1
    const/4 p1, 0x0

    .line 143
    const/4 p2, 0x3

    .line 144
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    return-void
.end method

.method public final p0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    sget v1, Le/l;->yw:I

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    sget v1, Le/l;->Ux:I

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final r0([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Map;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/adguard/filter/NativeFilterRule;",
            "Ljava/util/Map<",
            "Lcom/adguard/filter/NativeFilterRule;",
            "+",
            "LT2/c;",
            ">;)",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_2

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    array-length v1, p1

    .line 13
    const/4 v2, 0x0

    .line 14
    :goto_0
    if-ge v2, v1, :cond_3

    .line 15
    .line 16
    aget-object v3, p1, v2

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    iget v6, v3, Lcom/adguard/filter/NativeFilterRule;->filterListId:I

    .line 27
    .line 28
    invoke-virtual {v4, v5, v6}, LT2/g;->q(Landroid/content/Context;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    new-instance v5, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;

    .line 37
    .line 38
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    check-cast v6, LT2/c;

    .line 43
    .line 44
    invoke-virtual {p0, v3, v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->m0(Lcom/adguard/filter/NativeFilterRule;LT2/c;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    iget-object v3, v3, Lcom/adguard/filter/NativeFilterRule;->ruleText:Ljava/lang/String;

    .line 49
    .line 50
    const-string v7, "ruleText"

    .line 51
    .line 52
    invoke-static {v3, v7}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {v5, p0, v6, v3, v4}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$e;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$f;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    move-object v3, v5

    .line 59
    :goto_1
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return-object v0

    .line 68
    :cond_4
    :goto_2
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public final s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;
    .locals 9

    .line 1
    new-instance v8, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->J0()Lx5/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lx5/n;->i(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, LE5/b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, LE5/b;->a()Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :goto_0
    move-object v2, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    move-object v0, v8

    .line 24
    move-object v1, p0

    .line 25
    move-object v3, p4

    .line 26
    move-wide v4, p2

    .line 27
    move v6, p5

    .line 28
    move-object v7, p1

    .line 29
    invoke-direct/range {v0 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;Landroid/graphics/drawable/Drawable;Ljava/lang/String;JILjava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object v8
.end method

.method public final t0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 4
    .line 5
    sget v1, Le/l;->Vx:I

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ILjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return-object v0
.end method

.method public final u0(JJ)Ljava/lang/String;
    .locals 8

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    cmp-long v0, p3, v0

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    sget-object v0, Lt2/c;->c:Lt2/c$a;

    .line 14
    .line 15
    invoke-virtual {v0, p3, p4}, Lt2/c$a;->d(J)Lt2/c;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {v0, p1, p2}, Lt2/c$a;->d(J)Lt2/c;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget v1, Le/l;->By:I

    .line 24
    .line 25
    invoke-virtual {p3}, Lt2/c;->b()Lt2/c$b;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p2}, Lt2/c$b;->getPlaceholderId()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {p3}, Lt2/c;->a()D

    .line 34
    .line 35
    .line 36
    move-result-wide p2

    .line 37
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/4 v6, 0x4

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v5, 0x0

    .line 48
    move-object v2, p0

    .line 49
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1}, Lt2/c;->b()Lt2/c$b;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-virtual {p3}, Lt2/c$b;->getPlaceholderId()I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-virtual {p1}, Lt2/c;->a()D

    .line 62
    .line 63
    .line 64
    move-result-wide p3

    .line 65
    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static/range {v2 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    filled-new-array {p2, p1}, [Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const/4 v4, 0x4

    .line 82
    const/4 v3, 0x0

    .line 83
    move-object v0, p0

    .line 84
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    return-object p1
.end method

.method public final v0(LG/h;)LN4/S;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG/h;",
            ")",
            "LN4/S<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->L0()LT2/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LT2/g;->r(LG/h;)LT2/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$a;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LT2/c;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    return-object v0
.end method

.method public final w0(III)Ljava/lang/CharSequence;
    .locals 7
    .param p1    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v3, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v5, 0x4

    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    invoke-static/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->x0(Ljava/lang/String;II)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public final x0(Ljava/lang/String;II)Ljava/lang/CharSequence;
    .locals 2
    .param p2    # I
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/AttrRes;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0, p3}, Ly3/c;->a(Landroid/content/Context;I)I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p3, v1}, Ly3/c;->c(IZ)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    filled-new-array {p3, p1}, [Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-static {v0, p2, p3}, Ly3/k;->a(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    move-object p1, p2

    .line 27
    :cond_0
    return-object p1
.end method

.method public final y0(LT2/g$b$b$a;ILjava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$a;",
            "I",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lkotlin/jvm/internal/K;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LG/h$c;

    .line 13
    .line 14
    invoke-virtual {v1}, LG/h$c;->f()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/h$c;

    .line 23
    .line 24
    invoke-virtual {v1}, LG/h$c;->a()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    move-object v2, p0

    .line 29
    move-object v6, p3

    .line 30
    move v7, p2

    .line 31
    invoke-virtual/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 39
    .line 40
    sget v3, Le/l;->Xx:I

    .line 41
    .line 42
    sget v4, Le/l;->Yx:I

    .line 43
    .line 44
    sget v5, Le/l;->ay:I

    .line 45
    .line 46
    sget v6, Le/b;->G:I

    .line 47
    .line 48
    move-object v1, p3

    .line 49
    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    new-instance p3, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 56
    .line 57
    sget v1, Le/l;->zw:I

    .line 58
    .line 59
    sget v2, Le/l;->ww:I

    .line 60
    .line 61
    invoke-direct {p3, p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    check-cast p3, LG/h$c;

    .line 72
    .line 73
    invoke-virtual {p3}, LG/h$c;->c()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    invoke-virtual {p0, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    check-cast p3, LG/h$c;

    .line 89
    .line 90
    invoke-virtual {p3}, LG/h$c;->g()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-virtual {p0, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 95
    .line 96
    .line 97
    move-result-object p3

    .line 98
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 102
    .line 103
    .line 104
    move-result-object p3

    .line 105
    check-cast p3, LG/h$c;

    .line 106
    .line 107
    invoke-virtual {p3}, LG/h$c;->b()Ljava/net/InetSocketAddress;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    invoke-virtual {p0, p3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    check-cast p3, LG/h$c;

    .line 123
    .line 124
    invoke-virtual {p3}, LG/h$c;->a()J

    .line 125
    .line 126
    .line 127
    move-result-wide v1

    .line 128
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 129
    .line 130
    .line 131
    move-result-object p3

    .line 132
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 136
    .line 137
    .line 138
    move-result-object p3

    .line 139
    check-cast p3, LG/h$c;

    .line 140
    .line 141
    invoke-virtual {p3}, LG/h$c;->d()J

    .line 142
    .line 143
    .line 144
    move-result-wide v1

    .line 145
    invoke-virtual {p0, v1, v2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    invoke-virtual {v0, p3}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    check-cast p1, LG/h$c;

    .line 157
    .line 158
    invoke-virtual {p0, p1, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->I0(LG/h$c;I)[LN4/S;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0}, Lkotlin/jvm/internal/K;->c()I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    new-array p1, p1, [LN4/S;

    .line 170
    .line 171
    invoke-virtual {v0, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    return-object p1
.end method

.method public final z0(LT2/g$b$b$b;Ljava/lang/String;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/g$b$b$b;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LN4/S<",
            "*>;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v1, Lkotlin/jvm/internal/K;

    .line 13
    .line 14
    const/16 v2, 0xa

    .line 15
    .line 16
    invoke-direct {v1, v2}, Lkotlin/jvm/internal/K;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LG/h$d;

    .line 24
    .line 25
    invoke-virtual {v2}, LG/h$d;->f()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LG/h$d;

    .line 34
    .line 35
    invoke-virtual {v2}, LG/h$d;->b()J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    invoke-virtual {p1}, LT2/g$b$b;->c()I

    .line 40
    .line 41
    .line 42
    move-result v8

    .line 43
    move-object v3, p0

    .line 44
    move-object v7, p2

    .line 45
    invoke-virtual/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->s0(Ljava/lang/String;JLjava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$l;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 53
    .line 54
    sget v4, Le/l;->Xx:I

    .line 55
    .line 56
    sget v5, Le/l;->Yx:I

    .line 57
    .line 58
    sget v6, Le/l;->ay:I

    .line 59
    .line 60
    sget v7, Le/b;->G:I

    .line 61
    .line 62
    move-object v2, p2

    .line 63
    invoke-direct/range {v2 .. v7}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;IIII)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance p2, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;

    .line 70
    .line 71
    sget v2, Le/l;->zw:I

    .line 72
    .line 73
    sget v3, Le/l;->ww:I

    .line 74
    .line 75
    invoke-direct {p2, p0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$d;-><init>(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    check-cast p2, LG/h$d;

    .line 86
    .line 87
    invoke-virtual {p2}, LG/h$d;->g()Ljava/util/EnumSet;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_1

    .line 92
    .line 93
    invoke-static {p2, v0}, Lm2/b;->d(Ljava/util/EnumSet;Landroid/content/Context;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    goto :goto_0

    .line 98
    :cond_1
    const/4 p2, 0x0

    .line 99
    :goto_0
    sget v0, Le/l;->Hv:I

    .line 100
    .line 101
    invoke-virtual {p0, p2, v0}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->Z(Ljava/lang/String;I)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 109
    .line 110
    .line 111
    move-result-object p2

    .line 112
    check-cast p2, LG/h$d;

    .line 113
    .line 114
    invoke-virtual {p2}, LG/h$d;->d()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->c0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    check-cast p2, LG/h$d;

    .line 130
    .line 131
    invoke-virtual {p2}, LG/h$d;->h()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->q0(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 143
    .line 144
    .line 145
    move-result-object p2

    .line 146
    check-cast p2, LG/h$d;

    .line 147
    .line 148
    invoke-virtual {p2}, LG/h$d;->c()Ljava/net/InetSocketAddress;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->b0(Ljava/net/InetSocketAddress;)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    check-cast p2, LG/h$d;

    .line 164
    .line 165
    invoke-virtual {p2}, LG/h$d;->b()J

    .line 166
    .line 167
    .line 168
    move-result-wide v2

    .line 169
    invoke-virtual {p0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->a0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    check-cast p2, LG/h$d;

    .line 181
    .line 182
    invoke-virtual {p2}, LG/h$d;->e()J

    .line 183
    .line 184
    .line 185
    move-result-wide v2

    .line 186
    invoke-virtual {p0, v2, v3}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->e0(J)Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment$b;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    invoke-virtual {v1, p2}, Lkotlin/jvm/internal/K;->a(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1}, LT2/g$b$b;->a()LG/h;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;->H0(LG/h;)[LN4/S;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v1, p1}, Lkotlin/jvm/internal/K;->b(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1}, Lkotlin/jvm/internal/K;->c()I

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    new-array p1, p1, [LN4/S;

    .line 209
    .line 210
    invoke-virtual {v1, p1}, Lkotlin/jvm/internal/K;->d([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-static {p1}, Lf7/q;->r([Ljava/lang/Object;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    return-object p1
.end method
