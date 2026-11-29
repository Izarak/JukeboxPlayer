package me.isaac.jukeboxPlayer;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Jukebox;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class JukeboxLocation {

    final Location location;

    public JukeboxLocation(Location location) {
        this.location = location;
    }

    public boolean playDisc(Material disc) {
        if (disc != null) {
            for (Entity entity : location.getWorld().getNearbyEntities(location, 16, 16, 16)) {
                if (!(entity instanceof Player player))
                    continue;
                player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 20 * 60 * 10, 0));
            }
        }

        if (!(location.getBlock().getState() instanceof Jukebox box))
            return false;
        box.setPlaying(disc);
        box.update();
        return true;
    }

    public Location getLocation() {
        return location;
    }

    public boolean isPlaying() {
        if (!(location.getBlock().getState() instanceof Jukebox box))
            return false;
        return box.isPlaying();
    }

    public void stopPlaying() {
        if (!(location.getBlock().getState() instanceof Jukebox box))
            return;
        box.stopPlaying();
    }

}
