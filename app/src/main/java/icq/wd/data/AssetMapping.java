package com.icq.wd.data;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: AssetMapping.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u0006J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012J \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00140\u00122\u0006\u0010\u0015\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/icq/wd/data/AssetMapping;", "", "<init>", "()V", "soToAssetPath", "", "", "getSoToAssetPath", "()Ljava/util/Map;", "assetPathToSo", "getAssetPathToSo", "assetPathToSo$delegate", "Lkotlin/Lazy;", "getSoName", "assetPath", "getAssetPath", "soName", "getAllSoNames", "", "getSoNamesForDir", "Lkotlin/Pair;", "assetDir", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AssetMapping {
    public static final AssetMapping INSTANCE = new AssetMapping();
    private static final Map<String, String> soToAssetPath = MapsKt.mapOf(TuplesKt.to("libx1.so", "方案一/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libx1o.so", "方案一/原版/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libx2.so", "方案二/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libx3s.so", "方案三/平滑版/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libx3o.so", "方案一/原版/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libx4.so", "方案四/map_lobby_1.37.10.15600.pak"), TuplesKt.to("libg1.so", "ICQ至尊版美化/game_patch_1.37.10.15610.pak"), TuplesKt.to("libg1b.so", "ICQ至尊版美化/game_patch_1.37.10.15700.pak"), TuplesKt.to("libg2.so", "ICQ单枪皮/game_patch_1.37.10.15610.pak"), TuplesKt.to("libg2b.so", "ICQ单枪皮/game_patch_1.37.10.15700.pak"), TuplesKt.to("libg3.so", "美化通用原版/game_patch_1.37.10.15610.pak"), TuplesKt.to("libg3b.so", "美化通用原版/game_patch_1.37.10.15700.pak"), TuplesKt.to("libg4.so", "ICQ内透红色/game_patch_1.37.10.15700.pak"), TuplesKt.to("libg5.so", "ICQ内透绿色/game_patch_1.37.10.15700.pak"), TuplesKt.to("libg6.so", "ICQ内透原版/game_patch_1.37.10.15700.pak"), TuplesKt.to("libb180.so", "180/Active.sav"), TuplesKt.to("libb200.so", "200/Active.sav"), TuplesKt.to("libb280.so", "280/Active.sav"), TuplesKt.to("libb300.so", "300/Active.sav"), TuplesKt.to("libb330.so", "330/Active.sav"), TuplesKt.to("libb380.so", "380/Active.sav"), TuplesKt.to("libb400.so", "400/Active.sav"));

    /* renamed from: assetPathToSo$delegate, reason: from kotlin metadata */
    private static final Lazy assetPathToSo = LazyKt.lazy(new Function0() { // from class: com.icq.wd.data.AssetMapping$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AssetMapping.assetPathToSo_delegate$lambda$1();
        }
    });
    public static final int $stable = 8;

    private AssetMapping() {
    }

    public final Map<String, String> getSoToAssetPath() {
        return soToAssetPath;
    }

    public final Map<String, String> getAssetPathToSo() {
        return (Map) assetPathToSo.getValue();
    }

    static final Map assetPathToSo_delegate$lambda$1() {
        Set<Map.Entry<String, String>> entrySet = soToAssetPath.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entrySet, 10)), 16));
        Iterator<T> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to((String) entry.getValue(), (String) entry.getKey());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final String getSoName(String assetPath) {
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        return getAssetPathToSo().get(assetPath);
    }

    public final String getAssetPath(String soName) {
        Intrinsics.checkNotNullParameter(soName, "soName");
        return soToAssetPath.get(soName);
    }

    public final List<String> getAllSoNames() {
        return CollectionsKt.toList(soToAssetPath.keySet());
    }

    public final List<Pair<String, String>> getSoNamesForDir(String assetDir) {
        Intrinsics.checkNotNullParameter(assetDir, "assetDir");
        Set<Map.Entry<String, String>> entrySet = soToAssetPath.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entrySet) {
            if (StringsKt.startsWith$default((String) ((Map.Entry) obj).getValue(), assetDir + "/", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        ArrayList<Map.Entry> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (Map.Entry entry : arrayList2) {
            arrayList3.add(TuplesKt.to(entry.getKey(), entry.getValue()));
        }
        return arrayList3;
    }
}
