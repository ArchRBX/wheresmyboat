package com.wheresmyboat;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.LinkedHashMap;
import java.util.Map;
import net.runelite.api.ChatMessageType;
import net.runelite.client.util.Text;
import org.junit.Test;

public class BoatChatCommandTest
{
	@Test
	public void answersOnlyTheLocalPlayer()
	{
		assertTrue(BoatChatCommand.isOwnMessage(ChatMessageType.PUBLICCHAT, "<img=2>Some\u00a0Player", "Some Player"));
		assertTrue(BoatChatCommand.isOwnMessage(ChatMessageType.PRIVATECHATOUT, "A Friend", "Some Player"));
		assertFalse(BoatChatCommand.isOwnMessage(ChatMessageType.PRIVATECHAT, "A Friend", "Some Player"));
		assertFalse(BoatChatCommand.isOwnMessage(ChatMessageType.CLAN_CHAT, "A Friend", "Some Player"));
		assertFalse(BoatChatCommand.isOwnMessage(ChatMessageType.PUBLICCHAT, "A Friend", null));
	}

	@Test
	public void namesEveryLocation()
	{
		assertEquals("The Pandemonium", BoatChatCommand.location(2, false, "The Pandemonium"));
		assertEquals("Unknown port", BoatChatCommand.location(200, false, null));
		assertEquals("At sea", BoatChatCommand.location(0, false, null));
		assertEquals("Lost", BoatChatCommand.location(253, false, null));
		assertEquals("Capsized", BoatChatCommand.location(254, false, null));
		assertEquals("Bottled", BoatChatCommand.location(255, false, null));
		assertEquals("On board", BoatChatCommand.location(2, true, "The Pandemonium"));
	}

	@Test
	public void listsBoatsOnOneLine()
	{
		Map<Integer, String[]> boats = new LinkedHashMap<>();
		boats.put(1, new String[]{"Princess Sun", "Minotaurs' Rest"});
		boats.put(3, new String[]{"", "Bottled"});

		assertEquals("Princess Sun: Minotaurs' Rest | Boat 3: Bottled",
			Text.removeTags(BoatChatCommand.response(boats)));
	}

	@Test
	public void saysWhenThereAreNoBoats()
	{
		assertEquals("You don't own any boats.",
			Text.removeTags(BoatChatCommand.response(new LinkedHashMap<>())));
	}
}
