package me.jobs

import com.hypixel.hytale.component.ArchetypeChunk
import com.hypixel.hytale.component.CommandBuffer
import com.hypixel.hytale.component.Store
import com.hypixel.hytale.component.query.Query
import com.hypixel.hytale.component.system.EntityEventSystem
import com.hypixel.hytale.protocol.GameMode
import com.hypixel.hytale.server.core.Message
import com.hypixel.hytale.server.core.entity.entities.Player
import com.hypixel.hytale.server.core.event.events.ecs.BreakBlockEvent
import com.hypixel.hytale.server.core.universe.PlayerRef
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore
import java.awt.Color

/**
 * Event system that handles block breaking events based on player game mode.
 * 
 * This system intercepts block break attempts and prevents non-creative players from
 * destroying blocks. When a block break is cancelled, the player receives a bold red
 * translated message indicating that breaking blocks is not allowed.
 * 
 * Creative mode players are exempt from this restriction and can break blocks normally.
 */
class BreakBlockEventSystem : EntityEventSystem<EntityStore, BreakBlockEvent>(BreakBlockEvent::class.java) {

    override fun handle(
        index: Int,
        archetypeChunk: ArchetypeChunk<EntityStore>,
        store: Store<EntityStore>,
        commandBuffer: CommandBuffer<EntityStore>,
        event: BreakBlockEvent
    ) {
        val ref = archetypeChunk.getReferenceTo(index)
        val player = store.getComponent(ref, Player.getComponentType())
        if (player == null || player.gameMode != GameMode.Creative) {
            event.isCancelled = true
            player?.sendMessage(Message.translation("events.players.canNotBreak").color(Color.red).bold(true))
        }
    }

    override fun getQuery(): Query<EntityStore> {
        return PlayerRef.getComponentType();
    }
}