package com.songoda.core.text.lang;

import com.songoda.core.testfixture.CoreTestServer;
import org.bukkit.entity.Player;
import org.junit.Test;

import java.util.Locale;

import static org.junit.Assert.assertEquals;

public class LangTranslationTest {

    @Test
    public void fallsBackToTranslationKeyWhenPlayerLocaleHasNoTranslation() {
        Player player = CoreTestServer.proxy(Player.class, (proxy, method, args) -> {
            if (method.getName().equals("locale")) {
                return Locale.ENGLISH;
            }
            return null;
        });

        assertEquals("codex.missing.translation.20261114",
                Lang.toPlainText("<lang:codex.missing.translation.20261114>", player));
    }
}
