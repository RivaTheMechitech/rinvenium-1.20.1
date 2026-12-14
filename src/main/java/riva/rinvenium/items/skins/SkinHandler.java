package riva.rinvenium.items.skins;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;

import java.util.ArrayList;
import java.util.Arrays;

public class SkinHandler {
    ArrayList<String> skins = new ArrayList<>();
    public static final String SKIN_INDEX_KEY = "SkinIndex";

    public SkinHandler(String... skins) {
        addSkins(skins);
    }

    public SkinHandler(ArrayList<String> skins) {
        addSkins(skins);
    }

    public SkinHandler() {

    }

    public void addSkins(String... skins) {
        this.skins.addAll(Arrays.asList(skins));
    }

    public void addSkins(ArrayList<String> skins) {
        this.skins.addAll(skins);
    }

    public void addSkin(String skin) {
        this.skins.add(skin);
    }

    public int getCurrentSkinIndex(ItemStack stack) {
        NbtCompound nbt = stack.getNbt();
        if (nbt != null && nbt.contains(SKIN_INDEX_KEY)) {
            int index = nbt.getInt(SKIN_INDEX_KEY);
            if (index >= 0 && index < skins.size()) {
                return index;
            }
        }
        return 0;
    }

    public String getCurrentSkinName(ItemStack stack) {
        int currentSkinIndex = getCurrentSkinIndex(stack);
        return skins.get(currentSkinIndex);
    }

    public void setSkinByIndex(ItemStack stack, int index) {
        int validIndex = Math.floorMod(index, skins.size());
        NbtCompound nbt = stack.getOrCreateNbt();
        nbt.putInt(SKIN_INDEX_KEY, validIndex);
    }

    public void setSkinByName(ItemStack stack, String skin) {
        int index = skins.indexOf(skin);
        if (index != -1) {
            setSkinByIndex(stack, index);
        }
    }

    public void incrementSkin(ItemStack stack) {
        int currentSkinIndex = getCurrentSkinIndex(stack);
        int newSkinIndex = currentSkinIndex + 1;

        setSkinByIndex(stack, newSkinIndex);
    }
}
