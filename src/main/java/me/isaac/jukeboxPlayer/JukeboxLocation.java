package me.isaac.jukeboxPlayer;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Jukebox;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class JukeboxLocation {

    private static final PotionEffect RESISTANCE_EFFECT =
            new PotionEffect(PotionEffectType.RESISTANCE, 20 * 60 * 10, 0);
    private static final double RADIUS_SQUARED = 16.0 * 16.0;

    private final Location location;
    private final Location particleLocation;
    private boolean playing = false;

    public JukeboxLocation(Location location) {
        this.location = location;
        this.particleLocation = location.clone().add(0.5, 1.0, 0.5);
    }

    public boolean playDisc(Material disc) {
        World world = location.getWorld();
        if (world == null) return false;

        if (!world.isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            this.playing = false;
            return true;
        }

        Block block = location.getBlock();
        if (block.getType() != Material.JUKEBOX) {
            this.playing = false;
            return false;
        }

        if (disc != null) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getWorld().equals(world) && player.getLocation().distanceSquared(location) <= RADIUS_SQUARED) {
                    player.addPotionEffect(RESISTANCE_EFFECT);
                }
            }
        }

        if (!(block.getState() instanceof Jukebox box)) {
            this.playing = false;
            return false;
        }

        box.setPlaying(disc);
        box.update();
        this.playing = (disc != null);
        return true;
    }

    public Location getLocation() {
        return location;
    }

    public Location getParticleLocation() {
        return particleLocation;
    }

    public boolean isPlaying() {
        return playing;
    }

    public void stopPlaying() {
        World world = location.getWorld();
        if (world == null || !world.isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            this.playing = false;
            return;
        }
        Block block = location.getBlock();
        if (block.getState() instanceof Jukebox box) {
            box.stopPlaying();
        }
        this.playing = false;
    }
}

