package com.wheresmyboat;

import java.util.Map;
import net.runelite.api.ChatMessageType;
import net.runelite.client.chat.ChatColorType;
import net.runelite.client.chat.ChatMessageBuilder;
import net.runelite.client.util.Text;

/** Text and rules for the !boat chat command, kept free of the game client. */
final class BoatChatCommand
{
	static final String COMMAND = "!boat";

	private static final int PORT_AT_SEA = 0;
	private static final int PORT_LOST = 253;
	private static final int PORT_CAPSIZED = 254;
	private static final int PORT_BOTTLED = 255;

	private BoatChatCommand()
	{
	}

	/** Boat locations are only known for the local player, so other players' commands are left alone. */
	static boolean isOwnMessage(ChatMessageType type, String sender, String localPlayer)
	{
		// outgoing private messages carry the recipient's name, but are always ours
		if (type == ChatMessageType.PRIVATECHATOUT) return true;

		return sender != null && localPlayer != null
			&& Text.sanitize(sender).equalsIgnoreCase(Text.sanitize(localPlayer));
	}

	/** @param dockName the game's name for the port, or null if it has none */
	static String location(int portId, boolean aboard, String dockName)
	{
		if (aboard) return "On board";

		switch (portId) {
			case PORT_AT_SEA:
				return "At sea";
			case PORT_LOST:
				return "Lost";
			case PORT_CAPSIZED:
				return "Capsized";
			case PORT_BOTTLED:
				return "Bottled";
			default:
				return dockName != null ? dockName : "Unknown port";
		}
	}

	/** @param locations slot number to {name, location}, in the order to show them */
	static String response(Map<Integer, String[]> locations)
	{
		ChatMessageBuilder message = new ChatMessageBuilder();
		if (locations.isEmpty()) {
			return message.append(ChatColorType.NORMAL).append("You don't own any boats.").build();
		}

		String separator = "";
		for (Map.Entry<Integer, String[]> entry : locations.entrySet()) {
			String name = entry.getValue()[0];
			if (name == null || name.isEmpty()) name = "Boat " + entry.getKey();

			message.append(ChatColorType.NORMAL)
				.append(separator + name + ": ")
				.append(ChatColorType.HIGHLIGHT)
				.append(entry.getValue()[1]);
			separator = " | ";
		}
		return message.build();
	}
}
