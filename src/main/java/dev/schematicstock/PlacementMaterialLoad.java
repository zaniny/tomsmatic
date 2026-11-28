package dev.schematicstock;

import fi.dy.masa.litematica.materials.MaterialListBase;
import net.minecraft.client.multiplayer.ClientLevel;

public interface PlacementMaterialLoad {
    boolean placementChunksLoaded(ClientLevel level);

    MaterialListBase schematicMaterials();

    void refreshMaterials();

    boolean materialsLoading();
}
