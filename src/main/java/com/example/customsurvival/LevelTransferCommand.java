package com.example.customsurvival;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/** /레벨 <닉네임> <레벨>: 내 레벨을 상대에게 그 "레벨 수" 그대로 넘긴다. (경험치량이 아니라 레벨 기준, 각자의 경험치 바는 유지) */
public final class LevelTransferCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player from)) {
            sender.sendMessage("플레이어만 사용할 수 있습니다.");
            return true;
        }
        if (args.length < 2) {
            from.sendMessage(Component.text("사용법: /레벨 <플레이어 닉네임> <넘길 레벨>", NamedTextColor.YELLOW));
            return true;
        }
        Player to = Bukkit.getPlayerExact(args[0]);
        if (to == null) {
            from.sendMessage(Component.text("접속 중인 플레이어에게만 줄 수 있습니다.", NamedTextColor.RED));
            return true;
        }
        if (to.equals(from)) {
            from.sendMessage(Component.text("자기 자신에게는 줄 수 없습니다.", NamedTextColor.RED));
            return true;
        }
        int amount;
        try {
            amount = Integer.parseInt(args[1]);
        } catch (NumberFormatException e) {
            from.sendMessage(Component.text("레벨은 숫자로 입력하세요.", NamedTextColor.RED));
            return true;
        }
        if (amount <= 0) {
            from.sendMessage(Component.text("1 이상의 레벨을 입력하세요.", NamedTextColor.RED));
            return true;
        }
        if (from.getLevel() < amount) {
            from.sendMessage(Component.text("레벨이 부족합니다. (현재 " + from.getLevel() + "레벨)", NamedTextColor.RED));
            return true;
        }

        from.giveExpLevels(-amount);
        to.giveExpLevels(amount);
        from.sendMessage(Component.text(to.getName() + " 님에게 " + amount + "레벨을 넘겼습니다. (남은 레벨: "
                + from.getLevel() + ")", NamedTextColor.GREEN));
        to.sendMessage(Component.text(from.getName() + " 님에게서 " + amount + "레벨을 받았습니다. (현재 레벨: "
                + to.getLevel() + ")", NamedTextColor.GREEN));
        return true;
    }
}
