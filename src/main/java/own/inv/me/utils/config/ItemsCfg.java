package own.inv.me.utils.config;

import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.flag.implementations.*;
import com.plotsquared.core.plot.flag.types.BooleanFlag;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.checkerframework.checker.nullness.qual.NonNull;
import own.inv.me.utils.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class ItemsCfg {
    private static FileConfiguration itemsCfg = ConfigManager.itemsConfig;

    public static HashMap<String, Class> getFlagsHashMap() {
        HashMap<String, Class> flags = new HashMap<>();
        flags.put("PvP", PvpFlag.class);
        flags.put("Destroy", BreakFlag.class);
        flags.put("VehicleInteraction", VehicleUseFlag.class);
        flags.put("VehiclePlace", VehiclePlaceFlag.class);
        flags.put("VehicleDestroy", VehicleBreakFlag.class);
        flags.put("Interaction", UseFlag.class);
        flags.put("Explosions", ExplosionFlag.class);
        flags.put("Place", PlaceFlag.class);
        flags.put("AnimalInteraction", AnimalInteractFlag.class);
        flags.put("AnimalAttack", AnimalAttackFlag.class);
        flags.put("MobInteract", MobPlaceFlag.class);
        flags.put("MobAttack", MobBreakFlag.class);
        flags.put("TamedAnimalsInteract", TamedInteractFlag.class);
        flags.put("TamedAnimalAttack", TamedAttackFlag.class);

        return flags;
    }

    public static ArrayList<Pair<ItemStack, ItemStack>> getFlagItems(Plot plot) {
        ArrayList<Pair<ItemStack, ItemStack>> itemFlags = new ArrayList<>();

        Set<String> keys = itemsCfg.getKeys(false);

        HashMap<String, Class> flagsHashMap = getFlagsHashMap();

        for (String key : keys) {
            if (key.startsWith("Toggle")) continue;
            ItemStack itemFlag = ConfigManager.getItem(key);

            boolean flagStatus = plot.getFlag(flagsHashMap.get(key)).toString().equalsIgnoreCase("true");

            ItemStack itemToggle = ConfigManager.getItem("Toggle_" + (flagStatus? "True" : "False"), new Pair<>("%flag_name%", key));
            ItemMeta mitem = itemToggle.getItemMeta();
            mitem.getPersistentDataContainer().set(NamespacedKey.minecraft("flag"), PersistentDataType.STRING, key);
            itemToggle.setItemMeta(mitem);

            itemFlags.add(new Pair<>(itemFlag, itemToggle));
        }
        return itemFlags;
    }
}
