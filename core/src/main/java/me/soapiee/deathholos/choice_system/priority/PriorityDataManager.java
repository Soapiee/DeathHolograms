package me.soapiee.deathholos.choice_system.priority;

import me.soapiee.deathholos.choice_system.DataManager;
import me.soapiee.deathholos.logic.HologramGroup;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class PriorityDataManager implements DataManager {

    private final PriorityGroupManager groupManager;
    private final Set<UUID> disabledHolos = new HashSet<>();

    public PriorityDataManager(PriorityGroupManager groupManager) {
        this.groupManager = groupManager;
    }

    @Override
    public void reload() {
    }

    @Override
    public HologramGroup getPlayer(UUID uuid) {
        if (disabledHolos.contains(uuid)) return null;

        HologramGroup group = null;
        int highestPriority = groupManager.getHighestPriority();
        int lowestPriority = groupManager.getLowestPriority();

        for (int i = highestPriority; i < lowestPriority; i++) {
            HologramGroup holoGroup = groupManager.getGroup(i);
            if (holoGroup == null) continue;

            if (!hasAccess(uuid, holoGroup)) continue;

            group = holoGroup;
            break;
        }

        return group;
    }

    @Override
    public void updatePlayer(UUID uuid, HologramGroup hologramGroup) {
    }

    @Override
    public void savePlayer(UUID uuid) {
    }

    @Override
    public void disablePlayerHologram(UUID uuid){
        disabledHolos.add(uuid);
    }

    @Override
    public void enablePlayerHologram(UUID uuid){
        disabledHolos.remove(uuid);
    }

    @Override
    public boolean hasHoloDisabled(UUID uuid){
        return disabledHolos.contains(uuid);
    }

}
