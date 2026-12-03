package me.soapiee.deathholos.commands.playerCmds;

import lombok.Getter;
import me.soapiee.deathholos.DeathHolos;
import me.soapiee.deathholos.utils.Message;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class DisableSub extends AbstractPlayerSub {

    @Getter private final String IDENTIFIER = "disable";

    public DisableSub(DeathHolos main) {
        super(main, null, 1, 1);
    }

    // /dh off
    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (sender instanceof ConsoleCommandSender) {
            sendMessage(sender, messageManager.get(Message.MUSTBEPLAYERERROR));
            return;
        }

        if (!checkRequirements(sender, args, label)) return;

        Player player = (Player) sender;

        if (isAlreadyDisabled(player)) return;

        dataManager.disablePlayerHologram(player.getUniqueId());
        sendMessage(sender, messageManager.get(Message.HOLODISABLED));
    }

    private boolean isAlreadyDisabled(Player player){
        boolean isDisabled = dataManager.hasHoloDisabled(player.getUniqueId());

        if (isDisabled) sendMessage(player, messageManager.get(Message.HOLOEALREADYDISABLED));

        return isDisabled;
    }

    @Override
    public List<String> getTabCompletions(String[] args) {
        return new ArrayList<>();
    }
}
